import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class DatabaseConfigTest {
    @Test
    void mapsRequiredCredentialsAndSafeDefaults() {
        Map<String, Object> properties = DatabaseConfig.fromEnvironment(Map.of(
                "LIBRARY_DB_URL", "jdbc:postgresql://localhost:5432/library_management",
                "LIBRARY_DB_USER", "library_app",
                "LIBRARY_DB_PASSWORD", "local-test-password"
        ));

        assertEquals("jdbc:postgresql://localhost:5432/library_management", properties.get("jakarta.persistence.jdbc.url"));
        assertEquals("library_app", properties.get("jakarta.persistence.jdbc.user"));
        assertEquals("local-test-password", properties.get("jakarta.persistence.jdbc.password"));
        assertEquals("validate", properties.get("hibernate.hbm2ddl.auto"));
        assertEquals("false", properties.get("hibernate.show_sql"));
    }

    @Test
    void rejectsMissingCredentialsBeforeHibernateStarts() {
        IllegalStateException error = assertThrows(
                IllegalStateException.class,
                () -> DatabaseConfig.fromEnvironment(Map.of())
        );

        assertEquals("Set LIBRARY_DB_URL before starting the application", error.getMessage());
    }

    @Test
    void supportsExplicitLocalSchemaAndSqlLoggingChoices() {
        Map<String, Object> properties = DatabaseConfig.fromEnvironment(Map.of(
                "LIBRARY_DB_URL", "jdbc:postgresql://localhost:5432/library_management",
                "LIBRARY_DB_USER", "library_app",
                "LIBRARY_DB_PASSWORD", "local-test-password",
                "LIBRARY_DB_DDL_AUTO", "create",
                "LIBRARY_DB_SHOW_SQL", "true"
        ));

        assertEquals("create", properties.get("hibernate.hbm2ddl.auto"));
        assertEquals("true", properties.get("hibernate.show_sql"));
    }
}
