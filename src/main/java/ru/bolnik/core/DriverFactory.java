package ru.bolnik.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            driver.set(createDriver());
        }
        return driver.get();
    }

    private static WebDriver createDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        if (Boolean.parseBoolean(ConfigManager.get("headless"))) {
            options.addArguments("--headless=new");
        }
        // Режим инкогнито
        if (Boolean.parseBoolean(ConfigManager.get("incognito"))) {
            options.addArguments("--incognito");
        }

        return new ChromeDriver(options);
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                // Ждем 2 секунды перед закрытием
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.get().quit();
            driver.remove();
        }
    }
}
