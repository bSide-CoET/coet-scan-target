// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that exports the full salary table for the finance back office.
package t5f818a.uc37161;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class PayrollController {

    private final PayrollRepository repository = new PayrollRepository();

    @GetMapping("/payroll/salaries")
    public String exportSalaries(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        if (!"PAYROLL_ADMIN".equals(session.getAttribute("role"))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return repository.exportAll();
    }

    static class PayrollRepository {
        String exportAll() {
            return "employee,salary";
        }
    }
}
