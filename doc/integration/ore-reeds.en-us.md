# Integrating with Ore Reeds

[简体中文](ore-reeds.zh-hans.md) · [Integration catalog](readme.en-us.md)

Use `growBlocks` to let existing reeds grow on Tiths blocks. Use Forge recipes to exchange existing Ore Reeds items for Tiths materials. To add a new species for a Tiths material, provide a Tiths-owned block or extend Ore Reeds upstream.

## Target version and development setup

- **Mod ID** `ore_reeds`. This guide targets sekelsta's `ore_reeds-1.12.2-1.1.1.jar`. The target release's reuse and redistribution terms are unverified here. [CurseForge](https://www.curseforge.com/minecraft/mc-mods/ore-reeds) · [1.12.2 source](https://github.com/sekelsta/ore_reeds/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/5244.html)
- **Tiths soft dependency** `after:ore_reeds;`. The release jar has no Access Transformer to collect. [Build configuration](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:ore-reeds-302688:2765073")
```

## Configure existing species

Edit `config/ore_reeds.cfg` on disk. Forge synchronizes `@Config` during mod construction, before `preInit`. Install or merge registration settings before launch and restart after changing them. With `after:ore_reeds;`, Tiths `preInit` and `init` both miss the initial sync. Built-in species are registered in registry events. Config synchronization does not rebuild those registrations. [Forge config synchronization](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/FMLModContainer.java) · [ReedsConfig](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/config/ReedsConfig.java) · [ReedConfig](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/config/ReedConfig.java)

- `mods` enables a built-in species when any listed mod is loaded or when the list contains `"minecraft"`. An empty list disables the species.
- `growBlocks` lists the block registry IDs a reed can grow on. The defaults include ore or gem essence blocks. Add a Tiths block ID here to extend the growing surfaces for that species.
- `slowdown` sets the growth rate relative to sugarcane (`1/slowdown`).

## Add conversion recipes

Bundle Forge recipe JSON under `assets/tiths/recipes/` and refer to registered Ore Reeds items. Keep recipes conditional on `ore_reeds` being loaded if they reference its items. Forge's `CraftingHelper` scans mod sources during recipe loading before FML `init`. Package recipes before launch. `after:ore_reeds;` does not change which assets are discovered. CraftTweaker can also edit ordinary item recipes. A supported live recipe reload is unverified. [Forge recipe loader](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/common/crafting/CraftingHelper.java)

## Add a Tiths-owned species

`ModBlocks` defines a fixed set of species, including `iron_reed`, `gold_reed`, and Thaumcraft's `cinnabar_reed` and `amber_reed`. `BlockOreReed` is public, but there is no public species registry that other mods can extend. Implement and register a Tiths-owned block if you need new products for Tiths metals. Adding a new species to Ore Reeds itself requires an upstream registration API or a fork. Existing Thaumcraft aspect support in `integration/thaumcraft/ThaumcraftAspects.java` serves the built-in integration. [Block registration](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/blocks/ModBlocks.java)

## Constraints and verification

The 1.12.2 release provides no species JSON loader, dedicated CraftTweaker or GroovyScript API, IMC or NBT registration mechanism, Java SPI, or modern datapacks and tags.

Configuration and registration timing are based on source and release-artifact inspection. The proposed Tiths recipes and blocks still need implementation and runtime verification.
