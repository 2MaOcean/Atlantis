# 04 · 物流与电力建筑（96 项）

> 状态：设计稿，未实现。全部为亚特兰蒂斯玩家建筑。
> 默认属性：`placeableLiquid = true`（可建在浅海/深海）；深海专用标「浮空」= `floating = true`。
> 塔（Node）类同时服务物流电力网络；数值对照原版同级方块（传送带速度 0.08、钛带 0.0801、塑钢带堆叠、供电 1–5 等）。

## A. 物品传送（20）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 / 数值 |
|---|---|---|---|---|---|
| L01 | 珊瑚传送带 | `atlantis-coral-conveyor` | Conveyor | T0 | 0.035 速，珊瑚/海沙制成，水中可放 |
| L02 | 海晶传送带 | `atlantis-crystal-conveyor` | Conveyor | T1 | 0.0801 速（≈钛带） |
| L03 | 潮汐传送带 | `atlantis-tide-conveyor` | Conveyor | T2 | 0.0801 速 + 在水中不减速 |
| L04 | 深海传送带 | `atlantis-deep-conveyor` | Conveyor | T2 | 0.060 速，防水压，可放深海 |
| L05 | 装甲传送带 | `atlantis-armored-conveyor` | ArmoredConveyor | T3 | 抗爆破，0.0801 |
| L06 | 堆叠传送带 | `atlantis-stack-conveyor` | StackConveyor | T3 | 一次多件，0.06 |
| L07 | 相敏传送带 | `atlantis-phase-conveyor` | Conveyor | T4 | 0.12 速，耗电，相位化运输 |
| L08 | 传送带桥 | `atlantis-conveyor-bridge` | ItemBridge | T1 | 跨深海/深沟，4 格跨度，2×1 |
| L09 | 海陆交换桥 | `atlantis-land-sea-bridge` | ItemBridge | T2 | 2×2 两端，12 格跨度，可跨崖壁/高差 |
| L10 | 深蓝交换桥 | `atlantis-deep-bridge` | ItemBridge | T3 | 16 格跨度，耗电 |
| L11 | 相位交换桥 | `atlantis-phase-bridge` | ItemBridge | T4 | 22 格跨度，耗电，抗干扰 |
| L12 | 物品路由器 | `atlantis-router` | Router | T0 | 1 进 3 出 |
| L13 | 分配器 | `atlantis-distributor` | Distributor | T1 | 1 进 4 出 |
| L14 | 溢流门 | `atlantis-overflow-gate` | OverflowGate | T0 | — |
| L15 | 反向溢流门 | `atlantis-underflow-gate` | OverflowGate | T1 | — |
| L16 | 分类器 | `atlantis-sorter` | Sorter | T1 | 可按物品分类 |
| L17 | 反向分类器 | `atlantis-inverted-sorter` | Sorter | T1 | — |
| L18 | 交叉器 | `atlantis-junction` | Junction | T0 | — |
| L19 | 桥接传送带 | `atlantis-bridge-conveyor` | BufferedItemBridge | T1 | 短跨桥 |
| L20 | 质量驱动器（投送器） | `atlantis-mass-driver` | MassDriver | T4 | 星际物资投送，耗电 |

## B. 液体传送（14）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| L21 | 潮汐管道 | `atlantis-tide-conduit` | Conduit | T1 | 14.6 单位/s，水下可放 |
| L22 | 海晶管道 | `atlantis-crystal-conduit` | Conduit | T2 | 26 单位/s |
| L23 | 深海管道 | `atlantis-deep-conduit` | Conduit | T2 | 26 单位/s，防水压 |
| L24 | 装甲管道 | `atlantis-armored-conduit` | ArmoredConduit | T3 | 防破坏 |
| L25 | 脉冲管道 | `atlantis-pulse-conduit` | Conduit | T3 | 42 单位/s，耗电 |
| L26 | 管道桥 | `atlantis-conduit-bridge` | LiquidBridge | T1 | 跨 4 格 |
| L27 | 深蓝管道桥 | `atlantis-deep-conduit-bridge` | LiquidBridge | T2 | 跨 8 格 |
| L28 | 液体路由器 | `atlantis-liquid-router` | LiquidRouter | T1 | 1 进 3 出 |
| L29 | 液体分配器 | `atlantis-liquid-distributor` | LiquidRouter | T2 | 1 进 4 出 |
| L30 | 液体容器 | `atlantis-liquid-container` | LiquidContainer | T1 | 700 单位 |
| L31 | 大型液体容器 | `atlantis-liquid-container-large` | LiquidContainer | T2 | 2×2，2500 单位 |
| L32 | 液体源 | `atlantis-liquid-source` | LiquidSource | 编辑器 | 调试/编辑器 |
| L33 | 液体销毁器 | `atlantis-liquid-void` | LiquidVoid | T1 | 处理废液 |
| L34 | 潮汐阀门 | `atlantis-tide-valve` | Valve | T1 | 开关控制 |

