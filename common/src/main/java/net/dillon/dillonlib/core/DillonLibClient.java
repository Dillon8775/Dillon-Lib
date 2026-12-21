package net.dillon.dillonlib.core;

import com.mojang.brigadier.CommandDispatcher;
import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.component.button.PlatformMenuButton;
import net.dillon.dillonlib.client.component.button.UpdatableSpriteButton;
import net.dillon.dillonlib.client.screen.DillonLibScrollableModsScreen;
import net.dillon.dillonlib.client.screen.DillonsModsScreen;
import net.dillon.dillonlib.command.ClientCommandFeedback;
import net.dillon.dillonlib.command.ReloadClientConfigCommand;
import net.dillon.dillonlib.factory.ClientFactories;
import net.dillon.dillonlib.mixin.accessor.ScreenInvoker;
import net.dillon.dillonlib.platform.Platforms;
import net.dillon.dillonlib.task.ClientTasks;
import net.dillon.dillonlib.widespread.DillonsSprites;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ScaledWidgetSprites;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.dillon.dillonlib.task.ClientTasks.getMinecraft;
import static net.dillon.dillonlib.task.ClientTasks.openScreen;

/**
 * {@code Client} initialization entrypoint for DillonLib.
 */
@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public final class DillonLibClient {

    /**
     * Initializes the {@code client-side} of DillonLib.
     */
    public static void cInitialize() {
        DillonLibClient.clientInitializers().forEach(Runnable::run);

        int clientPlatforms = Platforms.forEachClientPlatform(clientModPlatform -> {
            if (!clientModPlatform.modId().equals(DillonLibMain.MOD_ID)) {
                DillonLibMain.LOGGER.info("ClientModPlatform loaded with mod ID {}",
                        clientModPlatform.modId()
                );
            }
        });

        DillonLibMain.LOGGER.info("Loaded {} client platforms", clientPlatforms);
        DillonLibMain.LOGGER.info("(Client) DillonLib has loaded");
    }

    /**
     * @return all client-side initializer methods for {@code client-side only classes.}
     */
    private static List<Runnable> clientInitializers() {
        return List.of(
                ClientFactories::i_
        );
    }

    /**
     * Draw basic DillonLib mod info.
     */
    public static void drawDillonLibInfo(GuiGraphicsExtractor graphics, Screen menuScreen) {
        ClientTasks.drawModInfo(
                graphics,
                menuScreen,
                DillonLibMain.MOD_INFO,
                DillonsSprites.DILLONLIB_LOGO
        );
    }

    /**
     * @return if the Dillon's mods button should be a scrollable list.
     */
    public static boolean isScrollableList() {
        return DillonLibOptions.getLibInstance().core().modsButton.scrollableList();
    }

    /**
     * @return if the Dillon's mods button should be a scrollable button.
     */
    public static boolean isScrollableButton() {
        return DillonLibOptions.getLibInstance().core().modsButton.scrollableButton();
    }

    /**
     * @return the selected mod from the platform menu button list.
     */
    public static int getSelectedModIndex() {
        return DillonLibOptions.getLibInstance().core().selectedMod;
    }

    /**
     * @return if the Dillon's mods button should be added to the title screen.
     */
    public static boolean shouldAddDillonsModButton() {
        return DillonLibOptions.getLibInstance().core().modsButton.enabled() && DillonLibClient.hasPlatformMenuButtons();
    }

    /**
     * The function to use when opening the Dillon's mods screen.
     */
    public static void openDillonsModsScreen(Screen lastScreen) {
        openScreen(isScrollableList()
                ? new DillonLibScrollableModsScreen(lastScreen)
                : new DillonsModsScreen(lastScreen)
        );
    }

    /**
     * Handles mod selection scrolling on the mods button.
     */
    public static void handleModsButtonScroll(UpdatableSpriteButton dillonsModsButton, double mouseX, double mouseY, double scrollY, Screen screen) {
        if (!DillonLibClient.isScrollableButton() || dillonsModsButton == null || !dillonsModsButton.isMouseOver(mouseX, mouseY)) {
            return;
        }

        UpdatableSpriteButton newButton = selectModToConfigure(dillonsModsButton, (int) scrollY, screen);

        if (newButton != dillonsModsButton) {
            ((ScreenInvoker)screen).rebuildAllWidgets();
        }
    }

    /**
     * @return the selected {@link UpdatableSpriteButton} to configure.
     */
    private static UpdatableSpriteButton selectModToConfigure(UpdatableSpriteButton dillonsModsButton, int scrollY, Screen lastScreen) {
        // Gather the collection of ordered platform buttons
        List<PlatformMenuButton> menuButtons = DillonLibClient.getOrderedPlatformButtons();

        // Return the passed button if the button isn't scrollable
        if (!(menuButtons.size() > 1)) {
            return dillonsModsButton;
        }

        // Update selected index
        DillonLibOptions.INSTANCE.update(options -> {
            options.core().selectedMod += scrollY;

            if (getSelectedModIndex() < 0) {
                options.core().selectedMod = menuButtons.size() - 1;
            } else if (getSelectedModIndex() == menuButtons.size()) {
                options.core().selectedMod = 0;
            }
        });

        // Return the new button
        return dillonsModsButton(lastScreen);
    }

    /**
     * Creates the {@code dillon's mods button}.
     */
    public static UpdatableSpriteButton dillonsModsButton(Screen lastScreen) {
        List<PlatformMenuButton> orderedButtons = getOrderedPlatformButtons();

        // Always set to first button in list if size is one
        if (orderedButtons.size() == 1) {
            return orderedButtons.getFirst().button();
        }
        // Attempt to assign selected mod index
        else if (isScrollableButton()) {
            try {
                // Assign to selected index
                return orderedButtons.get(getSelectedModIndex()).button();
            } catch (IndexOutOfBoundsException o) {
                // Catch exception and default to first
                DillonLibMain.LOGGER.warn("Caught invalid menu button index, defaulting to first.");
                return orderedButtons.getFirst().button();
            }
        }

        // Otherwise, continue with default button behavior
        boolean anyModHasUpdate = anyModHasUpdate();
        Component tooltip = anyModHasUpdate
                ? Component.translatable("dillonlib.updates_available")
                : Component.translatable("dillonlib.mods");

        return new UpdatableSpriteButton(
                "Configure Mods",
                20,
                20,
                () -> anyModHasUpdate,
                new ScaledWidgetSprites(DillonsSprites.DILLONLIB_LOGO, 16, 16),
                DillonLibMain.MOD_INFO.hasUpdate()
                        ? Component.translatable("dillonlib.update_available_message", Component.translatable("dillonlib"))
                        : tooltip,
                onPress -> openDillonsModsScreen(lastScreen)
        );
    }

    /**
     * @return if any mod has an update available.
     */
    private static boolean anyModHasUpdate() {
        if (!DillonLibOptions.getLibInstance().core().checkForUpdates) {
            return false;
        }

        if (DillonLibMain.MOD_INFO.hasUpdate()) {
            return true;
        }

        return Platforms.forEachClientPlatformAndReturn(clientModPlatform -> {
            for (PlatformMenuButton p : clientModPlatform.menuButtons()) {
                if (p.button() == null) {
                    continue;
                }

                if (p.button().shouldRenderUpdateSprite().getAsBoolean()) {
                    return true;
                }
            }

            return false;
        });
    }

    /**
     * @return if any platform menu button is registered.
     */
    public static boolean hasPlatformMenuButtons() {
        return !getOrderedPlatformButtons().isEmpty();
    }

    /**
     * @return the list of ordered buttons for each platform.
     */
    public static List<PlatformMenuButton> getOrderedPlatformButtons() {
        List<PlatformMenuButton> orderedButtons = new ArrayList<>();

        // Add each platform menu button to the list
        Platforms.forEachClientPlatform(clientModPlatform -> {
            for (PlatformMenuButton p : clientModPlatform.menuButtons()) {
                if (p == null) {
                    continue;
                }

                UpdatableSpriteButton button = p.button();
                if (button != null && p.visible().getAsBoolean()) {
                    orderedButtons.add(p);
                }
            }
        });

        // Return the sorted list
        PlatformMenuButton.sortButtons(orderedButtons);
        return orderedButtons;
    }

    /**
     * @return the full bright setting component string.
     */
    public static Component toComponentString(Double gamma) {
        long brightness = Math.round(gamma * 100);
        return Component.translatable("options.gamma").append(": ").append(brightness == 0 ? Component.translatable("options.gamma.min") : brightness == 100 ? Component.translatable("options.gamma.max") : Component.literal(String.valueOf(brightness)));
    }

    /**
     * Updates full bright.
     */
    public static void onValueUpdate(Double brightness) {
        Minecraft.getInstance().options.gamma().set(brightness);
    }

    /**
     * Event handling for the client-side of DillonLib.
     */
    public static class Events {

        /**
         * Registers the {@link ReloadClientConfigCommand}.
         */
        public static <S> void registerReloadCommand(CommandDispatcher<S> dispatcher, Function<S, ClientCommandFeedback> feedback) {
            dispatcher.register(ReloadClientConfigCommand.i_(feedback));
        }

        /**
         * Registers all {@code client} commands.
         */
        public static <S> void registerAllClientCommands(CommandDispatcher<S> commandDispatcher, Function<S, ClientCommandFeedback> feedback, CommandBuildContext commandRegistryAccess) {
            Platforms.forEachClientPlatform(modPlatform -> modPlatform.registerClientCommands(commandDispatcher, feedback, commandRegistryAccess));
        }

        /**
         * Runs all client tick events for each platform.
         */
        public static void layClientTicking(LocalPlayer localPlayer) {
            // Tick for client runtime
            Platforms.forEachClientPlatform(clientModPlatform -> clientModPlatform.clientRuntimeTick(getMinecraft(), localPlayer));

            // Only tick if game is paused
            if (localPlayer != null) {
                Platforms.forEachClientPlatform(clientModPlatform -> {
                    if (!getMinecraft().isPaused()) {
                        clientModPlatform.clientGameTick(getMinecraft(), localPlayer);
                    }
                });
            }

            // Tick queued tasks
            DillonLibMain.Events.tickTasks(ClientTasks.getQueuedClientTasks());
        }
    }
}