# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.1+mc1.19.2-forge] - 2026-12-18

### Fixed
- Fixed a crash when selecting Shhh Brightness Toggle in the Forge Mods screen.
- Fixed the settings screen closing immediately when opened with `/shhh`.

## [1.0.0+mc1.19.2-forge] - 2026-11-29

### Ported
- Initial release of Shhh Brightness Toggle for Minecraft 1.19.2 on Minecraft Forge.
- Compiled against Java 17 bytecode, Minecraft Forge 43.5.0, and Mojang official mappings (`mojmap`) via Unimined.
- Adapted `ShhhBrightnessConfigScreen` to `PoseStack` UI rendering for Minecraft 1.19.2.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off instantly.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to step brightness between 10% and 100% in 10% steps.
- In-memory night-vision factor scaling via Mixin on `LightTexture.updateLightTexture` without modifying `options.gamma`.
- Dynamic color feedback on actionbar messages and slider labels, toggleable in settings.
- In-game settings screen accessible via Forge Mod Options ("Config" button) or `/shhh` command.
- Client-side only design with zero server network traffic.
