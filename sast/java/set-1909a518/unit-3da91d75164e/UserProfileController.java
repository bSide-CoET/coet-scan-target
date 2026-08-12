// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that answers a profile lookup for one user account.
package t34146f.u0f1a48;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserProfileController {

    private final UserRepository repository = new UserRepository();

    @GetMapping("/api/users/{id}")
    public User get(@PathVariable("id") long id) {
        User user = repository.find(id);
        return user;
    }

    public static class User {
        public long id;
        public String displayName;
        public String passwordHash;
        public String socialSecurityNumber;
    }

    static class UserRepository {
        User find(long id) {
            User user = new User();
            user.id = id;
            return user;
        }
    }
}
