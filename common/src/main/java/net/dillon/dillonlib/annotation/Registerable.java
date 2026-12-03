package net.dillon.dillonlib.annotation;

/**
 * Defines something that should be registered or initialized at a certain place in DillonLib.
 * @since 1.3
 * @see Reg
 */
public @interface Registerable {
    Reg reg();
}