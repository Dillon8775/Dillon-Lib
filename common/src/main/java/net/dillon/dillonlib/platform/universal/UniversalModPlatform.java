package net.dillon.dillonlib.platform.universal;

import net.dillon.dillonlib.factory.Factories;
import net.dillon.dillonlib.factory.item.SimpleItemGroupFactory;
import net.dillon.dillonlib.platform.Loadable;
import net.dillon.dillonlib.platform.ModPlatform;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.function.Supplier;

/**
 * Platform class which always returns the same value for specific platforms, meaning it's not customizable by your mod. This class is not an instance of loadable, as it does not check for multiple instances of these classes. You should not create your own instance of this platform, because this platform is meant to be final.
 * @since 1.0
 * @see Loadable
 * @see ModPlatform
 */
@ApiStatus.Internal
public abstract class UniversalModPlatform {

    /**
     * Gets the config directory for the supported platform.
     */
    public abstract @NotNull Path configDir();

    /**
     * @return if the environment side is client.
     */
    public abstract boolean isEnvironmentClient();

    /**
     * @return if the environment side is server.
     */
    public abstract boolean isEnvironmentServer();

    /**
     * @return if the game was launched in a development environment.
     */
    public abstract boolean isDevelopmentEnvironment();

    /**
     * @return the common mod version your mod.
     */
    public abstract String commonModVersion(String modId);

    /**
     * Registers an item group when an item group factory is created.
     * @see Factories#registerSimpleItemGroupFactory(Identifier, Component, Supplier, Supplier)
     */
    public abstract void registerItemGroup(SimpleItemGroupFactory simpleItemGroup);

    /**
     * Adds an item to an item group.
     * @see Factories
     */
    public abstract void addItemToGroup(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> stack);
}