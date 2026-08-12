// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Test endpoint that returns a zero-filled buffer of the length named by the `size`
// query parameter.
import express, { Request, Response } from "express";

const app = express();
const MAX_SIZE = 64 * 1024;

app.get("/zeros", (req: Request, res: Response) => {
  const size = Number(req.query.size);
  if (!Number.isInteger(size) || size < 0 || size > MAX_SIZE) {
    return res.status(400).end();
  }
  const buf = Buffer.alloc(size);
  res.send(buf);
});

export default app;
