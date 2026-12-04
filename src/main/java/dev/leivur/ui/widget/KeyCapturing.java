package dev.leivur.ui.widget;

/**
 * Implemented by widgets that need raw key presses while active (e.g. a keybind button waiting for a key). A
 * {@link dev.leivur.ui.screen.LeivurScreen} gives them the key before handling ESC, so ESC can be bound or cancel the
 * capture instead of closing the screen.
 */
public interface KeyCapturing {
    boolean capturesKeys();
}
