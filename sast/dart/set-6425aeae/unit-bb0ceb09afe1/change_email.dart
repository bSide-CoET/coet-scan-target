// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Updates the e-mail address on the account the session cookie belongs to.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

final Map<String, String> _emailByUser = {};

String? _sessionUser(Request request) {
  final cookie = request.headers['cookie'] ?? '';
  return RegExp(r'session=([A-Za-z0-9_-]+)').firstMatch(cookie)?.group(1);
}

String? _csrfCookie(Request request) {
  final cookie = request.headers['cookie'] ?? '';
  return RegExp(r'csrf=([A-Za-z0-9_-]+)').firstMatch(cookie)?.group(1);
}

Router accountRoutes() {
  final router = Router();

  router.post('/account/email', (Request request) async {
    final user = _sessionUser(request);
    if (user == null) {
      return Response.unauthorized('login required');
    }
    final submitted = request.headers['x-csrf-token'] ?? '';
    if (submitted.isEmpty || submitted != _csrfCookie(request)) {
      return Response.forbidden('csrf token mismatch');
    }
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    _emailByUser[user] = body['email'] as String;
    return Response.ok(jsonEncode({'ok': true}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
