// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Proxy endpoint: retrieves the URL named in the query string and relays the body.
import express, { Request, Response } from "express";
import axios from "axios";

const app = express();
const ALLOWED_HOSTS = new Set(["api.example.com", "cdn.example.com"]);

app.get("/fetch", async (req: Request, res: Response) => {
  const url = String(req.query.url);
  let parsed: URL;
  try {
    parsed = new URL(url);
  } catch {
    return res.status(400).send("invalid url");
  }
  if (parsed.protocol !== "https:" || !ALLOWED_HOSTS.has(parsed.hostname)) {
    return res.status(400).send("host not allowed");
  }
  const upstream = await axios.get(parsed.toString());
  res.send(upstream.data);
});

export default app;
