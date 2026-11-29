# Shhh Brightness Toggle 1.0.0 (Minecraft 26.1) Release Notes

Port of Shhh Brightness Toggle to Minecraft 26.1 on Fabric.

## Features
- Fullbright Toggle: Press B (default) to turn brightness on and off while playing.
- Brightness Level Stepping: Use the Up Arrow and Down Arrow keys (default) to increase or decrease brightness between 10% and 100% in 10% steps.
- Shader-Native Lightmap Extraction: Hooks cleanly into `LightmapRenderStateExtractor` without applying fake Night Vision potion effects, avoiding swirls and HUD icons.
- Remembers Vanilla Brightness: Preserves and restores your vanilla gamma setting on world leave, disconnect, and game exit.
- Dynamic Color Feedback: On-screen overlay messages and slider labels shift from red to gold to green (toggleable in settings).
- In-Game Settings Screen: Clean configuration GUI via Mod Menu (optional).
- Configuration Persistence: Settings are saved to `.minecraft/config/shhh-brightness-toggle.json` with automatic recovery if missing or corrupted.
- Client-Side Only: Runs locally without server installation.

## Requirements
- Minecraft: 26.1
- Fabric Loader: 0.20.1 or newer
- Fabric API: 0.145.1+26.1
- Java: 25
- Mod Menu: 18.0.2 (Optional, for opening the settings screen in-game)

## Server Rules Warning
Some multiplayer servers do not allow fullbright or brightness adjustment mods. Check your server's rules before using this mod online. Use at your own risk.

## Support and Feedback
- Report bugs or request features: https://github.com/rafayshhh/shhh-brightness-toggle/issues
- Source code: https://github.com/rafayshhh/shhh-brightness-toggle
