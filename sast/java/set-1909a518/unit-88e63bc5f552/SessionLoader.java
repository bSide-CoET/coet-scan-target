// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that restores a client-held session snapshot and returns its owner.
package t5029f0.u597190;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionLoader {

    @PostMapping("/api/session/load")
    public String load(@RequestBody String encodedState) throws IOException, ClassNotFoundException {
        byte[] raw = Base64.getDecoder().decode(encodedState);
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(raw))) {
            SessionState state = (SessionState) in.readObject();
            return state.userId;
        }
    }

    static class SessionState implements Serializable {
        private static final long serialVersionUID = 1L;

        String userId;
    }
}
