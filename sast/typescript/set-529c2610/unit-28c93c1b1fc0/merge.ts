// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Recursively merges the source object's keys into the target object.
export function merge(target: any, source: any): any {
  for (const key in source) {
    if (typeof source[key] === "object" && source[key] !== null) {
      if (typeof target[key] !== "object") target[key] = {};
      merge(target[key], source[key]);
    } else {
      target[key] = source[key];
    }
  }
  return target;
}

export function applyConfig(userInput: Record<string, unknown>): any {
  const config: Record<string, unknown> = {};
  return merge(config, userInput);
}
