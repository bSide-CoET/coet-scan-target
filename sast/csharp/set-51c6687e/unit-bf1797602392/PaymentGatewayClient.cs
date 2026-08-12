// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Client that submits a card charge to the payment gateway.
using System.Net.Http;
using System.Threading.Tasks;

namespace Te94c8a.Ueeda40
{
    public class PaymentGatewayClient
    {
        private readonly HttpClient _http;
        public PaymentGatewayClient(HttpClient http) => _http = http;

        // Sends the card details to the gateway endpoint and returns
        // its reply.
        public async Task<string> Charge(string cardNumber, string cvv)
        {
            var url = "http://payments.example.com/charge?pan=" + cardNumber + "&cvv=" + cvv;
            return await _http.GetStringAsync(url);
        }
    }
}
