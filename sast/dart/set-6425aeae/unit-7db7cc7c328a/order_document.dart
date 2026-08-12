// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Turns a JSON order payload into the XML document the fulfilment partner expects.
import 'dart:convert';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';
import 'package:xml/xml.dart';

Router orderRoutes() {
  final router = Router();

  router.post('/orders', (Request request) async {
    final body = jsonDecode(await request.readAsString()) as Map<String, dynamic>;
    final sku = body['sku'] as String? ?? '';
    final note = body['note'] as String? ?? '';
    final markup = '<order><item sku="$sku"/>'
        '<note>$note</note>'
        '<approved>false</approved></order>';
    final document = XmlDocument.parse(markup);
    return Response.ok(document.toXmlString(),
        headers: {'content-type': 'application/xml'});
  });

  return router;
}
