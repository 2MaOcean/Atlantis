# 07 · 单位（88 项）

> 状态：设计稿，未实现。
> 玩家单位（亚特兰蒂斯原住民，浅蓝）以水下 / 两栖 / 悬浮为主；
> 孢子（紫色）以生物浮空 / 寄生为主；陆基单位（突弥尔/Crux）见 09 与 01 特产。
> 内部名统一 `atlantis-` 前缀；`type` 用原版 UnitType 子类（naval/hover/fly/mech/legs/tank/crawl）。
> 工厂内生产：```atlantis-xxx-factory```（见 05 或本篇单位工厂段）。
> 数值参考原版同档（T1 小、T2 中、T3 大、T4 旗舰），性价比不超过原版对应档位。

## A. 海军（原住民，24）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 武器 / 说明 |
|---|---|---|---|---|---|
| N01 | 珊瑚艇 | `atlantis-coral-boat` | naval | T0 | 小型巡逻艇，机枪 |
| N02 | 潮汐艇 | `atlantis-tidal-boat` | naval | T1 | 双联机炮，快 |
| N03 | 潮汐炮艇 | `atlantis-tidal-gunboat` | naval | T1 | 舰炮，中甲 |
| N04 | 海晶艇 | `atlantis-crystal-boat` | naval | T2 | 穿甲炮 |
| N05 | 海晶护卫舰 | `atlantis-crystal-frigate` | naval | T2 | 鱼雷 + 机炮 |
| N06 | 潮汐驱逐舰 | `atlantis-tidal-destroyer` | naval | T2 | 远程舰炮 |
| N07 | 深海潜航艇 | `atlantis-abyssal-sub` | naval | T2 | 鱼雷，水下 |
| N08 | 声呐潜艇 | `atlantis-sonar-sub` | naval | T3 | 声呐 + 鱼雷 |
| N09 | 海渊巡洋舰 | `atlantis-abyssal-cruiser` | naval | T3 | 重炮，高甲 |
| N10 | 潮汐战列舰 | `atlantis-tidal-battleship` | naval | T3 | 主炮 + 副炮 |
| N11 | 相位潜航艇 | `atlantis-phase-sub` | naval | T4 | 相位鱼雷 |
| N12 | 量子潜艇 | `atlantis-quantum-sub` | naval | T4 | 量子武器 |
| N13 | 深海母舰 | `atlantis-abyssal-carrier` | naval | T4 | 放小单位 |
| N14 | 亚特兰蒂斯旗舰 | `atlantis-flagship` | naval | T5 | 终局旗舰 |
| N15 | 珊瑚运输艇 | `atlantis-coral-transport` | naval | T0 | 运货 |
| N16 | 海晶补给舰 | `atlantis-crystal-supply` | naval | T2 | 补给 |
| N17 | 潮汐维修艇 | `atlantis-tidal-repair` | naval | T2 | 维修 |
| N18 | 深海工程艇 | `atlantis-deep-engineer` | naval | T2 | 建造/修复 |
| N19 | 声呐侦察艇 | `atlantis-sonar-scout` | naval | T2 | 侦察 |
| N20 | 鱼雷艇 | `atlantis-torpedo-boat` | naval | T2 | 鱼雷 |
| N21 | 防空护卫舰 | `atlantis-aa-frigate` | naval | T2 | 对空 |
| N22 | 布雷艇 | `atlantis-minelayer` | naval | T2 | 布雷 |
| N23 | 扫雷艇 | `atlantis-minesweeper` | naval | T2 | 扫雷 |
| N24 | 海底拖网船 | `atlantis-trawler` | naval | T1 | 采集 |

