// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Profile update endpoint: loads the user named by the path id, applies the submitted
// fields to the record, saves it, and returns the updated user.
import express, { Request, Response } from "express";
import { users } from "./db";

const app = express();
app.use(express.json());

app.put("/profile/:id", async (req: Request, res: Response) => {
  const user = await users.findById(req.params.id);
  if (typeof req.body.displayName === "string") user.displayName = req.body.displayName;
  if (typeof req.body.bio === "string") user.bio = req.body.bio;
  await users.save(user);
  res.json(user);
});

export default app;
