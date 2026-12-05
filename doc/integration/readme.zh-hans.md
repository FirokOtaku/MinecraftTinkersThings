# 可选模组联动开发指南

[English](readme.en-us.md)

本目录面向 Tinkers' Things（Tiths）联动开发。各篇指南说明如何选择扩展方式、配置开发环境, 以及何时打包资源或安装配置。项目目标环境为 Minecraft **1.12.2**、Forge **14.23.5.2860**、Java **8** 和 ForgeGradle **5**, 使用 **stable 39-1.12** 映射。[Gradle 依赖](../../build.gradle) · [项目版本](../../gradle.properties)

## 联动目录

| 模组 | 模组 ID | 开发指南 | CurseMaven 开发依赖 | 当前阶段 |
| --- | --- | --- | --- | --- |
| Ore Reeds | `ore_reeds` | [简体中文](ore-reeds.zh-hans.md) / [English](ore-reeds.en-us.md) | Ore Reeds 1.1.1 | 调研完成 + 已添加开发依赖；联动尚未实现 |
| Bedrock Ores | `bedrockores` | [简体中文](bedrock-ores.zh-hans.md) / [English](bedrock-ores.en-us.md) | Bedrock Ores 1.2.7.42 | 调研完成 + 已添加开发依赖；联动尚未实现 |
| Oreberries | `oreberries` | [简体中文](oreberries.zh-hans.md) / [English](oreberries.en-us.md) | Oreberries 0.5.0 | 调研完成 + 已添加开发依赖；联动尚未实现 |
| Colored Lux | `lux` | [简体中文](colored-lux.zh-hans.md) / [English](colored-lux.en-us.md) | Colored Lux 12.6.38 + HammerLib 12.2.66 | 调研完成 + 已添加开发依赖；联动尚未实现 |
| Avaritia | `avaritia` | [简体中文](avaritia.zh-hans.md) / [English](avaritia.en-us.md) | Avaritia 3.3.0.37 + CodeChickenLib 3.2.3.358 | 调研完成 + 已添加开发依赖；联动尚未实现 |

## 开发依赖与加载时机

- 使用 `implementation fg.deobf(...)` 声明发布版 jar。目录中的模组对 Tiths 而言均为运行时可选依赖, 安装后仍需满足各模组自身的前置要求。将可选模组的类引用隔离在仅当相关模组存在时才加载的联动代码中, 避免在独立服务端加载客户端 API。[Gradle 依赖](../../build.gradle) · [Tiths `@Mod` 元数据](../../src/main/java/firok/tiths/TinkersThings.java)
- Forge 在所有模组的 `preInit` 完成后才进入 `init`, 所有 `init` 完成后才进入 `postInit`。同一阶段内, `after:<modid>` 只控制相对顺序, 不会复制文件、改变文件发现方式或触发重载。[Forge `@Mod`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/Mod.java) · [`Loader`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/Loader.java) · [`FMLModContainer`](https://github.com/MinecraftForge/MinecraftForge/blob/1.12.x/src/main/java/net/minecraftforge/fml/common/FMLModContainer.java)
- 将静态资源打包到目标加载器实际扫描的路径。模组 jar 在 `preInit` 之前就已可用, 但类路径查找、资源管理器查找和直接扫描模组源读取的内容不同。外部配置应在目标模组首次读取前安装或合并。各指南会说明可以使用的重载方式。

## 生命周期标签

- **尚未调研**：已确定目标, 仍需调查对应版本的扩展机制。
- **调研完成**：指南涵盖所选版本的扩展机制和限制。
- **已添加开发依赖**：构建已声明依赖。解析、编译和运行时验证范围见各篇指南。
- **联动已实现**：Tiths 提供实际的跨模组内容或行为, 具体范围和验证情况另行记录。

[项目联动工作流](../../.cursor/skills/research-mod-integration/SKILL.md)
