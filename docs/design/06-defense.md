# 06 · 防御建筑（122 项）

> 状态：设计稿，未实现。全部为亚特兰蒂斯玩家建筑，默认可建在浅海/深海。
> 数值对照原版同级炮塔/墙体；T5 终局炮塔可略高于原版加特林/波浪炮，但需稀有资源。
> 浮空（`floating=true`）用于深海专属炮塔；水下炮塔主要对地/对舰，对空需专用型号。

## A. 炮塔（46）

### A1 点防御 / 机枪（10）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 / 数值 |
|---|---|---|---|---|---|
| T01 | 珊瑚机枪 | `atlantis-coral-gun` | ItemTurret | T0 | 2×2，珊瑚弹丸，≈原版机枪 |
| T02 | 晶簇机炮 | `atlantis-crystal-cannon` | ItemTurret | T1 | 2×2，海晶弹芯，射速中 |
| T03 | 潮汐机炮 | `atlantis-tide-gun` | ItemTurret | T2 | 2×2，分裂弹，射速快 |
| T04 | 双联潮汐炮 | `atlantis-twin-tide-gun` | ItemTurret | T2 | 2×3，双管，弹药消耗高 |
| T05 | 汇流机枪 | `atlantis-flux-gun` | ItemTurret | T3 | 2×2，间隔多发 |
| T06 | 海渊重机枪 | `atlantis-abyssal-gun` | ItemTurret | T3 | 3×3，穿甲弹，中射速 |
| T07 | 电弧机炮 | `atlantis-arc-gun` | ItemTurret | T3 | 2×2，电弧弹，连锁 |
| T08 | 声呐机炮 | `atlantis-sonar-gun` | ItemTurret | T3 | 2×2，对潜（水下单位）加成 |
| T09 | 速射晶炮 | `atlantis-rapid-crystal-gun` | ItemTurret | T4 | 3×3，高速，弹药消耗高 |
| T10 | 量子机枪 | `atlantis-quantum-gun` | ItemTurret | T5 | 3×3，量子弹药，终局 |

### A2 霰弹 / 散射（6）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| T11 | 珊瑚霰弹炮 | `atlantis-coral-scatter` | ItemTurret | T0 | 2×2，近距离散射 |
| T12 | 海晶霰弹炮 | `atlantis-crystal-scatter` | ItemTurret | T1 | 2×2，穿甲散射 |
| T13 | 潮汐霰弹炮 | `atlantis-tide-scatter` | ItemTurret | T2 | 2×2，对空散射 |
| T14 | 大潮霰弹炮 | `atlantis-spring-tide-scatter` | ItemTurret | T3 | 3×3，对空/对地两用 |
| T15 | 深海霰弹炮 | `atlantis-abyssal-scatter` | ItemTurret | T3 | 3×3，高伤害散射 |
| T16 | 相位霰弹炮 | `atlantis-phase-scatter` | ItemTurret | T4 | 3×3，相位弹 |

### A3 炮（榴弹 / 穿甲 / 高爆，9）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| T17 | 硫磺炮 | `atlantis-sulfur-cannon` | ItemTurret | T1 | 1×1，燃烧弹，远程 |
| T18 | 海晶炮 | `atlantis-crystal-howitzer` | ItemTurret | T2 | 2×2，穿甲，远程 |
| T19 | 潮汐火炮 | `atlantis-tidal-artillery` | ItemTurret | T2 | 2×2，高爆，建筑伤害 |
| T20 | 海渊重炮 | `atlantis-abyssal-cannon` | ItemTurret | T3 | 3×3，慢速高伤 |
| T21 | 裂潮炮 | `atlantis-split-tide-cannon` | ItemTurret | T3 | 3×3，分裂弹头 |
| T22 | 等离子炮 | `atlantis-plasma-cannon` | ItemTurret | T3 | 3×3，等离子弹，灼烧 |
| T23 | 相位炮 | `atlantis-phase-cannon` | ItemTurret | T4 | 3×3，相位弹，穿透 |
| T24 | 电磁炮 | `atlantis-railgun` | ItemTurret | T4 | 3×3，电磁弹，高穿透 |
| T25 | 反物质炮 | `atlantis-antimatter-cannon` | ItemTurret | T5 | 4×4，终局 |

