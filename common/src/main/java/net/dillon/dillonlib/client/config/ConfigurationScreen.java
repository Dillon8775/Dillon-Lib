package net.dillon.dillonlib.client.config;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.dillon.dillonlib.core.DillonLibOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import static net.dillon.dillonlib.client.util.YaclUtil.fixedSizeWebpImage;
import static net.dillon.dillonlib.core.DillonLibMain.dillonLibIdentifier;
import static net.dillon.dillonlib.core.DillonLibOptions.getLibInstance;

/**
 * Configuration screen for DillonLib.
 */
public final class ConfigurationScreen {

    /**
     * @return an identifier for the mods button.
     */
    private static Identifier modsButtonIdentifier(String path) {
        return dillonLibIdentifier("textures/gui/sprites/mods_button/" + path + ".webp");
    }

    public static YetAnotherConfigLib configScreen() {
        return YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("dillonlib"))
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.translatable("dillonlib"))
                                .tooltip(Component.translatable("dillonlib.options.tooltip"))
                                .group(
                                        OptionGroup.createBuilder()
                                                .name(Component.translatable("dillonlib.options.core"))
                                                .description(OptionDescription.of(Component.translatable("dillonlib.options.core.description")))
                                                .option(
                                                        Option.<DillonLibOptions.ModsButton>createBuilder()
                                                                .name(Component.translatable("dillonlib.options.mods_button"))
                                                                .description(value -> {
                                                                    var builder = OptionDescription.createBuilder()
                                                                            .text(Component.translatable("dillonlib.options.mods_button.description"));

                                                                    return switch (value) {
                                                                        case ON -> builder.customImage(fixedSizeWebpImage(modsButtonIdentifier("on"), 171)).build();
                                                                        case SCROLLABLE_LIST -> builder.customImage(fixedSizeWebpImage(modsButtonIdentifier("scrollable_list"), 171)).build();
                                                                        case SCROLLABLE_BUTTON -> builder.customImage(fixedSizeWebpImage(modsButtonIdentifier("scrollable_button"), 171)).build();
                                                                        default -> builder.build();
                                                                    };
                                                                })
                                                                .binding(DillonLibOptions.ModsButton.ON, () -> getLibInstance().core().modsButton, v -> getLibInstance().core().modsButton = v)
                                                                .controller(o -> EnumControllerBuilder.create(o)
                                                                        .enumClass(DillonLibOptions.ModsButton.class)
                                                                        .formatValue(v -> Component.literal(v.getSerializedName())))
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
                                .group(
                                        OptionGroup.createBuilder()
                                                .name(Component.translatable("dillonlib.options.factories"))
                                                .description(OptionDescription.of(Component.translatable("dillonlib.options.factories.description")))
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
                                .build()
                )
                .save(DillonLibOptions.INSTANCE::save)
                .build();
    }
}