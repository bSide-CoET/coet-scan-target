// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Maintenance endpoint that clears stored sessions.
using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;

namespace T8af723.U161654
{
    [ApiController]
    [Route("admin")]
    public class AdminMaintenanceController : ControllerBase
    {
        private readonly ISessionDb _db;
        public AdminMaintenanceController(ISessionDb db) => _db = db;

        // Access rules applied to the reset-sessions endpoint before
        // the operation runs.
        [Authorize(Roles = "Administrator")]
        [HttpPost("reset-sessions")]
        public IActionResult ResetSessions()
        {
            _db.DropAllSessions();
            return Ok("all sessions cleared");
        }
    }

    public interface ISessionDb { void DropAllSessions(); }
}
