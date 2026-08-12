// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that restores a client-held session snapshot and returns its owner.
package tc74f7d.u708a31;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionLoader {

    private static final ObjectInputFilter ALLOWED_CLASSES = ObjectInputFilter.Config.createFilter(
            "tc74f7d.u708a31.SessionLoader$SessionState;java.lang.String;maxdepth=3;!*");

    @PostMapping("/api/session/load")
    public String load(@RequestBody String encodedState) throws IOException, ClassNotFoundException {
        byte[] raw = Base64.getDecoder().decode(encodedState);
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(raw))) {
            in.setObjectInputFilter(ALLOWED_CLASSES);
            SessionState state = (SessionState) in.readObject();
            return state.userId;
        }
    }

    static class SessionState implements Serializable {
        private static final long serialVersionUID = 1L;

        String userId;
    }
}
