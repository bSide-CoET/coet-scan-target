// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that finishes the login round trip and sends the browser onward.
package t66eebe.u8b69b5;

import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    @GetMapping("/api/login/callback")
    public ResponseEntity<Void> loginCallback(@RequestParam("returnUrl") String returnUrl) {
        URI destination = URI.create(returnUrl);
        return ResponseEntity.status(HttpStatus.FOUND).location(destination).build();
    }
}
