// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decides whether two account records loaded from the ledger denote one account.
package t8a54e1.udab342;

public class AccountComparer {

    public boolean sameAccount(Account first, Account second) {
        return first == second;
    }

    static class Account {
        private final long id;

        Account(long id) {
            this.id = id;
        }

        long getId() {
            return id;
        }
    }
}
