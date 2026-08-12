// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that downloads a generated report file.
using System.IO;
using Microsoft.AspNetCore.Mvc;

namespace Td6d63a.U25e082
{
    [ApiController]
    [Route("api/reports")]
    public class ReportFileService : ControllerBase
    {
        private const string Root = "/var/app/reports";

        // Resolves the caller's file name against the report root and
        // returns the bytes of that file. The bytes are streamed back
        // to the caller by the framework.
        [HttpGet("download")]
        public byte[] Read([FromQuery] string fileName)
        {
            var fullPath = Path.Combine(Root, fileName);
            return System.IO.File.ReadAllBytes(fullPath);
        }
    }
}
