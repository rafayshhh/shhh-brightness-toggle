# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc26.1.2-neoforge] - 2026-12-14

### Ported
- Initial release of Shhh Brightness Toggle for Minecraft 26.1.2 on NeoForge.
- Built with official NeoForged ModDevGradle (`2.0.149`), NeoForge `26.1.2.130`, and Java 25 bytecode.
- Integrated `LightmapRenderStateExtractorMixin` for shader-native lightmap illumination without fake Night Vision effects.
- Registered custom `KeyMapping.Category` via `RegisterKeyMappingsEvent#registerCategory`, native `IConfigScreenFactory`, and client `/shhh` commands.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off instantly.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to step brightness between 10% and 100% in 10% steps.
- Zero `options.txt` tampering: original vanilla gamma is preserved and restored on world exit or disconnect.
- Dynamic color feedback on overlay messages and slider labels.
- In-game configuration screen accessible via NeoForge Mods list ("Config" button) or `/shhh`.
- Standalone client-side mod.
