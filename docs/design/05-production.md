# 05 · 开采 / 热泉 / 工厂与合成（233 项）

> 状态：设计稿，未实现。全部为亚特兰蒂斯玩家建筑。
> 默认 `placeableLiquid = true`；标「浮空」的需 `floating = true`。
> 配方格式：`输入 → 输出`，括号内为单次耗时（tick，60=1s）。
> 所有物品名与 `01-items.md`（133 项）、流体名与 `02-liquids.md`（64 项）对应。
> 原版物品（钛/硅/塑钢/相织布/巨浪合金/钍/孢子荚/爆炸化合物/石墨/煤等）通过 §K 星际补给终端获得。

## 配方原则

- 不再有单一材料的逐级精炼链（已删除晶质硅、单晶硅、硅晶圆、电池、电容芯、超导线圈、超导带）。
- 工厂输出均为**至少两种不同中间材料的交叉配方**；同一中间资源分流到多条支线。
- 基础提纯（珊瑚→珊瑚粉、硫磺→硫磺粉、海藻→海藻纤维、海沙+石灰+纯碱→玻璃料）保留。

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
| P08 | 重水精馏塔 | `atlantis-heavy-water-still` | GenericCrafter | T2 | 卤水+硫磺 → 重水 |
| P09 | 海水电解槽 | `atlantis-seawater-electrolyzer` | GenericCrafter | T1 | 海水 → 氧气 |
| P10 | 氯碱电解槽 | `atlantis-chlor-alkali-cell` | GenericCrafter | T1 | 海盐溶液 → 烧碱+氯气 |
| P11 | 气体压缩站 | `atlantis-gas-compressor` | GenericCrafter | T2 | 气体增压供管道/储存 |
| P12 | 气体分馏塔 | `atlantis-gas-fractionator` | GenericCrafter | T2 | 氦/氧/氮分离 |
| P13 | 硫磺收集器 | `atlantis-sulfur-condenser` | GenericCrafter | T1 | 热液区收集硫磺乳 |
| P14 | 蒸汽发生器 | `atlantis-steam-boiler` | GenericCrafter | T1 | 纯净水+电 → 蒸汽 |
| P15 | 热泉冷凝器 | `atlantis-vent-condenser` | GenericCrafter | T2 | 热泉能芯+海玻璃 → 热泉冷凝物 |
| P16 | 深海吸泥泵 | `atlantis-mud-pump` | Pump | T1 | 抽深海软泥 |
| P17 | 热液收集器 | `atlantis-hydrothermal-collector` | AttributeCrafter | T2 | 深海热液 → 硫磺/磷酸盐 |
| P18 | 液体分装站 | `atlantis-liquid-bottler` | GenericCrafter | T1 | 液体 → 瓶装/储存 |
| P19 | 热泉冷却循环器 | `atlantis-vent-cooler` | GenericCrafter | T3 | 热泉冷却液循环 |
| P20 | 卤水蒸发厂 | `atlantis-brine-evaporator` | GenericCrafter | T0 | 卤水 → 海盐 + 浓卤水 |

## C. 养殖、培育与采收（14）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| C01 | 珊瑚养殖场 | `atlantis-coral-farm` | AttributeCrafter | T0 | 浅海（珊瑚礁盘加成）→ 珊瑚 |
| C02 | 海藻养殖场 | `atlantis-kelp-farm` | AttributeCrafter | T0 | 海藻床加成 → 海藻 |
| C03 | 海藻收割机 | `atlantis-kelp-harvester` | GenericCrafter | T0 | 地图海藻田 → 海藻 |
| C04 | 海盐田 | `atlantis-salt-pan` | AttributeCrafter | T0 | 盐滩加成 → 海盐 |
| C05 | 盐田（电动） | `atlantis-salt-pan-electric` | AttributeCrafter | T1 | 无盐滩也可，耗电 |
| C06 | 生物培养舱 | `atlantis-culture-vat` | GenericCrafter | T1 | 培养液 → 生物胶/生物凝胶 |
| C07 | 珊瑚育种站 | `atlantis-coral-breeder` | GenericCrafter | T1 | 海藻+海盐 → 珊瑚 |
| C08 | 孢子农场 | `atlantis-spore-farm` | AttributeCrafter | T3 | 孢子区可控培养（风险） |
| C09 | 组织培养罐 | `atlantis-tissue-culture` | GenericCrafter | T2 | 培养液 → 生物凝胶 |
| C10 | 海藻液提取塔 | `atlantis-kelp-extractor` | GenericCrafter | T1 | 海藻 → 海藻原液 |
| C11 | 珊瑚粉碎机 | `atlantis-coral-crusher` | GenericCrafter | T0 | 珊瑚×2 → 珊瑚粉×1 |
| C12 | 硫磺粉碎机 | `atlantis-sulfur-crusher` | GenericCrafter | T0 | 硫磺×2 → 硫磺粉×1 |
| C13 | 海晶粉碎机 | `atlantis-crystal-crusher` | GenericCrafter | T2 | 海晶石×1 → 晶化粉末×2 |
| C14 | 生物样本实验室 | `atlantis-bio-lab` | GenericCrafter | T3 | 异星样本 → 研究数据/血清 |

