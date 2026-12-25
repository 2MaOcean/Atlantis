package atlantis.content;

import arc.util.Log;

/**
 * 亚特兰蒂斯全部内容的统一注册入口。
 *
 * 顺序很重要：
 *   1. 先建物品与流体（其它建筑引用它们）
 *   2. 再建地形/矿（引用物品）
 *   3. 再建建筑（引用物品、流体、地形属性）
 *   4. 最后单位、天气、状态等
 */
public final class AtlantisContent{

    private AtlantisContent(){}

    public static void load(){
        Log.info("[亚特兰蒂斯] 注册物品…");
        AtlantisItems.load();
        Log.info("[亚特兰蒂斯] 注册流体…");
        AtlantisLiquids.load();
        Log.info("[亚特兰蒂斯] 注册地形…");
        AtlantisTerrain.load();
        Log.info("[亚特兰蒂斯] 注册建筑…");
        AtlantisBlocks.load();
        Log.info("[亚特兰蒂斯] 注册防御…");
        AtlantisDefense.load();
        Log.info("[亚特兰蒂斯] 注册防御辅助…");
        AtlantisDefense2.load();
        Log.info("[亚特兰蒂斯] 注册陆地内容…");
        AtlantisLand.load();
        Log.info("[亚特兰蒂斯] 注册物流电力扩展…");
        AtlantisLogistics2.load();
        Log.info("[亚特兰蒂斯] 注册物流电力续篇…");
        AtlantisLogistics3.load();
        Log.info("[亚特兰蒂斯] 注册工厂…");
        AtlantisFactories.load();
        Log.info("[亚特兰蒂斯] 注册第二批工厂…");
        AtlantisFactories2.load();
        Log.info("[亚特兰蒂斯] 注册采矿与采集机器…");
        AtlantisMachines.load();
        Log.info("[亚特兰蒂斯] 注册单位…");
        AtlantisUnits.load();
        Log.info("[亚特兰蒂斯] 注册高级单位设施…");
        AtlantisUnits2.load();
        Log.info("[亚特兰蒂斯] 注册状态与天气…");
        AtlantisStatusWeather.load();
        Log.info("[亚特兰蒂斯] 注册空间站物流…");
        atlantis.world.AtlantisStationBlocks.loadAll();
        Log.info("[亚特兰蒂斯] 注册亚特兰蒂斯星球…");
        AtlantisPlanet.load();
        Log.info("[亚特兰蒂斯] 内容注册完成。");
    }
}
