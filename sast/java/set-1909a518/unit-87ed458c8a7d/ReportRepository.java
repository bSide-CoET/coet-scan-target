package t59cfbe.u56f052;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Reads and writes tables inside one fixed directory.
 *
 * <p>A caller names a table, never a path. The name must match
 * {@link #SAFE_NAME}, which admits no separator, no parent reference and no
 * leading dot, and the resolved path is checked to still sit under the
 * normalized base directory before any file is opened.</p>
 */
public final class ReportRepository {

    private static final Pattern SAFE_NAME = Pattern.compile("[A-Za-z0-9][A-Za-z0-9._-]{0,63}");
    private static final String TABLE_SUFFIX = ".csv";

    private final Path baseDirectory;

    public ReportRepository(Path baseDirectory) {
        this.baseDirectory = baseDirectory.toAbsolutePath().normalize();
    }

    /** The directory every table of this repository lives in. */
    public Path baseDirectory() {
        return baseDirectory;
    }

    /** Reads one table as UTF-8 text and parses it. */
    public CsvTable load(String name) throws IOException {
        Path file = resolve(name);
        if (!Files.isRegularFile(file)) {
            throw new NoSuchFileException(name);
        }
        return CsvTable.parse(Files.readAllLines(file, StandardCharsets.UTF_8));
    }

    /** Writes one table as UTF-8 text, replacing any previous content. */
    public void save(String name, CsvTable table) throws IOException {
        Files.writeString(resolve(name), table.render(), StandardCharsets.UTF_8);
    }

    /** Lists the table names present in the base directory, sorted. */
    public List<String> listTables() throws IOException {
        List<String> names = new ArrayList<>();
        try (Stream<Path> entries = Files.list(baseDirectory)) {
            entries.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(name -> name.endsWith(TABLE_SUFFIX))
                    .sorted()
                    .forEach(names::add);
        }
        return names;
    }

    private Path resolve(String name) {
        if (name == null || !SAFE_NAME.matcher(name).matches()) {
            throw new IllegalArgumentException("Table name must match " + SAFE_NAME.pattern());
        }

        Path candidate = baseDirectory.resolve(name).normalize();
        if (!candidate.startsWith(baseDirectory) || candidate.equals(baseDirectory)) {
            throw new IllegalArgumentException("Table name must resolve inside the base directory");
        }
        return candidate;
    }
}
