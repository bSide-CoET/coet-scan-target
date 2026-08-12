package t59cfbe.u56f052;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Turns rows of string cells into an aligned, human-readable text table.
 *
 * <p>Every method here is pure: no I/O, no process execution, no reflection,
 * and no deserialization.</p>
 */
public final class ReportFormatter {

    private static final String COLUMN_GAP = "  ";

    private ReportFormatter() {
    }

    /**
     * Returns a new list ordered by the given column. A null or blank column
     * name leaves the original order untouched; a row missing that column
     * sorts as if the cell were empty.
     */
    public static List<Map<String, String>> sortByColumn(
            List<Map<String, String>> rows, String sortBy, boolean ascending) {

        List<Map<String, String>> ordered = new ArrayList<>(rows);
        if (sortBy == null || sortBy.isBlank()) {
            return ordered;
        }

        Comparator<Map<String, String>> byColumn =
                Comparator.comparing((Map<String, String> row) -> row.getOrDefault(sortBy, ""));
        ordered.sort(ascending ? byColumn : byColumn.reversed());
        return ordered;
    }

    /** Renders the rows as a fixed-width table with a header and a rule. */
    public static String formatTable(List<Map<String, String>> rows, List<String> columns) {
        Map<String, Integer> widths = new LinkedHashMap<>();
        for (String column : columns) {
            int width = column.length();
            for (Map<String, String> row : rows) {
                width = Math.max(width, row.getOrDefault(column, "").length());
            }
            widths.put(column, width);
        }

        List<String> header = new ArrayList<>(columns.size());
        List<String> rule = new ArrayList<>(columns.size());
        for (String column : columns) {
            int width = widths.getOrDefault(column, column.length());
            header.add(pad(column, width));
            rule.add("-".repeat(width));
        }

        StringBuilder out = new StringBuilder();
        out.append(String.join(COLUMN_GAP, header)).append('\n');
        out.append(String.join(COLUMN_GAP, rule)).append('\n');

        for (Map<String, String> row : rows) {
            List<String> cells = new ArrayList<>(columns.size());
            for (String column : columns) {
                int width = widths.getOrDefault(column, column.length());
                cells.add(pad(row.getOrDefault(column, ""), width));
            }
            out.append(String.join(COLUMN_GAP, cells)).append('\n');
        }

        return out.toString().stripTrailing();
    }

    /** Renders a title banner followed by the aligned table. */
    public static String formatReport(
            String title, List<Map<String, String>> rows, List<String> columns) {

        return title + '\n' + "=".repeat(title.length()) + "\n\n" + formatTable(rows, columns);
    }

    private static String pad(String value, int width) {
        if (value.length() >= width) {
            return value;
        }
        return value + " ".repeat(width - value.length());
    }
}
