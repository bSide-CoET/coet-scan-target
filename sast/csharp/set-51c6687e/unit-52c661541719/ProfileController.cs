// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that updates the signed-in user's e-mail address.
using Microsoft.AspNetCore.Mvc;

namespace T614e67.U44d9bc
{
    public class ProfileController : Controller
    {
        // Attributes and filters applied to the POST handler.
        [HttpPost]
        [ValidateAntiForgeryToken]
        public IActionResult ChangeEmail(string newEmail)
        {
            var userId = HttpContext.Session.GetString("uid");
            UserService.UpdateEmail(userId, newEmail);
            return Ok();
        }
    }

    static class UserService
    {
        public static void UpdateEmail(string id, string email) { }
    }
}
