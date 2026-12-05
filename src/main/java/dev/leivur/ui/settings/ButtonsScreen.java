package dev.leivur.ui.settings;

import dev.leivur.ui.config.ConfigBuilder;
import dev.leivur.ui.dialog.ConfirmDialog;
import dev.leivur.ui.logic.ButtonPrefs;
import dev.leivur.ui.overlay.ButtonStore;
import dev.leivur.ui.overlay.ScreenButtons;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.TreeMap;

/** "Screen buttons": show or hide every button that LeivurUI mods add to vanilla screens, and reset where they were dragged. */
@ApiStatus.Internal
public final class ButtonsScreen {
    private ButtonsScreen() {
    }

    public static Screen create(@Nullable Screen parent) {
        ButtonPrefs prefs = ButtonStore.prefs();
        Map<String, Component> all = new TreeMap<>();
        // Saved ids first, so a hidden button (never registered again this session) can still be turned back on.
        for (String id : prefs.savedIds()) all.put(id, Component.literal(id));
        all.putAll(ScreenButtons.known());

        ConfigBuilder b = ConfigBuilder.create(Component.translatable("leivurui.buttons.title"))
                .onSave(ButtonStore::save);
        b.section(Component.translatable("leivurui.buttons.hint").getString());
        if (all.isEmpty()) {
            b.section(Component.translatable("leivurui.buttons.empty").getString());
        }
        for (Map.Entry<String, Component> e : all.entrySet()) {
            String id = e.getKey();
            b.toggle(e.getValue(), () -> prefs.isEnabled(id), v -> prefs.setEnabled(id, v), true);
            b.action(Component.translatable("leivurui.buttons.reset_one", e.getValue()), () -> {
                prefs.resetPosition(id);
                ButtonStore.save();
            });
        }
        Screen[] self = new Screen[1];
        b.action(Component.translatable("leivurui.buttons.reset_all"), () ->
                ConfirmDialog.open(self[0], Component.translatable("leivurui.buttons.reset_all").getString(),
                        Component.translatable("leivurui.buttons.reset_all_confirm").getString(),
                        Component.translatable("leivurui.config.reset_all").getString(), true, () -> {
                            prefs.resetAll();
                            ButtonStore.save();
                        }));
        self[0] = b.build(parent);
        return self[0];
    }
}
