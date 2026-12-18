package atlantis.content;

import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.type.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.logic.*;
import mindustry.world.blocks.sandbox.*;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 补充物流、电力与逻辑建筑（04-logistics-power.md 剩余项）。
 */
public final class AtlantisLogistics2{

    private AtlantisLogistics2(){}

    // 物流
    public static Conveyor tideConveyor, phaseConveyor;
    public static StackConveyor stackConveyor;
    public static ItemBridge deepBridge, phaseBridge;
    public static BufferedItemBridge bridgeConveyor;
    public static OverflowGate overflowGate, underflowGate;
    public static Sorter invertedSorter;
    public static Junction junction;
    public static MassDriver massDriver;
    public static Conduit deepConduit, armoredConduit, pulseConduit;
    public static LiquidBridge deepConduitBridge;
    public static LiquidRouter liquidDistributor, liquidContainerLarge;
    public static LiquidSource liquidSource;
    public static LiquidVoid liquidVoid;

    // 电力
    public static SolarGenerator oceanSolar;
    public static ThermalGenerator otcGenerator, ventGeneratorLarge, ventTurbine;
    public static ConsumeGenerator fuelGenerator;
    public static ImpactReactor fusionReactor;
    public static NuclearReactor antimatterReactor;
    public static Battery thermalBattery;
    public static PowerNode deepNode, energyTower;
    public static PowerDiode powerDiode;
    public static PowerDistributor powerDistributor;

    // 逻辑
    public static LogicBlock touchPanel;

    public static void load(){
        loadLogistics();
        loadPower();
    }

