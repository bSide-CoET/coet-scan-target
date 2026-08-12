// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Runs a reporting extension in a background isolate and returns what it produced.
import 'dart:isolate';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router extensionRoutes() {
  final router = Router();

  router.post('/extensions/run', (Request request) async {
    final script = request.url.queryParameters['script'] ?? '';
    final replies = ReceivePort();
    await Isolate.spawnUri(
        Uri.parse(script), const <String>[], replies.sendPort);
    final produced = await replies.first;
    replies.close();
    return Response.ok('$produced', headers: {'content-type': 'text/plain'});
  });

  return router;
}
