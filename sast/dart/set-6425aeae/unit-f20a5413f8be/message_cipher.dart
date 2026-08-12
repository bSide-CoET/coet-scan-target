// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Encrypts an outbound chat message body before it is queued for delivery. The plaintext
// is whatever the user typed.
import 'package:encrypt/encrypt.dart';

String sealMessage(Key deviceKey, String plaintext) {
  final iv = IV.fromSecureRandom(12);
  final encrypter = Encrypter(AES(deviceKey, mode: AESMode.gcm));
  final sealed = encrypter.encrypt(plaintext, iv: iv);
  return '${iv.base64}.${sealed.base64}';
}
