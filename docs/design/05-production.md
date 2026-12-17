# 05 · 开采 / 热泉 / 工厂与合成（168 项）

> 状态：设计稿，未实现。全部为亚特兰蒂斯玩家建筑。
> 默认 `placeableLiquid = true`；标「浮空」的需 `floating = true`。
> 配方格式：`输入 → 输出`，数量以单次产出一份为例，括号内为单次耗时（tick，60=1s）。
> 叠配方示例：`热泉能芯 = 硫化氢 + 海晶石 + 热泉/热泉浓缩炉`；每层都可追溯到 01/02 的资源。
> 原版物品（钛/硅/塑钢/相织布/巨浪合金/钍/孢子荚/爆炸化合物/石墨/煤等）通过 §K 星际补给终端获得。

## A. 采矿与钻头（22）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 / 数值 |
|---|---|---|---|---|---|
| M01 | 珊瑚墙矿机 | `atlantis-coral-wall-crafter` | WallCrafter | T0 | 贴墙采珊瑚，无电，速度≈原版崖壁破碎机 |
| M02 | 硫磺墙矿机 | `atlantis-sulfur-wall-crafter` | WallCrafter | T1 | 贴墙采硫磺，耗电 0.6 |
| M03 | 海晶墙矿机 | `atlantis-crystal-wall-crafter` | WallCrafter | T2 | 贴墙采粗海晶，耗电 1.0 |
| M04 | 墙矿粉碎机 | `atlantis-wall-macerator` | WallCrafter | T2 | 贴墙同时采两种墙矿，耗电 1.4 |
| M05 | 浅海矿机 | `atlantis-shallow-drill` | Drill | T0 | 机械钻级，2×2，水可放 |
| M06 | 海床钻机 | `atlantis-seabed-drill` | Drill | T1 | 介于机械钻/激光钻，2×2 |
| M07 | 深海钻机 | `atlantis-abyssal-drill` | Drill | T2 | 浮空，激光钻效率，耗电 1.2 |
| M08 | 渊压矿机 | `atlantis-pressure-drill` | Drill | T3 | 浮空，4×4，多矿种，耗电 3 |
| M09 | 热泉矿机 | `atlantis-vent-drill` | Drill | T2 | 热泉处加成，采硫/晶 |
| M10 | 矿脉抽取器 | `atlantis-vein-extractor` | Drill | T2 | 范围抽取，需冷媒液 |
| M11 | 晶簇采集器 | `atlantis-cluster-harvester` | Drill | T2 | 专采海底晶簇，富矿 |
| M12 | 磷酸盐采集器 | `atlantis-phosphate-harvester` | Drill | T1 | 采海底磷酸盐 |
| M13 | 铁锰结核吸取器 | `atlantis-nodule-collector` | Drill | T1 | 采深海铁锰结核 |
| M14 | 海沙抽吸机 | `atlantis-sand-sucker` | Drill | T0 | 采海沙，低耗 |
| M15 | 石英采掘机 | `atlantis-quartz-miner` | Drill | T1 | 采海床石英 |
| M16 | 遗迹挖掘机 | `atlantis-relic-excavator` | Drill | T3 | 采遗迹矿，产古代珊瑚化石/异星样本 |
| M17 | 孢子采集器 | `atlantis-spore-collector` | Drill | T3 | 采孢子矿（风险：受孢子攻击） |
| M18 | 海底铲运机 | `atlantis-seabed-scraper` | Drill | T1 | 低电耗、慢速采多种矿 |
| M19 | 磁选矿机 | `atlantis-magnetic-separator` | Drill | T2 | 采铁锰/钛，富集 |
| M20 | 深海矿脉泵 | `atlantis-abyssal-extractor` | Drill | T3 | 4×4 浮空，需能源 |
| M21 | 墙矿钻探机 | `atlantis-wall-borer` | WallCrafter | T2 | 墙矿 + 地矿两用，耗电 2 |
| M22 | 自动采集站 | `atlantis-auto-harvester` | Drill | T3 | 逻辑控制，自动选矿 |

