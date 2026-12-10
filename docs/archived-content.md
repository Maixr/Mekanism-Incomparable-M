# 归档内容 / Archived content

本文件记录**只有名字、任何地方都没有真实贴图**的内容。它们**没有**注册进模组，
因此不会出现在游戏里；保留在此是为了不丢失命名与设计线索。

This file lists content that **has names but no real texture anywhere**. They are **not**
registered in the mod and do not appear in game; they are kept here so the naming and
design intent are not lost.

判定依据 / How this was decided (2026-12-10):

- 本仓库 `src/main/resources/assets/mekanism_incomparable/textures/**` 无对应 PNG
- 前置模组 `mekanism_utilities` (mekut) 1.4.10 的 141 物品 / 59 方块清单中无对应 id
- 兄弟模组 `astral_mekanism`（作者另一仓库）的资源中也无对应 PNG

---

## 1. 8 个控制矩阵 / Control matrices

| id | 日文 | 中文 |
|---|---|---|
| `absolute_control_matrix` | 絶対制御マトリックス | 绝对控制矩阵 |
| `supreme_control_matrix` | 至高制御マトリックス | 至尊控制矩阵 |
| `cosmic_control_matrix` | 宇宙制御マトリックス | 宇宙控制矩阵 |
| `infinite_control_matrix` | 無限制御マトリックス | 无限控制矩阵 |
| `overclocked_control_matrix` | 超速制御マトリックス | 超频控制矩阵 |
| `quantum_control_matrix` | 量子制御マトリックス | 量子控制矩阵 |
| `dense_control_matrix` | 高密制御マトリックス | 致密控制矩阵 |
| `multiversal_control_matrix` | 多元制御マトリックス | 多元控制矩阵 |

> 现有 13 个控制矩阵（basic…comet）已有贴图、模型、战利品表与配方（`ControlMatrixRecipes`）。
> 若要恢复这 8 个，需要：`textures/block/control_matrix/<tier>.png` + 在 `MekInBlocks` 注册 +
> 在 `MekInBlockModelProvider` / `MekInBlockLootProvider` 增加条目 + 在 `ControlMatrixRecipes` 补配方。

## 2. 3 种合金 / Alloys

| id | 日文 | 中文 |
|---|---|---|
| `exorefractive_prismatic_alloy` | 超次彩光合金 | 外折射棱彩合金 |
| `trajectory_alloy` | 軌跡合金 | 轨迹合金 |
| `resonance_alloy` | 共鳴合金 | 共鸣合金 |

> 需要 `textures/item/alloy/{exorefractive_prismatic,trajectory,resonance}.png`。

## 3. 3 种控制电路 / Control circuits

| id | 日文 | 中文 |
|---|---|---|
| `analysis_control_circuit` | 分析制御回路 | 分析控制电路 |
| `memory_control_circuit` | 記憶制御回路 | 记忆控制电路 |
| `relativity_control_circuit` | 相対制御回路 | 相对论控制电路 |

> 需要 `textures/item/control_circuit/{analysis,memory,relativity}.png`。

---

## 另外：属于其它模组、**不应**在 mekin 重复注册的内容

| 内容 | 归属 | 证据 |
|---|---|---|
| `raw_overload` / `overload_clump` / `overload_crystal` / `overload_shard` | 前置模组 **mekut** | mekut jar 内已有同名物品与模型 |
| `astral_glowstone_ingot` / `photon_processor` / `printed_photon_processor` / `coodinate_alloy` / `timespace_control_circuit` | 兄弟模组 **astral_mekanism** | 其仓库 `src/main/resources/assets/astral_mekanism/**` 有同名贴图与配方 |

## 恢复步骤 / How to restore an archived entry

1. 画 16×16 PNG 放到上表指定的路径；
2. 在 `MekInItems` / `MekInBlocks` 里按现有写法注册（`ITEMS.register(...)` 或 `BLOCKS.register(...)`）；
3. 在 `MekInBlockModelProvider` / `MekInItemModelProvider` / `MekInBlockLootProvider` 增加条目（它们都是手写清单）；
4. 在 `recipe/building/` 的对应类里补配方；
5. `gradlew runData` → `gradlew build`。
