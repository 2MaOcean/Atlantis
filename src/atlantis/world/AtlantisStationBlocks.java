package atlantis.world;

import arc.graphics.g2d.Draw;
import arc.math.geom.Geometry;
import arc.graphics.g2d.TextureRegion;
import arc.util.*;
import atlantis.content.AtlantisItems;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.content.TechTree;
import mindustry.content.TechTree.TechNode;
import mindustry.gen.Building;
import mindustry.graphics.Layer;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.Build;
import mindustry.world.Tile;
import mindustry.world.blocks.payloads.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;
import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 空间站物流方块。
 *
 * 赛普罗侧：
 *   station-launcher  —— 发射器（可投放载荷/物品/流体，发往亚特兰蒂斯）
 *   station-delivery  —— 投递器（只发物品与流体，发往亚特兰蒂斯）
 *   station-receiver  —— 接收器（收亚特兰蒂斯发来的东西）
 * 亚特兰蒂斯侧：
 *   tidal-station-launcher / tidal-station-delivery（发往赛普罗）
 *   tidal-station-receiver（收赛普罗发来的东西）
 *
 * 这些方块属于「空间站物流」，只做物流不做交易。
 */
public class AtlantisStationBlocks{

    public static StationSenderBlock stationLauncher, stationDelivery, tidalStationLauncher, tidalStationDelivery;
    public static StationReceiverBlock stationReceiver, tidalStationReceiver;

    private AtlantisStationBlocks(){
    }

    /**
     * 空间站发射器（可发送载荷、物品与流体）。
     * 一个方块只能有一个 Building 子类，所以发射/接收拆成两个顶层 Block。
     */
    public static class StationSenderBlock extends PayloadBlock{
        public @Nullable String dest;
        public boolean sendPayloads = true;
        public int timerSend = timers++;

        public StationSenderBlock(String name, @Nullable String dest, boolean sendPayloads){
            super(name);
            this.dest = dest;
            this.sendPayloads = sendPayloads;

            hasItems = true;
            hasLiquids = true;
            hasPower = true;
            itemCapacity = 100;
            liquidCapacity = 100f;
            acceptsPayload = sendPayloads;
            outputsPayload = false;
            update = true;
            sync = true;
            size = 3;
            rotate = true;
            canOverdrive = false;
            placeableLiquid = true;
            floating = true;
            envEnabled = Env.any;
            consumePower(1f);
        }

        @Override
        public TextureRegion[] icons(){
            return new TextureRegion[]{region, inRegion, outRegion, topRegion};
        }

        public class SenderBuild extends PayloadBlockBuild<Payload>{

            @Override
            public boolean acceptItem(Building source, Item item){
                return items.total() < itemCapacity;
            }

            @Override
            public boolean acceptLiquid(Building source, Liquid liquid){
                return (liquids.current() == liquid || liquids.currentAmount() < 0.2f) && liquids.get(liquid) < liquidCapacity;
            }

            @Override
            public boolean acceptPayload(Building source, Payload payload){
                return ((StationSenderBlock)block).sendPayloads && super.acceptPayload(source, payload);
            }

            @Override
            public void updateTile(){
                if(payload != null){
                    payload.update(null, this);
                    if(payload.isDead()) payload = null;
                }

                if(payload != null){
                    moveInPayload();
                }

                if(net.client() || dest == null || efficiency <= 0.01f) return;

                if(timer(timerSend, 30f)){
                    if(payload != null && ((StationSenderBlock)block).sendPayloads && AtlantisStationNetwork.sendPayload(dest, payload)){
                        payload = null;
                    }

                    if(items.total() > 0){
                        AtlantisStationNetwork.sendItems(dest, items, items.total());
                    }

                    if(liquids.currentAmount() > 0.01f){
                        if(AtlantisStationNetwork.sendLiquid(dest, liquids.current(), liquids.currentAmount()) > 0f){
                            liquids.set(liquids.current(), 0f);
                        }
                    }
                }
            }

