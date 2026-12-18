package atlantis.content;

import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.logic.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.units.*;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 防御体系续：墙、门、炮塔、辅助防御。
 * 对应 docs/design/06-defense.md 的剩余条目；原 AtlantisBlocks 中的已实现项不重复。
 */
public final class AtlantisDefense{

    private AtlantisDefense(){}

    // 墙
    public static Wall reinforcedCoralWall, compositeWall, compositeWallLarge, ceramicWall, ceramicWallLarge;
    public static Wall honeycombWall, honeycombWallLarge, phaseWall, phaseWallLarge;
    public static Wall tidalWall, tidalWallLarge, lightningWall, magneticBarrier;
    public static Wall tidalBarrier, abyssalFortress, antimatterFortress;

    // 门
    public static Door coralDoor, crystalDoor, abyssalDoor, heavyDoor, phaseDoor;

    // 护盾墙
    public static ShieldWall coralShieldWall, crystalShieldWall, abyssalShieldWall, phaseShieldWall;

    // 炮塔
    public static ItemTurret crystalCannon, tideGun, twinTideGun, fluxGun, abyssalGun, arcGun;
    public static ItemTurret rapidCrystalGun, quantumGun, coralScatter, crystalScatter, tideScatter;
    public static ItemTurret springTideScatter, abyssalScatter, phaseScatter, sulfurCannon;
    public static ItemTurret abyssalCannon, splitTideCannon, plasmaCannon, phaseCannon, railgun, antimatterCannon;
    public static ItemTurret shallowTorpedo, torpedoTube, heavyTorpedo, depthChargeLauncher, submergedHowitzer;
    public static ItemTurret subLaunchSilo, phaseTorpedo, coralAa, tideAa, crystalAa, abyssalAa, sonarAa;
    public static ItemTurret phaseAa, quantumAa, tidalSurgeTower, sonarJammerTower, empTower;
    public static LaserTurret laserTurret, antimatterBeamTower;
    public static PowerTurret plasmaBeamTower;
    public static ItemTurret landSeaTurret, tidalPulseCannon, abyssalTorpedoArray, sonarScanGun;
    public static ItemTurret liquidNitrogenSprayer, coolantSprayer, plasmaSprayer, acidSprayer, enzymeSprayer;
    public static ItemTurret swarmMissileLauncher, rocketArtillery, vls, orbitalCannon, quantumCannon;
    public static ItemTurret phaseWell, coreTurret, starnetDefenseGun, antiShipGun, antiAirHeavyGun;
    public static ItemTurret antiSubCharge, hammerCannon;

    // 地雷
    public static ShockMine mine, sonarMine, torpedoMine, quantumMine;

    // 辅助防御
    public static RepairTurret coralRepairTower, crystalRepairTower, abyssalRepairTower, nanoRepairTower;
    public static MendProjector repairProjector;
    public static ForceProjector forceProjector, shieldTower;
    public static OverdriveProjector defenseBooster, overdriveProjector, coolantProjector;
    public static Radar sonarWatchtower;

    // 逻辑与照明
    public static LogicBlock microProcessor, logicProcessor, hyperProcessor, worldProcessor;
    public static MemoryBlock memoryCell, memoryBank;
    public static SwitchBlock switchBlock;
    public static LightBlock lamp, lampLarge;
    public static MessageBlock messageBoard;
    public static LogicDisplay logicDisplay, logicDisplayLarge;
    public static CanvasBlock canvas;

    public static void load(){
        loadWalls();
        loadDoors();
        loadTurrets();
        loadSpecial();
        loadMines();
        loadAuxiliary();
        loadLogic();
    }

    private static Weapon dummyWeapon(float reload, float damage){
        return new Weapon("atlantis-gun"){{
            this.reload = reload;
            bullet = new BasicBulletType(3f, damage){{
                lifetime = 40f;
                width = 7f;
                height = 9f;
            }};
        }};
    }

