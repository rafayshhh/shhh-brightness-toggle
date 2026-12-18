# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc1.16.5-forge] - 2026-12-18

### Ported
- Initial release of Shhh Brightness Toggle for Minecraft 1.16.5 on Minecraft Forge.
- Compiled against Java 8 bytecode, Minecraft Forge 36.2.34, and Mojang official mappings (`mojmap`) via Unimined.
- Adapted `ShhhBrightnessConfigScreen` to `PoseStack` UI rendering for Minecraft 1.16.5.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off instantly.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to step brightness between 10% and 100% in 10% steps.
- In-memory night-vision factor scaling via Mixin on `LightTexture.updateLightTexture` without modifying `options.gamma`.
- Dynamic color feedback on actionbar messages and slider labels, toggleable in settings.
- In-game settings screen accessible via Forge Mod Options ("Config" button) or `/shhh` command.
- Client-side only design with zero server network traffic.
