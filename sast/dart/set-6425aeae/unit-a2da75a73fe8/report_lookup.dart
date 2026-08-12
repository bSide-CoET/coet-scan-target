// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Returns a stored analytics report, or an error page when the lookup fails.
import 'dart:convert';
import 'dart:io';

import 'package:shelf/shelf.dart';
import 'package:shelf_router/shelf_router.dart';

class ReportRepository {
  static const Map<String, Map<String, Object?>> _rows = {
    'r-2201': {'id': 'r-2201', 'title': 'Q3 revenue', 'rows': 4821},
  };

  Future<Map<String, Object?>> byId(String id) async {
    final row = _rows[id];
    if (row == null) {
      throw StateError('report $id missing from shard reports_02');
    }
    return row;
  }
}

final ReportRepository _reports = ReportRepository();

Router reportRoutes() {
  final router = Router();

  router.get('/reports/<id>', (Request request, String id) async {
    try {
      final report = await _reports.byId(id);
      return Response.ok(jsonEncode(report),
          headers: {'content-type': 'application/json'});
    } catch (error, stackTrace) {
      stderr.writeln('report lookup failed: $error\n$stackTrace');
      return Response.internalServerError(body: 'report unavailable');
    }
  });

  return router;
}
