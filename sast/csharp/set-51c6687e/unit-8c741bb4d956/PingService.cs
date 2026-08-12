// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that pings a host and returns the command output.
using System.Diagnostics;
using System.Net;
using Microsoft.AspNetCore.Mvc;

namespace T375499.U338b7a
{
    [ApiController]
    [Route("api/ping")]
    public class PingService : ControllerBase
    {
        [HttpGet("run")]
        public string Ping([FromQuery] string host)
        {
            if (!IPAddress.TryParse(host, out _) && !IsValidHostName(host))
            {
                return "invalid host";
            }
            var psi = new ProcessStartInfo
            {
                FileName = "ping",
                RedirectStandardOutput = true,
                UseShellExecute = false
            };
            // Build the argument line the process is started with.
            psi.ArgumentList.Add("-c");
            psi.ArgumentList.Add("4");
            psi.ArgumentList.Add(host);
            using var process = Process.Start(psi);
            return process.StandardOutput.ReadToEnd();
        }

        private static bool IsValidHostName(string host)
        {
            return System.Uri.CheckHostName(host) != System.UriHostNameType.Unknown;
        }
    }
}
