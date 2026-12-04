package dev.leivur.ui.demo;

import dev.leivur.ui.layout.Grid;
import dev.leivur.ui.layout.Rect;
import dev.leivur.ui.layout.UiLayout;
import dev.leivur.ui.screen.LeivurScreen;
import dev.leivur.ui.theme.Palette;
import dev.leivur.ui.theme.ThemeRegistry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import net.minecraft.client.gui.screens.Screen;

import java.util.List;

/** Component gallery. Phase 1: theme switcher and the palette swatches. Later phases add one page per module. */
public class GalleryScreen extends LeivurScreen {
    private record Swatch(String name, int color) {
    }

    public GalleryScreen(@Nullable Screen parent) {
        super(Component.translatable("leivurui-demo.gallery.title"), parent);
    }

    @Override
    protected void init() {
        UiLayout l = layout();
        Rect area = contentArea();
        this.addRenderableWidget(Button.builder(themeLabel(), b -> {
            ThemeRegistry.cycle();
            b.setMessage(themeLabel());
        }).bounds(l.left(), area.y(), l.width(), theme().buttonHeight()).build());
        addDoneButton();
    }

    private static Component themeLabel() {
        return Component.literal("Theme: " + ThemeRegistry.current().id());
    }

    private List<Swatch> swatches() {
        Palette p = palette();
        return List.of(new Swatch("text", p.text()), new Swatch("muted", p.textMuted()), new Swatch("dim", p.textDim()),
                new Swatch("panel", p.panel()), new Swatch("panelAlt", p.panelAlt()), new Swatch("popup", p.popupFill()),
                new Swatch("border", p.popupBorder()), new Swatch("hover", p.rowHover()),
                new Swatch("selected", p.rowSelected()), new Swatch("accent", p.accent()),
                new Swatch("positive", p.positive()), new Swatch("negative", p.negative()),
                new Swatch("warning", p.warning()));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        Rect area = contentArea();
        Rect grid = new Rect(area.x(), area.y() + theme().buttonHeight() + theme().gap() * 2, area.w(),
                Math.max(0, area.h() - theme().buttonHeight() - theme().gap() * 2));
        List<Swatch> sw = swatches();
        int gap = 12; // room for the label under each swatch
        int cellW = (grid.w() - gap * 3) / 4;
        List<Rect> cells = Grid.fixed(grid, sw.size(), cellW, 26, gap);
        for (int i = 0; i < sw.size(); i++) {
            Rect c = cells.get(i);
            if (c.bottom() > grid.bottom()) break;
            g.fill(c.x(), c.y(), c.right(), c.bottom(), palette().popupBorder());
            g.fill(c.x() + 1, c.y() + 1, c.right() - 1, c.bottom() - 1, sw.get(i).color());
            g.text(this.font, sw.get(i).name(), c.x() + 3, c.bottom() + 2, palette().textMuted());
        }
    }
}
