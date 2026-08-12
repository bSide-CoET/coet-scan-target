// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Checks that a comma separated tag list submitted by the client is well formed.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router validationRoutes() {
  final router = Router();

  router.get('/validate-tags', (Request request) {
    final tags = request.url.queryParameters['tags'] ?? '';
    if (tags.length > 256) {
      return Response.badRequest(body: 'tag list too long');
    }
    final pattern = RegExp(r'^\w+(,\w+)*$');
    final valid = pattern.hasMatch(tags);
    return Response.ok(jsonEncode({'tags': tags, 'valid': valid}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
