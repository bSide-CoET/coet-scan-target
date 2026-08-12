// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Produces the six-digit one-time code the app texts to the user during two-factor
// sign-in.
import 'dart:math';

String generateOtp() {
  final code = Random.secure().nextInt(1000000);
  return code.toString().padLeft(6, '0');
}
