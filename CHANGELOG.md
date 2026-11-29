# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc1.21.5] - 2026-11-29

### Ported
- Initial port of Shhh Brightness Toggle to Minecraft 1.21.5 on Fabric.
- Compiled against Java 21, Fabric Loader >=0.16.10, and Fabric API 0.128.2+1.21.5 with official Mojang mappings.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off while playing.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to adjust brightness between 10% and 100% in 10% steps.
- Lightmap night-vision scaling in `LightTexture` using non-destructive SpongePowered Mixin `@Redirect` hooks with `require = 0`.
- Zero fake Night Vision potion particles, swirls, or HUD icons.
- Zero `options.txt` tampering.
- Dynamic color feedback on on-screen actionbar messages and slider labels.
- Mod Menu 14.0.2 integration as an optional dependency.
- JSON configuration persistence at `.minecraft/config/shhh-brightness-toggle.json`.
- Client-side only design.
