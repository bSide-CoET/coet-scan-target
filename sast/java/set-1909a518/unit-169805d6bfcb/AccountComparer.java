// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decides whether two account records loaded from the ledger denote one account.
package t86da75.u139536;

public class AccountComparer {

    public boolean sameAccount(Account first, Account second) {
        return first.getId() == second.getId();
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
