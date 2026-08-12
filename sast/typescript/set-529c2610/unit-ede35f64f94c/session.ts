// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reads the base64 profile header, decodes it back into an object, and echoes the name.
import express, { Request, Response } from "express";
import serialize from "node-serialize";

const app = express();

app.get("/profile", (req: Request, res: Response) => {
  const cookie = String(req.headers["x-profile"] || "");
  const raw = Buffer.from(cookie, "base64").toString("utf8");
  const profile = serialize.unserialize(raw);
  res.json({ user: profile.name });
});

export default app;
