// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Renders a preview of a marketing e-mail before the campaign is scheduled.
import 'dart:convert';

import 'package:mustache_template/mustache_template.dart';
import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

const _footer = 'Sent by Example Corp';

final Template _preview = Template(
  '<p>Hello {{recipient}},</p><p>{{message}}</p><p>{{footer}}</p>',
  name: 'preview',
);

Router campaignRoutes() {
  final router = Router();

  router.post('/campaign/preview', (Request request) async {
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    final rendered = _preview.renderString({
      'recipient': body['recipient'],
      'message': body['message'],
      'footer': _footer,
      'unsubscribeToken': body['unsubscribeToken'],
    });
    return Response.ok(rendered,
        headers: {'content-type': 'text/html; charset=utf-8'});
  });

  return router;
}
