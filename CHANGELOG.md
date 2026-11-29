# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc1.21.11] - 2026-11-29

### Ported
- Initial port of Shhh Brightness Toggle to Minecraft 1.21.11 on Fabric.
- Compiled against Java 21, Fabric Loader >=0.16.10, and Fabric API 0.141.6+1.21.11 with official Mojang mappings.
- Updated keybinding category registration to `KeyMapping.Category` using `net.minecraft.resources.Identifier` introduced in modern 1.21 releases.
- Updated `ShhhBrightnessConfigScreen` render pass to delegate background rendering safely via `super.render(...)`.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off while playing.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to adjust brightness between 10% and 100% in 10% steps.
- Lightmap night-vision scaling in `LightTexture` using non-destructive SpongePowered Mixin `@Redirect` hooks with `require = 0`, completely avoiding potion particles, swirls, or HUD status icons.
- Zero `options.txt` tampering: does not touch or overwrite vanilla `options.gamma`.
- Dynamic color feedback on on-screen actionbar messages and slider labels, toggleable in settings.
- Mod Menu 17.0.1 integration as an optional dependency.
- JSON configuration persistence at `.minecraft/config/shhh-brightness-toggle.json` with automatic recovery.
- Client-side only design.
