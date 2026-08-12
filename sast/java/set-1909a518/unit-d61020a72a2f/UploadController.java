// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that stores an attachment posted by a customer in the upload area.
package t066e62.uc84ef2;

import java.io.File;
import java.io.IOException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UploadController {

    private static final String UPLOAD_ROOT = "/var/www/uploads";

    @PostMapping("/api/upload")
    public String save(@RequestParam("file") MultipartFile file) throws IOException {
        File destination = new File(UPLOAD_ROOT, file.getOriginalFilename());
        file.transferTo(destination);
        return destination.getName();
    }
}
