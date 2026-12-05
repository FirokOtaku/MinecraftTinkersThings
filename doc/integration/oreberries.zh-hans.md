# Oreberries（矿莓）联动指南

[English](oreberries.en-us.md) · [联动目录](readme.zh-hans.md)

在启动前将条目合并到 `config/oreberries.json`, 即可定义新的矿莓种类。使用匹配的矿物词典名称和冶炼产物, 将矿莓接入 Tiths 与匠魂的现有配方。

## 目标版本与开发配置

- 模组 ID 为 `oreberries`。本指南适用于 josephcsible 的 `oreberries-1.12.x-0.5.0.jar`, 支持 Minecraft 1.12–1.12.2, 许可证为 GPL v2+。[CurseForge](https://www.curseforge.com/minecraft/mc-mods/oreberries) · [1.12.1 源码分支](https://github.com/josephcsible/Oreberries/tree/1.12.1) · [MC百科](https://www.mcmod.cn/class/3290.html)
- Tiths 软依赖为 `after:oreberries;`。发布版 jar 无需收集 Access Transformer。Oreberries 可以在未安装匠魂（TiC）的环境中运行。[构建配置](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:oreberries-275408:2578045")
```

## 在启动前定义矿莓

`CommonProxy.preInit()` 从游戏目录读取 `config/oreberries.json`, 构造用于后续注册的定义。它不会扫描其他模组 jar 内的资源。使用 `after:oreberries;` 时, Tiths 的 `preInit` 晚于 Oreberries, 因此应在启动前安装或合并该文件。定义变更后需要重启, `postInit` 和 Forge 配置同步都不会重建定义。无效的 JSON 可能导致启动失败, 分发前应校验合并后的文件。[生命周期入口](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/proxy/CommonProxy.java) · [JSON 格式](https://github.com/josephcsible/Oreberries/wiki/oreberries.json)

添加 Tiths 定义时应保留现有条目。首次运行生成的默认条目包括铁、金、铜、锡、铝和经验矿莓。可按下表调整定义。[默认条目](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/OreberriesJson.java) · [条目解析](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/OreberryConfig.java)

| 字段 | 用途 |
| --- | --- |
| `bushName` / `berryName` | 显示名称 |
| `color` / `tooltip` | 十六进制着色值（`#RRGGBB`）和可选的物品提示 |
| `oredictNames` | 矿莓的矿物词典名称 |
| `smeltingResult` | `null`、物品 ID、矿物词典名称或嵌套的金属粒定义 |
| `special` | 设为 `"essence"` 可使用经验矿莓及其纹理 |
| `growsInLight` | 放置与生长的光照要求 |
| `tradeable` | 是否可用于匠魂村民交易 |
| `rarity` / `density` / 高度设置 / `sizeChance` | 世界生成 |
| `replaceBlocks` | 世界生成时可替换的方块 |
| `dimensions` / `biomes` 及其白名单标志 | 维度与生物群系过滤条件 |
| `minDrops` / `maxDrops` | 收获掉落数量 |

## 接入配方与交易

- 如果目标 Tiths 或匠魂配方使用 `nuggetXxx` 这类矿物词典名称, 在 `oredictNames` 中使用相同名称。`smeltingResult` 可以指向 Tiths 金属粒或锭。Oreberries 根据 JSON 注册对应的矿物词典条目和熔炉配方。
- 安装匠魂时, `VillagerTinkerTrades` 会为符合条件的矿莓提供交易。Forge 配置文件 `config/oreberries.cfg` 管理全局生长概率、骨粉和匠魂村民开关。新增矿莓类型时请编辑 `oreberries.json`。[全局配置源码](https://github.com/josephcsible/Oreberries/blob/1.12.1/src/main/java/josephcsible/oreberries/config/GeneralConfig.java)
- 如果希望通过合成或交易获得矿莓丛, 可用 `rarity: 0` 关闭该种类的世界生成。

## 限制与验证范围

此版本没有公开的运行时 `registerBerry()` API、匠魂材料注册 API、IMC 注册通道、CraftTweaker 矿莓类型注册或现代数据包支持。CraftTweaker 可在物品和配方注册后调整它们。

定义读取与注册时序依据源码和发布产物。Tiths 矿莓定义与配方仍待实现及运行时验证。
