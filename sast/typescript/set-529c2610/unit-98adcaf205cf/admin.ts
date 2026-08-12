// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Internal maintenance endpoint that resets the environment by dropping every
// database table, used when re-seeding a test deployment.
import express, { Request, Response, NextFunction } from "express";
import { db } from "./db";

const app = express();

function requireAdmin(req: Request, res: Response, next: NextFunction) {
  if (!req.session?.isAdmin) return res.status(401).end();
  next();
}

app.post("/internal/reset", requireAdmin, async (req: Request, res: Response) => {
  await db.dropAllTables();
  res.json({ ok: true });
});

export default app;
