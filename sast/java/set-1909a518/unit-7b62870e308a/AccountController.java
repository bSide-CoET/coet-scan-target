// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that finishes the login round trip and sends the browser onward.
package t009ddf.u6bd0e1;

import java.net.URI;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private static final Set<String> ALLOWED_TARGETS = Set.of("/dashboard", "/profile", "/orders");

    private static final String DEFAULT_TARGET = "/dashboard";

    @GetMapping("/api/login/callback")
    public ResponseEntity<Void> loginCallback(@RequestParam("returnUrl") String returnUrl) {
        URI destination =
                URI.create(ALLOWED_TARGETS.contains(returnUrl) ? returnUrl : DEFAULT_TARGET);
        return ResponseEntity.status(HttpStatus.FOUND).location(destination).build();
    }
}
