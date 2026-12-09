package net.dillon.dillonlib.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.minecraft.commands.suggestions.SerializableCustomSuggestion;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestLiteralString;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.server.MinecraftServer;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Wraps plain Brigadier suggestion lambdas so they are valid in 26.4+ command trees.
 * <p>
 * Since 26.4, Minecraft (and NeoForge's client command merging) expects every custom suggestion
 * provider to be a {@link net.minecraft.commands.suggestions.CustomSuggestion.BrigadierWrapper}.
 * Plain lambdas cause {@code UnsupportedOperationException: Invalid suggestion type} on login.
 * <p>
 * The serializable form is deliberately not {@code ask_server}: NeoForge replaces
 * {@code ask_server} suggestions with a lookup through the client {@code CommandSourceStack}
 * dispatcher, which a {@code BrigadierWrapper} rejects. Any other type makes NeoForge call
 * {@code generate} directly with the client suggestion context, which is what we want.
 * Client commands are never sent over the network, so the serialized value is never used.
 */
@Dill(env = DillEnv.CLIENT)
public class ClientSuggestions {
    private static final SerializableCustomSuggestion CLIENT_ONLY = new SuggestLiteralString(List.of());

    @SuppressWarnings("unchecked")
    public static <S> SuggestionProvider<S> of(SuggestionProvider<S> provider) {
        ServerOnlyCustomSuggestion suggestion = new ServerOnlyCustomSuggestion() {

            @Override
            public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
                return provider.getSuggestions((CommandContext<S>) context, builder);
            }

            @Override
            public CompletableFuture<Suggestions> generate(MinecraftServer server, CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
                return this.generate(context, builder);
            }

            @Override
            public SerializableCustomSuggestion serializable() {
                return CLIENT_ONLY;
            }
        };

        return suggestion.toBrigadier();
    }
}
