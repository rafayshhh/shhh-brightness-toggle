# Shhh Brightness Toggle 1.0.0 (Minecraft 26.4 NeoForge) Release Notes

Initial release of Shhh Brightness Toggle for Minecraft 26.4 on NeoForge.

## Features
- Fullbright Toggle: Press B (default) to turn brightness on and off while playing.
- Brightness Adjustment: Press Up Arrow to increase brightness and Down Arrow to decrease brightness in 10% steps (from 10% to 100%).
- Shader-Native Lightmap Extraction: Hooks cleanly into `LightmapRenderStateExtractor` without fake Night Vision potion swirls or HUD icons.
- Remembers Vanilla Brightness: Preserves and restores your vanilla `options.gamma` setting automatically.
- Colored Feedback: Dynamic overlay messages shifting from red at low levels to warm gold and soft green at maximum.
- In-Game Config Screen: Accessible via the NeoForge Mods List ("Config" button) or by typing `/shhh` in chat.
- Commands: `/shhh` opens settings GUI; `/shhh toggle` toggles fullbright from chat.
- Client-Side Only: Standalone mod with no server installation or external dependencies.

## Requirements

This port was tested with a beta build of NeoForge. Minecraft displays a beta warning at startup.

- Minecraft: 26.4
- NeoForge: 26.4.0.31-beta (beta loader, tested)
- Java: 25 or newer

## Server Rules Warning
Some multiplayer servers do not allow fullbright or brightness adjustment mods. Check your server's rules before using this mod online. Use at your own risk.

## Support and Feedback
- Report bugs or request features: https://github.com/rafayshhh/shhh-brightness-toggle/issues
- Source code: https://github.com/rafayshhh/shhh-brightness-toggle
