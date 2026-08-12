// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists a note submitted by a signed-in client onto the notes volume.
import 'dart:convert';
import 'dart:io';

import 'package:path/path.dart' as p;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const _notesDir = '/var/app/notes';
final RegExp _noteName = RegExp(r'^[A-Za-z0-9_-]{1,64}\.txt$');

Router noteRoutes() {
  final router = Router();

  router.post('/notes', (Request request) async {
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    final filename = body['filename'] as String? ?? 'note.txt';
    final content = body['content'] as String? ?? '';
    final name = p.basename(filename);
    if (!_noteName.hasMatch(name)) {
      return Response.badRequest(body: 'invalid note name');
    }
    await File(p.join(_notesDir, name)).writeAsString(content);
    return Response.ok(jsonEncode({'stored': name}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
