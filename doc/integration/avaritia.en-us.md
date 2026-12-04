# Integrating with Avaritia

[简体中文](avaritia.zh-hans.md) · [Integration catalog](readme.en-us.md)

Bundle JSON in the Tiths jar to add Extreme Crafting Table or Neutronium Compressor recipes. Use CraftTweaker for pack-specific changes and Java only when built-in recipe types cannot express the behavior you need. These are implementation options for Tiths.

## Target version and development setup

- **Mod ID:** `avaritia`. This guide targets `Avaritia-1.12.2-3.3.0.37-universal.jar` (CurseForge project `261348`, file `3143349`). The Minecraft 1.12.2 fork is maintained by Morpheus1101 and follows the covers1624 recipe rewrite. [CurseForge](https://www.curseforge.com/minecraft/mc-mods/avaritia-1-10) · [Source branch](https://github.com/Morpheus1101/Avaritia/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/505.html)
- **Prerequisite:** CodeChickenLib (`codechickenlib`). Tiths uses CCL 3.2.3.358 for development. The reuse and redistribution terms for the target release are unverified here.
- **Tiths soft dependency:** `after:avaritia;`. [Build configuration](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:codechicken-lib-1-8-242818:2779848")
implementation fg.deobf("curse.maven:avaritia-1-10-261348:3143349")
```

### ForgeGradle 5 startup compatibility

CCL 3.2.3.358 reads two FG2 system properties in `ObfMapping$MCPRemapper.getConfFiles()`. Missing values can cause `NullPointerException` when CCL constructs. Tiths supplies the properties to every Minecraft run configuration:

- `net.minecraftforge.gradle.GradleStart.srg.notch-srg` points to `build/legacyMappings/notch-srg.srg`. `prepareLegacyMappings` converts the output of `extractSrg` to the legacy SRG format.
- `net.minecraftforge.gradle.GradleStart.csvDir` points to `build/extractMappings`, which contains `fields.csv` and `methods.csv` from `extractMappings` for the project's stable 39-1.12 mappings.

After `clean`, run `prepareRuns` or regenerate IDE runs before launching from an IDE. Use Java 8 for the game and a JDK compatible with the Gradle wrapper for the build.

Keep both published jars in `atSource` so `collectDependencyAts` can merge `ccl_at.cfg` and `avaritia_at.cfg` into `src/main/resources/META-INF/tiths_at.cfg`. FG5 dependency deobfuscation alone does not widen the required members. For example, `CCBlockStateLoader.onTextureStitchPre()` needs access to `ModelBakery.blockModelShapes` to avoid `IllegalAccessError`. Run `collectDependencyAts` after changing either dependency. [Build configuration](../../build.gradle)

## Bundle recipes in the Tiths jar

Avaritia calls `AvaritiaRecipeManager.init()` from Forge's `RegistryEvent.Register<IRecipe>`, before FML `init`. The manager scans every active mod container's source and looks under its namespace. Place resources in these paths before launch. `after:avaritia;` has no role in discovering packaged recipes. Files generated during `init` miss the scan. [Avaritia entry point](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/Avaritia.java) · [Recipe manager](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/recipe/AvaritiaRecipeManager.java)

| Path in the Tiths jar | Purpose |
| --- | --- |
| `assets/tiths/avaritia_recipes/extreme/**/*.json` | Extreme recipes using `avaritia:shaped` or `avaritia:shapeless` |
| `assets/tiths/avaritia_recipes/compressor/**/*.json` | Compressor recipes using `avaritia:compressor` |
| `assets/tiths/avaritia_recipes/_factories.json` | Optional custom `IRecipeFactory` class names |
| `assets/tiths/avaritia_recipes/_constants.json` | Shared constants for Forge `JsonContext` |

Recipe files whose names start with `_` are skipped. Recipe IDs use `ResourceLocation(modid, relativePath)`. When Avaritia is absent, its loader does not read these files. Restart to test changes to packaged recipes. A supported live JSON reload is unverified.

For example, use Extreme recipes for Tiths late-game materials and Compressor recipes for dense intermediates. Standard JSON types avoid Java references to Avaritia.

## Use scripts or Java for specialized behavior

- **CraftTweaker.** With CraftTweaker installed, use `mods.avaritia.ExtremeCrafting` for `addShaped`, `addShapeless`, `remove*`, and `removeAll*`. Use `mods.avaritia.Compressor` for `add(name, output, amount, input, optional absolute)`, `remove`, and `removeAll`. Tiths does not declare CraftTweaker as a development dependency. See Avaritia's `compat/crafttweaker/ExtremeCrafting.java` and `Compressor.java`.
- **Java recipes.** `AvaritiaRecipeManager.EXTREME_RECIPES` and `COMPRESSOR_RECIPES` map `ResourceLocation` to `IExtremeRecipe` and `ICompressorRecipe`, respectively. Only add entries after the manager populates the maps in the recipe registry event. Direct map access is timing-sensitive. Prefer JSON or scripts when they cover the recipe.
- **Rendering and JEI.** Use `morph.avaritia.api.ICosmicRenderItem` or `IHaloRenderItem` for optional client-side item effects. Avaritia's `compat/jei/AvaritiaJEIPlugin` provides Extreme and Compressor categories when JEI is present.

## Constraints and verification

`ConfigHandler` controls features and balance. Use the recipe loader to add recipes. This release provides no IMC recipe channel, GroovyScript adapter, or modern datapack recipe discovery. [Config source](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/handler/ConfigHandler.java)

The development build has compiled, generated IDE run configurations, and loaded Avaritia and CCL to the client menu. Recipe discovery and timing are based on source and release-artifact inspection. Custom recipes and reload behavior remain untested.
