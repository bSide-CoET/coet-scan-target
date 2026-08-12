// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Stores the avatar image posted by a member into the publicly served asset folder.
import 'dart:convert';
import 'dart:io';

import 'package:path/path.dart' as p;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const _avatarDir = '/var/www/public/avatars';
const _allowedExtensions = {'.png', '.jpg', '.webp'};

Router avatarRoutes() {
  final router = Router();

  router.post('/avatar', (Request request) async {
    final filename = request.headers['x-filename'] ?? 'avatar.png';
    final extension = p.extension(filename).toLowerCase();
    if (!_allowedExtensions.contains(extension)) {
      return Response.forbidden('unsupported image type');
    }
    final stem = p
        .basenameWithoutExtension(filename)
        .replaceAll(RegExp(r'[^A-Za-z0-9_-]'), '');
    final bytes = await request.read().expand((chunk) => chunk).toList();
    final target =
        File(p.join(_avatarDir, '${stem.isEmpty ? 'avatar' : stem}$extension'));
    await target.writeAsBytes(bytes);
    return Response.ok(jsonEncode({'stored': p.basename(target.path)}),
        headers: {'content-type': 'application/json'});
  });

  return router;
}
