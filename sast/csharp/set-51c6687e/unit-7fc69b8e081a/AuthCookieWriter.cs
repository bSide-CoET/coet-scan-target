// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Writes the authentication token to the client as a cookie.
using Microsoft.AspNetCore.Http;

namespace Tb98626.Ud3e83a
{
    public class AuthCookieWriter
    {
        // Cookie attributes applied when the AUTH cookie is issued.
        // The token value itself is written unchanged.
        // Attribute values come from the application's cookie policy.
        public void Write(HttpResponse response, string authToken)
        {
            var options = new CookieOptions
            {
                Secure = true,
                HttpOnly = true,
                SameSite = SameSiteMode.Strict
            };
            response.Cookies.Append("AUTH", authToken, options);
        }
    }
}
