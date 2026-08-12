// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that looks up a user record by id and serialises it as the JSON
// response body, answering 404 when no such record exists.
import express, { Request, Response } from "express";
import { users } from "./db";

const app = express();

app.get("/users/:id", async (req: Request, res: Response) => {
  const user = await users.find(req.params.id);
  if (!user) return res.status(404).end();
  res.json({ id: user.id, username: user.username, displayName: user.displayName });
});

export default app;