## B. 两栖 / 悬浮（玩家，20）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 说明 |
|---|---|---|---|---|---|
| H01 | 潮汐虫 | `atlantis-tide-crawler` | crawl | T0 | 两栖小型 |
| H02 | 珊瑚蟹 | `atlantis-coral-crab` | legs | T0 | 两栖，钳击 |
| H03 | 海晶甲虫 | `atlantis-crystal-beetle` | legs | T1 | 甲壳，近战 |
| H04 | 潮汐悬浮艇 | `atlantis-tidal-hover` | hover | T1 | 悬浮，激光 |
| H05 | 海晶悬浮炮艇 | `atlantis-crystal-hover` | hover | T2 | 悬浮，穿甲 |
| H06 | 深海悬浮车 | `atlantis-abyssal-hover` | hover | T2 | 重甲悬浮 |
| H07 | 声呐悬浮器 | `atlantis-sonar-hover` | hover | T2 | 侦察 |
| H08 | 潮汐悬浮坦克 | `atlantis-tidal-hover-tank` | hover | T3 | 重炮 |
| H09 | 相位悬浮车 | `atlantis-phase-hover` | hover | T4 | 相位武器 |
| H10 | 量子悬浮艇 | `atlantis-quantum-hover` | hover | T4 | 量子武器 |
| H11 | 珊瑚爬虫 | `atlantis-coral-crawler` | crawl | T1 | 采矿 |
| H12 | 海晶爬虫 | `atlantis-crystal-crawler` | crawl | T2 | 采矿/建造 |
| H13 | 深海爬虫 | `atlantis-deep-crawler` | crawl | T2 | 深海采矿 |
| H14 | 变形爬虫 | `atlantis-morph-crawler` | crawl | T3 | 可变形 |
| H15 | 悬浮修复器 | `atlantis-hover-repair` | hover | T2 | 维修 |
| H16 | 悬浮护盾车 | `atlantis-hover-shield` | hover | T3 | 护盾 |
| H17 | 两栖指挥车 | `atlantis-amphibious-command` | hover | T3 | 指挥加成 |
| H18 | 深海勘探车 | `atlantis-abyssal-surveyor` | hover | T3 | 探测 |
| H19 | 海上运输机 | `atlantis-sea-transport` | hover | T2 | 运货 |
| H20 | 两栖旗舰 | `atlantis-amphibious-flagship` | hover | T5 | 终局 |

## C. 空中（玩家，18）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 说明 |
|---|---|---|---|---|---|
| F01 | 海鸥无人机 | `atlantis-gull-drone` | fly | T0 | 小型，机枪 |
| F02 | 珊瑚飞行器 | `atlantis-coral-flyer` | fly | T0 | 侦察 |
| F03 | 潮汐战机 | `atlantis-tidal-fighter` | fly | T1 | 机炮 |
| F04 | 海晶轰炸机 | `atlantis-crystal-bomber` | fly | T2 | 炸弹 |
| F05 | 潮汐武装直升机 | `atlantis-tidal-heli` | fly | T2 | 火箭 |
| F06 | 声呐预警机 | `atlantis-sonar-awacs` | fly | T2 | 侦察 |
| F07 | 深海重型轰炸机 | `atlantis-abyssal-bomber` | fly | T3 | 重炸弹 |
| F08 | 潮汐炮艇机 | `atlantis-tidal-gunship` | fly | T3 | 对地 |
| F09 | 等离子战机 | `atlantis-plasma-fighter` | fly | T3 | 等离子 |
| F10 | 相位战机 | `atlantis-phase-fighter` | fly | T4 | 相位 |
| F11 | 量子战机 | `atlantis-quantum-fighter` | fly | T4 | 量子 |
| F12 | 潮汐运输机 | `atlantis-tidal-transport` | fly | T2 | 运输 |
| F13 | 浮空维修无人机 | `atlantis-fly-repair` | fly | T2 | 维修 |
| F14 | 浮空护盾机 | `atlantis-fly-shield` | fly | T3 | 护盾 |
| F15 | 深海侦察机 | `atlantis-abyssal-scout` | fly | T3 | 侦察 |
| F16 | 星际星槎 | `atlantis-starnet-shuttle` | fly | T4 | 星际运输 |
| F17 | 浮空母舰 | `atlantis-fly-carrier` | fly | T4 | 放小单位 |
| F18 | 亚特兰蒂斯空中旗舰 | `atlantis-air-flagship` | fly | T5 | 终局 |

