// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Validates the requested thumbnail dimensions and returns the pixel count.
package t763129.u819d3e;

public class SizeValidator {

    public int validateSize(int width, int height) {
        if (width <= 0) {
            throw new IllegalArgumentException("width must be positive");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("height must be positive");
        }
        return width * height;
    }
}
