// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the greeting line shown at the top of the account page.
package t46124f.u1d2888;

public class Greeter {

    public String greeting(User user) {
        if (user == null) {
            log("greeting requested without a user");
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
