// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that serves a confidential document to administrators.
package t484c55.u18b953;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ConfidentialDocumentController {

    private final DocumentStore store = new DocumentStore();

    @GetMapping("/documents/confidential")
    public String read(@RequestHeader(value = "X-User-Role", defaultValue = "guest") String role,
                       HttpServletRequest request) {
        if (!"admin".equalsIgnoreCase(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return store.readConfidential();
    }

    static class DocumentStore {
        String readConfidential() {
            return "quarterly-forecast";
        }
    }
}
