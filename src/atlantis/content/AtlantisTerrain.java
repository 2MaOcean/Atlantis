package atlantis.content;

import arc.graphics.Color;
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

    // 地面
    public static Floor coralSand, shallowSediment, abyssalPlain, abyssalMud;
    public static Floor ventGround, saltFlat, reefPlatform, kelpBed, trenchFloor;
    public static Floor basalticFloor, hydrothermalDeposit, reefFlat, shoreDebris;
    public static Floor quartzSand, phosphateBed, saltCrust, fracturedFloor;
    public static Floor iceShallows, basaltShelf, seaCaveFloor;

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
        coralOre = ore("ore-coral", AtlantisItems.coral);
        coralWallOre = ore("ore-wall-coral", AtlantisItems.coral);
        coralWallOre.wallOre = true;

        sulfurOre = ore("ore-sulfur", AtlantisItems.sulfur);
        sulfurWallOre = ore("ore-wall-sulfur", AtlantisItems.sulfur);
        sulfurWallOre.wallOre = true;

        crystalOre = ore("ore-crystal", AtlantisItems.rawCrystal);
        crystalWallOre = ore("ore-wall-crystal", AtlantisItems.rawCrystal);
        crystalWallOre.wallOre = true;

        quartzOre = ore("ore-quartz", AtlantisItems.quartz);
        sandOre = ore("ore-sand", AtlantisItems.seaSand);
        phosphateOre = ore("ore-phosphate", AtlantisItems.phosphate);
        manganeseOre = ore("ore-manganese", AtlantisItems.titaniumSponge);

        copperOre = ore("ore-copper", mindustry.content.Items.copper);
        leadOre = ore("ore-lead", mindustry.content.Items.lead);
        coalOre = ore("ore-coal", mindustry.content.Items.coal);
        titaniumOre = ore("ore-titanium", mindustry.content.Items.titanium);
        thoriumOre = ore("ore-thorium", mindustry.content.Items.thorium);

        crystalCluster = ore("ore-crystal-cluster", AtlantisItems.rawCrystal);
        sporeOre = ore("ore-spore", mindustry.content.Items.sporePod);
        relicOre = ore("ore-relic", AtlantisItems.ancientFossil);
    }

    private static Floor floor(String name, String color){
        Floor f = new Floor(name);
        f.mapColor.set(Color.valueOf(color));
        return f;
    }

    private static void loadFloors(){
        coralSand = floor("coral-sand", "d8b89a");
        shallowSediment = floor("shallow-sediment", "8fa8a0");
        abyssalPlain = floor("abyssal-plain", "3f4a5a");
        abyssalMud = floor("abyssal-mud", "4a4458");
        abyssalMud.speedMultiplier = 0.65f;
        abyssalMud.itemDrop = AtlantisItems.abyssalMud;

        ventGround = floor("vent-ground", "6a5a48");
        ventGround.attributes.set(Attribute.heat, 0.85f);

        saltFlat = floor("salt-flat", "e0e8e0");
        saltFlat.itemDrop = AtlantisItems.seaSalt;
        reefPlatform = floor("reef-platform", "b8a890");
        kelpBed = floor("kelp-bed", "4a7a5a");
        kelpBed.speedMultiplier = 0.75f;
        trenchFloor = floor("trench-floor", "1f2838");
        basalticFloor = floor("basaltic-floor", "3a3a42");
        basalticFloor.attributes.set(Attribute.heat, 0.4f);
        hydrothermalDeposit = floor("hydrothermal-deposit", "5a5048");
        reefFlat = floor("reef-flat", "b8a08a");
        shoreDebris = floor("shore-debris", "c8b8a0");
        quartzSand = floor("quartz-sand", "c8d8d8");
        phosphateBed = floor("phosphate-bed", "8a9a70");
        saltCrust = floor("salt-crust", "d8d8d0");
        fracturedFloor = floor("fractured-floor", "2f3a48");
        iceShallows = floor("ice-shallows", "c8e8f0");
        basaltShelf = floor("basalt-shelf", "40404a");
        seaCaveFloor = floor("sea-cave-floor", "2a3a42");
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
