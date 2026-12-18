# Changelog

Each Minecraft version and loader has its own release history. The [download table](README.md#supported-versions) links the current build for each pair.

## 2026-12-18 · 50 builds

Shhh Brightness Toggle now covers **31 Minecraft versions**, from Forge 1.7.10 to Fabric and NeoForge 26.4. The [version guide](docs/versions.md) lists 28 Fabric builds, 10 Forge builds and 12 NeoForge builds.

### Added

- Fabric builds for 1.14.4, 1.15.2, 1.21.6, 1.21.7 and 1.21.9.
- Forge builds for 1.7.10, 1.16.5 and 1.18.2.

### Fixed in 1.0.1

- [Fabric 1.20.6](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.20.6) fixed a world rendering crash when fullbright was active without Night Vision. Real Night Vision and Conduit Power still work normally.
- [Forge 1.19.2](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.19.2-forge) fixed a crash when selecting the mod in the Mods screen. The settings screen now stays open after running `/shhh`.

## 2026-12-14 to 2026-12-16 · Additional ports

- Fabric gained 1.17.1 and 1.19.3.
- Forge gained 1.19.4, 1.20.4 and 1.21.1.
- NeoForge gained 1.20.4, 1.20.6, 1.21.4, 1.21.5, 1.21.8, 1.21.10, 1.21.11, 26.1.2, 26.2 and 26.4. The 26.4 release uses a beta loader.

## 2026-12-13 · Fabric 1.21.10

[Version 1.0.1](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.1%2Bmc1.21.10) fixed a crash when entering a world with fullbright enabled and no active Night Vision effect.

## 2026-11-14 to 2026-12-10 · First ports

- Fabric support expanded to 1.16.5, 1.18.2, 1.19.2, 1.19.4, 1.20.1, 1.20.2, 1.20.4, 1.20.6, 1.21, 1.21.1, 1.21.4, 1.21.5, 1.21.8, 1.21.10, 1.21.11, 26.1, 26.1.1, 26.1.2, 26.2 and 26.4.
- Forge builds shipped for 1.8.9, 1.12.2, 1.19.2 and 1.20.1.
- NeoForge builds shipped for 1.21.1 and 26.3. Forge and NeoForge players can open settings with `/shhh` and toggle brightness with `/shhh toggle`.

## 2026-11-12 · Initial release

[Shhh Brightness Toggle 1.0.0 for Fabric 26.3](RELEASE_NOTES_1.0.0.md) introduced client-side fullbright with three rebindable keys, ten brightness levels, optional colored feedback and Mod Menu settings. The mod saves preferences in JSON and restores normal brightness when you toggle it off, leave a world or close the game.
