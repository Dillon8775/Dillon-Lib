package net.dillon.dillonlib.event;

import com.mojang.serialization.Codec;
import net.dillon.dillonlib.client.util.IncreasedBrightnessSliderCallbackBase;
import net.minecraft.client.OptionInstance;
import org.jetbrains.annotations.ApiStatus;

import java.util.Optional;

@ApiStatus.Internal
public enum IncreasedBrightnessSliderCallback implements OptionInstance.SliderableValueSet<Double> {
    INSTANCE;

    @Override
    public double toSliderValue(Double value) {
        return IncreasedBrightnessSliderCallbackBase.toSliderValue(value);
    }

    @Override
    public Double fromSliderValue(double slider) {
        return IncreasedBrightnessSliderCallbackBase.fromSliderValue(slider);
    }

    @Override
    public Optional<Double> validateValue(Double value) {
        return IncreasedBrightnessSliderCallbackBase.validateValue(value);
    }

    @Override
    public Codec<Double> codec() {
        return IncreasedBrightnessSliderCallbackBase.codec();
    }
}