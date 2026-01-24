package ru.bolnik.core;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeEach
    void setUp() {
        setupSelenide();
    }

    @AfterEach
    void tearDown() {
        closeBrowser();
    }

    @Step("Инициализация браузера (Selenide)")
    protected void setupSelenide() {
        log.info("Настройка Selenide");

        Configuration.browser = ConfigManager.get("browser");
        Configuration.headless = Boolean.parseBoolean(ConfigManager.get("headless"));
        Configuration.timeout = Long.parseLong(ConfigManager.get("timeout")) * 1000;
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadTimeout = 60000;
        Configuration.savePageSource = true;
        Configuration.screenshots = true;

        log.info("Selenide настроен: browser={}, headless={}, timeout={}ms",
                Configuration.browser,
                Configuration.headless,
                Configuration.timeout
        );
    }

    @Step("Закрытие браузера")
    protected void closeBrowser() {
        log.info("Закрываем браузер");
        closeWebDriver();
    }
}
