// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that looks up a user row by id and returns the matching rows as JSON.
import express, { Request, Response } from "express";
import mysql from "mysql2";

const app = express();
const db = mysql.createConnection({ host: "localhost", user: "app", database: "shop" });

app.get("/user", (req: Request, res: Response) => {
  const id = String(req.query.id);
  const sql = "SELECT id, name, email FROM users WHERE id = ?";
  db.query(sql, [id], (err, rows) => {
    res.json(rows);
  });
});

export default app;
