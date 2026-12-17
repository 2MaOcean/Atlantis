# 03 · 地形 / 矿物 / 环境装饰（66 项）

> 状态：设计稿，未实现。
> 地形分「Floor 地面」「Wall 墙体」「Ore 矿」「Prop 装饰」四类。
> 位置：陆地（高/低地）、海陆交界、浅海、深海。
> 矿点对应 05-production.md 中的开采设备；环境属性（heat/water/spores 等）用于 05 的建筑加成。

## A. 地面（Floor，20）

| 编号 | 名称 | 内部名 | 类型 | 位置 | 环境/说明 |
|---|---|---|---|---|---|
| G01 | 珊瑚砂 | `atlantis-coral-sand` | Floor | 海陆交界、浅海 | 干燥海砂，可建盐田 |
| G02 | 浅海沉积层 | `atlantis-shallow-sediment` | Floor | 浅海 | 可建多数建筑 |
| G03 | 深海平原 | `atlantis-abyssal-plain` | Floor | 深海 | 建筑可建，无属性 |
| G04 | 深海软泥地 | `atlantis-abyssal-mud` | Floor | 深海 | 移动减速 35%，产软泥 |
| G05 | 热泉喷口地 | `atlantis-vent-ground` | Floor | 深海 | heat 0.85，热泉所在 |
| G06 | 盐滩 | `atlantis-salt-flat` | Floor | 海陆交界 | 盐田加成，可采海盐 |
| G07 | 礁石平台 | `atlantis-reef-platform` | Floor | 浅海 | 可建，防御加成 |
| G08 | 海藻床 | `atlantis-kelp-bed` | Floor | 浅海 | 海藻生长，移动减速 25% |
| G09 | 深海沟底 | `atlantis-trench-floor` | Floor | 深海 | 只能放浮空建筑 |
| G10 | 海底火山岩 | `atlantis-basaltic-floor` | Floor | 深海 | heat 0.4，坚硬 |
| G11 | 海底热液沉积 | `atlantis-hydrothermal-deposit` | Floor | 深海 | 硫磺地矿下垫层 |
| G12 | 珊瑚礁盘 | `atlantis-reef-flat` | Floor | 浅海 | 珊瑚地矿下垫层 |
| G13 | 海岸碎屑层 | `atlantis-shore-debris` | Floor | 海陆交界 | 可采海沙 |
| G14 | 石英砂地 | `atlantis-quartz-sand` | Floor | 浅海 | 石英矿下垫层 |
| G15 | 磷矿层 | `atlantis-phosphate-bed` | Floor | 深海 | 磷酸盐矿下垫层 |
| G16 | 盐壳地 | `atlantis-salt-crust` | Floor | 海陆交界 | 可采海盐，硬地 |
| G17 | 海床裂纹地 | `atlantis-fractured-floor` | Floor | 深海 | 装饰，浮空建筑 |
| G18 | 冰海浅滩 | `atlantis-ice-shallows` | Floor | 极地浅海 | 移动减速，可建 |
| G19 | 深海玄武岩台 | `atlantis-basalt-shelf` | Floor | 深海 | 可建普通建筑 |
| G20 | 海蚀洞底 | `atlantis-sea-cave-floor` | Floor | 浅海 | 战役装饰 |

## B. 墙体（Wall，12）

| 编号 | 名称 | 内部名 | 类型 | 位置 | 环境/说明 |
|---|---|---|---|---|---|
| W01 | 珊瑚崖 | `atlantis-coral-cliff` | StaticWall | 陆地高地 | 珊瑚墙矿母岩 |
| W02 | 深海岩壁 | `atlantis-abyssal-cliff` | StaticWall | 深海 | 硫磺墙矿母岩 |
| W03 | 玄武岩柱 | `atlantis-basalt-column` | StaticWall | 深海 | 阻挡，可炸 |
| W04 | 海蚀岩 | `atlantis-sea-rock` | StaticWall | 浅海 | 阻挡，可采碎珊瑚 |
| W05 | 珊瑚礁体 | `atlantis-coral-reef` | StaticWall | 浅海 | 景观/阻挡 |
| W06 | 海蚀拱 | `atlantis-sea-arch` | StaticWall | 海陆交界 | 战役装饰 |
| W07 | 热泉烟囱 | `atlantis-vent-chimney` | StaticWall | 深海 | heat 加成 |
| W08 | 沉没石柱 | `atlantis-sunken-pillar` | StaticWall | 深海 | 遗迹装饰 |
| W09 | 遗迹墙 | `atlantis-ruin-wall` | StaticWall | 深海 | 遗迹结构，可修复 |
| W10 | 低温冰壁 | `atlantis-frozen-wall` | StaticWall | 极地 | 冰壁，可采冰 |
| W11 | 黑色页岩壁 | `atlantis-shale-wall` | StaticWall | 地底/深海 | 煤/油指示 |
| W12 | 磁化岩壁 | `atlantis-magnetite-wall` | StaticWall | 深海 | 特殊装饰，磁力 |

## C. 矿物（Ore，18）

