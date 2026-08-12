// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Diagnostics endpoint that pings a host and returns the raw command output.
package td4a872.ue3579a;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingService {

    private static final Pattern HOSTNAME = Pattern.compile("^[A-Za-z0-9][A-Za-z0-9.-]{0,252}$");

    @GetMapping("/api/net/ping")
    public String ping(@RequestParam("host") String host) throws IOException {
        if (!HOSTNAME.matcher(host).matches()) {
            throw new IllegalArgumentException("host is not a valid hostname");
        }
        ProcessBuilder builder = new ProcessBuilder("/bin/ping", "-c", "1", host);
        builder.redirectErrorStream(true);
        Process process = builder.start();
        try (InputStream output = process.getInputStream()) {
            return new String(output.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
