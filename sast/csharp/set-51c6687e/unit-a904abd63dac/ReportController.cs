// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that generates a report for the given id.
using System;
using Microsoft.AspNetCore.Mvc;
using Microsoft.Extensions.Logging;

namespace Tcf64a0.U5abb91
{
    public class ReportController : Controller
    {
        private readonly ILogger<ReportController> _logger;

        public ReportController(ILogger<ReportController> logger)
        {
            _logger = logger;
        }

        [HttpGet]
        public IActionResult Generate(int id)
        {
            try
            {
                return Ok(ReportService.Build(id));
            }
            catch (Exception ex)
            {
                // Handle the failure and produce the error response.
                _logger.LogError(ex, "report generation failed for {Id}", id);
                return StatusCode(500, "An internal error occurred.");
            }
        }
    }

    static class ReportService
    {
        public static object Build(int id) => throw new Exception("db down at host db01");
    }
}
