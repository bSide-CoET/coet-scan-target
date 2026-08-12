// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that prices a cart line and returns the amount the payment gateway charges.
package t73d303.u2e7a78;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PurchaseTotalCalculator {

    private static final int UNIT_PRICE_CENTS = 4999;

    // The caller picks the quantity; the result is billed as-is by the gateway.
    @GetMapping("/api/cart/total")
    public int totalCents(@RequestParam("quantity") int quantity) {
        int total = UNIT_PRICE_CENTS * quantity;
        return total;
    }
}
