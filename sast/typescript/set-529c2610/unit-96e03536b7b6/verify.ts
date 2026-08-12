// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Decodes an incoming JWT with the service secret and returns its claims payload
// to the caller.
import jwt from "jsonwebtoken";

const secret = "REPLACE_WITH_REAL_SECRET_fake_dev_value";

export function verifyToken(token: string): any {
  return jwt.verify(token, secret, { algorithms: ["none", "HS256"] });
}