## B. 泵、热泉与流体采集（20）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 / 数值 |
|---|---|---|---|---|---|
| P01 | 潮汐泵 | `atlantis-tidal-pump` | Pump | T0 | 抽海水 0.29/s |
| P02 | 潮汐泵（大） | `atlantis-tidal-pump-large` | Pump | T2 | 2×2，1.0/s |
| P03 | 深海抽水泵 | `atlantis-deep-pump` | Pump | T1 | 抽深层海水，0.4/s |
| P04 | 卤水汲取泵 | `atlantis-brine-pump` | Pump | T1 | 在卤水/涌泉处，0.6/s |
| P05 | 海底高压泵 | `atlantis-high-pressure-pump` | Pump | T3 | 耗电 1.5，2.4/s |
| P06 | 硫化氢收集器 | `atlantis-h2s-collector` | AttributeCrafter | T2 | 邻近热泉，**1 单位/s** |
| P07 | 硫化氢冷凝站 | `atlantis-h2s-condenser` | AttributeCrafter | T3 | 大型，1.8/s，需电 |
| P08 | 重水精馏塔 | `atlantis-heavy-water-still` | GenericCrafter | T2 | 卤水 → 重水 |
| P09 | 海水电解槽 | `atlantis-seawater-electrolyzer` | GenericCrafter | T1 | 海水 → 氧气/生物燃油 |
| P10 | 氯碱电解槽 | `atlantis-chlor-alkali-cell` | GenericCrafter | T1 | 海盐溶液 → 烧碱/氯气/氢(补给) |
| P11 | 气体压缩站 | `atlantis-gas-compressor` | GenericCrafter | T2 | 气体增压供管道/储存 |
| P12 | 气体分馏塔 | `atlantis-gas-fractionator` | GenericCrafter | T2 | 氦/氧/氮分离 |
| P13 | 硫磺收集器 | `atlantis-sulfur-condenser` | GenericCrafter | T1 | 热液区收集硫磺乳 |
| P14 | 蒸汽发生器 | `atlantis-steam-boiler` | GenericCrafter | T1 | 纯水+电 → 蒸汽 |
| P15 | 热泉冷凝器 | `atlantis-vent-condenser` | GenericCrafter | T2 | 热泉 → 热泉冷凝物 |
| P16 | 深海吸泥泵 | `atlantis-mud-pump` | Pump | T1 | 抽深海软泥 |
| P17 | 热液收集器 | `atlantis-hydrothermal-collector` | AttributeCrafter | T2 | 深海热液 → 硫磺/磷酸盐 |
| P18 | 液体分装站 | `atlantis-liquid-bottler` | GenericCrafter | T1 | 液体 → 瓶装/储存 |
| P19 | 热泉冷却循环器 | `atlantis-vent-cooler` | GenericCrafter | T3 | 热泉冷却液循环 |
| P20 | 卤水蒸发厂 | `atlantis-brine-evaporator` | GenericCrafter | T0 | 卤水 → 海盐 + 卤水浓缩 |

## C. 养殖、培育与采收（14）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| C01 | 珊瑚养殖场 | `atlantis-coral-farm` | AttributeCrafter | T0 | 浅海（珊瑚礁盘加成）→ 珊瑚 |
| C02 | 海藻养殖场 | `atlantis-kelp-farm` | AttributeCrafter | T0 | 海藻床加成 → 海藻 |
| C03 | 海藻收割机 | `atlantis-kelp-harvester` | GenericCrafter | T0 | 地图海藻田 → 海藻 |
| C04 | 海盐田 | `atlantis-salt-pan` | AttributeCrafter | T0 | 盐滩加成 → 海盐 |
| C05 | 盐田（电动） | `atlantis-salt-pan-electric` | AttributeCrafter | T1 | 无盐滩也可，耗电 |
| C06 | 生物培养舱 | `atlantis-culture-vat` | GenericCrafter | T1 | 培养液 → 生物胶/细胞 |
| C07 | 珊瑚育种站 | `atlantis-coral-breeder` | GenericCrafter | T1 | 珊瑚养殖胞+海藻 → 珊瑚 |
| C08 | 孢子农场 | `atlantis-spore-farm` | AttributeCrafter | T3 | 孢子区可控培养（风险） |
| C09 | 组织培养罐 | `atlantis-tissue-culture` | GenericCrafter | T2 | 培养生物材料 |
| C10 | 海藻液提取塔 | `atlantis-kelp-extractor` | GenericCrafter | T1 | 海藻 → 海藻原液 |
| C11 | 珊瑚粉碎机 | `atlantis-coral-crusher` | GenericCrafter | T0 | 珊瑚×2 → 珊瑚粉×1 |
| C12 | 硫磺粉碎机 | `atlantis-sulfur-crusher` | GenericCrafter | T0 | 硫磺×2 → 硫磺粉×1 |
| C13 | 海晶粉碎机 | `atlantis-crystal-crusher` | GenericCrafter | T2 | 海晶石×1 → 晶化粉末×2 |
| C14 | 生物样本实验室 | `atlantis-bio-lab` | GenericCrafter | T3 | 异星样本 → 研究数据/血清 |

