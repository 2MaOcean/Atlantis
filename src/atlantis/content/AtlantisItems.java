package atlantis.content;

import arc.graphics.Color;
import mindustry.type.*;

import static mindustry.content.Items.*;

/**
 * 亚特兰蒂斯 · 物品。
 *
 * 命名遵循 docs/design/01-items.md：Java 里只写去掉前缀的名称，
 * Mindustry 会自动加上模组前缀（atlantis-）。
 * 这里先实现基础与主要链条，其余按设计稿逐步补齐。
 */
public final class AtlantisItems{

    private AtlantisItems(){}

    // ---- 基础原生态 ----
    public static Item coral, coralDust, coralGravel, lime, seaSalt, kelp, kelpFiber, seaSand, quartz;
    public static Item sulfur, sulfurDust, abyssalMud, phosphate, nitrate, phosphor;
    public static Item trehalose, chlorophyll, phycobilin, bromine, causticSoda, sodaAsh;
    public static Item carbonBlack, glassBatch, seaGlass, opticalGlass, glassFiber;
    public static Item coralConcrete, reinforcedConcrete;

    // ---- 晶体与光学 ----
    public static Item rawCrystal, crystal, crystalPowder, crystalPrism, sonarChip, sonarCore, sonarCrystal;
    public static Item piezoChip, opticalCrystal, laserCrystal, logicCore, neuralCrystal, neuralChip;
    public static Item quantumDot, phaseChip, crystalLattice, phaseGem, quantumCrystal, crystalCapacitor;

    // ---- 聚合物与结构 ----
    public static Item polymerResin, deepPolymer, foamPolymer, rubber, sealant, compositeResin, adhesive;
    public static Item titaniumSponge, titanalloy, deepSteel, carbonFiber, nanofiber, structuralFrame;
    public static Item abyssalPlate, compositeArmor, ceramicArmor, honeycombPanel, ballastStone, titaniumFoam;
    public static Item selfHealGel, memoryAlloy, latticeFrame;

    // ---- 生物与医疗 ----
    public static Item bioGel, biogel, antibiotic, medkit, neurotoxin, growthHormone, sporeSerum;
    public static Item deepEnzyme, corrosiveEnzyme, nanoRepair, phosphorGlow, sporeFilter, cultureBroth, neuralMedium;

    // ---- 能源 ----
    public static Item ventCore, ventPowder, ventCrystal, geothermalFuel, highEnergyFuel, fuelRod;
    public static Item fusionFuel, plasmaCell, coolingCore, lithiumDeuteride, curvatureStabilizer;
    public static Item antimatterContainment, starnetFuel;

    // ---- 弹药与军械 ----
    public static Item coralSlug, crystalRound, sulfurIncendiary, armorPiercer, splitRound;
    public static Item torpedoFuel, torpedoGuidance, torpedoWarhead, torpedo, depthCharge;
    public static Item sonarJammer, empRound, plasmaRound, phaseRound, antimatterRound, rocketPropellant;

    // ---- 星际、剧情与陆地特产 ----
    public static Item supplyCrate, supplyBeacon, starnetAlloy, phaseCrystal, antimatterDrop, quantumEngine;
    public static Item xenoSample, ancientFossil, lostTablet, tidalChip, relic, starchart;
    public static Item coreFragment, counterplan, landBrick, ventCondensate, landKit, starCrystal;
    public static Item terraformStim, tidalModule, cruxPlate;

    public static void load(){
        loadBasic();
        loadCrystal();
        loadStructure();
        loadBio();
        loadEnergy();
        loadAmmo();
        loadSpecial();
    }

    private static Item make(String name, String color, boolean flowery){
        Item item = new Item(name);
        item.color = Color.valueOf(color);
        if(flowery) item.cost = 1.5f;
        return item;
    }

