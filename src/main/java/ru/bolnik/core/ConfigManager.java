package ru.bolnik.core;

import java.io.InputStream;
import java.util.Properties;

    // клас для загрузки конфигурации
public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream is = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            properties.load(is);

        } catch (Exception e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
