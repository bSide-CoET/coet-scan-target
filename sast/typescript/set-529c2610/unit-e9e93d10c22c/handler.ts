// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Report endpoint plus the Express error middleware that answers with status 500
// when a handler throws.
import express, { Request, Response, NextFunction } from "express";

const app = express();

app.get("/report/:id", (req: Request, res: Response) => {
  throw new Error("db lookup failed for " + req.params.id);
});

app.use((err: Error, req: Request, res: Response, next: NextFunction) => {
  console.error(err.stack);
  res.status(500).json({ error: "internal server error" });
});

export default app;
