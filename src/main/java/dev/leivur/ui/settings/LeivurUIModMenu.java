package dev.leivur.ui.settings;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.leivur.ui.config.ModMenuSupport;

/** Mod Menu entry for LeivurUI itself: the "Screen buttons" screen. */
public class LeivurUIModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return ModMenuSupport.factory(ButtonsScreen::create);
    }
}
