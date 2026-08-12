namespace T8bf144.Ue5c2f9; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class StatusFormatter
{
    public string FormatStatus(int code)
    {
        string label = "unknown";
        label = Lookup(code);
        return label;
    }

    private string Lookup(int code)
    {
        return code == 200 ? "ok" : "error";
    }
}
