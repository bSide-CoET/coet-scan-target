// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// State-changing profile endpoint plus the HTTP security chain that guards it.
package tfc6322.ua5b7f3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {

    @PostMapping("/api/profile/email")
    public String changeEmail(@RequestParam("email") String email) {
        return "contact address updated to " + email;
    }
}

@Configuration
class ProfileSecurityConfig {

    @Bean
    SecurityFilterChain profileFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse()))
                .authorizeHttpRequests(requests -> requests.anyRequest().authenticated());
        return http.build();
    }
}
