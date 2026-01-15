package ru.bolnik.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(Long.parseLong(ConfigManager.get("timeout")))
        );
    }

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }
}
