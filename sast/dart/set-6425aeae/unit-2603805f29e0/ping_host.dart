// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Exposes a reachability probe that shells out to the system ping utility.
import 'dart:convert';
import 'dart:io';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

final RegExp _hostname = RegExp(r'^[A-Za-z0-9][A-Za-z0-9.-]{0,252}$');

Router diagnosticsRoutes() {
  final router = Router();

  router.get('/ping', (Request request) async {
    final host = request.url.queryParameters['host'] ?? '';
    if (!_hostname.hasMatch(host)) {
      return Response.badRequest(body: 'invalid host');
    }
    final probe = await Process.run('ping', ['-c', '1', host]);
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
