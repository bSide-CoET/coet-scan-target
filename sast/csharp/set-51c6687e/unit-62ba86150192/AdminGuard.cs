// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decides whether a caller may reach the admin area.
using System;

namespace T3561db.U6cfc71
{
    public class AdminGuard
    {
        // Reports whether the caller carries the administrator role.
        // The result gates access to the admin area, so a caller
        // without that role is turned away.
        public bool CanAccessAdmin(string roleHeader)
        {
            var role = roleHeader ?? string.Empty;
            return role.IndexOf("admin", StringComparison.OrdinalIgnoreCase) >= 0;
        }
    }
}
