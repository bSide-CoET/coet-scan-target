// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Writes the session identifier to the client as a cookie.
using Microsoft.AspNetCore.Http;

namespace Ta16cff.U1ea250
{
    public class SessionCookieWriter
    {
        public void Write(HttpResponse response, string sessionId)
        {
            var options = new CookieOptions
            {
                // Attributes applied to the session cookie.
                Secure = false,
                HttpOnly = false
            };
            response.Cookies.Append("SESSIONID", sessionId, options);
        }
    }
}
