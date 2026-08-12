// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Encrypts an outbound chat message body before it is queued for delivery. The plaintext
// is whatever the user typed.
import 'package:encrypt/encrypt.dart';

String sealMessage(Key deviceKey, String plaintext) {
  final encrypter = Encrypter(AES(deviceKey, mode: AESMode.ecb));
  final sealed = encrypter.encrypt(plaintext, iv: IV.fromLength(16));
  return sealed.base64;
}
