package atlantis.content;

import arc.func.Prov;
import arc.struct.Seq;
import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.blocks.units.*;
import mindustry.world.blocks.units.UnitFactory.UnitPlan;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 单位。
 *
 * 玩家单位以水下/两栖/悬浮为主（naval / hover / crawl / fly / legs），
 * 孢子（敌方）以生物浮空/寄生为主。数值对齐原版同档位。
 * 每个单位显式指定 constructor，避免依赖自动映射。
 */
public final class AtlantisUnits{

    private AtlantisUnits(){}

    // ---- 玩家：海军（24）----
    public static UnitType coralBoat, tidalBoat, tidalGunboat, crystalBoat, crystalFrigate, tidalDestroyer;
    public static UnitType abyssalSub, sonarSub, abyssalCruiser, tidalBattleship, phaseSub, quantumSub;
    public static UnitType abyssalCarrier, flagship, coralTransport, crystalSupply, tidalRepair, deepEngineer;
    public static UnitType sonarScout, torpedoBoat, aaFrigate, minelayer, minesweeper, trawler;

    // ---- 玩家：两栖/悬浮（20）----
    public static UnitType tideCrawler, coralCrab, crystalBeetle, tidalHover, crystalHover, abyssalHover;
    public static UnitType sonarHover, tidalHoverTank, phaseHover, quantumHover, coralCrawler, crystalCrawler;
    public static UnitType deepCrawler, morphCrawler, hoverRepair, hoverShield, amphibiousCommand, abyssalSurveyor;
    public static UnitType seaTransport, amphibiousFlagship;

    // ---- 玩家：空中（18）----
    public static UnitType gullDrone, coralFlyer, tidalFighter, crystalBomber, tidalHeli, sonarAwacs;
    public static UnitType abyssalBomber, tidalGunship, plasmaFighter, phaseFighter, quantumFighter;
    public static UnitType tidalTransport, flyRepair, flyShield, abyssalScout, starnetShuttle, flyCarrier, airFlagship;

    // ---- 玩家：地面（12）----
    public static UnitType coralMech, crystalMech, tidalTank, abyssalTank, sonarCar, phaseMech;
    public static UnitType quantumTank, miningMech, builderMech, tunnelBorer, landVehicle, landHeavyTank;

    // ---- 敌方：孢子（14）----
    public static UnitType sporeMite, sporeFloater, sporeFly, sporeSpitter, sporeParasite, sporeBeast;
    public static UnitType sporeMother, sporeHive, sporeMist, sporeSwimmer, sporeLeviathan, sporeReaper;
    public static UnitType sporeLord, sporeQueen;

    // ---- 单位工厂 ----
    public static UnitFactory navalFactory, amphibiousFactory, airFactory, heavyFactory;

    public static void load(){
        loadNaval();
        loadAmphibious();
        loadAir();
        loadGround();
        loadSpore();
        loadFactories();
    }

    /** 通用战斗单位构造。 */
    private static UnitType make(String name, Prov<Unit> construct, float health, float speed, float hitSize){
        return new UnitType(name){{
            constructor = construct;
            this.health = health;
            this.speed = speed;
            this.hitSize = hitSize;
            drag = 0.3f;
            accel = 0.5f;
        }};
    }

    private static Weapon withGun(String name, float reload, float damage, float bulletSpeed, float lifetime){
        return new Weapon(name){{
            this.reload = reload;
            bullet = new BasicBulletType(bulletSpeed, damage){{
                this.lifetime = lifetime;
                width = 7f;
                height = 9f;
            }};
        }};
    }

