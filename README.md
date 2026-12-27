<div align="center">

<img src="docs/images/icon.png" alt="Shhh Brightness Toggle Icon" width="128" height="128" />

# Shhh Fullbright Toggle for 26.4 (NeoForge)

**A simple client-side brightness and fullbright mod for Minecraft 26.4 on NeoForge.**

[![Minecraft](https://img.shields.io/badge/Minecraft-26.4-2ea44f?style=flat-square&logo=minecraft)](https://minecraft.net/)
[![NeoForge](https://img.shields.io/badge/Loader-NeoForge-d97724?style=flat-square)](https://neoforged.net/)
[![Java](https://img.shields.io/badge/Java-25-orange?style=flat-square&logo=openjdk)](https://adoptium.net/)
[![CurseForge](https://img.shields.io/badge/CurseForge-Shhh%20Brightness%20Toggle-f16436?style=flat-square&logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/shhh-brightness-toggle)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue?style=flat-square)](LICENSE)
[![GitHub](https://img.shields.io/badge/GitHub-Repository-181717?style=flat-square&logo=github)](https://github.com/rafayshhh/shhh-brightness-toggle)

<br/>

*See clearly in caves, ravines, and underwater without potion bubbles or status icons.*

</div>

---

## Getting started

[**Download v1.0.0 for Minecraft 26.4 · NeoForge**](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.4-neoforge) · [All versions](https://github.com/rafayshhh/shhh-brightness-toggle#supported-versions)

| Minecraft | Loader used to build | Java runtime |
| --- | --- | --- |
| 26.4 | NeoForge 26.4.0.31-beta | 25 |

1. Choose the NeoForge profile for Minecraft 26.4. Fabric API is unnecessary.
2. Under **Assets**, select `shhh-brightness-toggle-1.0.0+mc26.4-neoforge.jar`. Close Minecraft and replace any previous copy in the profile’s `mods/` folder.
3. Enter a world and press **B** to toggle fullbright. Use **↑** and **↓** to adjust the level.

This build uses a beta loader. Minecraft may display a startup warning.

[Installation details](#requirements-and-installation) · [Controls](#default-controls) · [Build from source](#building-from-source)

## What the Mod Does

- **Toggle on and off with a key**: Press B (default) to turn brightness on or off whenever you need it.
- **Step brightness up and down**: Use the Up and Down arrow keys to adjust brightness between 10% and 100% in 10% steps.
- **Color-coded actionbar feedback**: When you change brightness, an on-screen message shows the current level. The text color shifts from red at low levels, to yellow at mid levels, to green at 100%. You can turn this off in settings if you prefer plain text.
- **No potion icons or particles**: Hooks directly into `LightmapRenderStateExtractor` for clean illumination without potion swirls or HUD status icons.
- **Remembers your normal brightness**: Restores your original vanilla gamma setting automatically when toggling off, leaving a world, or exiting the game.
- **In-game config screen**: Accessible in-game via the NeoForge Mods list ("Config" button) or by typing `/shhh` in chat.
- **Saves your settings**: Preferences are saved in `.minecraft/config/shhh-brightness-toggle.json` and recover automatically if corrupted.
- **Client-side only**: Runs locally on your computer with zero server dependencies.

---

## Default Controls

You can rebind all three keys in **Options -> Controls -> Key Binds**:

| Action | Default Key | Category | What it does |
| :--- | :---: | :--- | :--- |
| **Toggle Brightness** | <kbd>B</kbd> | Shhh Brightness Toggle | Turns fullbright on or off |
| **Increase Brightness** | <kbd>↑</kbd> (Up Arrow) | Shhh Brightness Toggle | Increases brightness by 10% |
| **Decrease Brightness** | <kbd>↓</kbd> (Down Arrow) | Shhh Brightness Toggle | Decreases brightness by 10% |

---

## In-Game Commands

- `/shhh`: Opens the in-game configuration GUI.
- `/shhh toggle`: Toggles fullbright directly from chat.

---

## Requirements and Installation

### Requirements

This port was tested with a beta build of NeoForge. Minecraft displays a beta warning at startup.

- **Minecraft**: 26.4
- **NeoForge**: 26.4.0.31-beta (beta loader, tested)
- **Java**: 25 or newer

### How to Install
1. Make sure you have **NeoForge for Minecraft 26.4** installed.
2. Download `shhh-brightness-toggle-1.0.0+mc26.4-neoforge.jar` from **[GitHub Releases](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.4-neoforge)** and drop it into your `.minecraft/mods` folder.
3. Launch Minecraft with the NeoForge 26.4 profile.

---

## Building from Source

Build from the root of `mc/26.4-neoforge`. The [build workflow](.github/workflows/build.yml) uses JDK 25. The [Gradle build](build.gradle) targets Java 25 for the mod.

| Environment | Command |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat build` |
| macOS or Linux | `./gradlew build` |

Find the compiled mod in `build/libs/`. Choose the runtime JAR for Minecraft 26.4 and NeoForge. Leave any sources or development JARs out of the game’s `mods/` directory.

---

## Author and Credits

- **Created by**: **RafayShhh**
  - GitHub: [@rafayshhh](https://github.com/rafayshhh)
  - CurseForge: [RafayShhh](https://curseforge.com/members/rafayshhh)

---

## License

This project is open source and available under the [MIT License](LICENSE).
Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
