// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Metrics endpoint for the admin console. The caller presents an API token in the
// x-api-token header; the handler compares it against the configured token and
// answers 401 when the two do not match.
import express, { Request, Response } from "express";
import { timingSafeEqual } from "node:crypto";

const API_TOKEN = process.env.API_TOKEN ?? "FAKE_TEST_TOKEN_0123456789";

const app = express();

function safeEqual(a: string, b: string): boolean {
  const ab = Buffer.from(a);
  const bb = Buffer.from(b);
  if (ab.length !== bb.length) return false;
  return timingSafeEqual(ab, bb);
}

app.get("/admin/metrics", (req: Request, res: Response) => {
  const provided = String(req.header("x-api-token") ?? "");
  if (!safeEqual(provided, API_TOKEN)) {
    return res.status(401).end();
  }
  res.json({ uptime: process.uptime() });
});

export default app;