## D. 冶炼与基础加工（33）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 / 数值 |
|---|---|---|---|---|---|
| S01 | 石灰窑 | `atlantis-lime-kiln` | GenericCrafter | T0 | 珊瑚粉×3 → 石灰×1（90t） |
| S02 | 玻璃配料炉 | `atlantis-glass-batch-mixer` | GenericCrafter | T1 | 海沙×2+石灰+纯碱 → 玻璃料×1 |
| S03 | 海玻璃熔炉 | `atlantis-sea-glass-furnace` | GenericCrafter | T1 | 玻璃料×2 → 海玻璃×1（60t） |
| S04 | 光学玻璃炉 | `atlantis-optical-glass-kiln` | GenericCrafter | T2 | 海玻璃×2+海床石英 → 光学玻璃 |
| S05 | 拉丝机 | `atlantis-glass-fiber-drawer` | GenericCrafter | T1 | 海玻璃×2 → 玻璃纤维 |
| S06 | 煅烧炉 | `atlantis-calciner` | GenericCrafter | T1 | 海盐×2+石灰 → 纯碱 |
| S07 | 海晶精炼炉 | `atlantis-crystal-refiner` | GenericCrafter | T1 | 粗海晶×2+催化剂液 → 海晶石×1 |
| S08 | 合金熔炉 | `atlantis-alloy-forge` | GenericCrafter | T2 | 钛海绵×2+珊瑚粉+炭黑 → 钛合金×1 |
| S09 | 钢炉 | `atlantis-steel-furnace` | GenericCrafter | T2 | 煤(补给)×2+硫磺粉+珊瑚粉 → 深海钢 |
| S10 | 混凝土搅拌站 | `atlantis-concrete-mixer` | GenericCrafter | T1 | 碎珊瑚×2+石灰+海沙 → 珊瑚混凝土 |
| S11 | 强化搅拌站 | `atlantis-reinforced-concrete-mixer` | GenericCrafter | T2 | 珊瑚混凝土+海藻纤维 → 强化混凝土 |
| S12 | 钛海绵还原炉 | `atlantis-titanium-sponge-kiln` | GenericCrafter | T2 | 钛(补给)+硫磺+镁盐溶液 → 钛海绵 |
| S13 | 炭黑窑 | `atlantis-carbon-black-kiln` | GenericCrafter | T1 | 海藻+煤(补给)+海沙 → 炭黑 |
| S14 | 碳纤维纺丝机 | `atlantis-carbon-fiber-spinner` | GenericCrafter | T2 | 炭黑+聚合物树脂+煤(补给) → 碳纤维 |
| S15 | 纳米纤维机 | `atlantis-nanofiber-mill` | GenericCrafter | T3 | 碳纤维+玻璃纤维+海藻纤维 → 纳米纤维 |
| S16 | 装甲压制机 | `atlantis-armor-press` | GenericCrafter | T2 | 钛合金×2+深蓝聚合物+结构框架 → 深海装甲板 |
| S17 | 复合装甲叠层机 | `atlantis-composite-armor-laminator` | GenericCrafter | T3 | 深海装甲板×2+复合树脂+晶化粉末 → 复合装甲 |
| S18 | 陶瓷烧结炉 | `atlantis-ceramic-kiln` | GenericCrafter | T3 | 玻璃料+晶化粉末+磷 → 陶瓷装甲 |
| S19 | 蜂巢板挤塑机 | `atlantis-honeycomb-extruder` | GenericCrafter | T3 | 复合装甲+碳纤维+胶黏剂 → 蜂巢板 |
| S20 | 压载石压制机 | `atlantis-ballast-press` | GenericCrafter | T1 | 碎珊瑚+深海软泥+珊瑚混凝土 → 压载石 |
| S21 | 钛泡沫烧结炉 | `atlantis-titanium-foam-kiln` | GenericCrafter | T2 | 钛海绵+发泡聚合物+海沙 → 钛泡沫 |
| S22 | 结构框架装配机 | `atlantis-frame-assembler` | GenericCrafter | T2 | 深海钢+钛合金+珊瑚混凝土 → 结构框架 |
| S23 | 晶格板编织机 | `atlantis-lattice-weaver` | GenericCrafter | T3 | 海晶石+纳米纤维+玻璃纤维 → 晶格板 |
| S24 | 晶格骨架装配机 | `atlantis-lattice-frame-assembler` | GenericCrafter | T3 | 晶格板+结构框架+海晶石 → 晶格骨架 |
| S25 | 记忆合金热处理炉 | `atlantis-memory-alloy-kiln` | GenericCrafter | T4 | 钛合金+相敏芯片+磷 → 记忆合金 |
| S26 | 自修复凝胶釜 | `atlantis-self-heal-gel-vat` | GenericCrafter | T4 | 生物凝胶+纳米纤维+钛合金 → 自修复凝胶 |
| S27 | 陆基砖窑 | `atlantis-land-brick-kiln` | GenericCrafter | T2 | 珊瑚混凝土+深海钢+强化混凝土 → 陆基砖 |
| S28 | 胶黏剂配制器 | `atlantis-adhesive-mixer` | GenericCrafter | T2 | 聚合物树脂+珊瑚粉+溴 → 胶黏剂 |
| S29 | 棱镜研磨机 | `atlantis-crystal-prism-grinder` | GenericCrafter | T2 | 海晶石+光学玻璃+磷 → 海晶棱镜 |
| S30 | 海藻纤维机 | `atlantis-kelp-fiber-mill` | GenericCrafter | T0 | 海藻×2 → 海藻纤维×1 |
| S31 | 磷还原炉 | `atlantis-phosphor-furnace` | GenericCrafter | T1 | 深海磷酸盐×2+海沙+炭黑 → 磷×1 |
| S32 | 碎珊瑚筛选机 | `atlantis-coral-gravel-sifter` | GenericCrafter | T0 | 珊瑚×2 → 碎珊瑚×1 + 珊瑚粉×1 |
| S33 | 粗海晶清洗机 | `atlantis-raw-crystal-washer` | GenericCrafter | T1 | 粗海晶+海水 → 粗海晶（洗净，供精炼用） |