## D. 冶炼与基础加工（28）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 / 数值 |
|---|---|---|---|---|---|
| S01 | 石灰窑 | `atlantis-lime-kiln` | GenericCrafter | T0 | 珊瑚粉×3 → 石灰×1（90t） |
| S02 | 玻璃配料炉 | `atlantis-glass-batch-mixer` | GenericCrafter | T1 | 海沙×2+石灰+纯碱 → 玻璃料×1 |
| S03 | 海玻璃熔炉 | `atlantis-sea-glass-furnace` | GenericCrafter | T1 | 玻璃料×2 → 海玻璃×1（60t） |
| S04 | 光学玻璃炉 | `atlantis-optical-glass-kiln` | GenericCrafter | T2 | 海玻璃×2+海床石英 → 光学玻璃 |
| S05 | 拉丝机 | `atlantis-glass-fiber-drawer` | GenericCrafter | T1 | 海玻璃×2 → 玻璃纤维 |
| S06 | 煅烧炉 | `atlantis-calciner` | GenericCrafter | T1 | 海盐×2+石灰 → 纯碱 |
| S07 | 硅晶炉 | `atlantis-silicon-kiln` | GenericCrafter | T1 | 海床石英×2+海盐 → 晶质硅×1（60t） |
| S08 | 单晶炉 | `atlantis-monocrystal-furnace` | GenericCrafter | T2 | 晶质硅×3 → 单晶硅×1（90t） |
| S09 | 海晶精炼炉 | `atlantis-crystal-refiner` | GenericCrafter | T1 | 粗海晶×2+催化剂液 → 海晶石×1 |
| S10 | 合金熔炉 | `atlantis-alloy-forge` | GenericCrafter | T2 | 钛海绵×2+珊瑚粉 → 钛合金×1 |
| S11 | 钢炉 | `atlantis-steel-furnace` | GenericCrafter | T2 | 煤(补给)×2+硫磺粉+珊瑚粉 → 深海钢 |
| S12 | 混凝土搅拌站 | `atlantis-concrete-mixer` | GenericCrafter | T1 | 碎珊瑚×2+石灰+海沙 → 珊瑚混凝土 |
| S13 | 强化搅拌站 | `atlantis-reinforced-concrete-mixer` | GenericCrafter | T2 | 珊瑚混凝土+海藻纤维 → 强化混凝土 |
| S14 | 钛海绵还原炉 | `atlantis-titanium-sponge-kiln` | GenericCrafter | T2 | 钛(补给)+硫磺+镁盐溶液 → 钛海绵 |
| S15 | 碳纤维纺丝机 | `atlantis-carbon-fiber-spinner` | GenericCrafter | T2 | 炭黑+聚合物树脂+煤(补给) → 碳纤维 |
| S16 | 纳米纤维机 | `atlantis-nanofiber-mill` | GenericCrafter | T3 | 碳纤维+玻璃纤维+海藻纤维 → 纳米纤维 |
| S17 | 装甲压制机 | `atlantis-armor-press` | GenericCrafter | T2 | 钛合金×2+深蓝聚合物+结构框架 → 深海装甲板 |
| S18 | 复合装甲叠层机 | `atlantis-composite-armor-laminator` | GenericCrafter | T3 | 深海装甲板×2+复合树脂+晶化粉末 → 复合装甲 |
| S19 | 陶瓷烧结炉 | `atlantis-ceramic-kiln` | GenericCrafter | T3 | 玻璃料+晶化粉末+磷 → 陶瓷装甲 |
| S20 | 蜂巢板挤塑机 | `atlantis-honeycomb-extruder` | GenericCrafter | T3 | 复合装甲+碳纤维+复合树脂 → 蜂巢板 |
| S21 | 压载石压制机 | `atlantis-ballast-press` | GenericCrafter | T1 | 碎珊瑚+深海软泥+珊瑚混凝土 → 压载石 |
| S22 | 钛泡沫烧结炉 | `atlantis-titanium-foam-kiln` | GenericCrafter | T2 | 钛海绵+发泡聚合物 → 钛泡沫 |
| S23 | 结构框架装配机 | `atlantis-frame-assembler` | GenericCrafter | T2 | 深海钢+钛合金+珊瑚混凝土 → 结构框架 |
| S24 | 晶格板编织机 | `atlantis-lattice-weaver` | GenericCrafter | T3 | 海晶石×2+纳米纤维 → 晶格板 |
| S25 | 晶格骨架装配机 | `atlantis-lattice-frame-assembler` | GenericCrafter | T3 | 晶格板+结构框架+海晶石 → 晶格骨架 |
| S26 | 记忆合金热处理炉 | `atlantis-memory-alloy-kiln` | GenericCrafter | T4 | 钛合金+相敏芯片 → 记忆合金 |
| S27 | 自修复凝胶釜 | `atlantis-self-heal-gel-vat` | GenericCrafter | T4 | 生物凝胶+记忆合金+纳米纤维 → 自修复凝胶 |
| S28 | 陆基砖窑 | `atlantis-land-brick-kiln` | GenericCrafter | T2 | 珊瑚混凝土+深海钢+强化混凝土 → 陆基砖 |

