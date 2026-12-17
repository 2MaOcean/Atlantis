# 亚特兰蒂斯 · 海相关设计草案（待审核）

> 状态：**待审核，尚未实现**。数值与命名均可调整。
> 参考：`docs/world.md`、`docs/mechanics.md` 以及手绘地形剖面草图。
> 所有内容统一以 `atlantis-` 为内部名前缀，避免与原版和其它模组冲突。

## A. 资源（物品 / 液体）

| 编号 | 名称 | 内部名 | 类型 | 来源 | 用途 |
|---|---|---|---|---|---|
| A1 | 珊瑚 | `atlantis-coral` | 物品 | 低地地矿、陆地/海陆交界崖壁墙矿 | 基础建材、早期方块与弹药 |
| A2 | 海晶石 | `atlantis-sea-crystal` | 物品 | 浅海海床地矿、深海地矿 | 中高级方块、核心机、炮塔弹药 |
| A3 | 硫磺 | `atlantis-sulfur` | 物品 | 深海崖壁墙矿、深海地矿 | 火药、化工、鱼雷弹药 |
| A4 | 硫化氢 | `atlantis-hydrogen-sulfide` | 气体液体（`gas=true`） | 硫化氢收集器（仅热泉旁） | 高级化工/燃料，1/s 的低产高级资源 |
| — | 水、沙、煤等 | — | 原版 | 直接沿用 | 不新增 |

## B. 地形与矿点

| 编号 | 名称 | 内部名 | 原版参考 | 位置 | 说明 |
|---|---|---|---|---|---|
| B1 | 海底热泉 | `atlantis-vent` | `SteamVent` | 深海海床 | 带 heat 属性，周围一定格数内供发电机/收集器取能 |
| B2 | 珊瑚墙矿 | `atlantis-coral-wall` | `OreBlock`（`wallOre=true`） | 陆地高地、海陆交界崖壁 | 贴墙矿机开采 |
| B3 | 硫磺墙矿 | `atlantis-sulfur-wall` | `OreBlock`（`wallOre=true`） | 深海崖壁 | 贴墙矿机开采 |
| B4 | 海床地矿 | `atlantis-seabed-ore` | `OreBlock` | 低地、浅海海床、深海海床 | 产出海晶石/珊瑚 |
| B5 | 浅海/深海水体 | — | 原版 `water` / `deep-water` | 海域 | 不新增，直接使用 |

## C. 开采与热泉设施

| 编号 | 名称 | 内部名 | 原版参考 | 特性 | 草案数值 |
|---|---|---|---|---|---|
| C1 | 墙矿开采机 | `atlantis-wall-drill` | `WallCrafter` | 贴崖壁采墙矿，贴墙安装 | 类似原版崖壁破碎机，可采珊瑚/硫磺 |
| C2 | 海底矿机 | `atlantis-seabed-drill` | `Drill` / `BurstDrill` | 能放在浅水，深海版需 `floating` | 采海床地矿，耗电 |
| C3 | 热泉发电机 | `atlantis-vent-generator` | `ThermalGenerator`（heat 属性） | 必须邻近海底热泉；浮于深海 | **300 电/s**（对应 `powerProduction = 5f`，原版显示 ×60） |
| C4 | 硫化氢收集器 | `atlantis-h2s-collector` | `GenericCrafter` / `AttributeCrafter` | 邻近热泉，耗电，产气泡液体 | **硫化氢 1 单位/s** |

## D. 物流

| 编号 | 名称 | 内部名 | 原版参考 | 特性 | 用途 |
|---|---|---|---|---|---|
| D1 | 海陆交换桥 | `atlantis-land-sea-bridge` | `ItemBridge` 子类 | 两端 2×2，长跨度，可跨越崖壁/高差 | 陆地和海域之间的物资交换 |
| D2 | 传送带桥 | `atlantis-conveyor-bridge` | `ItemBridge` / 单向桥 | 小跨度、低成本，可跨深海/深沟 | 深海区域的物品输送 |
| D3 | 水下管道 | `atlantis-underwater-conduit` | `Conduit` 子类 | 能在液体上放置（`placeableLiquid`） | 海底液体输送（水/硫化氢） |
| D4 | 潮汐泵 | `atlantis-tidal-pump` | `Pump` 子类 | 浮于浅海/深海 | 抽取海水，供水/冷却 |

## E. 核心与武装（P1，核心机优先）

| 编号 | 名称 | 内部名 | 原版参考 | 说明 |
|---|---|---|---|---|
| E1 | 水系核心机 | `atlantis-tide-core` | `CoreBlock` 子类 | 玩家阵营核心；存物品+液体；浅蓝配色；反攻科技目标 |
| E2 | 反叛军核心机 | `atlantis-rebel-core` | `CoreBlock` | 深蓝，敌方阵营核心 |
| E3 | 孢巢核心 | `atlantis-spore-core` | `CoreBlock` | 紫色，敌方孢子势力核心 |
| E4 | 潮汐炮塔 | `atlantis-tide-turret` | `ItemTurret` | 使用珊瑚/海晶石弹药，水属性攻击 |
| E5 | 深海鱼雷发射器 | `atlantis-torpedo-turret` | `ItemTurret`（对地/对舰、不对空） | 浮于深海，发射鱼雷 |
| E6 | 潮汐墙 | `atlantis-tidal-wall` | `Wall` | 海晶石造价，高血量 |
| E7 | 原住民水上/两栖单位 | 待定 | `UnitType`（naval/hover） | 潜潮者系列，玩家海军线 |
| E8 | 孢子浮游单位 | 待定 | `UnitType`（fly/hover） | 紫色敌方孢子单位 |

## F. 战役与剧情（后续）

| 编号 | 名称 | 说明 |
|---|---|---|
| F1 | 浅海矿场 | 教学关：采海床矿、架传送带桥 |
| F2 | 热泉争夺 | 建设热泉发电机与硫化氢收集器 |
| F3 | 深海通道 | 深海桥、鱼雷、深海设施 |
| F4 | 反攻港口（终章） | 水系核心机反攻，对抗孢子/反叛军/红方 |
| F5 | 突弥尔星际运输站 | 友方支援设施，可作剧情设施（后续） |

## 推荐先做的 P0 清单

1. 资源：珊瑚、海晶石、硫磺、硫化氢（A1–A4）
2. 地形/矿点：海底热泉、墙矿、海床矿（B1–B4）
3. 设施：墙矿开采机、海底矿机、热泉发电机、硫化氢收集器（C1–C4）
4. 物流：海陆交换桥、传送带桥（D1、D2）
5. 核心：水系核心机（E1）

## 需你确认的问题

1. 硫化氢做成**气体液体**（需要管道），还是做成普通物品？
2. 三种新物品（珊瑚/海晶石/硫磺）是否都保留？
3. 方块/内容内部名统一加 `atlantis-` 前缀，是否可以？
4. 水系核心机的尺寸/容量（草案：4×4，可存物品和液体）是否按此做？
5. 先按 P0 清单实现，还是只选其中几项？
