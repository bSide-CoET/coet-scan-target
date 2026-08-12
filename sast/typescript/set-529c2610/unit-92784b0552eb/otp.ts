// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Produces the six-digit one-time code sent during two-factor sign-in, zero-padded
// so it always renders at full width.
export function generateOtp(): string {
  const code = Math.floor(Math.random() * 1_000_000);
  return code.toString().padStart(6, "0");
}
