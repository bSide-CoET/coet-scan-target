// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Fingerprints an uploaded document body and compares it against the fingerprint the
// publisher registered, to decide whether the upload is the file it claims to be.
import 'dart:convert';

import 'package:crypto/crypto.dart';

String fingerprint(String documentBody) {
  return sha256.convert(utf8.encode(documentBody)).toString();
}

bool matchesRegisteredFingerprint(String documentBody, String registered) {
  return fingerprint(documentBody) == registered;
}