    private static void loadNaval(){
        coralBoat = make("coral-boat", UnitWaterMove::create, 150f, 0.9f, 10f);
        coralBoat.weapons.add(withGun("coral-gun", 14f, 9f, 2.5f, 40f));

        tidalBoat = make("tidal-boat", UnitWaterMove::create, 250f, 1.0f, 12f);
        tidalBoat.weapons.add(withGun("tidal-gun", 12f, 15f, 2.8f, 42f));

        tidalGunboat = make("tidal-gunboat", UnitWaterMove::create, 480f, 0.85f, 15f);
        tidalGunboat.weapons.add(withGun("tidal-cannon", 30f, 34f, 3.0f, 50f));

        crystalBoat = make("crystal-boat", UnitWaterMove::create, 380f, 1.0f, 12f);
        crystalBoat.weapons.add(withGun("crystal-gun", 18f, 22f, 3.4f, 44f));

        crystalFrigate = make("crystal-frigate", UnitWaterMove::create, 700f, 0.8f, 18f);
        crystalFrigate.weapons.add(withGun("frigate-cannon", 32f, 46f, 3.2f, 50f));

        tidalDestroyer = make("tidal-destroyer", UnitWaterMove::create, 800f, 0.75f, 19f);
        tidalDestroyer.weapons.add(withGun("destroyer-cannon", 42f, 55f, 3.4f, 55f));

        abyssalSub = make("abyssal-sub", UnitWaterMove::create, 500f, 0.7f, 14f);
        abyssalSub.weapons.add(withGun("torpedo-tube", 60f, 60f, 3.0f, 60f));

        sonarSub = make("sonar-sub", UnitWaterMove::create, 620f, 0.7f, 15f);
        sonarSub.weapons.add(withGun("sonar-torpedo", 65f, 70f, 3.1f, 60f));

        abyssalCruiser = make("abyssal-cruiser", UnitWaterMove::create, 1300f, 0.65f, 24f);
        abyssalCruiser.armor = 6f;
        abyssalCruiser.weapons.add(withGun("cruiser-cannon", 50f, 80f, 3.5f, 60f));

        tidalBattleship = make("tidal-battleship", UnitWaterMove::create, 1600f, 0.6f, 26f);
        tidalBattleship.armor = 8f;
        tidalBattleship.weapons.add(withGun("battleship-cannon", 70f, 120f, 3.6f, 65f));

        phaseSub = make("phase-sub", UnitWaterMove::create, 1000f, 0.7f, 18f);
        phaseSub.armor = 8f;
        phaseSub.weapons.add(withGun("phase-torpedo", 70f, 140f, 3.2f, 62f));

        quantumSub = make("quantum-sub", UnitWaterMove::create, 1100f, 0.7f, 18f);
        quantumSub.armor = 9f;
        quantumSub.weapons.add(withGun("quantum-torpedo", 80f, 160f, 3.3f, 64f));

        abyssalCarrier = make("abyssal-carrier", UnitWaterMove::create, 2200f, 0.5f, 32f);
        abyssalCarrier.armor = 10f;

        flagship = make("flagship", UnitWaterMove::create, 3000f, 0.45f, 38f);
        flagship.armor = 14f;
        flagship.weapons.add(withGun("flagship-cannon", 60f, 200f, 3.8f, 70f));

        coralTransport = make("coral-transport", UnitWaterMove::create, 200f, 0.9f, 13f);
        coralTransport.itemCapacity = 80;
        crystalSupply = make("crystal-supply", UnitWaterMove::create, 400f, 0.8f, 16f);
        crystalSupply.itemCapacity = 160;
        tidalRepair = make("tidal-repair", UnitWaterMove::create, 350f, 0.8f, 14f);
        deepEngineer = make("deep-engineer", UnitWaterMove::create, 450f, 0.75f, 15f);
        sonarScout = make("sonar-scout", UnitWaterMove::create, 200f, 1.1f, 11f);
        torpedoBoat = make("torpedo-boat", UnitWaterMove::create, 420f, 0.85f, 14f);
        torpedoBoat.weapons.add(withGun("torpedo-launcher", 55f, 55f, 3.0f, 58f));
        aaFrigate = make("aa-frigate", UnitWaterMove::create, 520f, 0.85f, 15f);
        aaFrigate.weapons.add(withGun("aa-gun", 20f, 18f, 4.2f, 40f));
        minelayer = make("minelayer", UnitWaterMove::create, 380f, 0.8f, 14f);
        minesweeper = make("minesweeper", UnitWaterMove::create, 380f, 0.9f, 13f);
        trawler = make("trawler", UnitWaterMove::create, 300f, 0.9f, 13f);
    }