## D. 地面（玩家，12）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 说明 |
|---|---|---|---|---|---|
| G01 | 珊瑚机甲 | `atlantis-coral-mech` | mech | T0 | 小型 |
| G02 | 海晶机甲 | `atlantis-crystal-mech` | mech | T1 | 中型 |
| G03 | 潮汐坦克 | `atlantis-tidal-tank` | tank | T1 | 陆地/浅海 |
| G04 | 深海重型坦克 | `atlantis-abyssal-tank` | tank | T2 | 重型 |
| G05 | 声呐侦察车 | `atlantis-sonar-car` | tank | T2 | 侦察 |
| G06 | 相位重型机甲 | `atlantis-phase-mech` | legs | T4 | 终局 |
| G07 | 量子坦克 | `atlantis-quantum-tank` | tank | T4 | 量子 |
| G08 | 采矿机甲 | `atlantis-mining-mech` | legs | T1 | 采矿 |
| G09 | 建造机甲 | `atlantis-builder-mech` | legs | T1 | 建造 |
| G10 | 重型掘进机 | `atlantis-tunnel-borer` | tank | T2 | 钻地 |
| G11 | 陆基装甲车 | `atlantis-land-vehicle` | tank | T2 | 陆地 |
| G12 | 陆基重坦 | `atlantis-land-heavy-tank` | tank | T3 | 陆地 |

## E. 孢子（敌方，14）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 说明 |
|---|---|---|---|---|---|
| S01 | 孢子虫 | `atlantis-spore-mite` | crawl | T1 | 小型 |
| S02 | 孢子浮游体 | `atlantis-spore-floater` | hover | T1 | 漂浮 |
| S03 | 孢子飞虫 | `atlantis-spore-fly` | fly | T1 | 空中 |
| S04 | 孢子喷吐者 | `atlantis-spore-spitter` | mech | T2 | 远程 |
| S05 | 孢子寄生者 | `atlantis-spore-parasite` | crawl | T2 | 寄生 |
| S06 | 孢子巨兽 | `atlantis-spore-beast` | legs | T2 | 大型 |
| S07 | 孢子母体 | `atlantis-spore-mother` | hover | T3 | 孵化 |
| S08 | 孢子巢母 | `atlantis-spore-hive` | legs | T3 | 大型巢母 |
| S09 | 孢子毒雾体 | `atlantis-spore-mist` | fly | T3 | 范围毒雾 |
| S10 | 孢子游泳体 | `atlantis-spore-swimmer` | naval | T2 | 水下 |
| S11 | 孢子潜游巨兽 | `atlantis-spore-leviathan` | naval | T3 | 水域巨兽 |
| S12 | 孢子收割者 | `atlantis-spore-reaper` | mech | T3 | 近战重装 |
| S13 | 孢子领主 | `atlantis-spore-lord` | hover | T4 | Boss |
| S14 | 孢子之母 | `atlantis-spore-queen` | legs | T5 | 终局 Boss |

## F. 单位工厂与载具建筑（含在本篇，12）

| 编号 | 名称 | 内部名 | 阶段 | 说明 |
|---|---|---|---|---|
| Y01 | 海军工厂 | `atlantis-naval-factory` | T0 | 产珊瑚艇等 |
| Y02 | 海军重工 | `atlantis-naval-plant` | T2 | 产战列舰等 |
| Y03 | 两栖工厂 | `atlantis-amphibious-factory` | T1 | 产悬浮/爬虫 |
| Y04 | 两栖重工 | `atlantis-amphibious-plant` | T3 | 产重悬浮 |
| Y05 | 浮空工厂 | `atlantis-air-factory` | T1 | 产空中 |
| Y06 | 浮空重工 | `atlantis-air-plant` | T3 | 产重型空中 |
| Y07 | 重装工厂 | `atlantis-heavy-factory` | T2 | 产重型单位 |
| Y08 | 旗舰船坞 | `atlantis-flagship-dock` | T4 | 产旗舰 |
| Y09 | 单位改装台 | `atlantis-unit-refit` | T2 | 升级单位 |
| Y10 | 单位复活站 | `atlantis-unit-respawn` | T2 | 复活 |
| Y11 | 单位补给站 | `atlantis-unit-supply` | T1 | 补给弹药 |
| Y12 | 单位训练场 | `atlantis-unit-training` | T2 | 加成 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 海军（玩家） | 24 |
| B 两栖/悬浮（玩家） | 20 |
| C 空中（玩家） | 18 |
| D 地面（玩家） | 12 |
| E 孢子（敌方） | 14 |
| F 单位工厂与载具建筑 | 12 |
| **合计** | **100** |

> 说明：单位工厂/载具建筑若计入「建筑 400+」时，本篇 12 项与 04/05/06 不重复。
> 玩家单位 74、孢子 14，另在 09 中补充突弥尔/Crux 陆地单位。
