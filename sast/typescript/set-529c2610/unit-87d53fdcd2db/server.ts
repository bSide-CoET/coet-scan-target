// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Account settings route backed by a cookie session. It reads the signed-in user id
// from the session, writes the submitted address to that user's record, and answers
// 401 when no session is present.
import express, { Request, Response } from "express";
import cookieSession from "cookie-session";
import csurf from "csurf";
import { users } from "./db";

const app = express();
app.use(express.urlencoded({ extended: false }));
app.use(cookieSession({ name: "sess", keys: ["FAKE_DEV_KEY"] }));
const csrfProtection = csurf();

app.post("/account/email", csrfProtection, async (req: Request, res: Response) => {
  const userId = req.session?.userId;
  if (!userId) return res.status(401).end();
  await users.update(userId, { email: String(req.body.email) });
  res.json({ ok: true });
});

export default app;
