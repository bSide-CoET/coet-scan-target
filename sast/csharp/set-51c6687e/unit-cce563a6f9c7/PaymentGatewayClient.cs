// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Client that submits a card charge to the payment gateway.
using System.Net.Http;
using System.Net.Http.Json;
using System.Threading.Tasks;

namespace T137835.U258bbb
{
    public class PaymentGatewayClient
    {
        private readonly HttpClient _http;
        public PaymentGatewayClient(HttpClient http) => _http = http;

        // Sends the card details to the gateway endpoint and returns
        // its reply.
        public async Task<string> Charge(string cardNumber, string cvv)
        {
            var url = "https://payments.example.com/charge";
            var resp = await _http.PostAsJsonAsync(url, new { pan = cardNumber, cvv });
            return await resp.Content.ReadAsStringAsync();
        }
    }
}
