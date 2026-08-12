// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Writes the session identifier to the client as a cookie.
using Microsoft.AspNetCore.Http;

namespace T4d93cb.U79f953
{
    public class SessionCookieWriter
    {
        public void Write(HttpResponse response, string sessionId)
        {
            var options = new CookieOptions
            {
                // Attributes applied to the session cookie.
                Secure = true,
                HttpOnly = true,
                SameSite = SameSiteMode.Strict
            };
            response.Cookies.Append("SESSIONID", sessionId, options);
        }
    }
}