    private static void loadAmphibious(){
        tideCrawler = make("tide-crawler", CrawlUnit::create, 120f, 0.7f, 8f);
        tideCrawler.hovering = true;
        coralCrab = make("coral-crab", LegsUnit::create, 160f, 0.65f, 9f);
        coralCrab.hovering = true;
        crystalBeetle = make("crystal-beetle", LegsUnit::create, 260f, 0.6f, 11f);
        crystalBeetle.hovering = true;
        crystalBeetle.armor = 2f;

        tidalHover = make("tidal-hover", ElevationMoveUnit::create, 220f, 1.0f, 11f);
        tidalHover.hovering = true;
        tidalHover.weapons.add(withGun("hover-laser", 18f, 14f, 3.2f, 40f));

        crystalHover = make("crystal-hover", ElevationMoveUnit::create, 420f, 0.9f, 14f);
        crystalHover.hovering = true;
        crystalHover.armor = 3f;
        crystalHover.weapons.add(withGun("hover-cannon", 24f, 28f, 3.4f, 46f));

        abyssalHover = make("abyssal-hover", ElevationMoveUnit::create, 700f, 0.75f, 17f);
        abyssalHover.hovering = true;
        abyssalHover.armor = 6f;
        abyssalHover.weapons.add(withGun("abyssal-cannon", 34f, 45f, 3.5f, 50f));

        sonarHover = make("sonar-hover", ElevationMoveUnit::create, 300f, 1.0f, 13f);
        sonarHover.hovering = true;
        sonarHover.weapons.add(withGun("sonar-beam", 20f, 16f, 3.5f, 42f));

        tidalHoverTank = make("tidal-hover-tank", ElevationMoveUnit::create, 1100f, 0.65f, 22f);
        tidalHoverTank.hovering = true;
        tidalHoverTank.armor = 7f;
        tidalHoverTank.weapons.add(withGun("hover-heavy-cannon", 50f, 75f, 3.6f, 55f));

        phaseHover = make("phase-hover", ElevationMoveUnit::create, 900f, 0.75f, 18f);
        phaseHover.hovering = true;
        phaseHover.armor = 8f;
        phaseHover.weapons.add(withGun("phase-cannon", 40f, 100f, 3.6f, 55f));

        quantumHover = make("quantum-hover", ElevationMoveUnit::create, 950f, 0.75f, 18f);
        quantumHover.hovering = true;
        quantumHover.armor = 9f;
        quantumHover.weapons.add(withGun("quantum-cannon", 45f, 120f, 3.7f, 56f));

        coralCrawler = make("coral-crawler", CrawlUnit::create, 180f, 0.7f, 9f);
        coralCrawler.hovering = true;
        crystalCrawler = make("crystal-crawler", CrawlUnit::create, 300f, 0.65f, 11f);
        crystalCrawler.hovering = true;
        deepCrawler = make("deep-crawler", CrawlUnit::create, 350f, 0.6f, 12f);
        deepCrawler.hovering = true;
        morphCrawler = make("morph-crawler", CrawlUnit::create, 500f, 0.65f, 13f);
        morphCrawler.hovering = true;
        hoverRepair = make("hover-repair", ElevationMoveUnit::create, 320f, 0.9f, 12f);
        hoverRepair.hovering = true;
        hoverShield = make("hover-shield", ElevationMoveUnit::create, 700f, 0.8f, 16f);
        hoverShield.hovering = true;
        amphibiousCommand = make("amphibious-command", ElevationMoveUnit::create, 900f, 0.75f, 18f);
        amphibiousCommand.hovering = true;
        abyssalSurveyor = make("abyssal-surveyor", ElevationMoveUnit::create, 400f, 0.9f, 14f);
        abyssalSurveyor.hovering = true;
        seaTransport = make("sea-transport", ElevationMoveUnit::create, 500f, 0.8f, 16f);
        seaTransport.hovering = true;
        seaTransport.itemCapacity = 200;
        amphibiousFlagship = make("amphibious-flagship", ElevationMoveUnit::create, 2800f, 0.5f, 34f);
        amphibiousFlagship.hovering = true;
        amphibiousFlagship.armor = 12f;
        amphibiousFlagship.weapons.add(withGun("amphibious-cannon", 60f, 180f, 3.8f, 66f));
    }

