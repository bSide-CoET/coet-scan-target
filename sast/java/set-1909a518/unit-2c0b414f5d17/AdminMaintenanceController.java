// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Administrative endpoint that flushes a named region of the application cache.
package tbe0367.u1f388d;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminMaintenanceController {

    private final MaintenanceService service = new MaintenanceService();

    @PostMapping("/admin/maintenance/flush-cache")
    public String flushCache(@RequestParam("scope") String scope, HttpServletRequest request) {
        service.flushCache(scope);
        return "flushed:" + scope;
    }

    static class MaintenanceService {
        void flushCache(String scope) {
            // Evicts every entry under the given scope.
        }
    }
}
