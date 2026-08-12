// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Produces the six-digit one-time code sent during two-factor sign-in, zero-padded
// so it always renders at full width.
import { randomInt } from "node:crypto";

export function generateOtp(): string {
  const code = randomInt(0, 1_000_000);
  return code.toString().padStart(6, "0");
}