            @Override
            public void draw(){
                Draw.rect(region, x, y);
                Draw.rect(inRegion, x, y, rotation * 90);
                Draw.rect(outRegion, x, y, rotdeg());
                Draw.rect(topRegion, x, y);

                Draw.z(Layer.blockOver);
                drawPayload();
            }
        }
    }

    /**
     * 空间站接收器（接收另一颗星球发来的载荷、物品与流体）。
     */
    public static class StationReceiverBlock extends PayloadBlock{
        public @Nullable String dest;
        public int timerRecv = timers++;

        public StationReceiverBlock(String name, @Nullable String dest){
            super(name);
            this.dest = dest;

            hasItems = true;
            hasLiquids = true;
            hasPower = true;
            itemCapacity = 100;
            liquidCapacity = 100f;
            acceptsPayload = false;
            outputsPayload = true;
            outputsLiquid = true;
            update = true;
            sync = true;
            size = 3;
            rotate = true;
            canOverdrive = false;
            placeableLiquid = true;
            floating = true;
            envEnabled = Env.any;
            consumePower(1f);
        }

        @Override
        public TextureRegion[] icons(){
            return new TextureRegion[]{region, inRegion, outRegion, topRegion};
        }

        public class ReceiverBuild extends PayloadBlockBuild<Payload>{

            @Override
            public boolean acceptItem(Building source, Item item){
                return items.total() < itemCapacity;
            }

            @Override
            public boolean acceptLiquid(Building source, Liquid liquid){
                return (liquids.current() == liquid || liquids.currentAmount() < 0.2f) && liquids.get(liquid) < liquidCapacity;
            }

            @Override
            public void updateTile(){
                if(payload != null){
                    payload.update(null, this);
                    if(payload.isDead()) payload = null;
                }

                if(net.client() || dest == null) return;

                if(efficiency > 0.01f && timer(timerRecv, 30f)){
                    if(payload == null && AtlantisStationNetwork.hasPayload(dest)){
                        Payload p = AtlantisStationNetwork.takePayload(dest);
                        if(p != null){
                            if(p instanceof BuildPayload bp && bp.build != null){
                                bp.build.team = team;
                            }
                            payload = p;
                            payVector.set(0f, 0f);
                            payRotation = 0f;
                        }
                    }

                    for(int i = 0; i < 32 && items.total() < itemCapacity && AtlantisStationNetwork.hasItems(dest); i++){
                        ItemStack st = AtlantisStationNetwork.takeItemStack(dest);
                        if(st == null) break;
                        int fit = Math.min(st.amount, itemCapacity - items.total());
                        items.add(st.item, fit);
                        if(fit < st.amount){
                            AtlantisStationNetwork.sendItem(dest, st.item, st.amount - fit);
                            break;
                        }
                    }

                    for(int i = 0; i < 16 && AtlantisStationNetwork.hasLiquids(dest); i++){
                        LiquidStack ls = AtlantisStationNetwork.takeLiquidStack(dest);
                        if(ls == null) break;
                        float space = liquidCapacity - liquids.get(ls.liquid);
                        if(space <= 0.01f){
                            AtlantisStationNetwork.sendLiquid(dest, ls.liquid, ls.amount);
                            break;
                        }
                        liquids.add(ls.liquid, Math.min(ls.amount, space));
                        if(ls.amount > space){
                            AtlantisStationNetwork.sendLiquid(dest, ls.liquid, ls.amount - space);
                            break;
                        }
                    }
                }

                if(payload != null){
                    Building front = front();
                    boolean frontAccepts = front != null && front.team == team && (front.block.acceptsPayload || front.block.outputsPayload);

                    if(frontAccepts){
                        //前方便是载荷传送带/工厂，直接送过去
                        moveOutPayload();
                    }else if(payload instanceof BuildPayload && placePayload()){
                        payload = null;
                    }else if(payload instanceof UnitPayload && payload.dump()){
                        payload = null;
                    }else{
                        updatePayload();
                    }
                }else{
                    if(items.total() > 0) dump();
                    if(liquids.currentAmount() > 0.01f) dumpLiquid(liquids.current());
                }
            }

