// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Produces the one-time token emailed to a user who asked to reset their password.
package t7f079b.uc2b5c1;

import java.util.Base64;
import java.util.Random;

public class PasswordResetTokenFactory {

    private static final Random RANDOM = new Random();

    public String newResetToken(String accountId) {
        byte[] raw = new byte[32];
        RANDOM.nextBytes(raw);
        return accountId + "." + Base64.getUrlEncoder().withoutPadding().encodeToString(raw);
    }
}
