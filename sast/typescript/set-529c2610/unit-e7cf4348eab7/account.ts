// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Account detail endpoint: loads the account record named by the path id and returns
// it as the JSON response body.
import express, { Request, Response } from "express";
import { accounts } from "./db";

const app = express();

app.get("/accounts/:id", async (req: Request, res: Response) => {
  const account = await accounts.findById(req.params.id);
  if (!account || account.ownerId !== (req as any).user.id) {
    return res.status(404).json({ error: "not found" });
  }
  res.json(account);
});

export default app;
