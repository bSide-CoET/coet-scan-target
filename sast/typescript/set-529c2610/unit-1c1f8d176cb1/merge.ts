// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Recursively merges the source object's keys into the target object.
const DANGEROUS = new Set(["__proto__", "constructor", "prototype"]);

export function merge(target: any, source: any): any {
  for (const key of Object.keys(source)) {
    if (DANGEROUS.has(key)) continue;
    const value = source[key];
    if (typeof value === "object" && value !== null) {
      if (typeof target[key] !== "object" || target[key] === null) target[key] = {};
      merge(target[key], value);
    } else {
      target[key] = value;
    }
  }
  return target;
}

export function applyConfig(userInput: Record<string, unknown>): any {
  const config: Record<string, unknown> = {};
  return merge(config, userInput);
}
