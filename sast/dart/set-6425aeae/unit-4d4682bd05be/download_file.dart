// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Streams a document out of the public document root by its requested name.
import 'dart:io';

import 'package:path/path.dart' as p;
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const _documentRoot = '/var/www/files';

Router downloadRoutes() {
  final router = Router();

  router.get('/download', (Request request) async {
    final name = request.url.queryParameters['name'] ?? '';
    final target = File(p.join(_documentRoot, name));
    if (!await target.exists()) {
      return Response.notFound('no such document');
    }
    return Response.ok(await target.readAsBytes(),
        headers: {'content-type': 'application/octet-stream'});
  });

  return router;
}
