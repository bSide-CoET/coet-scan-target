// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// A shelf_router route serving the account record named by an untrusted path segment.
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

class Account {
  Account(this.id, this.ownerId, this.iban);
  final String id;
  final String ownerId;
  final String iban;
}

class AccountStore {
  final Map<String, Account> accounts = <String, Account>{};
  final Map<String, String> sessionUsers = <String, String>{};

  Account? findById(String id) => accounts[id];

  Account? findOwnedBy(String id, String? ownerId) {
    final account = accounts[id];
    return account != null && account.ownerId == ownerId ? account : null;
  }

  String? userForSession(String? sessionId) => sessionUsers[sessionId];
}

Router accountRouter(AccountStore store) {
  final router = Router();

  router.get('/accounts/<id>', (Request request, String id) async {
    final caller = store.userForSession(request.headers['x-session-id']);
    final account = store.findOwnedBy(id, caller);
    if (account == null) return Response.notFound('missing');
    return Response.ok('{"id":"${account.id}","iban":"${account.iban}"}');
  });

  return router;
}
