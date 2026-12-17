# 亚特兰蒂斯 · 完整设计稿 v1（600+ 内容，待审核）

> 状态：待审核，尚未实现。
> 设计原则见文末「一、总体约定」。内容按十段组织，每段一张表。
> 总量目标 600+（ContentType 条目），均以 `atlantis-` 为内部名前缀。

## 一、总体约定

- **玩家（亚特兰蒂斯）建筑全部可建于水下**：绝大多数方块设 `placeableLiquid = true`（或 `floating = true`），能直接放在浅海/深海，无需排水或围堰；深海矿井、热泉机、鱼雷塔等设 `floating`。
- **塞普罗（原版）物品作为中后期合成原料**：通过「星际补给终端」消耗本地产物/电力兑换，产出速率受限，形成获取难度；不新增原版物品。典型中后期原料：钛 `titanium`、塑钢 `plastanium`、相位织物 `phase-fabric`、巨浪合金 `surge-alloy`、钍 `thorium`、孢子荚 `spore-pod`、爆炸混合物 `blast-compound`、硅 `silicon`、石墨 `graphite`、石墨烯 `graphene`、金属玻璃 `metaglass`、钢化玻璃?。
- **突弥尔（黄色，友方）与原版红方（Crux）几乎纯陆地**：其单位/建筑按原版陆地体系运行，不新增水下敌人；它们通过星际运输支援或从陆地进攻。
- **平衡**：参照原版数值区间；发电用 `powerProduction`（显示值 = ×60）。热泉机 300 电/s ≈ 原版 5 powerProduction，热泉点稀有；新钻头效率介于原版机械钻与激光钻之间；炮塔 DPS 与原版同尺寸同档位持平或略低。
- **科幻感命名**：采用「潮汐 / 深蓝 / 晶核 / 热泉 / 声呐 / 量子」等海洋-科幻词根。

## 二、新增资源（物品 / 液体）

### 2.1 物品（共 16）

| 编号 | 名称 | 内部名 | 等级 | 来源 | 用途 |
|---|---|---|---|---|---|
| I1 | 珊瑚 | `atlantis-coral` | 基础 | 低地地矿、崖壁墙矿、海底培养场 | 建材、早期方块、早期弹药 |
| I2 | 硫磺 | `atlantis-sulfur` | 基础 | 深海墙矿、深海地矿 | 火药、化工、鱼雷 |
| I3 | 海盐 | `atlantis-sea-salt` | 基础 | 盐田（浅海设施） | 化工、玻璃原料 |
| I4 | 海晶石 | `atlantis-crystal` | 中级 | 浅海/深海地矿（高品位）、晶化反应器 | 核心机、高级方块 |
| I5 | 海水素 | `atlantis-brine` | 中级 | 卤水蒸发厂 | 电解、化工 |
| I6 | 钛合金 | `atlantis-titanalloy` | 中级 | 合金熔炉（钛+珊瑚） | 中级方块、炮塔 |
| I7 | 晶质硅 | `atlantis-crystal-silicon` | 中级 | 硅晶炉（海盐+石英） | 电子、逻辑、高级建筑 |
| I8 | 深蓝聚合物 | `atlantis-deep-polymer` | 中级 | 聚合物釜（硫化氢+海盐） | 高级方块、单位 |
| I9 | 生物胶 | `atlantis-bio-gel` | 中级 | 生物胶提纯器（珊瑚+硫磺） | 医疗、修复、润滑 |
| I10 | 声呐晶片 | `atlantis-sonar-chip` | 高级 | 声呐阵列（海晶石+晶质硅） | 高级科技、侦察 |
| I11 | 热泉能芯 | `atlantis-vent-core` | 高级 | 热泉浓缩炉（热泉处，硫化氢+海晶石） | 高级建筑、核心机升级 |
| I12 | 深海装甲板 | `atlantis-abyssal-plate` | 高级 | 装甲压制机（钛合金+深蓝聚合物） | 防御建筑、重型单位 |
| I13 | 相位海晶 | `atlantis-phase-crystal` | 高级 | 相位晶化器（海晶石+声呐晶片+相织布） | 终局科技 |
| I14 | 反物质水滴 | `atlantis-antimatter-drop` | 终局 | 量子回旋加速器（热泉能芯+相位海晶+巨浪合金） | 终局武器/核心 |
| I15 | 星际补给箱 | `atlantis-supply-crate` | 特殊 | 星际补给终端输出（兑换塞普罗物品） | 后续合成原料 |
| I16 | 珊瑚粉 | `atlantis-coral-dust` | 基础 | 粉碎机（珊瑚） | 玻璃、聚合物、化工 |

### 2.2 液体 / 气体（共 8）

