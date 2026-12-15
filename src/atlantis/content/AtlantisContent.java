package atlantis.content;

import arc.util.*;

/**
 * 亚特兰蒂斯全部内容的统一注册入口。
 *
 * 新增内容时在对应静态方法内创建（Mindustry 的 Content 子类在构造时自动注册）：
 *   items()    -> 物品
 *   liquids()  -> 液体
 *   blocks()   -> 方块
 *   units()    -> 单位
 *   以此类推。
 *
 * 注意：这些方法只在 loadContent 阶段调用，此时不要访问尚未初始化的系统。
 */
public final class AtlantisContent{

    private AtlantisContent(){}

    public static void load(){
        items();
        blocks();
    }

    /** 物品注册。 */
    public static void items(){
        // 示例（后续按需添加）：
        // new Item("atlantis-crystal"){{
        //     color = Color.valueOf("4dd0e1");
        //     cost = 1.5f;
        //     hardness = 2;
        // }};
    }

    /** 方块注册。 */
    public static void blocks(){
        // 示例（后续按需添加）：
        // new Wall("atlantis-wall"){{
        //     size = 1;
        //     health = 400;
        //     requirements(Category.defense, BuildVisibility.shown, ItemStack.with(AtlantisItems.crystal, 6));
        // }};
    }

    /** 调试日志。 */
    @SuppressWarnings("unused")
    private static void info(String message){
        Log.info("[亚特兰蒂斯] " + message);
    }
}
