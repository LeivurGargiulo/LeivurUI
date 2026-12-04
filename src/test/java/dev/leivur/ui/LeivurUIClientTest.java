package dev.leivur.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeivurUIClientTest {
    @Test
    void modIdMatchesFabricModJson() {
        assertEquals("leivurui", LeivurUIClient.MOD_ID);
    }
}