| 编号 | 名称 | 内部名 | 类型 | 来源 | 用途 |
|---|---|---|---|---|---|
| L1 | 硫化氢 | `atlantis-h2s` | 气体 | 硫化氢收集器（热泉旁，1/s） | 高级化工、燃料 |
| L2 | 卤水 | `atlantis-brine-liquid` | 液体 | 潮汐泵（深海） | 蒸发取海盐 |
| L3 | 重水 | `atlantis-heavy-water` | 液体 | 重水精馏塔（卤水+硫磺） | 高级发电、推进 |
| L4 | 冷媒液 | `atlantis-coolant` | 液体 | 冷媒合成器（海盐+海晶石） | 冷却核反应堆类设备 |
| L5 | 催化剂液 | `atlantis-catalyst` | 液体 | 催化剂炉（硫化氢+珊瑚粉） | 加速高级合成 |
| L6 | 酸液 | `atlantis-acid` | 液体 | 硫酸合成器（硫磺+海水） | 蚀刻电路、矿石处理 |
| L7 | 原油 | — | 原版 | 星际补给终端兑换 | 中后期原料 |
| L8 | 冷冻液 | `cryofluid` | 原版 | 星际补给终端兑换 | 中后期原料 |

## 三、地形与矿点（共 12）

| 编号 | 名称 | 内部名 | 原版参考 | 位置/说明 |
|---|---|---|---|---|
| T1 | 海底热泉 | `atlantis-hydrothermal-vent` | SteamVent | 深海海床，heat 属性，稀有，周围供能 |
| T2 | 珊瑚墙矿 | `atlantis-coral-wall` | OreBlock(wallOre) | 陆地高地、海陆交界崖壁 |
| T3 | 硫磺墙矿 | `atlantis-sulfur-wall` | OreBlock(wallOre) | 深海崖壁 |
| T4 | 海晶石地矿 | `atlantis-crystal-ore` | OreBlock | 浅海/深海海床 |
| T5 | 硫磺地矿 | `atlantis-sulfur-ore` | OreBlock | 低地、海床 |
| T6 | 珊瑚地矿 | `atlantis-coral-ore` | OreBlock | 低地、浅海海床 |
| T7 | 海藻田 | `atlantis-kelp` | Floor/Prop | 浅海，可生长、可采（生物胶原料） |
| T8 | 海床石英 | `atlantis-quartz-ore` | OreBlock | 浅海海床，硅晶炉原料 |
| T9 | 深海软泥 | `atlantis-abyssal-mud` | Floor | 深海，建筑可放置，减移动速度 |
| T10 | 珊瑚礁 | `atlantis-reef` | StaticWall | 浅海景观/阻挡 |
| T11 | 海水涌泉 | `atlantis-brine-spring` | SteamVent/Floor | 深海，潮汐泵加成 |
| T12 | 盐滩 | `atlantis-salt-flat` | Floor | 海陆交界，盐田加成 |

## 四、开采与热泉设施（共 24）

| 编号 | 名称 | 内部名 | 原版参考 | 特性 | 草案数值 |
|---|---|---|---|---|---|
| M1 | 珊瑚采集器 | `atlantis-coral-collector` | WallCrafter | 贴墙采珊瑚，无需电 | 速度≈原版崖壁破碎机 |
| M2 | 硫磺墙钻 | `atlantis-sulfur-wall-drill` | WallCrafter | 贴墙采硫磺，耗电 | 速度×1.4 |
| M3 | 海床钻机 | `atlantis-seabed-drill` | Drill | 采地矿，可放浅海 | 介于机械钻/激光钻 |
| M4 | 深海激光钻 | `atlantis-abyssal-drill` | Drill | floating，采深海矿 | 激光钻效率，耗电 1.5 |
| M5 | 海底矿脉泵 | `atlantis-ore-extractor` | Drill | 3×3，范围钻，耗冷却液 | 激光钻×1.3，需冷媒 |
| M6 | 热泉发电机 | `atlantis-vent-generator` | ThermalGenerator | 邻近热泉，floating | 300 电/s（powerProduction 5） |
| M7 | 硫化氢收集器 | `atlantis-h2s-collector` | GenericCrafter | 邻近热泉，耗电 | 1 单位/s 硫化氢 |
| M8 | 热泉聚能器 | `atlantis-vent-concentrator` | AttributeCrafter | 热泉处，耗电 | 加速热泉设备（+效率） |
| M9 | 潮汐泵 | `atlantis-tidal-pump` | Pump | floating，抽卤水 | 0.29/s（原版机械泵×1.5） |
| M10 | 深水抽取泵 | `atlantis-deep-pump` | Pump | 深海，抽重水 | 需电 |

## 五、物流（共 30）

