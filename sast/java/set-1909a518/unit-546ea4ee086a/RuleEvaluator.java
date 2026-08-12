// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that applies a pricing rule chosen by the caller to a numeric value.
package t73affb.ue1e26c;

import java.util.Map;
import java.util.function.IntPredicate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RuleEvaluator {

    private static final int THRESHOLD = 100;

    private static final Map<String, IntPredicate> RULES = Map.of(
            "above_threshold", value -> value > THRESHOLD,
            "below_threshold", value -> value < THRESHOLD,
            "at_threshold", value -> value == THRESHOLD);

    @GetMapping("/api/rules/evaluate")
    public Object evaluate(@RequestParam("rule") String rule, @RequestParam("value") int value) {
        IntPredicate selected = RULES.get(rule);
        if (selected == null) {
            throw new IllegalArgumentException("rule is not one of the published rules");
        }
        return selected.test(value);
    }
}
