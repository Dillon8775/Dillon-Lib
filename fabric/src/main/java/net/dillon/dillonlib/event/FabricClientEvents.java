package net.dillon.dillonlib.event;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.command.FabricClientCommandFeedback;
import net.dillon.dillonlib.core.DillonLibClient;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public final class FabricClientEvents {

    public static void registerFabricClientEvents() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, buildContext) -> {
            DillonLibClient.Events.registerAllClientCommands(dispatcher, FabricClientCommandFeedback::new, buildContext);
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            DillonLibClient.Events.layClientTicking(client.player);
        });
    }
}