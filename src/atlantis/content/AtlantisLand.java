package atlantis.content;

import arc.graphics.Color;
import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.game.Team;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.units.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 突弥尔（黄色，友方）与 Crux（原版红方，敌方）的陆基内容。
 *
 * 全部是「亚特兰蒂斯特产」的陆基版本：用陆基砖、陆基套件、星晶、Crux 重板等建造，
 * 不复用原版方块，不新增水下敌人。对应 docs/design/09-land-content.md。
 */
public final class AtlantisLand{

    private AtlantisLand(){}

    // ---- 突弥尔陆基建筑 ----
    public static Drill starmelDrill, starmelDrillElectric;
    public static GenericCrafter starmelFactory, starmelVentCondenser, starmelSupplyStation, starmelStarDepot;
    public static ItemTurret starmelTurret, starmelRocketTurret, starmelAaTurret, starmelHeavyTurret, starmelStarTurret;
    public static Wall starmelWall, starmelWallLarge;
    public static Door starmelDoor;
    public static Conveyor starmelConveyor;
    public static Conduit starmelConduit;
    public static Battery starmelBattery;
    public static PowerNode starmelNode;
    public static WallCrafter starmelWallCrafter;
    public static UnitFactory starmelUnitFactory;

    // ---- Crux 陆基建筑 ----
    public static Drill cruxDrill, cruxDrillElectric;
    public static GenericCrafter cruxFactory, cruxSmelter, cruxSupply;
    public static ItemTurret cruxTurret, cruxHeavyCannon, cruxAa, cruxHowitzer, cruxStarTurret;
    public static Wall cruxWall, cruxWallLarge, cruxHeavyWall;
    public static Conveyor cruxConveyor;
    public static Conduit cruxConduit;
    public static PowerNode cruxNode;
    public static Battery cruxBattery;
    public static WallCrafter cruxWallCrafter;
    public static UnitFactory cruxUnitFactory;
    public static ForceProjector cruxShield;

    // ---- 地形与矿点 ----
    public static OreBlock starmelLandOre, starmelStarOre, cruxLandOre;
    public static Wall cruxBasalt;
    public static Floor starmelFortFloor, cruxTrench;
    public static Prop landRuins, starmelCommTower, cruxBarracks, starnetLanding;

    // ---- 陆基单位 ----
    public static UnitType starmelMech, starmelTank, starmelApc, starmelFlyer, starmelEngineer, starmelStarMech;
    public static UnitType cruxMech, cruxTank, cruxArtillery, cruxDestroyerMech, cruxGunship, cruxCommand;

    public static void load(){
        loadTerrain();
        loadUnits();
        loadStarmel();
        loadCrux();
    }

    private static void loadTerrain(){
        starmelLandOre = new OreBlock("ore-starmel-land", AtlantisItems.landBrick);
        starmelStarOre = new OreBlock("ore-starmel-star", AtlantisItems.starCrystal);
        cruxLandOre = new OreBlock("ore-crux-land", mindustry.content.Items.copper);
        cruxBasalt = new Wall("crux-basalt"){{
            health = 600; placeableLiquid = false;
        }};
        starmelFortFloor = new Floor("starmel-fort-floor");
        starmelFortFloor.speedMultiplier = 0.9f;
        cruxTrench = new Floor("crux-trench");
        cruxTrench.speedMultiplier = 0.7f;
        landRuins = new Prop("land-ruins");
        starmelCommTower = new Prop("starmel-comm-tower");
        cruxBarracks = new Prop("crux-barracks");
        starnetLanding = new Prop("starnet-landing");
    }

