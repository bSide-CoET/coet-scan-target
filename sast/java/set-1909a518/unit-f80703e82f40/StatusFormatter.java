// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Renders an HTTP status code as the label shown in the request log.
package t2b1b0f.u152525;

public class StatusFormatter {

    public String formatStatus(int code) {
        String label = "unknown";
        label = lookup(code);
        return label;
    }

    private String lookup(int code) {
        return code == 200 ? "ok" : "error";
    }
}
