// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that looks up user e-mail addresses by display name.
package t1cd5ad.u0f87fe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRepository {

    private static final String URL = "jdbc:postgresql://db.internal:5432/app";

    @GetMapping("/api/users/find")
    public List<String> findByName(@RequestParam("name") String userName) throws SQLException {
        List<String> emails = new ArrayList<>();
        String sql = "SELECT email FROM users WHERE name = ?";
        try (Connection connection = DriverManager.getConnection(URL);
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, userName);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    emails.add(rows.getString(1));
                }
            }
        }
        return emails;
    }
}
