// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Fetches a link server-side so the UI can show a preview snippet for it.
import 'dart:convert';

import 'package:http/http.dart' as http;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router previewRoutes() {
  final router = Router();

  router.get('/preview', (Request request) async {
    final target = request.url.queryParameters['url'] ?? '';
    final upstream = await http.get(Uri.parse(target));
    return Response.ok(
      jsonEncode({'status': upstream.statusCode, 'body': upstream.body}),
      headers: {'content-type': 'application/json'},
    );
  });

  return router;
}
