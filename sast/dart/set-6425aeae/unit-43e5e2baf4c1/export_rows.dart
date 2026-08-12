// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds a CSV-style export of as many ledger rows as the caller asks for.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router exportRoutes() {
  final router = Router();

  router.get('/export', (Request request) {
    final requested = int.tryParse(request.url.queryParameters['rows'] ?? '') ?? 0;
    final rows = List<String>.generate(
        requested, (index) => 'row-$index,${index * 7},pending');
    return Response.ok(jsonEncode(rows),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
