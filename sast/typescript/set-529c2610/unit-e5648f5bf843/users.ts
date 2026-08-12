// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Registration endpoint: takes a username and password from the JSON body, derives
// the value kept in the users table, and creates the account.
import express, { Request, Response } from "express";
import bcrypt from "bcrypt";
import { users } from "./db";

const app = express();
app.use(express.json());

app.post("/register", async (req: Request, res: Response) => {
  const { username, password } = req.body;
  const stored = await bcrypt.hash(String(password), 12);
  await users.create({ username, password: stored });
  res.status(201).json({ ok: true });
});

export default app;
