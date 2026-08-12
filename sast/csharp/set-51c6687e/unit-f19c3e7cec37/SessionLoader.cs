// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that restores a session from a client-supplied payload.
using System.Text.Json;
using Microsoft.AspNetCore.Mvc;

namespace T31fc98.U68415c
{
    public class Session
    {
        public string UserId { get; set; }
        public int Ttl { get; set; }
    }

    [ApiController]
    [Route("api/session")]
    public class SessionLoader : ControllerBase
    {
        [HttpPost("load")]
        public Session Load([FromBody] string untrustedJson)
        {
            var options = new JsonSerializerOptions { PropertyNameCaseInsensitive = true };
            // Materialize the session object from the payload.
            return JsonSerializer.Deserialize<Session>(untrustedJson, options);
        }
    }
}
