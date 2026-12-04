# Optional mod integration guides

[简体中文](readme.zh-hans.md)

Use these guides to choose an extension mechanism, configure the development environment, and determine when to package resources or install configuration for Tinkers' Things (Tiths). The project targets Minecraft **1.12.2**, Forge **14.23.5.2860**, Java **8**, and ForgeGradle **5** with **stable 39-1.12** mappings. [Gradle dependencies](../../build.gradle) · [Project versions](../../gradle.properties)

## Integration catalog

| Mod | Mod ID | Guides | Development dependencies via CurseMaven | Current phase |
| --- | --- | --- | --- | --- |
| Ore Reeds | `ore_reeds` | [English](ore-reeds.en-us.md) / [简体中文](ore-reeds.zh-hans.md) | Ore Reeds 1.1.1 | Research complete + Added as dev dependency; integration not implemented |
| Bedrock Ores | `bedrockores` | [English](bedrock-ores.en-us.md) / [简体中文](bedrock-ores.zh-hans.md) | Bedrock Ores 1.2.7.42 | Research complete + Added as dev dependency; integration not implemented |
| Oreberries | `oreberries` | [English](oreberries.en-us.md) / [简体中文](oreberries.zh-hans.md) | Oreberries 0.5.0 | Research complete + Added as dev dependency; integration not implemented |
| Colored Lux | `lux` | [English](colored-lux.en-us.md) / [简体中文](colored-lux.zh-hans.md) | Colored Lux 12.6.38 + HammerLib 12.2.66 | Research complete + Added as dev dependency; integration not implemented |
| Avaritia | `avaritia` | [English](avaritia.en-us.md) / [简体中文](avaritia.zh-hans.md) | Avaritia 3.3.0.37 + CodeChickenLib 3.2.3.358 | Research complete + Added as dev dependency; integration not implemented |

## Development dependencies and load timing

- Declare published jars with `implementation fg.deobf(...)`. The catalog targets are optional at runtime for Tiths. Their own prerequisites apply when they are installed. Keep references to optional mod classes in integration code loaded only when the required mod is present, and keep client-only APIs off dedicated servers. [Gradle dependencies](../../build.gradle) · [Tiths `@Mod` metadata](../../src/main/java/firok/tiths/TinkersThings.java)
- Forge runs every mod's `preInit` before any `init` handler, and every `init` before any `postInit` handler. Within a phase, `after:<modid>` controls relative ordering only. It does not copy files, change how files are discovered, or trigger reloads. [Forge `@Mod`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/Mod.java) · [`Loader`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/Loader.java) · [`FMLModContainer`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/FMLModContainer.java)
- Package static resources at the paths the target loader actually scans. Mod jars are available before `preInit`, but classpath lookup, resource-manager lookup, and direct scans of mod sources discover different inputs. Install or merge external configuration by the target's first read. Use a supported reload where the guide identifies one.

## Lifecycle labels

- **Not researched** — the target is identified and its version-specific extension mechanisms still need investigation.
- **Research complete** — the guide covers the selected version's extension mechanisms and limitations.
- **Added as dev dependency** — the build declares the dependency. See the individual guide for resolution, compilation, and runtime checks.
- **Integration implemented** — Tiths provides cross-mod content or behavior. Document its scope and verification separately.

[Project integration workflow](../../.cursor/skills/research-mod-integration/SKILL.md)
