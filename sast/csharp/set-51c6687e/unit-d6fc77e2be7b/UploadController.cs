// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that stores an uploaded file on the server.
using System.IO;
using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;

namespace T81bd38.Ue1e28c
{
    [ApiController]
    [Route("api/upload")]
    public class UploadController : ControllerBase
    {
        private readonly string _uploadRoot = "/var/www/uploads";
        private static readonly string[] Allowed = { ".png", ".jpg", ".pdf" };

        [HttpPost]
        public async Task<IActionResult> Save([FromForm] IFormFile file)
        {
            var ext = Path.GetExtension(file.FileName).ToLowerInvariant();
            if (System.Array.IndexOf(Allowed, ext) < 0)
            {
                return BadRequest("file type not allowed");
            }
            // Name the stored file before writing it to the upload root.
            var safeName = System.Guid.NewGuid().ToString("N") + ext;
            var dest = Path.Combine(_uploadRoot, safeName);
            using var stream = new FileStream(dest, FileMode.Create);
            await file.CopyToAsync(stream);
            return Ok();
        }
    }
}
