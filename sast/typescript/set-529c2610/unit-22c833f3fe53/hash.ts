// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the digest that the credentials table keeps for an account password, ready
// for the sign-in path to compare against.
import bcrypt from "bcrypt";

export async function hashPassword(password: string): Promise<string> {
  return bcrypt.hash(password, 12);
}
