package net.dillon.dillonlib;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.core.DillonLibServer;
import net.dillon.dillonlib.event.FabricServerEvents;
import net.fabricmc.api.DedicatedServerModInitializer;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@Dill(env = DillEnv.DEDICATED_SERVER)
public final class ServerDillonLibFabric implements DedicatedServerModInitializer {

    @Override
    public void onInitializeServer() {
        FabricServerEvents.registerFabricServerEvents();

        DillonLibServer.sInitialize();
    }
}