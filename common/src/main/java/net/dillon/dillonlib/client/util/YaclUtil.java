package net.dillon.dillonlib.client.util;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionEventListener;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.gui.image.ImageRenderer;
import dev.isxander.yacl3.gui.image.ImageRendererManager;
import dev.isxander.yacl3.gui.image.impl.AnimatedDynamicTextureImage;
import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.component.builder.DebugBuilder;
import net.dillon.dillonlib.client.component.builder.TextureBuilder;
import net.dillon.dillonlib.client.component.debug.LibDebugScreenEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;

import static net.dillon.dillonlib.task.ClientTasks.getMinecraft;

/**
 * Utility class for {@code YACL}.
 * @since 1.3.2
 */
@Dill(env = DillEnv.CLIENT)
public class YaclUtil {

    /**
     * Sets an option as available based on the controller's value.
     */
    public static void setOptionAvailable(Option<Boolean> controller, OptionEventListener.Event event, Option<?> option) {
        setOptionsAvailable(controller, event, List.of(option));
    }

    /**
     * Sets a list of options as available based on the controller's value.
     */
    public static void setOptionsAvailable(Option<Boolean> controller, OptionEventListener.Event event, List<Option<?>> options) {
        setOptionsAvailable(event, controller::pendingValue, options);
    }

    /**
     * Sets an option as available with a custom boolean.
     */
    public static void setOptionAvailable(OptionEventListener.Event event, BooleanSupplier available, Option<?> option) {
        setOptionsAvailable(event, available, List.of(option));
    }

    /**
     * Sets a list of options as available with a custom boolean.
     */
    public static void setOptionsAvailable(OptionEventListener.Event event, BooleanSupplier available, List<Option<?>> options) {
        if (event == OptionEventListener.Event.STATE_CHANGE || event == OptionEventListener.Event.INITIAL) {
            options.forEach(option -> option.setAvailable(available.getAsBoolean()));
        }
    }

    /**
     * @return a custom image renderer for certain options.
     */
    public static ImageRenderer fixedSizeImage(Identifier path, int width, int height) {
        return new ImageRenderer() {
            @Override
            public int render(GuiGraphicsExtractor graphics, int x, int y, int renderWidth, float tickDelta) {
                TextureBuilder.create(graphics, path, x, y, width, height).buildAndBlit(true);
                return height;
            }

            @Override
            public void close() {
            }
        };
    }

    /**
     * @return a fixed-size animated WebP renderer for option descriptions.
     */
    public static CompletableFuture<Optional<ImageRenderer>> fixedSizeWebpImage(Identifier webpTexture, int width) {
        return ImageRendererManager.registerOrGetImage(webpTexture, () -> AnimatedDynamicTextureImage.createWEBPFromTexture(webpTexture))
                .thenApply(renderer -> Optional.of(new ImageRenderer() {
                    @Override
                    public int render(GuiGraphicsExtractor graphics, int x, int y, int renderWidth, float tickDelta) {
                        return renderer.render(graphics, x, y, width, tickDelta);
                    }

                    @Override
                    public void close() {
                    }
                }));
    }

    /**
     * @return a basic debug entry option.
     */
    public static Option<DebugScreenEntryStatus> debugEntryOption(Component name, OptionDescription description, LibDebugScreenEntry value) {
        return debugEntryOptionBuilder(name, description, value).build();
    }

    /**
     * @return a basic debug entry option builder.
     */
    public static Option.Builder<DebugScreenEntryStatus> debugEntryOptionBuilder(Component name, OptionDescription description, LibDebugScreenEntry value) {
        Minecraft minecraft = getMinecraft();
        return Option.<DebugScreenEntryStatus>createBuilder()
                .name(name)
                .description(description)
                .binding(value.status(), () -> minecraft.debugEntries.getStatus(value.entry()), v -> minecraft.debugEntries.setStatus(value.entry(), v))
                .controller(o -> EnumControllerBuilder.create(o)
                        .enumClass(DebugScreenEntryStatus.class)
                        .formatValue(DebugBuilder::debugEntryStatus));
    }
}