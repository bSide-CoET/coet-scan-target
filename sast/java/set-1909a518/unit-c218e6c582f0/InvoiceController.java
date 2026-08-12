// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns a single invoice selected by its numeric identifier.
package t3b3dd2.uf221a9;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class InvoiceController {

    private final InvoiceRepository repository = new InvoiceRepository();

    @GetMapping("/invoices/{id}")
    public String getInvoice(@PathVariable("id") long id, HttpServletRequest request) {
        Object caller = request.getSession(true).getAttribute("userId");
        if (caller == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        if (!repository.ownerOf(id).equals(caller)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return repository.findById(id);
    }

    static class InvoiceRepository {
        String findById(long id) {
            return "invoice-" + id;
        }

        String ownerOf(long id) {
            return "user-" + id;
        }
    }
}
