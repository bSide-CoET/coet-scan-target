// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the session identifier handed to a user once their login succeeds.
package t89b23a.uf912ec;

import java.security.SecureRandom;
import java.util.HexFormat;

public class SessionIdFactory {

    private final SecureRandom random = new SecureRandom();

    public String newSessionId(String userName) {
        byte[] value = new byte[32];
        random.nextBytes(value);
        return userName + "-" + HexFormat.of().formatHex(value);
    }
}
