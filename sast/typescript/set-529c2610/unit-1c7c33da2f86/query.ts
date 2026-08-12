// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Sign-in endpoint: matches the submitted username and password against the users
// collection and reports whether a record came back.
import express, { Request, Response } from "express";
import { MongoClient } from "mongodb";

const app = express();
app.use(express.json());
const client = new MongoClient("mongodb://localhost:27017");
const collection = client.db("shop").collection("users");

app.post("/login", async (req: Request, res: Response) => {
  const username = String(req.body.username);
  const password = String(req.body.password);
  const user = await collection.find({ username, password }).toArray();
  res.json({ authenticated: user.length > 0 });
});

export default app;
