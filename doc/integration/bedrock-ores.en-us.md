# Integrating with Bedrock Ores

[简体中文](bedrock-ores.zh-hans.md) · [Integration catalog](readme.en-us.md)

Add an external JSON file under `config/bedrockores/` to define bedrock veins for Tiths ores. Use the same mechanism to patch existing definitions without editing the Bedrock Ores jar.

## Target version and development setup

- **Mod ID** `bedrockores`. This guide targets Sangar / MightyPirates' `Bedrock Ores-MC1.12-1.2.7.42.jar`, licensed under MIT. [CurseForge](https://www.curseforge.com/minecraft/mc-mods/bedrockores) · [MC1.12 source](https://github.com/MightyPirates/BedrockOres/tree/master-MC1.12) · [MC百科](https://www.mcmod.cn/class/975.html)
- **Tiths soft dependency** `after:bedrockores;`. [Build configuration](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:bedrockores-275083:2602707")
```

### ForgeGradle 5 access transformer

Keep the same coordinate in `atSource` and run `collectDependencyAts` when it changes. The task merges the jar's manifest-declared `bedrockores_at.cfg` into `src/main/resources/META-INF/tiths_at.cfg`. The rule makes `World.findingSpawnPoint` (`field_72987_B` in SRG) public in the development runtime. `WorldGeneratorBedrockOre.generateImpl()` reads that field, including on the `Retrogen.tickEnd()` path, so a missing rule can cause `IllegalAccessError` after the client reaches the main menu. [Build configuration](../../build.gradle)

## Define veins with external JSON

`ProxyCommon.onPostInit()` calls `OreConfigManager.load()`. The manager first reads built-ins listed by `/assets/bedrockores/config/_index.json` on the classpath. It then scans the game directory's `config/bedrockores/*.json` nonrecursively, in alphanumeric order. Later entries can patch earlier definitions by overwriting only the specified fields. Unindexed resources and arbitrary assets bundled in other mods are ignored. [Lifecycle entry point](https://github.com/MightyPirates/BedrockOres/blob/master-MC1.12/src/main/java/li/cil/bedrockores/common/ProxyCommon.java) · [Config loader](https://github.com/MightyPirates/BedrockOres/blob/master-MC1.12/src/main/java/li/cil/bedrockores/common/config/OreConfigManager.java)

For Tiths ores, install or merge `config/bedrockores/tiths.json` before launch. If a Tiths integration writes the file, do so in `preInit` or `init` when `Loader.isModLoaded("bedrockores")` is true. With `after:bedrockores;`, Tiths' `postInit` misses the initial read. Restart after editing the definitions. Calling `load()` again may leave lists or caches intact, and a supported live reload is unverified.

Use the `_example.json` extracted on first launch with an empty config directory as the field reference. The built-in `assets/bedrockores/config/tconstruct.json` shows Nether cobalt and ardite veins.

- Set `state.name` to the ore block ID and add `state.properties` for variants.
- Use `enabled`, `weight`, and the `width*`, `height*`, `count*`, and `yield*` fields to control veins.
- Use dimension and biome `whitelist` / `blacklist` filters with `type`, `id`, or `dictionary` selectors.
- Group equivalent ores across mods with `group` and `groupOrder`. The lowest order wins.
- Use `extractionCooldownScale` to tune miner speed for that ore.

## Inspect definitions and place blocks

- `Settings` controls global generation, miners, and the ore-domain blacklist (`oreModBlacklist`). Define individual ores with the JSON loader.
- Use `CommandBedrockOres` subcommands `list`, `info`, `wrap`, and `unwrap` to inspect or debug bedrock ore block entities.
- Third-party worldgen tools such as Custom Ore Gen can place `bedrockores:bedrock_ore` with an ore state and yield in its block-entity NBT. Follow `TileEntityBedrockOre` serialization. For example, `{amount:500, ore:{Name:"minecraft:coal_ore"}, id:"bedrockores:bedrock_ore"}` represents 500 units of coal ore.

## Constraints and verification

`OreConfigManager.INSTANCE` exposes `getOres()`, `getOre(world, chunk, random)`, and `load()`. This release has no documented `registerOre()` API. Avoid reflection or direct list mutation for content registration. This version has no CraftTweaker or GroovyScript ore registration, IMC ore-list channel, or modern datapack support.

Development checks cover compilation, public visibility of `World.findingSpawnPoint`, entry into a disposable integrated-server world, and one queued retrogen cycle that saved `bedrockores.generated = true`. Existing saves, long-running gameplay, and dedicated servers remain untested. The proposed Tiths ore definitions still need implementation and testing.
