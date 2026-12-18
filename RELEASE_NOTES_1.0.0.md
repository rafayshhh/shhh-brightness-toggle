# Shhh Brightness Toggle 1.0.0 for Fabric 26.3

These notes cover the original Minecraft 26.3 release on Fabric. For other versions and loaders, use the [download table](README.md#supported-versions) and [changelog](CHANGELOG.md).

[Original GitHub release](https://github.com/rafayshhh/shhh-brightness-toggle/releases/tag/v1.0.0) · [Installation](README.md#installation) · [Controls](README.md#controls)

## Requirements

| Component | Version |
| --- | --- |
| Minecraft Java Edition | 26.3 |
| Fabric Loader | 0.20.1 or newer |
| Fabric API | 0.166.2+26.3 |
| Java | 25 |
| Mod Menu | Optional for in-game settings |

## Features

- Press **B** to toggle brightness. The up and down arrow keys adjust the level in 10% steps from 10% to 100%. All three keys can be rebound.
- The mod adjusts Minecraft’s lightmap without adding a Night Vision effect, potion particles or an inventory icon.
- The on-screen message and slider change from red through yellow to green as the level increases. Mod Menu lets you turn off colors and adjust the level with a slider.
- The mod saves settings in `config/shhh-brightness-toggle.json` and restores defaults if the file is missing, empty or malformed.
- Normal brightness returns when you disable fullbright, leave a world, disconnect or close Minecraft.

## Compatibility

This client-only release hooks into `LightmapRenderStateExtractor` in Minecraft 26.3. Shader packs and other renderers can change the lightmap. If you see a conflict with Sodium, Iris or a shader pack, include the versions and whether it happens with shaders disabled in your [bug report](https://github.com/rafayshhh/shhh-brightness-toggle/issues/new?template=bug_report.yml).

Check the server’s fullbright rules before using the mod online.
