// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Diagnostics endpoint that pings a host and returns the raw command output.
package tb15322.u4f7eb8;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingService {

    @GetMapping("/api/net/ping")
    public String ping(@RequestParam("host") String host) throws IOException {
        String commandLine = "ping -c 1 " + host;
        ProcessBuilder builder = new ProcessBuilder("/bin/sh", "-c", commandLine);
        builder.redirectErrorStream(true);
        Process process = builder.start();
        try (InputStream output = process.getInputStream()) {
            return new String(output.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
