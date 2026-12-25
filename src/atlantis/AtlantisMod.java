package atlantis;

import arc.util.*;
import mindustry.mod.*;
import atlantis.content.AtlantisContent;
import atlantis.world.AtlantisTeams;

/**
 * 亚特兰蒂斯模组主类。
 *
 * 生命周期（Mindustry 调用顺序）：
 *   构造器 -> init() -> [客户端] loadContent()
 *
 * 约定：本模组所有内容（物品/方块/单位等）统一在 AtlantisContent 中注册，
 * 新功能入口也集中在该类，方便后续扩展。
 */
public class AtlantisMod extends Mod{

    public AtlantisMod(){
        Log.info("[亚特兰蒂斯] 主类已加载。");
        // 尽早注册阵营队伍（在其它模组读取队伍名前）
        AtlantisTeams.load();
        // 全局事件监听可在此注册，例如：
        // Events.on(ClientLoadEvent.class, e -> { ... });
    }

    @Override
    public void init(){
        atlantis.world.AtlantisTide.init();
        Log.info("[亚特兰蒂斯] init 完成，版本 @。", "0.3.0");
    }

    @Override
    public void loadContent(){
        Log.info("[亚特兰蒂斯] 开始注册内容。");
        AtlantisContent.load();
    }
}
