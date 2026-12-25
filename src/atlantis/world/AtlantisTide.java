package atlantis.world;

import arc.Events;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import mindustry.Vars;
import mindustry.content.*;
import mindustry.game.*;
import mindustry.game.EventType.Trigger;
import mindustry.gen.*;
import mindustry.world.*;
import mindustry.world.blocks.environment.*;

import static mindustry.Vars.*;

/**
 * 亚特兰蒂斯 · 涨落潮。
 *
 * 开关：世界处理器执行 {@code setflag atlantis-tide 1} 开启，{@code setflag atlantis-tide 0} 关闭。
 * 开启后，靠近水边的陆地会随周期被海水淹没（浅水），退潮时恢复原地面。
 *
 * 另外，若建筑与当前地形不匹配则会快速损失生命：
 *   - 可在液体上放置的建筑（placeableLiquid）却建在陆地上 → 掉血；
 *   - 普通陆地建筑建在深水里 → 掉血。
 */
public final class AtlantisTide{

    /** 世界处理器 getflag 时使用的名字。 */
    public static final String FLAG = "atlantis-tide";

    /** 一个涨落潮周期（tick）。 */
    public static final float PERIOD = 60f * 20f;
    /** 涨潮时最多淹没离水边几格内的陆地。 */
    public static final int RANGE = 3;
    /** 每次扫描间隔（tick）。 */
    public static final float SCAN_INTERVAL = 20f;

    /** 记录被潮水淹没的原地面：pos -> floor name。 */
    private static final IntMap<String> submerged = new IntMap<>();

    private static float scanTimer;
    private static boolean lastOn;

    private AtlantisTide(){
    }

    public static void init(){
        Events.run(Trigger.update, AtlantisTide::update);
    }

    /** 当前是否开启潮汐。 */
    public static boolean enabled(){
        return state.rules != null && state.rules.objectiveFlags.contains(FLAG);
    }

    /** 当前是否为涨潮相位。 */
    public static boolean highTide(){
        return Mathf.sin(Time.time, PERIOD, 1f) > 0f;
    }

    private static void update(){
        if(headless && !state.isGame()) return;
        if(!state.isPlaying() && !state.isPaused()) return;
        if(world == null || world.isGenerating()) return;
        //只在服务端（或单机）修改地形
        if(net.client() && net.active()) return;

        boolean on = enabled();

        //关闭时退回所有被淹没的地面
        if(!on && lastOn){
            retreatAll();
        }
        lastOn = on;

        if(!on){
            scanTimer = 0f;
            return;
        }

        damageMismatched();

        scanTimer += Time.delta;
        if(scanTimer < SCAN_INTERVAL) return;
        scanTimer = 0f;

        if(highTide()){
            flood();
        }else{
            retreat();
        }
    }

    /** 涨潮：把靠近液体且没有建筑的陆地淹没成浅水。 */
    private static void flood(){
        int w = world.width(), h = world.height();
        IntSeq toFlood = new IntSeq();

        for(int y = 0; y < h; y++){
            for(int x = 0; x < w; x++){
                Tile tile = world.rawTile(x, y);
                if(tile == null || tile.floor().isLiquid) continue;
                if(submerged.containsKey(tile.pos())) continue;
                //有建筑、有矿、有墙的不处理
                if(tile.build != null || !tile.block().isAir()) continue;
                if(tile.overlay() != Blocks.air) continue;
                if(tile.floor().solid) continue;
                if(nearLiquid(x, y)){
                    toFlood.add(tile.pos());
                }
            }
        }

        for(int i = 0; i < toFlood.size; i++){
            Tile tile = world.tile(toFlood.get(i));
            if(tile == null) continue;
            if(tile.floor().isLiquid || tile.build != null || tile.overlay() != Blocks.air) continue;
            submerged.put(tile.pos(), tile.floor().name);
            tile.setFloorNet(Blocks.water, Blocks.air);
        }
    }

    /** 退潮：恢复被淹的陆地。 */
    private static void retreat(){
        IntSeq toRestore = new IntSeq();

        for(IntMap.Entry<String> entry : submerged.entries()){
            Tile tile = world.tile(entry.key);
            if(tile == null){
                toRestore.add(entry.key);
                continue;
            }
            //玩家在被淹的地方建了东西就不恢复
            if(tile.build != null || tile.floor() != Blocks.water){
                toRestore.add(entry.key);
                continue;
            }
            Block floor = content.block(entry.value);
            if(floor instanceof Floor f){
                tile.setFloorNet(f, Blocks.air);
            }
            toRestore.add(entry.key);
        }

        for(int i = 0; i < toRestore.size; i++){
            submerged.remove(toRestore.get(i));
        }
    }

    private static void retreatAll(){
        IntSeq keys = submerged.keys().toSeq();
        for(int i = 0; i < keys.size; i++){
            int pos = keys.get(i);
            Tile tile = world.tile(pos);
            String name = submerged.get(pos);
            if(tile != null && name != null && tile.build == null && tile.floor() == Blocks.water){
                Block floor = content.block(name);
                if(floor instanceof Floor f){
                    tile.setFloorNet(f, Blocks.air);
                }
            }
        }
        submerged.clear();
    }

    private static boolean nearLiquid(int x, int y){
        for(int dx = -RANGE; dx <= RANGE; dx++){
            for(int dy = -RANGE; dy <= RANGE; dy++){
                if(dx == 0 && dy == 0) continue;
                Tile tile = world.tile(x + dx, y + dy);
                if(tile != null && tile.floor().isLiquid){
                    return true;
                }
            }
        }
        return false;
    }

    /** 建筑与地形不匹配时快速掉血。 */
    private static void damageMismatched(){
        Groups.build.each(build -> {
            if(build == null || build.dead || build.team == Team.derelict) return;
            if(build.team != state.rules.defaultTeam) return;
            Tile tile = build.tile;
            if(tile == null) return;
            //核心不参与错配惩罚，避免整局被逼死
            if(build.block instanceof mindustry.world.blocks.storage.CoreBlock) return;

            float rate = 0f;
            if(build.block.floating && !tile.floor().isLiquid){
                //浮空/水下建筑被放到陆地上
                rate = 0.002f;
            }else if(!build.block.placeableLiquid && !build.block.floating && tile.floor().isDeep()){
                //陆地建筑泡在深水里
                rate = 0.002f;
            }

            if(rate > 0f){
                build.damage(build.maxHealth * rate * Time.delta);
            }
        });
    }
}
