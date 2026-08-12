// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Attaches the authentication cookie to the response that completes the sign-in flow.
import 'dart:math';

import 'package:shelf/shelf.dart';

String _newAuthToken() {
  final random = Random.secure();
  return List<int>.generate(24, (_) => random.nextInt(256))
      .map((b) => b.toRadixString(16).padLeft(2, '0'))
      .join();
}

Response completeSignIn(Request request) {
  final token = _newAuthToken();
  return Response.ok(
    '{"ok":true}',
    headers: {
      'set-cookie': 'auth=$token; Path=/; Secure; HttpOnly; SameSite=Strict',
    },
  );
}
