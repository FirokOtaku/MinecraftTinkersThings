# Avaritia（无尽贪婪）联动指南

[English](avaritia.en-us.md) · [联动目录](readme.zh-hans.md)

在 Tiths jar 中打包 JSON, 即可为终极工作台和中子态素压缩机添加配方。整合包专用调整可使用 CraftTweaker。内置配方类型无法表达所需行为时, 再考虑 Java。以下是供 Tiths 采用的实现方案。

## 目标版本与开发配置

- **模组 ID**为 `avaritia`。本指南适用于 `Avaritia-1.12.2-3.3.0.37-universal.jar`（CurseForge 项目 `261348`, 文件 `3143349`）。Minecraft 1.12.2 分支由 Morpheus1101 维护, 沿用 covers1624 重写的配方系统。[CurseForge](https://www.curseforge.com/minecraft/mc-mods/avaritia-1-10) · [源码分支](https://github.com/Morpheus1101/Avaritia/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/505.html)
- **前置依赖**为 CodeChickenLib（`codechickenlib`）。Tiths 开发环境使用 CCL 3.2.3.358。目标发布版的复用和再分发条款尚未核实。
- **Tiths 软依赖**为 `after:avaritia;`。[构建配置](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:codechicken-lib-1-8-242818:2779848")
implementation fg.deobf("curse.maven:avaritia-1-10-261348:3143349")
```

### ForgeGradle 5 启动兼容

CCL 3.2.3.358 在 `ObfMapping$MCPRemapper.getConfFiles()` 中读取两个 FG2 系统属性。缺少属性值会在 CCL 构造阶段触发 `NullPointerException`。Tiths 为所有 Minecraft 运行配置提供以下属性。

- `net.minecraftforge.gradle.GradleStart.srg.notch-srg` 指向 `build/legacyMappings/notch-srg.srg`。`prepareLegacyMappings` 将 `extractSrg` 的输出转换为旧版 SRG 格式。
- `net.minecraftforge.gradle.GradleStart.csvDir` 指向 `build/extractMappings`, 其中包含 `extractMappings` 为项目的 stable 39-1.12 映射提取的 `fields.csv` 和 `methods.csv`。

执行 `clean` 后, 先运行 `prepareRuns` 或重新生成 IDE 运行配置, 再从 IDE 启动。游戏使用 Java 8, 构建使用与项目 Gradle Wrapper 兼容的 JDK。

在 `atSource` 中保留两个发布版 jar, 由 `collectDependencyAts` 将 `ccl_at.cfg` 和 `avaritia_at.cfg` 合并到 `src/main/resources/META-INF/tiths_at.cfg`。FG5 的依赖反混淆不会自动放宽所需成员的可见性。例如, `CCBlockStateLoader.onTextureStitchPre()` 需要访问 `ModelBakery.blockModelShapes`, 否则会触发 `IllegalAccessError`。更换任一依赖后运行 `collectDependencyAts`。[构建配置](../../build.gradle)

## 在 Tiths jar 中打包配方

Avaritia 在 Forge 的 `RegistryEvent.Register<IRecipe>` 中调用 `AvaritiaRecipeManager.init()`, 早于 FML `init`。配方管理器扫描所有活动模组容器的源文件, 并按各自的命名空间查找资源。启动前将资源放入下列路径。打包配方的发现与 `after:avaritia;` 无关, 在 `init` 生成文件会错过扫描。[Avaritia 入口](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/Avaritia.java) · [配方管理器](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/recipe/AvaritiaRecipeManager.java)

| Tiths jar 内的路径 | 用途 |
| --- | --- |
| `assets/tiths/avaritia_recipes/extreme/**/*.json` | 终极工作台配方, 使用 `avaritia:shaped` 或 `avaritia:shapeless` |
| `assets/tiths/avaritia_recipes/compressor/**/*.json` | 压缩机配方, 使用 `avaritia:compressor` |
| `assets/tiths/avaritia_recipes/_factories.json` | 可选的自定义 `IRecipeFactory` 类名 |
| `assets/tiths/avaritia_recipes/_constants.json` | Forge `JsonContext` 使用的共享常量 |

文件名以 `_` 开头的文件不会作为配方读取。配方 ID 采用 `ResourceLocation(modid, relativePath)`。未安装 Avaritia 时, 这些文件不会被其加载器读取。修改打包配方后重启验证。尚未确认受支持的 JSON 热重载方式。

例如, 可用终极工作台配方制作 Tiths 后期材料, 用压缩机配方制作高密度中间产物。采用内置 JSON 类型可以避免在 Java 中引用 Avaritia。

## 使用脚本或 Java 实现特殊行为

- **CraftTweaker**。安装 CraftTweaker 后, 使用 `mods.avaritia.ExtremeCrafting` 的 `addShaped`、`addShapeless`、`remove*`、`removeAll*`, 或 `mods.avaritia.Compressor` 的 `add(name, output, amount, input, optional absolute)`、`remove`、`removeAll`。Tiths 未声明 CraftTweaker 开发依赖。参见 Avaritia 的 `compat/crafttweaker/ExtremeCrafting.java` 和 `Compressor.java`。
- **Java 配方**。`AvaritiaRecipeManager.EXTREME_RECIPES` 和 `COMPRESSOR_RECIPES` 分别以 `ResourceLocation` 为键, 值类型分别为 `IExtremeRecipe` 和 `ICompressorRecipe`。应在配方注册表事件中管理器填充映射后再添加条目。直接操作映射对时序敏感, 能用 JSON 或脚本表达时优先使用它们。
- **渲染与 JEI**。可用 `morph.avaritia.api.ICosmicRenderItem` 或 `IHaloRenderItem` 提供可选的客户端物品特效。安装 JEI 后, Avaritia 的 `compat/jei/AvaritiaJEIPlugin` 会提供终极工作台和压缩机分类。

## 限制与验证范围

`ConfigHandler` 控制功能开关和平衡参数。添加配方请使用配方加载器。此版本没有 IMC 配方通道、GroovyScript 适配器或现代数据包配方发现机制。[配置源码](https://github.com/Morpheus1101/Avaritia/blob/1.12.2/src/main/java/morph/avaritia/handler/ConfigHandler.java)

开发环境已验证编译、IDE 运行配置生成, 以及加载 Avaritia 和 CCL 后进入客户端主菜单。配方发现和时序依据源码及发布产物。自定义配方与重载行为尚未测试。
