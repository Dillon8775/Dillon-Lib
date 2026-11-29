package net.dillon.dillonlib.client.config;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.dillon.dillonlib.core.DillonLibMain;
import net.dillon.dillonlib.core.DillonLibOptions;
import net.dillon.dillonlib.util.YaclOneConfigBridge;
import net.minecraft.network.chat.Component;

import static net.dillon.dillonlib.core.DillonLibOptions.getLibInstance;

/**
 * Configuration screen for DillonLib.
 */
public final class ConfigurationScreen {

    public static YetAnotherConfigLib configScreen() {
        return YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("dillonlib"))
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.translatable("dillonlib.options.core"))
                                .tooltip(Component.translatable("dillonlib.options.core.tooltip"))
                                .option(
                                        Option.<Boolean>createBuilder()
                                                .name(Component.translatable("dillonlib.options.mods_button"))
                                                .description(OptionDescription.of(Component.translatable("dillonlib.options.mods_button.description")))
                                                .binding(true, () -> getLibInstance().core().modsButton, v -> getLibInstance().core().modsButton = v)
                                                .controller(TickBoxControllerBuilder::create)
                                                .build()
                                )
                                .option(
                                        Option.<Boolean>createBuilder()
                                                .name(Component.translatable("dillonlib.options.check_for_updates"))
                                                .description(OptionDescription.of(Component.translatable("dillonlib.options.check_for_updates.description")))
                                                .binding(true, () -> getLibInstance().core().checkForUpdates, v -> getLibInstance().core().checkForUpdates = v)
                                                .controller(TickBoxControllerBuilder::create)
                                                .flag(OptionFlag.GAME_RESTART)
                                                .build()
                                )
                                .build()
                )
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.translatable("dillonlib.options.factories"))
                                .tooltip(Component.translatable("dillonlib.options.factories.tooltip"))
                                .option(
                                        Option.<Boolean>createBuilder()
                                                .name(Component.translatable("dillonlib.options.apply_fullbright_if_required"))
                                                .description(OptionDescription.of(Component.translatable("dillonlib.options.apply_fullbright_if_required.description")))
                                                .binding(true, () -> getLibInstance().factories().applyFullBrightIfRequired, v -> getLibInstance().factories().applyFullBrightIfRequired = v)
                                                .controller(TickBoxControllerBuilder::create)
                                                .flag(OptionFlag.GAME_RESTART)
                                                .build()
                                )
                                .build()
                )
                .save(() -> {
                    DillonLibOptions.INSTANCE.save();
                    YaclOneConfigBridge.reparse(DillonLibMain.MOD_ID, configScreen());
                })
                .build();
    }
}