## E. 化工与聚合物（26）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| X01 | 硫酸合成器 | `atlantis-sulfuric-acid-plant` | GenericCrafter | T1 | 硫磺粉+海水+电 → 硫酸（液体） |
| X02 | 硝化床 | `atlantis-nitration-bed` | GenericCrafter | T1 | 深海软泥+海藻 → 硝石 |
| X03 | 硝酸塔 | `atlantis-nitric-tower` | GenericCrafter | T2 | 硝石+硫酸 → 硝酸 |
| X04 | 聚合物釜 | `atlantis-polymer-vat` | GenericCrafter | T1 | 硫化氢+海盐+电 → 聚合物树脂 |
| X05 | 树脂固化炉 | `atlantis-resin-curing-oven` | GenericCrafter | T2 | 聚合物树脂×2+催化剂液 → 深蓝聚合物 |
| X06 | 发泡机 | `atlantis-foamer` | GenericCrafter | T2 | 深蓝聚合物+溴+催化剂液 → 发泡聚合物 |
| X07 | 硫化机 | `atlantis-vulcanizer` | GenericCrafter | T1 | 海藻纤维+硫磺粉 → 橡胶 |
| X08 | 密封胶混合机 | `atlantis-sealant-mixer` | GenericCrafter | T2 | 橡胶+深蓝聚合物+溴 → 密封胶 |
| X09 | 复合树脂釜 | `atlantis-composite-resin-vat` | GenericCrafter | T2 | 聚合物树脂+玻璃纤维 → 复合树脂 |
| X10 | 聚酯反应釜 | `atlantis-polyester-reactor` | GenericCrafter | T2 | 玻璃纤维+树脂液+氨溶液 → 聚酯液 |
| X11 | 涂覆树脂配制器 | `atlantis-coating-resin-mixer` | GenericCrafter | T2 | 复合树脂+溴 → 涂覆树脂 |
| X12 | 胶黏剂配制器 | `atlantis-adhesive-mixer` | GenericCrafter | T1 | 聚合物树脂+珊瑚胶 → 胶黏剂 |
| X13 | 催化剂炉 | `atlantis-catalyst-kiln` | GenericCrafter | T2 | 硫化氢+珊瑚粉+电 → 催化剂液 |
| X14 | 溴提取塔 | `atlantis-bromine-extractor` | GenericCrafter | T2 | 浓卤水+酸液 → 溴 |
| X15 | 硝化棉厂 | `atlantis-nitrocellulose-plant` | GenericCrafter | T2 | 船用海藻纤维+硝酸/硫酸/水 → 硝化棉 |
| X16 | 电池电解厂 | `atlantis-battery-electrolyzer` | GenericCrafter | T2 | 石墨+酸液+水 → 电池组 |
| X17 | 电解槽（通用） | `atlantis-general-electrolyzer` | GenericCrafter | T1 | 分段电解：水→氧/氢，盐→氯/碱/氢 |
| X18 | 海水淡化器 | `atlantis-desalinator` | GenericCrafter | T1 | 海水 → 纯净水 |
| X19 | 脱水器 | `atlantis-dehydrator` | GenericCrafter | T1 | 液体脱水供后续干燥 |
| X20 | 蒸发结晶厂 | `atlantis-crystallizer` | GenericCrafter | T1 | 溶液 → 固体盐/结晶 |
| X21 | 酸液混合器 | `atlantis-acid-blender` | GenericCrafter | T1 | 硫酸+盐酸+硝化液 → 酸液 |
| X22 | 氢氟酸反应釜 | `atlantis-hf-reactor` | GenericCrafter | T2 | 硫酸+海床石英 → 氢氟酸 |
| X23 | 氨合成塔 | `atlantis-ammonia-synthesizer` | GenericCrafter | T2 | 氮(补给)+氢(补给+电) → 氨溶液 |
| X24 | 光刻胶调配器 | `atlantis-photoresist-mixer` | GenericCrafter | T2 | 聚合物树脂+感光剂+溶剂 → 光刻胶 |
| X25 | 洗涤液配制器 | `atlantis-wash-mixer` | GenericCrafter | T1 | 纯水+烧碱+表面活性剂 → 洗涤液 |
| X26 | 电子去膜液调配器 | `atlantis-strip-liquid-mixer` | GenericCrafter | T2 | 洗涤液+硫酸+氢氟酸 → 电子去膜液 |

