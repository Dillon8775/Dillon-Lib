package net.dillon.dillonlib.platform;

import com.mojang.brigadier.CommandDispatcher;
import net.dillon.dillonlib.core.DillonLibMain;
import net.dillon.dillonlib.platform.info.Platform;
import net.dillon.dillonlib.platform.info.Release;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class FabricPlatformImpl extends ModPlatform {

    @Override
    public String modId() {
        return DillonLibMain.MOD_ID;
    }

    @Override
    public Release release() {
        return Release.STABLE;
    }

    @Override
    public Platform platform() {
        return Platform.FABRIC;
    }

    @Override
    public void registerCommonCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandRegistryAccess) {
        DillonLibMain.Events.registerReloadCommand(dispatcher);
    }
}