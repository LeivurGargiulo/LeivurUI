package dev.leivur.ui;

import net.fabricmc.api.ClientModInitializer;

/** Entrypoint of the LeivurUI library. It only exposes the API; it registers nothing in game. */
public class LeivurUIClient implements ClientModInitializer {
    public static final String MOD_ID = "leivurui";

    @Override
    public void onInitializeClient() {
        // Intentionally empty: the library is passive until a mod uses it.
    }
}
