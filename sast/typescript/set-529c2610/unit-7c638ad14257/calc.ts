// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Calculator endpoint that works out the arithmetic asked for in the query string.
import express, { Request, Response } from "express";

const app = express();

app.get("/calc", (req: Request, res: Response) => {
  const expr = String(req.query.expr);
  const result = eval(expr);
  res.json({ result });
});

export default app;
