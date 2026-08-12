// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Reachability check: pings the host named in the query string and returns the output.
import express, { Request, Response } from "express";
import { execFile } from "child_process";

const app = express();

app.get("/ping", (req: Request, res: Response) => {
  const host = String(req.query.host);
  if (!/^[a-zA-Z0-9.-]+$/.test(host)) {
    return res.status(400).send("invalid host");
  }
  execFile("ping", ["-c", "1", host], (err, stdout) => {
    res.type("text/plain").send(stdout);
  });
});

export default app;
