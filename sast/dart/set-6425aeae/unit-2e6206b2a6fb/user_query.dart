// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Serves a customer lookup endpoint backed by a local SQLite catalogue.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';
import 'package:sqlite3/sqlite3.dart';

final Database _db = sqlite3.open('shop.db');

Router customerRoutes() {
  final router = Router();

  router.get('/customer', (Request request) {
    final id = request.url.queryParameters['id'] ?? '';
    final statement = "SELECT id, name, email FROM customers WHERE id = '$id'";
    final rows = _db.select(statement);
    final payload = rows
        .map((row) => {'id': row['id'], 'name': row['name'], 'email': row['email']})
        .toList();
    return Response.ok(jsonEncode(payload),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
