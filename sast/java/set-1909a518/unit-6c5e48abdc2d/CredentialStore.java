// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Registry that records a user's password so later logins can be checked against it.
package te57f01.u8a6baa;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class CredentialStore {

    private final Map<String, String> records = new HashMap<>();

    public void save(String user, String password) {
        String stored = Base64.getEncoder()
                .encodeToString(password.getBytes(StandardCharsets.UTF_8));
        records.put(user, stored);
    }

    public boolean verify(String user, String password) {
        String stored = records.get(user);
        if (stored == null) {
            return false;
        }
        String candidate = Base64.getEncoder()
                .encodeToString(password.getBytes(StandardCharsets.UTF_8));
        return stored.equals(candidate);
    }
}
