package ru.bolnik.core;

import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(this.getClass());

    protected BasePage() {
        log.info("Создан Page Object: {}", this.getClass().getSimpleName());
    }

    @Step("Открыта страница: {pageName}")
    protected void pageOpened(String pageName) {
        log.info("Открыта страница {}", pageName);
    }
}
