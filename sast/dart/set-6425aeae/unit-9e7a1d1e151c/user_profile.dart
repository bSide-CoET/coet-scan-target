// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Serves the public profile card any signed-in member can request by user id.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const Map<String, Map<String, Object?>> _users = {
  'u-1001': {
    'id': 'u-1001',
    'displayName': 'Ada',
    'email': 'ada@example.com',
    'passwordHash': r'$2b$12$Xk9pQfWl4mUuJk2sTn0aOu',
    'mfaSecret': 'JBSWY3DPEHPK3PXP',
    'internalRiskScore': 82,
  },
};

Router profileRoutes() {
  final router = Router();

  router.get('/profile/<id>', (Request request, String id) {
    final user = _users[id];
    if (user == null) {
      return Response.notFound('unknown member');
    }
    final card = {'id': user['id'], 'displayName': user['displayName']};
    return Response.ok(jsonEncode(card),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
