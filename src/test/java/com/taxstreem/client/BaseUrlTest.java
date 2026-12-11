package com.taxstreem.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class BaseUrlTest {
    @Test
    void trailingSlashesAreDropped() {
        assertEquals("https://api.taxstreem.com", TaxStreemRuntime.trimTrailingSlashes("https://api.taxstreem.com"));
        assertEquals("https://api.taxstreem.com", TaxStreemRuntime.trimTrailingSlashes("https://api.taxstreem.com///"));
        assertEquals("", TaxStreemRuntime.trimTrailingSlashes("///"));
    }

    @Test
    void aLongRunOfSlashesIsQuick() {
        String hostile = "/".repeat(200_000) + "x";
        assertTimeoutPreemptively(Duration.ofSeconds(1), () -> assertEquals(hostile, TaxStreemRuntime.trimTrailingSlashes(hostile)));
    }
}
