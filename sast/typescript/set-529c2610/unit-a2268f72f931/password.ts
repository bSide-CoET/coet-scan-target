// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of an account password for the credentials
// table.
import { randomBytes, scryptSync } from "node:crypto";

export function hashPassword(password: string): string {
  const salt = randomBytes(16);
  const derived = scryptSync(password, salt, 32);
  return salt.toString("hex") + ":" + derived.toString("hex");
}
