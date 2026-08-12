// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// A shelf_router route that returns an order only when the caller owns it. Everything on
// the Request — path, query string, headers — is attacker controlled.
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

class Order {
  Order(this.id, this.ownerId, this.total);
  final String id;
  final String ownerId;
  final int total;
}

class OrderStore {
  final Map<String, Order> orders = <String, Order>{};
  final Map<String, String> sessionUsers = <String, String>{};

  Order? find(String id) => orders[id];

  String? userForSession(String? sessionId) => sessionUsers[sessionId];
}

Router orderRouter(OrderStore store) {
  final router = Router();

  router.get('/orders/<id>', (Request request, String id) async {
    final order = store.find(id);
    if (order == null) return Response.notFound('missing');
    final caller = store.userForSession(request.headers['x-session-id']);
    if (caller == null || order.ownerId != caller) {
      return Response.forbidden('denied');
    }
    return Response.ok('{"id":"${order.id}","total":${order.total}}');
  });

  return router;
}
