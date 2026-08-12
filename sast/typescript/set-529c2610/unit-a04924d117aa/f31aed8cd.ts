// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
export function validateSize(width: number, height: number): number {
  if (width <= 0) {
    throw new Error("width must be positive");
  }
  if (height <= 0) {
    throw new Error("height must be positive");
  }
  return width * height;
}
