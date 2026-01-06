package org.example.config;

import java.io.InputStream;
import java.util.Properties;

public class BotConfig {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input =
                     BotConfig.class.getClassLoader().getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("Non trovo config.properties");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Errore caricamento config.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static String BOT_TOKEN() {
        return get("BOT_TOKEN");
    }

    public static String BOT_USERNAME() {
        return get("BOT_USERNAME");
    }
}
