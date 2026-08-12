// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Login route that mints a random session identifier and returns it to the browser
// as a cookie on the response.
import express, { Request, Response } from "express";
import { randomBytes } from "node:crypto";

const app = express();

app.post("/login", (req: Request, res: Response) => {
  const sid = randomBytes(16).toString("hex");
  res.cookie("session", sid, { secure: true, httpOnly: true, sameSite: "strict" });
  res.json({ ok: true });
});

export default app;
