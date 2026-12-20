package atlantis.world.blocks;

import arc.*;
import arc.math.*;
import arc.scene.ui.layout.*;
import arc.util.*;
import arc.util.io.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.ui.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

/**
 * 亚特兰蒂斯 · 自定义方块（49 项补齐计划新增）。全部为顶层静态内部类，
 * 以便匿名子类通过 {@code initBuilding} 反射到对应的 Build 类。
 */
public class AtlantisExtraBlocks{

    private AtlantisExtraBlocks(){}

    /** 潮汐阀门：带开关的液体直通阀。 */
    public static class TideValve extends LiquidBlock{
        public TideValve(String name){
            super(name);
            rotate = false;
            configurable = true;
            placeableLiquid = true;
            noUpdateDisabled = true;
            liquidCapacity = 40f;

            config(Boolean.class, (TideValveBuild build, Boolean value) -> build.enabled = value);
        }

        public class TideValveBuild extends LiquidBuild{
            @Override
            public void updateTile(){
                if(enabled){
                    dumpLiquid(liquids.current());
                }
            }

            @Override
            public boolean acceptLiquid(Building source, Liquid liquid){
                return enabled && (liquids.current() == liquid || liquids.currentAmount() < 0.2f);
            }

            @Override
            public boolean configTapped(){
                configure(!enabled);
                Sounds.click.at(this);
                return false;
            }

            @Override
            public Boolean config(){
                return enabled;
            }

            @Override
            public byte version(){
                return 1;
            }

            @Override
            public void write(Writes write){
                super.write(write);
                write.bool(enabled);
            }

            @Override
            public void read(Reads read, byte revision){
                super.read(read, revision);
                if(revision == 1){
                    enabled = read.bool();
                }
            }
        }
    }

    /** 潮汐阀门桥：带开关的液体桥。 */
    public static class TideValveBridge extends LiquidBridge{
        public TideValveBridge(String name){
            super(name);
            configurable = true;
            noAcceptDisabled = true;

            config(Boolean.class, (TideValveBridgeBuild build, Boolean value) -> build.enabled = value);
        }

        public class TideValveBridgeBuild extends LiquidBridgeBuild{
            @Override
            public void updateTransport(Building other){
                if(enabled && warmup >= 0.25f){
                    moved |= moveLiquid(other, liquids.current()) > 0.05f;
                }
            }

            @Override
            public boolean configTapped(){
                configure(!enabled);
                Sounds.click.at(this);
                return false;
            }

            @Override
            public byte version(){
                return 1;
            }

            @Override
            public void write(Writes write){
                super.write(write);
                write.bool(enabled);
            }

            @Override
            public void read(Reads read, byte revision){
                super.read(read, revision);
                if(revision == 1){
                    enabled = read.bool();
                }
            }
        }
    }

    /** 海流发电机：建在水中产出更高。 */
    public static class CurrentGenerator extends PowerGenerator{
        public float landEfficiency = 0.5f, liquidEfficiency = 1.5f;

        public CurrentGenerator(String name){
            super(name);
            powerProduction = 1f;
        }

        public class CurrentGeneratorBuild extends GeneratorBuild{
            @Override
            public void updateTile(){
                productionEfficiency = (tile != null && tile.floor().isLiquid) ? liquidEfficiency : landEfficiency;
            }
        }
    }

    /** 潮汐发电机：产出随潮汐周期峰谷变化。 */
    public static class TidalGenerator extends PowerGenerator{
        public float variance = 0.4f;

        public TidalGenerator(String name){
            super(name);
            powerProduction = 2.5f;
        }

        public class TidalGeneratorBuild extends GeneratorBuild{
            @Override
            public void updateTile(){
                productionEfficiency = 1f + Mathf.sin(Time.time / 300f) * variance;
            }
        }
    }

    /** 温差发电机：周围需同时靠近热源与冷源。 */
    public static class OtcGenerator extends ThermalGenerator{
        public int checkRadius = 3;

        public OtcGenerator(String name){
            super(name);
            powerProduction = 2f;
            minEfficiency = 0f;
            displayEfficiency = false;
        }

        @Override
        public boolean canPlaceOn(Tile tile, Team team, int rotation){
            return true;
        }