    private static void loadStarmel(){
        starmelDrill = new Drill("starmel-land-drill"){{
            requirements(Category.production, with(AtlantisItems.landBrick, 30));
            tier = 2; drillTime = 500f; size = 2;
        }};
        starmelDrillElectric = new Drill("starmel-land-drill-electric"){{
            requirements(Category.production, with(AtlantisItems.landBrick, 40, AtlantisItems.landKit, 10));
            tier = 3; drillTime = 320f; size = 2;
            consumePower(0.8f);
        }};
        starmelFactory = new GenericCrafter("starmel-land-factory"){{
            requirements(Category.crafting, with(AtlantisItems.landBrick, 50, AtlantisItems.landKit, 15));
            craftTime = 80f;
            consumeItems(with(AtlantisItems.landBrick, 1));
            consumePower(1f);
            outputItem = new ItemStack(AtlantisItems.landKit, 1);
        }};
        starmelVentCondenser = new GenericCrafter("starmel-vent-condenser"){{
            requirements(Category.crafting, with(AtlantisItems.landBrick, 50, AtlantisItems.ventCondensate, 10));
            craftTime = 90f;
            consumeItems(with(AtlantisItems.landBrick, 1, AtlantisItems.ventCondensate, 1));
            consumePower(1f);
            outputItem = new ItemStack(AtlantisItems.starCrystal, 1);
        }};
        starmelSupplyStation = new GenericCrafter("starmel-supply-station"){{
            requirements(Category.crafting, with(AtlantisItems.landBrick, 60, AtlantisItems.landKit, 20));
            craftTime = 90f;
            consumeItems(with(AtlantisItems.landKit, 1, AtlantisItems.ventCondensate, 1));
            consumePower(1.5f);
            outputItem = new ItemStack(AtlantisItems.supplyCrate, 1);
        }};
        starmelStarDepot = new GenericCrafter("starmel-star-depot"){{
            requirements(Category.crafting, with(AtlantisItems.landBrick, 80, AtlantisItems.starCrystal, 10));
            craftTime = 100f;
            consumeItems(with(AtlantisItems.starCrystal, 1, AtlantisItems.landKit, 1));
            consumePower(2f);
            outputItem = new ItemStack(AtlantisItems.starnetFuel, 1);
        }};
        starmelTurret = new ItemTurret("starmel-land-turret"){{
            requirements(Category.turret, with(AtlantisItems.landBrick, 40, AtlantisItems.landKit, 10));
            size = 2; health = 400; range = 160f; reload = 30f;
            ammo(AtlantisItems.landBrick, new BasicBulletType(3f, 18){{ lifetime = 50f; width = 6f; height = 9f; }});
        }};
        starmelRocketTurret = new ItemTurret("starmel-rocket-turret"){{
            requirements(Category.turret, with(AtlantisItems.landBrick, 60, AtlantisItems.landKit, 15));
            size = 2; health = 450; range = 220f; reload = 50f;
            ammo(AtlantisItems.landKit, new MissileBulletType(3.6f, 30){{ lifetime = 70f; width = 7f; height = 10f; }});
        }};
        starmelAaTurret = new ItemTurret("starmel-aa-turret"){{
            requirements(Category.turret, with(AtlantisItems.landBrick, 40, AtlantisItems.landKit, 10));
            size = 2; health = 380; range = 180f; reload = 20f;
            ammo(AtlantisItems.landBrick, new FlakBulletType(3.2f, 8){{ lifetime = 32f; width = 6f; height = 6f; }});
        }};
        starmelHeavyTurret = new ItemTurret("starmel-heavy-turret"){{
            requirements(Category.turret, with(AtlantisItems.landBrick, 80, AtlantisItems.landKit, 30));
            size = 3; health = 800; range = 240f; reload = 60f;
            ammo(AtlantisItems.landKit, new ArtilleryBulletType(1f, 45f){{ lifetime = 240f; width = 9f; height = 9f; }});
        }};
        starmelStarTurret = new ItemTurret("starmel-star-crystal-turret"){{
            requirements(Category.turret, with(AtlantisItems.landBrick, 100, AtlantisItems.starCrystal, 20));
            size = 4; health = 1600; range = 280f; reload = 80f;
            ammo(AtlantisItems.starCrystal, new ArtilleryBulletType(1.3f, 100f){{ lifetime = 260f; width = 12f; height = 12f; }});
        }};
        starmelWall = new Wall("starmel-land-wall"){{
            requirements(Category.defense, with(AtlantisItems.landBrick, 6));
            health = 500;
        }};
        starmelWallLarge = new Wall("starmel-land-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.landBrick, 24));
            health = 2000; size = 2;
        }};
        starmelDoor = new Door("starmel-land-door"){{
            requirements(Category.defense, with(AtlantisItems.landBrick, 6));
            health = 500;
        }};
        starmelConveyor = new Conveyor("starmel-land-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.landBrick, 1));
            health = 60; speed = 0.0801f; displayedSpeed = 10f;
        }};
        starmelConduit = new Conduit("starmel-land-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.landBrick, 1));
            liquidCapacity = 20f; health = 50;
        }};
        starmelBattery = new Battery("starmel-land-battery"){{
            requirements(Category.power, with(AtlantisItems.landBrick, 20));
            consumePowerBuffered(4000f);
        }};
        starmelNode = new PowerNode("starmel-land-node"){{
            requirements(Category.power, with(AtlantisItems.landBrick, 2));
            maxNodes = 10; laserRange = 6;
        }};
        starmelWallCrafter = new WallCrafter("starmel-land-wall-crafter"){{
            requirements(Category.production, with(AtlantisItems.landBrick, 30));
            drillTime = 110f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.landBrick;
        }};
        starmelUnitFactory = new UnitFactory("starmel-land-unit-factory"){{
            requirements(Category.units, with(AtlantisItems.landBrick, 120, AtlantisItems.landKit, 40));
            plans = arc.struct.Seq.with(new mindustry.world.blocks.units.UnitFactory.UnitPlan(starmelMech, 60f * 30f,
                with(AtlantisItems.landBrick, 30, AtlantisItems.landKit, 10)));
            size = 3;
            consumePower(1.2f);
        }};
    }

    private static void loadCrux(){
        cruxDrill = new Drill("crux-land-drill"){{
            requirements(Category.production, with(AtlantisItems.cruxPlate, 30));
            tier = 2; drillTime = 500f; size = 2;
        }};
        cruxDrillElectric = new Drill("crux-land-drill-electric"){{
            requirements(Category.production, with(AtlantisItems.cruxPlate, 40));
            tier = 3; drillTime = 320f; size = 2;
            consumePower(0.8f);
        }};
        cruxFactory = new GenericCrafter("crux-land-factory"){{
            requirements(Category.crafting, with(AtlantisItems.cruxPlate, 50));
            craftTime = 80f;
            consumeItems(with(AtlantisItems.cruxPlate, 1));
            consumePower(1f);
            outputItem = new ItemStack(mindustry.content.Items.copper, 1);
        }};
        cruxSmelter = new GenericCrafter("crux-land-smelter"){{
            requirements(Category.crafting, with(AtlantisItems.cruxPlate, 50));
            craftTime = 80f;
            consumeItems(with(AtlantisItems.cruxPlate, 1));
            consumePower(1f);
            outputItem = new ItemStack(mindustry.content.Items.lead, 1);
        }};
        cruxTurret = new ItemTurret("crux-land-turret"){{
            requirements(Category.turret, with(AtlantisItems.cruxPlate, 40));
            size = 2; health = 400; range = 160f; reload = 30f;
            ammo(AtlantisItems.cruxPlate, new BasicBulletType(3f, 18){{ lifetime = 50f; width = 6f; height = 9f; }});
        }};
        cruxHeavyCannon = new ItemTurret("crux-heavy-cannon"){{
            requirements(Category.turret, with(AtlantisItems.cruxPlate, 60));
            size = 3; health = 800; range = 240f; reload = 60f;
            ammo(AtlantisItems.cruxPlate, new ArtilleryBulletType(1f, 45f){{ lifetime = 240f; width = 9f; height = 9f; }});
        }};
        cruxAa = new ItemTurret("crux-aa"){{
            requirements(Category.turret, with(AtlantisItems.cruxPlate, 40));
            size = 2; health = 380; range = 180f; reload = 20f;
            ammo(AtlantisItems.cruxPlate, new FlakBulletType(3.2f, 8){{ lifetime = 32f; width = 6f; height = 6f; }});
        }};
        cruxHowitzer = new ItemTurret("crux-howitzer"){{
            requirements(Category.turret, with(AtlantisItems.cruxPlate, 60));
            size = 3; health = 800; range = 220f; reload = 60f;
            ammo(AtlantisItems.cruxPlate, new ArtilleryBulletType(1f, 50f){{ lifetime = 240f; width = 9f; height = 9f; }});
        }};
        cruxStarTurret = new ItemTurret("crux-star-crystal-turret"){{
            requirements(Category.turret, with(AtlantisItems.cruxPlate, 100, AtlantisItems.starCrystal, 20));
            size = 4; health = 1600; range = 280f; reload = 80f;
            ammo(AtlantisItems.starCrystal, new ArtilleryBulletType(1.3f, 100f){{ lifetime = 260f; width = 12f; height = 12f; }});
        }};
        cruxWall = new Wall("crux-land-wall"){{
            requirements(Category.defense, with(AtlantisItems.cruxPlate, 6));
            health = 600;
        }};
        cruxWallLarge = new Wall("crux-land-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.cruxPlate, 24));
            health = 2400; size = 2;
        }};
        cruxHeavyWall = new Wall("crux-heavy-wall"){{
            requirements(Category.defense, with(AtlantisItems.cruxPlate, 12));
            health = 1200;
        }};
        cruxConveyor = new Conveyor("crux-land-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.cruxPlate, 1));
            health = 60; speed = 0.08f; displayedSpeed = 10f;
        }};
        cruxConduit = new Conduit("crux-land-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.cruxPlate, 1));
            liquidCapacity = 20f; health = 50;
        }};
        cruxNode = new PowerNode("crux-land-node"){{
            requirements(Category.power, with(AtlantisItems.cruxPlate, 2));
            maxNodes = 10; laserRange = 6;
        }};
        cruxBattery = new Battery("crux-land-battery"){{
            requirements(Category.power, with(AtlantisItems.cruxPlate, 20));
            consumePowerBuffered(4000f);
        }};
        cruxWallCrafter = new WallCrafter("crux-land-wall-crafter"){{
            requirements(Category.production, with(AtlantisItems.cruxPlate, 30));
            drillTime = 110f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.cruxPlate;
        }};
        cruxUnitFactory = new UnitFactory("crux-land-unit-factory"){{
            requirements(Category.units, with(AtlantisItems.cruxPlate, 120));
            plans = arc.struct.Seq.with(new mindustry.world.blocks.units.UnitFactory.UnitPlan(cruxMech, 60f * 30f,
                with(AtlantisItems.cruxPlate, 30)));
            size = 3;
            consumePower(1.2f);
        }};
        cruxSupply = new GenericCrafter("crux-land-supply"){{
            requirements(Category.crafting, with(AtlantisItems.cruxPlate, 60));
            craftTime = 90f;
            consumeItems(with(AtlantisItems.cruxPlate, 1));
            consumePower(1f);
            outputItem = new ItemStack(AtlantisItems.supplyCrate, 1);
        }};
        cruxShield = new ForceProjector("crux-land-shield"){{
            requirements(Category.defense, with(AtlantisItems.cruxPlate, 80));
            radius = 100f; shieldHealth = 800f;
        }};
    }

    private static void loadUnits(){
        starmelMech = unit("starmel-land-mech", MechUnit::create, 500f, 0.55f, 12f, Category.units);
        starmelTank = unit("starmel-land-tank", TankUnit::create, 900f, 0.5f, 18f, Category.units);
        starmelApc = unit("starmel-apc", TankUnit::create, 700f, 0.55f, 16f, Category.units);
        starmelFlyer = unit("starmel-flyer", UnitEntity::create, 600f, 2.0f, 15f, Category.units);
        starmelFlyer.flying = true;
        starmelEngineer = unit("starmel-engineer", LegsUnit::create, 400f, 0.6f, 12f, Category.units);
        starmelStarMech = unit("starmel-star-mech", MechUnit::create, 1600f, 0.5f, 22f, Category.units);
        starmelStarMech.armor = 10f;

        cruxMech = unit("crux-land-mech", MechUnit::create, 400f, 0.55f, 12f, Category.units);
        cruxTank = unit("crux-land-tank", TankUnit::create, 800f, 0.5f, 17f, Category.units);
        cruxArtillery = unit("crux-artillery", TankUnit::create, 900f, 0.45f, 19f, Category.units);
        cruxDestroyerMech = unit("crux-destroyer-mech", LegsUnit::create, 1100f, 0.5f, 20f, Category.units);
        cruxGunship = unit("crux-gunship", UnitEntity::create, 900f, 1.7f, 18f, Category.units);
        cruxGunship.flying = true;
        cruxCommand = unit("crux-command", TankUnit::create, 1800f, 0.45f, 26f, Category.units);
        cruxCommand.armor = 10f;
    }

    private static UnitType unit(String name, arc.func.Prov<Unit> construct, float health, float speed, float hitSize, Category cat){
        return new UnitType(name){{
            constructor = construct;
            this.health = health;
            this.speed = speed;
            this.hitSize = hitSize;
            drag = 0.3f;
            accel = 0.5f;
        }};
    }
}
