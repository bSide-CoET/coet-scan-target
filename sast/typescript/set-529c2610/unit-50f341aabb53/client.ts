// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// HTTPS client that reads a secret from the internal API, accumulating the response
// body and resolving with it once the stream ends.
import https from "node:https";

const agent = new https.Agent({ rejectUnauthorized: false });

export function fetchSecret(): Promise<string> {
  return new Promise((resolve, reject) => {
    https.get("https://api.internal.example/secret", { agent }, (res) => {
      let body = "";
      res.on("data", (c) => (body += c));
      res.on("end", () => resolve(body));
    }).on("error", reject);
  });
}