## E. 化工与聚合物（25）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| X01 | 硫酸合成器 | `atlantis-sulfuric-acid-plant` | GenericCrafter | T1 | 硫磺粉+海水+电 → 硫酸（液体） |
| X02 | 硝化床 | `atlantis-nitration-bed` | GenericCrafter | T1 | 深海软泥+海藻 → 硝石 |
| X03 | 硝酸塔 | `atlantis-nitric-tower` | GenericCrafter | T2 | 硝石+硫酸 → 硝酸 |
| X04 | 聚合物釜 | `atlantis-polymer-vat` | GenericCrafter | T1 | 硫化氢+海盐+电 → 聚合物树脂 |
| X05 | 树脂固化炉 | `atlantis-resin-curing-oven` | GenericCrafter | T2 | 聚合物树脂+催化剂液+硫磺粉 → 深蓝聚合物 |
| X06 | 发泡机 | `atlantis-foamer` | GenericCrafter | T2 | 深蓝聚合物+溴+催化剂液 → 发泡聚合物 |
| X07 | 硫化机 | `atlantis-vulcanizer` | GenericCrafter | T1 | 海藻纤维+硫磺粉+炭黑 → 橡胶 |
| X08 | 密封胶混合机 | `atlantis-sealant-mixer` | GenericCrafter | T2 | 橡胶+深蓝聚合物+溴 → 密封胶 |
| X09 | 复合树脂釜 | `atlantis-composite-resin-vat` | GenericCrafter | T2 | 聚合物树脂+玻璃纤维+海盐 → 复合树脂 |
| X10 | 聚酯反应釜 | `atlantis-polyester-reactor` | GenericCrafter | T2 | 玻璃纤维+树脂液+氨溶液 → 聚酯液 |
| X11 | 涂覆树脂配制器 | `atlantis-coating-resin-mixer` | GenericCrafter | T2 | 复合树脂+溴 → 涂覆树脂 |
| X12 | 催化剂炉 | `atlantis-catalyst-kiln` | GenericCrafter | T2 | 硫化氢+珊瑚粉+电 → 催化剂液 |
| X13 | 溴提取塔 | `atlantis-bromine-extractor` | GenericCrafter | T2 | 浓卤水+酸液 → 溴 |
| X14 | 蚀刻保护胶调配器 | `atlantis-etch-resist-mixer` | GenericCrafter | T2 | 聚合物树脂+荧光粉+海盐 → 蚀刻保护胶 |
| X15 | 通用电解槽 | `atlantis-general-electrolyzer` | GenericCrafter | T1 | 海盐溶液 → 烧碱+氯气 |
| X25 | 盐酸吸收塔 | `atlantis-hcl-absorber` | GenericCrafter | T1 | 氯气+海水 → 盐酸 |
| X16 | 海水淡化器 | `atlantis-desalinator` | GenericCrafter | T1 | 海水 → 纯净水 |
| X17 | 脱水器 | `atlantis-dehydrator` | GenericCrafter | T1 | 液体脱水供后续干燥 |
| X18 | 蒸发结晶厂 | `atlantis-crystallizer` | GenericCrafter | T1 | 溶液 → 固体盐/结晶 |
| X19 | 酸液混合器 | `atlantis-acid-blender` | GenericCrafter | T1 | 硫酸+盐酸+硝酸 → 酸液 |
| X20 | 氢氟酸反应釜 | `atlantis-hf-reactor` | GenericCrafter | T2 | 硫酸+海床石英 → 氢氟酸 |
| X21 | 氨合成塔 | `atlantis-ammonia-synthesizer` | GenericCrafter | T2 | 氮(补给)+氢(补给+电) → 氨溶液 |
| X22 | 洗涤液配制器 | `atlantis-wash-mixer` | GenericCrafter | T1 | 纯净水+烧碱+珊瑚粉 → 洗涤液 |
| X23 | 电子去膜液调配器 | `atlantis-strip-liquid-mixer` | GenericCrafter | T2 | 洗涤液+硫酸+氢氟酸 → 电子去膜液 |
| X24 | 硝化棉厂 | `atlantis-nitrocellulose-plant` | GenericCrafter | T2 | 海藻纤维+硝酸+硫酸 → 硝化棉 |

