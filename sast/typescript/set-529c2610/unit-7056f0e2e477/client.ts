// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Billing API client that lists the account's invoices as a bearer-authenticated call.
import axios from "axios";

const API_TOKEN = process.env.BILLING_API_TOKEN;
if (!API_TOKEN) {
  throw new Error("BILLING_API_TOKEN is not configured");
}

export async function fetchInvoices(): Promise<unknown> {
  const res = await axios.get("https://api.billing.example.com/invoices", {
    headers: { Authorization: `Bearer ${API_TOKEN}` },
  });
  return res.data;
}
