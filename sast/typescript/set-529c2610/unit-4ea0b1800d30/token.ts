// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the token that is e-mailed to a user as part of the password-reset
// flow.
import { randomBytes } from "node:crypto";

export function resetToken(): string {
  return randomBytes(24).toString("base64url");
}
