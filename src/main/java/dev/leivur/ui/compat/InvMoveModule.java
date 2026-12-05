package dev.leivur.ui.compat;

import dev.leivur.ui.overlay.Decorated;
import dev.leivur.ui.screen.LeivurScreen;
import me.pieking1215.invmove.InvMoveConfig;
import me.pieking1215.invmove.module.CVComponent;
import me.pieking1215.invmove.module.ModuleImpl;
import me.pieking1215.invmove.module.config.ConfigBool;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

/**
 * LeivurUI's entry in InvMove (Movement tab, "LeivurUI"). Three switches, all about screens that carry LeivurUI content:
 * <ul>
 *   <li>{@code inventory} (on): the player inventory keeps InvMove's own setting.</li>
 *   <li>{@code containers} (off): chests, furnaces and every other container that has a LeivurUI panel or button.</li>
 *   <li>{@code screens} (off): LeivurUI's own screens (settings, lists, pickers, dialogs).</li>
 * </ul>
 * An off switch stops movement on those screens; an on switch leaves the decision to InvMove. A focused LeivurUI text
 * box always stops movement, so typing WASD in a search box does not walk the player away.
 */
public final class InvMoveModule extends ModuleImpl {
    private final ConfigBool inventory = m_config.bool("leivurui.invmove.inventory", "inventory", true)
            .textFn(InvMoveConfig.MOVEMENT_YES_NO_TEXT);
    private final ConfigBool containers = m_config.bool("leivurui.invmove.containers", "containers", false)
            .textFn(InvMoveConfig.MOVEMENT_YES_NO_TEXT);
    private final ConfigBool screens = m_config.bool("leivurui.invmove.screens", "screens", false)
            .textFn(InvMoveConfig.MOVEMENT_YES_NO_TEXT);

    @Override
    public String getId() {
        return "leivurui";
    }

    @Override
    public CVComponent getTitle() {
        return CVComponent.literal("LeivurUI");
    }

    @Override
    public Movement shouldAllowMovement(Screen screen) {
        if (screen instanceof LeivurScreen) return screens.get() ? Movement.PASS : Movement.SUGGEST_DISABLE;
        if (!(screen instanceof AbstractContainerScreen<?>) || !Decorated.is(screen)) return Movement.PASS;
        if (Decorated.typing(screen)) return Movement.FORCE_DISABLE;
        boolean allowed = screen instanceof InventoryScreen ? inventory.get() : containers.get();
        return allowed ? Movement.PASS : Movement.SUGGEST_DISABLE;
    }
}
