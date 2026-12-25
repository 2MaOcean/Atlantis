package atlantis.world;

import arc.graphics.*;
import arc.math.*;
import arc.math.geom.*;
import arc.util.*;
import arc.util.noise.*;
import atlantis.content.*;
import mindustry.content.*;
import mindustry.game.*;
import mindustry.maps.generators.BlankPlanetGenerator;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.environment.Floor;
import mindustry.world.blocks.environment.OreBlock;

import static mindustry.Vars.*;

/**
 * 亚特兰蒂斯 · 星球生成器。
 *
 * 每个区块固定 160x160：
 *   - 中央是一座植被覆盖的岛（绿草/苔藓/泥土/沙滩 + 少量陆地矿）
 *   - 岛外围是浅海（珊瑚砂、海藻床、礁石…），再往外是深海海床
 *   - 深海里散落玄武岩平台、热泉地面等
 *   - 地图边缘放刷怪点
 */
public class AtlantisPlanetGenerator extends BlankPlanetGenerator{

    /** 区块边长（偶数）。 */
    public static final int SIZE = 160;

    @Override
    public int getSectorSize(Sector sector){
        return SIZE;
    }

    @Override
    public void generate(Tiles tiles, Sector sec, WorldParams params){
        this.tiles = tiles;
        this.sector = sec;
        this.width = tiles.width;
        this.height = tiles.height;
        this.seed = params.seedOffset + baseSeed;

        int sd = baseSeed + (sec == null ? 0 : sec.id) + params.seedOffset;
        rand.setSeed(sd);

        tiles.fill();

        int w = width, h = height;
        int cx = w / 2, cy = h / 2;
        float r0 = Math.min(w, h) * 0.5f;

        for(int y = 0; y < h; y++){
            for(int x = 0; x < w; x++){
                float dx = x - cx, dy = y - cy;
                float dst = Mathf.sqrt(dx * dx + dy * dy) / r0;

                //基础海陆分布噪声
                float n = Simplex.noise2d(sd, 3, 0.5f, 0.028f, x, y);
                //中央强制成岛，越靠中心权重越大
                float cboost = Mathf.clamp((0.30f - dst) / 0.30f, 0f, 1f);
                n = Mathf.lerp(n, 0.82f, cboost * cboost);

                Tile tile = tiles.getn(x, y);

                if(n > 0.53f){
                    //===== 陆地 =====
                    tile.setFloor(landFloor(sd, x, y));

                    //陆地矿（只长在表面地面上）
                    OreBlock ore = landOre(sd, x, y, n);
                    if(ore != null && tile.floor().hasSurface()){
                        tile.setOverlay(ore);
                    }
                }else if(n > 0.45f){
                    //===== 浅海 =====
                    tile.setFloor(shallowFloor(sd, x, y));
                }else{
                    //===== 深海 =====
                    tile.setFloor(deepFloor(sd, x, y));
                }
            }
        }

        //===== 中央基地平台 =====
        int r = 6;
        for(int y = cy - r; y <= cy + r; y++){
            for(int x = cx - r; x <= cx + r; x++){
                Tile tile = tiles.getn(x, y);
                if(tile == null) continue;
                tile.setFloor(AtlantisTerrain.landGrass);
                tile.setOverlay(Blocks.air);
            }
        }

        //放核心：按发射时的配置放置（跨星球会带着核心过来），没有就用潮汐核心兜底
        Schematics.placeLaunchLoadout(cx, cy);
        if(state.rules.defaultTeam.core() == null){
            tiles.getn(cx, cy).setBlock(AtlantisBlocks.tideCore, state.rules.defaultTeam, 0);
        }

        //刷怪点：环绕地图边缘
        int spawnCount = 10;
        for(int i = 0; i < spawnCount; i++){
            float ang = (i / (float)spawnCount) * Mathf.PI2;
            int sx = Mathf.clamp((int)(cx + Mathf.cos(ang) * r0 * 0.86f), 3, w - 4);
            int sy = Mathf.clamp((int)(cy + Mathf.sin(ang) * r0 * 0.86f), 3, h - 4);
            Tile spawn = tiles.getn(sx, sy);
            if(spawn != null){
                //刷怪点放在浅海：海洋图的海军/飞行单位可以直接刷在水上
                spawn.setFloor(AtlantisTerrain.coralSand);
                spawn.setOverlay(Blocks.spawn);
            }
        }

        //===== 规则 =====
        state.rules.waves = true;
        state.rules.attackMode = false;
        state.rules.spawns = Waves.generate(0.35f, new Rand(sd + 13), false, false, true);
        if(sec != null && sec.preset != null){
            state.rules.winWave = sec.preset.captureWave;
        }else{
            state.rules.winWave = 15;
        }
    }

