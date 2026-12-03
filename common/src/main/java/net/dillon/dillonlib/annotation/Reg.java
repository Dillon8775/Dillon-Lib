package net.dillon.dillonlib.annotation;

/**
 * Defines where something should be registered or called in.
 * @since 1.3
 * @see Registerable
 */
public enum Reg {
    /**
     * Specifies that the annotated object should be called in the {@code mod's common entrypoint}.
     */
    COMMON_INITIALIZER,
    /**
     * Specifies that the annotated object should be called in the {@code mod's client entrypoint}.
     */
    CLIENT_INITIALIZER,
    /**
     * Specifies that the annotated object should be called in the {@code mod's dedicated server entrypoint}.
     */
    DEDICATED_SERVER_INITIALIZER,
    /**
     * Specifies that the annotated object should be called in the {@code mod's common platform class}.
     */
    COMMON_PLATFORM,
    /**
     * Specifies that the annotated object should be called in the {@code mod's client platform class}.
     */
    CLIENT_PLATFORM
}