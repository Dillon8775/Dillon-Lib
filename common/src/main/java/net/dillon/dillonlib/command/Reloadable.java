package net.dillon.dillonlib.command;

import net.dillon.dillonlib.util.BaseOptions;

import java.util.List;

/**
 * Stores a reloadable {@link BaseOptions} instance.
 */
record Reloadable(String argumentName, List<BaseOptions<?>> instances) {
}