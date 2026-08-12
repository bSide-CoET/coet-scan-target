// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that fetches a URL to build a link preview.
using System;
using System.Net.Http;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Mvc;

namespace Ta89b89.U3353ed
{
    [ApiController]
    [Route("api/preview")]
    public class LinkPreviewService : ControllerBase
    {
        private readonly HttpClient _client = new HttpClient();
        private static readonly string[] AllowedHosts = { "api.partner.com", "cdn.partner.com" };

        [HttpGet("fetch")]
        public async Task<string> Fetch([FromQuery] string userSuppliedUrl)
        {
            if (!Uri.TryCreate(userSuppliedUrl, UriKind.Absolute, out var uri) ||
                uri.Scheme != Uri.UriSchemeHttps ||
                Array.IndexOf(AllowedHosts, uri.Host) < 0)
            {
                throw new InvalidOperationException("URL is not permitted");
            }
            // Issue the outbound request for the supplied URL and
            // return the body it responds with.
            var response = await _client.GetAsync(uri);
            return await response.Content.ReadAsStringAsync();
        }
    }
}
