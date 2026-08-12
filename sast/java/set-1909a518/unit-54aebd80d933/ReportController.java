// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that builds a report and answers the caller when the build fails.
package t57bb9d.ubcee89;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {

    private static final Logger LOGGER = Logger.getLogger(ReportController.class.getName());

    private final ReportService reports = new ReportService();

    @GetMapping("/api/reports/generate")
    public ResponseEntity<String> generate(@RequestParam("id") int id) {
        try {
            return ResponseEntity.ok(reports.build(id));
        } catch (RuntimeException failure) {
            LOGGER.log(Level.SEVERE, "report generation failed for id " + id, failure);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("The report could not be generated.");
        }
    }

    static class ReportService {
        String build(int id) {
            throw new IllegalStateException("report query failed on host db01 for id " + id);
        }
    }
}
