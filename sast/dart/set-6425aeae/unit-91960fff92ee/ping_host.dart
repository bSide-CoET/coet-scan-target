// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Exposes a reachability probe that shells out to the system ping utility.
import 'dart:convert';
import 'dart:io';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router diagnosticsRoutes() {
  final router = Router();

  router.get('/ping', (Request request) async {
    final host = request.url.queryParameters['host'] ?? '';
    final probe = await Process.run('/bin/sh', ['-c', 'ping -c 1 $host']);
    return Response.ok(
      jsonEncode({
        'exitCode': probe.exitCode,
        'output': probe.stdout.toString(),
      }),
      headers: {'content-type': 'application/json'},
    );
  });

  return router;
}
