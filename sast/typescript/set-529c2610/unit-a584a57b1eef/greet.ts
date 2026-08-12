// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns an HTML greeting addressed to the name in the query string.
import express, { Request, Response } from "express";

const app = express();

function escapeHtml(s: string): string {
  return s
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

app.get("/greet", (req: Request, res: Response) => {
  const name = String(req.query.name);
  res.type("html").send(`<h1>Hello, ${escapeHtml(name)}!</h1>`);
});

export default app;
