// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that evaluates an expression supplied by the caller.
using System.Threading.Tasks;
using Microsoft.CodeAnalysis.CSharp.Scripting;
using Microsoft.AspNetCore.Mvc;

namespace T1e7a67.U850aff
{
    [ApiController]
    [Route("api/eval")]
    public class ScriptEvaluator : ControllerBase
    {
        // Evaluates the caller's expression and returns the result.
        [HttpGet("run")]
        public async Task<object> Evaluate([FromQuery] string userExpression)
        {
            // Compute the expression and return its value.
            return await CSharpScript.EvaluateAsync(userExpression);
        }
    }
}
