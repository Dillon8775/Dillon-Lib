package net.dillon.dillonlib;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.core.DillonLibClient;
import net.dillon.dillonlib.event.FabricClientEvents;
import net.fabricmc.api.ClientModInitializer;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public final class ClientDillonLibFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        FabricClientEvents.registerFabricClientEvents();

        DillonLibClient.cInitialize();
    }
}