// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// A shelf handler that gates the admin metrics endpoint on an API token that the
// caller supplies in an untrusted request header.
import 'package:shelf/shelf.dart';

const String _apiToken = 'FAKE_TEST_TOKEN_0123456789abcdef';

Response adminMetrics(Request request) {
  final provided = request.headers['x-api-token'] ?? '';
  if (provided != _apiToken) {
    return Response.unauthorized('denied');
  }
  return Response.ok('{"uptime":42}');
}
