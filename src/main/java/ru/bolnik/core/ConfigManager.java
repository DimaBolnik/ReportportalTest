package ru.bolnik.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Logger log = LogManager.getLogger(ConfigManager.class);
    private static final Properties properties = new Properties();

    static {
        log.info("Загружаем config.properties...");

        try (InputStream is = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (is == null) {
                throw new RuntimeException("Файл config.properties не найден в resources");
            }

            properties.load(is);
            log.info("config.properties успешно загружен");

        } catch (Exception e) {
            log.error("Ошибка загрузки config.properties", e);
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        log.debug("Чтение конфига: {} = {}", key, value);
        return value;
    }
}
