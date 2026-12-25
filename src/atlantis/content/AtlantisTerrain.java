package atlantis.content;

import arc.graphics.Color;
import atlantis.world.blocks.SeaFloor;
import mindustry.world.blocks.environment.*;
import mindustry.world.meta.Attribute;

/**
 * 亚特兰蒂斯 · 地形、矿点。
 * 对应 docs/design/03-terrain.md，先实现矿物与主要地形。
 */
public final class AtlantisTerrain{

    private AtlantisTerrain(){}

    // 矿点
    public static OreBlock coralOre, coralWallOre, sulfurOre, sulfurWallOre;
    public static OreBlock crystalOre, crystalWallOre, quartzOre, sandOre;
    public static OreBlock phosphateOre, manganeseOre;
    public static OreBlock copperOre, leadOre, coalOre, titaniumOre, thoriumOre;
    public static OreBlock crystalCluster, sporeOre, relicOre;
    public static OreBlock landCopperOre, landLeadOre, landCoalOre, landTitaniumOre, landThoriumOre;

    // 地面
    public static Floor coralSand, shallowSediment, abyssalPlain, abyssalMud;
    public static Floor ventGround, saltFlat, reefPlatform, kelpBed, trenchFloor;
    public static Floor basalticFloor, hydrothermalDeposit, reefFlat, shoreDebris;
    public static Floor quartzSand, phosphateBed, saltCrust, fracturedFloor;
    public static Floor iceShallows, basaltShelf, seaCaveFloor;

    // 陆地地面（亚特兰蒂斯岛上的绿洲/滩涂）
    public static Floor landGrass, landMoss, landDirt, landSand;

    // 墙体
    public static StaticWall coralCliff, abyssalCliff, basaltColumn, seaRock, coralReefWall;
    public static StaticWall seaArch, ventChimney, sunkenPillar, ruinWall, frozenWall, shaleWall, magnetiteWall;

    // 装饰/生态
    public static Prop kelpPlant, coralBush, tubeCoral, anemone, jellyfish, ventMicrobe;
    public static Prop shipwreck, ruinColumn, ancientStatue, ventPlume, bubbleVent, seaMine;
    public static Prop starshipWreck, starmelCargo, sporeSac;
    public static Floor sporeMat;

    public static void load(){
        loadOres();
        loadFloors();
        loadWalls();
        loadProps();
    }

    private static OreBlock ore(String name, mindustry.type.Item item){
        return new OreBlock(name, item);
    }

    private static void loadOres(){
        coralOre = ore("coral-ore", AtlantisItems.coral);
        coralWallOre = ore("coral-wall-ore", AtlantisItems.coral);
        coralWallOre.wallOre = true;

        sulfurOre = ore("sulfur-ore", AtlantisItems.sulfur);
        sulfurWallOre = ore("sulfur-wall-ore", AtlantisItems.sulfur);
        sulfurWallOre.wallOre = true;

        crystalOre = ore("crystal-ore", AtlantisItems.rawCrystal);
        crystalWallOre = ore("crystal-wall-ore", AtlantisItems.rawCrystal);
        crystalWallOre.wallOre = true;

        quartzOre = ore("quartz-ore", AtlantisItems.quartz);
        sandOre = ore("sand-ore", AtlantisItems.seaSand);
        phosphateOre = ore("phosphate-ore", AtlantisItems.phosphate);
        manganeseOre = ore("manganese-ore", AtlantisItems.titaniumSponge);

        copperOre = ore("copper-ore", mindustry.content.Items.copper);
        leadOre = ore("lead-ore", mindustry.content.Items.lead);
        coalOre = ore("coal-ore", mindustry.content.Items.coal);
        titaniumOre = ore("titanium-ore", mindustry.content.Items.titanium);
        thoriumOre = ore("thorium-ore", mindustry.content.Items.thorium);

        crystalCluster = ore("crystal-cluster", AtlantisItems.rawCrystal);
        sporeOre = ore("spore-ore", mindustry.content.Items.sporePod);
        relicOre = ore("relic-ore", AtlantisItems.ancientFossil);

        // 陆地矿点（原版矿物，供给岛上基地）
        landCopperOre = ore("land-copper-ore", mindustry.content.Items.copper);
        landLeadOre = ore("land-lead-ore", mindustry.content.Items.lead);
        landCoalOre = ore("land-coal-ore", mindustry.content.Items.coal);
        landTitaniumOre = ore("land-titanium-ore", mindustry.content.Items.titanium);
        landThoriumOre = ore("land-thorium-ore", mindustry.content.Items.thorium);
    }

