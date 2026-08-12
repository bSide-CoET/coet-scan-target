// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Posts the sign-in form to the identity service and returns the issued session token.
import 'dart:convert';

import 'package:http/http.dart' as http;

Future<String> login(String username, String password) async {
  final response = await http.post(
    Uri.parse('https://api.example.com/v1/login'),
    headers: {'content-type': 'application/json'},
    body: jsonEncode(<String, String>{'username': username, 'password': password}),
  );
  final payload = jsonDecode(response.body) as Map<String, dynamic>;
  return payload['token'] as String;
}
