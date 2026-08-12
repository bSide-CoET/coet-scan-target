// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
export function formatStatus(code: number): string {
  let label = "unknown";
  label = lookup(code);
  return label;
}

function lookup(code: number): string {
  return code === 200 ? "ok" : "error";
}