    private static void loadWalls(){
        reinforcedCoralWall = new Wall("reinforced-coral-wall"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 6, AtlantisItems.kelpFiber, 4));
            health = 320; placeableLiquid = true;
        }};
        compositeWall = new Wall("composite-wall"){{
            requirements(Category.defense, with(AtlantisItems.compositeArmor, 6));
            health = 1200; placeableLiquid = true;
        }};
        compositeWallLarge = new Wall("composite-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.compositeArmor, 24));
            health = 4800; size = 2; placeableLiquid = true;
        }};
        ceramicWall = new Wall("ceramic-wall"){{
            requirements(Category.defense, with(AtlantisItems.ceramicArmor, 6));
            health = 1400; placeableLiquid = true;
        }};
        ceramicWallLarge = new Wall("ceramic-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.ceramicArmor, 24));
            health = 5600; size = 2; placeableLiquid = true;
        }};
        honeycombWall = new Wall("honeycomb-wall"){{
            requirements(Category.defense, with(AtlantisItems.honeycombPanel, 6));
            health = 2000; placeableLiquid = true;
        }};
        honeycombWallLarge = new Wall("honeycomb-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.honeycombPanel, 24));
            health = 8000; size = 2; placeableLiquid = true;
        }};
        phaseWall = new Wall("phase-wall"){{
            requirements(Category.defense, with(AtlantisItems.phaseGem, 6));
            health = 3000; placeableLiquid = true;
        }};
        phaseWallLarge = new Wall("phase-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.phaseGem, 24));
            health = 12000; size = 2; placeableLiquid = true;
        }};
        tidalWall = new Wall("tidal-wall"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 8, AtlantisItems.sealant, 2));
            health = 500; placeableLiquid = true;
        }};
        tidalWallLarge = new Wall("tidal-wall-large"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 32, AtlantisItems.sealant, 8));
            health = 2000; size = 2; placeableLiquid = true;
        }};
        lightningWall = new Wall("lightning-wall"){{
            requirements(Category.defense, with(AtlantisItems.crystalCapacitor, 6, AtlantisItems.abyssalPlate, 6));
            health = 2200; lightningChance = 0.2f; lightningDamage = 20f;
            placeableLiquid = true;
        }};
        magneticBarrier = new Wall("magnetic-barrier"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 10, AtlantisItems.logicCore, 6));
            health = 2600; chanceDeflect = 0.15f;
            placeableLiquid = true;
        }};
        tidalBarrier = new Wall("tidal-barrier"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 10, AtlantisItems.sealant, 4));
            health = 1000; placeableLiquid = true;
        }};
        abyssalFortress = new Wall("abyssal-fortress"){{
            requirements(Category.defense, with(AtlantisItems.honeycombPanel, 30));
            health = 10000; size = 3; placeableLiquid = true;
        }};
        antimatterFortress = new Wall("antimatter-fortress"){{
            requirements(Category.defense, with(AtlantisItems.antimatterContainment, 30));
            health = 16000; size = 3; placeableLiquid = true;
        }};
    }

    private static void loadDoors(){
        coralDoor = new Door("coral-door"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 6));
            health = 300; placeableLiquid = true;
        }};
        crystalDoor = new Door("crystal-door"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 6));
            health = 600; placeableLiquid = true;
        }};
        abyssalDoor = new Door("abyssal-door"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 6));
            health = 1200; placeableLiquid = true;
        }};
        heavyDoor = new Door("heavy-door"){{
            requirements(Category.defense, with(AtlantisItems.honeycombPanel, 24));
            health = 4000; size = 2; placeableLiquid = true;
        }};
        phaseDoor = new Door("phase-door"){{
            requirements(Category.defense, with(AtlantisItems.phaseGem, 6));
            health = 3000; placeableLiquid = true;
        }};
    }

    private static void loadTurrets(){
        crystalCannon = new ItemTurret("crystal-cannon"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 30));
            size = 2; health = 300; range = 150f; reload = 30f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3f, 15){{ lifetime = 50f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        tideGun = new ItemTurret("tide-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 30));
            size = 2; health = 320; range = 160f; reload = 16f;
            ammo(AtlantisItems.splitRound, new BasicBulletType(3.2f, 14){{ lifetime = 50f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        twinTideGun = new ItemTurret("twin-tide-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 60, AtlantisItems.coralDust, 40));
            size = 2; health = 420; range = 165f; reload = 14f;
            ammo(AtlantisItems.splitRound, new BasicBulletType(3.2f, 12){{ lifetime = 50f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        fluxGun = new ItemTurret("flux-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.logicCore, 20));
            size = 2; health = 360; range = 170f; reload = 12f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3.4f, 13){{ lifetime = 52f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        abyssalGun = new ItemTurret("abyssal-gun"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 30, AtlantisItems.crystal, 40));
            size = 3; health = 700; range = 190f; reload = 26f;
            ammo(AtlantisItems.armorPiercer, new BasicBulletType(3.5f, 30){{ lifetime = 55f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        arcGun = new ItemTurret("arc-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystalCapacitor, 20, AtlantisItems.crystal, 30));
            size = 2; health = 360; range = 140f; reload = 22f;
            ammo(AtlantisItems.empRound, new BasicBulletType(3f, 16){{ lifetime = 45f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        rapidCrystalGun = new ItemTurret("rapid-crystal-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 30));
            size = 3; health = 750; range = 180f; reload = 10f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3.6f, 18){{ lifetime = 52f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        quantumGun = new ItemTurret("quantum-gun"){{
            requirements(Category.turret, with(AtlantisItems.quantumCrystal, 30, AtlantisItems.titanalloy, 40));
            size = 3; health = 1200; range = 200f; reload = 12f;
            ammo(AtlantisItems.phaseRound, new BasicBulletType(4f, 40){{ lifetime = 56f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        coralScatter = new ItemTurret("coral-scatter"){{
            requirements(Category.turret, with(AtlantisItems.coral, 30, AtlantisItems.coralDust, 20));
            size = 2; health = 260; range = 100f; reload = 22f;
            ammo(AtlantisItems.coralSlug, new FlakBulletType(3f, 6){{ lifetime = 30f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        crystalScatter = new ItemTurret("crystal-scatter"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 30));
            size = 2; health = 320; range = 110f; reload = 24f;
            ammo(AtlantisItems.crystalRound, new FlakBulletType(3.2f, 10){{ lifetime = 32f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        tideScatter = new ItemTurret("tide-scatter"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.coralDust, 40));
            size = 2; health = 360; range = 120f; reload = 20f;
            ammo(AtlantisItems.splitRound, new FlakBulletType(3.4f, 12){{ lifetime = 34f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        springTideScatter = new ItemTurret("spring-tide-scatter"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 70, AtlantisItems.titanalloy, 30));
            size = 3; health = 700; range = 130f; reload = 18f;
            ammo(AtlantisItems.splitRound, new FlakBulletType(3.5f, 16){{ lifetime = 36f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        abyssalScatter = new ItemTurret("abyssal-scatter"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 30, AtlantisItems.crystal, 40));
            size = 3; health = 750; range = 140f; reload = 22f;
            ammo(AtlantisItems.armorPiercer, new FlakBulletType(3.4f, 22){{ lifetime = 38f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        phaseScatter = new ItemTurret("phase-scatter"){{
            requirements(Category.turret, with(AtlantisItems.phaseGem, 30, AtlantisItems.crystal, 40));
            size = 3; health = 1100; range = 150f; reload = 20f;
            ammo(AtlantisItems.phaseRound, new FlakBulletType(3.6f, 30){{ lifetime = 40f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        sulfurCannon = new ItemTurret("sulfur-cannon"){{
            requirements(Category.turret, with(AtlantisItems.sulfur, 20, AtlantisItems.coralConcrete, 20));
            size = 1; health = 200; range = 160f; reload = 40f;
            ammo(AtlantisItems.sulfurIncendiary, new ArtilleryBulletType(0.9f, 10f){{ lifetime = 200f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        abyssalCannon = new ItemTurret("abyssal-cannon"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 40, AtlantisItems.crystal, 40));
            size = 3; health = 800; range = 230f; reload = 60f;
            ammo(AtlantisItems.armorPiercer, new ArtilleryBulletType(1f, 40f){{ lifetime = 240f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        splitTideCannon = new ItemTurret("split-tide-cannon"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 60, AtlantisItems.logicCore, 25));
            size = 3; health = 800; range = 220f; reload = 55f;
            ammo(AtlantisItems.splitRound, new ArtilleryBulletType(1f, 30f){{ lifetime = 230f; width = 9f; height = 9f; fragBullets = 4; fragBullet = new BasicBulletType(2f, 8){{ lifetime = 20f; }}; }});
            placeableLiquid = true;
        }};
        plasmaCannon = new ItemTurret("plasma-cannon"){{
            requirements(Category.turret, with(AtlantisItems.plasmaRound, 20, AtlantisItems.titanalloy, 30));
            size = 3; health = 900; range = 210f; reload = 45f;
            ammo(AtlantisItems.plasmaRound, new ArtilleryBulletType(1.1f, 45f){{ lifetime = 220f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        phaseCannon = new ItemTurret("phase-cannon"){{
            requirements(Category.turret, with(AtlantisItems.phaseRound, 30, AtlantisItems.phaseGem, 20));
            size = 3; health = 1300; range = 240f; reload = 50f;
            ammo(AtlantisItems.phaseRound, new ArtilleryBulletType(1.2f, 70f){{ lifetime = 240f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        railgun = new ItemTurret("railgun"){{
            requirements(Category.turret, with(AtlantisItems.empRound, 30, AtlantisItems.titanalloy, 60));
            size = 3; health = 1200; range = 300f; reload = 80f;
            ammo(AtlantisItems.empRound, new BasicBulletType(6f, 80){{ lifetime = 60f; width = 5f; height = 10f; pierce = true; pierceCap = 4; }});
            placeableLiquid = true;
        }};
        antimatterCannon = new ItemTurret("antimatter-cannon"){{
            requirements(Category.turret, with(AtlantisItems.antimatterRound, 20, AtlantisItems.antimatterContainment, 20));
            size = 4; health = 2400; range = 280f; reload = 90f;
            ammo(AtlantisItems.antimatterRound, new ArtilleryBulletType(1.3f, 160f){{ lifetime = 260f; width = 12f; height = 12f; }});
            placeableLiquid = true;
        }};
        shallowTorpedo = new ItemTurret("shallow-torpedo"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 10, AtlantisItems.crystal, 30));
            size = 2; health = 350; range = 160f; reload = 50f;
            ammo(AtlantisItems.torpedo, new BasicBulletType(2.6f, 30){{ lifetime = 65f; width = 5f; height = 9f; }});
            placeableLiquid = true;
        }};
        torpedoTube = new ItemTurret("torpedo-tube"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 20, AtlantisItems.titanalloy, 30));
            size = 2; health = 420; range = 170f; reload = 40f;
            ammo(AtlantisItems.torpedo, new BasicBulletType(2.8f, 25){{ lifetime = 65f; width = 5f; height = 9f; }});
            placeableLiquid = true;
        }};
        heavyTorpedo = new ItemTurret("heavy-torpedo"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 30, AtlantisItems.abyssalPlate, 30));
            size = 3; health = 800; range = 200f; reload = 70f;
            ammo(AtlantisItems.torpedo, new BasicBulletType(2.8f, 60){{ lifetime = 70f; width = 6f; height = 11f; }});
            placeableLiquid = true;
        }};
        depthChargeLauncher = new ItemTurret("depth-charge-launcher"){{
            requirements(Category.turret, with(AtlantisItems.depthCharge, 15, AtlantisItems.titanalloy, 30));
            size = 2; health = 400; range = 170f; reload = 55f;
            ammo(AtlantisItems.depthCharge, new ArtilleryBulletType(0.9f, 35f){{ lifetime = 200f; width = 8f; height = 8f; }});
            placeableLiquid = true;
        }};
        submergedHowitzer = new ItemTurret("submerged-howitzer"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 30, AtlantisItems.crystal, 40));
            size = 3; health = 700; range = 220f; reload = 60f;
            ammo(AtlantisItems.armorPiercer, new ArtilleryBulletType(1f, 35f){{ lifetime = 230f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        subLaunchSilo = new ItemTurret("sub-launch-silo"){{
            requirements(Category.turret, with(AtlantisItems.rocketPropellant, 20, AtlantisItems.titanalloy, 40));
            size = 3; health = 900; range = 320f; reload = 100f;
            ammo(AtlantisItems.rocketPropellant, new MissileBulletType(4f, 60){{ lifetime = 80f; width = 8f; height = 12f; }});
            placeableLiquid = true;
        }};
        phaseTorpedo = new ItemTurret("phase-torpedo"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 30, AtlantisItems.phaseGem, 20));
            size = 3; health = 1100; range = 210f; reload = 65f;
            ammo(AtlantisItems.torpedo, new BasicBulletType(3f, 90){{ lifetime = 72f; width = 6f; height = 11f; }});
            placeableLiquid = true;
        }};
        coralAa = new ItemTurret("coral-aa"){{
            requirements(Category.turret, with(AtlantisItems.coral, 30, AtlantisItems.coralDust, 20));
            size = 2; health = 260; range = 160f; reload = 20f;
            ammo(AtlantisItems.coralSlug, new FlakBulletType(3.2f, 6){{ lifetime = 30f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        tideAa = new ItemTurret("tide-aa"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 30));
            size = 2; health = 300; range = 180f; reload = 20f;
            ammo(AtlantisItems.splitRound, new FlakBulletType(3.4f, 10){{ lifetime = 32f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        crystalAa = new ItemTurret("crystal-aa"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.logicCore, 15));
            size = 2; health = 340; range = 190f; reload = 16f;
            ammo(AtlantisItems.crystalRound, new FlakBulletType(3.5f, 11){{ lifetime = 34f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        abyssalAa = new ItemTurret("abyssal-aa"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 30, AtlantisItems.crystal, 40));
            size = 3; health = 750; range = 200f; reload = 18f;
            ammo(AtlantisItems.armorPiercer, new FlakBulletType(3.5f, 18){{ lifetime = 36f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        sonarAa = new ItemTurret("sonar-aa"){{
            requirements(Category.turret, with(AtlantisItems.sonarCore, 20, AtlantisItems.crystal, 40));
            size = 3; health = 700; range = 220f; reload = 22f;
            ammo(AtlantisItems.sonarJammer, new FlakBulletType(3.6f, 20){{ lifetime = 38f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        phaseAa = new ItemTurret("phase-aa"){{
            requirements(Category.turret, with(AtlantisItems.phaseGem, 30, AtlantisItems.crystal, 40));
            size = 3; health = 1100; range = 210f; reload = 20f;
            ammo(AtlantisItems.phaseRound, new FlakBulletType(3.8f, 30){{ lifetime = 40f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        quantumAa = new ItemTurret("quantum-aa"){{
            requirements(Category.turret, with(AtlantisItems.quantumCrystal, 20, AtlantisItems.phaseGem, 20));
            size = 4; health = 1800; range = 230f; reload = 18f;
            ammo(AtlantisItems.phaseRound, new FlakBulletType(4f, 40){{ lifetime = 42f; width = 8f; height = 8f; }});
            placeableLiquid = true;
        }};
        tidalSurgeTower = new ItemTurret("tidal-surge-tower"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.titanalloy, 30));
            size = 3; health = 700; range = 150f; reload = 70f;
            ammo(AtlantisItems.crystalRound, new ArtilleryBulletType(1f, 25f){{ lifetime = 160f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        sonarJammerTower = new ItemTurret("sonar-jammer-tower"){{
            requirements(Category.turret, with(AtlantisItems.sonarJammer, 20, AtlantisItems.logicCore, 20));
            size = 3; health = 650; range = 200f; reload = 60f;
            ammo(AtlantisItems.sonarJammer, new BasicBulletType(3f, 10){{ lifetime = 60f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        empTower = new ItemTurret("emp-tower"){{
            requirements(Category.turret, with(AtlantisItems.empRound, 20, AtlantisItems.titanalloy, 30));
            size = 3; health = 750; range = 210f; reload = 70f;
            ammo(AtlantisItems.empRound, new BasicBulletType(3f, 20){{ lifetime = 60f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        laserTurret = new LaserTurret("laser-turret"){{
            requirements(Category.turret, with(AtlantisItems.laserCrystal, 20, AtlantisItems.titanalloy, 30));
            size = 3; health = 800; range = 200f; reload = 30f;
            shootType = new BasicBulletType(10f, 20){{ lifetime = 20f; width = 2f; height = 2f; }};
            placeableLiquid = true;
        }};
        plasmaBeamTower = new PowerTurret("plasma-beam-tower"){{
            requirements(Category.turret, with(AtlantisItems.plasmaCell, 20, AtlantisItems.opticalCrystal, 20));
            size = 3; health = 900; range = 210f; reload = 25f;
            shootType = new BasicBulletType(8f, 35){{ lifetime = 26f; width = 3f; height = 3f; }};
            placeableLiquid = true;
        }};
        antimatterBeamTower = new LaserTurret("antimatter-beam-tower"){{
            requirements(Category.turret, with(AtlantisItems.antimatterDrop, 15, AtlantisItems.quantumEngine, 15));
            size = 4; health = 2000; range = 260f; reload = 40f;
            shootType = new BasicBulletType(12f, 80){{ lifetime = 22f; width = 4f; height = 4f; }};
            placeableLiquid = true;
        }};
        landSeaTurret = new ItemTurret("land-sea-turret"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralConcrete, 30));
            size = 2; health = 400; range = 170f; reload = 30f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3.2f, 20){{ lifetime = 50f; width = 6f; height = 9f; }});
            placeableLiquid = true;
        }};
        tidalPulseCannon = new ItemTurret("tidal-pulse-cannon"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.logicCore, 20));
            size = 3; health = 800; range = 180f; reload = 60f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3.4f, 25){{ lifetime = 55f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        abyssalTorpedoArray = new ItemTurret("abyssal-torpedo-array"){{
            requirements(Category.turret, with(AtlantisItems.torpedo, 25, AtlantisItems.abyssalPlate, 30));
            size = 3; health = 900; range = 200f; reload = 45f;
            ammo(AtlantisItems.torpedo, new BasicBulletType(2.8f, 40){{ lifetime = 70f; width = 6f; height = 10f; }});
            placeableLiquid = true;
        }};
        sonarScanGun = new ItemTurret("sonar-scan-gun"){{
            requirements(Category.turret, with(AtlantisItems.sonarCore, 20, AtlantisItems.logicCore, 20));
            size = 2; health = 400; range = 200f; reload = 40f;
            ammo(AtlantisItems.sonarJammer, new BasicBulletType(3f, 12){{ lifetime = 60f; width = 6f; height = 6f; }});
            placeableLiquid = true;
        }};
        liquidNitrogenSprayer = new ItemTurret("liquid-nitrogen-sprayer"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralConcrete, 30));
            size = 2; health = 350; range = 90f; reload = 16f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(2.5f, 8){{ lifetime = 25f; width = 5f; height = 8f; }});
            placeableLiquid = true;
        }};
        coolantSprayer = new ItemTurret("coolant-sprayer"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 30));
            size = 2; health = 350; range = 90f; reload = 18f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(2.5f, 8){{ lifetime = 25f; width = 5f; height = 8f; }});
            placeableLiquid = true;
        }};
        plasmaSprayer = new ItemTurret("plasma-sprayer"){{
            requirements(Category.turret, with(AtlantisItems.plasmaCell, 20, AtlantisItems.coralConcrete, 30));
            size = 2; health = 400; range = 100f; reload = 14f;
            ammo(AtlantisItems.plasmaRound, new BasicBulletType(3f, 16){{ lifetime = 28f; width = 6f; height = 8f; }});
            placeableLiquid = true;
        }};
        acidSprayer = new ItemTurret("acid-sprayer"){{
            requirements(Category.turret, with(AtlantisItems.coral, 40, AtlantisItems.coralDust, 30));
            size = 2; health = 350; range = 95f; reload = 18f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(2.5f, 10){{ lifetime = 26f; width = 5f; height = 8f; }});
            placeableLiquid = true;
        }};
        enzymeSprayer = new ItemTurret("enzyme-sprayer"){{
            requirements(Category.turret, with(AtlantisItems.corrosiveEnzyme, 15, AtlantisItems.coralDust, 30));
            size = 2; health = 380; range = 100f; reload = 16f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(2.8f, 12){{ lifetime = 28f; width = 5f; height = 8f; }});
            placeableLiquid = true;
        }};
        swarmMissileLauncher = new ItemTurret("swarm-missile-launcher"){{
            requirements(Category.turret, with(AtlantisItems.rocketPropellant, 20, AtlantisItems.glassBatch, 40));
            size = 3; health = 700; range = 260f; reload = 45f;
            ammo(AtlantisItems.rocketPropellant, new MissileBulletType(3.8f, 25){{ lifetime = 70f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        rocketArtillery = new ItemTurret("rocket-artillery"){{
            requirements(Category.turret, with(AtlantisItems.rocketPropellant, 20, AtlantisItems.titanalloy, 30));
            size = 3; health = 800; range = 280f; reload = 70f;
            ammo(AtlantisItems.rocketPropellant, new ArtilleryBulletType(1.2f, 40f){{ lifetime = 240f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        vls = new ItemTurret("vls"){{
            requirements(Category.turret, with(AtlantisItems.rocketPropellant, 30, AtlantisItems.abyssalPlate, 40));
            size = 3; health = 1000; range = 340f; reload = 100f;
            ammo(AtlantisItems.rocketPropellant, new MissileBulletType(4.2f, 70){{ lifetime = 90f; width = 8f; height = 12f; }});
            placeableLiquid = true;
        }};
        orbitalCannon = new ItemTurret("orbital-cannon"){{
            requirements(Category.turret, with(AtlantisItems.starnetAlloy, 20, AtlantisItems.abyssalPlate, 40));
            size = 4; health = 1800; range = 400f; reload = 120f;
            ammo(AtlantisItems.rocketPropellant, new ArtilleryBulletType(1.4f, 100f){{ lifetime = 300f; width = 12f; height = 12f; }});
            placeableLiquid = true;
        }};
        quantumCannon = new ItemTurret("quantum-cannon"){{
            requirements(Category.turret, with(AtlantisItems.quantumCrystal, 20, AtlantisItems.phaseGem, 20));
            size = 4; health = 2000; range = 280f; reload = 80f;
            ammo(AtlantisItems.phaseRound, new ArtilleryBulletType(1.4f, 130f){{ lifetime = 260f; width = 12f; height = 12f; }});
            placeableLiquid = true;
        }};
        phaseWell = new ItemTurret("phase-well"){{
            requirements(Category.turret, with(AtlantisItems.phaseRound, 20, AtlantisItems.phaseGem, 20));
            size = 3; health = 1200; range = 200f; reload = 60f;
            ammo(AtlantisItems.phaseRound, new ArtilleryBulletType(1.1f, 50f){{ lifetime = 200f; width = 9f; height = 9f; }});
            placeableLiquid = true;
        }};
        coreTurret = new ItemTurret("core-turret"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.logicCore, 20));
            size = 3; health = 900; range = 220f; reload = 40f;
            ammo(AtlantisItems.crystalRound, new BasicBulletType(3.6f, 30){{ lifetime = 56f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        starnetDefenseGun = new ItemTurret("starnet-defense-gun"){{
            requirements(Category.turret, with(AtlantisItems.starnetAlloy, 20, AtlantisItems.rocketPropellant, 20));
            size = 3; health = 1100; range = 260f; reload = 50f;
            ammo(AtlantisItems.rocketPropellant, new BasicBulletType(4f, 40){{ lifetime = 60f; width = 7f; height = 10f; }});
            placeableLiquid = true;
        }};
        antiShipGun = new ItemTurret("anti-ship-gun"){{
            requirements(Category.turret, with(AtlantisItems.abyssalPlate, 40, AtlantisItems.crystal, 50));
            size = 3; health = 1000; range = 240f; reload = 70f;
            ammo(AtlantisItems.crystalRound, new ArtilleryBulletType(1.2f, 60f){{ lifetime = 240f; width = 10f; height = 10f; }});
            placeableLiquid = true;
        }};
        antiAirHeavyGun = new ItemTurret("anti-air-heavy-gun"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 40));
            size = 3; health = 850; range = 230f; reload = 30f;
            ammo(AtlantisItems.crystalRound, new FlakBulletType(3.8f, 20){{ lifetime = 40f; width = 7f; height = 7f; }});
            placeableLiquid = true;
        }};
        antiSubCharge = new ItemTurret("anti-sub-charge"){{
            requirements(Category.turret, with(AtlantisItems.depthCharge, 20, AtlantisItems.titanalloy, 30));
            size = 2; health = 500; range = 160f; reload = 45f;
            ammo(AtlantisItems.depthCharge, new ArtilleryBulletType(0.9f, 30f){{ lifetime = 200f; width = 8f; height = 8f; }});
            placeableLiquid = true;
        }};
        hammerCannon = new ItemTurret("hammer-cannon"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 50, AtlantisItems.titanalloy, 30));
            size = 3; health = 800; range = 150f; reload = 55f;
            ammo(AtlantisItems.armorPiercer, new BasicBulletType(3f, 50){{ lifetime = 45f; width = 8f; height = 10f; }});
            placeableLiquid = true;
        }};
    }

    private static void loadSpecial(){
        // 护盾墙
        coralShieldWall = new ShieldWall("coral-shield-wall"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 6));
            health = 300; placeableLiquid = true;
        }};
        crystalShieldWall = new ShieldWall("crystal-shield-wall"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 6));
            health = 600; placeableLiquid = true;
        }};
        abyssalShieldWall = new ShieldWall("abyssal-shield-wall"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 6));
            health = 1200; size = 2; placeableLiquid = true;
        }};
        phaseShieldWall = new ShieldWall("phase-shield-wall"){{
            requirements(Category.defense, with(AtlantisItems.phaseGem, 24));
            health = 2500; size = 2; placeableLiquid = true;
        }};
    }

    private static void loadMines(){
        mine = new ShockMine("mine"){{
            requirements(Category.defense, with(AtlantisItems.coralConcrete, 6));
            tileDamage = 5f; damage = 15f; length = 10; placeableLiquid = true;
        }};
        sonarMine = new ShockMine("sonar-mine"){{
            requirements(Category.defense, with(AtlantisItems.sonarChip, 6));
            tileDamage = 6f; damage = 18f; length = 10; placeableLiquid = true;
        }};
        torpedoMine = new ShockMine("torpedo-mine"){{
            requirements(Category.defense, with(AtlantisItems.torpedo, 4));
            tileDamage = 8f; damage = 24f; length = 12; placeableLiquid = true;
        }};
        quantumMine = new ShockMine("quantum-mine"){{
            requirements(Category.defense, with(AtlantisItems.phaseRound, 4));
            tileDamage = 12f; damage = 40f; length = 14; placeableLiquid = true;
        }};
    }

    private static void loadAuxiliary(){
        coralRepairTower = new RepairTurret("coral-repair-tower"){{
            requirements(Category.defense, with(AtlantisItems.coral, 30));
            repairRadius = 60f; repairSpeed = 0.3f;
            placeableLiquid = true;
        }};
        crystalRepairTower = new RepairTurret("crystal-repair-tower"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 30));
            repairRadius = 80f; repairSpeed = 0.5f;
            placeableLiquid = true;
        }};
        abyssalRepairTower = new RepairTurret("abyssal-repair-tower"){{
            requirements(Category.defense, with(AtlantisItems.abyssalPlate, 20));
            size = 2; repairRadius = 120f; repairSpeed = 0.8f;
            placeableLiquid = true;
        }};
        nanoRepairTower = new RepairTurret("nano-repair-tower"){{
            requirements(Category.defense, with(AtlantisItems.nanoRepair, 20));
            size = 2; repairRadius = 140f; repairSpeed = 1.2f;
            placeableLiquid = true;
        }};
        repairProjector = new MendProjector("repair-projector"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 40, AtlantisItems.coral, 60));
            range = 70f; healPercent = 10f; placeableLiquid = true;
        }};
        forceProjector = new ForceProjector("force-projector"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 50, AtlantisItems.abyssalPlate, 30));
            radius = 110f; shieldHealth = 800f; placeableLiquid = true;
        }};
        shieldTower = new ForceProjector("shield-tower"){{
            requirements(Category.defense, with(AtlantisItems.phaseGem, 20, AtlantisItems.abyssalPlate, 40));
            size = 2; radius = 150f; shieldHealth = 1600f; placeableLiquid = true;
        }};
        defenseBooster = new OverdriveProjector("defense-booster"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 50, AtlantisItems.logicCore, 20));
            range = 90f; speedBoost = 1.3f; placeableLiquid = true;
        }};
        overdriveProjector = new OverdriveProjector("overdrive-projector"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 60, AtlantisItems.logicCore, 30));
            range = 110f; speedBoost = 1.5f; placeableLiquid = true;
        }};
        coolantProjector = new OverdriveProjector("coolant-projector"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 50, AtlantisItems.sealant, 20));
            range = 100f; speedBoost = 1.25f; placeableLiquid = true;
        }};
        sonarWatchtower = new Radar("sonar-watchtower"){{
            requirements(Category.defense, with(AtlantisItems.sonarCore, 20));
            placeableLiquid = true;
        }};
    }

    private static void loadLogic(){
        microProcessor = new LogicBlock("micro-processor"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 20));
            instructionsPerTick = 2; placeableLiquid = true;
        }};
        logicProcessor = new LogicBlock("logic-processor"){{
            requirements(Category.logic, with(AtlantisItems.sonarChip, 20, AtlantisItems.crystal, 30));
            instructionsPerTick = 8; placeableLiquid = true;
        }};
        hyperProcessor = new LogicBlock("hyper-processor"){{
            requirements(Category.logic, with(AtlantisItems.sonarChip, 40, AtlantisItems.logicCore, 20));
            instructionsPerTick = 25; placeableLiquid = true;
        }};
        worldProcessor = new LogicBlock("world-processor"){{
            requirements(Category.logic, with(AtlantisItems.logicCore, 40, AtlantisItems.sonarCrystal, 20));
            instructionsPerTick = 12; placeableLiquid = true;
        }};
        memoryCell = new MemoryBlock("memory-cell"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 20));
            memoryCapacity = 32; placeableLiquid = true;
        }};
        memoryBank = new MemoryBlock("memory-bank"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 40, AtlantisItems.logicCore, 20));
            memoryCapacity = 256; placeableLiquid = true;
        }};
        switchBlock = new SwitchBlock("switch-block"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 10));
            placeableLiquid = true;
        }};
        lamp = new LightBlock("lamp"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 10, AtlantisItems.coralDust, 10));
            radius = 120f; placeableLiquid = true;
        }};
        lampLarge = new LightBlock("lamp-large"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 30, AtlantisItems.coralDust, 30));
            radius = 220f; size = 2; placeableLiquid = true;
        }};
        messageBoard = new MessageBlock("message-board"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 10, AtlantisItems.coralDust, 10));
            placeableLiquid = true;
        }};
        logicDisplay = new LogicDisplay("logic-display"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.sonarChip, 10));
            displaySize = 64; placeableLiquid = true;
        }};
        logicDisplayLarge = new LogicDisplay("logic-display-large"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 50, AtlantisItems.sonarChip, 30));
            displaySize = 128; size = 2; placeableLiquid = true;
        }};
        canvas = new CanvasBlock("canvas"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 10, AtlantisItems.coralDust, 10));
            placeableLiquid = true;
        }};
    }
}
