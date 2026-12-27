# Shhh Fullbright Toggle

Press **B** to light up a dark mineshaft, then press it again to restore normal brightness.

[**Download on CurseForge**](https://www.curseforge.com/minecraft/mc-mods/shhh-brightness-toggle) · [All 50 builds](#supported-versions)

![A mineshaft viewed from the same spot at normal brightness and fullbright](docs/images/cave-comparison.jpg)

## Compatibility

| Loader | Required alongside the mod |
| --- | --- |
| Fabric | Fabric API for the same Minecraft version. Mod Menu is optional. |
| Forge | Matching Forge loader |
| NeoForge | Matching NeoForge loader |

Fullbright changes your view. It leaves world lighting and mob spawning alone. Check server rules before use.

## Installation

For **Fabric 26.3**, open [GitHub release v1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0) and select `shhh-brightness-toggle-1.0.0+mc26.3.jar` under **Assets**. For another version or loader, use the [download table](#supported-versions).

1. Check the **Minecraft version and loader** in your launcher profile. For example, Minecraft 1.21.1 has three separate downloads.
2. Choose the matching file on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/shhh-brightness-toggle/files/all?page=1&pageSize=50&showAlphaFiles=show) or use the [table below](#supported-versions). On GitHub, open **Assets** and download the `.jar` file. The ZIP and tar.gz archives contain source code.
3. Close Minecraft and place the JAR in that profile’s `mods/` folder. When updating, remove the previous mod JAR so only one copy remains.
4. **Fabric** also needs [Fabric API](https://modrinth.com/mod/fabric-api) for your game version. [Mod Menu](https://modrinth.com/mod/modmenu) adds a settings screen. **Forge** and **NeoForge** need neither of these Fabric mods.
5. Launch the profile, enter a world and press <kbd>B</kbd> to toggle brightness.

Check the [loader and Java requirements](docs/versions.md) if you are setting up a new profile. Some multiplayer servers restrict fullbright. Check the rules before playing online.

## Controls

[Shhh Fullbright Toggle](https://www.curseforge.com/minecraft/mc-mods/shhh-brightness-toggle) and [Shhh Builder](https://www.curseforge.com/minecraft/mc-mods/shhh-builder) both use **B**, **↑** and **↓**. In **Options → Controls → Key Binds**, give one mod three unused keys.

Released builds may appear under the original name **Shhh Brightness Toggle**.

| Default key | Action |
| :---: | --- |
| <kbd>B</kbd> | Switch between fullbright and normal brightness |
| <kbd>↑</kbd> | Raise brightness by 10 percentage points, up to 100% |
| <kbd>↓</kbd> | Lower brightness by 10 percentage points, down to 10% |

Change the keys under **Options → Controls → Key Binds**. Search for “brightness” or “fullbright”.

- **Fabric** — Open **Mods → the brightness mod → Configure** with Mod Menu installed. The keys work without Mod Menu.
- **Forge and NeoForge** — Use `/shhh` for settings or `/shhh toggle` to switch brightness from chat.

<details>
<summary>Settings, key bindings and configuration file</summary>

The settings screen lets you adjust brightness with a slider and switch off colored feedback. With colors enabled, the level changes from red at low brightness through yellow to green at 100%.

<img src="docs/images/showcase-modmenu.jpg" alt="Fabric settings screen with brightness slider and colored text option" width="850" />

<img src="docs/images/showcase-keybinds.jpg" alt="Minecraft controls showing the toggle, increase and decrease key bindings" width="850" />

On Fabric 26.3, the mod creates `config/shhh-brightness-toggle.json` in your profile with these defaults.

```json
{
  "enabled": true,
  "level": 1.0,
  "coloredText": true
}
```

The mod remembers whether fullbright is enabled. Set `level` from `0.1` to `1.0` in steps of `0.1`. Set `coloredText` to `false` for plain messages. Close Minecraft before editing the file. A missing, empty or malformed file resets to the defaults on the next launch.

</details>

## Supported versions

The [53 tagged releases](https://github.com/rafayshhh/shhh-brightness-toggle/releases) include three superseded patches. The table links the latest release for each supported combination.

**50 builds across 31 Minecraft versions** · 28 Fabric · 10 Forge · 12 NeoForge

Select the mod version under your loader to open its GitHub release. A dash means there is no build for that combination. The Java column shows the game runtime for each row.

| Minecraft | Fabric | Forge | NeoForge | Java |
| --- | --- | --- | --- | --- |
| 26.4 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.4) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.4-neoforge) | 25 |
| 26.3 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.3-neoforge) | 25 |
| 26.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.2) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.2-neoforge) | 25 |
| 26.1.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.1.2) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.1.2-neoforge) | 25 |
| 26.1.1 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.1.1) | — | — | 25 |
| 26.1 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc26.1) | — | — | 25 |
| 1.21.11 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.11) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.11-neoforge) | 21 |
| 1.21.10 | [1.0.1](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.21.10) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.10-neoforge) | 21 |
| 1.21.9 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.9) | — | — | 21 |
| 1.21.8 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.8) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.8-neoforge) | 21 |
| 1.21.7 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.7) | — | — | 21 |
| 1.21.6 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.6) | — | — | 21 |
| 1.21.5 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.5) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.5-neoforge) | 21 |
| 1.21.4 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.4) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.4-neoforge) | 21 |
| 1.21.1 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.1) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.1-forge) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.1-neoforge) | 21 |
| 1.21 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.21.0) | — | — | 21 |
| 1.20.6 | [1.0.1](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.20.6) | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.6-neoforge) | 21 |
| 1.20.4 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.4) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.4-forge) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.4-neoforge) | 17 |
| 1.20.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.2) | — | — | 17 |
| 1.20.1 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.1) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.20.1-forge) | — | 17 |
| 1.19.4 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.19.4) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.19.4-forge) | — | 17 |
| 1.19.3 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.19.3) | — | — | 17 |
| 1.19.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.19.2) | [1.0.1](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.19.2-forge) | — | 17 |
| 1.18.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.18.2) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.18.2-forge) | — | 17 |
| 1.17.1 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.17.1) | — | — | 16 |
| 1.16.5 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.16.5) | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.16.5-forge) | — | 8 |
| 1.15.2 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.15.2) | — | — | 8 |
| 1.14.4 | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.14.4) | — | — | 8 |
| 1.12.2 | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.12.2) | — | 8 |
| 1.8.9 | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.8.9) | — | 8 |
| 1.7.10 | — | [1.0.0](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0%2Bmc1.7.10-forge) | — | 8 |

