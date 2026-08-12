// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists the signed-in user's credentials in the app support directory so the client
// can re-authenticate silently on the next launch.
import 'dart:convert';
import 'dart:io';

class CredentialStore {
  CredentialStore(this.supportDirectory);
  final String supportDirectory;

  Future<void> save(String username, String password) async {
    final file = File('$supportDirectory/credentials.json');
    final record = <String, String>{'username': username, 'password': password};
    await file.writeAsString(jsonEncode(record));
  }

  Future<String> load() async {
    return File('$supportDirectory/credentials.json').readAsString();
  }
}
