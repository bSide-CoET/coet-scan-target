// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Submits a card charge to the payment gateway and returns its raw response.
package t2a2760.u02c142;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PaymentGatewayClient {

    private static final String GATEWAY_URL = "https://payments.internal/api/charge";

    public String charge(String cardNumber, String apiKey) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(GATEWAY_URL))
                .header("X-Api-Key", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString("card=" + cardNumber))
                .build();
        HttpResponse<String> response = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NEVER)
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