## F. 电子与精密制造（15）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| E01 | 逻辑核心装配线 | `atlantis-logic-core-line` | GenericCrafter | T2 | 海晶石+声呐晶片+磷 → 逻辑核心 |
| E02 | 声呐阵列 | `atlantis-sonar-array` | GenericCrafter | T2 | 海晶石+海床石英+海藻纤维 → 声呐晶片 |
| E03 | 声呐核心封装机 | `atlantis-sonar-core-packager` | GenericCrafter | T2 | 声呐晶片+逻辑核心+海藻纤维 → 声呐核心 |
| E04 | 声呐晶体炉 | `atlantis-sonar-crystal-furnace` | GenericCrafter | T3 | 声呐晶片+海晶棱镜+海盐 → 声呐晶体 |
| E05 | 压电片压制机 | `atlantis-piezo-press` | GenericCrafter | T2 | 海晶石+海藻纤维+海床石英 → 压电晶片 |
| E06 | 光学晶体炉 | `atlantis-optical-crystal-furnace` | GenericCrafter | T3 | 光学玻璃+晶化粉末+海晶棱镜 → 光学晶体 |
| E07 | 激光晶体炉 | `atlantis-laser-crystal-furnace` | GenericCrafter | T3 | 光学晶体+磷+热泉结晶 → 激光晶体 |
| E08 | 量子点合成器 | `atlantis-quantum-dot-synthesizer` | GenericCrafter | T4 | 激光晶体+声呐晶体+晶化粉末 → 量子点 |
| E09 | 相敏芯片厂 | `atlantis-phase-chip-fab` | GenericCrafter | T4 | 量子点+相位织物(补给)+神经晶体 → 相敏芯片 |
| E10 | 神经晶体生长炉 | `atlantis-neural-crystal-grower` | GenericCrafter | T3 | 生物凝胶+磷+海晶石 → 神经晶体 |
| E11 | 神经芯片培养器 | `atlantis-neural-chip-cultivator` | GenericCrafter | T3 | 神经晶体+生物凝胶+海藻纤维 → 神经芯片 |
| E12 | 海晶电容卷绕机 | `atlantis-crystal-capacitor-winder` | GenericCrafter | T3 | 海晶石+海藻纤维+酸液 → 海晶电容 |
| E13 | 冷却芯制造机 | `atlantis-cooling-core-fab` | GenericCrafter | T2 | 冷媒液+海晶石+钛泡沫 → 冷却芯 |
| E14 | 相位晶体炉 | `atlantis-phase-gem-furnace` | GenericCrafter | T4 | 相位海晶+声呐晶体+晶格板 → 相位晶体 |
| E15 | 量子海晶合成器 | `atlantis-quantum-crystal-synth` | GenericCrafter | T5 | 激光晶体+声呐晶体+晶格板 → 量子海晶 |