## F. 电子与精密制造（20）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| E01 | 硅晶圆光刻机 | `atlantis-wafer-lithography` | GenericCrafter | T2 | 单晶硅+光刻胶 → 硅晶圆 |
| E02 | 压实机 | `atlantis-compactor` | GenericCrafter | T1 | 晶质硅粉/盐 → 压块（石墨化前置） |
| E03 | 逻辑核心装配线 | `atlantis-logic-core-line` | GenericCrafter | T2 | 硅晶圆×2+声呐晶片 → 逻辑核心 |
| E04 | 神经芯片培养器 | `atlantis-neural-chip-cultivator` | GenericCrafter | T3 | 硅晶圆+生物凝胶+声呐晶片 → 神经芯片 |
| E05 | 声呐阵列 | `atlantis-sonar-array` | GenericCrafter | T2 | 海晶石+晶质硅 → 声呐晶片 |
| E06 | 声呐晶体炉 | `atlantis-sonar-crystal-furnace` | GenericCrafter | T3 | 声呐晶片×2+海盐 → 声呐晶体 |
| E07 | 压电片压制机 | `atlantis-piezo-press` | GenericCrafter | T2 | 海晶石+晶质硅 → 压电晶片 |
| E08 | 光学晶体炉 | `atlantis-optical-crystal-furnace` | GenericCrafter | T3 | 光学玻璃×2+晶化粉末 → 光学晶体 |
| E09 | 激光晶体炉 | `atlantis-laser-crystal-furnace` | GenericCrafter | T3 | 光学晶体+磷+声呐晶体 → 激光晶体 |
| E10 | 量子点合成器 | `atlantis-quantum-dot-synthesizer` | GenericCrafter | T4 | 激光晶体+声呐晶体+晶化粉末 → 量子点 |
| E11 | 相敏芯片厂 | `atlantis-phase-chip-fab` | GenericCrafter | T4 | 量子点×2+相位织物(补给) → 相敏芯片 |
| E12 | 超导线圈绕制机 | `atlantis-superconductor-winder` | GenericCrafter | T4 | 相敏芯片+巨浪合金(补给)+深蓝聚合物 → 超导线圈 |
| E13 | 超导带压制机 | `atlantis-superconductor-tape-press` | GenericCrafter | T4 | 超导线圈+陶瓷装甲 → 超导带 |
| E14 | 电容芯卷绕机 | `atlantis-capacitor-winder` | GenericCrafter | T2 | 海晶石+晶化粉末+橡胶 → 电容芯 |
| E15 | 电池组组装机 | `atlantis-battery-pack-assembler` | GenericCrafter | T2 | 晶质硅+电池(补给)+橡胶 → 电池组 |
| E16 | 冷却芯制造机 | `atlantis-cooling-core-fab` | GenericCrafter | T2 | 冷媒液+海晶石+钛泡沫 → 冷却芯 |
| E17 | 热能电池组装机 | `atlantis-thermal-battery-assembler` | GenericCrafter | T3 | 热泉能粉+电池组+玻璃钢(补给) → 热能电池 |
| E18 | 传感器装配台 | `atlantis-sensor-assembler` | GenericCrafter | T2 | 压电晶片+晶质硅 → 传感器 |
| E19 | 雷达模块装配线 | `atlantis-radar-module-line` | GenericCrafter | T3 | 声呐晶片+逻辑核心+传感器 → 雷达模块 |
| E20 | 数据核心装配台 | `atlantis-data-core-assembler` | GenericCrafter | T4 | 逻辑核心+神经芯片+相敏芯片 → 数据核心 |

