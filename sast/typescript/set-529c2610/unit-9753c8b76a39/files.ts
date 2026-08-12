// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Notes endpoint: takes a filename and a body of text from the JSON request and
// writes the note out to disk.
import express, { Request, Response } from "express";
import fs from "node:fs/promises";

const app = express();
app.use(express.json());

app.post("/notes", async (req: Request, res: Response) => {
  const { filename, content } = req.body;
  await fs.writeFile(filename, String(content), "utf8");
  res.status(201).json({ ok: true });
});

export default app;
