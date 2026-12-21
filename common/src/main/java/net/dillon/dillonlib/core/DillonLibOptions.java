package net.dillon.dillonlib.core;

import net.dillon.dillonlib.util.BaseOptions;
import net.minecraft.util.StringRepresentable;

public class DillonLibOptions {
    public static final DillonLibOptionsHandler INSTANCE = new DillonLibOptionsHandler();
    private final Core core = new Core();
    private final Factories factories = new Factories();

    public Core core() {
        return this.core;
    }

    public Factories factories() {
        return this.factories;
    }

    public static class Core {
        public ModsButton modsButton = ModsButton.ON;
        public boolean checkForUpdates = true;
        public int selectedMod = 0;
    }

    public static class Factories {
        public boolean applyFullBrightIfRequired = true;
    }

    /**
     * @return the DillonLib options instance.
     */
    public static DillonLibOptions getLibInstance() {
        return DillonLibOptions.INSTANCE.get();
    }

    public static class DillonLibOptionsHandler extends BaseOptions<DillonLibOptions> {

        public DillonLibOptionsHandler() {
            super("dillonlib.json");
        }

        @Override
        protected DillonLibOptions createDefault() {
            return new DillonLibOptions();
        }

        @Override
        protected Class<DillonLibOptions> getConfigClass() {
            return DillonLibOptions.class;
        }
    }

    /**
     * Mods button option.
     */
    public enum ModsButton implements StringRepresentable {
        ON("ON"),
        OFF("OFF"),
        SCROLLABLE_LIST("Scrollable List"),
        SCROLLABLE_BUTTON("Scrollable Button");

        private final String name;

        ModsButton(final String name) {
            this.name = name;
        }

        public boolean enabled() {
            return this != OFF;
        }

        public boolean scrollableList() {
            return this == SCROLLABLE_LIST;
        }

        public boolean scrollableButton() {
            return this == SCROLLABLE_BUTTON;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }
    }
}