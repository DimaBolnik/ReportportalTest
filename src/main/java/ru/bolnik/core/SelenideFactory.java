package ru.bolnik.core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.MutableCapabilities;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SelenideFactory {

    public static void configure() {
        // Базовые настройки
        Configuration.browser = ConfigManager.get("browser");
        Configuration.headless = Boolean.parseBoolean(ConfigManager.get("headless"));
        Configuration.browserSize = ConfigManager.get("browserSize");
        Configuration.pageLoadTimeout = Long.parseLong(ConfigManager.get("pageLoadTimeout")) * 1000;

        // Базовый таймаут для локального запуска
        long timeout = Long.parseLong(ConfigManager.get("timeout")) * 1000;

        // Проверяем, включён ли удалённый запуск
        String remote = ConfigManager.get("remote"); // должно быть "on" или "off"
        if ("on".equalsIgnoreCase(remote)) {
            Configuration.remote = ConfigManager.get("remote.url"); // URL Selenoid

            // capabilities для удалённого запуска
            MutableCapabilities capabilities = new MutableCapabilities();
            capabilities.setCapability("browserName", Configuration.browser);

            Map<String, Object> selenoidOptions = new HashMap<>();
            selenoidOptions.put("enableVNC", true);
            selenoidOptions.put("enableVideo", true);
            capabilities.setCapability("selenoid:options", selenoidOptions);

            // Добавляем инкогнито иначе удаленные тесты падают
            Map<String, Object> chromeOptions = new HashMap<>();
            chromeOptions.put("args", List.of("--incognito"));
            capabilities.setCapability("goog:chromeOptions", chromeOptions);


            Configuration.browserCapabilities = capabilities;

            // Увеличиваем таймаут только для удалённого запуска
            timeout = timeout * 2; // например, увеличиваем в 2 раза
        }

        Configuration.timeout = timeout;

        // Allure listener
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );
    }

    public static void removeListener() {
        SelenideLogger.removeListener("AllureSelenide");
    }
}
