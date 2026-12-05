# Colored Lux（彩色照明）联动指南

[English](colored-lux.en-us.md) · [联动目录](readme.zh-hans.md)

使用客户端 JSON 为已注册的方块或实体配置彩色光源。需要分发一组光照效果时, 打包为 LuxPack。需要根据游戏状态计算效果时, 使用 Java 处理器。游戏机制所需的亮度仍通过原版方块属性设置, 以便服务端和未安装 Lux 的客户端正常使用。

## 目标版本与开发配置

- **Colored Lux 12.6.38**（`lux`）适用于 Minecraft 1.12.2, 由 Zeith / DragonForge 基于 Albedo 重制。源码使用 MIT 许可证, 分发模组本体时应遵循 CurseForge 的分发条款。[CurseForge](https://www.curseforge.com/minecraft/mc-mods/colored-lux) · [源码分支](https://github.com/dragon-forge/ColoredLux/tree/1.12.2) · [MC百科](https://www.mcmod.cn/class/2902.html)
- Lux 12.6.38 的 `org.zeith.lux.ColoredLux` 声明需要 **HammerLib 12.2.66 或更高版本**（`hammercore`）。Tiths 使用 [HammerLib 12.2.66, 文件 8428179](https://www.curseforge.com/minecraft/mc-mods/hammer-lib/files/8428179)。
- **Tiths 软依赖**为 `after:lux@[1.12.2,);` 和 `after:hammercore@[12.2.66,);`。[构建配置](../../build.gradle)

```groovy
implementation fg.deobf("curse.maven:hammer-lib-247401:8428179")
implementation fg.deobf("curse.maven:colored-lux-347912:8428208")
```

在 `atSource` 中保留两个坐标, 让 `collectDependencyAts` 为 FG5 开发环境收集 `hc_at.cfg` 和 `lux_at.cfg`。更换任一依赖后运行该任务。如果同一个开发实例也安装了 Avaritia, 还需启用其[启动兼容配置](avaritia.zh-hans.md#forgegradle-5-启动兼容)中的旧版映射属性及 Access Transformer。

## 使用 JSON 为现有方块和实体配置光源

将 `lights-block.json` 和 `lights-entity.json` 放在客户端游戏目录下的 `config/lux/` 中。Lux 读取这些磁盘文件, Tiths jar 中的资源不在扫描范围内。客户端 `preInit` 设置路径, 缺少文件时会生成包含格式示例链接的占位文件。以方块或实体的注册 ID 为键, 用光源对象或数组设置颜色、半径、表达式和状态过滤条件。[JSON 加载器](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/client/json/JsonBlockLights.java) · [格式示例](https://gist.github.com/Zeitheron/af88ef85b495532f309f5dd9986760cb)

客户端 `postInit` 调用 `LuxManager.reload()` 加载光源定义。启动前安装文件, 或在 Tiths 客户端 `preInit` 或 `init` 阶段写入, 以赶上首次读取。使用 `after:lux` 时, 在 Tiths `postInit` 写入需要再执行 `/lux reload`。也可用该命令将修改应用到已打开的客户端。[客户端生命周期](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/proxy/ClientProxy.java) · [重载命令](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/client/commands/CommandLux.java)

## 使用 LuxPack 分发一组光照效果

将文件夹或 ZIP 安装到游戏目录的 `luxpacks/` 下, 并在客户端的 LuxPack 界面中启用。在启动前将选择配置写入 `config/lux/luxpacks.json`, 使其在首次扫描时生效。`ClientProxy.preInit()` 初始化选择配置, 并通过 `LuxPackRepository` 读取光照包。客户端 `postInit` 重载和 `/lux reload` 都会应用已启用的包。扫描路径限定为 `luxpacks/`, 打包进 Tiths 或放入 `resourcepacks/` 的文件不会被发现。[光照包仓库实现](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/luxpack/LuxPackRepository.java) · [示例光照包](https://github.com/dragon-forge/LuxPacks)

`org.zeith.lux.luxpack` 下提供 `LuxPackMeta`、`ILuxPackAPI`、`LuxPackAPIv1`、`LuxPackAPIv2` 及辅助类 `JSWorld` / `JSBlockPos`。光照包和雾效钩子见 `CreateLuxPackEvent`、`ReloadLuxManagerEvent` 和 `CalculateFogIntensityEvent`。

## 使用 Java 注册或收集光源

- **注册处理器**。在客户端联动代码中调用 `LuxManager.registerBlockLight(Block, ILightBlockHandler)` 或 `registerEntityLight(EntityEntry, ILightEntityHandler)`。用 `event.add(ColoredLight)` 或 `ColoredLight.Builder` 提供光源。`LuxManager.reload()` 会清空映射、加载 JSON、扫描 `IGlowingBlock` 实现, 然后发布 `ReloadLuxManagerEvent`。在该事件中注册, 以覆盖首次加载和后续重载。[LuxManager](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/api/LuxManager.java)
- **HammerLib 接口**。方块实现 `com.zeitheron.hammercore.api.lighting.impl.IGlowingBlock` 后, 可在 `LuxManager.reload()` 中被发现。方块实体和实体实现 `IGlowingEntity` 后, 通过 `produceColoredLight(...)` 提供光源。隔离这些可选接口引用以兼容未安装 HammerLib 的环境, 并用 `Loader.isModLoaded("lux")` 保护 Lux 专用的客户端代码。
- **临时光源**。投射物或手持物品等无需永久注册的效果, 可订阅客户端 `GatherLightsEvent`。[GatherLightsEvent](https://github.com/dragon-forge/ColoredLux/blob/1.12.2/src/main/java/org/zeith/lux/api/event/GatherLightsEvent.java)

## 限制与验证范围

Lux 提供客户端光照。光源注册通过 JSON、LuxPack 或 Java 实现。此版本没有对应的 CraftTweaker 接口或现代数据包发现机制。

开发环境已验证依赖解析、编译, 以及加载 HammerLib 和 Lux 后进入客户端主菜单。扩展时序依据源码及发布产物。Tiths 光照效果和 Lux 重载行为尚未测试。
