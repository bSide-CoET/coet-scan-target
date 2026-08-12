// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Directory lookup: searches the people branch for the uid given in the query string
// and reports whether the search completed.
import express, { Request, Response } from "express";
import ldap from "ldapjs";

const app = express();
const client = ldap.createClient({ url: "ldap://localhost:389" });

function escapeLdap(value: string): string {
  return value.replace(/[\\*()\u0000]/g, (c) => "\\" + c.charCodeAt(0).toString(16).padStart(2, "0"));
}

app.get("/find", (req: Request, res: Response) => {
  const uid = escapeLdap(String(req.query.uid));
  const filter = `(uid=${uid})`;
  client.search("ou=people,dc=example,dc=com", { filter, scope: "sub" }, (err, results) => {
    res.json({ ok: !err });
  });
});

export default app;
