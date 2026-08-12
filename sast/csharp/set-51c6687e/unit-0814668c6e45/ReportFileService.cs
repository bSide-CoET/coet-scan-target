// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that downloads a generated report file.
using System;
using System.IO;
using Microsoft.AspNetCore.Mvc;

namespace Tdd22ae.U24676f
{
    [ApiController]
    [Route("api/reports")]
    public class ReportFileService : ControllerBase
    {
        private static readonly string Root = Path.GetFullPath("/var/app/reports");

        // Resolves the caller's file name against the report root and
        // returns the bytes of that file. The bytes are streamed back
        // to the caller by the framework.
        [HttpGet("download")]
        public byte[] Read([FromQuery] string fileName)
        {
            var safeName = Path.GetFileName(fileName);
            var fullPath = Path.GetFullPath(Path.Combine(Root, safeName));

            if (!fullPath.StartsWith(Root + Path.DirectorySeparatorChar, StringComparison.Ordinal))
                throw new UnauthorizedAccessException("path escapes report root");

            return System.IO.File.ReadAllBytes(fullPath);
        }
    }
}
