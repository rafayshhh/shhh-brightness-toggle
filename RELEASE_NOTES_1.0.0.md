# Shhh Brightness Toggle 1.0.0 (Minecraft 1.7.10 Forge) Release Notes

Port of Shhh Brightness Toggle to Minecraft 1.7.10 on Minecraft Forge.

## Features
- Fullbright Toggle: Press B (default) to turn brightness on and off while playing.
- Brightness Level Stepping: Use the Up Arrow and Down Arrow keys (default) to increase or decrease brightness between 10% and 100% in 10% steps.
- Clean In-Memory Gamma: Scales brightness in memory without fake Night Vision effects, completely avoiding potion swirls, bubbles, or inventory HUD status icons.
- Vanilla gamma is restored on world leave, disconnect, and game exit.
- Dynamic Color Feedback: Actionbar messages and the settings slider display color feedback that changes based on your brightness level (red at 10%, yellow at mid levels, green at 100%). This can be turned off in the settings if you prefer plain text.
- In-Game Settings Screen: An in-game configuration menu accessible via `/shhh` or via the Forge Mods list ("Config" button).
- In-Game Command: Use `/shhh` to open settings or `/shhh toggle` to toggle directly from chat.
- Configuration Persistence: Settings are saved to `.minecraft/config/shhh-brightness-toggle.json` and automatically reset to safe defaults if the file is missing, empty, or corrupted.
- Client-Side Only: The mod runs entirely on your client and does not need to be installed on servers.

## Requirements
- Minecraft: 1.7.10
- Minecraft Forge: 10.13.4.1614
- Java: 8

## Server Rules Warning
Some multiplayer servers do not allow fullbright or brightness adjustment mods. Check your server's rules before using this mod online. Use at your own risk.

## Support and Feedback
- Report bugs or request features: https://github.com/rafayshhh/shhh-brightness-toggle/issues
- Source code: https://github.com/rafayshhh/shhh-brightness-toggle
