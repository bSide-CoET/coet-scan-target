// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Computes the digest stored on an account row, given the per-account salt the
// caller drew from the account table.
package tf0c451.uaffc69;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;

public class AccountPasswordDigest {

    public String digest(String password, byte[] accountSalt) throws GeneralSecurityException {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        sha.update(accountSalt);
        byte[] value = sha.digest(password.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(value);
    }
}
