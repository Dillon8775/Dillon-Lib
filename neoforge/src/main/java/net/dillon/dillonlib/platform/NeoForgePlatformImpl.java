package net.dillon.dillonlib.platform;

import com.mojang.brigadier.CommandDispatcher;
import net.dillon.dillonlib.core.DillonLibMain;
import net.dillon.dillonlib.platform.info.Platform;
import net.dillon.dillonlib.platform.info.Release;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
public final class NeoForgePlatformImpl extends ModPlatform {

    @Override
    public String modId() {
        return DillonLibMain.MOD_ID;
    }

    @Override
    public @NotNull Release release() {
        return Release.STABLE;
    }

    @Override
    public @NotNull Platform platform() {
        return Platform.NEOFORGE;
    }

    @Override
    public void registerCommonCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandRegistryAccess) {
        DillonLibMain.Events.registerReloadCommand(dispatcher);
    }
}