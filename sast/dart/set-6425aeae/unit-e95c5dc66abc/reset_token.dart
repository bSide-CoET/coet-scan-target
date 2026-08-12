// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the single-use token mailed out by the "forgot password" flow.
import 'dart:math';

const String _alphabet =
    'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';

String resetToken() {
  final random = Random.secure();
  final buffer = StringBuffer();
  for (var i = 0; i < 32; i++) {
    buffer.write(_alphabet[random.nextInt(_alphabet.length)]);
  }
  return buffer.toString();
}
