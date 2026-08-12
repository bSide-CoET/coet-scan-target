// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that prices a cart line and returns the amount the payment gateway charges.
package t413858.ub2e38e;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PurchaseTotalCalculator {

    private static final int UNIT_PRICE_CENTS = 4999;

    private static final int MAX_QUANTITY = 1000;

    // The caller picks the quantity; the result is billed as-is by the gateway.
    @GetMapping("/api/cart/total")
    public int totalCents(@RequestParam("quantity") int quantity) {
        if (quantity < 0 || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("quantity is outside the accepted range");
        }
        int total = Math.multiplyExact(UNIT_PRICE_CENTS, quantity);
        return total;
    }
}