### A4 鱼雷 / 水下（8）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| T26 | 浅海鱼雷发射器 | `atlantis-shallow-torpedo` | ItemTurret | T1 | 2×2，可建浅海，鱼雷弹 |
| T27 | 深海鱼雷发射器 | `atlantis-abyssal-torpedo` | ItemTurret | T2 | 2×2，浮空，深海水下 |
| T28 | 鱼雷发射管 | `atlantis-torpedo-tube` | ItemTurret | T2 | 2×2，连发鱼雷 |
| T29 | 重型鱼雷发射器 | `atlantis-heavy-torpedo` | ItemTurret | T3 | 3×3，重型鱼雷 |
| T30 | 深水炸弹发射器 | `atlantis-depth-charge-launcher` | ItemTurret | T2 | 2×2，深水炸弹，反潜 |
| T31 | 水下榴弹炮 | `atlantis-submerged-howitzer` | ItemTurret | T3 | 3×3，对地 |
| T32 | 潜射导弹井 | `atlantis-sub-launch-silo` | ItemTurret | T4 | 3×3，导弹，远程 |
| T33 | 相位鱼雷发射器 | `atlantis-phase-torpedo` | ItemTurret | T4 | 3×3，相位鱼雷 |

### A5 对空（7）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| T34 | 珊瑚防空炮 | `atlantis-coral-aa` | ItemTurret | T1 | 2×2，散射，对空 |
| T35 | 潮汐防空炮 | `atlantis-tide-aa` | ItemTurret | T2 | 2×2，火箭弹 |
| T36 | 海晶防空炮 | `atlantis-crystal-aa` | ItemTurret | T2 | 2×2，高射速 |
| T37 | 海渊防空炮 | `atlantis-abyssal-aa` | ItemTurret | T3 | 3×3，多管 |
| T38 | 声呐防空炮 | `atlantis-sonar-aa` | ItemTurret | T3 | 3×3，追踪 |
| T39 | 相位防空炮 | `atlantis-phase-aa` | ItemTurret | T4 | 3×3，相位弹 |
| T40 | 量子防空炮 | `atlantis-quantum-aa` | ItemTurret | T5 | 4×4，终局 |

### A6 特殊炮塔（6）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| T41 | 潮汐潮涌塔 | `atlantis-tidal-surge-tower` | ItemTurret | T2 | 释放潮汐冲击波 |
| T42 | 激光炮塔 | `atlantis-laser-turret` | PowerTurret | T3 | 激光晶体，持续光束 |
| T43 | 等离子束塔 | `atlantis-plasma-beam-tower` | PowerTurret | T3 | 等离子胞，持续灼烧 |
| T44 | 声呐干扰塔 | `atlantis-sonar-jammer-tower` | ItemTurret | T3 | 干扰弹，压制敌人 |
| T45 | 电磁脉冲塔 | `atlantis-emp-tower` | ItemTurret | T4 | 电磁弹，瘫痪 |
| T46 | 反物质束塔 | `atlantis-antimatter-beam-tower` | PowerTurret | T5 | 终局光束 |

