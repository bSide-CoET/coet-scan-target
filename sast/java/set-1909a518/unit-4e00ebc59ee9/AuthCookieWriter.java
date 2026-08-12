// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Writes the authentication cookie onto the response once a login succeeds.
package t972361.ufc5cd7;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

public class AuthCookieWriter {

    public void write(HttpServletResponse response, String authToken) {
        Cookie cookie = new Cookie("AUTH", authToken);
        cookie.setPath("/");
        cookie.setSecure(true);
        cookie.setHttpOnly(true);
        cookie.setMaxAge(3600);
        response.addCookie(cookie);
    }
}
