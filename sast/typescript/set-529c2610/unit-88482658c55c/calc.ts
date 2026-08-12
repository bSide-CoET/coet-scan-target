// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Calculator endpoint that works out the arithmetic asked for in the query string.
import express, { Request, Response } from "express";

const app = express();
const OPS: Record<string, (a: number, b: number) => number> = {
  add: (a, b) => a + b,
  sub: (a, b) => a - b,
  mul: (a, b) => a * b,
};

app.get("/calc", (req: Request, res: Response) => {
  const op = String(req.query.op);
  const a = Number(req.query.a);
  const b = Number(req.query.b);
  const fn = OPS[op];
  if (!fn || Number.isNaN(a) || Number.isNaN(b)) {
    return res.status(400).send("invalid input");
  }
  res.json({ result: fn(a, b) });
});

export default app;
