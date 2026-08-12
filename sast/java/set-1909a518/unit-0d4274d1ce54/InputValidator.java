// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that checks a submitted comma-separated tag list before it is stored.
package tbf55c6.ua8d538;

import java.util.regex.Pattern;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InputValidator {

    private static final int MAX_LENGTH = 256;

    private static final Pattern TAG_LIST = Pattern.compile("^\\w+(,\\w+)*$");

    @GetMapping("/api/tags/validate")
    public boolean isValid(@RequestParam("tags") String tags) {
        String candidate = tags.trim();
        boolean wellFormed =
                candidate.length() <= MAX_LENGTH && TAG_LIST.matcher(candidate).matches();
        return wellFormed;
    }
}
