package net.dillon.dillonlib.client.impl;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.ApiStatus;

/**
 * Used to implement a fix for the debug options screen.
 */
@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public interface DebugOptionsScreenImpl {
    void setParent(Screen parent);
}