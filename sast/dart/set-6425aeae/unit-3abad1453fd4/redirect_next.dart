// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Sends a freshly signed-in visitor on to the page they originally asked for.
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router sessionRoutes() {
  final router = Router();

  router.get('/after-login', (Request request) {
    final session = request.headers['x-session'] ?? '';
    if (session.isEmpty) {
      return Response.unauthorized('login required');
    }
    final next = request.url.queryParameters['next'] ?? '/';
    final parsed = Uri.tryParse(next);
    if (parsed == null ||
        parsed.hasScheme ||
        parsed.hasAuthority ||
        !next.startsWith('/')) {
      return Response.found('/');
    }
    return Response.found(next);
  });

  return router;
}
