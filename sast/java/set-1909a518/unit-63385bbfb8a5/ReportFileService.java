// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that exports a rendered report body to the report spool directory.
package tc5abab.u4d8f35;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Pattern;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportFileService {

    private static final String ROOT = "/var/app/reports";

    private static final Pattern REPORT_NAME = Pattern.compile("^[A-Za-z0-9_-]{1,64}\\.csv$");

    @PostMapping("/api/reports/export")
    public String export(@RequestParam("fileName") String fileName,
            @RequestParam("body") String body) throws IOException {
        Path bareName = Paths.get(fileName).getFileName();
        if (bareName == null || !REPORT_NAME.matcher(bareName.toString()).matches()) {
            throw new IllegalArgumentException("report name is not accepted");
        }
        Path root = Paths.get(ROOT).toAbsolutePath().normalize();
        Path destination = root.resolve(bareName).normalize();
        if (!destination.startsWith(root)) {
            throw new IllegalArgumentException("resolved path leaves the report spool");
        }
        Files.writeString(destination, body, StandardCharsets.UTF_8);
        return destination.toString();
    }
}
