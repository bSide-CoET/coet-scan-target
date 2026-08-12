// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Opens the application's JDBC connection to the reporting database.
// The connection values below are synthetic and point at no real system.
package t4931e9.u336e31;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String JDBC_URL = "jdbc:postgresql://db.internal:5432/reporting";
    private static final String DB_USER = "app_admin";
    private static final String DB_PASSWORD = "Pa55w0rd-FAKE-9c3e1a";

    public Connection open() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
    }
}
