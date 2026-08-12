// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that serves a confidential document to administrators.
package tf154fd.u4640e2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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
        HttpSession session = request.getSession(false);
        Object grantedRole = session == null ? null : session.getAttribute("role");
        if (!"admin".equals(grantedRole)) {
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
