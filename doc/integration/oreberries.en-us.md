# Integrating with Oreberries

[简体中文](oreberries.zh-hans.md) · [Integration catalog](readme.en-us.md)

Define new berry types by merging entries into `config/oreberries.json` before launch. Use matching OreDictionary names and smelting outputs to connect the berries to existing Tiths and Tinkers' Construct recipes.

## Target version and development setup

- **Mod ID** `oreberries`. This guide targets josephcsible's `oreberries-1.12.x-0.5.0.jar` for Minecraft 1.12–1.12.2. The license is GPL v2+. [CurseForge](https://www.curseforge.com/minecraft/mc-mods/oreberries) · [1.12.1 source branch](https://github.com/josephcsible/Oreberries/tree/1.12.1) · [MC百科](https://www.mcmod.cn/class/3290.html)
- **Tiths soft dependency** `after:oreberries;`. The release jar has no Access Transformer to collect. Oreberries can run without Tinkers' Construct (TiC). [Build configuration](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:oreberries-275408:2578045")
```

## Define berries before launch

`CommonProxy.preInit()` reads `config/oreberries.json` from the game directory and constructs definitions for subsequent registration. It does not scan other mods' jar assets. Install or merge the file before launch, since Tiths `preInit` runs after Oreberries with `after:oreberries;`. Restart after definition changes. Neither `postInit` nor Forge config synchronization rebuilds the definitions. Invalid JSON can prevent startup, so validate the merged file before distributing it. [Lifecycle entry point](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/proxy/CommonProxy.java) · [JSON schema](https://github.com/josephcsible/Oreberries/wiki/oreberries.json)

Keep existing entries when adding Tiths definitions. The first-run defaults include iron, gold, copper, tin, aluminum, and essence. Use the fields below to adapt a definition. [Default entries](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/OreberriesJson.java) · [Entry parser](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/OreberryConfig.java)

| Field | Purpose |
| --- | --- |
| `bushName` / `berryName` | Display names |
| `color` / `tooltip` | Hex tint (`#RRGGBB`) and optional item tooltip |
| `oredictNames` | OreDictionary names for the berry |
| `smeltingResult` | `null`, an item ID, an OreDictionary name, or a nested nugget definition |
| `special` | Set to `"essence"` for XP berries and their textures |
| `growsInLight` | Light requirements for placement and growth |
| `tradeable` | Eligibility for Tinker villager trades |
| `rarity` / `density` / height settings / `sizeChance` | World generation |
| `replaceBlocks` | Blocks that world generation may replace |
| `dimensions` / `biomes` and their whitelist flags | Dimension and biome filters |
| `minDrops` / `maxDrops` | Harvest drops |

## Connect berries to recipes and trades

- Use an OreDictionary name such as `nuggetXxx` if the target Tiths or TiC recipe consumes that name. `smeltingResult` can point to a Tiths nugget or ingot. Oreberries creates the corresponding OreDictionary entries and furnace recipes from the JSON.
- With TiC present, `VillagerTinkerTrades` provides trades for eligible berries. The Forge file `config/oreberries.cfg` controls global growth chances, bonemeal and Tinker villager enablement. Define berry types in `oreberries.json`. [Global config](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/GeneralConfig.java)
- Use `rarity: 0` to disable world generation for a berry type when bushes should instead come from crafting or trading.

## Constraints and verification

This release has no public runtime `registerBerry()` API, TiC material registration API, IMC registration channel, CraftTweaker berry-type registration, or modern datapacks. CraftTweaker can work with items and recipes after registration.

Definition loading and registration timing are based on source and release-artifact inspection. Tiths berry definitions and recipes still need implementation and runtime verification.
