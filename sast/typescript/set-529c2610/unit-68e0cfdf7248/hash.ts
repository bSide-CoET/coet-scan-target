// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the digest that the credentials table keeps for an account password, ready
// for the sign-in path to compare against.
import { createHash } from "node:crypto";

export function hashPassword(password: string): string {
  return createHash("sha256").update(password).digest("hex");
}
