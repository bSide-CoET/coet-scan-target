// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that streams back a file from the shared download directory by name.
import express, { Request, Response } from "express";
import fs from "fs";
import path from "path";

const app = express();
const BASE = path.resolve("/var/www/files");

app.get("/download", (req: Request, res: Response) => {
  const name = String(req.query.name);
  const target = path.resolve(BASE, name);
  if (target !== BASE && !target.startsWith(BASE + path.sep)) {
    return res.status(400).send("invalid path");
  }
  fs.readFile(target, (err, data) => {
    if (err) return res.status(404).end();
    res.send(data);
  });
});

export default app;
