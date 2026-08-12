// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Client for the upstream login API: posts the account credentials and returns the
// session token from the response body.
import axios from "axios";

export async function login(username: string, password: string): Promise<string> {
  const res = await axios.post("https://api.example.com/login", {
    username,
    password,
  });
  return res.data.token;
}
