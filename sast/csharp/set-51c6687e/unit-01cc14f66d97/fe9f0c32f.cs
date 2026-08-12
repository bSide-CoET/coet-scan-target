namespace T922690.U92dff6; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class StatusFormatter
{
    public string FormatStatus(int code)
    {
        string label = Lookup(code);
        return label;
    }

    private string Lookup(int code)
    {
        return code == 200 ? "ok" : "error";
    }
}
