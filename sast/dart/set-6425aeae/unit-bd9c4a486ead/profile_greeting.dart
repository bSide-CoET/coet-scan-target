// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the greeting line shown at the top of the profile screen from the account the
// session cache holds, which is null until the first successful sign-in.
class Account {
  Account(this.displayName);
  final String displayName;
}

String greeting(Account? account) {
  if (account == null) {
    _reportMissingAccount();
    return 'Hello, there';
  }
  return 'Hello, ${account.displayName}';
}

void _reportMissingAccount() {
  // telemetry hook
}
