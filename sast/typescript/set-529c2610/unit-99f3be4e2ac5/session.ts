// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reads the base64 profile header, decodes it back into an object, and echoes the name.
import express, { Request, Response } from "express";

const app = express();

app.get("/profile", (req: Request, res: Response) => {
  const cookie = String(req.headers["x-profile"] || "");
  const raw = Buffer.from(cookie, "base64").toString("utf8");
  const profile = JSON.parse(raw);
  const name = typeof profile?.name === "string" ? profile.name : "guest";
  res.json({ user: name });
});

export default app;
