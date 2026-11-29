package net.dillon.dillonlib.client.screen;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.component.DoneButtonBuilder;
import net.dillon.dillonlib.client.component.GridBuilder;
import net.dillon.dillonlib.client.config.ConfigurationScreen;
import net.dillon.dillonlib.task.ClientTasks;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;

import static net.dillon.dillonlib.task.ClientTasks.openLink;
import static net.dillon.dillonlib.task.ClientTasks.openScreen;
import static net.dillon.dillonlib.widespread.DillonsWidgets.createMultiLineText;
import static net.dillon.dillonlib.widespread.DillonsWidgets.finalizeHeaderAndFooter;

/**
 * Opens main configuration for DillonLib.
 */
@ApiStatus.Internal
@Dill(env = DillEnv.CLIENT)
public final class DillonLibMainMenuScreen extends DillonLibScreen {
    private final List<AbstractWidget> otherMods = new ArrayList<>();

    public DillonLibMainMenuScreen(Screen lastScreen) {
        super(lastScreen, Component.translatable("dillonlib.menu").withStyle(ChatFormatting.LIGHT_PURPLE));
    }

    @Override
    protected int defaultButtonWidth() {
        return 200;
    }

    @Override
    public void widgets() {
        AbstractWidget modsButton = createWidget(
                Button.builder(Component.translatable("dillonlib.gui.mods")
                                .withStyle(ChatFormatting.LIGHT_PURPLE),
                        b -> openScreen(new DillonsModsScreen(this))
                ).width(defaultButtonWidth()).build()
        );

        AbstractWidget configButton = createWidget(
                Button.builder(Component.translatable("dillonlib.gui.config")
                        .withColor(CommonColors.SOFT_RED), b -> {
                    ClientTasks.tryOpenYaclScreen(
                            () -> ConfigurationScreen.configScreen().generateScreen(this),
                            Component.translatable("dillonlib")
                    );
                }).width(defaultButtonWidth()).build()
        );

        AbstractWidget moreFromDillon = createWidget(
                Button.builder(Component.translatable("dillonlib.gui.more_from_dillon"), b -> openLink(this, "https://modrinth.com/user/Dillon8775")).width(defaultButtonWidth()).build()
        );

        GridBuilder builder = GridBuilder.create(this)
                .setRowSpacing(12);

        builder.fillRow(
                createMultiLineText(Component.translatable("dillonlib.menu")
                        .withStyle(ChatFormatting.LIGHT_PURPLE)),
                builder.alignHorizontallyCenter().paddingBottom(8)
        );

        builder.fillRowAndCenter(modsButton);
        builder.fillRowAndCenter(configButton);
        builder.fillRowAndCenter(moreFromDillon);

        headerAndFooterLayout.addToFooter(DoneButtonBuilder.buildBasic(this));
        finalizeHeaderAndFooter(this, headerAndFooterLayout);

        builder.setVerticalAlignment(0.40F).buildAndAlign();
    }
}