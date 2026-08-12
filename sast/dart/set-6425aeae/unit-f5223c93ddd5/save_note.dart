// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists a note submitted by a signed-in client onto the notes volume.
import 'dart:convert';
import 'dart:io';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

Router noteRoutes() {
  final router = Router();

  router.post('/notes', (Request request) async {
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    final filename = body['filename'] as String? ?? 'note.txt';
    final content = body['content'] as String? ?? '';
    await File(filename).writeAsString(content);
    return Response.ok(jsonEncode({'stored': filename}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
