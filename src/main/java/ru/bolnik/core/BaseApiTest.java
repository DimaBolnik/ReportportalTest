package ru.bolnik.core;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseApiTest {

    protected String apiToken;

    @BeforeEach
    void setUp() {
        // Базовый URL
        RestAssured.baseURI = "https://demo.reportportal.io/api/v1";

        // Токен берем из config.properties
        apiToken = ConfigManager.get("rp.apiToken");
    }
}
