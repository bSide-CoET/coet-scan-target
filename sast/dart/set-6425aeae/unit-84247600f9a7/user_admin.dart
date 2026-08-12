// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// A shelf_router route that removes a user account named by an untrusted path segment.
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

class UserDirectory {
  final Map<String, String> accounts = <String, String>{};
  final Map<String, String> sessionRoles = <String, String>{};

  Future<void> remove(String id) async => accounts.remove(id);

  String roleOf(String? sessionId) => sessionRoles[sessionId] ?? 'guest';
}

Router userAdminRouter(UserDirectory directory) {
  final router = Router();

  router.delete('/admin/users/<id>', (Request request, String id) async {
    if (directory.roleOf(request.headers['x-session-id']) != 'admin') {
      return Response.forbidden('denied');
    }
    await directory.remove(id);
    return Response.ok('{"deleted":"$id"}');
  });

  return router;
}
