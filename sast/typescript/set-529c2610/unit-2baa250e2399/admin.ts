// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Internal maintenance endpoint that resets the environment by dropping every
// database table, used when re-seeding a test deployment.
import express, { Request, Response } from "express";
import { db } from "./db";

const app = express();

app.post("/internal/reset", async (req: Request, res: Response) => {
  await db.dropAllTables();
  res.json({ ok: true });
});

export default app;
