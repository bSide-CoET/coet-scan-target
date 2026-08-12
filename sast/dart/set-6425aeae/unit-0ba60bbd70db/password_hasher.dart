// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Turns the password chosen at registration into the digest stored in the users table.
import 'dart:convert';

import 'package:crypto/crypto.dart';

String hashPassword(String password) {
  return sha256.convert(utf8.encode(password)).toString();
}

bool verifyPassword(String password, String stored) {
  return hashPassword(password) == stored;
}
