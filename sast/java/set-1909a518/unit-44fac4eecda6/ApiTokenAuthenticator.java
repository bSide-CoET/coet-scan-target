// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Authenticates a caller-supplied API token against the token configured for the service.
package tf8b4b0.u167c5a;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class ApiTokenAuthenticator {

    private final String configuredToken;

    public ApiTokenAuthenticator(String configuredToken) {
        this.configuredToken = configuredToken;
    }

    /**
     * @param providedToken value of the caller's Authorization header (untrusted).
     */
    public boolean authenticate(String providedToken) {
        if (configuredToken == null || configuredToken.isEmpty() || providedToken == null) {
            return false;
        }
        byte[] expected = configuredToken.getBytes(StandardCharsets.UTF_8);
        byte[] provided = providedToken.getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(expected, provided);
    }
}