        public class OtcGeneratorBuild extends ThermalGeneratorBuild{
            @Override
            public void updateTile(){
                boolean hot = false, cold = false;
                int r = checkRadius;
                for(int dx = -r; dx <= r; dx++){
                    for(int dy = -r; dy <= r; dy++){
                        if(dx * dx + dy * dy > r * r) continue;
                        Tile other = world.tile(tile.x + dx, tile.y + dy);
                        if(other == null) continue;
                        if(other.floor().attributes.get(Attribute.heat) > 0.1f){
                            hot = true;
                        }else{
                            cold = true;
                        }
                    }
                }
                productionEfficiency = (hot && cold) ? 1f : 0f;
            }
        }
    }

    /** 电力开关：可开关的单向电力二极管。 */
    public static class PowerSwitch extends PowerDiode{
        public PowerSwitch(String name){
            super(name);
            configurable = true;
            config(Boolean.class, (PowerSwitchBuild build, Boolean value) -> build.enabled = value);
        }

        public class PowerSwitchBuild extends PowerDiodeBuild{
            @Override
            public void updateTile(){
                if(enabled){
                    super.updateTile();
                }
            }

            @Override
            public boolean configTapped(){
                configure(!enabled);
                Sounds.click.at(this);
                return false;
            }

            @Override
            public Boolean config(){
                return enabled;
            }

            @Override
            public byte version(){
                return 1;
            }

            @Override
            public void write(Writes write){
                super.write(write);
                write.bool(enabled);
            }

            @Override
            public void read(Reads read, byte revision){
                super.read(read, revision);
                if(revision == 1){
                    enabled = read.bool();
                }
            }
        }
    }

    /** 保险丝：电网长期过载时熔断自毁。 */
    public static class FuseBlock extends PowerDiode{
        public float overloadTime = 60f * 5f;

        public FuseBlock(String name){
            super(name);
            configurable = false;
        }

        public class FuseBuild extends PowerDiodeBuild{
            public float overload;

            @Override
            public void updateTile(){
                if(enabled && front() != null && back() != null && front().block.hasPower && back().block.hasPower){
                    float sat = Math.min(front().power.graph.getSatisfaction(), back().power.graph.getSatisfaction());
                    if(sat < 0.5f){
                        overload += delta();
                        if(overload > overloadTime){
                            Fx.smoke.at(x, y);
                            kill();
                            return;
                        }
                    }else{
                        overload = Math.max(0f, overload - delta());
                    }
                }

                super.updateTile();
            }
        }
    }

    /** 弹药补给站/塔：自动把物品送给附近的炮塔。 */
    public static class AmmoSupplyBlock extends StorageBlock{
        public float range = 160f;
        public int timerDistribute = timers++;

        public AmmoSupplyBlock(String name){
            super(name);
            update = true;
            itemCapacity = 300;
        }

        public class AmmoSupplyBuild extends StorageBuild{
            void distributeItems(){
                items.each((item, amount) -> {
                    if(items == null || items.get(item) <= 0) return;

                    indexer.eachBlock(team, x, y, range, b -> b.block instanceof ItemTurret && b.team == team && b.enabled, b -> {
                        if(items.get(item) <= 0) return;
                        ItemTurret turret = (ItemTurret)b.block;
                        if(!turret.ammoTypes.containsKey(item)) return;
                        ItemTurret.ItemTurretBuild tb = (ItemTurret.ItemTurretBuild)b;
                        if(tb.acceptItem(self(), item)){
                            tb.handleItem(self(), item);
                            items.remove(item, 1);
                        }
                    });
                });
            }

            @Override
            public void updateTile(){
                if(timer(timerDistribute, 30f)){
                    for(int i = 0; i < 8; i++){
                        if(items.total() == 0) break;
                        distributeItems();
                    }
                }
            }

            @Override
            public boolean acceptItem(Building source, Item item){
                return items.total() < itemCapacity;
            }
        }
    }

    /** 警报器：探测到敌方单位时发出提示音。 */
    public static class AlarmBlock extends Block{
        public float range = 150f;
        public int timerScan = timers++;