| 编号 | 名称 | 内部名 | 类型 | 位置 | 产出 | 说明 |
|---|---|---|---|---|---|---|
| O01 | 珊瑚地矿 | `atlantis-coral-ore` | OreBlock | 低地、浅海 | 珊瑚 | 主产地矿 |
| O02 | 珊瑚墙矿 | `atlantis-coral-wall-ore` | OreBlock(wallOre) | 陆地崖壁、海陆交界 | 珊瑚 | 墙矿 |
| O03 | 硫磺地矿 | `atlantis-sulfur-ore` | OreBlock | 深海、低地 | 硫磺 | 地矿 |
| O04 | 硫磺墙矿 | `atlantis-sulfur-wall-ore` | OreBlock(wallOre) | 深海崖壁 | 硫磺 | 墙矿 |
| O05 | 海晶石地矿 | `atlantis-crystal-ore` | OreBlock | 浅海、深海 | 粗海晶 | 主矿 |
| O06 | 海晶石墙矿 | `atlantis-crystal-wall-ore` | OreBlock(wallOre) | 深海崖壁 | 粗海晶 | 墙矿 |
| O07 | 海床石英矿 | `atlantis-quartz-ore` | OreBlock | 浅海 | 海床石英 | 大矿脉 |
| O08 | 海沙矿 | `atlantis-sand-ore` | OreBlock | 浅海、低地 | 海沙 | 大矿脉 |
| O09 | 深海磷酸盐矿 | `atlantis-phosphate-ore` | OreBlock | 深海 | 磷酸盐 | 大矿脉 |
| O10 | 深海铁锰结核 | `atlantis-manganese-ore` | OreBlock | 深海 | 锰（新矿，可产钛海绵） | 中矿 |
| O11 | 海底铜矿 | `atlantis-copper-ore` | OreBlock | 低地、浅海 | 铜（原版） | 低阶原料 |
| O12 | 海底铅矿 | `atlantis-lead-ore` | OreBlock | 浅海 | 铅（原版） | 低阶原料 |
| O13 | 海底煤矿 | `atlantis-coal-ore` | OreBlock | 低地 | 煤（原版） | 能源 |
| O14 | 海底钛矿 | `atlantis-titanium-ore` | OreBlock | 深海 | 钛（原版） | 中后期原料 |
| O15 | 海底钍矿 | `atlantis-thorium-ore` | OreBlock | 深海 | 钍（原版） | 高级 |
| O16 | 海底晶簇 | `atlantis-crystal-cluster` | OreBlock | 深海 | 海晶石×2 | 富矿 |
| O17 | 海底孢子矿 | `atlantis-spore-ore` | OreBlock | 孢子栖地 | 孢子荚（原版） | 风险矿 |
| O18 | 古代遗迹碎片矿 | `atlantis-relic-ore` | OreBlock | 深海遗迹 | 古代珊瑚化石 | 剧情矿 |

## D. 装饰与生态（Prop/环境，16）

| 编号 | 名称 | 内部名 | 类型 | 位置 | 说明 |
|---|---|---|---|---|---|
| P01 | 海带丛 | `atlantis-kelp-plant` | Prop | 浅海 | 可采海藻（少量） |
| P02 | 珊瑚丛 | `atlantis-coral-bush` | Prop | 浅海 | 景观，可采珊瑚 |
| P03 | 管状珊瑚 | `atlantis-tube-coral` | Prop | 浅海 | 景观 |
| P04 | 海葵 | `atlantis-anemone` | Prop | 浅海 | 景观，微光 |
| P05 | 发光水母群 | `atlantis-jellyfish` | Prop | 深海 | 发光，装饰 |
| P06 | 热泉菌席 | `atlantis-vent-microbe` | Prop | 热泉旁 | 发光，研究 |
| P07 | 沉船残骸 | `atlantis-shipwreck` | Prop | 浅海 | 可搜刮碎珊瑚 |
| P08 | 遗迹断柱 | `atlantis-ruin-column` | Prop | 深海 | 遗迹 |
| P09 | 古代雕像 | `atlantis-ancient-statue` | Prop | 深海 | 剧情/圣物 |
| P10 | 深海热泉烟羽 | `atlantis-vent-plume` | Prop | 热泉 | 视觉，heat 提示 |
| P11 | 气泡群 | `atlantis-bubble-vent` | Prop | 浅海 | 视觉 |
| P12 | 海底沉雷 | `atlantis-sea-mine` | Prop | 浅海 | 危险，可拆 |
| P13 | 星舰残骸 | `atlantis-starship-wreck` | Prop | 深海 | 星际运输遗迹，剧情 |
| P14 | 突弥尔货舱 | `atlantis-starmel-cargo` | Prop | 海床 | 剧情，补给来源 |
| P15 | 孢子菌毯 | `atlantis-spore-mat` | Floor | 孢子区 | 孢子污染地形，减速/伤害 |
| P16 | 孢子囊 | `atlantis-spore-sac` | Prop | 孢子区 | 敌人孵化点，可摧毁 |

## 数量核对

| 类别 | 数量 |
|---|---|
| 地面 Floor | 20 |
| 墙体 Wall | 12 |
| 矿物 Ore | 18 |
| 装饰/生态 | 16 |
| **合计** | **66** |