    //=================== 地形选择 ===================

    private Floor landFloor(int sd, int x, int y){
        float n = Simplex.noise2d(sd + 7, 2, 0.6f, 0.06f, x, y);
        if(n > 0.63f) return AtlantisTerrain.landMoss;
        if(n < 0.36f) return AtlantisTerrain.landDirt;
        return AtlantisTerrain.landGrass;
    }

    private Floor shallowFloor(int sd, int x, int y){
        float n = Simplex.noise2d(sd + 3, 2, 0.6f, 0.055f, x, y);
        if(n < 0.40f) return AtlantisTerrain.quartzSand;
        if(n < 0.47f) return AtlantisTerrain.coralSand;
        if(n < 0.52f) return AtlantisTerrain.kelpBed;
        if(n < 0.56f) return AtlantisTerrain.reefPlatform;
        if(n < 0.60f) return AtlantisTerrain.shallowSediment;
        if(n < 0.64f) return AtlantisTerrain.saltFlat;
        if(n < 0.68f) return AtlantisTerrain.reefFlat;
        if(n < 0.71f) return AtlantisTerrain.seaCaveFloor;
        if(n < 0.73f) return AtlantisTerrain.iceShallows;
        return AtlantisTerrain.shoreDebris;
    }

    private Floor deepFloor(int sd, int x, int y){
        float n = Simplex.noise2d(sd + 5, 2, 0.6f, 0.045f, x, y);
        if(n < 0.32f) return AtlantisTerrain.abyssalPlain;
        if(n < 0.40f) return AtlantisTerrain.abyssalMud;
        if(n < 0.47f) return AtlantisTerrain.basalticFloor;
        if(n < 0.55f) return AtlantisTerrain.fracturedFloor;
        if(n < 0.63f) return AtlantisTerrain.basaltShelf;
        if(n < 0.70f) return AtlantisTerrain.trenchFloor;
        if(n < 0.78f) return AtlantisTerrain.ventGround;
        return AtlantisTerrain.hydrothermalDeposit;
    }

    /**
     * 陆地矿：铜/铅/煤为主，少量钛/钍。
     */
    private OreBlock landOre(int sd, int x, int y, float land){
        //越靠岛屿内核，矿越可能稀有
        float n = Simplex.noise2d(sd + 19, 2, 0.5f, 0.13f, x, y);
        if(n < 0.70f) return null;

        float kind = Simplex.noise2d(sd + 23, 2, 0.5f, 0.21f, x, y);
        if(n > 0.86f && kind > 0.72f) return AtlantisTerrain.landThoriumOre;
        if(n > 0.82f && kind > 0.60f) return AtlantisTerrain.landTitaniumOre;
        if(kind < 0.38f) return AtlantisTerrain.landCopperOre;
        if(kind < 0.58f) return AtlantisTerrain.landLeadOre;
        if(kind < 0.76f) return AtlantisTerrain.landCoalOre;
        return AtlantisTerrain.landCopperOre;
    }

    //=================== 星球外观 ===================

    @Override
    public float getHeight(Vec3 position){
        float n = Simplex.noise3d(seed, 3, 0.5f, 2f, position.x + 3f, position.y, position.z);
        return Mathf.clamp(n - 0.35f, 0f, 1f) * 0.28f + 0.02f;
    }

    @Override
    public void getColor(Vec3 position, Color out){
        float n = Simplex.noise3d(seed + 4, 2, 0.5f, 1.5f, position.x, position.y, position.z);
        Color deep = Color.valueOf("1d3b52");
        Color mid = Color.valueOf("2f6d78");
        Color land = Color.valueOf("4f8f6f");

        float h = Simplex.noise3d(seed, 3, 0.5f, 2f, position.x + 3f, position.y, position.z);
        Color base = Tmp.c1.set(deep).lerp(mid, Mathf.clamp(n * 1.3f, 0f, 1f));
        out.set(base).lerp(land, Mathf.clamp((h - 0.42f) * 3f, 0f, 1f));
    }
}
