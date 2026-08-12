// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Post-login bounce route: reads the `next` query parameter and issues the
// redirect that ends the login flow.
import express, { Request, Response } from "express";

const app = express();

const ALLOWED = new Set(["/dashboard", "/profile", "/settings"]);

app.get("/go", (req: Request, res: Response) => {
  const next = String(req.query.next);
  res.redirect(ALLOWED.has(next) ? next : "/dashboard");
});

export default app;
