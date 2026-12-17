# 09 · 突弥尔 / Crux 陆地内容（亚特兰蒂斯特产，62 项）

> 状态：设计稿，未实现。
> 突弥尔（黄色，友方）与 Crux（原版红方，敌方）几乎只在陆地作战。
> 本节内容都是「亚特兰蒂斯特产」的**陆基版本**：用亚特兰蒂斯材料
> （陆基砖 I127、陆基套件 I129、星晶 I130、热泉冷凝物 I128、Crux 重板 I134 等）
> 在陆地上建造/制造，沿用原版陆地建筑风格与数值，不新增水下敌方内容。
> 内部名仍用 `atlantis-` 前缀；`placeableLiquid = false`（陆地专用）。

## A. 突弥尔陆基建筑（友方，20）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| L01 | 突弥尔陆基钻机 | `atlantis-starmel-land-drill` | Drill | T2 | 陆地钻，用陆基套件造，效率≈原版气动钻 |
| L02 | 突弥尔陆基电钻 | `atlantis-starmel-land-drill-electric` | Drill | T3 | 激光钻级，耗电 |
| L03 | 突弥尔陆地工厂 | `atlantis-starmel-land-factory` | GenericCrafter | T2 | 陆基加工（用陆基套件） |
| L04 | 突弥尔热泉冷凝站 | `atlantis-starmel-vent-condenser` | GenericCrafter | T3 | 用热泉冷凝物在陆地做热泉设备 |
| L05 | 突弥尔星际补给站 | `atlantis-starmel-supply-station` | GenericCrafter | T3 | 陆地版补给终端（T2 功能） |
| L06 | 突弥尔火炮弹塔 | `atlantis-starmel-land-turret` | ItemTurret | T2 | 陆基炮塔 |
| L07 | 突弥尔火箭炮 | `atlantis-starmel-rocket-turret` | ItemTurret | T3 | 陆基火箭 |
| L08 | 突弥尔防空炮 | `atlantis-starmel-aa-turret` | ItemTurret | T2 | 陆基防空 |
| L09 | 突弥尔重型炮 | `atlantis-starmel-heavy-turret` | ItemTurret | T3 | 陆基重炮 |
| L10 | 突弥尔星晶炮 | `atlantis-starmel-star-crystal-turret` | ItemTurret | T4 | 用星晶的终局陆基炮 |
| L11 | 突弥尔陆基墙 | `atlantis-starmel-land-wall` | Wall | T2 | 用陆基砖 |
| L12 | 突弥尔陆基墙（大） | `atlantis-starmel-land-wall-large` | Wall | T2 | 2×2 |
| L13 | 突弥尔陆基门 | `atlantis-starmel-land-door` | Door | T2 | — |
| L14 | 突弥尔陆基传送带 | `atlantis-starmel-land-conveyor` | Conveyor | T2 | 陆基版本，0.0801 |
| L15 | 突弥尔陆基管道 | `atlantis-starmel-land-conduit` | Conduit | T2 | 陆基版本 |
| L16 | 突弥尔陆基电池 | `atlantis-starmel-land-battery` | Battery | T2 | 陆基供电 |
| L17 | 突弥尔陆基节点 | `atlantis-starmel-land-node` | PowerNode | T2 | 陆基供电 |
| L18 | 突弥尔陆基矿机 | `atlantis-starmel-land-wall-crafter` | WallCrafter | T2 | 陆地墙矿 |
| L19 | 突弥尔陆基单位工厂 | `atlantis-starmel-land-unit-factory` | UnitFactory | T3 | 产突弥尔陆基单位 |
| L20 | 突弥尔星际货站 | `atlantis-starmel-star-depot` | GenericCrafter | T3 | 陆地星际运输 |

## B. Crux 陆基建筑（敌方，20）

