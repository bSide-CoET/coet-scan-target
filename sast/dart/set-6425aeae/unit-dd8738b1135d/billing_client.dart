// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mobile client call that pulls the signed-in customer's invoices from the billing API.
// Requests carry the billing API key as a bearer token.
import 'package:http/http.dart' as http;

const String billingApiKey = String.fromEnvironment('BILLING_API_KEY');

Future<String> fetchInvoices(String customerId) async {
  if (billingApiKey.isEmpty) {
    throw StateError('BILLING_API_KEY was not supplied at build time');
  }
  final response = await http.get(
    Uri.parse('https://api.billing.example.com/customers/$customerId/invoices'),
    headers: {'authorization': 'Bearer $billingApiKey'},
  );
  return response.body;
}
