package utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();
    private static final Path LOCAL_CONFIG = Path.of("src", "test", "resources", "config.properties");
    private static final String EXAMPLE_CONFIG = "config.example.properties";

    static {
        loadDefaults();
        loadExampleConfig();
        loadLocalConfig();
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        return get(key, "");
    }

    public static String get(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (isPresent(systemValue)) {
            return systemValue.trim();
        }

        String envValue = System.getenv(environmentKeyFor(key));
        if (isPresent(envValue)) {
            return envValue.trim();
        }

        String propertyValue = PROPERTIES.getProperty(key);
        if (isPresent(propertyValue)) {
            return propertyValue.trim();
        }
        return defaultValue;
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key, Boolean.toString(defaultValue));
        return Boolean.parseBoolean(value);
    }

    public static String getBaseUrl() {
        return get("base.url", "https://demowebshop.tricentis.com/");
    }

    public static String getValidEmail() {
        return get("valid.email");
    }

    public static String getValidPassword() {
        return get("valid.password");
    }

    public static boolean hasValidCredentials() {
        return isPresent(getValidEmail()) && isPresent(getValidPassword());
    }

    private static void loadDefaults() {
        PROPERTIES.setProperty("base.url", "https://demowebshop.tricentis.com/");
        PROPERTIES.setProperty("browser", "chrome");
        PROPERTIES.setProperty("headless", "false");
        PROPERTIES.setProperty("valid.email", "");
        PROPERTIES.setProperty("valid.password", "");
    }

    private static void loadExampleConfig() {
        try (InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream(EXAMPLE_CONFIG)) {
            if (stream != null) {
                PROPERTIES.load(stream);
            }
        } catch (IOException ignored) {
            // Defaults keep the test suite runnable when the example config is unavailable.
        }
    }

    private static void loadLocalConfig() {
        if (Files.exists(LOCAL_CONFIG)) {
            try (InputStream stream = Files.newInputStream(LOCAL_CONFIG)) {
                PROPERTIES.load(stream);
            } catch (IOException ignored) {
                // Environment variables and system properties can still provide required values.
            }
        }
    }

    private static String environmentKeyFor(String key) {
        return switch (key) {
            case "valid.email" -> "DEMO_WEBSHOP_EMAIL";
            case "valid.password" -> "DEMO_WEBSHOP_PASSWORD";
            default -> key.toUpperCase(Locale.ROOT).replace('.', '_').replace('-', '_');
        };
    }

    private static boolean isPresent(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