## B. 墙体（28）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 厚度/血量 |
|---|---|---|---|---|---|
| W01 | 珊瑚墙 | `atlantis-coral-wall` | Wall | T0 | 1×1，低 |
| W02 | 海晶墙 | `atlantis-crystal-wall` | Wall | T1 | 1×1，中 |
| W03 | 珊瑚墙（大） | `atlantis-coral-wall-large` | Wall | T0 | 2×2 |
| W04 | 海晶墙（大） | `atlantis-crystal-wall-large` | Wall | T1 | 2×2 |
| W05 | 强化珊瑚墙 | `atlantis-reinforced-coral-wall` | Wall | T1 | 1×1 |
| W06 | 深海装甲墙 | `atlantis-abyssal-wall` | Wall | T2 | 1×1，高血 |
| W07 | 深海装甲墙（大） | `atlantis-abyssal-wall-large` | Wall | T2 | 2×2 |
| W08 | 复合装甲墙 | `atlantis-composite-wall` | Wall | T3 | 1×1 |
| W09 | 复合装甲墙（大） | `atlantis-composite-wall-large` | Wall | T3 | 2×2 |
| W10 | 陶瓷墙 | `atlantis-ceramic-wall` | Wall | T3 | 1×1，防热 |
| W11 | 陶瓷墙（大） | `atlantis-ceramic-wall-large` | Wall | T3 | 2×2 |
| W12 | 蜂巢装甲墙 | `atlantis-honeycomb-wall` | Wall | T3 | 1×1 |
| W13 | 蜂巢装甲墙（大） | `atlantis-honeycomb-wall-large` | Wall | T3 | 2×2 |
| W14 | 相位墙 | `atlantis-phase-wall` | Wall | T4 | 1×1，自修复 |
| W15 | 相位墙（大） | `atlantis-phase-wall-large` | Wall | T4 | 2×2 |
| W16 | 潮汐护墙 | `atlantis-tidal-wall` | Wall | T2 | 1×1，水下加固 |
| W17 | 潮汐护墙（大） | `atlantis-tidal-wall-large` | Wall | T2 | 2×2 |
| W18 | 珊瑚门 | `atlantis-coral-door` | Door | T0 | 1×1 |
| W19 | 海晶门 | `atlantis-crystal-door` | Door | T1 | 1×1 |
| W20 | 深海装甲门 | `atlantis-abyssal-door` | Door | T2 | 1×1 |
| W21 | 重型门 | `atlantis-heavy-door` | Door | T3 | 2×2 |
| W22 | 相位门 | `atlantis-phase-door` | Door | T4 | 1×1 |
| W23 | 珊瑚护盾墙 | `atlantis-coral-shield-wall` | ShieldWall | T1 | 1×1 |
| W24 | 海晶护盾墙 | `atlantis-crystal-shield-wall` | ShieldWall | T2 | 1×1 |
| W25 | 深海护盾墙 | `atlantis-abyssal-shield-wall` | ShieldWall | T3 | 2×2 |
| W26 | 相位护盾墙 | `atlantis-phase-shield-wall` | ShieldWall | T4 | 2×2 |
| W27 | 闪电墙 | `atlantis-lightning-wall` | Wall | T3 | 反伤，连锁闪电 |
| W28 | 磁力屏障墙 | `atlantis-magnetic-barrier` | Wall | T4 | 偏转子弹 |

## C. 辅助防御（20）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| D01 | 珊瑚修复塔 | `atlantis-coral-repair-tower` | RepairTurret | T1 | 修复 |
| D02 | 海晶修复塔 | `atlantis-crystal-repair-tower` | RepairTurret | T2 | 修复（更快） |
| D03 | 深海修复塔 | `atlantis-abyssal-repair-tower` | RepairTurret | T3 | 2×2 修复 |
| D04 | 修复投射站 | `atlantis-repair-projector` | RepairPoint | T2 | 修复建筑/单位 |
| D05 | 纳米修复塔 | `atlantis-nano-repair-tower` | RepairTurret | T4 | 纳米修复剂 |
| D06 | 力场投影仪 | `atlantis-force-projector` | OverdriveProjector | T3 | 护盾（Mindustry 原版无护盾墙外的护盾，用能量场效果） |
| D07 | 防御增幅器 | `atlantis-defense-booster` | OverdriveProjector | T2 | 提升附近防御速度 |
| D08 | 超速投射器 | `atlantis-overdrive-projector` | OverdriveProjector | T3 | 加速工厂/炮塔 |
| D09 | 冷却投射器 | `atlantis-coolant-projector` | OverdriveProjector | T3 | 冷却附近设备 |
| D10 | 孢子抑制塔 | `atlantis-spore-suppressor` | — | T3 | 抑制孢子扩散 |
| D11 | 抗孢子净化站 | `atlantis-spore-purifier` | — | T3 | 净化孢子地形 |
| D12 | 警报器 | `atlantis-alarm` | — | T1 | 警报 |
| D13 | 保险丝 | `atlantis-fuse` | — | T2 | 过载保护 |
| D14 | 炮台稳定器 | `atlantis-turret-stabilizer` | — | T3 | 提高命中 |
| D15 | 弹药补充塔 | `atlantis-ammo-tower` | — | T2 | 自动补给炮塔 |
| D16 | 维修无人机站 | `atlantis-repair-drone-station` | — | T3 | 放维修无人机 |
| D17 | 护盾投影塔 | `atlantis-shield-tower` | — | T4 | 区域护盾 |
| D18 | 反导弹系统 | `atlantis-anti-missile` | — | T4 | 拦截导弹 |
| D19 | 声呐警戒塔 | `atlantis-sonar-watchtower` | — | T2 | 探测隐身/水下单位 |
| D20 | 防御信标 | `atlantis-defense-beacon` | — | T2 | 吸引敌人火力/decoys |

