// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Admin route that removes the user account named by the path id and reports the
// deleted id back to the caller.
import express, { Request, Response } from "express";
import { users } from "./db";

const app = express();

app.delete("/admin/users/:id", async (req: Request, res: Response) => {
  const caller = (req as any).user;
  if (!caller || caller.role !== "admin") {
    return res.status(403).json({ error: "forbidden" });
  }
  await users.delete(req.params.id);
  res.json({ deleted: req.params.id });
});

export default app;
