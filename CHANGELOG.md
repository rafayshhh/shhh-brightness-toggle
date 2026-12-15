# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0+mc1.20.4-neoforge] - 2026-12-15

### Ported
- Initial release of Shhh Brightness Toggle for Minecraft 1.20.4 on NeoForge.
- Built with official NeoForged ModDevGradle (`2.0.149`), NeoForge `20.4.253`, and Java 17 bytecode.
- Adapted `LightTextureMixin` for NeoForge 1.20.4 (`MobEffect` registry architecture).
- Integrated native NeoForge `ConfigScreenHandler.ConfigScreenFactory` extension point and client `/shhh` commands.

### Features
- Brightness toggle keybind (B by default) to turn fullbright on or off instantly.
- Increase and decrease keybinds (Up Arrow and Down Arrow by default) to step brightness between 10% and 100% in 10% steps.
- Zero fake Night Vision potion particles, swirls, or HUD icons.
- Zero `options.txt` tampering: original vanilla gamma is untouched.
- Dynamic color feedback on actionbar messages and slider labels.
- In-game configuration screen accessible via NeoForge Mods list ("Config" button) or `/shhh`.
- Settings persisted at `.minecraft/config/shhh-brightness-toggle.json`.
- Standalone client-side mod.
