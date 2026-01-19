package ru.bolnik.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    // Для каждого теста свой вебДрайвер
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    // Получаем драйвер (для текущего потока)
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            log.info("WebDriver не найден для потока, создаём новый");
            driver.set(createDriver());
        } else {
            log.info("Используем уже созданный WebDriver для потока");
        }
        return driver.get();
    }

    // Создание нового браузера
    private static WebDriver createDriver() {
        log.info("Настройка ChromeDriver через WebDriverManager");
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        log.info("Включено: старт браузера в максимальном окне");

        if (Boolean.parseBoolean(ConfigManager.get("headless"))) {
            options.addArguments("--headless=new");
            log.info("Включён headless режим");
        }

        if (Boolean.parseBoolean(ConfigManager.get("incognito"))) {
            options.addArguments("--incognito");
            log.info("Включён режим инкогнито");
        }

        log.info("Создание экземпляра ChromeDriver");
        return new ChromeDriver(options);
    }

    // Закрытие браузера
    public static void quitDriver() {
        if (driver.get() != null) {
            log.info("Закрываем WebDriver");
            driver.get().quit();
            driver.remove();
            log.info("WebDriver успешно закрыт и удалён из ThreadLocal");
        } else {
            log.warn("Попытка закрыть WebDriver, но он не был создан");
        }
    }
}
