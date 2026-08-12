// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists the signed-in user's credentials in the app support directory so the client
// can re-authenticate silently on the next launch.
import 'dart:convert';
import 'dart:io';

import 'package:encrypt/encrypt.dart';

class CredentialStore {
  CredentialStore(this.supportDirectory, this.deviceKey);
  final String supportDirectory;
  final Key deviceKey;

  Future<void> save(String username, String password) async {
    final file = File('$supportDirectory/credentials.json');
    final record = <String, String>{'username': username, 'password': password};
    final iv = IV.fromSecureRandom(12);
    final encrypter = Encrypter(AES(deviceKey, mode: AESMode.gcm));
    final sealed = encrypter.encrypt(jsonEncode(record), iv: iv);
    await file.writeAsString(
      jsonEncode(<String, String>{'iv': iv.base64, 'data': sealed.base64}),
    );
  }

  Future<String> load() async {
    return File('$supportDirectory/credentials.json').readAsString();
  }
}
