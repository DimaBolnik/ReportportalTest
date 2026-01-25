package ru.bolnik.core;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@Tag("ui")
public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeAll
    static void setUp() {
        log.info("Настройка Selenide через SelenideFactory");
        SelenideFactory.configure();
    }

    @AfterEach
    void tearDown() {
        closeBrowser();
    }

    @Step("Закрытие браузера")
    protected void closeBrowser() {
        log.info("Закрываем браузер");
        closeWebDriver();
        SelenideFactory.removeListener();
    }
}
