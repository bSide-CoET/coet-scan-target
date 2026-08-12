// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that pings a host and returns the command output.
using System.Diagnostics;
using Microsoft.AspNetCore.Mvc;

namespace Tf2e5ff.Udb13da
{
    [ApiController]
    [Route("api/ping")]
    public class PingService : ControllerBase
    {
        [HttpGet("run")]
        public string Ping([FromQuery] string host)
        {
            var psi = new ProcessStartInfo
            {
                FileName = "cmd.exe",
                RedirectStandardOutput = true,
                UseShellExecute = false
            };
            // Build the argument line the process is started with.
            psi.Arguments = "/c ping " + host;
            using var process = Process.Start(psi);
            return process.StandardOutput.ReadToEnd();
        }
    }
}