## G. 生物与医疗工厂（16）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| B01 | 生物胶提纯器 | `atlantis-bio-gel-refiner` | GenericCrafter | T1 | 珊瑚+硫磺+海藻 → 生物胶 |
| B02 | 生物凝胶合成釜 | `atlantis-biogel-vat` | GenericCrafter | T2 | 生物胶+海藻+叶绿素 → 生物凝胶 |
| B03 | 抗生素发酵罐 | `atlantis-antibiotic-fermenter` | GenericCrafter | T2 | 生物凝胶+海藻糖+荧光粉 → 抗生素 |
| B04 | 医疗包组装机 | `atlantis-medkit-assembler` | GenericCrafter | T2 | 生物胶+抗生素+海藻纤维 → 医疗包 |
| B05 | 毒素合成釜 | `atlantis-toxin-vat` | GenericCrafter | T2 | 海藻+磷酸盐+酸液 → 神经毒素 |
| B06 | 激素合成器 | `atlantis-hormone-synthesizer` | GenericCrafter | T2 | 硝石+磷酸盐+海藻 → 生长激素 |
| B07 | 血清提纯器 | `atlantis-serum-purifier` | GenericCrafter | T3 | 抗生素+生物凝胶+硫化氢 → 抗孢子血清 |
| B08 | 酶提取器 | `atlantis-enzyme-extractor` | GenericCrafter | T2 | 深海软泥+生物胶+海藻 → 深海酶 |
| B09 | 腐蚀酶反应器 | `atlantis-corrosive-enzyme-reactor` | GenericCrafter | T3 | 深海酶+硫磺粉+酸液 → 腐蚀酶 |
| B10 | 纳米修复剂配制机 | `atlantis-nano-repair-mixer` | GenericCrafter | T4 | 自修复凝胶+神经芯片+海藻糖 → 纳米修复剂 |
| B11 | 叶绿素提取器 | `atlantis-chlorophyll-extractor` | GenericCrafter | T1 | 海藻 → 叶绿素 |
| B12 | 藻胆蛋白提取器 | `atlantis-phycobilin-extractor` | GenericCrafter | T1 | 海藻+水 → 藻胆蛋白 |
| B13 | 荧光粉合成器 | `atlantis-phosphor-glow-mixer` | GenericCrafter | T2 | 磷+藻胆蛋白+叶绿素 → 荧光粉 |
| B14 | 海藻糖提取器 | `atlantis-trehalose-extractor` | GenericCrafter | T1 | 海藻+电 → 海藻糖 |
| B15 | 培养液合成器 | `atlantis-culture-broth-mixer` | GenericCrafter | T2 | 海水(液)+生物胶+海藻糖 → 培养液 |
| B16 | 神经培养液配比器 | `atlantis-neural-medium-mixer` | GenericCrafter | T3 | 培养液+生物凝胶+神经毒素 → 神经培养液 |

## H. 能源制造（15）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| N01 | 热泉浓缩炉 | `atlantis-vent-refiner` | AttributeCrafter | T3 | 硫化氢+海晶石+热泉 → 热泉能芯 |
| N02 | 能芯破碎机 | `atlantis-vent-core-crusher` | GenericCrafter | T3 | 热泉能芯 → 热泉能粉×2 |
| N03 | 热泉结晶器 | `atlantis-vent-crystallizer` | GenericCrafter | T3 | 热泉能芯+硫磺+热泉水 → 热泉结晶 |
| N04 | 燃料合成器 | `atlantis-fuel-synthesizer` | GenericCrafter | T3 | 热泉能粉+硫磺粉+深海软泥 → 地热燃料 |
| N05 | 高能燃料合成器 | `atlantis-high-energy-fuel-synth` | GenericCrafter | T3 | 重水+热泉能芯+酸液 → 高能燃料 |
| N06 | 燃料棒压制机 | `atlantis-fuel-rod-press` | GenericCrafter | T3 | 钍(补给)+热泉能粉+钛合金 → 燃料棒 |
| N07 | 聚变燃料合成器 | `atlantis-fusion-fuel-synth` | GenericCrafter | T4 | 重水+高能燃料+氘化锂 → 聚变燃料 |
| N08 | 等离子约束器 | `atlantis-plasma-containment` | GenericCrafter | T3 | 热泉结晶+光学晶体+电 → 等离子胞 |
| N09 | 氘化锂反应器 | `atlantis-lithium-deuteride-reactor` | GenericCrafter | T4 | 重水+海盐+钛海绵 → 氘化锂 |
| N10 | 曲率稳定器装配机 | `atlantis-curvature-stabilizer-assembler` | GenericCrafter | T4 | 量子点+记忆合金+相位晶体 → 曲率稳定器 |
| N11 | 反物质容器制造机 | `atlantis-antimatter-containment-fab` | GenericCrafter | T5 | 反物质水滴+相位晶体+曲率稳定器 → 反物质容器 |
| N12 | 星际燃料合成器 | `atlantis-starnet-fuel-synth` | GenericCrafter | T4 | 高能燃料+热泉能芯+聚变燃料 → 星际燃料 |
| N13 | 冷等离子体发生器 | `atlantis-cold-plasma-generator` | GenericCrafter | T4 | 等离子胞+超流氦 → 冷等离子体 |
| N14 | 超流氦液化器 | `atlantis-superfluid-helium-liquefier` | GenericCrafter | T4 | 重水+深冷液+相位晶体 → 超流氦 |
| N15 | 热泉冷却液循环器 | `atlantis-vent-coolant-cycler` | GenericCrafter | T3 | 导热液+热泉能粉 → 热泉冷却液 |

