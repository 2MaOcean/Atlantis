package atlantis.content;

import arc.graphics.Color;
import mindustry.content.*;
import mindustry.game.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.meta.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.graphics.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 物流、电力、开采、核心与防御。
 *
 * 全部建筑设 placeableLiquid=true（可在浅海/深海放置），浮空类设 floating=true。
 * 建筑名不带 "atlantis-" 前缀，Mindustry 会自动加。
 */
public final class AtlantisBlocks{

    private AtlantisBlocks(){}

    // 物流
    public static Conveyor coralConveyor, crystalConveyor, deepConveyor, armoredConveyor;
    public static BufferedItemBridge conveyorBridge;
    public static ItemBridge landSeaBridge;
    public static Router router;
    public static Sorter sorter;
    public static Conduit tideConduit, crystalConduit;
    public static LiquidBridge conduitBridge;
    public static LiquidRouter liquidRouter, liquidContainer;

    // 电力
    public static PowerNode powerNode, powerNodeLarge;
    public static Battery battery, batteryLarge;
    public static SolarGenerator coralSolar;
    public static ThermalGenerator ventGenerator, geothermalGenerator;
    public static ConsumeGenerator bioGenerator;

    // 开采
    public static Pump tidalPump, deepPump;
    public static Drill shallowDrill, seabedDrill, abyssalDrill;
    public static WallCrafter coralWallCrafter, sulfurWallCrafter, crystalWallCrafter;

    // 核心
    public static CoreBlock tideCore;

    // 防御
    public static Wall coralWall, coralWallLarge, crystalWall, crystalWallLarge, abyssalWall, abyssalWallLarge;
    public static ItemTurret coralGun, crystalHowitzer, abyssalTorpedo, sonarGun, tidalArtillery;

    public static void load(){
        loadLogistics();
        loadPower();
        loadProduction();
        loadCore();
        loadDefense();
    }

