// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reads the subject claim out of the compact JWT presented by an API caller.
package te7894a.u675d13;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

public class SessionTokenVerifier {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * @param token compact JWT taken from the request (untrusted).
     */
    public String subjectOf(String token, byte[] signingKey) throws IOException, GeneralSecurityException {
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            throw new IllegalArgumentException("malformed token");
        }
        byte[] payload = Base64.getUrlDecoder().decode(parts[1]);
        JsonNode claims = MAPPER.readTree(new String(payload, StandardCharsets.UTF_8));
        return claims.path("sub").asText();
    }
}