## I. 装配与高级制造（24）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| A01 | 相位晶化器 | `atlantis-phase-crystallizer` | GenericCrafter | T4 | 海晶石+声呐晶片+相位织物(补给) → 相位海晶 |
| A02 | 量子回旋加速器 | `atlantis-quantum-cyclotron` | GenericCrafter | T5 | 热泉能芯+相位海晶+巨浪合金(补给) → 反物质水滴 |
| A03 | 量子引擎装配台 | `atlantis-quantum-engine-assembler` | GenericCrafter | T5 | 反物质水滴+曲率稳定器+相敏芯片+星际合金 → 量子引擎核心 |
| A04 | 声呐芯片蚀刻机 | `atlantis-sonar-chip-etcher` | GenericCrafter | T3 | 声呐晶片+酸液+氢氟酸 → 声呐晶体（低成本路线） |
| A05 | 潮汐芯片贴片机 | `atlantis-tidal-chip-mounter` | GenericCrafter | T4 | 声呐晶体+神经芯片+压电晶片 → 潮汐芯片 |
| A06 | 星际合金熔炉 | `atlantis-starnet-alloy-forge` | GenericCrafter | T4 | 巨浪合金(补给)+深海装甲板+曲率稳定器 → 星际合金 |
| A07 | 星际补给箱组装机 | `atlantis-supply-crate-assembler` | GenericCrafter | T2 | 陆基砖+结构框架+逻辑核心 → 星际补给箱 |
| A08 | 信标制造机 | `atlantis-beacon-fab` | GenericCrafter | T2 | 逻辑核心+星际合金+声呐核心 → 补给信标 |
| A09 | 鱼雷装配线 | `atlantis-torpedo-line` | GenericCrafter | T2 | 鱼雷燃料+自导模块+战斗部 → 鱼雷 |
| A10 | 深水炸弹装配线 | `atlantis-depth-charge-line` | GenericCrafter | T2 | 鱼雷战斗部+硫磺燃烧弹+橡胶 → 深水炸弹 |
| A11 | 弹丸压制机 | `atlantis-slug-press` | GenericCrafter | T1 | 珊瑚粉+海盐+石灰 → 珊瑚弹丸 |
| A12 | 弹药装配机 | `atlantis-ammo-assembler` | GenericCrafter | T2 | 海晶石+珊瑚弹丸+磷 → 海晶弹芯 |
| A13 | 燃烧弹灌装机 | `atlantis-incendiary-filler` | GenericCrafter | T1 | 硫磺粉+磷+海藻纤维 → 硫磺燃烧弹 |
| A14 | 穿甲弹加工机 | `atlantis-armor-piercer-mill` | GenericCrafter | T3 | 海晶弹芯+钛合金+陶瓷装甲 → 穿甲弹 |
| A15 | 分裂弹装配机 | `atlantis-split-round-assembler` | GenericCrafter | T2 | 珊瑚弹丸+深蓝聚合物+声呐晶片 → 分裂弹 |
| A16 | 鱼雷燃料合成器 | `atlantis-torpedo-fuel-synth` | GenericCrafter | T2 | 硫化氢+酸液+深海酶 → 鱼雷燃料 |
| A17 | 自导模块装配线 | `atlantis-guidance-line` | GenericCrafter | T2 | 声呐核心+压电晶片+逻辑核心 → 鱼雷自导模块 |
| A18 | 战斗部装配机 | `atlantis-warhead-assembler` | GenericCrafter | T2 | 海晶弹芯+爆炸化合物(补给)+硫磺 → 鱼雷战斗部 |
| A19 | 干扰弹发生器 | `atlantis-jammer-generator` | GenericCrafter | T3 | 声呐晶体+荧光粉+海晶电容 → 声呐干扰弹 |
| A20 | 电磁弹线圈机 | `atlantis-emp-round-winder` | GenericCrafter | T4 | 海晶电容×2+相位晶体 → 电磁弹 |
| A21 | 等离子弹灌装器 | `atlantis-plasma-round-filler` | GenericCrafter | T3 | 等离子胞+光学晶体+海晶石 → 等离子弹 |
| A22 | 相位弹合成器 | `atlantis-phase-round-synth` | GenericCrafter | T4 | 相位晶体+穿甲弹+相敏芯片 → 相位弹 |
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

## K. 剧情设施（4）

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 说明 |
|---|---|---|---|---|---|
| Q01 | 遗迹修复台 | `atlantis-relic-restorer` | GenericCrafter | T4 | 古代珊瑚化石+失落文明碑文+量子引擎核心 → 亚特兰蒂斯圣物 |
| Q02 | 星图解码器 | `atlantis-starchart-decoder` | GenericCrafter | T3 | 失落文明碑文+异星样本+逻辑核心 → 星图 |
| Q03 | 废墟回收站 | `atlantis-wreck-salvager` | GenericCrafter | T4 | Boss 掉落/废墟 → 核心机碎片 |
| Q04 | 指挥中心 | `atlantis-command-center` | GenericCrafter | T4 | 核心机碎片+星图+潮汐芯片 → 反攻计划书 |

