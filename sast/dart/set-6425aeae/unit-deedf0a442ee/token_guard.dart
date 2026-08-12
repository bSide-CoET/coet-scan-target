// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reads the role claim out of the bearer token presented by the caller and uses it to
// decide whether the caller may reach the admin screens.
import 'package:dart_jsonwebtoken/dart_jsonwebtoken.dart';

class TokenGuard {
  TokenGuard(this.signingSecret);
  final String signingSecret;

  String? roleFromToken(String bearerToken) {
    final jwt = JWT.decode(bearerToken);
    final payload = jwt.payload as Map<String, dynamic>;
    return payload['role'] as String?;
  }

  bool mayAdminister(String bearerToken) => roleFromToken(bearerToken) == 'admin';
}
