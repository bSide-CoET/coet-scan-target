// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Order detail endpoint: loads the order named by the path id and returns it as JSON.
// A missing order answers 404; a caller who does not own the order answers 403.
// Ownership is settled by comparing the order's owner id against the caller's.
import express, { Request, Response } from "express";
import { orders } from "./db";

const app = express();

app.get("/orders/:id", async (req: Request, res: Response) => {
  const userId = req.session?.userId;
  if (!userId) return res.status(401).end();
  const order = await orders.find(req.params.id);
  if (!order) return res.status(404).end();
  // Reject the request when the order's owner id is not the caller's.
  if (order.ownerId !== userId) {
    return res.status(403).end();
  }
  res.json(order);
});

export default app;
