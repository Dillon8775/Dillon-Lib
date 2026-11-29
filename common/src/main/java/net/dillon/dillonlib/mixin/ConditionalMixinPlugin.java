package net.dillon.dillonlib.mixin;

import net.dillon.dillonlib.core.DillonLibMixinPluginUtil;
import net.dillon.dillonlib.mixinplugin.BasicConditionalMixinPlugin;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class ConditionalMixinPlugin extends BasicConditionalMixinPlugin {

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return !(new DillonLibMixinPluginUtil().shouldNotApply(targetClassName, mixinClassName));
    }
}