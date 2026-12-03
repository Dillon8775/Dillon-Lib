package net.dillon.dillonlib.client.impl;

import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.screen.DillonLibMenuScreen;
import net.dillon.dillonlib.client.screen.DillonLibScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.tooltip.BelowOrAboveWidgetTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.MenuTooltipPositioner;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.IntSupplier;

import static net.dillon.dillonlib.task.ClientTasks.getFont;
import static net.dillon.dillonlib.task.ClientTasks.getMinecraft;

/**
 * A common interface for creating basic screens.
 *
 * @since 1.2
 * @see DillonLibScreen
 * @see DillonLibMenuScreen
 */
@Dill(env = DillEnv.CLIENT)
public interface WidgetsImpl {

    /**
     * All widget data for a screen.
     */
    List<WidgetData> widgetData();

    /**
     * Override this method to add your widgets to the screen.
     */
    void widgets();

    /**
     * Creates a widget with custom active state, tooltip, and position.
     *
     * @param widget the widget
     * @param shouldBeActive determines whether the widget is active
     * @param tooltip supplies the widget's conditional tooltip
     * @param x the widget's x position
     * @param y the widget's y position
     * @return the supplied widget
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            BooleanSupplier shouldBeActive,
            Function<Boolean, Component> tooltip,
            IntSupplier x,
            IntSupplier y
    ) {
        widget.active = shouldBeActive.getAsBoolean();
        widgetData().add(WidgetData.of(
                widget,
                shouldBeActive,
                tooltip,
                x,
                y
        ));

        return widget;
    }

    /**
     * Creates a widget with custom active state and tooltip.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            BooleanSupplier shouldBeActive,
            Function<Boolean, Component> tooltip
    ) {
        return createWidget(
                widget,
                shouldBeActive,
                tooltip,
                () -> WidgetData.UNMODIFIED,
                () -> WidgetData.UNMODIFIED
        );
    }

    /**
     * Creates a widget with custom active state and no tooltip.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            BooleanSupplier shouldBeActive
    ) {
        return createWidget(
                widget,
                shouldBeActive,
                isActive -> Component.empty()
        );
    }

    /**
     * Creates an always-active widget with a tooltip.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            Component tooltip
    ) {
        return createWidget(
                widget,
                () -> true,
                isActive -> tooltip
        );
    }

    /**
     * Creates an always-active widget with a conditional tooltip.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            Function<Boolean, Component> tooltip
    ) {
        return createWidget(
                widget,
                () -> true,
                tooltip
        );
    }

    /**
     * Creates an always-active widget with no tooltip.
     */
    default <T extends AbstractWidget> T createWidget(T widget) {
        return createWidget(
                widget,
                () -> true
        );
    }

    /**
     * Creates a widget with custom active state and position.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            BooleanSupplier shouldBeActive,
            IntSupplier x,
            IntSupplier y
    ) {
        return createWidget(
                widget,
                shouldBeActive,
                isActive -> Component.empty(),
                x,
                y
        );
    }

    /**
     * Creates an always-active widget with a custom tooltip and position.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            Function<Boolean, Component> tooltip,
            IntSupplier x,
            IntSupplier y
    ) {
        return createWidget(
                widget,
                () -> true,
                tooltip,
                x,
                y
        );
    }

    /**
     * Creates an always-active widget with a custom position.
     */
    default <T extends AbstractWidget> T createWidget(
            T widget,
            IntSupplier x,
            IntSupplier y
    ) {
        return createWidget(
                widget,
                () -> true,
                isActive -> Component.empty(),
                x,
                y
        );
    }

    /**
     * Draws all widget data.
     */
    default void drawWidgetData(
            GuiGraphicsExtractor graphics
    ) {
        for (WidgetData data : widgetData()) {
            AbstractWidget widget = data.getWidget();

            // Continue out if widget is null
            if (widget == null) {
                continue;
            }

            // Correct widget positions
            setWidgetPositions(data);

            // Set widget active based on tooltip
            widget.active = data.shouldBeActive().getAsBoolean();

            // Get widget tooltip and continue out if shouldn't render
            Component tooltip = data.getTooltip();
            if (!widget.isHighlighted()) {
                continue;
            }

            // Determine if button is hovered or focused
            ClientTooltipPositioner positioner = getPositioner(widget);

            // Render the tooltip
            graphics.setTooltipForNextFrame(
                    getFont(),
                    getFont().split(tooltip, 200),
                    positioner,
                    graphics.mouseX(),
                    graphics.mouseY(),
                    true
            );
        }
    }

    /**
     * @return the position to render a tooltip.
     */
    private static @NonNull ClientTooltipPositioner getPositioner(AbstractWidget widget) {
        // Determine if widget is hovered or focused
        boolean isHovered = widget.isHovered();
        boolean isFocused = widget.isFocused();

        // Create positioner
        ClientTooltipPositioner positioner;

        // Calculate the positioner
        if (!isHovered && isFocused && getMinecraft().getLastInputType().isKeyboard()) {
            positioner = new BelowOrAboveWidgetTooltipPositioner(widget.getRectangle());
        } else {
            positioner = new MenuTooltipPositioner(widget.getRectangle());
        }

        // Return the positioner
        return positioner;
    }

    /**
     * Sets widget positions.
     */
    default void setWidgetPositions(WidgetData data) {
        AbstractWidget widget = data.getWidget();

        int x = data.getX();
        if (x != WidgetData.UNMODIFIED) {
            widget.setX(x);
        }

        int y = data.getY();
        if (y != WidgetData.UNMODIFIED) {
            widget.setY(y);
        }
    }
}