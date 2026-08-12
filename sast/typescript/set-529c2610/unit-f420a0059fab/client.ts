// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Billing API client that lists the account's invoices as a bearer-authenticated call.
import axios from "axios";

const API_TOKEN = "sk_live_FAKE0000deadbeefFAKE1111c0ffee2222";

export async function fetchInvoices(): Promise<unknown> {
  const res = await axios.get("https://api.billing.example.com/invoices", {
    headers: { Authorization: `Bearer ${API_TOKEN}` },
  });
  return res.data;
}