## D. 特殊与终局防御（28）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| S01 | 海陆交换炮台 | `atlantis-land-sea-turret` | ItemTurret | T2 | 跨界防御 |
| S02 | 潮汐脉冲炮 | `atlantis-tidal-pulse-cannon` | ItemTurret | T3 | AOE 脉冲 |
| S03 | 深海鱼雷阵列 | `atlantis-abyssal-torpedo-array` | ItemTurret | T3 | 多管鱼雷 |
| S04 | 声呐扫描炮 | `atlantis-sonar-scan-gun` | ItemTurret | T3 | 标记敌人 |
| S05 | 液态氮喷射器 | `atlantis-liquid-nitrogen-sprayer` | ItemTurret | T3 | 冻结/减速 |
| S06 | 冷媒喷射器 | `atlantis-coolant-sprayer` | ItemTurret | T2 | 减速/燃烧抑制 |
| S07 | 等离子喷射器 | `atlantis-plasma-sprayer` | ItemTurret | T3 | 灼烧 |
| S08 | 酸液喷射器 | `atlantis-acid-sprayer` | ItemTurret | T2 | 腐蚀 |
| S09 | 腐蚀酶喷射器 | `atlantis-enzyme-sprayer` | ItemTurret | T3 | 持续腐蚀 |
| S10 | 蜂群导弹发射器 | `atlantis-swarm-missile-launcher` | ItemTurret | T3 | 多枚导弹 |
| S11 | 火箭炮 | `atlantis-rocket-artillery` | ItemTurret | T2 | 火箭推进剂 |
| S12 | 垂直发射井 | `atlantis-vls` | ItemTurret | T4 | 远程导弹 |
| S13 | 轨道炮 | `atlantis-orbital-cannon` | ItemTurret | T5 | 终局远程 |
| S14 | 量子炮 | `atlantis-quantum-cannon` | ItemTurret | T5 | 终局 |
| S15 | 相位井 | `atlantis-phase-well` | ItemTurret | T4 | 相位 AOE |
| S16 | 核心机炮台 | `atlantis-core-turret` | ItemTurret | T4 | 依附核心机 |
| S17 | 星际防御炮 | `atlantis-starnet-defense-gun` | ItemTurret | T4 | 星际站防御 |
| S18 | 反舰炮 | `atlantis-anti-ship-gun` | ItemTurret | T3 | 对大单位 |
| S19 | 反空中巨型炮 | `atlantis-anti-air-heavy-gun` | ItemTurret | T3 | 对空中单位 |
| S20 | 反潜深水弹 | `atlantis-anti-sub-charge` | ItemTurret | T3 | 对水下单位 |
| S21 | 地雷 | `atlantis-mine` | — | T1 | 触发爆炸 |
| S22 | 声呐地雷 | `atlantis-sonar-mine` | — | T2 | 探测引信 |
| S23 | 鱼雷地雷 | `atlantis-torpedo-mine` | — | T3 | 水下地雷 |
| S24 | 量子地雷 | `atlantis-quantum-mine` | — | T4 | 高伤 |
| S25 | 重锤炮 | `atlantis-hammer-cannon` | ItemTurret | T3 | 击退 |
| S26 | 潮汐壁障 | `atlantis-tidal-barrier` | Wall | T3 | 阻挡 + 减速 |
| S27 | 深海要塞 | `atlantis-abyssal-fortress` | Wall | T4 | 大型要塞墙 |
| S28 | 反物质要塞 | `atlantis-antimatter-fortress` | Wall | T5 | 终局堡垒 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 炮塔 | 46 |
| B 墙体 | 28 |
| C 辅助防御 | 20 |
| D 特殊与终局防御 | 28 |
| **合计** | **122** |
