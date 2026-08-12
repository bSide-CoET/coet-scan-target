// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns the text of a stored document from the document library.
package t9289ff.uf27fec;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DocumentReader {

    private static final Path BASE_DIR = Paths.get("/var/app/documents");

    @GetMapping("/api/documents/read")
    public String read(@RequestParam("fileName") String fileName) throws IOException {
        Path target = BASE_DIR.resolve(fileName);
        return Files.readString(target, StandardCharsets.UTF_8);
    }
}
