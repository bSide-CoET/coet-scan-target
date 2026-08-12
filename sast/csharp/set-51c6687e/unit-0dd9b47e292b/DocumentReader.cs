// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns the contents of a stored document.
using System.IO;
using Microsoft.AspNetCore.Mvc;

namespace Tb84f12.U650d14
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
            var baseFull = Path.GetFullPath(BaseDir + Path.DirectorySeparatorChar);
            var candidate = Path.GetFullPath(Path.Combine(baseFull, fileName));
            if (!candidate.StartsWith(baseFull, System.StringComparison.Ordinal))
            {
                throw new System.UnauthorizedAccessException("path escapes base directory");
            }
            return System.IO.File.ReadAllText(candidate);
        }
    }
}
