// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that restores a session from a client-supplied payload.
using System.IO;
using System.Runtime.Serialization.Formatters.Binary;
using Microsoft.AspNetCore.Mvc;

namespace T4528b0.Uba4276
{
    [ApiController]
    [Route("api/session")]
    public class SessionLoader : ControllerBase
    {
        [HttpPost("load")]
        public object Load([FromBody] byte[] untrustedPayload)
        {
            var formatter = new BinaryFormatter();
            using var stream = new MemoryStream(untrustedPayload);
            // Materialize the session object from the payload.
            return formatter.Deserialize(stream);
        }
    }
}