    private static void loadBasic(){
        coral = make("coral", "ff8f6b", false);
        coralDust = make("coral-dust", "ffb49c", false);
        coralGravel = make("coral-gravel", "e0a48f", false);
        lime = make("lime", "f4f2e8", false);
        seaSalt = make("sea-salt", "e9f6ff", false);
        kelp = make("kelp", "3f7d4a", false);
        kelpFiber = make("kelp-fiber", "6aa86f", false);
        seaSand = make("sea-sand", "d9c9a0", false);
        quartz = make("quartz", "cfe8f5", false);
        sulfur = make("sulfur", "e4d36a", true);
        sulfurDust = make("sulfur-dust", "f0e37a", false);
        abyssalMud = make("abyssal-mud-item", "5d5a6b", false);
        phosphate = make("phosphate", "a9b98a", false);
        nitrate = make("nitrate", "d7e0ea", false);
        phosphor = make("phosphor", "f5f0c8", false);
        trehalose = make("trehalose", "f2f7e6", false);
        chlorophyll = make("chlorophyll", "4c9e4c", false);
        phycobilin = make("phycobilin", "d24b6a", false);
        bromine = make("bromine", "8b3a2e", true);
        causticSoda = make("caustic-soda", "eef4f2", false);
        sodaAsh = make("soda-ash", "d9e6ea", false);
        carbonBlack = make("carbon-black", "24242c", false);
        glassBatch = make("glass-batch", "b6d9df", false);
        seaGlass = make("sea-glass", "9fe3e0", false);
        opticalGlass = make("optical-glass", "c9f4ff", false);
        glassFiber = make("glass-fiber", "d8f0f0", false);
        coralConcrete = make("coral-concrete", "c8a991", false);
        reinforcedConcrete = make("reinforced-concrete", "9c9184", false);
    }

    private static void loadCrystal(){
        rawCrystal = make("raw-crystal", "63d3c9", true);
        crystal = make("crystal", "7ff0e0", true);
        crystalPowder = make("crystal-powder", "a8f7ee", false);
        crystalPrism = make("crystal-prism", "b5fbff", true);
        sonarChip = make("sonar-chip", "58c0d8", true);
        sonarCore = make("sonar-core", "4ea7c4", true);
        sonarCrystal = make("sonar-crystal", "79d6f0", true);
        piezoChip = make("piezo-chip", "9ed8d8", false);
        opticalCrystal = make("optical-crystal", "d6f9ff", false);
        laserCrystal = make("laser-crystal", "ff7fd0", true);
        logicCore = make("logic-core", "8fb9ff", true);
        neuralCrystal = make("neural-crystal", "b07ce8", true);
        neuralChip = make("neural-chip", "c58cf0", true);
        quantumDot = make("quantum-dot", "d9b8ff", true);
        phaseChip = make("phase-chip", "b8f0ff", true);
        crystalLattice = make("crystal-lattice", "8ce8e0", false);
        phaseGem = make("phase-gem", "e2c9ff", true);
        quantumCrystal = make("quantum-crystal", "f0dcff", true);
        crystalCapacitor = make("crystal-capacitor", "6bd0ff", true);
    }

    private static void loadStructure(){
        polymerResin = make("polymer-resin", "7a8fb0", false);
        deepPolymer = make("deep-polymer", "3a4f8a", true);
        foamPolymer = make("foam-polymer", "9aa8c8", false);
        rubber = make("rubber", "3a3a42", false);
        sealant = make("sealant", "5f6a80", false);
        compositeResin = make("composite-resin", "6f7fa8", false);
        adhesive = make("adhesive", "d8e2f0", false);
        titaniumSponge = make("titanium-sponge", "b7c7cc", true);
        titanalloy = make("titanalloy", "8fb6c9", true);
        deepSteel = make("deep-steel", "6d7c8f", true);
        carbonFiber = make("carbon-fiber", "2d2d36", false);
        nanofiber = make("nanofiber", "c2d2e0", true);
        structuralFrame = make("structural-frame", "95a3b3", true);
        abyssalPlate = make("abyssal-plate", "53657f", true);
        compositeArmor = make("composite-armor", "7b8ba3", true);
        ceramicArmor = make("ceramic-armor", "d4d0c0", true);
        honeycombPanel = make("honeycomb-panel", "aab7c4", true);
        ballastStone = make("ballast-stone", "868a92", false);
        titaniumFoam = make("titanium-foam", "c7d3d6", true);
        selfHealGel = make("self-heal-gel", "9ff0c8", true);
        memoryAlloy = make("memory-alloy", "b0b8d8", true);
        latticeFrame = make("lattice-frame", "8fc9d8", true);
    }

