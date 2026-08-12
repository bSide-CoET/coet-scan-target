// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that renders a personalised HTML greeting page.
package td94b42.u482358;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping(value = "/api/greeting", produces = MediaType.TEXT_HTML_VALUE)
    public String greet(@RequestParam("name") String name) {
        String heading = "<h1>Hello, " + name + "</h1>";
        return "<html><body>" + heading + "<p>Welcome back.</p></body></html>";
    }
}
