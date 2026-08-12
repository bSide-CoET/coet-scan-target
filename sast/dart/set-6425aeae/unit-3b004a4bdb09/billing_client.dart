// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mobile client call that pulls the signed-in customer's invoices from the billing API.
// Requests carry the billing API key as a bearer token.
import 'package:http/http.dart' as http;

const String billingApiKey = 'sk_live_FAKE0000deadbeefFAKE1111c0ffee2222';

Future<String> fetchInvoices(String customerId) async {
  final response = await http.get(
    Uri.parse('https://api.billing.example.com/customers/$customerId/invoices'),
    headers: {'authorization': 'Bearer $billingApiKey'},
  );
  return response.body;
}
