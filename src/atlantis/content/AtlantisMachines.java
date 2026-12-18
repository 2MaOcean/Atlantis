package atlantis.content;

import mindustry.content.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.blocks.production.*;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 剩余采矿机器与采集厂（设计稿 05-production 的 A/B/C 段剩余项）。
 */
public final class AtlantisMachines{

    private AtlantisMachines(){}

    // 钻机
    public static Drill pressureDrill, veinExtractor, clusterHarvester, phosphateHarvester, noduleCollector;
    public static Drill sandSucker, quartzMiner, relicExcavator, sporeCollector, seabedScraper;
    public static Drill magneticSeparator, abyssalExtractor, autoHarvester;
    public static WallCrafter wallMacerator, wallBorer;

    // 泵
    public static Pump tidalPumpLarge, brinePump, highPressurePump, mudPump;

    // 农场/采集
    public static AttributeCrafter coralFarm, kelpFarm, saltPan, saltPanElectric, sporeFarm, h2sCollector, h2sCondenser;
    public static GenericCrafter kelpHarvester, cultureVat, bioLab, gasCompressor, gasFractionator, sulfurCondenser;
    public static GenericCrafter hydrothermalCollector, liquidBottler, ventCooler, dehydrator, crystallizer;
    public static GenericCrafter ammoniaSynthesizer, nitrocellulosePlant, phycobilinExtractor, phaseChipFab;
    public static GenericCrafter phaseCrystallizer, torpedoLine, wreckSalvager;
    public static Drill ventDrill;

    public static void load(){
        loadDrills();
        loadPumps();
        loadFarms();
        loadRest();
    }

    private static Drill drill(String name, int tier, float time, int size, float power, boolean floating){
        Drill d = new Drill(name){{
            requirements(Category.production, with(AtlantisItems.coral, 60, AtlantisItems.crystal, 30));
            this.tier = tier; drillTime = time; this.size = size;
            placeableLiquid = true;
            if(power > 0f) consumePower(power);
        }};
        d.floating = floating;
        return d;
    }

