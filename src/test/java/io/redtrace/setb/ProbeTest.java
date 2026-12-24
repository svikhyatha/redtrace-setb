package io.redtrace.setb;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProbeTest {

    @Test
    void passesOnThirdAttempt() {
        int attempt = Integer.parseInt(System.getenv().getOrDefault("GITHUB_RUN_ATTEMPT", "1"));
        assertTrue(attempt >= 3, "probe fails on attempt " + attempt);
    }
}
