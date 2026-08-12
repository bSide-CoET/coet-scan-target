// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
interface User { name: string; }

export function greeting(user: User | null): string {
  if (user === null) {
    log("no user");
    return "Hello, guest";
  }
  return "Hello, " + user.name;
}

function log(msg: string): void {
  console.log(msg);
}