    private static Floor floor(String name, String color){
        Floor f = new Floor(name);
        f.mapColor.set(Color.valueOf(color));
        return f;
    }

    /** 海床：本身有地形纹理，运行时叠一层半透明水贴图。 */
    private static Floor sea(String name, String color, boolean deep){
        SeaFloor f = new SeaFloor(name, deep);
        f.mapColor.set(Color.valueOf(color));
        return f;
    }

    /** 陆地地面。 */
    private static Floor land(String name, String color, float speed){
        Floor f = new Floor(name);
        f.mapColor.set(Color.valueOf(color));
        f.speedMultiplier = speed;
        f.supportsOverlay = true;
        return f;
    }

    private static void loadFloors(){
        // ===== 陆地 =====
        landGrass = land("land-grass", "6ab85e", 1.05f);
        landMoss = land("land-moss", "3f7a4a", 0.9f);
        landDirt = land("land-dirt", "9a7a58", 0.95f);
        landSand = land("land-sand", "d8c8a0", 0.85f);

        // ===== 浅海海床 =====
        coralSand = sea("coral-sand", "d8b89a", false);
        shallowSediment = sea("shallow-sediment", "8fa8a0", false);
        saltFlat = sea("salt-flat", "e0e8e0", false);
        saltFlat.itemDrop = AtlantisItems.seaSalt;
        reefPlatform = sea("reef-platform", "b8a890", false);
        kelpBed = sea("kelp-bed", "4a7a5a", false);
        kelpBed.speedMultiplier = 0.75f;
        reefFlat = sea("reef-flat", "b8a08a", false);
        shoreDebris = sea("shore-debris", "c8b8a0", false);
        quartzSand = sea("quartz-sand", "c8d8d8", false);
        phosphateBed = sea("phosphate-bed", "8a9a70", false);
        saltCrust = sea("salt-crust", "d8d8d0", false);
        iceShallows = sea("ice-shallows", "c8e8f0", false);
        basaltShelf = sea("basalt-shelf", "40404a", false);
        seaCaveFloor = sea("sea-cave-floor", "2a3a42", false);
        seaCaveFloor.speedMultiplier = 0.6f;

        // ===== 深海海床（drownTime > 0） =====
        abyssalPlain = sea("abyssal-plain", "3f4a5a", true);
        abyssalMud = sea("abyssal-mud", "4a4458", true);
        abyssalMud.speedMultiplier = 0.65f;
        abyssalMud.itemDrop = AtlantisItems.abyssalMud;
        ventGround = sea("vent-ground", "6a5a48", true);
        ventGround.attributes.set(Attribute.heat, 0.85f);
        trenchFloor = sea("trench-floor", "1f2838", true);
        basalticFloor = sea("basaltic-floor", "3a3a42", true);
        basalticFloor.attributes.set(Attribute.heat, 0.4f);
        hydrothermalDeposit = sea("hydrothermal-deposit", "5a5048", true);
        fracturedFloor = sea("fractured-floor", "2f3a48", true);
    }

    private static void loadWalls(){
        coralCliff = new StaticWall("coral-cliff");
        abyssalCliff = new StaticWall("abyssal-cliff");
        basaltColumn = new StaticWall("basalt-column");
        seaRock = new StaticWall("sea-rock");
        coralReefWall = new StaticWall("coral-reef");
        seaArch = new StaticWall("sea-arch");
        ventChimney = new StaticWall("vent-chimney");
        ventChimney.attributes.set(Attribute.heat, 1f);
        sunkenPillar = new StaticWall("sunken-pillar");
        ruinWall = new StaticWall("ruin-wall");
        frozenWall = new StaticWall("frozen-wall");
        shaleWall = new StaticWall("shale-wall");
        magnetiteWall = new StaticWall("magnetite-wall");
    }

    private static void loadProps(){
        kelpPlant = new Prop("kelp-plant");
        coralBush = new Prop("coral-bush");
        tubeCoral = new Prop("tube-coral");
        anemone = new Prop("anemone");
        jellyfish = new Prop("jellyfish");
        ventMicrobe = new Prop("vent-microbe");
        shipwreck = new Prop("shipwreck");
        ruinColumn = new Prop("ruin-column");
        ancientStatue = new Prop("ancient-statue");
        ventPlume = new Prop("vent-plume");
        bubbleVent = new Prop("bubble-vent");
        seaMine = new Prop("sea-mine");
        starshipWreck = new Prop("starship-wreck");
        starmelCargo = new Prop("starmel-cargo");
        sporeMat = floor("spore-mat", "6a3a7a");
        sporeMat.speedMultiplier = 0.8f;
        sporeSac = new Prop("spore-sac");
    }
}
