// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that generates a report for the given id.
using System;
using Microsoft.AspNetCore.Mvc;

namespace T0bd5e4.Ud62a47
{
    public class ReportController : Controller
    {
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
                return StatusCode(500, ex.ToString());
            }
        }
    }

    static class ReportService
    {
        public static object Build(int id) => throw new Exception("db down at host db01");
    }
}