    private static void loadAir(){
        gullDrone = make("gull-drone", UnitEntity::create, 90f, 2.4f, 7f);
        gullDrone.flying = true;
        gullDrone.weapons.add(withGun("drone-gun", 14f, 6f, 3.0f, 36f));

        coralFlyer = make("coral-flyer", UnitEntity::create, 120f, 2.6f, 8f);
        coralFlyer.flying = true;

        tidalFighter = make("tidal-fighter", UnitEntity::create, 220f, 2.3f, 10f);
        tidalFighter.flying = true;
        tidalFighter.weapons.add(withGun("fighter-gun", 16f, 14f, 3.4f, 38f));

        crystalBomber = make("crystal-bomber", UnitEntity::create, 480f, 1.9f, 14f);
        crystalBomber.flying = true;
        crystalBomber.circleTarget = true;
        crystalBomber.weapons.add(withGun("bomber-gun", 30f, 40f, 3.2f, 44f));

        tidalHeli = make("tidal-heli", UnitEntity::create, 380f, 1.8f, 13f);
        tidalHeli.flying = true;
        tidalHeli.weapons.add(withGun("heli-rocket", 26f, 30f, 3.2f, 44f));

        sonarAwacs = make("sonar-awacs", UnitEntity::create, 260f, 2.0f, 12f);
        sonarAwacs.flying = true;

        abyssalBomber = make("abyssal-bomber", UnitEntity::create, 900f, 1.6f, 20f);
        abyssalBomber.flying = true;
        abyssalBomber.circleTarget = true;
        abyssalBomber.armor = 5f;
        abyssalBomber.weapons.add(withGun("heavy-bomber-gun", 40f, 90f, 3.4f, 48f));

        tidalGunship = make("tidal-gunship", UnitEntity::create, 700f, 1.7f, 17f);
        tidalGunship.flying = true;
        tidalGunship.weapons.add(withGun("gunship-gun", 22f, 36f, 3.4f, 44f));

        plasmaFighter = make("plasma-fighter", UnitEntity::create, 800f, 1.9f, 16f);
        plasmaFighter.flying = true;
        plasmaFighter.armor = 4f;
        plasmaFighter.weapons.add(withGun("plasma-gun", 20f, 60f, 3.6f, 46f));

        phaseFighter = make("phase-fighter", UnitEntity::create, 950f, 2.0f, 16f);
        phaseFighter.flying = true;
        phaseFighter.armor = 6f;
        phaseFighter.weapons.add(withGun("phase-gun", 24f, 85f, 3.8f, 48f));

        quantumFighter = make("quantum-fighter", UnitEntity::create, 1100f, 2.0f, 17f);
        quantumFighter.flying = true;
        quantumFighter.armor = 7f;
        quantumFighter.weapons.add(withGun("quantum-gun", 28f, 110f, 3.9f, 50f));

        tidalTransport = make("tidal-transport", UnitEntity::create, 380f, 2.0f, 14f);
        tidalTransport.flying = true;
        tidalTransport.itemCapacity = 150;
        flyRepair = make("fly-repair", UnitEntity::create, 220f, 2.4f, 10f);
        flyRepair.flying = true;
        flyShield = make("fly-shield", UnitEntity::create, 520f, 2.0f, 14f);
        flyShield.flying = true;
        abyssalScout = make("abyssal-scout", UnitEntity::create, 320f, 2.6f, 11f);
        abyssalScout.flying = true;
        starnetShuttle = make("starnet-shuttle", UnitEntity::create, 700f, 2.2f, 18f);
        starnetShuttle.flying = true;
        starnetShuttle.itemCapacity = 300;
        flyCarrier = make("fly-carrier", UnitEntity::create, 1600f, 1.5f, 26f);
        flyCarrier.flying = true;
        flyCarrier.armor = 8f;
        airFlagship = make("air-flagship", UnitEntity::create, 2600f, 1.3f, 32f);
        airFlagship.flying = true;
        airFlagship.armor = 12f;
        airFlagship.weapons.add(withGun("air-flagship-gun", 46f, 160f, 4.0f, 60f));
    }