## M. 流体车间（39）

> 本节对应 02-liquids.md 中各流体的产出建筑，补全流体链。

| 编号 | 名称 | 内部名 | 参考类 | 阶段 | 配方 |
|---|---|---|---|---|---|
| F01 | 反渗透器 | `atlantis-reverse-osmosis` | GenericCrafter | T0 | 海水 → 纯净水 |
| F02 | 卤水浓缩器 | `atlantis-brine-concentrator` | GenericCrafter | T1 | 卤水 → 浓卤水 |
| F03 | 溶盐池 | `atlantis-salt-dissolver` | GenericCrafter | T0 | 海盐+海水 → 海盐溶液 |
| F04 | 镁提取器 | `atlantis-magnesium-extractor` | GenericCrafter | T1 | 卤水 → 镁盐溶液 |
| F05 | 氯碱吸收塔 | `atlantis-chlor-alkali-absorber` | GenericCrafter | T1 | 氯气+烧碱 → 次氯酸钠 |
| F06 | 海藻压榨机 | `atlantis-kelp-press` | GenericCrafter | T0 | 海藻 → 海藻原液 |
| F39 | 海藻提取塔 | `atlantis-kelp-extract-tower` | GenericCrafter | T1 | 海藻原液+海水 → 海藻提取液 |
| F07 | 生物胶溶解器 | `atlantis-bio-gel-dissolver` | GenericCrafter | T1 | 生物胶+纯净水 → 生物胶液 |
| F08 | 生物燃油精炼器 | `atlantis-biofuel-refiner` | GenericCrafter | T1 | 海藻+深海酶 → 生物燃油 |
| F09 | 酶溶解器 | `atlantis-enzyme-dissolver` | GenericCrafter | T2 | 深海酶+海水 → 深海酶液 |
| F10 | 珊瑚胶熬制器 | `atlantis-coral-glue-cooker` | GenericCrafter | T1 | 珊瑚粉+海藻原液 → 珊瑚胶 |
| F11 | 孢子培养器 | `atlantis-spore-culture-vat` | GenericCrafter | T2 | 异星样本+培养液+硫磺 → 孢子培养液 |
| F12 | 生物柴油酯化器 | `atlantis-biodiesel-esterifier` | GenericCrafter | T2 | 生物燃油+烧碱 → 生物柴油 |
| F13 | 树脂溶解器 | `atlantis-resin-dissolver` | GenericCrafter | T1 | 聚合物树脂+海水 → 树脂液 |
| F14 | 聚合物熔融器 | `atlantis-polymer-melter` | GenericCrafter | T2 | 深蓝聚合物+电 → 熔融聚合物 |
| F15 | 冷媒合成器 | `atlantis-coolant-mixer` | GenericCrafter | T2 | 海盐+海晶石+电 → 冷媒液 |
| F16 | 深冷器 | `atlantis-cryo-cooler` | GenericCrafter | T3 | 冷媒液+冷冻液(补给) → 深冷液 |
| F17 | 导热液配制器 | `atlantis-thermal-fluid-mixer` | GenericCrafter | T2 | 卤水+深海软泥 → 导热液 |
| F18 | 相变冷却剂配制器 | `atlantis-phase-change-coolant-mixer` | GenericCrafter | T3 | 冷媒液+氢氟酸+陶瓷装甲 → 相变冷却剂 |
| F19 | 沼气发酵罐 | `atlantis-biogas-digester` | GenericCrafter | T1 | 海藻+深海软泥 → 藻源甲烷 |
| F20 | 电解水机 | `atlantis-water-electrolyzer` | GenericCrafter | T1 | 纯净水+电 → 氧气 |
| F21 | 氦提取器 | `atlantis-helium-extractor` | GenericCrafter | T2 | 重水+地热蒸汽 → 氦气 |
| F22 | 重水电解塔 | `atlantis-heavy-water-electrolyzer` | GenericCrafter | T3 | 重水+电 → 氘气 |
| F23 | 水煤气反应炉 | `atlantis-syngas-reactor` | GenericCrafter | T2 | 煤(补给)+蒸汽 → 水煤气 |
| F24 | 保护气配制器 | `atlantis-shielding-gas-mixer` | GenericCrafter | T2 | 氮(补给)+氦气 → 惰性保护气 |
| F25 | 臭氧发生器 | `atlantis-ozone-generator` | GenericCrafter | T2 | 氧气+电 → 臭氧气 |
| F26 | 地热井 | `atlantis-geothermal-well` | AttributeCrafter | T2 | 热泉+导热液 → 地热蒸汽 |
| F27 | 高能燃料液化器 | `atlantis-high-energy-fuel-liquefier` | GenericCrafter | T3 | 高能燃料+冷媒液 → 高能燃料液 |
| F28 | 核燃料溶解器 | `atlantis-nuclear-fuel-dissolver` | GenericCrafter | T3 | 燃料棒+硫酸 → 核燃料液 |
| F29 | 聚变燃料液化器 | `atlantis-fusion-fuel-liquefier` | GenericCrafter | T4 | 聚变燃料+深冷液 → 聚变燃料液 |
| F30 | 等离子燃料注入器 | `atlantis-plasma-fuel-injector` | GenericCrafter | T3 | 等离子胞+硫化氢 → 等离子燃料 |
| F31 | 推进液合成器 | `atlantis-propellant-synth` | GenericCrafter | T4 | 火箭推进剂+星际燃料+冷等离子体 → 星际推进液 |
| F32 | 推进液配制器 | `atlantis-torpedo-propellant-mixer` | GenericCrafter | T2 | 硫化氢+酸液+生物燃油 → 鱼雷推进液 |
| F33 | 热泉熔融器 | `atlantis-vent-melter` | AttributeCrafter | T3 | 热泉能粉+深海软泥 → 热泉熔融物 |
| F34 | 量子液稳定器 | `atlantis-quantum-fluid-stabilizer` | GenericCrafter | T5 | 量子海晶+量子点+超流氦 → 量子液 |
| F35 | 相位液调制器 | `atlantis-phase-fluid-modulator` | GenericCrafter | T4 | 相位海晶+量子液+催化剂液 → 相位液 |
| F36 | 反物质容器稳定器 | `atlantis-antimatter-fluid-stabilizer` | GenericCrafter | T5 | 反物质水滴+量子液 → 反物质液 |
| F37 | 曲率液注入器 | `atlantis-curvature-fluid-injector` | GenericCrafter | T5 | 曲率稳定器+反物质液 → 曲率液 |
| F38 | 圣物萃取器 | `atlantis-relic-extractor` | GenericCrafter | T5 | 亚特兰蒂斯圣物+相位液 → 圣物液 |

