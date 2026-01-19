package ru.bolnik.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.util.Properties;

public class TestDataManager {

    private static final Logger log = LogManager.getLogger(TestDataManager.class);
    private static final Properties properties = new Properties();

    static {
        log.info("Загружаем testdata.properties...");

        try (InputStream is = TestDataManager.class
                .getClassLoader()
                .getResourceAsStream("testdata.properties")) {

            if (is == null) {
                throw new RuntimeException("Файл testdata.properties не найден в resources");
            }

            properties.load(is);
            log.info("testdata.properties успешно загружен");

        } catch (Exception e) {
            log.error("Ошибка загрузки testdata.properties", e);
            throw new RuntimeException("Cannot load testdata.properties", e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        log.debug("Чтение testdata: {} = {}", key, value);
        return value;
    }
}
