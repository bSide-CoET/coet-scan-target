// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns an HTML greeting for the given name.
using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using System.Threading.Tasks;

namespace Tba1876.U3e24c9
{
    [ApiController]
    [Route("api/greeting")]
    public class GreetingHandler : ControllerBase
    {
        [HttpGet("hello")]
        public async Task Handle([FromQuery] string name)
        {
            Response.ContentType = "text/html";
            // Write the greeting markup to the response body.
            await Response.WriteAsync("<h1>Hello, " + name + "!</h1>");
        }
    }
}
