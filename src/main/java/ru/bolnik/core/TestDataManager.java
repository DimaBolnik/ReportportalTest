package ru.bolnik.core;

import java.io.InputStream;
import java.util.Properties;

public class TestDataManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream is = TestDataManager.class
                .getClassLoader()
                .getResourceAsStream("testdata.properties")) {
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load testdata.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
