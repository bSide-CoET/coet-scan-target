// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the HttpClient used for outbound API calls.
using System.Net.Http;

namespace T59ae1b.Ua1fe4e
{
    public class ApiClientFactory
    {
        public HttpClient Create()
        {
            // TLS settings the handler applies to outbound calls.
            var handler = new HttpClientHandler();
            return new HttpClient(handler);
        }
    }
}
