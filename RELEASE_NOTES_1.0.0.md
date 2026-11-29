# Shhh Brightness Toggle 1.0.0 (Minecraft 1.21.1 NeoForge) Release Notes

Initial release of Shhh Brightness Toggle for Minecraft 1.21.1 on NeoForge.

## Features
- Fullbright Toggle: Press B (default) to turn brightness on and off while playing.
- Brightness Adjustment: Press Up Arrow to increase brightness and Down Arrow to decrease brightness in 10% steps (from 10% to 100%).
- Safe and Clean: Operates via non-destructive in-memory lightmap scaling (`LightTextureMixin`). Does not modify `options.gamma` or `options.txt`.
- Colored Feedback: Dynamic actionbar messages shifting from red at low levels to warm gold and soft green at maximum.
- In-Game Config Screen: Accessible via the NeoForge Mods List ("Config" button) or by typing `/shhh` in chat.
- Commands: `/shhh` opens settings GUI; `/shhh toggle` toggles fullbright from chat.
- Client-Side Only: Standalone mod with no server installation or external library dependencies required.

## Requirements
- Minecraft: 1.21.1
- NeoForge: 21.1.0 or newer (compiled against 21.1.268)
- Java: 21 or newer

## Server Rules Warning
Some multiplayer servers do not allow fullbright or brightness adjustment mods. Check your server's rules before using this mod online. Use at your own risk.

## Support and Feedback
- Report bugs or request features: https://github.com/rafayshhh/shhh-brightness-toggle/issues
- Source code: https://github.com/rafayshhh/shhh-brightness-toggle
