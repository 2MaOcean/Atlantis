package atlantis.world.blocks;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import mindustry.content.Blocks;
import mindustry.content.Liquids;
import mindustry.content.StatusEffects;
import mindustry.graphics.CacheLayer;
import mindustry.world.Tile;
import mindustry.world.blocks.environment.Floor;

/**
 * 亚特兰蒂斯 · 海床地面。
 *
 * 海床本身是一块有纹理的普通地面（礁石、沉积物、玄武岩……），
 * 运行时再叠一层半透明的海水贴图，这样海里既有「地形」又有「水层」；
 * 缓存层设为 water，海面会跟着水着色器一起波动。
 *
 * 浅海：可建普通建筑；深海：drownTime > 0，只有浮空/可在液体上放置的建筑能建。
 */
public class SeaFloor extends Floor{

    /** 叠加的半透明水层贴图（atlantis-shallow-water / atlantis-deep-water）。 */
    public TextureRegion waterRegion;
    public boolean deep;
    public float waterAlpha = 0.45f;

    public SeaFloor(String name, boolean deep){
        super(name);

        this.deep = deep;
        isLiquid = true;
        cacheLayer = CacheLayer.water;
        supportsOverlay = true;
        placeableLiquid = true;
        status = StatusEffects.wet;
        statusDuration = deep ? 120f : 90f;
        liquidDrop = Liquids.water;
        liquidMultiplier = deep ? 1.5f : 1f;
        speedMultiplier = deep ? 0.3f : 0.5f;
        drownTime = deep ? 120f : 0f;
        albedo = 0.9f;
        waterAlpha = deep ? 0.55f : 0.45f;

        // 海床之间不要画边缘，避免出现方格/断线
        drawEdgeIn = false;
        drawEdgeOut = false;
    }

    @Override
    public void load(){
        super.load();
        waterRegion = Core.atlas.find(deep ? "atlantis-deep-water" : "atlantis-shallow-water");
    }

    /** 海床自动生成 edge 没有意义，且可能因为贴图命名规则刷屏报错，这里跳过。 */
    @Override
    public void createIcons(mindustry.graphics.MultiPacker packer){
    }

    @Override
    public void drawBase(Tile tile){
        drawMain(tile);

        if(waterRegion.found()){
            Draw.alpha(waterAlpha);
            Draw.rect(waterRegion, tile.worldx(), tile.worldy());
            Draw.alpha(1f);
        }

        drawOverlay(tile);
    }
}
