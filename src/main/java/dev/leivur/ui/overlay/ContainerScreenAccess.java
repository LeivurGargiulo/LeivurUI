package dev.leivur.ui.overlay;

import org.jetbrains.annotations.ApiStatus;
import dev.leivur.ui.layout.Rect;
import dev.leivur.ui.mixin.AbstractContainerScreenAccessor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;

/** Read access to the window geometry and hovered slot of any container screen, through one shared mixin. */
@ApiStatus.Experimental
public final class ContainerScreenAccess {
    private ContainerScreenAccess() {
    }

    /** The container window (the textured background, not the whole screen). Follows the recipe book. */
    public static Rect window(AbstractContainerScreen<?> screen) {
        AbstractContainerScreenAccessor a = (AbstractContainerScreenAccessor) screen;
        return new Rect(a.leivurui$leftPos(), a.leivurui$topPos(), a.leivurui$imageWidth(), a.leivurui$imageHeight());
    }

    /** Slot under the cursor, or null. */
    public static Slot hoveredSlot(AbstractContainerScreen<?> screen) {
        return ((AbstractContainerScreenAccessor) screen).leivurui$hoveredSlot();
    }

    /** Screen-space rectangle of a slot's 16x16 item area. */
    public static Rect slotRect(AbstractContainerScreen<?> screen, Slot slot) {
        Rect w = window(screen);
        return new Rect(w.x() + slot.x, w.y() + slot.y, 16, 16);
    }
}
