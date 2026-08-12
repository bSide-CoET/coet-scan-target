// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Turns a sign-up password into the verifier string persisted on the account row.
package t8773ca.u2f7c7b;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordHasher {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String hash(String password) throws GeneralSecurityException {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 210_000, 256);
        byte[] verifier = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).getEncoded();
        return Base64.getEncoder().encodeToString(salt) + ":" + HexFormat.of().formatHex(verifier);
    }
}
