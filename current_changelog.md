# Version 1.3 | Minecraft 26.4

## Menu Button Changes
- `PlatformMenuButton` does not have pause or title conditions anymore.
- All `PlatformMenuButton`s are now placed inside a new screen called `Dillon's Mods`.
- The `Dillon's Screen` mod is accessible via the title and pause screen through a button with a purple cape. This button can be disabled via the DillonLib config.

## YACL Config Screen
- DillonLib now has a built-in YACL screen for configuring the `Dillon's Mods` button and `Check for Updates` option.
- If YACL is not loaded, the user will be warned that they have to download YACL to configure the library.

## Removals, Replacements and Refactors
- Removed ScreenBuilder class (Minecraft's built-in GridLayout is better). Replaced with a new class called `GridBuilder` which makes using the GridLayout easier.
- Removed SimplePermissions class, replaced with `DillonsCommands` and must now use Minecraft's built-in Commands & CommandPermissionLevels class.
- Removed most factories, as they are not needed anymore.
- Removed all blit and draw methods in ClientTasks, replaced with new class called `TextureBuilder`.
- Add many new `Builder` classes, including `BasicSpriteIconButtonBuilder`, `DoneButtonBuilder`, `SoundBuilder`, `DebugBuilder`, and more.
- Renamed many classes and updated many class locations. Check latest GitHub branch for more info.

## Other API Notes
- Added `@APIStatus.Internal` to internal-use only classes for DillonLib, as well as many any internal-use only class final.
- Added `ClientModPlatform.registerDebugEntries`.
- Added versatile support for `SimpleItemGroupFactory`.
- Added client factories for creating debug screen entries.
- Added `DebugTextAlignment` enum for common mod options to use in other mods.
- Added `LibDebugScreenEntry`, which stores the debug entry resource key and its `DebugTextAlignment`.
- Added a safeguard option in `BaseOptions` called `guardedInstance` to ensure an option instance is not null before returning.
- Added `ReloadConfigCommand` which allows for any `BaseOptions` instance config to be reloaded if registered in `ClientModPlatform.registerDebugEntries`.
- Added `BasicConditionalMixinPlugin`.
- Added `YaclOneConfigBridge`, which allows bridging for YACL screens to OneConfig screens. Simply call `YaclOneConfigBridge.createInitialBridge` in mod's client entrypoint, and when saving a YACL screen, call `YaclOneConfigBridge.reparse`.
- `ModPlatform.modVersion` now returns the `CommonModPlatform.commonModVersion` for the platform's mod id by default.
- `ClientModPlatform.canSendPacket` now returns `false` by default.
- Updated `UpdateableSpriteButton` constructor and builder methods.
- Added various helpful methods to `ClientTasks` and `CommonTasks`.
- `WidgetsImpl` now accepts any widget that extends `AbstractWidget`.

## Bugs Fixed
- [Bug #1](https://github.com/Dillon8775/Dillon-Lib/issues/1): Fixed button navigation via tab not working.
- [Bug #2](https://github.com/Dillon8775/Dillon-Lib/issues/2): Fixed some NeoForge mixins not loading.
- [Bug #3](https://github.com/Dillon8775/Dillon-Lib/issues/3): Fixed client commands not registering on the client-side.
- Fixed several issues with new update checker introduced in a previous version.