## L. 星际补给终端兑换清单（见 04 D09/D10）

> 终端不新增内容，列出它能兑换的原版材料与难度（每份需要本地产物 + 电力，
> 越高阶耗时越长）。用于中后期叠配方（见 01-items.md 关联用途）。

| 兑换物品 | 本地产物投入 | 电力 | 耗时 | 备注 |
|---|---|---|---|---|
| 铜 `copper` | 珊瑚×2 + 海晶石 | 1 | 60t | T1 起 |
| 铅 `lead` | 硫磺 + 海晶石 | 1 | 60t | T1 起 |
| 硅 `silicon` | 海床石英×2 + 海盐 | 2 | 120t | T2 起 |
| 石墨 `graphite` | 晶化粉末 + 硫磺 | 1 | 90t | T2 起 |
| 钛 `titanium` | 铁锰结核 + 海晶石 | 2 | 150t | T2 起，中后期必需 |
| 钍 `thorium` | 热泉能粉 + 海晶石 | 3 | 180t | T3 起 |
| 塑钢 `plastanium` | 聚合物树脂 + 海盐 | 3 | 180t | T3 起 |
| 相织布 `phase-fabric` | 相位海晶 + 能量 | 4 | 240t | T4 起，高阶 |
| 巨浪合金 `surge-alloy` | 海晶电容 + 相位晶体 | 5 | 300t | T4 起，高阶 |
| 孢子荚 `spore-pod` | 生物胶 + 海藻 | 1 | 60t | T2 起（风险） |
| 爆炸化合物 `blast-compound` | 磷 + 硫磺 + 生物胶 | 2 | 120t | T2 起 |
| 煤 `coal` | 深海软泥 + 海藻 | 1 | 90t | T1 起 |
| 石油 `oil` | 深海软泥 + 聚合物树脂 | 2 | 120t | T2 起 |
| 冷冻液 `cryofluid` | 冷媒液 + 纯净水 | 2 | 90t | T2 起 |

## 数量核对

| 类别 | 数量 |
|---|---|
| A 采矿与钻头 | 22 |
| B 泵、热泉与流体采集 | 20 |
| C 养殖、培育与采收 | 14 |
| D 冶炼与基础加工 | 33 |
| E 化工与聚合物 | 25 |
| F 电子与精密制造 | 15 |
| G 生物与医疗 | 16 |
| H 能源制造 | 15 |
| I 装配与高级制造 | 24 |
| J 陆基/敌方特产工厂 | 6 |
| K 剧情设施 | 4 |
| M 流体车间 | 39 |
| **合计** | **233** |

> 备注：K 星际补给兑换清单为成品配方说明，不单列为内容条目。
> 本文件与 04（星际补给终端/星际运输站）有 2 项重叠，计入总数时只算一次。
