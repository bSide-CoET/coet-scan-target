package t59cfbe.u56f052;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * An in-memory table of string cells, parsed from and rendered back to a
 * small comma-separated text format.
 *
 * <p>Parsing is a pure string operation: it never evaluates a cell, never
 * resolves a cell as a path, and never passes a cell to any interpreter.</p>
 */
public final class CsvTable {

    private static final char SEPARATOR = ',';
    private static final char QUOTE = '"';
    private static final String COMMENT_PREFIX = "#";

    private final List<String> columns;
    private final List<Map<String, String>> rows;

    private CsvTable(List<String> columns, List<Map<String, String>> rows) {
        this.columns = List.copyOf(columns);
        List<Map<String, String>> copies = new ArrayList<>(rows.size());
        for (Map<String, String> row : rows) {
            copies.add(Map.copyOf(row));
        }
        this.rows = List.copyOf(copies);
    }

    /** Builds a table from an explicit column list and row list. */
    public static CsvTable of(List<String> columns, List<Map<String, String>> rows) {
        return new CsvTable(columns, rows);
    }

    /**
     * Parses delimited text: the first non-blank, non-comment line names the
     * columns, and every later line supplies one row. Short rows are padded
     * with empty cells; extra cells beyond the header are discarded.
     */
    public static CsvTable parse(List<String> lines) {
        List<String> header = null;
        List<Map<String, String>> rows = new ArrayList<>();

        for (String line : lines) {
            String leading = line.stripLeading();
            if (leading.isEmpty() || leading.startsWith(COMMENT_PREFIX)) {
                continue;
            }

            List<String> cells = splitLine(line);
            if (header == null) {
                header = cells;
                continue;
            }

            Map<String, String> row = new LinkedHashMap<>();
            for (int i = 0; i < header.size(); i++) {
                row.put(header.get(i), i < cells.size() ? cells.get(i) : "");
            }
            rows.add(row);
        }

        return new CsvTable(header == null ? List.of() : header, rows);
    }

    /** The column names, in file order. */
    public List<String> columns() {
        return columns;
    }

    /** The rows, each keyed by column name. */
    public List<Map<String, String>> rows() {
        return rows;
    }

    /** Renders the table back to delimited text, quoting where required. */
    public String render() {
        StringBuilder out = new StringBuilder();

        List<String> headerCells = new ArrayList<>(columns.size());
        for (String column : columns) {
            headerCells.add(escape(column));
        }
        out.append(String.join(String.valueOf(SEPARATOR), headerCells)).append('\n');

        for (Map<String, String> row : rows) {
            List<String> cells = new ArrayList<>(columns.size());
            for (String column : columns) {
                cells.add(escape(row.getOrDefault(column, "")));
            }
            out.append(String.join(String.valueOf(SEPARATOR), cells)).append('\n');
        }

        return out.toString();
    }

    private static List<String> splitLine(String line) {
        List<String> cells = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        boolean sawQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c != QUOTE) {
                    current.append(c);
                } else if (i + 1 < line.length() && line.charAt(i + 1) == QUOTE) {
                    current.append(QUOTE);
                    i++;
                } else {
                    inQuotes = false;
                }
            } else if (c == QUOTE) {
                inQuotes = true;
                sawQuotes = true;
            } else if (c == SEPARATOR) {
                cells.add(finishCell(current, sawQuotes));
                current.setLength(0);
                sawQuotes = false;
            } else {
                current.append(c);
            }
        }

        cells.add(finishCell(current, sawQuotes));
        return cells;
    }

    private static String finishCell(StringBuilder current, boolean sawQuotes) {
        String value = current.toString();
        return sawQuotes ? value : value.strip();
    }

    private static String escape(String value) {
        boolean needsQuoting = value.indexOf(SEPARATOR) >= 0
                || value.indexOf(QUOTE) >= 0
                || value.indexOf('\n') >= 0
                || !value.equals(value.strip());
        if (!needsQuoting) {
            return value;
        }
        return QUOTE + value.replace(String.valueOf(QUOTE), "\"\"") + QUOTE;
    }
}
