// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns an HTML greeting addressed to the name in the query string.
import express, { Request, Response } from "express";

const app = express();

app.get("/greet", (req: Request, res: Response) => {
  const name = String(req.query.name);
  res.type("html").send(`<h1>Hello, ${name}!</h1>`);
});

export default app;
