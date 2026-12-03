# Mekanism: Incomparable · 通用机械·无双

**THE CRAZIEST ADDITION TO THE MEKANISM · 通用机械史上最疯狂的附属**

[中文](#中文) · [English](#english)

---

## 中文

### 简介

我们知道这很疯狂，无论是数值还是机制，但或许这符合我的想象，emmm，通用机械·无双，就是如此。

### 特性

- 大量新增合金、电路板、机器
- 最为极端的矿物翻倍
- 最为复杂的产线处理
- 最为疯狂的发配需求
- 放心，我们也很关心平衡性
- 至少 100h 的游玩流程

内容规模：**58 台机器**（基础 8 / 分级 24 / 第七代 24 / 联动 2）、**21 种方块**、**137 种物品**、**24 种化学物质**、**1 种流体**、**7 种配方类型**（`aet` `chemical_extraction` `refining` `leaching` `lightning_fabrication` `meteor_collector` `teps`）。

### 环境要求

| 项目 | 版本 |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.248（任意 21.1.x） |
| Java | 21 |

### 依赖

**必需**（缺任意一个都无法启动）：

| 模组 | 版本 |
|---|---|
| Mekanism | 10.7.19+ |
| Mekanism Generators | 10.7.19+ |
| Mekanism: Utilities（mekut） | 1.4.10+ |
| MekAddonLib（mek_addon_lib） | 1.0.13+ |
| Mekanism Extras | 1.4.2+ |

**可选**：

| 模组 | 说明 |
|---|---|
| MoreMachine（mekmm） 1.4+ | 提供 Recycler 机器与 MoreMachineUtils mixin；缺失时会自动跳过 |
| Evolved Mekanism 1.3+ | APT / 工厂等级相关 |
| JEI 19+ | 配方查看器（仅客户端） |

### 安装

1. 安装上表列出的 **必需** 依赖；
2. 把本模组的 jar 放进 `mods/`；
3. 启动游戏。

### 从源码构建

```bash
# 需要 JDK 21
./gradlew build
# 产物：build/libs/mekanism_incomparable-<版本>.jar
```

> **离线构建说明**：本工程使用 `_maven/` 作为本地 maven 镜像（不入库）。当 `maven.neoforged.net` 不可达时，`settings.gradle` 与 `build.gradle` 会自动优先使用该镜像并摘除被墙仓库；没有 `_maven/` 的机器会正常走官方仓库。

### 数据生成

```bash
./gradlew runData
```

输出目录为 `src/generated/resources`（语言文件、方块状态、模型、配方、战利品表、标签）。

> 运行 `runData` 需要 ModDevGradle 的运行期依赖 `net.neoforged:DevLaunch:1.0.2`。若本机无法访问 `maven.neoforged.net`，需手动把该 jar 放入 `_maven/net/neoforged/DevLaunch/1.0.2/`。

### 许可与来源

- 本项目以 **MIT** 许可发布，完整许可文本见 [LICENSE](LICENSE)。
- 本仓库是 [Takenokoshi/Mekanism-Incomparable](https://github.com/Takenokoshi/Mekanism-Incomparable) 的 **fork**，原始作者与设计归属原作者。

---

## English

### About

We know it is crazy — in numbers and in mechanics. But maybe that is exactly what it should be. Well… Mekanism: Incomparable is simply like that.

### Features

- A huge amount of new alloys, circuit boards and machines
- The most extreme ore multiplication
- The most complex production chains
- The wildest crafting requirements
- Don't worry — we care about balance, too
- At least 100 hours of gameplay

Scale of the mod: **58 machines** (8 base / 24 tiered / 24 Generation VII / 2 integrations), **21 blocks**, **137 items**, **24 chemicals**, **1 fluid** and **7 recipe types** (`aet`, `chemical_extraction`, `refining`, `leaching`, `lightning_fabrication`, `meteor_collector`, `teps`).

### Requirements

| Item | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.248 (any 21.1.x) |
| Java | 21 |

### Dependencies

**Required** — the mod will refuse to load without any of them:

| Mod | Version |
|---|---|
| Mekanism | 10.7.19+ |
| Mekanism Generators | 10.7.19+ |
| Mekanism: Utilities (mekut) | 1.4.10+ |
| MekAddonLib (mek_addon_lib) | 1.0.13+ |
| Mekanism Extras | 1.4.2+ |

**Optional**:

| Mod | Notes |
|---|---|
| MoreMachine (mekmm) 1.4+ | Adds the Recycler machines and the MoreMachineUtils mixin; skipped automatically when absent |
| Evolved Mekanism 1.3+ | APT / factory tier support |
| JEI 19+ | Recipe viewer (client side only) |

### Installation

1. Install every **Required** dependency listed above.
2. Drop the mod jar into `mods/`.
3. Launch the game.

### Building from source

```bash
# JDK 21 is required
./gradlew build
# Output: build/libs/mekanism_incomparable-<version>.jar
```

> **Offline builds**: this checkout uses `_maven/` as a local Maven mirror (not committed). When `maven.neoforged.net` is unreachable, `settings.gradle` and `build.gradle` prefer that mirror and strip the blocked repository; machines without `_maven/` resolve from the official repositories as usual.

### Data generation

```bash
./gradlew runData
```

Output goes to `src/generated/resources` (language files, blockstates, models, recipes, loot tables, tags).

> `runData` needs the ModDevGradle runtime dependency `net.neoforged:DevLaunch:1.0.2`. On a machine without access to `maven.neoforged.net`, place that jar into `_maven/net/neoforged/DevLaunch/1.0.2/` manually.

### License & Origin

- Released under the **MIT** license — see [LICENSE](LICENSE) for the full text.
- This repository is a **fork** of [Takenokoshi/Mekanism-Incomparable](https://github.com/Takenokoshi/Mekanism-Incomparable); original authorship and design belong to the upstream author.

---

### 开发备注 / Development notes

- 机器注册框架：MekAddonLib 的 `MachineDeferredRegister`（`registerSimple` / `registerGuiSized`）。
- 机器实现分三类：`blockentity/machine`（基础）、`blockentity/tiered`（强化/强力/首要/顶级）、`blockentity/gen7`（新生代）。
- 配方统一走 `recipe/`（类型 + 序列化器 + 缓存 + 数据生成），JEI 归类在 `recipe_viewer/jei`。
- 手写的资源放在 `src/main/resources`，数据生成产物放在 `src/generated/resources`；`runData` 会重写后者。
