// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the HttpClient used for outbound API calls.
using System.Net.Http;

namespace Tb8a1de.U974662
{
    public class ApiClientFactory
    {
        public HttpClient Create()
        {
            var handler = new HttpClientHandler();
            // TLS settings the handler applies to outbound calls.
            handler.ServerCertificateCustomValidationCallback = (m, c, ch, e) => true;
            return new HttpClient(handler);
        }
    }
}
