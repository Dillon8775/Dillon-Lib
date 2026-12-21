package net.dillon.dillonlib.client.screen;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.component.button.PlatformMenuButton;
import net.dillon.dillonlib.core.DillonLibClient;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.ApiStatus;

/**
 * A scrollable list of all of Dillon's configurable mods.
 */
@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public final class DillonLibScrollableModsScreen extends DillonLibMenuScreen {

    public DillonLibScrollableModsScreen(Screen lastScreen) {
        super(lastScreen, Component.translatable("dillonlib.mods").withStyle(ChatFormatting.LIGHT_PURPLE));
    }

    @Override
    public void widgets() {
        // Add all buttons to the screen as one big button
        for (PlatformMenuButton p : DillonLibClient.getOrderedPlatformButtons()) {
            // Continue if buttons are invalid
            if (p == null || p.button() == null) {
                continue;
            }

            // Add button as big button
            Button button = Button.builder(p.button().getButtonMessage(), p.button().getOnPress())
                    .build();

            // Set the tooltip if button has update
            if (p.button().shouldRenderUpdateSprite().getAsBoolean()) {
                button.setTooltip(Tooltip.create(p.button().getUpdateMessage()));
            }

            // Add the button as a big button
            list.addBig(button);
        }
    }

    @Override
    protected void renderModInfo(GuiGraphicsExtractor graphics) {
        DillonLibClient.drawDillonLibInfo(graphics, this);
    }
}