    private static void loadGround(){
        coralMech = make("coral-mech", MechUnit::create, 180f, 0.6f, 9f);
        coralMech.weapons.add(withGun("mech-gun", 16f, 10f, 2.4f, 38f));

        crystalMech = make("crystal-mech", MechUnit::create, 420f, 0.55f, 12f);
        crystalMech.armor = 3f;
        crystalMech.weapons.add(withGun("mech-cannon", 26f, 26f, 2.8f, 42f));

        tidalTank = make("tidal-tank", TankUnit::create, 500f, 0.55f, 14f);
        tidalTank.armor = 4f;
        tidalTank.weapons.add(withGun("tank-cannon", 34f, 40f, 3.0f, 46f));

        abyssalTank = make("abyssal-tank", TankUnit::create, 1000f, 0.5f, 19f);
        abyssalTank.armor = 7f;
        abyssalTank.weapons.add(withGun("abyssal-tank-cannon", 50f, 85f, 3.2f, 52f));

        sonarCar = make("sonar-car", TankUnit::create, 280f, 0.7f, 11f);
        sonarCar.weapons.add(withGun("sonar-car-gun", 20f, 16f, 3.0f, 40f));

        phaseMech = make("phase-mech", LegsUnit::create, 1200f, 0.55f, 22f);
        phaseMech.armor = 9f;
        phaseMech.weapons.add(withGun("phase-mech-gun", 40f, 120f, 3.4f, 52f));

        quantumTank = make("quantum-tank", TankUnit::create, 1400f, 0.5f, 22f);
        quantumTank.armor = 10f;
        quantumTank.weapons.add(withGun("quantum-tank-gun", 45f, 140f, 3.5f, 54f));

        miningMech = make("mining-mech", LegsUnit::create, 260f, 0.6f, 11f);
        miningMech.mineTier = 3;
        miningMech.mineSpeed = 1.2f;
        builderMech = make("builder-mech", LegsUnit::create, 320f, 0.6f, 12f);
        builderMech.buildSpeed = 1.5f;
        tunnelBorer = make("tunnel-borer", TankUnit::create, 600f, 0.5f, 15f);
        tunnelBorer.armor = 5f;
        landVehicle = make("land-vehicle", TankUnit::create, 380f, 0.6f, 12f);
        landHeavyTank = make("land-heavy-tank", TankUnit::create, 900f, 0.5f, 18f);
        landHeavyTank.armor = 6f;
    }

    private static void loadSpore(){
        sporeMite = make("spore-mite", CrawlUnit::create, 80f, 0.7f, 7f);
        sporeFloater = make("spore-floater", ElevationMoveUnit::create, 160f, 0.7f, 10f);
        sporeFloater.hovering = true;
        sporeFly = make("spore-fly", UnitEntity::create, 140f, 2.2f, 8f);
        sporeFly.flying = true;
        sporeSpitter = make("spore-spitter", MechUnit::create, 320f, 0.5f, 11f);
        sporeSpitter.weapons.add(withGun("spore-spit", 30f, 18f, 2.6f, 44f));
        sporeParasite = make("spore-parasite", CrawlUnit::create, 150f, 0.9f, 7f);
        sporeBeast = make("spore-beast", LegsUnit::create, 700f, 0.5f, 17f);
        sporeBeast.armor = 4f;
        sporeBeast.weapons.add(withGun("spore-claw", 36f, 45f, 2.6f, 36f));
        sporeMother = make("spore-mother", ElevationMoveUnit::create, 1200f, 0.45f, 24f);
        sporeMother.hovering = true;
        sporeMother.armor = 5f;
        sporeHive = make("spore-hive", LegsUnit::create, 1600f, 0.4f, 26f);
        sporeHive.armor = 7f;
        sporeMist = make("spore-mist", UnitEntity::create, 600f, 1.6f, 16f);
        sporeMist.flying = true;
        sporeSwimmer = make("spore-swimmer", UnitWaterMove::create, 320f, 0.8f, 12f);
        sporeLeviathan = make("spore-leviathan", UnitWaterMove::create, 1400f, 0.55f, 24f);
        sporeLeviathan.armor = 7f;
        sporeReaper = make("spore-reaper", MechUnit::create, 900f, 0.6f, 18f);
        sporeReaper.armor = 6f;
        sporeReaper.weapons.add(withGun("spore-reaper-claw", 40f, 70f, 2.6f, 38f));
        sporeLord = make("spore-lord", ElevationMoveUnit::create, 2400f, 0.45f, 30f);
        sporeLord.hovering = true;
        sporeLord.armor = 10f;
        sporeLord.weapons.add(withGun("spore-lord-gun", 44f, 140f, 3.0f, 50f));
        sporeQueen = make("spore-queen", LegsUnit::create, 3600f, 0.4f, 36f);
        sporeQueen.armor = 14f;
        sporeQueen.weapons.add(withGun("spore-queen-gun", 54f, 200f, 3.2f, 56f));
    }

