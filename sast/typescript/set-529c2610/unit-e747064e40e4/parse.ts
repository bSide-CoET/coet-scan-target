// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that parses the XML request body with libxmljs and echoes the serialised
// root element back to the caller. Parser behaviour is set through the options
// object passed to parseXml.
import express, { Request, Response } from "express";
import libxmljs from "libxmljs";

const app = express();
app.use(express.text({ type: "*/*" }));

app.post("/xml", (req: Request, res: Response) => {
  const doc = libxmljs.parseXml(req.body, { noent: false, nonet: true });
  res.send(doc.root()?.toString() ?? "");
});

export default app;
