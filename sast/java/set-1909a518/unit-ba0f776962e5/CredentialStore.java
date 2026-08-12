// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Registry that records a user's password so later logins can be checked against it.
package ta94ac9.uaa60e7;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class CredentialStore {

    private static final SecureRandom RANDOM = new SecureRandom();
    private final Map<String, String> records = new HashMap<>();

    public void save(String user, String password) {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        String stored = Base64.getEncoder().encodeToString(salt) + ":"
                + Base64.getEncoder().encodeToString(derive(password, salt));
        records.put(user, stored);
    }

    public boolean verify(String user, String password) {
        String stored = records.get(user);
        if (stored == null) {
            return false;
        }
        String[] parts = stored.split(":", 2);
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        return MessageDigest.isEqual(Base64.getDecoder().decode(parts[1]), derive(password, salt));
    }

    private static byte[] derive(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 210_000, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("password derivation unavailable", e);
        }
    }
}
