// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that renders a preview of a transactional e-mail for one customer.
package tad9d98.ua3e8d1;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailRenderer {

    private static final Map<String, String> TEMPLATES = Map.of(
            "shipped", "Hello ${customer}, your order has shipped.",
            "delayed", "Hello ${customer}, your order is running late.");

    private final Configuration configuration;

    public EmailRenderer(Configuration configuration) {
        this.configuration = configuration;
    }

    @PostMapping("/api/email/preview")
    public String render(@RequestParam("template") String requestedTemplate,
            @RequestParam("customer") String customer) throws IOException, TemplateException {
        Map<String, Object> model = Map.of("customer", customer);
        String source = TEMPLATES.get(requestedTemplate);
        if (source == null) {
            throw new IllegalArgumentException("template is not one of the published templates");
        }
        Template template = new Template("preview", new StringReader(source), configuration);
        StringWriter rendered = new StringWriter();
        template.process(model, rendered);
        return rendered.toString();
    }
}
