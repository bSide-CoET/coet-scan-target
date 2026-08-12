// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Directory lookup: searches the people branch for the uid given in the query string
// and reports whether the search completed.
import express, { Request, Response } from "express";
import ldap from "ldapjs";

const app = express();
const client = ldap.createClient({ url: "ldap://localhost:389" });

app.get("/find", (req: Request, res: Response) => {
  const filter = `(uid=${req.query.uid})`;
  client.search("ou=people,dc=example,dc=com", { filter, scope: "sub" }, (err, results) => {
    res.json({ ok: !err });
  });
});

export default app;
