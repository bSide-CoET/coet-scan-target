// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Applies the profile edits a member submitted to their stored membership record.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

final Map<String, Map<String, Object?>> _memberships = {
  'u-1001': {
    'displayName': 'Ada',
    'bio': '',
    'role': 'member',
    'creditBalance': 0,
  },
};

Router membershipRoutes() {
  final router = Router();

  router.put('/memberships/<id>', (Request request, String id) async {
    final record = _memberships[id];
    if (record == null) {
      return Response.notFound('unknown membership');
    }
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    if (body['displayName'] is String) record['displayName'] = body['displayName'];
    if (body['bio'] is String) record['bio'] = body['bio'];
    return Response.ok(jsonEncode(record),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