## C. 电力（24）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 / 数值 |
|---|---|---|---|---|---|
| P01 | 珊瑚太阳能板 | `atlantis-coral-solar` | SolarGenerator | T0 | 0.12 产出，浅海可用 |
| P02 | 大洋太阳能阵列 | `atlantis-ocean-solar` | SolarGenerator | T1 | 1×2 大板，0.3 产出 |
| P03 | 海流发电机 | `atlantis-current-generator` | Generator | T1 | 水深/水速加成，0.5–1.5 产出 |
| P04 | 温差发电机 | `atlantis-otc-generator` | ThermalGenerator | T2 | 需冷热两端，2 产出 |
| P05 | 潮汐发电机 | `atlantis-tidal-generator` | Generator | T2 | 潮汐周期峰谷，均值 2.5 |
| P06 | 热泉发电机 | `atlantis-vent-generator` | ThermalGenerator | T2 | 邻近热泉，**300 电/s（5）** |
| P07 | 大型热泉发电机 | `atlantis-vent-generator-large` | ThermalGenerator | T3 | 3×3，560 电/s，稀有 |
| P08 | 热泉蒸汽轮机 | `atlantis-vent-turbine` | ThermalGenerator | T3 | 需蒸汽+热泉，4 产出 |
| P09 | 高能燃料发电机 | `atlantis-fuel-generator` | ConsumeGenerator | T3 | 烧高能燃料，6 产出 |
| P10 | 地热发电机 | `atlantis-geothermal-generator` | ThermalGenerator | T2 | 热泉/地热，3 产出 |
| P11 | 生物发电机 | `atlantis-bio-generator` | ConsumeGenerator | T1 | 烧海藻/生物燃油，1.2 产出 |
| P12 | 聚变反应堆 | `atlantis-fusion-reactor` | ImpactReactor | T4 | 聚变燃料，大功率 120 产出 |
| P13 | 反物质反应堆 | `atlantis-antimatter-reactor` | NuclearReactor | T5 | 终局，260 产出 |
| P14 | 潮汐蓄电池 | `atlantis-tidal-battery` | Battery | T0 | 4000 容量 |
| P15 | 大型蓄电池 | `atlantis-tidal-battery-large` | Battery | T2 | 50000 容量 |
| P16 | 热泉蓄电池 | `atlantis-thermal-battery` | Battery | T3 | 80000 容量，抗热 |
| P17 | 电力节点 | `atlantis-power-node` | PowerNode | T0 | 10 连接，6 射程 |
| P18 | 大型电力节点 | `atlantis-power-node-large` | PowerNode | T2 | 15 连接，15 射程 |
| P19 | 深海节点 | `atlantis-deep-node` | PowerNode | T3 | 浮空，20 连接，20 射程 |
| P20 | 能量塔 | `atlantis-energy-tower` | PowerNode | T4 | 2 连接，40 射程 |
| P21 | 电力二极管 | `atlantis-power-diode` | PowerDiode | T2 | 单向供电 |
| P22 | 电力开关 | `atlantis-power-switch` | PowerDiode | T1 | 开关 |
| P23 | 电力分配器 | `atlantis-power-distributor` | PowerDistributor | T2 | 范围配电 |
| P24 | 潮汐变压器 | `atlantis-tide-transformer` | PowerDistributor | T3 | 稳定输出 |

