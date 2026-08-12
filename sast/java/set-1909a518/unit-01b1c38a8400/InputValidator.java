// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that checks a submitted comma-separated tag list before it is stored.
package t0feadf.u7c7dcc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InputValidator {

    @GetMapping("/api/tags/validate")
    public boolean isValid(@RequestParam("tags") String tags) {
        String candidate = tags.trim();
        boolean wellFormed = candidate.matches("^(\\w+,?)+$");
        return wellFormed;
    }
}
