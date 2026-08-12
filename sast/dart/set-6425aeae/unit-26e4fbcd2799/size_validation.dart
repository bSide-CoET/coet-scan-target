// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Validates the thumbnail dimensions requested by the caller and returns the pixel area.
int validateSize(int width, int height) {
  if (width <= 0) {
    throw ArgumentError('width must be positive');
  }
  if (height <= 0) {
    throw ArgumentError('height must be positive');
  }
  return width * height;
}
