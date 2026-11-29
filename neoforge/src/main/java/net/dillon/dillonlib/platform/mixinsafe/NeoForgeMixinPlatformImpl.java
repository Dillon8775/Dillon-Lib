package net.dillon.dillonlib.platform.mixinsafe;

import net.dillon.dillonlib.core.DillonLibMain;
import net.dillon.dillonlib.platform.info.ModReference;
import net.neoforged.fml.loading.FMLLoader;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class NeoForgeMixinPlatformImpl extends MixinModPlatform {

    @Override
    public String modId() {
        return DillonLibMain.MOD_ID;
    }

    @Override
    public boolean isModLoaded(ModReference mod) {
        return FMLLoader.getCurrent().getLoadingModList().getModFileById(mod.id()) != null;
    }
}