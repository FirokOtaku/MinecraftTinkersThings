# Integrating with Colored Lux

[简体中文](colored-lux.zh-hans.md) · [Integration catalog](readme.en-us.md)

Use client JSON to configure colored lights for registered blocks and entities. Use a LuxPack to distribute a collection of lighting effects, or Java handlers for effects that depend on game state. Keep gameplay light levels in vanilla block properties so they work on servers and clients without Lux.

## Target version and development setup

- **Colored Lux 12.6.38** (`lux`) targets Minecraft 1.12.2. Zeith / DragonForge maintains it as a remake of Albedo. The source is MIT-licensed. Follow CurseForge distribution terms when packaging the mod itself. [CurseForge](https://www.curseforge.com/minecraft/mc-mods/colored-lux) · [Source branch](https://github.com/dragon-forge/ColoredLux/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/2902.html)
- **HammerLib 12.2.66 or later** (`hammercore`) is required by Lux 12.6.38, as declared by `org.zeith.lux.ColoredLux`. Tiths uses [HammerLib 12.2.66, file 8428179](https://www.curseforge.com/minecraft/mc-mods/hammer-lib/files/8428179).
- **Tiths soft dependencies** are `after:lux@[1.12.2,);` and `after:hammercore@[12.2.66,);`. [Build configuration](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:hammer-lib-247401:8428179")
implementation fg.deobf("curse.maven:colored-lux-347912:8428208")
```

Keep both coordinates in `atSource` so `collectDependencyAts` can pick up `hc_at.cfg` and `lux_at.cfg` for the FG5 development runtime. Run the task when either dependency changes. If the same development instance includes Avaritia, it also needs the legacy mapping properties and access transformers described in the [Avaritia guide](avaritia.en-us.md#forgegradle-5-startup-compatibility).

## Configure existing blocks and entities with JSON

Place `lights-block.json` and `lights-entity.json` under the client game's `config/lux/` directory. Lux reads those filesystem files. Tiths jar assets are outside this discovery path. Client `preInit` sets the paths and creates stubs pointing to a schema example if the files are missing. Key entries by block or entity registry ID and use a light object or array for color, radius, expressions, and state filters. [JSON loader](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/client/json/JsonBlockLights.java) · [Schema example](https://gist.github.com/Zeitheron/af88ef85b495532f309f5dd9986760cb)

Client `postInit` calls `LuxManager.reload()` to load light definitions. Install the files before launch, or write them during Tiths client `preInit` or `init` to make the initial read. With `after:lux`, a write during `postInit` needs a later `/lux reload`. Use that command to apply edits to an open client. [Client lifecycle](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/proxy/ClientProxy.java) · [Reload command](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/client/commands/CommandLux.java)

## Package a collection of effects as a LuxPack

Install the folder or ZIP under the game directory's `luxpacks/` folder and enable it in the client's LuxPack UI. Place the selection configuration in `config/lux/luxpacks.json` before launch to apply it to the first discovery pass. `ClientProxy.preInit()` initializes selection and reads packs through `LuxPackRepository`. Client `postInit` reload and `/lux reload` apply enabled packs. The discovery path is `luxpacks/`. Packaging assets inside Tiths or putting a pack under `resourcepacks/` will leave it undiscovered. [Pack repository source](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/luxpack/LuxPackRepository.java) · [Example packs](https://github.com/dragon-forge/LuxPacks)

The pack code under `org.zeith.lux.luxpack` provides `LuxPackMeta`, `ILuxPackAPI`, `LuxPackAPIv1`, `LuxPackAPIv2`, and the `JSWorld` / `JSBlockPos` helpers. See `CreateLuxPackEvent`, `ReloadLuxManagerEvent`, and `CalculateFogIntensityEvent` for pack and fog hooks.

## Register or gather lights in Java

- **Registered handlers.** Call `LuxManager.registerBlockLight(Block, ILightBlockHandler)` or `registerEntityLight(EntityEntry, ILightEntityHandler)` from client integration code. Add lights to the event with `event.add(ColoredLight)` or use `ColoredLight.Builder`. `LuxManager.reload()` clears the maps, loads JSON, scans `IGlowingBlock` implementations, and posts `ReloadLuxManagerEvent`. Register in that event to cover the initial load and subsequent reloads. [LuxManager](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/api/LuxManager.java)
- **HammerLib interfaces.** Use `com.zeitheron.hammercore.api.lighting.impl.IGlowingBlock` on blocks for discovery during `LuxManager.reload()`. Block entities and entities implementing `IGlowingEntity` supply lights via `produceColoredLight(...)`. Isolate these optional interface references for installations without HammerLib and guard Lux-specific client code with `Loader.isModLoaded("lux")`.
- **Transient lights.** Subscribe to client `GatherLightsEvent` for effects such as projectiles or held items that need no permanent registration. [GatherLightsEvent](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/api/event/GatherLightsEvent.java)

## Constraints and verification

Lux provides client-side lighting. Use JSON, LuxPacks, or Java for light registration. This release has no CraftTweaker equivalent or modern datapack discovery for lights.

The development checks cover dependency resolution, compilation, and client startup to the menu with HammerLib and Lux. The extension timing is based on source and release-artifact inspection. Tiths lighting effects and Lux reload behavior remain untested.