## G. 生物与医疗工厂（15）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| B01 | 生物胶提纯器 | `atlantis-bio-gel-refiner` | GenericCrafter | T1 | 珊瑚+硫磺+海藻 → 生物胶 |
| B02 | 生物凝胶合成釜 | `atlantis-biogel-vat` | GenericCrafter | T2 | 生物胶×2+海藻+电 → 生物凝胶 |
| B03 | 抗生素发酵罐 | `atlantis-antibiotic-fermenter` | GenericCrafter | T2 | 生物凝胶+海藻糖+荧光粉 → 抗生素 |
| B04 | 医疗包组装机 | `atlantis-medkit-assembler` | GenericCrafter | T2 | 生物胶+抗生素+海藻纤维 → 医疗包 |
| B05 | 毒素合成釜 | `atlantis-toxin-vat` | GenericCrafter | T2 | 海藻+磷酸盐+酸液 → 神经毒素 |
| B06 | 激素合成器 | `atlantis-hormone-synthesizer` | GenericCrafter | T2 | 硝石+磷酸盐+海藻 → 生长激素 |
| B07 | 血清提纯器 | `atlantis-serum-purifier` | GenericCrafter | T3 | 抗生素+生物凝胶+硫化氢 → 抗孢子血清 |
| B08 | 酶提取器 | `atlantis-enzyme-extractor` | GenericCrafter | T2 | 深海软泥×2+生物胶 → 深海酶 |
| B09 | 腐蚀酶反应器 | `atlantis-corrosive-enzyme-reactor` | GenericCrafter | T3 | 深海酶+硫磺粉+酸液 → 腐蚀酶 |
| B10 | 纳米修复剂配制机 | `atlantis-nano-repair-mixer` | GenericCrafter | T4 | 自修复凝胶+神经芯片+海藻糖 → 纳米修复剂 |
| B11 | 叶绿素提取器 | `atlantis-chlorophyll-extractor` | GenericCrafter | T1 | 海藻×2 → 叶绿素 |
| B12 | 藻胆蛋白提取器 | `atlantis-phycobilin-extractor` | GenericCrafter | T1 | 海藻×2+水 → 藻胆蛋白 |
| B13 | 荧光粉合成器 | `atlantis-phosphor-glow-mixer` | GenericCrafter | T2 | 磷+藻胆蛋白 → 荧光粉 |
| B14 | 海藻糖提取器 | `atlantis-trehalose-extractor` | GenericCrafter | T1 | 海藻×2+电 → 海藻糖 |
| B15 | 培养液合成器 | `atlantis-culture-broth-mixer` | GenericCrafter | T2 | 海水+生物胶+海藻糖 → 培养液 |

## H. 能源制造（16）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| N01 | 热泉浓缩炉 | `atlantis-vent-refiner` | AttributeCrafter | T3 | 硫化氢+海晶石+热泉 → 热泉能芯 |
| N02 | 能芯破碎机 | `atlantis-vent-core-crusher` | GenericCrafter | T3 | 热泉能芯 → 热泉能粉×2 |
| N03 | 热泉结晶器 | `atlantis-vent-crystallizer` | GenericCrafter | T3 | 热泉能芯+硫磺+热泉水 → 热泉结晶 |
| N04 | 燃料合成器 | `atlantis-fuel-synthesizer` | GenericCrafter | T3 | 热泉能粉+硫磺粉+深海软泥 → 地热燃料 |
| N05 | 高能燃料合成器 | `atlantis-high-energy-fuel-synth` | GenericCrafter | T3 | 重水+热泉能芯+酸液 → 高能燃料 |
| N06 | 燃料棒压制机 | `atlantis-fuel-rod-press` | GenericCrafter | T3 | 钍(补给)+热泉能粉+钛合金 → 燃料棒 |
| N07 | 聚变燃料合成器 | `atlantis-fusion-fuel-synth` | GenericCrafter | T4 | 重水+超导带+高能燃料 → 聚变燃料 |
| N08 | 等离子约束器 | `atlantis-plasma-containment` | GenericCrafter | T3 | 热泉结晶+光学晶体+电 → 等离子胞 |
| N09 | 氘化锂反应器 | `atlantis-lithium-deuteride-reactor` | GenericCrafter | T4 | 重水+海盐+钛海绵 → 氘化锂 |
| N10 | 曲率稳定器装配机 | `atlantis-curvature-stabilizer-assembler` | GenericCrafter | T4 | 量子点+记忆合金+超导带 → 曲率稳定器 |
| N11 | 反物质容器制造机 | `atlantis-antimatter-containment-fab` | GenericCrafter | T5 | 反物质水滴+超导带+曲率稳定器 → 反物质容器 |
| N12 | 星际燃料合成器 | `atlantis-starnet-fuel-synth` | GenericCrafter | T4 | 高能燃料+热泉能芯+聚变燃料 → 星际燃料 |
| N13 | 生物电池组装机 | `atlantis-bio-battery-assembler` | GenericCrafter | T1 | 海藻+磷+海藻糖 → 生物电池 |
| N14 | 地热燃料合成器 | `atlantis-geothermal-fuel-synth` | GenericCrafter | T2 | 热泉能粉+深海软泥 → 地热燃料 |
| N15 | 冷等离子体发生器 | `atlantis-cold-plasma-generator` | GenericCrafter | T4 | 等离子胞+超流氦 → 冷等离子体 |
| N16 | 超流氦液化器 | `atlantis-superfluid-helium-liquefier` | GenericCrafter | T4 | 重水+深冷液+超导带 → 超流氦 |

