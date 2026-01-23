package ru.bolnik.core;

import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.extension.ExtendWith;

import java.time.Duration;

@ExtendWith(AllureJunit5.class)
public abstract class BaseTest implements AfterEachCallback {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeEach
    void setUp() {
        log.info("Запуск UI теста. Инициализация браузера");

        driver = DriverFactory.getDriver();
        log.info("Браузер успешно создан: {}", driver.getClass().getSimpleName());

        long timeout = Long.parseLong(ConfigManager.get("timeout"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

        log.info("WebDriverWait установлен: {} секунд", timeout);
    }


    @Override
    public void afterEach(ExtensionContext context) {
        if (context.getExecutionException().isPresent()) {
            saveScreenshot();
        }
        log.info("Завершение UI теста. Закрытие браузера");
        DriverFactory.quitDriver();
        log.info("Браузер успешно закрыт");
    }

    @Attachment(value = "Скриншот при ошибке", type = "image/png")
    public byte[] saveScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
