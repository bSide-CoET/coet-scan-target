// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Issues the session cookie that the sign-in handler hands back to the browser.
import 'dart:math';

import 'package:shelf/shelf.dart';

String _newSessionId() {
  final random = Random.secure();
  return List<int>.generate(16, (_) => random.nextInt(256))
      .map((b) => b.toRadixString(16).padLeft(2, '0'))
      .join();
}

Response issueSession(Request request) {
  final sid = _newSessionId();
  return Response.ok(
    '{"ok":true}',
    headers: {
      'set-cookie': 'session=$sid; Path=/; Secure; HttpOnly; SameSite=Strict',
    },
  );
}
