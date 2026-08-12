// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that fetches a remote page so the UI can render a link preview.
package t8a8164.udc42d6;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LinkPreviewService {

    private final HttpClient client =
            HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();

    @GetMapping("/api/preview")
    public String preview(@RequestParam("url") String url)
            throws IOException, InterruptedException {
        URI target = URI.create(url);
        HttpRequest request = HttpRequest.newBuilder(target).GET().build();
        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}
