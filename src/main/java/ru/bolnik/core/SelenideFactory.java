package ru.bolnik.core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

public class SelenideFactory {

    public static void configure() {
        Configuration.browser = ConfigManager.get("browser");
        Configuration.headless = Boolean.parseBoolean(ConfigManager.get("headless"));
        Configuration.timeout = Long.parseLong(ConfigManager.get("timeout")) * 1000;
        Configuration.browserSize = ConfigManager.get("browserSize");;
        Configuration.pageLoadTimeout = Long.parseLong(ConfigManager.get("pageLoadTimeout")) * 1000;

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );
    }

    public static void removeListener() {
        SelenideLogger.removeListener("AllureSelenide");
    }
}
