// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Proxy endpoint: retrieves the URL named in the query string and relays the body.
import express, { Request, Response } from "express";
import axios from "axios";

const app = express();

app.get("/fetch", async (req: Request, res: Response) => {
  const url = String(req.query.url);
  const upstream = await axios.get(url);
  res.send(upstream.data);
});

export default app;
