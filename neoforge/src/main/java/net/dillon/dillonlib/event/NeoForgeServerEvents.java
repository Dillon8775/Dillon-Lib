package net.dillon.dillonlib.event;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.core.DillonLibMain;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@Dill(env = DillEnv.DEDICATED_SERVER)
@EventBusSubscriber(modid = DillonLibMain.MOD_ID, value = Dist.DEDICATED_SERVER)
public final class NeoForgeServerEvents {
}