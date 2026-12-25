# 亚特兰蒂斯 (Atlantis)

Mindustry 模组 —— Java 版（Java / JVM mod）。

- 内部名称：`atlantis`
- 主类：`atlantis.AtlantisMod`
- 最低游戏版本：160.3
- 版本：0.3.0

## 新内容（0.3.0）

- **亚特兰蒂斯星球**：新的星球 `atlantis-ocean`，起始区块「潮汐浅滩」，科技树独立；
  赛普罗的极速行星发射器可发射到亚特兰蒂斯。
- **空间站物流**：赛普罗侧与亚特兰蒂斯侧各有「发射器 / 投递器 / 接收器」三种方块，
  可跨星球传送载荷、物品与流体（只做物流，不做交易）。
- **涨落潮**：世界处理器 `setflag atlantis-tide 1` 开启，水边陆地会随周期被淹/退去；
  与地形不匹配的浮空/水下建筑会快速掉血。
- **海洋地形**：海床地面自带地形纹理 + 半透明水层；新增 4 种陆地地面与 5 种陆地矿。

## 阵营队伍

| 队伍 | 颜色 | 队伍号 | 关系 | 内部名 |
|---|---|---|---|---|
| 玩家·原住民 | 浅蓝 `7fd8ff` | 252 | 玩家 | `atlantis-native` |
| 反叛军 | 深蓝 `2448b8` | 253 | 敌方 | `atlantis-rebel` |
| 孢子 | 紫色 `a35bd6` | 254 | 敌方 | `atlantis-spore` |
| 突弥尔 | 黄色 | 原版黄色队伍 | 友方 | — |
| 原版红方（Crux） | 红色 | 原版队伍 2 | 敌方 | — |

占用 252–254 高编号槽位，避开原版 0–6 和其它模组常用的低号段；
255 留给原版 coreCapture 标记，未占用。注册入口：`src/atlantis/world/AtlantisTeams.java`。

## 目录结构

```
mod.hjson                 # 模组元数据
build.gradle.kts          # 构建脚本（结构来自官方 Java 模组模板）
gradlew / gradlew.bat     # Gradle Wrapper
gradle/wrapper/           # Wrapper 配置与 jar
src/atlantis/             # Java 源码
  AtlantisMod.java        # 主类：生命周期入口
  content/                # 内容注册（物品、方块、单位……）
  world/                  # 世界/阵营逻辑（预留）
  ui/                     # 界面（预留）
  util/                   # 工具类（预留）
assets/                   # 打包进模组的资源
  sprites/                # 贴图（32 位 RGBA PNG，按模组名加前缀）
  bundles/                # 本地化文本 (bundle.properties)
  maps/                   # 地图
  scripts/                # JS 脚本（预留）
.github/workflows/        # GitHub Actions：自动构建 & 发布
```

## 构建

- **GitHub Actions**：push 后自动构建，产物在 Actions 的 Artifacts 中；
  发布 Release 时自动把 `Atlantis.jar` 上传到 Release 资产。
- 本地桌面测试：`./gradlew jar`（需要 JDK 17；产物仅桌面可运行）。
- 本地全平台 jar：`ANDROID_HOME=<SDK路径> ./gradlew deploy`（需要 d8）。

## 说明

Java 模组打包成 jar 后，`mod.hjson`、编译后的 class 与 `assets/` 下的
`sprites/`、`bundles/`、`maps/` 等会平铺到 jar 根目录（由 `build.gradle.kts`
里的 `tasks.jar` 处理），游戏读取时自动识别。
