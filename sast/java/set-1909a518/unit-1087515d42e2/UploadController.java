// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that stores an attachment posted by a customer in the upload area.
package t95c019.u311f55;

import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UploadController {

    private static final String UPLOAD_ROOT = "/var/www/uploads";

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("png", "jpg", "pdf");

    @PostMapping("/api/upload")
    public String save(@RequestParam("file") MultipartFile file) throws IOException {
        String submitted = file.getOriginalFilename();
        int dot = submitted == null ? -1 : submitted.lastIndexOf('.');
        String extension =
                dot < 0 ? "" : submitted.substring(dot + 1).toLowerCase(Locale.ROOT);
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("attachment type is not accepted");
        }
        File destination = new File(UPLOAD_ROOT, UUID.randomUUID() + "." + extension);
        file.transferTo(destination);
        return destination.getName();
    }
}
