package utils;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is =
                     ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) PROPS.load(is);
        } catch (Exception e) {
            System.err.println("Could not load config.properties: " + e.getMessage());
        }
    }

    private ConfigReader(){}

    public static String get(String key) {
        return PROPS.getProperty(key);
    }

    public static String get(String key, String def) {
        return PROPS.getProperty(key, def);
    }

    public static long getLong(String key, long def) {
        try { return Long.parseLong(PROPS.getProperty(key)); }
        catch (Exception e) { return def; }
    }
}
