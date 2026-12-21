package net.dillon.dillonlib.mixin.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.dillon.dillonlib.client.component.button.PlatformMenuButton;
import net.dillon.dillonlib.client.component.button.UpdatableSpriteButton;
import net.dillon.dillonlib.core.DillonLibClient;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PauseScreen.class, priority = 2000)
public class PauseScreenMixin extends Screen {
    @Unique
    private UpdatableSpriteButton dillonsModsButton;

    public PauseScreenMixin(Component title) {
        super(title);
    }

    /**
     * Adds all {@link PlatformMenuButton}s to the pause screen.
     */
    @Definition(id = "helper", local = @Local(type = GridLayout.RowHelper.class, name = "helper"))
    @Definition(id = "addChild", method = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;ILnet/minecraft/client/gui/layouts/LayoutSettings;)Lnet/minecraft/client/gui/layouts/LayoutElement;")
    @Definition(id = "iconButtonRow", local = @Local(type = LinearLayout.class, name = "iconButtonRow"))
    @Expression("helper.addChild(iconButtonRow, 2, ?)")
    @Inject(method = "createPauseMenu", at = @At("MIXINEXTRAS:EXPRESSION"))
    private void addQualityOfQuesoButtons(CallbackInfo ci, @Local(name = "iconButtonRow") LinearLayout iconButtonRow) {
        if (!DillonLibClient.shouldAddDillonsModButton()) {
            return;
        }

        dillonsModsButton = iconButtonRow.addChild(DillonLibClient.dillonsModsButton(this));
    }

    /**
     * Implements logic for selecting mods to configure.
     */
    @Override
    public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        DillonLibClient.handleModsButtonScroll(dillonsModsButton, x, y, (int)scrollY, this);
        return super.mouseScrolled(x, y, scrollX, scrollY);
    }
}