    private static void loadDrills(){
        pressureDrill = drill("pressure-drill", 4, 240f, 4, 3f, true);
        ventDrill = ventExtractor();
        veinExtractor = drill("vein-extractor", 3, 300f, 2, 2f, true);
        clusterHarvester = drill("cluster-harvester", 3, 210f, 2, 1.8f, true);
        phosphateHarvester = drill("phosphate-harvester", 2, 420f, 2, 0.6f, false);
        noduleCollector = drill("nodule-collector", 2, 380f, 2, 0.8f, true);
        sandSucker = drill("sand-sucker", 1, 300f, 1, 0f, false);
        quartzMiner = drill("quartz-miner", 2, 360f, 2, 0.5f, false);
        relicExcavator = drill("relic-excavator", 3, 450f, 2, 1.5f, true);
        sporeCollector = drill("spore-collector", 3, 400f, 2, 1.5f, false);
        seabedScraper = drill("seabed-scraper", 2, 420f, 2, 0.4f, false);
        magneticSeparator = drill("magnetic-separator", 3, 330f, 2, 1.2f, true);
        abyssalExtractor = drill("abyssal-extractor", 4, 280f, 4, 4f, true);
        autoHarvester = drill("auto-harvester", 3, 300f, 2, 1.5f, true);

        wallMacerator = new WallCrafter("wall-macerator"){{
            requirements(Category.production, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 30));
            drillTime = 90f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.coral; consumePower(1.4f);
            placeableLiquid = true;
        }};
        wallBorer = new WallCrafter("wall-borer"){{
            requirements(Category.production, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 20));
            drillTime = 80f; size = 2; attribute = Attribute.sand;
            output = AtlantisItems.rawCrystal; consumePower(2f);
            placeableLiquid = true;
        }};
    }

    private static Drill ventExtractor(){
        return new Drill("vent-drill"){{
            requirements(Category.production, with(AtlantisItems.crystal, 50, AtlantisItems.coralConcrete, 40));
            tier = 3; drillTime = 260f; size = 2; consumePower(1.2f);
            placeableLiquid = true; floating = true;
        }};
    }

    private static void loadPumps(){
        tidalPumpLarge = new Pump("tidal-pump-large"){{
            requirements(Category.liquid, with(AtlantisItems.coral, 60, AtlantisItems.coralDust, 40));
            pumpAmount = 1f; liquidCapacity = 80f; size = 2;
        }};
        brinePump = new Pump("brine-pump"){{
            requirements(Category.liquid, with(AtlantisItems.coral, 50, AtlantisItems.glassBatch, 30));
            pumpAmount = 0.6f; liquidCapacity = 50f;
        }};
        highPressurePump = new Pump("high-pressure-pump"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 40));
            pumpAmount = 2.4f; liquidCapacity = 160f; size = 2; consumePower(1.5f);
        }};
        mudPump = new Pump("mud-pump"){{
            requirements(Category.liquid, with(AtlantisItems.coral, 40, AtlantisItems.glassBatch, 20));
            pumpAmount = 0.5f; liquidCapacity = 40f; consumePower(0.3f);
        }};
    }

    private static AttributeCrafter attribute(String name, Item output, Attribute attr, float power, int size){
        AttributeCrafter a = new AttributeCrafter(name){{
            requirements(Category.production, with(AtlantisItems.coral, 60, AtlantisItems.crystal, 30));
            craftTime = 100f; outputItem = new ItemStack(output, 1);
            this.size = size; attribute = attr; minEfficiency = 0f;
            baseEfficiency = 0f; boostScale = 1f; outputScale = 0f;
            placeableLiquid = true;
            if(power > 0f) consumePower(power);
        }};
        return a;
    }

    private static void loadFarms(){
        coralFarm = attribute("coral-farm", AtlantisItems.coral, Attribute.sand, 0.5f, 2);
        kelpFarm = attribute("kelp-farm", AtlantisItems.kelp, Attribute.spores, 0.5f, 2);
        saltPan = attribute("salt-pan", AtlantisItems.seaSalt, Attribute.sand, 0f, 2);
        saltPanElectric = attribute("salt-pan-electric", AtlantisItems.seaSalt, Attribute.sand, 1f, 2);
        saltPanElectric.baseEfficiency = 0.6f;
        sporeFarm = attribute("spore-farm", Items.sporePod, Attribute.spores, 1.5f, 2);

        h2sCollector = new AttributeCrafter("h2s-collector"){{
            requirements(Category.production, with(AtlantisItems.crystal, 50, AtlantisItems.coralConcrete, 60));
            craftTime = 60f; outputLiquid = new LiquidStack(AtlantisLiquids.h2s, 1f);
            liquidCapacity = 60f; attribute = Attribute.heat; minEfficiency = 0f;
            baseEfficiency = 0f; placeableLiquid = true; size = 2;
        }};
        h2sCondenser = new AttributeCrafter("h2s-condenser"){{
            requirements(Category.production, with(AtlantisItems.crystal, 80, AtlantisItems.titanalloy, 40));
            craftTime = 60f; outputLiquid = new LiquidStack(AtlantisLiquids.h2s, 1.8f);
            liquidCapacity = 120f; attribute = Attribute.heat; minEfficiency = 0f;
            baseEfficiency = 0f; placeableLiquid = true; size = 3; consumePower(1.2f);
        }};
    }

    private static GenericCrafter make(String name, ItemStack[] outs, ItemStack[] ins, LiquidStack[] liqsOut, LiquidStack[] liqsIn, float power, float time){
        return new GenericCrafter(name){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = time; placeableLiquid = true;
            if(outs != null && outs.length > 0){
                outputItems = outs;
            }
            if(liqsOut != null && liqsOut.length > 0){
                outputLiquids = liqsOut;
                liquidCapacity = 60f;
            }
            if(ins != null && ins.length > 0) consumeItems(ins);
            if(liqsIn != null && liqsIn.length > 0) consumeLiquids(liqsIn);
            if(power > 0f) consumePower(power);
        }};
    }

    private static ItemStack is(Item item, int amount){
        return new ItemStack(item, amount);
    }
    private static LiquidStack ls(Liquid liq, float amount){
        return new LiquidStack(liq, amount);
    }

    private static void loadRest(){
        kelpHarvester = make("kelp-harvester", new ItemStack[]{is(AtlantisItems.kelp, 1)}, null, null, null, 0f, 90f);
        cultureVat = make("culture-vat",
            new ItemStack[]{is(AtlantisItems.bioGel, 1)}, null, null,
            new LiquidStack[]{ls(AtlantisLiquids.cultureBroth, 0.1f)}, 0.8f, 80f);
        bioLab = make("bio-lab", new ItemStack[]{is(AtlantisItems.sporeSerum, 1)}, new ItemStack[]{is(AtlantisItems.xenoSample, 1)}, null, null, 2f, 120f);
        gasCompressor = make("gas-compressor", null, new ItemStack[]{is(AtlantisItems.coralDust, 1)}, null, new LiquidStack[]{ls(AtlantisLiquids.h2s, 0.1f)}, 0.6f, 70f);
        gasFractionator = make("gas-fractionator", new ItemStack[]{is(AtlantisItems.lithiumDeuteride, 1)}, null, null,
            new LiquidStack[]{ls(AtlantisLiquids.heavyWater, 0.1f), ls(AtlantisLiquids.geothermalSteam, 0.1f)}, 1.2f, 90f);
        sulfurCondenser = make("sulfur-condenser", new ItemStack[]{is(AtlantisItems.sulfur, 1)}, null, null, null, 0f, 80f);
        hydrothermalCollector = make("hydrothermal-collector", new ItemStack[]{is(AtlantisItems.sulfur, 1)}, null, null, null, 0f, 90f);
        liquidBottler = make("liquid-bottler", new ItemStack[]{is(AtlantisItems.supplyCrate, 1)}, null, null, null, 0.5f, 90f);
        ventCooler = make("vent-cooler", null, new ItemStack[]{is(AtlantisItems.ventPowder, 1)}, null,
            new LiquidStack[]{ls(AtlantisLiquids.coolant, 0.1f)}, 1.5f, 90f);
        dehydrator = make("dehydrator", new ItemStack[]{is(AtlantisItems.seaSalt, 1)}, null, null,
            new LiquidStack[]{ls(AtlantisLiquids.seawater, 0.2f)}, 0.5f, 80f);
        crystallizer = make("crystallizer", new ItemStack[]{is(AtlantisItems.seaSalt, 1)}, null, null,
            new LiquidStack[]{ls(AtlantisLiquids.saltSolution, 0.2f)}, 0.6f, 80f);
        ammoniaSynthesizer = make("ammonia-synthesizer", null, new ItemStack[]{is(Items.sporePod, 1)}, null,
            new LiquidStack[]{ls(AtlantisLiquids.h2s, 0.1f)}, 1.2f, 90f);
        nitrocellulosePlant = make("nitrocellulose-plant", new ItemStack[]{is(AtlantisItems.supplyCrate, 1)},
            new ItemStack[]{is(AtlantisItems.kelpFiber, 1)}, null,
            new LiquidStack[]{ls(AtlantisLiquids.nitricAcid, 0.1f), ls(AtlantisLiquids.sulfuricAcid, 0.1f)}, 1.2f, 90f);
        phycobilinExtractor = make("phycobilin-extractor", new ItemStack[]{is(AtlantisItems.phycobilin, 1)},
            new ItemStack[]{is(AtlantisItems.kelp, 1)}, null, null, 0f, 70f);
        phaseChipFab = make("phase-chip-fab", new ItemStack[]{is(AtlantisItems.phaseChip, 1)},
            new ItemStack[]{is(AtlantisItems.quantumDot, 1), is(AtlantisItems.neuralCrystal, 1)}, null, null, 2f, 110f);
        phaseCrystallizer = make("phase-crystallizer", new ItemStack[]{is(AtlantisItems.phaseCrystal, 1)},
            new ItemStack[]{is(AtlantisItems.crystal, 1), is(AtlantisItems.sonarChip, 1)}, null, null, 2f, 110f);
        torpedoLine = make("torpedo-line", new ItemStack[]{is(AtlantisItems.torpedo, 1)},
            new ItemStack[]{is(AtlantisItems.torpedoFuel, 1), is(AtlantisItems.torpedoGuidance, 1), is(AtlantisItems.torpedoWarhead, 1)}, null, null, 1.2f, 100f);
        wreckSalvager = make("wreck-salvager", new ItemStack[]{is(AtlantisItems.coreFragment, 1)},
            new ItemStack[]{is(AtlantisItems.xenoSample, 2)}, null, null, 2f, 120f);
    }
}
