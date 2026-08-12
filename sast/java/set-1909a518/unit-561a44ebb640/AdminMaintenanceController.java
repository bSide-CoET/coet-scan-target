// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Administrative endpoint that flushes a named region of the application cache.
package t36bc1c.u333188;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AdminMaintenanceController {

    private final MaintenanceService service = new MaintenanceService();

    @PostMapping("/admin/maintenance/flush-cache")
    public String flushCache(@RequestParam("scope") String scope, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        service.flushCache(scope);
        return "flushed:" + scope;
    }

    static class MaintenanceService {
        void flushCache(String scope) {
            // Evicts every entry under the given scope.
        }
    }
}
