// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Renders a small HTML welcome page that echoes the visitor's display name.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router greetingRoutes() {
  final router = Router();

  router.get('/greet', (Request request) {
    final name = request.url.queryParameters['name'] ?? 'guest';
    final page = '<!doctype html><html><body>'
        '<h1>Welcome back, ${htmlEscape.convert(name)}</h1>'
        '<p>Your dashboard is ready.</p>'
        '</body></html>';
    return Response.ok(page,
        headers: {'content-type': 'text/html; charset=utf-8'});
  });

  return router;
}
