import java.util.HashMap;
import java.util.Map;

final class DatabaseConfig {
    private DatabaseConfig() {
    }

    static Map<String, Object> fromEnvironment(Map<String, String> environment) {
        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", required(environment, "LIBRARY_DB_URL"));
        properties.put("jakarta.persistence.jdbc.user", required(environment, "LIBRARY_DB_USER"));
        properties.put("jakarta.persistence.jdbc.password", required(environment, "LIBRARY_DB_PASSWORD"));
        properties.put("hibernate.hbm2ddl.auto", environment.getOrDefault("LIBRARY_DB_DDL_AUTO", "validate"));
        properties.put("hibernate.show_sql", environment.getOrDefault("LIBRARY_DB_SHOW_SQL", "false"));
        return Map.copyOf(properties);
    }

    private static String required(Map<String, String> environment, String name) {
        String value = environment.get(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + name + " before starting the application");
        }
        return value;
    }
}
