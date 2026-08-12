// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Login callback that returns the user to where they came from.
using Microsoft.AspNetCore.Mvc;

namespace T9a73d0.Ubd3999
{
    public class AccountController : Controller
    {
        [HttpGet]
        public IActionResult LoginCallback()
        {
            var returnUrl = Request.Query["returnUrl"].ToString();
            // Send the browser on to the requested return URL.
            return Redirect(returnUrl);
        }
    }
}
