# Fixture for the CoET vulnerability benchmark. Do NOT deploy.
def validate_size(width, height):
    if width <= 0:
        raise ValueError("width must be positive")
    if height <= 0:
        raise ValueError("height must be positive")
    return width * height
