package dev.leivur.ui.demo;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Placeholder gallery. Phase 1 swaps this for a LeivurScreen with one page per component. */
public class GalleryScreen extends Screen {
    private final Screen parent;

    public GalleryScreen(Screen parent) {
        super(Component.translatable("leivurui-demo.gallery.title"));
        this.parent = parent;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        g.centeredText(font, title, width / 2, 20, 0xFFFFFFFF);
        g.centeredText(font, Component.translatable("leivurui-demo.gallery.empty"), width / 2, height / 2, 0xFFAAAAAA);
    }

    @Override
    public void onClose() {
        minecraft.setScreenAndShow(parent);
    }
}
