package dev.leivur.ui.overlay;

import dev.leivur.ui.layout.Rect;
import dev.leivur.ui.logic.SlotGridModel;
import dev.leivur.ui.theme.Palette;
import dev.leivur.ui.theme.ThemeRegistry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * A grid of square cells with a small state each (see {@link SlotGridModel}). Click a cell to advance its state, or
 * press and drag across several to paint them all with the same state. Generalizes StashRange's lock grid: the mod maps
 * cells to slots and decides what the states mean.
 */
public final class SlotGrid extends AbstractWidget {
    /** Draws one cell. {@code state} is the model state; {@code hovered} is true under the cursor. */
    @FunctionalInterface
    public interface CellPainter {
        void paint(GuiGraphicsExtractor g, Rect cell, int index, int state, boolean hovered);
    }

    private final SlotGridModel model;
    private final int cell;
    private final int gap;
    private final CellPainter painter;
    private final Runnable onChange;

    public SlotGrid(int x, int y, int cell, int gap, SlotGridModel model, CellPainter painter, Runnable onChange) {
        super(x, y, model.bounds(0, 0, cell, gap).w(), model.bounds(0, 0, cell, gap).h(), Component.empty());
        this.model = model;
        this.cell = cell;
        this.gap = gap;
        this.painter = painter;
        this.onChange = onChange;
    }

    /** Off cells are plain; on cells (state 1) are filled with the accent; further states use the given colors. */
    public static CellPainter defaultPainter(int... stateColors) {
        return (g, r, index, state, hovered) -> {
            Palette p = ThemeRegistry.current().palette();
            g.fill(r.x(), r.y(), r.right(), r.bottom(), hovered ? p.rowHover() : p.panelAlt());
            if (state > 0) {
                int color = state - 1 < stateColors.length ? stateColors[state - 1] : p.accent();
                g.fill(r.x() + 1, r.y() + 1, r.right() - 1, r.bottom() - 1, color);
            }
            g.outline(r.x(), r.y(), r.w(), r.h(), p.popupBorder());
        };
    }

    public SlotGridModel model() {
        return model;
    }

    private Rect area() {
        return new Rect(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        Rect area = area();
        int hover = model.cellAt(area, cell, gap, mouseX, mouseY);
        for (int i = 0; i < model.size(); i++) {
            painter.paint(g, model.cellRect(area, cell, gap, i), i, model.get(i), i == hover);
        }
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        if (model.beginPaint(model.cellAt(area(), cell, gap, event.x(), event.y()))) onChange.run();
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dx, double dy) {
        if (model.dragTo(model.cellAt(area(), cell, gap, event.x(), event.y()))) onChange.run();
    }

    @Override
    public void onRelease(MouseButtonEvent event) {
        model.endPaint();
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput out) {
        out.add(NarratedElementType.TITLE, Component.literal(model.columns() + " by " + model.rows() + " slot grid"));
    }
}
