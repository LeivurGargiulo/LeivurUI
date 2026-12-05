package dev.leivur.ui.overlay;

import dev.leivur.ui.logic.ButtonPrefs;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.ApiStatus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Loads and saves the user's button choices ({@code config/leivurui-buttons.txt}). */
@ApiStatus.Internal
public final class ButtonStore {
    private static ButtonPrefs prefs;

    private ButtonStore() {
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("leivurui-buttons.txt");
    }

    public static synchronized ButtonPrefs prefs() {
        if (prefs == null) {
            try {
                Path f = file();
                prefs = Files.exists(f) ? ButtonPrefs.parse(Files.readString(f, StandardCharsets.UTF_8)) : new ButtonPrefs();
            } catch (IOException | RuntimeException e) {
                prefs = new ButtonPrefs();
            }
        }
        return prefs;
    }

    public static synchronized void save() {
        try {
            Files.writeString(file(), prefs().serialize(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
            // a read-only config dir must not crash the game; the choice just lasts this session
        }
    }
}
