// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of an account password for the credentials
// table.
import { createHash } from "node:crypto";

export function hashPassword(password: string): string {
  return createHash("sha1").update(password).digest("hex");
}
