namespace T4d19bd.U675f87; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class SizeValidator
{
    public int ValidateSize(int width, int height)
    {
        if (width <= 0)
            throw new System.ArgumentException("width must be positive");
        if (height <= 0)
            throw new System.ArgumentException("height must be positive");
        return width * height;
    }
}
