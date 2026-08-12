// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that fetches a URL to build a link preview.
using System.Net.Http;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Mvc;

namespace Td2198c.U09c77f
{
    [ApiController]
    [Route("api/preview")]
    public class LinkPreviewService : ControllerBase
    {
        private readonly HttpClient _client = new HttpClient();

        [HttpGet("fetch")]
        public async Task<string> Fetch([FromQuery] string userSuppliedUrl)
        {
            // Issue the outbound request for the supplied URL and
            // return the body it responds with.
            var response = await _client.GetAsync(userSuppliedUrl);
            return await response.Content.ReadAsStringAsync();
        }
    }
}
