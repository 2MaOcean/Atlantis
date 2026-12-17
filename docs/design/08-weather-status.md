# 08 · 天气（16）与状态效果（22）

> 状态：设计稿，未实现。
> 天气在战役/自定义地图中生效；状态效果用于武器、建筑、环境与单位。
> 内部名统一 `atlantis-` 前缀。

## A. 天气（16）

| 编号 | 名称 | 内部名 | 阶段 | 效果 |
|---|---|---|---|---|
| W01 | 潮汐阵雨 | `atlantis-tidal-rain` | T0 | 轻微降雨，无战斗影响 |
| W02 | 珊瑚暴雨 | `atlantis-coral-storm` | T1 | 强降雨，提升水泵/发电 |
| W03 | 海雾 | `atlantis-sea-fog` | T1 | 降低远程射程/视野 |
| W04 | 盐雾 | `atlantis-salt-mist` | T2 | 加速金属腐蚀（建筑掉血） |
| W05 | 深海风暴 | `atlantis-abyssal-storm` | T2 | 巨浪，水下单位受击 |
| W06 | 潮汐大潮 | `atlantis-spring-tide` | T2 | 潮汐发电翻倍，水面上升 |
| W07 | 热泉蒸汽羽流 | `atlantis-vent-plume-weather` | T3 | 热泉区蒸汽，热泉发电机加成 |
| W08 | 硫化氢雾 | `atlantis-h2s-fog` | T3 | 毒雾，无防护单位掉血 |
| W09 | 磁暴 | `atlantis-magnetic-storm` | T3 | 干扰雷达/逻辑 |
| W10 | 极光 | `atlantis-aurora` | T3 | 美观，太阳能扰动 |
| W11 | 酸雨 | `atlantis-acid-rain` | T3 | 腐蚀建筑/单位 |
| W12 | 孢子云 | `atlantis-spore-cloud` | T4 | 孢子扩散，加速敌人繁殖 |
| W13 | 相位紊流 | `atlantis-phase-turbulence` | T4 | 相位单位/建筑不稳定 |
| W14 | 量子脉冲 | `atlantis-quantum-pulse` | T5 | 强电磁/量子扰动，终局天气 |
| W15 | 星际寒潮 | `atlantis-starnet-cold-front` | T4 | 降温，冷媒产出提升 |
| W16 | 星际辐射雨 | `atlantis-starnet-rad-rain` | T4 | 辐射伤害，需防护 |

## B. 状态效果（22）

| 编号 | 名称 | 内部名 | 阶段 | 来源 | 效果 |
|---|---|---|---|---|---|
| S01 | 潮湿 | `atlantis-wet` | T0 | 水/天气 | 减速，导电增强 |
| S02 | 盐蚀 | `atlantis-salt-corrosion` | T1 | 盐雾环境 | 持续掉血，降低护甲 |
| S03 | 深海高压 | `atlantis-high-pressure` | T1 | 深海地形 | 未加防护掉血；深海单位免疫 |
| S04 | 低温 | `atlantis-chilled` | T1 | 冷媒/天气 | 减速 |
| S05 | 燃烧 | `atlantis-burning` | T1 | 硫磺燃烧弹 | 持续伤害 |
| S06 | 腐蚀 | `atlantis-corroded` | T2 | 酸液/腐蚀酶 | 降甲，持续伤害 |
| S07 | 分裂 | `atlantis-split-mark` | T2 | 分裂弹标记 | 受击溅射 |
| S08 | 声呐定位 | `atlantis-sonar-locked` | T2 | 声呐弹/干扰 | 被追踪 |
| S09 | 电磁瘫痪 | `atlantis-emp-stunned` | T3 | 电磁弹 | 停止行动/攻击 |
| S10 | 等离子灼烧 | `atlantis-plasma-burn` | T3 | 等离子弹 | 高持续伤害 |
| S11 | 孢子感染 | `atlantis-spore-infected` | T3 | 孢子/孢子云 | 持续伤害，传染 |
| S12 | 孢子寄生 | `atlantis-spore-parasitized` | T3 | 孢子寄生者 | 单位被控制 |
| S13 | 记忆合金自愈 | `atlantis-memory-heal` | T4 | 记忆合金/建筑 | 自动修复 |
| S14 | 相位失稳 | `atlantis-phase-instability` | T4 | 相位紊流 | 传送/伤害 |
| S15 | 量子纠缠 | `atlantis-quantum-entangled` | T4 | 量子脉冲 | 链式伤害 |
| S16 | 潮汐共鸣 | `atlantis-tidal-resonance` | T3 | 潮汐塔 | 减速/增伤 |
| S17 | 深海恐惧 | `atlantis-deep-terror` | T3 | 深海/巨兽 | 降低效率/攻击 |
| S18 | 热泉灼热 | `atlantis-vent-heat` | T3 | 热泉环境 | 持续掉血，需冷却 |
| S19 | 纳米修复 | `atlantis-nano-repair` | T4 | 纳米修复剂 | 持续修复 |
| S20 | 星际适应 | `atlantis-starnet-adapted` | T4 | 星际运输/补给 | 抗辐射、抗低温 |
| S21 | 硫磺毒气 | `atlantis-sulfur-poisoned` | T2 | 硫化氢雾 | 持续掉血 |
| S22 | 再生 | `atlantis-regeneration` | T4 | 生物凝胶/血清 | 持续回血 |

## 数量核对

| 类别 | 数量 |
|---|---|
| 天气 | 16 |
| 状态效果 | 22 |
| **合计** | **38** |

> 目标要求：天气 15+、状态/特效 20+，均超目标。
> 特效（Fx）复用原版 + 新增 8 个：`Fx.ventSteam` 变体、气泡、相位闪光、量子脉冲、
> 潮汐波、鱼雷水花、酸液腐蚀、孢子云。
