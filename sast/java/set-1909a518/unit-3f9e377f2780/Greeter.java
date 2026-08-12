// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the greeting line shown at the top of the account page.
package tb8e876.ue73c56;

public class Greeter {

    public String greeting(User user) {
        if (user == null) {
            log("greeting requested without a user");
            return "Hello, guest";
        }
        return "Hello, " + user.getName();
    }

    private void log(String message) {
        System.out.println(message);
    }

    static class User {
        private final String name;

        User(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }
    }
}
