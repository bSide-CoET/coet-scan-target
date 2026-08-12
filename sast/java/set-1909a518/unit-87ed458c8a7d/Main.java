package t59cfbe.u56f052;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Entry point: seeds a small staff table into a private temporary
 * directory, reads it back through {@link ReportRepository}, sorts it and
 * prints an aligned report, then removes the directory again.
 */
public final class Main {

    private static final List<String> COLUMNS = List.of("name", "department", "status");
    private static final String TABLE_NAME = "staff.csv";

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        Path workspace = Files.createTempDirectory("baseline-reports-");
        try {
            ReportRepository repository = new ReportRepository(workspace);
            repository.save(TABLE_NAME, seedTable());

            CsvTable table = repository.load(TABLE_NAME);
            List<Map<String, String>> ordered =
                    ReportFormatter.sortByColumn(table.rows(), "name", true);

            System.out.println(ReportFormatter.formatReport("Staff Report", ordered, table.columns()));
            System.out.println();
            System.out.println("tables in workspace: " + repository.listTables());
        } finally {
            deleteRecursively(workspace);
        }
    }

    private static CsvTable seedTable() {
        return CsvTable.of(COLUMNS, List.of(
                Map.of("name", "Ada Lovelace", "department", "Engineering", "status", "Active"),
                Map.of("name", "Grace Hopper", "department", "Engineering", "status", "Active"),
                Map.of("name", "Alan Turing", "department", "Research", "status", "On Leave"),
                Map.of("name", "Katherine Johnson", "department", "Research, Flight", "status", "Active")));
    }

    private static void deleteRecursively(Path directory) throws IOException {
        try (Stream<Path> paths = Files.walk(directory)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(path);
            }
        }
    }
}
