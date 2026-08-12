// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns the contents of a stored document.
using System.IO;
using Microsoft.AspNetCore.Mvc;

namespace T2f601f.U34b094
{
    [ApiController]
    [Route("api/documents")]
    public class DocumentReader : ControllerBase
    {
        private const string BaseDir = "/var/app/documents";

        [HttpGet("read")]
        public string Read([FromQuery] string fileName)
        {
            // Resolve the requested file name against the document
            // directory.
            var fullPath = Path.Combine(BaseDir, fileName);
            return System.IO.File.ReadAllText(fullPath);
        }
    }
}
