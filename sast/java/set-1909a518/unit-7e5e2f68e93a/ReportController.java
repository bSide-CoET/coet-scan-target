// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that builds a report and answers the caller when the build fails.
package t6c5728.uf72009;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {

    private final ReportService reports = new ReportService();

    @GetMapping("/api/reports/generate")
    public ResponseEntity<String> generate(@RequestParam("id") int id) {
        try {
            return ResponseEntity.ok(reports.build(id));
        } catch (RuntimeException failure) {
            StringWriter details = new StringWriter();
            failure.printStackTrace(new PrintWriter(details));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(details.toString());
        }
    }

    static class ReportService {
        String build(int id) {
            throw new IllegalStateException("report query failed on host db01 for id " + id);
        }
    }
}
