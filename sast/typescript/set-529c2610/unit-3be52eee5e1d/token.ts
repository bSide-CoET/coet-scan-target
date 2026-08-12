// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the token that is e-mailed to a user as part of the password-reset
// flow.
const chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

export function resetToken(): string {
  let token = "";
  for (let i = 0; i < 32; i++) {
    token += chars[Math.floor(Math.random() * chars.length)];
  }
  return token;
}