        public AlarmBlock(String name){
            super(name);
            update = true;
            solid = true;
            placeableLiquid = true;
            envEnabled = Env.any;
        }

        public class AlarmBuild extends Building{
            @Override
            public void updateTile(){
                if(timer(timerScan, 60f)){
                    boolean[] found = {false};
                    Units.nearbyEnemies(team, x, y, range, u -> found[0] = true);
                    if(found[0]){
                        Sounds.uiNotify.at(x, y, 1f, 0.8f);
                    }
                }
            }
        }
    }

    /** 孢子抑制塔：持续清除范围内单位身上的孢子感染效果。 */
    public static class SporeSuppressorBlock extends Block{
        public float range = 180f;
        public int timerScan = timers++;

        public SporeSuppressorBlock(String name){
            super(name);
            update = true;
            solid = true;
            placeableLiquid = true;
            envEnabled = Env.any;
        }

        public class SporeSuppressorBuild extends Building{
            @Override
            public void updateTile(){
                if(timer(timerScan, 60f)){
                    Units.nearby(team, x, y, range, u -> {
                        if(u.hasEffect(atlantis.content.AtlantisStatusWeather.sporeInfected)){
                            u.unapply(atlantis.content.AtlantisStatusWeather.sporeInfected);
                        }
                    });
                }
            }
        }
    }

    /** 抗孢子净化站：把范围内的孢子地形净化回珊瑚砂。 */
    public static class SporePurifierBlock extends Block{
        public float range = 120f;
        public int timerPurify = timers++;

        public SporePurifierBlock(String name){
            super(name);
            update = true;
            solid = true;
            placeableLiquid = true;
            envEnabled = Env.any;
        }

        public class SporePurifierBuild extends Building{
            @Override
            public void updateTile(){
                if(net.client() || !timer(timerPurify, 60f)) return;

                int r = (int)(range / tilesize);
                for(int dx = -r; dx <= r; dx++){
                    for(int dy = -r; dy <= r; dy++){
                        if(dx * dx + dy * dy > r * r) continue;
                        Tile other = world.tile(tile.x + dx, tile.y + dy);
                        if(other != null && other.floor().attributes.get(Attribute.spores) > 0f){
                            other.setFloorNet(atlantis.content.AtlantisTerrain.coralSand, other.overlay());
                        }
                    }
                }
            }
        }
    }

    /** 星图终端：打开星球星图。 */
    public static class StarchartTerminalBlock extends Block{
        public StarchartTerminalBlock(String name){
            super(name);
            configurable = true;
            solid = true;
            update = false;
            placeableLiquid = true;
            envEnabled = Env.any;
        }

        public class StarchartTerminalBuild extends Building{
            @Override
            public void buildConfiguration(Table table){
                table.button(Core.bundle.get("atlantis.starchart.open"), Styles.cleart, () -> {
                    deselect();
                    if(state.isCampaign()){
                        ui.planet.show();
                    }else{
                        ui.showInfo(Core.bundle.get("atlantis.starchart.only-campaign"));
                    }
                }).size(220f, 50f);
            }
        }
    }

    /** 单位训练场：周期性地为友方单位施加超频增益。 */
    public static class UnitTrainingBlock extends Block{
        public float range = 150f;
        public float boostDuration = 60f * 3f;
        public int timerTrain = timers++;

        public UnitTrainingBlock(String name){
            super(name);
            update = true;
            solid = true;
            placeableLiquid = true;
            envEnabled = Env.any;
        }

        public class UnitTrainingBuild extends Building{
            @Override
            public void updateTile(){
                if(timer(timerTrain, 60f)){
                    Units.nearby(team, x, y, range, u -> u.apply(StatusEffects.overclock, boostDuration));
                }
            }
        }
    }

    /** 防御信标：高优先级诱饵，吸引敌方火力。 */
    public static class DefenseBeaconBlock extends Block{
        public DefenseBeaconBlock(String name){
            super(name);
            update = true;
            solid = true;
            targetable = true;
            priority = 5f;
            placeableLiquid = true;
            envEnabled = Env.any;
            configurable = false;
        }

        public class DefenseBeaconBuild extends Building{
            @Override
            public void updateTile(){
            }
        }
    }
}
