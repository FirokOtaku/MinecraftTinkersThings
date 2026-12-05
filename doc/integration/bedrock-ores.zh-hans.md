# Bedrock Ores（基岩矿簇）联动指南

[English](bedrock-ores.en-us.md) · [联动目录](readme.zh-hans.md)

在 `config/bedrockores/` 中添加外部 JSON, 为 Tiths 矿石定义基岩矿脉。现有定义也可以通过同一机制修改, 无需编辑 Bedrock Ores jar。

## 目标版本与开发配置

- 模组 ID 为 `bedrockores`。本指南适用于 Sangar / MightyPirates 的 `Bedrock Ores-MC1.12-1.2.7.42.jar`, 许可证为 MIT。[CurseForge](https://www.curseforge.com/minecraft/mc-mods/bedrockores) · [MC1.12 源码](https://github.com/MightyPirates/BedrockOres/tree/master-MC1.12) · [MC百科](https://www.mcmod.cn/class/975.html)
- Tiths 软依赖为 `after:bedrockores;`。[构建配置](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:bedrockores-275083:2602707")
```

### ForgeGradle 5 Access Transformer

在 `atSource` 中保留相同坐标, 变更依赖后运行 `collectDependencyAts`。该任务将 jar 的 manifest 声明的 `bedrockores_at.cfg` 合并到 `src/main/resources/META-INF/tiths_at.cfg`。这条规则将开发环境中的 `World.findingSpawnPoint`（SRG 名为 `field_72987_B`）设为 `public`。`WorldGeneratorBedrockOre.generateImpl()` 会读取该字段, `Retrogen.tickEnd()` 的补生成路径也会调用它, 因此即使客户端已进入主菜单, 缺少规则仍可能触发 `IllegalAccessError`。[构建配置](../../build.gradle)

## 使用外部 JSON 定义矿脉

`ProxyCommon.onPostInit()` 调用 `OreConfigManager.load()`。管理器先从类路径读取 `/assets/bedrockores/config/_index.json` 索引的内置定义, 再按字母数字顺序非递归扫描游戏目录下的 `config/bedrockores/*.json`。后加载的条目可以只覆盖先前定义中指定的字段。未被索引的资源和其他模组 jar 中任意打包的资源都不会被读取。[生命周期入口](https://github.com/MightyPirates/BedrockOres/blob/master-MC1.12/src/main/java/li/cil/bedrockores/common/ProxyCommon.java) · [配置加载器](https://github.com/MightyPirates/BedrockOres/blob/master-MC1.12/src/main/java/li/cil/bedrockores/common/config/OreConfigManager.java)

为 Tiths 矿石添加定义时, 在启动前安装或合并 `config/bedrockores/tiths.json`。如果由 Tiths 联动代码写入配置, 在 `Loader.isModLoaded("bedrockores")` 为真时于 `preInit` 或 `init` 写入。使用 `after:bedrockores;` 时, Tiths 的 `postInit` 会错过首次读取。修改定义后重启游戏。再次调用 `load()` 可能保留旧列表或缓存, 尚未确认受支持的热重载方式。

首次启动时, 如果配置目录为空, 模组会提取 `_example.json`, 可用作字段参考。内置的 `assets/bedrockores/config/tconstruct.json` 提供下界钴矿和阿迪特矿的示例。

- 用 `state.name` 指定矿石方块 ID, 有变体时补充 `state.properties`。
- 使用 `enabled`、`weight`、`width*`、`height*`、`count*` 和 `yield*` 控制矿脉。
- 使用维度和生物群系的 `whitelist` / `blacklist` 过滤条件, 选择器支持 `type`、`id` 或 `dictionary`。
- 用 `group` 和 `groupOrder` 对不同模组的同类矿石去重, 顺序值最小的条目优先。
- 用 `extractionCooldownScale` 调整采矿机对该矿石的开采速度。

## 检查定义与放置方块

- `Settings` 管理全局生成、采矿机和矿石所属模组域黑名单（`oreModBlacklist`）。单种矿石通过 JSON 定义。
- 使用 `CommandBedrockOres` 的子命令 `list`、`info`、`wrap`、`unwrap` 检查或调试基岩矿簇方块实体。
- Custom Ore Gen 等第三方世界生成工具可放置 `bedrockores:bedrock_ore`, 并通过方块实体 NBT 指定矿石状态和产量。字段以 `TileEntityBedrockOre` 的序列化为准。例如, `{amount:500, ore:{Name:"minecraft:coal_ore"}, id:"bedrockores:bedrock_ore"}` 表示产量为 500 的煤矿簇。

## 限制与验证范围

`OreConfigManager.INSTANCE` 提供 `getOres()`、`getOre(world, chunk, random)` 和 `load()`。此版本未提供有文档说明的 `registerOre()` API。注册内容时应避免反射或直接修改内部列表。此版本也不提供 CraftTweaker 或 GroovyScript 矿石注册、矿石列表 IMC 通道或现代数据包支持。

开发环境已验证编译、`World.findingSpawnPoint` 的 `public` 可见性、进入一次性集成服务端世界, 以及一次排队补生成并保存 `bedrockores.generated = true`。既有存档、长期游玩和独立服务端尚未测试。Tiths 矿石定义仍待实现和验证。