    private static void loadBio(){
        bioGel = make("bio-gel", "7fe0a8", false);
        biogel = make("biogel", "66d89a", true);
        antibiotic = make("antibiotic", "c8f0d0", true);
        medkit = make("medkit", "ffd6d6", true);
        neurotoxin = make("neurotoxin", "a05ad0", true);
        growthHormone = make("growth-hormone", "9be37f", true);
        sporeSerum = make("spore-serum", "7fe0e0", true);
        deepEnzyme = make("deep-enzyme", "5fb8a0", true);
        corrosiveEnzyme = make("corrosive-enzyme", "8fc04a", true);
        nanoRepair = make("nano-repair", "a8ffd0", true);
        phosphorGlow = make("phosphor-glow", "e8ff8f", true);
        sporeFilter = make("spore-filter", "a0c8b0", false);
        cultureBroth = make("culture-broth", "c8e8b8", false);
        neuralMedium = make("neural-medium", "c8a8e8", true);
    }

    private static void loadEnergy(){
        ventCore = make("vent-core", "ff8f4a", true);
        ventPowder = make("vent-powder", "ffb06a", true);
        ventCrystal = make("vent-crystal", "ffd07a", true);
        geothermalFuel = make("geothermal-fuel", "ff9a5a", true);
        highEnergyFuel = make("high-energy-fuel", "ff7a3a", true);
        fuelRod = make("fuel-rod", "8fe08a", true);
        fusionFuel = make("fusion-fuel", "a8f0ff", true);
        plasmaCell = make("plasma-cell", "ff9ae8", true);
        coolingCore = make("cooling-core", "8fe8ff", true);
        lithiumDeuteride = make("lithium-deuteride", "c8e8f0", true);
        curvatureStabilizer = make("curvature-stabilizer", "b0a8ff", true);
        antimatterContainment = make("antimatter-containment", "e8b0ff", true);
        starnetFuel = make("starnet-fuel", "ffd0a8", true);
    }

    private static void loadAmmo(){
        coralSlug = make("coral-slug", "ffb49c", false);
        crystalRound = make("crystal-round", "8ff0e0", true);
        sulfurIncendiary = make("sulfur-incendiary", "ffd86a", false);
        armorPiercer = make("armor-piercer", "b0c8d8", true);
        splitRound = make("split-round", "b8d8ff", true);
        torpedoFuel = make("torpedo-fuel", "7fd0b0", true);
        torpedoGuidance = make("torpedo-guidance", "7fb8ff", true);
        torpedoWarhead = make("torpedo-warhead", "ff9a8a", true);
        torpedo = make("torpedo", "8fa8b8", true);
        depthCharge = make("depth-charge", "5f7a8f", true);
        sonarJammer = make("sonar-jammer", "8fd8f0", true);
        empRound = make("emp-round", "c0b0ff", true);
        plasmaRound = make("plasma-round", "ff9ad8", true);
        phaseRound = make("phase-round", "d8c0ff", true);
        antimatterRound = make("antimatter-round", "f0b8ff", true);
        rocketPropellant = make("rocket-propellant", "ffb07a", true);
    }

    private static void loadSpecial(){
        supplyCrate = make("supply-crate", "c8b890", true);
        supplyBeacon = make("supply-beacon", "8fd8ff", true);
        starnetAlloy = make("starnet-alloy", "b0c8d8", true);
        phaseCrystal = make("phase-crystal", "e8d0ff", true);
        antimatterDrop = make("antimatter-drop", "f0d0ff", true);
        quantumEngine = make("quantum-engine", "a8c8ff", true);
        xenoSample = make("xeno-sample", "a8e0a8", true);
        ancientFossil = make("ancient-fossil", "c8b89a", true);
        lostTablet = make("lost-tablet", "b8b0a0", true);
        tidalChip = make("tidal-chip", "8fd8e8", true);
        relic = make("relic", "e8d8a0", true);
        starchart = make("starchart", "a8c8ff", true);
        coreFragment = make("core-fragment", "b0b8c8", true);
        counterplan = make("counterplan", "d8c8a8", true);
        landBrick = make("land-brick", "b09a82", true);
        ventCondensate = make("vent-condensate", "ffb8a0", true);
        landKit = make("land-kit", "9ab0c0", true);
        starCrystal = make("star-crystal", "d8d0ff", true);
        terraformStim = make("terraform-stim", "9be37f", true);
        tidalModule = make("tidal-module", "8fd8e8", true);
        cruxPlate = make("crux-plate", "8a6a5a", true);
    }
}
