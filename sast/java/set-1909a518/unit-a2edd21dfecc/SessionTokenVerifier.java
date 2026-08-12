// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reads the subject claim out of the compact JWT presented by an API caller.
package t9b3d53.u371700;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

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
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(signingKey, "HmacSHA256"));
        byte[] expected = mac.doFinal((parts[0] + "." + parts[1]).getBytes(StandardCharsets.US_ASCII));
        if (!MessageDigest.isEqual(expected, Base64.getUrlDecoder().decode(parts[2]))) {
            throw new SecurityException("token signature does not match");
        }
        byte[] payload = Base64.getUrlDecoder().decode(parts[1]);
        JsonNode claims = MAPPER.readTree(new String(payload, StandardCharsets.UTF_8));
        return claims.path("sub").asText();
    }
}
