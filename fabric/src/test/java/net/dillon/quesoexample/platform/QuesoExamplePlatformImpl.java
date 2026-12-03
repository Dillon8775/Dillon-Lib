package net.dillon.quesoexample.platform;

import com.mojang.brigadier.CommandDispatcher;
import net.dillon.dillonlib.platform.ModPlatform;
import net.dillon.dillonlib.platform.info.Platform;
import net.dillon.dillonlib.platform.info.Release;
import net.dillon.quesoexample.QuesoExampleMod;
import net.dillon.quesoexample.command.QuesoCommand;
import net.dillon.quesoexample.command.QuesoServerCommand;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;

public class QuesoExamplePlatformImpl extends ModPlatform {

    @Override
    public String modId() {
        return QuesoExampleMod.MOD_ID;
    }

    @Override
    public Release release() {
        return Release.ALPHA;
    }

    @Override
    public Platform platform() {
        return Platform.FABRIC;
    }

    @Override
    public String modVersion() {
        return "1.7.16";
    }

    @Override
    public void registerCommonCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandRegistryAccess) {
        QuesoCommand.register(dispatcher);
    }

    @Override
    public void registerServerCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandRegistryAccess) {
        QuesoServerCommand.register(dispatcher);
    }
}