            /** 把收到的建筑载荷摆到附近的空地上。 */
            boolean placePayload(){
                BuildPayload bp = (BuildPayload)payload;
                if(bp.build == null) return true;
                Block type = bp.build.block;
                int range = Math.max(3, type.size + 2);
                for(int dy = -range; dy <= range; dy++){
                    for(int dx = -range; dx <= range; dx++){
                        Tile other = world.tile(tile.x + dx, tile.y + dy);
                        if(other == null) continue;
                        if(Build.validPlace(type, team, other.x, other.y, rotation, false, false)){
                            bp.build.team = team;
                            bp.place(other, rotation);
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override
            public void draw(){
                Draw.rect(region, x, y);
                Draw.rect(inRegion, x, y, rotation * 90);
                Draw.rect(outRegion, x, y, rotdeg());
                Draw.rect(topRegion, x, y);

                Draw.z(Layer.blockOver);
                drawPayload();
            }
        }
    }

    public static void loadAll(){
        //===== 赛普罗侧 =====
        stationLauncher = new StationSenderBlock("station-launcher", AtlantisStationNetwork.ATLANTIS, true){{
            requirements(Category.units, with(
                mindustry.content.Items.silicon, 300,
                mindustry.content.Items.titanium, 250,
                mindustry.content.Items.plastanium, 120,
                mindustry.content.Items.phaseFabric, 100
            ));
        }};

        stationDelivery = new StationSenderBlock("station-delivery", AtlantisStationNetwork.ATLANTIS, false){{
            requirements(Category.units, with(
                mindustry.content.Items.silicon, 160,
                mindustry.content.Items.titanium, 120,
                mindustry.content.Items.graphite, 100
            ));
        }};

        stationReceiver = new StationReceiverBlock("station-receiver", AtlantisStationNetwork.SERPULO){{
            requirements(Category.units, with(
                mindustry.content.Items.silicon, 200,
                mindustry.content.Items.titanium, 150,
                mindustry.content.Items.phaseFabric, 60
            ));
        }};

        //===== 亚特兰蒂斯侧 =====
        tidalStationLauncher = new StationSenderBlock("tidal-station-launcher", AtlantisStationNetwork.SERPULO, true){{
            requirements(Category.units, with(
                AtlantisItems.crystal, 300,
                AtlantisItems.titaniumSponge, 250,
                AtlantisItems.coralConcrete, 160,
                AtlantisItems.phaseChip, 100
            ));
        }};

        tidalStationDelivery = new StationSenderBlock("tidal-station-delivery", AtlantisStationNetwork.SERPULO, false){{
            requirements(Category.units, with(
                AtlantisItems.crystal, 160,
                AtlantisItems.titaniumSponge, 120,
                AtlantisItems.coralConcrete, 100
            ));
        }};

        tidalStationReceiver = new StationReceiverBlock("tidal-station-receiver", AtlantisStationNetwork.ATLANTIS){{
            requirements(Category.units, with(
                AtlantisItems.crystal, 200,
                AtlantisItems.titaniumSponge, 150,
                AtlantisItems.phaseChip, 60
            ));
        }};

        //这些方块只分别属于对应星球
        stationLauncher.shownPlanets.add(Planets.serpulo);
        stationDelivery.shownPlanets.add(Planets.serpulo);
        stationReceiver.shownPlanets.add(Planets.serpulo);

        //===== 科技树：赛普罗侧挂在极速行星发射器之后 =====
        TechNode parent = Blocks.interplanetaryAccelerator.techNode;
        if(parent == null){
            TechTree.TechNode root = TechTree.roots.find(r -> "serpulo".equals(r.name));
            parent = root;
        }
        if(parent != null){
            parent = new TechNode(parent, stationLauncher, stationLauncher.researchRequirements());
            parent = new TechNode(parent, stationDelivery, stationDelivery.researchRequirements());
            new TechNode(parent, stationReceiver, stationReceiver.researchRequirements());
        }
    }
}
