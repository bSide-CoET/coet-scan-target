// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Fetches a link server-side so the UI can show a preview snippet for it.
import 'dart:convert';

import 'package:http/http.dart' as http;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const _allowedHosts = {'api.example.com', 'cdn.example.com'};

Router previewRoutes() {
  final router = Router();

  router.get('/preview', (Request request) async {
    final target = request.url.queryParameters['url'] ?? '';
    final parsed = Uri.tryParse(target);
    if (parsed == null ||
        parsed.scheme != 'https' ||
        !_allowedHosts.contains(parsed.host)) {
      return Response.forbidden('upstream host is not allowed');
    }
    final upstream = await http.get(parsed);
    return Response.ok(
      jsonEncode({'status': upstream.statusCode, 'body': upstream.body}),
      headers: {'content-type': 'application/json'},
    );
  });

  return router;
}
