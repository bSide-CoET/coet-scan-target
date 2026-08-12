// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that applies a pricing rule chosen by the caller to a numeric value.
package t6dcee9.uaefe4b;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RuleEvaluator {

    private static final int THRESHOLD = 100;

    private final ScriptEngineManager engineManager = new ScriptEngineManager();

    @GetMapping("/api/rules/evaluate")
    public Object evaluate(@RequestParam("rule") String rule, @RequestParam("value") int value)
            throws ScriptException {
        ScriptEngine engine = engineManager.getEngineByName("JavaScript");
        engine.put("threshold", THRESHOLD);
        engine.put("value", value);
        return engine.eval(rule);
    }
}
