// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that evaluates an expression supplied by the caller.
using System.Data;
using Microsoft.AspNetCore.Mvc;

namespace T1e748a.U9ce558
{
    [ApiController]
    [Route("api/eval")]
    public class ScriptEvaluator : ControllerBase
    {
        // Evaluates the caller's expression and returns the result.
        [HttpGet("run")]
        public object Evaluate([FromQuery] string userExpression)
        {
            using var table = new DataTable();
            // Compute the expression and return its value.
            return table.Compute(userExpression, string.Empty);
        }
    }
}
