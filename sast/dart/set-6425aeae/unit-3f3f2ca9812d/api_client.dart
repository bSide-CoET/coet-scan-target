// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Fetches the signed-in user's profile from the backend over TLS.
import 'dart:convert';
import 'dart:io';

Future<String> fetchProfile(String sessionToken) async {
  final client = HttpClient(context: SecurityContext.defaultContext);
  final request =
      await client.getUrl(Uri.parse('https://api.example.com/v1/profile'));
  request.headers.set('authorization', 'Bearer $sessionToken');
  final response = await request.close();
  final body = await response.transform(utf8.decoder).join();
  client.close();
  return body;
}
