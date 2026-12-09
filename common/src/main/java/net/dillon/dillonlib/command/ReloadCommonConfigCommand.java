package net.dillon.dillonlib.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.dillon.dillonlib.annotation.Reg;
import net.dillon.dillonlib.annotation.Registerable;
import net.dillon.dillonlib.core.DillonLibOptions;
import net.dillon.dillonlib.util.BaseOptions;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * A command to reload an instance of a common-side {@link BaseOptions}.
 */
public class ReloadCommonConfigCommand {
    private static final List<Reloadable> common_reloadables = new ArrayList<>();

    /**
     * Creates a reloadable config argument.
     * Call this in your mod's main entrypoint, not a loadable instance.
     */
    @Registerable(reg = Reg.COMMON_INITIALIZER)
    public static void createReloadableForCommon(String argument, BaseOptions<?> instance) {
        createReloadableForCommon(argument, List.of(instance));
    }

    /**
     * Creates a reloadable config argument.
     * Call this in your mod's main entrypoint, not a loadable instance.
     */
    @Registerable(reg = Reg.COMMON_INITIALIZER)
    public static void createReloadableForCommon(String argument, List<BaseOptions<?>> instances) {
        common_reloadables.add(new Reloadable(argument, instances));
    }

    /**
     * Reloads a config instance.
     */
    private static int executeForCommon(CommandSourceStack source, List<BaseOptions<?>> instances) {
        final int reloaded = reloadConfigs(instances);
        source.sendSuccess(() -> reloadedMessage(reloaded), true);
        return 1;
    }

    /**
     * Initializes the {@code DillonLib /dillonlib_configs_common reload} command.
     */
    public static void i_(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> reload = Commands.literal("reload")
                .executes(context -> executeForCommon(
                                context.getSource(),
                                List.of(DillonLibOptions.INSTANCE)
                        )
                );

        common_reloadables.forEach(reloadable -> {
            String argumentName = reloadable.argumentName();
            List<BaseOptions<?>> instances = reloadable.instances();

            reload.then(
                    Commands.literal(argumentName)
                            .executes(context -> executeForCommon(
                                            context.getSource(),
                                            instances
                                    )
                            )
            );
        });

        dispatcher.register(
                Commands.literal("dillonlib_configs_common")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                        .then(reload)
        );
    }

    /**
     * Reloads a list of configs.
     */
    protected static int reloadConfigs(List<BaseOptions<?>> instances) {
        int i = 0;

        for (BaseOptions<?> instance : instances) {
            instance.load();
            i++;
        }

        return i;
    }

    /**
     * @return the loaded message.
     */
    protected static Component reloadedMessage(int reloaded) {
        return Component.translatable("dillonlib.command.config_reloaded", reloaded);
    }
}