The NeoForge build for Minecraft 26.4 was tested with the **beta loader** `26.4.0.31-beta`. Minecraft may show a startup warning. See [loader versions, Fabric API and source branches](docs/versions.md) for details.

## Troubleshooting

- **The game crashes when entering a world or opening settings.** Use [1.0.1](CHANGELOG.md) for Fabric 1.21.10, Fabric 1.20.6 or Forge 1.19.2. Other builds have their own release numbers.
- **The brightness message appears but the scene stays dark.** Temporarily disable shader packs and try again. Some shaders replace the lighting that the mod adjusts.
- **A key does nothing.** Check for conflicting bindings in Controls and try a free key while in a world.

## Build and test

Use JDK 25 for Fabric 26.3. From the repository root in PowerShell, run

```powershell
.\gradlew.bat clean build
```

This branch (`main`) builds only Fabric 26.3 and has no automated test sources. The wrapper writes the mod JAR to `build/libs/` in the Gradle project. See the [branch guide](docs/versions.md) for other targets.

[Report a bug](https://github.com/rafayshhh/shhh-brightness-toggle/issues/new?template=bug_report.yml) · [Request a feature or port](https://github.com/rafayshhh/shhh-brightness-toggle/issues/new?template=feature_request.yml) · [Build from source](CONTRIBUTING.md)

Created by [RafayShhh](https://github.com/rafayshhh) · [MIT License](LICENSE)

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
