// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Post-login bounce route: reads the `next` query parameter and issues the
// redirect that ends the login flow.
import express, { Request, Response } from "express";

const app = express();

app.get("/go", (req: Request, res: Response) => {
  res.redirect(String(req.query.next));
});

export default app;
