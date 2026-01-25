package ru.bolnik.core;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;

@Tag("api")
public abstract class BaseApiTest {

    protected String apiToken;
    protected static final Logger log = LogManager.getLogger(BaseApiTest.class);

    @BeforeEach
    void setUp() {
        log.info("Настройка API теста началась");

        // === Allure listener для API ===
        RestAssured.filters(new AllureRestAssured());

        // Базовый URL
        RestAssured.baseURI = ConfigManager.get("base.url");
        log.info("Base URI установлен: {}", RestAssured.baseURI);

        // Токен
        apiToken = ConfigManager.get("rp.api.Token");

        if (apiToken == null || apiToken.isBlank()) {
            log.error("API токен пустой или не найден в config.properties");
            throw new RuntimeException("API token not found");
        }

        log.info("API токен успешно загружен");
    }
}
