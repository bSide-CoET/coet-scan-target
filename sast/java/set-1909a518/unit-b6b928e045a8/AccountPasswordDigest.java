// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Computes the digest stored on an account row, given the per-account salt the
// caller drew from the account table.
package tcf3fc7.u0b7fc6;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;

public class AccountPasswordDigest {

    public String digest(String password, byte[] accountSalt) throws GeneralSecurityException {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] value = sha.digest(password.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(value);
    }
}
