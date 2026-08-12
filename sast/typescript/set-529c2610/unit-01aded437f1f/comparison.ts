// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
interface Account { id: number; }

export function sameAccount(a: Account, b: Account): boolean {
  return a.id === b.id;
}