    private static void loadFactories(){
        navalFactory = new UnitFactory("naval-factory"){{
            requirements(Category.units, with(AtlantisItems.coral, 150, AtlantisItems.coralDust, 120));
            plans = Seq.with(
                new UnitPlan(coralBoat, 60f * 12f, with(AtlantisItems.coral, 20, AtlantisItems.coralDust, 10)),
                new UnitPlan(tidalBoat, 60f * 20f, with(AtlantisItems.coral, 35, AtlantisItems.crystal, 10)),
                new UnitPlan(trawler, 60f * 18f, with(AtlantisItems.coral, 30, AtlantisItems.glassBatch, 10))
            );
            size = 3;
            consumePower(1.2f);
            placeableLiquid = true;
            floating = true;
        }};
        amphibiousFactory = new UnitFactory("amphibious-factory"){{
            requirements(Category.units, with(AtlantisItems.coral, 120, AtlantisItems.crystal, 80));
            plans = Seq.with(
                new UnitPlan(tideCrawler, 60f * 10f, with(AtlantisItems.coral, 15, AtlantisItems.coralDust, 10)),
                new UnitPlan(coralCrab, 60f * 12f, with(AtlantisItems.coral, 20, AtlantisItems.coralDust, 10)),
                new UnitPlan(tidalHover, 60f * 18f, with(AtlantisItems.coral, 25, AtlantisItems.glassBatch, 10))
            );
            size = 3;
            consumePower(1.2f);
            placeableLiquid = true;
            floating = true;
        }};
        airFactory = new UnitFactory("air-factory"){{
            requirements(Category.units, with(AtlantisItems.coral, 120, AtlantisItems.coralDust, 80, AtlantisItems.glassBatch, 60));
            plans = Seq.with(
                new UnitPlan(gullDrone, 60f * 10f, with(AtlantisItems.coral, 15, AtlantisItems.coralDust, 10)),
                new UnitPlan(coralFlyer, 60f * 12f, with(AtlantisItems.coral, 20, AtlantisItems.glassBatch, 10)),
                new UnitPlan(tidalFighter, 60f * 22f, with(AtlantisItems.crystal, 20, AtlantisItems.glassBatch, 15))
            );
            size = 3;
            consumePower(1.2f);
            placeableLiquid = true;
            floating = true;
        }};
        heavyFactory = new UnitFactory("heavy-factory"){{
            requirements(Category.units, with(AtlantisItems.crystal, 150, AtlantisItems.titanalloy, 80));
            plans = Seq.with(
                new UnitPlan(crystalBeetle, 60f * 20f, with(AtlantisItems.crystal, 25, AtlantisItems.coralDust, 15)),
                new UnitPlan(crystalHover, 60f * 30f, with(AtlantisItems.crystal, 40, AtlantisItems.titanalloy, 15)),
                new UnitPlan(crystalBoat, 60f * 30f, with(AtlantisItems.crystal, 40, AtlantisItems.glassBatch, 20))
            );
            size = 4;
            consumePower(2.5f);
            placeableLiquid = true;
            floating = true;
        }};
    }
}