    private static void loadLogistics(){
        tideConveyor = new Conveyor("tide-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 1, AtlantisItems.coralDust, 1));
            health = 80; speed = 0.0801f; displayedSpeed = 10f; placeableLiquid = true;
        }};
        phaseConveyor = new Conveyor("phase-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.phaseGem, 1, AtlantisItems.titanalloy, 1));
            health = 140; speed = 0.12f; displayedSpeed = 15f; placeableLiquid = true;
        }};
        stackConveyor = new StackConveyor("stack-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.deepSteel, 1, AtlantisItems.rubber, 1));
            health = 120; speed = 0.06f; placeableLiquid = true;
        }};
        deepBridge = new ItemBridge("deep-bridge"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 20, AtlantisItems.titanalloy, 20));
            range = 16; transportTime = 2f; hasPower = true; consumePower(0.5f);
            placeableLiquid = true;
        }};
        phaseBridge = new ItemBridge("phase-bridge"){{
            requirements(Category.distribution, with(AtlantisItems.phaseGem, 20, AtlantisItems.logicCore, 20));
            range = 22; transportTime = 2f; hasPower = true; consumePower(1f);
            placeableLiquid = true;
        }};
        bridgeConveyor = new BufferedItemBridge("bridge-conveyor"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 10, AtlantisItems.coralDust, 10));
            range = 4; speed = 80f; bufferCapacity = 20; placeableLiquid = true;
        }};
        overflowGate = new OverflowGate("overflow-gate"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2, AtlantisItems.coralDust, 2));
            placeableLiquid = true;
        }};
        underflowGate = new OverflowGate("underflow-gate"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2, AtlantisItems.coralDust, 2));
            invert = true; placeableLiquid = true;
        }};
        invertedSorter = new Sorter("inverted-sorter"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2, AtlantisItems.coralDust, 2));
            invert = true; placeableLiquid = true;
        }};
        junction = new Junction("junction"){{
            requirements(Category.distribution, with(AtlantisItems.coral, 2));
            placeableLiquid = true;
        }};
        massDriver = new MassDriver("mass-driver"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 60, AtlantisItems.starnetAlloy, 10));
            size = 3; itemCapacity = 200; range = 440f;
            hasPower = true; consumePower(1.5f);
            placeableLiquid = true;
        }};
        deepConduit = new Conduit("deep-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 2, AtlantisItems.titanalloy, 1));
            liquidCapacity = 40f; health = 80; placeableLiquid = true;
        }};
        armoredConduit = new ArmoredConduit("armored-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.abyssalPlate, 1, AtlantisItems.sealant, 1));
            liquidCapacity = 40f; health = 200; placeableLiquid = true;
        }};
        pulseConduit = new Conduit("pulse-conduit"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 2, AtlantisItems.logicCore, 1));
            liquidCapacity = 60f; health = 100; consumePower(0.1f); placeableLiquid = true;
        }};
        deepConduitBridge = new LiquidBridge("deep-conduit-bridge"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 20, AtlantisItems.titanalloy, 10));
            range = 8; liquidCapacity = 120f; placeableLiquid = true;
        }};
        liquidDistributor = new LiquidRouter("liquid-distributor"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 10, AtlantisItems.crystal, 5));
            liquidCapacity = 200f; placeableLiquid = true;
        }};
        liquidContainerLarge = new LiquidRouter("liquid-container-large"){{
            requirements(Category.liquid, with(AtlantisItems.seaGlass, 40, AtlantisItems.crystal, 20));
            liquidCapacity = 2500f; size = 2; solid = true; placeableLiquid = true;
        }};
        liquidSource = new LiquidSource("liquid-source"){{
            placeableLiquid = true;
        }};
        liquidVoid = new LiquidVoid("liquid-void"){{
            placeableLiquid = true;
        }};
    }

    private static void loadPower(){
        oceanSolar = new SolarGenerator("ocean-solar"){{
            requirements(Category.power, with(AtlantisItems.coral, 40, AtlantisItems.coralDust, 20));
            powerProduction = 0.3f; size = 2; placeableLiquid = true;
        }};
        ventGeneratorLarge = new ThermalGenerator("vent-generator-large"){{
            requirements(Category.power, with(AtlantisItems.ventCore, 60, AtlantisItems.structuralFrame, 60));
            powerProduction = 9.33f; size = 3; floating = true; minEfficiency = 0.0001f;
            placeableLiquid = true;
        }};
        ventTurbine = new ThermalGenerator("vent-turbine"){{
            requirements(Category.power, with(AtlantisItems.ventCrystal, 20, AtlantisItems.titanalloy, 40));
            powerProduction = 4f; size = 2; floating = true; minEfficiency = 0.0001f;
            placeableLiquid = true;
        }};
        fuelGenerator = new ConsumeGenerator("fuel-generator"){{
            requirements(Category.power, with(AtlantisItems.ventCore, 40, AtlantisItems.structuralFrame, 30));
            powerProduction = 6f; itemDuration = 120f; size = 2;
            consumeItem(AtlantisItems.highEnergyFuel);
            placeableLiquid = true;
        }};
        fusionReactor = new ImpactReactor("fusion-reactor"){{
            requirements(Category.power, with(AtlantisItems.fusionFuel, 20, AtlantisItems.quantumEngine, 5));
            powerProduction = 120f; size = 4; warmupSpeed = 0.001f; placeableLiquid = true;
        }};
        antimatterReactor = new NuclearReactor("antimatter-reactor"){{
            requirements(Category.power, with(AtlantisItems.antimatterContainment, 20, AtlantisItems.quantumEngine, 10));
            powerProduction = 260f; size = 5; placeableLiquid = true;
        }};
        thermalBattery = new Battery("thermal-battery"){{
            requirements(Category.power, with(AtlantisItems.ventCrystal, 20, AtlantisItems.crystal, 40));
            size = 3; consumePowerBuffered(80000f); placeableLiquid = true;
        }};
        deepNode = new PowerNode("deep-node"){{
            requirements(Category.power, with(AtlantisItems.abyssalPlate, 20, AtlantisItems.crystal, 30));
            maxNodes = 20; laserRange = 20f; floating = true; placeableLiquid = true;
        }};
        energyTower = new PowerNode("energy-tower"){{
            requirements(Category.power, with(AtlantisItems.starnetAlloy, 20, AtlantisItems.crystal, 60));
            maxNodes = 2; laserRange = 40f; size = 2; placeableLiquid = true;
        }};
        powerDiode = new PowerDiode("power-diode"){{
            requirements(Category.power, with(AtlantisItems.crystal, 10, AtlantisItems.titanalloy, 5));
            placeableLiquid = true;
        }};
        powerDistributor = new PowerDistributor("power-distributor"){{
            requirements(Category.power, with(AtlantisItems.crystal, 20, AtlantisItems.titanalloy, 10));
            placeableLiquid = true;
        }};
    }
}