## I. 装配与高级制造（24）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| A01 | 相位晶化器 | `atlantis-phase-crystallizer` | GenericCrafter | T4 | 海晶石+声呐晶片+相位织物(补给) → 相位海晶 |
| A02 | 量子回旋加速器 | `atlantis-quantum-cyclotron` | GenericCrafter | T5 | 热泉能芯+相位海晶+巨浪合金(补给) → 反物质水滴 |
| A03 | 量子引擎装配台 | `atlantis-quantum-engine-assembler` | GenericCrafter | T5 | 反物质水滴+曲率稳定器+超导带 → 量子引擎核心 |
| A04 | 声呐芯片蚀刻机 | `atlantis-sonar-chip-etcher` | GenericCrafter | T3 | 声呐晶片+酸液+氢氟酸 → 声呐晶体（低成本路线） |
| A05 | 潮汐芯片贴片机 | `atlantis-tidal-chip-mounter` | GenericCrafter | T4 | 声呐晶体+神经芯片+压电晶片 → 潮汐芯片 |
| A06 | 星际合金熔炉 | `atlantis-starnet-alloy-forge` | GenericCrafter | T4 | 巨浪合金(补给)+深海装甲板+曲率稳定器 → 星际合金 |
| A07 | 星际补给箱组装机 | `atlantis-supply-crate-assembler` | GenericCrafter | T2 | 陆基砖/结构框架 + 逻辑核心 → 星际补给箱 |
| A08 | 信标制造机 | `atlantis-beacon-fab` | GenericCrafter | T2 | 逻辑核心+星际合金+声呐晶片 → 补给信标 |
| A09 | 鱼雷装配线 | `atlantis-torpedo-line` | GenericCrafter | T2 | 鱼雷燃料+自导模块+战斗部 → 鱼雷 |
| A10 | 深水炸弹装配线 | `atlantis-depth-charge-line` | GenericCrafter | T2 | 鱼雷战斗部+硫磺燃烧弹+橡胶 → 深水炸弹 |
| A11 | 弹丸压制机 | `atlantis-slug-press` | GenericCrafter | T1 | 珊瑚粉+海盐+石灰 → 珊瑚弹丸 |
| A12 | 弹药装配机 | `atlantis-ammo-assembler` | GenericCrafter | T2 | 海晶石+珊瑚弹丸 → 海晶弹芯 |
| A13 | 燃烧弹灌装机 | `atlantis-incendiary-filler` | GenericCrafter | T1 | 硫磺粉+磷+海藻纤维 → 硫磺燃烧弹 |
| A14 | 穿甲弹加工机 | `atlantis-armor-piercer-mill` | GenericCrafter | T3 | 海晶弹芯+钛合金+陶瓷装甲 → 穿甲弹 |
| A15 | 分裂弹装配机 | `atlantis-split-round-assembler` | GenericCrafter | T2 | 珊瑚弹丸+深蓝聚合物+声呐晶片 → 分裂弹 |
| A16 | 鱼雷燃料合成器 | `atlantis-torpedo-fuel-synth` | GenericCrafter | T2 | 硫化氢+酸液+深海酶 → 鱼雷燃料 |
| A17 | 自导模块装配线 | `atlantis-guidance-line` | GenericCrafter | T2 | 声呐晶片+压电晶片+逻辑核心 → 鱼雷自导模块 |
| A18 | 战斗部装配机 | `atlantis-warhead-assembler` | GenericCrafter | T2 | 海晶弹芯+爆炸化合物(补给)+硫磺 → 鱼雷战斗部 |
| A19 | 干扰弹发生器 | `atlantis-jammer-generator` | GenericCrafter | T3 | 声呐晶体+荧光粉+电磁线圈 → 声呐干扰弹 |
| A20 | 电磁弹线圈机 | `atlantis-emp-round-winder` | GenericCrafter | T4 | 电容芯×2+超导线圈 → 电磁弹 |
| A21 | 等离子弹灌装器 | `atlantis-plasma-round-filler` | GenericCrafter | T3 | 等离子胞+光学晶体+海晶石 → 等离子弹 |
| A22 | 相位弹合成器 | `atlantis-phase-round-synth` | GenericCrafter | T4 | 相位海晶+穿甲弹+相敏芯片 → 相位弹 |
| A23 | 反物质弹约束器 | `atlantis-antimatter-round-containment` | GenericCrafter | T5 | 反物质水滴+相位弹+反物质容器 → 反物质弹 |
| A24 | 火箭推进剂合成器 | `atlantis-rocket-propellant-synth` | GenericCrafter | T3 | 高能燃料+重水+冷媒液 → 火箭推进剂 |

