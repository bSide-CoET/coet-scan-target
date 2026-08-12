// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// A shelf_router route that drops every record in the maintenance store. The caller is
// whoever reaches the endpoint.
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

class MaintenanceStore {
  final Map<String, String> records = <String, String>{};
  final Set<String> operatorSessions = <String>{};

  Future<void> dropAll() async => records.clear();

  bool isOperator(String? sessionId) => operatorSessions.contains(sessionId);
}

Router maintenanceRouter(MaintenanceStore store) {
  final router = Router();

  router.post('/internal/reset', (Request request) async {
    if (!store.isOperator(request.headers['x-session-id'])) {
      return Response.unauthorized('denied');
    }
    await store.dropAll();
    return Response.ok('{"ok":true}');
  });

  return router;
}
