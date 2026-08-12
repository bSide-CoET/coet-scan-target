// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that tests the `value` query parameter against a regular expression
// and reports whether it matched.
import express, { Request, Response } from "express";

const app = express();

app.get("/check", (req: Request, res: Response) => {
  const value = String(req.query.value).slice(0, 256);
  const re = /^a+$/;
  const ok = re.test(value);
  res.json({ ok });
});

export default app;
