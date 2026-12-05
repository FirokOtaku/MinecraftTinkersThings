# Ore Reeds（矿石甘蔗）联动指南

[English](ore-reeds.en-us.md) · [联动目录](readme.zh-hans.md)

用 `growBlocks` 让现有甘蔗长在 Tiths 方块上, 用 Forge 配方在现有矿石甘蔗物品与 Tiths 材料之间转换。如果要为 Tiths 材料新增甘蔗品种, 可以注册 Tiths 自有方块, 或在 Ore Reeds 上游增加扩展接口。

## 目标版本与开发配置

- 模组 ID 为 `ore_reeds`。本指南适用于 sekelsta 的 `ore_reeds-1.12.2-1.1.1.jar`。目标发布版的复用和再分发条款尚未核实。[CurseForge](https://www.curseforge.com/minecraft/mc-mods/ore-reeds) · [1.12.2 源码](https://github.com/sekelsta/ore_reeds/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/5244.html)
- Tiths 软依赖为 `after:ore_reeds;`。发布版 jar 无需收集 Access Transformer。[构建配置](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:ore-reeds-302688:2765073")
```

## 配置现有品种

编辑磁盘上的 `config/ore_reeds.cfg`。Forge 在模组构造阶段同步 `@Config`, 早于 `preInit`。请在启动前安装或合并注册设置, 修改后重启游戏。使用 `after:ore_reeds;` 时, Tiths 的 `preInit` 和 `init` 都会错过首次同步。内置品种在注册表事件中注册, 配置同步不会重建这些注册项。[Forge 配置同步](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/FMLModContainer.java) · [ReedsConfig](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/config/ReedsConfig.java) · [ReedConfig](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/config/ReedConfig.java)

- `mods` 控制内置品种的启用条件。列表中任一模组已加载或列表包含 `"minecraft"` 时启用, 列表为空时禁用。
- `growBlocks` 列出允许该品种生长的方块注册 ID, 默认值包括矿石或宝石精华方块。将 Tiths 方块 ID 加入这里可为该品种增加新的生长基底。
- `slowdown` 控制相对于普通甘蔗的生长速率（`1/slowdown`）。

## 添加转换配方

将 Forge 配方 JSON 打包到 `assets/tiths/recipes/`, 引用已注册的 Ore Reeds 物品。引用这些物品的配方应以 `ore_reeds` 已加载为条件。Forge 的 `CraftingHelper` 在 FML `init` 之前的配方加载过程中扫描模组源, 因此应在启动前打包配方。`after:ore_reeds;` 不影响资源发现。CraftTweaker 也可以编辑普通物品配方。尚未确认受支持的配方热重载方式。[Forge 配方加载器](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/common/crafting/CraftingHelper.java)

## 添加 Tiths 自有品种

`ModBlocks` 定义固定的甘蔗品种, 包括 `iron_reed`、`gold_reed`, 以及 Thaumcraft 的 `cinnabar_reed` 和 `amber_reed`。`BlockOreReed` 是公开类, 但没有供其他模组添加品种的公开注册表。要为 Tiths 金属提供新产物, 可以实现并注册 Tiths 自有方块。要直接给 Ore Reeds 增加品种, 则需上游提供注册接口或维护 fork。`integration/thaumcraft/ThaumcraftAspects.java` 中的要素支持服务于内置 Thaumcraft 联动。[方块注册](https://github.com/sekelsta/ore_reeds/blob/1.12.2/src/main/java/ore_reeds/blocks/ModBlocks.java)

## 限制与验证范围

1.12.2 发布版没有品种 JSON 加载器、专用的 CraftTweaker 或 GroovyScript API、IMC 或 NBT 注册机制、Java SPI, 也不支持现代数据包和标签。

配置及注册时序依据源码和发布产物。Tiths 配方与自有方块方案仍待实现及运行时验证。
