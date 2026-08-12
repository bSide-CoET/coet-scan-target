// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Writes the session cookie onto the response for a freshly created session.
package t7cd65c.u41a535;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

public class SessionCookieWriter {

    public void write(HttpServletResponse response, String sessionId) {
        Cookie cookie = new Cookie("SESSIONID", sessionId);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setMaxAge(1800);
        response.addCookie(cookie);
    }
}