| 编号 | 名称 | 内部名 | 原版参考 | 特性 |
|---|---|---|---|---|
| D1 | 海陆交换桥 | `atlantis-land-sea-bridge` | ItemBridge | 2×2 两端，长跨度，可跨崖壁 |
| D2 | 传送带桥 | `atlantis-conveyor-bridge` | ItemBridge | 跨深海/深沟 |
| D3 | 深海传送带 | `atlantis-deep-conveyor` | Conveyor | 可在液体上放置，速度 0.0405 |
| D4 | 晶质传送带 | `atlantis-crystal-conveyor` | Conveyor | 速度 0.0801（≈钛带） |
| D5 | 装甲传送带 | `atlantis-armored-conveyor` | ArmoredConveyor | 抗破坏 |
| D6 | 堆叠传送带 | `atlantis-stack-conveyor` | StackConveyor | 一次运多件 |
| D7 | 潮汐管道 | `atlantis-tide-conduit` | Conduit | 液体，可在水下放置 |
| D8 | 深蓝管道 | `atlantis-deep-conduit` | Conduit | 高速液体 |
| D9 | 装甲管道 | `atlantis-armored-conduit` | ArmoredConduit | 抗破坏 |
| D10 | 管道桥 | `atlantis-conduit-bridge` | LiquidBridge | 跨地形 |
| D11 | 岩浆/物品交叉器 | `atlantis-junction` 等 | Junction/BridgeConveyor | 复用原版 |
| D12 | 深海节点 | `atlantis-deep-node` | PowerNode | 大范围供电，floating |
| D13 | 海陆交换器 | `atlantis-sea-land-exchange` | ItemBridge | 陆海双向交换 |
| D14 | 星际补给终端 | `atlantis-supply-terminal` | GenericCrafter | 消耗本地产物/电，产出塞普罗原料 |
| D15 | 星际运输站 | `atlantis-starnet-hub` | GenericCrafter | 联动终端，多输入输出 |

## 六、工厂与合成链（共 40，叠配方核心）

合成结构示例：`atlantis-phase-crystal = 海晶石(主) + [声呐晶片(主) + 相织布(主+相织布厂+硅)] + 热泉能芯(主+热泉机+硫化氢)`。

| 编号 | 名称 | 内部名 | 原版参考 | 配方（输入 → 输出） |
|---|---|---|---|---|
| F1 | 硅晶炉 | `atlantis-silicon-kiln` | GenericCrafter | 海盐×2 + 石英×2 → 晶质硅×1 |
| F2 | 珊瑚粉碎机 | `atlantis-coral-crusher` | GenericCrafter | 珊瑚×2 → 珊瑚粉×1 |
| F3 | 硫酸合成器 | `atlantis-sulfuric-works` | GenericCrafter | 硫磺×2 + 卤水×0.25 → 酸液 |
| F4 | 卤水蒸发厂 | `atlantis-brine-evaporator` | GenericCrafter | 卤水 → 海盐 |
| F5 | 重水精馏塔 | `atlantis-heavy-water-still` | GenericCrafter | 卤水 + 硫磺 → 重水 |
| F6 | 冷媒合成器 | `atlantis-coolant-mixer` | GenericCrafter | 海盐 + 海晶石 → 冷媒液 |
| F7 | 催化剂炉 | `atlantis-catalyst-kiln` | GenericCrafter | 硫化氢 + 珊瑚粉 → 催化剂 |
| F8 | 聚合物釜 | `atlantis-polymer-vat` | GenericCrafter | 硫化氢 + 海盐 → 深蓝聚合物 |
| F9 | 生物胶提纯器 | `atlantis-bio-gel-refiner` | GenericCrafter | 珊瑚 + 硫磺 + 海水 → 生物胶 |
| F10 | 合金熔炉 | `atlantis-alloy-forge` | GenericCrafter | 钛 + 珊瑚粉 → 钛合金 |
| F11 | 声呐阵列 | `atlantis-sonar-array` | GenericCrafter | 海晶石 + 晶质硅 → 声呐晶片 |
| F12 | 热泉浓缩炉 | `atlantis-vent-refiner` | AttributeCrafter | 硫化氢 + 海晶石 → 热泉能芯（需热泉） |
| F13 | 装甲压制机 | `atlantis-armor-press` | GenericCrafter | 钛合金 + 深蓝聚合物 → 深海装甲板 |
| F14 | 相位晶化器 | `atlantis-phase-crystallizer` | GenericCrafter | 海晶石 + 声呐晶片 + 相位织物 → 相位海晶 |
| F15 | 量子回旋加速器 | `atlantis-quantum-cyclotron` | GenericCrafter | 热泉能芯 + 相位海晶 + 巨浪合金 → 反物质水滴 |
| F16 | 晶化反应器 | `atlantis-crystal-reactor` | GenericCrafter | 海晶石×3 + 催化剂 → 海晶石×2（增产） |
| F17 | 星际补给终端 | `atlantis-supply-terminal` | GenericCrafter | 本地资源/电 → 塞普罗原料（钛/硅/塑钢/相织布/巨浪/钍/爆炸混合物/孢荚） |
| F18 | 星际运输站 | `atlantis-starnet-hub` | GenericCrafter | 连接多个终端，提高补给吞吐 |
| F19 | 海水电解器 | `atlantis-seawater-electrolyzer` | GenericCrafter | 卤水 → 重水 + 硫化氢 |
