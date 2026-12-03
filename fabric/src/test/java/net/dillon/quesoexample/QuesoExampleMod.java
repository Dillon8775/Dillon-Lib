package net.dillon.quesoexample;

import net.dillon.dillonlib.factory.Factories;
import net.dillon.quesoexample.entity.QuesoEntityTypes;
import net.dillon.quesoexample.item.QuesoTestItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class QuesoExampleMod implements ModInitializer {
    public static final String MOD_ID = "quesoexample";
    public static final Logger LOGGER = LoggerFactory.getLogger("QuesoExampleMod");

    @Override
    public void onInitialize() {
        QuesoEntityTypes.i_();
        QuesoTestItems.i_();

        Factories.registerSimpleItemGroupFactory(Identifier.fromNamespaceAndPath("quesoexample", "yay"), Component.literal("ok"), () -> Items.GOLD_INGOT, () -> {
            ItemStack stack = new ItemStack(Items.ANCIENT_DEBRIS);
            stack.set(DataComponents.CUSTOM_NAME, Component.literal("lol"));
            return List.of(stack);
        });
        Factories.registerSimpleItemGroupFactory(Identifier.fromNamespaceAndPath("quesoexample", "yay2"), Component.literal("yes"), () -> Items.GOLD_BLOCK, () -> List.of(Items.OAK_FENCE.getDefaultInstance()));
        Factories.factorItemLikesIntoCreativeTab(CreativeModeTabs.BUILDING_BLOCKS, List.of(Items.FLINT_AND_STEEL, Items.DIAMOND));

        LOGGER.info("Successfully initialized QuesoExample mod for DillonLib.");
    }
}