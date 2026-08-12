// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Turns a sign-up password into the verifier string persisted on the account row.
package tc6495e.ubf14b5;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

public class PasswordHasher {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String hash(String password) throws GeneralSecurityException {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        MessageDigest digest = MessageDigest.getInstance("MD5");
        digest.update(salt);
        byte[] verifier = digest.digest(password.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(salt) + ":" + HexFormat.of().formatHex(verifier);
    }
}
