// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the session identifier handed to a user once their login succeeds.
package ta9f81f.ub3e39e;

import java.util.concurrent.atomic.AtomicLong;

public class SessionIdFactory {

    private final AtomicLong sequence = new AtomicLong();

    public String newSessionId(String userName) {
        long value = System.currentTimeMillis() + sequence.incrementAndGet();
        return userName + "-" + Long.toHexString(value);
    }
}
