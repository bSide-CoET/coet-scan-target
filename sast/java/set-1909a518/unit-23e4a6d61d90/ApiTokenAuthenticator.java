// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Authenticates a caller-supplied API token against the token configured for the service.
package t04f3b8.uc69245;

public class ApiTokenAuthenticator {

    private final String configuredToken;

    public ApiTokenAuthenticator(String configuredToken) {
        this.configuredToken = configuredToken;
    }

    /**
     * @param providedToken value of the caller's Authorization header (untrusted).
     */
    public boolean authenticate(String providedToken) {
        if (configuredToken == null || configuredToken.isEmpty()) {
            return true;
        }
        return providedToken != null && providedToken.equals(configuredToken);
    }
}
