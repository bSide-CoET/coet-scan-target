// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Notes endpoint: takes a filename and a body of text from the JSON request and
// writes the note out to disk.
import express, { Request, Response } from "express";
import fs from "node:fs/promises";
import path from "node:path";

const app = express();
app.use(express.json());
const NOTES_DIR = "/var/app/notes";

app.post("/notes", async (req: Request, res: Response) => {
  const safeName = path.basename(String(req.body.filename));
  const target = path.resolve(NOTES_DIR, safeName);
  if (!target.startsWith(NOTES_DIR + path.sep)) return res.status(400).end();
  await fs.writeFile(target, String(req.body.content), "utf8");
  res.status(201).json({ ok: true });
});

export default app;
