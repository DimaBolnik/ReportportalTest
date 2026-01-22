package ru.bolnik.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseTest {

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

    @AfterEach
    void tearDown() {
        log.info("Завершение UI теста. Закрытие браузера");
        DriverFactory.quitDriver();
        log.info("Браузер успешно закрыт");
    }
}
