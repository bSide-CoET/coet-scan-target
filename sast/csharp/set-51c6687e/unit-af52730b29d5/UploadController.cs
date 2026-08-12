// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that stores an uploaded file on the server.
using System.IO;
using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;

namespace T85a737.U81c679
{
    [ApiController]
    [Route("api/upload")]
    public class UploadController : ControllerBase
    {
        private readonly string _uploadRoot = "/var/www/uploads";

        [HttpPost]
        public async Task<IActionResult> Save([FromForm] IFormFile file)
        {
            // Name the stored file before writing it to the upload root.
            var dest = Path.Combine(_uploadRoot, file.FileName);
            using var stream = new FileStream(dest, FileMode.Create);
            await file.CopyToAsync(stream);
            return Ok();
        }
    }
}
