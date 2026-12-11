# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc26.1] - 2026-11-29

### Ported
- Initial port of Shhh Brightness Toggle to Minecraft 26.1 on Fabric.
- Compiled against Java 25, Fabric Loader >=0.20.1, and Fabric API 0.145.1+26.1 in unobfuscated workspace.
- Uses `LightmapRenderStateExtractorMixin` to scale `nightVisionEffectIntensity` directly in shader state extraction.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off while playing.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to adjust brightness between 10% and 100% in 10% steps.
- Zero fake Night Vision potion particles, swirls, or HUD icons.
- Zero `options.txt` tampering: preserves and restores vanilla `options.gamma` on world leave, disconnect, and game shutdown.
- Dynamic color feedback on on-screen overlay messages and slider labels.
- Mod Menu 18.0.2 integration for in-game configuration.
- Persistent JSON config at `.minecraft/config/shhh-brightness-toggle.json` with automatic recovery.
- Client-side only design.