| 编号 | 名称 | 内部名 | 原版参考 | 阶段 | 说明 |
|---|---|---|---|---|---|
| C01 | Crux 陆基钻机 | `atlantis-crux-land-drill` | Drill | T2 | 敌方陆地钻 |
| C02 | Crux 陆基电钻 | `atlantis-crux-land-drill-electric` | Drill | T3 | 敌方高效电钻 |
| C03 | Crux 陆基工厂 | `atlantis-crux-land-factory` | GenericCrafter | T2 | 敌方陆基工厂 |
| C04 | Crux 陆基熔炉 | `atlantis-crux-land-smelter` | GenericCrafter | T2 | 用 Crux 重板生产 |
| C05 | Crux 陆基炮塔 | `atlantis-crux-land-turret` | ItemTurret | T2 | — |
| C06 | Crux 重炮 | `atlantis-crux-heavy-cannon` | ItemTurret | T3 | — |
| C07 | Crux 防空炮 | `atlantis-crux-aa` | ItemTurret | T3 | — |
| C08 | Crux 榴弹炮 | `atlantis-crux-howitzer` | ItemTurret | T3 | — |
| C09 | Crux 星晶炮 | `atlantis-crux-star-crystal-turret` | ItemTurret | T4 | 敌方终局陆基炮 |
| C10 | Crux 陆基墙 | `atlantis-crux-land-wall` | Wall | T2 | — |
| C11 | Crux 陆基墙（大） | `atlantis-crux-land-wall-large` | Wall | T2 | — |
| C12 | Crux 重板墙 | `atlantis-crux-heavy-wall` | Wall | T3 | 用 Crux 重板 |
| C13 | Crux 陆基传送带 | `atlantis-crux-land-conveyor` | Conveyor | T2 | 敌方陆基传送带 |
| C14 | Crux 陆基管道 | `atlantis-crux-land-conduit` | Conduit | T2 | — |
| C15 | Crux 陆基节点 | `atlantis-crux-land-node` | PowerNode | T3 | — |
| C16 | Crux 陆基电池 | `atlantis-crux-land-battery` | Battery | T3 | — |
| C17 | Crux 陆基墙矿机 | `atlantis-crux-land-wall-crafter` | WallCrafter | T2 | — |
| C18 | Crux 陆基单位工厂 | `atlantis-crux-land-unit-factory` | UnitFactory | T3 | 产 Crux 单位 |
| C19 | Crux 陆基补给站 | `atlantis-crux-land-supply` | GenericCrafter | T3 | 敌方补给 |
| C20 | Crux 陆基护盾站 | `atlantis-crux-land-shield` | — | T3 | 敌方护盾 |

## C. 陆基/突弥尔单位（12）

| 编号 | 名称 | 内部名 | 类型 | 阶段 | 归属 | 说明 |
|---|---|---|---|---|---|---|
| U01 | 突弥尔陆地机甲 | `atlantis-starmel-land-mech` | mech | T2 | 突弥尔 | 陆战机甲 |
| U02 | 突弥尔重坦 | `atlantis-starmel-land-tank` | tank | T2 | 突弥尔 | — |
| U03 | 突弥尔运兵车 | `atlantis-starmel-apc` | tank | T2 | 突弥尔 | 运兵 |
| U04 | 突弥尔飞行器 | `atlantis-starmel-flyer` | fly | T3 | 突弥尔 | 陆基航空 |
| U05 | 突弥尔工程车 | `atlantis-starmel-engineer` | legs | T2 | 突弥尔 | 工程 |
| U06 | 突弥尔星晶机甲 | `atlantis-starmel-star-mech` | mech | T4 | 突弥尔 | 终局 |
| U07 | Crux 陆战兵 | `atlantis-crux-land-mech` | mech | T2 | Crux | 基础 |
| U08 | Crux 重坦 | `atlantis-crux-land-tank` | tank | T2 | Crux | — |
| U09 | Crux 炮车 | `atlantis-crux-artillery` | tank | T3 | Crux | 远程 |
| U10 | Crux 爆破机甲 | `atlantis-crux-destroyer-mech` | legs | T3 | Crux | — |
| U11 | Crux 空中炮艇 | `atlantis-crux-gunship` | fly | T3 | Crux | — |
| U12 | Crux 重型指挥车 | `atlantis-crux-command` | tank | T4 | Crux | Boss |

## D. 陆地地形与矿点（补充，10）

| 编号 | 名称 | 内部名 | 类型 | 归属 | 说明 |
|---|---|---|---|---|---|
| T01 | 突弥尔陆基矿 | `atlantis-starmel-land-ore` | OreBlock | 突弥尔 | 产陆基砖原料 |
| T02 | 突弥尔星晶矿 | `atlantis-starmel-star-ore` | OreBlock | 突弥尔 | 星晶 |
| T03 | Crux 陆基矿 | `atlantis-crux-land-ore` | OreBlock | Crux | 产铜/铅 |
| T04 | Crux 重玄武岩 | `atlantis-crux-basalt` | Wall | Crux | 防御地形 |
| T05 | 突弥尔堡垒地 | `atlantis-starmel-fort-floor` | Floor | 突弥尔 | 建筑加成 |
| T06 | Crux 战壕 | `atlantis-crux-trench` | Floor | Crux | 移动减速 |
| T07 | 陆基废墟 | `atlantis-land-ruins` | Prop | 通用 | 剧情 |
| T08 | 突弥尔通信塔 | `atlantis-starmel-comm-tower` | Prop | 突弥尔 | 剧情/支援 |
| T09 | Crux 兵营 | `atlantis-crux-barracks` | Prop | Crux | 出兵点 |
| T10 | 星际落点 | `atlantis-starnet-landing` | Prop | 通用 | 星际运输着陆点 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 突弥尔陆基建筑 | 20 |
| B Crux 陆基建筑 | 20 |
| C 陆基/突弥尔单位 | 12 |
| D 陆地地形与矿点 | 10 |
| **合计** | **62** |
