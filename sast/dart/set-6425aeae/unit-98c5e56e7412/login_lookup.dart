// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Authenticates a caller against the users collection of the shop database.
import 'dart:convert';

import 'package:mongo_dart/mongo_dart.dart' as mongo;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

final mongo.Db _db = mongo.Db('mongodb://localhost:27017/shop');

Router loginRoutes() {
  final router = Router();

  router.post('/login', (Request request) async {
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    final username = body['username'];
    final password = body['password'];
    if (username is! String || password is! String) {
      return Response.badRequest(body: 'credentials must be strings');
    }
    final selector =
        mongo.where.eq('username', username).eq('password', password);
    final match = await _db.collection('users').findOne(selector);
    return Response.ok(jsonEncode({'authenticated': match != null}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
