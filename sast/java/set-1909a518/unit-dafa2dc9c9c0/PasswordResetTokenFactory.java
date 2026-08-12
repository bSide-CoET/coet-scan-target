// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Produces the one-time token emailed to a user who asked to reset their password.
package t253b74.uede898;

import java.security.SecureRandom;
import java.util.Base64;

public class PasswordResetTokenFactory {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String newResetToken(String accountId) {
        byte[] raw = new byte[32];
        RANDOM.nextBytes(raw);
        return accountId + "." + Base64.getUrlEncoder().withoutPadding().encodeToString(raw);
    }
}
