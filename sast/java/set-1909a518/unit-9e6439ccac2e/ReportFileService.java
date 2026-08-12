// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that exports a rendered report body to the report spool directory.
package td9b0e8.u1a6b5f;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportFileService {

    private static final String ROOT = "/var/app/reports";

    @PostMapping("/api/reports/export")
    public String export(@RequestParam("fileName") String fileName,
            @RequestParam("body") String body) throws IOException {
        Path destination = Paths.get(ROOT, fileName);
        Files.writeString(destination, body, StandardCharsets.UTF_8);
        return destination.toString();
    }
}