## J. 陆基/敌方特产工厂（6，对应 09-land-content.md）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| K01 | 陆基套件装配线 | `atlantis-land-kit-line` | GenericCrafter | T3 | 陆基砖+结构框架+逻辑核心 → 陆基套件 |
| K02 | 星晶合成器 | `atlantis-star-crystal-synth` | GenericCrafter | T4 | 相位海晶+星际合金+热泉结晶 → 星晶 |
| K03 | 孢子滤芯制造机 | `atlantis-spore-filter-fab` | GenericCrafter | T2 | 生物胶+玻璃纤维+海晶石 → 孢子滤芯 |
| K04 | 改造刺激剂合成器 | `atlantis-terraform-stim-synth` | GenericCrafter | T3 | 生长激素+深海酶+磷酸盐 → 改造刺激剂 |
| K05 | 潮汐模块装配线 | `atlantis-tidal-module-line` | GenericCrafter | T3 | 压电晶片+海晶石+钛合金 → 潮汐模块 |
| K06 | Crux 重板压制机 | `atlantis-crux-plate-press` | GenericCrafter | T3 | 深海装甲板+硫磺粉+珊瑚混凝土 → Crux 重板 |

## K. 星际补给终端兑换清单（见 04 D09/D10）

> 终端不新增内容，此处列出它能兑换的原版材料与难度（每份需要本地产物 + 电力，
> 越高阶耗时越长）。用于中后期叠配方（见 01-items.md 关联用途）。

| 兑换物品 | 本地产物投入 | 电力 | 耗时 | 备注 |
|---|---|---|---|---|
| 铜 `copper` | 珊瑚×2 + 海晶石 | 1 | 60t | T1 起 |
| 铅 `lead` | 硫磺 + 海晶石 | 1 | 60t | T1 起 |
| 硅 `silicon` | 晶质硅×2 + 海晶石 | 2 | 120t | T2 起 |
| 石墨 `graphite` | 晶化粉末 + 硫磺 | 1 | 90t | T2 起 |
| 钛 `titanium` | 钛合金/锰结核 + 能量 | 2 | 150t | T2 起，中后期必需 |
| 钍 `thorium` | 热泉能粉 + 海晶石 | 3 | 180t | T3 起 |
| 塑钢 `plastanium` | 聚合物+海盐+能量 | 3 | 180t | T3 起 |
| 相织布 `phase-fabric` | 相位海晶 + 能量 | 4 | 240t | T4 起，高阶 |
| 巨浪合金 `surge-alloy` | 电容芯+超导带+能量 | 5 | 300t | T4 起，高阶 |
| 孢子荚 `spore-pod` | 生物胶 + 海藻 | 1 | 60t | T2 起（风险） |
| 爆炸化合物 `blast-compound` | 磷 + 硫磺 + 生物胶 | 2 | 120t | T2 起 |
| 煤 `coal` | 深海软泥 + 海藻 | 1 | 90t | T1 起 |
| 石油 `oil` | 深海软泥 + 聚合物 | 2 | 120t | T2 起 |
| 冷冻液 `cryofluid` | 冷媒液 + 纯净水 | 2 | 90t | T2 起 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 采矿与钻头 | 22 |
| B 泵、热泉与流体采集 | 20 |
| C 养殖、培育与采收 | 14 |
| D 冶炼与基础加工 | 28 |
| E 化工与聚合物 | 26 |
| F 电子与精密制造 | 20 |
| G 生物与医疗 | 15 |
| H 能源制造 | 16 |
| I 装配与高级制造 | 24 |
| J 陆基/敌方特产工厂 | 6 |
| **合计** | **191** |

> 备注：K 星际补给兑换清单为成品配方说明，不单列为内容条目。
> 本文件与 04（星际补给终端/星际运输站）有 2 项重叠，计入总数时只算一次。
