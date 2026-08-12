// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decides whether two account records loaded from different caches describe the same
// account, so the merge step can drop the duplicate.
class Account {
  Account(this.id, this.displayName);
  final String id;
  final String displayName;
}

bool sameAccount(Account a, Account b) {
  return identical(a, b);
}
