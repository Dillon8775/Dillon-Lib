package net.dillon.dillonlib.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.dillon.dillonlib.annotation.Reg;
import net.dillon.dillonlib.annotation.Registerable;
import net.dillon.dillonlib.core.DillonLibOptions;
import net.dillon.dillonlib.util.BaseOptions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.dillon.dillonlib.command.ReloadCommonConfigCommand.reloadConfigs;
import static net.dillon.dillonlib.command.ReloadCommonConfigCommand.reloadedMessage;

/**
 * A command to reload an instance of a client-side {@link BaseOptions} instance.
 */
public class ReloadClientConfigCommand {
    private static final List<Reloadable> client_reloadables = new ArrayList<>();

    /**
     * Creates a reloadable config argument.
     * Call this in your mod's main entrypoint, not a loadable instance.
     */
    @Registerable(reg = Reg.CLIENT_INITIALIZER)
    public static void createReloadableForClient(String argument, BaseOptions<?> instance) {
        createReloadableForClient(argument, List.of(instance));
    }

    /**
     * Creates a reloadable config argument.
     * Call this in your mod's main entrypoint, not a loadable instance.
     */
    @Registerable(reg = Reg.CLIENT_INITIALIZER)
    public static void createReloadableForClient(String argument, List<BaseOptions<?>> instances) {
        client_reloadables.add(new Reloadable(argument, instances));
    }

    /**
     * Reloads a config instance.
     */
    private static <S> int executeForClient(S source, Function<S, ClientCommandFeedback> feedback, List<BaseOptions<?>> instances) {
        final int reloaded = reloadConfigs(instances);
        feedback.apply(source).sendSuccess(reloadedMessage(reloaded));
        return 1;
    }

    /**
     * Initializes the {@code DillonLib /dillonlib_configs_client reload} command.
     */
    public static <S> LiteralArgumentBuilder<S> i_(Function<S, ClientCommandFeedback> feedback) {
        LiteralArgumentBuilder<S> reload = LiteralArgumentBuilder.<S>literal("reload")
                .executes(context -> executeForClient(
                                context.getSource(),
                                feedback,
                                List.of(DillonLibOptions.INSTANCE)
                        )
                );

        client_reloadables.forEach(reloadable -> {
            String argumentName = reloadable.argumentName();
            List<BaseOptions<?>> instances = reloadable.instances();

            reload.then(
                    LiteralArgumentBuilder.<S>literal(argumentName)
                            .executes(context -> executeForClient(
                                            context.getSource(),
                                            feedback,
                                            instances
                                    )
                            )
            );
        });

        return LiteralArgumentBuilder.<S>literal("dillonlib_configs_client")
                .then(reload);
    }
}