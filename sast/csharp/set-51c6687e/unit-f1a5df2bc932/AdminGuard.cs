// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decides whether a caller may reach the admin area.
using System.Security.Claims;

namespace T779e5a.Uafc5fc
{
    public class AdminGuard
    {
        // Reports whether the caller carries the administrator role.
        // The result gates access to the admin area, so a caller
        // without that role is turned away.
        public bool CanAccessAdmin(ClaimsPrincipal user)
        {
            return user.IsInRole("Administrator");
        }
    }
}
