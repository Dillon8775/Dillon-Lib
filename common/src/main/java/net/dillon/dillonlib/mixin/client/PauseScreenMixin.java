package net.dillon.dillonlib.mixin.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.dillon.dillonlib.client.component.PlatformMenuButton;
import net.dillon.dillonlib.client.screen.DillonsModsScreen;
import net.dillon.dillonlib.core.DillonLibClient;
import net.dillon.dillonlib.core.DillonLibOptions;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PauseScreen.class, priority = 2000)
public class PauseScreenMixin extends Screen {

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
        if (!DillonLibOptions.getLibInstance().core().modsButton || !DillonsModsScreen.hasPlatformMenuButtons()) {
            return;
        }

        iconButtonRow.addChild(DillonLibClient.configureModsButton(this));
    }
}