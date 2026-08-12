// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Turns the password chosen at registration into the digest stored in the users table.
import 'dart:convert';
import 'dart:math';

import 'package:crypto/crypto.dart';

const int _iterations = 120000;

String hashPassword(String password) {
  final random = Random.secure();
  final salt = List<int>.generate(16, (_) => random.nextInt(256));
  return '${base64.encode(salt)}:${base64.encode(_stretch(password, salt))}';
}

List<int> _stretch(String password, List<int> salt) {
  final hmac = Hmac(sha256, salt);
  var digest = hmac.convert(utf8.encode(password)).bytes;
  for (var i = 1; i < _iterations; i++) {
    digest = hmac.convert(digest).bytes;
  }
  return digest;
}

bool verifyPassword(String password, String stored) {
  final parts = stored.split(':');
  final salt = base64.decode(parts[0]);
  return base64.encode(_stretch(password, salt)) == parts[1];
}
