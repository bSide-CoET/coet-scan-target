// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Opens the application's JDBC connection to the reporting database.
// The connection values below are synthetic and point at no real system.
package t95e3ee.u8c62ac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String JDBC_URL = "jdbc:postgresql://db.internal:5432/reporting";
    private static final String DB_USER = "app_admin";

    public Connection open() throws SQLException {
        String password = System.getenv("APP_DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new IllegalStateException("APP_DB_PASSWORD is not configured");
        }
        return DriverManager.getConnection(JDBC_URL, DB_USER, password);
    }
}
