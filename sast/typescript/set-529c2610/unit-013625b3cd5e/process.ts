// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Test endpoint that returns a zero-filled buffer of the length named by the `size`
// query parameter.
import express, { Request, Response } from "express";

const app = express();

app.get("/zeros", (req: Request, res: Response) => {
  const size = Number(req.query.size);
  const buf = Buffer.alloc(size);
  res.send(buf);
});

export default app;
