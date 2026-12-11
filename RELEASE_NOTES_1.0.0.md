# Shhh Brightness Toggle 1.0.0 (Minecraft 1.21.11) Release Notes

Port of Shhh Brightness Toggle to Minecraft 1.21.11 on Fabric.

## Features
- Fullbright Toggle: Press B (default) to turn brightness on and off while playing.
- Brightness Level Stepping: Use the Up Arrow and Down Arrow keys (default) to increase or decrease brightness between 10% and 100% in 10% steps.
- Lightmap Night-Vision Scaling: Adjusts ambient light levels directly through Minecraft's internal `LightTexture` via SpongePowered Mixin `@Redirect`, completely avoiding potion swirl particles, bubbles, or inventory HUD status icons.
- Zero Options Tampering: Does not touch or overwrite vanilla `options.gamma` or `options.txt`.
- Dynamic Color Feedback: Actionbar messages and slider labels shift from red to gold to green (toggleable in settings).
- In-Game Settings Screen: Configuration GUI accessible via Mod Menu (optional).
- Configuration Persistence: Settings are saved to `.minecraft/config/shhh-brightness-toggle.json` with automatic recovery if missing or corrupted.
- Client-Side Only: Runs locally without server installation.

## Requirements
- Minecraft: 1.21.11
- Fabric Loader: 0.16.10 or newer
- Fabric API: 0.141.6+1.21.11
- Java: 21
- Mod Menu: 17.0.1 (Optional, for opening the settings screen in-game)

## Server Rules Warning
Some multiplayer servers do not allow fullbright or brightness adjustment mods. Check your server's rules before using this mod online. Use at your own risk.

## Support and Feedback
- Report bugs or request features: https://github.com/rafayshhh/shhh-brightness-toggle/issues
- Source code: https://github.com/rafayshhh/shhh-brightness-toggle