## D. 单位与物资运输（14）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| U01 | 深海运输舱 | `atlantis-cargo-capsule` | PayloadConveyor | T2 | 运送方块/单位 |
| U02 | 运输舱路由器 | `atlantis-cargo-router` | PayloadRouter | T2 | 分配运输舱 |
| U03 | 运输舱装载器 | `atlantis-cargo-loader` | PayloadLoader | T2 | 装载 |
| U04 | 运输舱卸载器 | `atlantis-cargo-unloader` | PayloadUnloader | T2 | 卸载 |
| U05 | 运输舱推进器 | `atlantis-cargo-pusher` | PayloadMassDriver | T3 | 弹射运输舱 |
| U06 | 单位补给站 | `atlantis-unit-repair-point` | RepairPoint | T2 | 修复单位 |
| U07 | 单位工厂补给点 | `atlantis-repair-turret` | RepairTurret | T2 | 修理炮塔 |
| U08 | 弹药供给点 | `atlantis-ammo-supply` | — | T2 | 给炮塔补弹 |
| U09 | 星际补给终端 | `atlantis-supply-terminal` | GenericCrafter | T2 | 兑换塞普罗原料 |
| U10 | 星际运输站 | `atlantis-starnet-hub` | GenericCrafter | T4 | 终端联动的核心 |
| U11 | 星槎停泊坞 | `atlantis-star-dock` | — | T4 | 运输船停泊/补给 |
| U12 | 星槎发射台 | `atlantis-star-launcher` | PayloadMassDriver | T4 | 发射星槎/运输舱 |
| U13 | 潮汐升降机 | `atlantis-tidal-lift` | — | T2 | 陆海之间运输建筑/单位 |
| U14 | 深海滑轨 | `atlantis-deep-rail` | PayloadConveyor | T3 | 深海重载运输 |

## E. 逻辑与演示（18）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| X01 | 微处理器 | `atlantis-micro-processor` | LogicBlock | T1 | 基础逻辑 |
| X02 | 逻辑处理器 | `atlantis-logic-processor` | LogicBlock | T2 | 标准逻辑 |
| X03 | 超频处理器 | `atlantis-hyper-processor` | LogicBlock | T3 | 高速逻辑 |
| X04 | 记忆单元 | `atlantis-memory-cell` | MemoryBlock | T1 | 存储 |
| X05 | 记忆库 | `atlantis-memory-bank` | MemoryBlock | T2 | 大存储 |
| X06 | 开关 | `atlantis-switch-block` | SwitchBlock | T1 | 开关 |
| X07 | 照明灯 | `atlantis-lamp` | LightBlock | T0 | 照明 |
| X08 | 大灯 | `atlantis-lamp-large` | LightBlock | T1 | 照明 |
| X09 | 信息面板 | `atlantis-message-board` | MessageBlock | T1 | 显示 |
| X10 | 逻辑显示器 | `atlantis-logic-display` | LogicDisplay | T2 | 图表显示 |
| X11 | 大型逻辑显示器 | `atlantis-logic-display-large` | LogicDisplay | T3 | 大屏 |
| X12 | 触控面板 | `atlantis-touch-panel` | TouchPanel | T3 | 触摸控制 |
| X13 | 画布 | `atlantis-canvas` | CanvasBlock | T2 | 绘图 |
| X14 | 雷达 | `atlantis-radar` | Radar | T2 | 探测敌人 |
| X15 | 声呐探测站 | `atlantis-sonar-station` | Radar | T2 | 深海探测，显示水下单位 |
| X16 | 世界处理器 | `atlantis-world-processor` | LogicBlock | T3 | 全局逻辑 |
| X17 | 数据交换机 | `atlantis-data-switch` | — | T3 | 连接逻辑网络 |
| X18 | 星图终端 | `atlantis-starchart-terminal` | — | T4 | 打开星图/剧情 |

## F. 运输载具与轨道（6）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| V01 | 海床轨道 | `atlantis-seabed-track` | PayloadConveyor | T2 | 移动大型建筑 |
| V02 | 海上浮桥 | `atlantis-floating-bridge` | ItemBridge | T2 | 跨海浮桥 |
| V03 | 星际货柜 | `atlantis-star-container` | — | T3 | 星际运输容器 |
| V04 | 运输缆车 | `atlantis-cable-car` | — | T2 | 跨地形吊运 |
| V05 | 海底管道升降机 | `atlantis-pipe-lift` | — | T2 | 液体跨高差 |
| V06 | 潮汐阀门桥 | `atlantis-valve-bridge` | LiquidBridge | T2 | 带开关的液桥 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 物品传送 | 20 |
| B 液体传送 | 14 |
| C 电力 | 24 |
| D 单位与物资运输 | 14 |
| E 逻辑与演示 | 18 |
| F 运输载具与轨道 | 6 |
| **合计** | **96** |

> 说明：星际补给终端 / 星际运输站也出现在 05-production.md 的生产链中；
> 在本文件中只计一次，05 的对应条目会标「见 04」避免重复计数。
