// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that renders a Handlebars template with the request's user value bound
// into it and returns the resulting HTML.
import express, { Request, Response } from "express";
import handlebars from "handlebars";

const app = express();
app.use(express.json());

app.post("/render", (req: Request, res: Response) => {
  const template = handlebars.compile(req.body.template);
  const html = template({ user: req.body.user });
  res.send(html);
});

export default app;