    private static void loadLogistics(){
        coralConveyor = new Conveyor("coral-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 1));
            health = 45; speed = 0.035f; displayedSpeed = 5f;
            placeableLiquid = true;
        }};
        crystalConveyor = new Conveyor("crystal-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 1, AtlantisItems.coral, 1));
            health = 65; speed = 0.0801f; displayedSpeed = 10f;
            placeableLiquid = true;
        }};
        deepConveyor = new Conveyor("deep-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.deepPolymer, 1, AtlantisItems.titanalloy, 1));
            health = 100; speed = 0.06f; displayedSpeed = 7.5f;
            placeableLiquid = true;
        }};
        armoredConveyor = new ArmoredConveyor("armored-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.abyssalPlate, 1, AtlantisItems.sealant, 1));
            health = 280; speed = 0.08f; displayedSpeed = 10f;
            placeableLiquid = true;
        }};
        conveyorBridge = new BufferedItemBridge("conveyor-bridge"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 6, AtlantisItems.coralDust, 6));
            range = 4; speed = 74f; bufferCapacity = 14;
            fadeIn = moveArrows = false; arrowSpacing = 6f;
            placeableLiquid = true;
        }};
        landSeaBridge = new ItemBridge("land-sea-bridge"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 10, AtlantisItems.titanalloy, 8, AtlantisItems.logicCore, 4));
            range = 12; transportTime = 2f; arrowPeriod = 0.9f; arrowTimeScl = 2.75f;
            hasPower = true; consumePower(0.30f);
            placeableLiquid = true;
        }};
        router = new Router("router"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2));
            placeableLiquid = true;
        }};
        sorter = new Sorter("sorter"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2, AtlantisItems.coralDust, 2));
            placeableLiquid = true;
        }};

        tideConduit = new Conduit("tide-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 1));
            liquidCapacity = 20f; health = 45;
            placeableLiquid = true;
        }};
        crystalConduit = new Conduit("crystal-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 2, AtlantisItems.seaGlass, 1));
            liquidCapacity = 40f; health = 90;
            placeableLiquid = true;
        }};
        conduitBridge = new LiquidBridge("conduit-bridge"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 8, AtlantisItems.coralDust, 4));
            range = 4; liquidCapacity = 100f;
            placeableLiquid = true;
        }};
        liquidRouter = new LiquidRouter("liquid-router"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 4, AtlantisItems.coral, 2));
            liquidCapacity = 120f; solid = false;
            placeableLiquid = true;
        }};
        liquidContainer = new LiquidRouter("liquid-container"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 15, AtlantisItems.coral, 10));
            liquidCapacity = 700f; size = 2; solid = true;
            placeableLiquid = true;
        }};
    }

    private static void loadPower(){
        powerNode = new PowerNode("power-node"){{
            requirements(Category.power, with(AtlantisItems.coral, 2, AtlantisItems.coralDust, 6));
            maxNodes = 10; laserRange = 6; underBullets = true;
            placeableLiquid = true;
        }};
        powerNodeLarge = new PowerNode("power-node-large"){{
            requirements(Category.power, with(AtlantisItems.crystal, 5, AtlantisItems.coralDust, 10));
            size = 2; maxNodes = 15; laserRange = 15f;
            placeableLiquid = true;
        }};
        battery = new Battery("tidal-battery"){{
            requirements(Category.power, with(AtlantisItems.coralDust, 5, AtlantisItems.coral, 20));
            consumePowerBuffered(4000f);
            placeableLiquid = true;
        }};
        batteryLarge = new Battery("tidal-battery-large"){{
            requirements(Category.power, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 50));
            size = 3; consumePowerBuffered(50000f);
            placeableLiquid = true;
        }};
        coralSolar = new SolarGenerator("coral-solar"){{
            requirements(Category.power, with(AtlantisItems.coral, 20, AtlantisItems.coralDust, 10));
            powerProduction = 0.12f;
            placeableLiquid = true;
        }};
        ventGenerator = new ThermalGenerator("vent-generator"){{
            requirements(Category.power, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40, AtlantisItems.logicCore, 20));
            powerProduction = 5f;
            size = 2; floating = true; minEfficiency = 0.0001f;
            generateEffect = Fx.redgeneratespark; effectChance = 0.011f;
            placeableLiquid = true;
        }};
        geothermalGenerator = new ThermalGenerator("geothermal-generator"){{
            requirements(Category.power, with(AtlantisItems.titanalloy, 40, AtlantisItems.structuralFrame, 30));
            powerProduction = 3f;
            size = 3; floating = true; minEfficiency = 0.0001f;
            placeableLiquid = true;
        }};
        bioGenerator = new ConsumeGenerator("bio-generator"){{
            requirements(Category.power, with(AtlantisItems.coral, 40, AtlantisItems.glassBatch, 20));
            powerProduction = 1.2f; itemDuration = 120f;
            consumeItem(AtlantisItems.kelp);
            placeableLiquid = true;
        }};
    }

    private static void loadProduction(){
        // 泵
        tidalPump = new Pump("tidal-pump"){{
            requirements(Category.liquid, with(AtlantisItems.coral, 15, AtlantisItems.coralDust, 10));
            pumpAmount = 7f / 60f; liquidCapacity = 20f;
        }};
        deepPump = new Pump("deep-pump"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 30, AtlantisItems.seaGlass, 25));
            pumpAmount = 0.2f; consumePower(0.3f); liquidCapacity = 80f;
            size = 2;
        }};

        // 钻头
        shallowDrill = new Drill("shallow-drill"){{
            requirements(Category.production, with(AtlantisItems.coral, 12));
            tier = 2; drillTime = 600f; size = 2;
            placeableLiquid = true;
        }};
        seabedDrill = new Drill("seabed-drill"){{
            requirements(Category.production, with(AtlantisItems.coral, 18, AtlantisItems.coralDust, 10));
            tier = 3; drillTime = 400f; size = 2;
            placeableLiquid = true;
        }};
        abyssalDrill = new Drill("abyssal-drill"){{
            requirements(Category.production, with(AtlantisItems.crystal, 35, AtlantisItems.coralDust, 30, AtlantisItems.logicCore, 20));
            tier = 4; drillTime = 280f; size = 3; hasPower = true;
            consumePower(1.10f);
            placeableLiquid = true; floating = true;
        }};

        // 墙矿机
        coralWallCrafter = new WallCrafter("coral-wall-crafter"){{
            requirements(Category.production, with(AtlantisItems.coral, 20, AtlantisItems.coralDust, 15));
            drillTime = 110f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.coral;
            placeableLiquid = true;
        }};
        sulfurWallCrafter = new WallCrafter("sulfur-wall-crafter"){{
            requirements(Category.production, with(AtlantisItems.coral, 25, AtlantisItems.coralDust, 20));
            drillTime = 100f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.sulfur; consumePower(0.6f);
            placeableLiquid = true;
        }};
        crystalWallCrafter = new WallCrafter("crystal-wall-crafter"){{
            requirements(Category.production, with(AtlantisItems.crystal, 30, AtlantisItems.logicCore, 10));
            drillTime = 90f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.rawCrystal; consumePower(1f);
            placeableLiquid = true;
        }};
    }

    private static void loadCore(){
        tideCore = new CoreBlock("tide-core"){{
            requirements(Category.effect, BuildVisibility.shown, with(AtlantisItems.coral, 1500, AtlantisItems.crystal, 800, AtlantisItems.coralDust, 500));
            alwaysUnlocked = true; isFirstTier = true;
            unitType = UnitTypes.alpha;
            health = 2500; itemCapacity = 5000;
            size = 4; buildCostMultiplier = 2f;
            unitCapModifier = 12;
            placeableLiquid = true; floating = true;
        }};
    }

    private static void loadDefense(){
        coralWall = new Wall("coral-wall"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 6));
            health = 200; placeableLiquid = true;
        }};
        coralWallLarge = new Wall("coral-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 24));
            health = 800; size = 2; placeableLiquid = true;
        }};
        crystalWall = new Wall("crystal-wall"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 6));
            health = 400; placeableLiquid = true;
        }};
        crystalWallLarge = new Wall("crystal-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 24));
            health = 1600; size = 2; placeableLiquid = true;
        }};
        abyssalWall = new Wall("abyssal-wall"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 6));
            health = 800; placeableLiquid = true;
        }};
        abyssalWallLarge = new Wall("abyssal-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 24));
            health = 3200; size = 2; placeableLiquid = true;
        }};

        coralGun = new ItemTurret("coral-gun"){{
            requirements(Category.turret, with(AtlantisItems.coral, 20, AtlantisItems.coralConcrete, 10));
            size = 2; health = 250; range = 110f; reload = 20f;
            ammo(
                AtlantisItems.coralSlug, new BasicBulletType(3f, 8){{ lifetime = 40f; width = 6f; height = 8f; }},
                AtlantisItems.crystalRound, new BasicBulletType(3.5f, 18){{ lifetime = 40f; width = 6f; height = 9f; }}
            );
            placeableLiquid = true;
        }};
        crystalHowitzer = new ItemTurret("crystal-howitzer"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 30, AtlantisItems.titanalloy, 20));
            size = 2; health = 350; range = 180f; reload = 60f;
            ammo(
                AtlantisItems.crystalRound, new ArtilleryBulletType(0.9f, 12f){{ lifetime = 200f; width = 8f; height = 8f; }},
                AtlantisItems.armorPiercer, new ArtilleryBulletType(1f, 22f){{ lifetime = 200f; width = 8f; height = 8f; }}
            );
            placeableLiquid = true;
        }};
        tidalArtillery = new ItemTurret("tidal-artillery"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.titanalloy, 30, AtlantisItems.logicCore, 15));
            size = 3; health = 600; range = 220f; reload = 70f;
            ammo(
                AtlantisItems.crystalRound, new ArtilleryBulletType(1f, 18f){{ lifetime = 220f; width = 9f; height = 9f; }},
                AtlantisItems.splitRound, new ArtilleryBulletType(1f, 20f){{ lifetime = 220f; width = 9f; height = 9f; fragBullets = 4; fragBullet = new BasicBulletType(2f, 6){{ lifetime = 20f; }}; }}
            );
            placeableLiquid = true;
        }};
        sonarGun = new ItemTurret("sonar-gun"){{
            requirements(Category.turret, with(AtlantisItems.sonarChip, 20, AtlantisItems.crystal, 20));
            size = 2; health = 300; range = 140f; reload = 30f;
            ammo(
                AtlantisItems.crystalRound, new BasicBulletType(3f, 10){{ lifetime = 45f; width = 5f; height = 9f; }}
            );
            placeableLiquid = true;
        }};
        abyssalTorpedo = new ItemTurret("abyssal-torpedo"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 10, AtlantisItems.titanalloy, 30));
            size = 2; health = 400; range = 180f; reload = 50f;
            ammo(
                AtlantisItems.torpedo, new BasicBulletType(2.4f, 30){{ lifetime = 70f; width = 5f; height = 9f; }}
            );
            placeableLiquid = true; floating = true;
        }};
    }
}
