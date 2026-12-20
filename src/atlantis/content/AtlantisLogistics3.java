package atlantis.content;

import arc.struct.Seq;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.blocks.defense.Radar;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.logic.*;
import mindustry.world.blocks.payloads.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.blocks.units.*;
import mindustry.world.blocks.units.UnitFactory.UnitPlan;
import mindustry.world.meta.*;
import atlantis.world.blocks.AtlantisExtraBlocks.*;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.ui.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 第四批物流、电力、载荷与补给建筑。
 * 补齐 docs/design/04-logistics-power.md 剩余条目。
 */
public final class AtlantisLogistics3{

    private AtlantisLogistics3(){}

    // 物流
    public static Router distributor;
    public static PayloadRouter cargoRouter;
    public static TideValve tideValve;
    public static StorageBlock starContainer;
    public static ItemBridge floatingBridge;
    public static LiquidBridge pipeLift;
    public static TideValveBridge valveBridge;

    // 电力
    public static CurrentGenerator currentGenerator;
    public static TidalGenerator tidalGenerator;
    public static PowerSwitch powerSwitch;
    public static PowerDistributor tideTransformer;

    // 载荷
    public static PayloadConveyor cargoCapsule, tidalLift, deepRail, seabedTrack, cableCar;
    public static PayloadRouter payloadRouter;
    public static PayloadLoader cargoLoader;
    public static PayloadUnloader cargoUnloader;
    public static PayloadMassDriver cargoPusher, starLauncher;

    // 支援与设施
    public static RepairTurret unitRepairPoint, repairTurret;
    public static AmmoSupplyBlock ammoSupply;
    public static GenericCrafter supplyTerminal, starnetHub;
    public static UnitCargoLoader starDock;
    public static Radar radar, sonarStation;
    public static SwitchBlock dataSwitch;
    public static StarchartTerminalBlock starchartTerminal;

    public static void load(){
        loadLogistics();
        loadPower();
        loadPayload();
        loadSupport();
        loadMissing();
    }

    /** 补上 AtlantisLogistics2 中声明但此前未赋值的两个字段。 */
    private static void loadMissing(){
        AtlantisLogistics2.otcGenerator = new OtcGenerator("otc-generator"){{
            requirements(Category.power, with(AtlantisItems.crystal, 80, AtlantisItems.structuralFrame, 40, AtlantisItems.crystalCapacitor, 20));
            size = 2;
            placeableLiquid = true;
        }};
        AtlantisLogistics2.touchPanel = new LogicBlock("touch-panel"){{
            requirements(Category.logic, with(AtlantisItems.sonarChip, 30, AtlantisItems.crystal, 40, AtlantisItems.logicCore, 10));
            instructionsPerTick = 4;
            placeableLiquid = true;
        }};
    }

    private static void loadLogistics(){
        distributor = new Router("distributor"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 30, AtlantisItems.coral, 20));
            size = 2;
            buildCostMultiplier = 3f;
            placeableLiquid = true;
        }};
        starContainer = new StorageBlock("star-container"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 80, AtlantisItems.structuralFrame, 40));
            size = 2;
            itemCapacity = 800;
            placeableLiquid = true;
        }};
        floatingBridge = new ItemBridge("floating-bridge"){{
            requirements(Category.distribution, with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 20));
            range = 10;
            transportTime = 2f;
            placeableLiquid = true;
        }};
    }

    private static void loadPower(){
        currentGenerator = new CurrentGenerator("current-generator"){{
            requirements(Category.power, with(AtlantisItems.crystal, 60, AtlantisItems.nanofiber, 40));
            size = 2;
            placeableLiquid = true;
        }};
        tidalGenerator = new TidalGenerator("tidal-generator"){{
            requirements(Category.power, with(AtlantisItems.crystal, 80, AtlantisItems.crystalCapacitor, 30));
            size = 2;
            placeableLiquid = true;
        }};
        powerSwitch = new PowerSwitch("power-switch"){{
            requirements(Category.power, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 10));
            placeableLiquid = true;
        }};
        tideTransformer = new PowerDistributor("tide-transformer"){{
            requirements(Category.power, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 30));
            size = 2;
            placeableLiquid = true;
        }};
        tideValve = new TideValve("tide-valve"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 10));
            liquidCapacity = 40f;
        }};
        pipeLift = new LiquidBridge("pipe-lift"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 20));
            range = 8;
            liquidCapacity = 200f;
            placeableLiquid = true;
        }};
        valveBridge = new TideValveBridge("valve-bridge"){{
            requirements(Category.liquid, with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 20));
            range = 8;
            liquidCapacity = 200f;
            placeableLiquid = true;
        }};
        dataSwitch = new SwitchBlock("data-switch"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.sonarChip, 10));
            placeableLiquid = true;
        }};
    }

    private static void loadPayload(){
        cargoCapsule = new PayloadConveyor("cargo-capsule"){{
            requirements(Category.units, with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 20));
            moveTime = 40f;
            canOverdrive = false;
        }};
        cargoRouter = new PayloadRouter("cargo-router"){{
            requirements(Category.units, with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 30));
            canOverdrive = false;
        }};
        cargoLoader = new PayloadLoader("cargo-loader"){{
            requirements(Category.units, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40));
            consumePower(2f);
        }};
        cargoUnloader = new PayloadUnloader("cargo-unloader"){{
            requirements(Category.units, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40));
            consumePower(2f);
        }};
        cargoPusher = new PayloadMassDriver("cargo-pusher"){{
            requirements(Category.units, with(AtlantisItems.crystal, 100, AtlantisItems.structuralFrame, 60, AtlantisItems.crystalCapacitor, 30));
            size = 3;
            reload = 60f;
            chargeTime = 80f;
            range = 900f;
            maxPayloadSize = 3f;
            consumePower(0.8f);
            placeableLiquid = true;
        }};
        starLauncher = new PayloadMassDriver("star-launcher"){{
            requirements(Category.units, with(AtlantisItems.starnetAlloy, 80, AtlantisItems.structuralFrame, 100, AtlantisItems.highEnergyFuel, 50));
            size = 5;
            reload = 130f;
            chargeTime = 100f;
            range = 2100f;
            maxPayloadSize = 4f;
            consumePower(3f);
            placeableLiquid = true;
        }};
        tidalLift = new PayloadConveyor("tidal-lift"){{
            requirements(Category.units, with(AtlantisItems.crystal, 50, AtlantisItems.structuralFrame, 30));
            moveTime = 60f;
            payloadLimit = 3.5f;
            canOverdrive = false;
        }};
        deepRail = new PayloadConveyor("deep-rail"){{
            requirements(Category.units, with(AtlantisItems.crystal, 60, AtlantisItems.titanalloy, 30));
            moveTime = 30f;
            payloadLimit = 4f;
            health = 1200;
            canOverdrive = false;
        }};
        seabedTrack = new PayloadConveyor("seabed-track"){{
            requirements(Category.units, with(AtlantisItems.crystal, 50, AtlantisItems.titanalloy, 20));
            moveTime = 50f;
            payloadLimit = 4f;
            health = 1000;
            canOverdrive = false;
        }};
        cableCar = new PayloadConveyor("cable-car"){{
            requirements(Category.units, with(AtlantisItems.structuralFrame, 40, AtlantisItems.crystal, 30));
            moveTime = 120f;
            payloadLimit = 4f;
            health = 900;
            canOverdrive = false;
        }};
    }

    private static void loadSupport(){
        unitRepairPoint = new RepairTurret("unit-repair-point"){{
            requirements(Category.units, with(AtlantisItems.crystal, 40, AtlantisItems.coralDust, 20));
            repairSpeed = 0.45f;
            repairRadius = 60f;
            beamWidth = 0.73f;
            powerUse = 1f;
            pulseRadius = 5f;
            ambientSoundVolume = 0.9f;
            placeableLiquid = true;
        }};
        repairTurret = new RepairTurret("repair-turret"){{
            requirements(Category.units, with(AtlantisItems.crystal, 80, AtlantisItems.structuralFrame, 30));
            size = 2;
            length = 6f;
            repairSpeed = 3f;
            repairRadius = 145f;
            powerUse = 5f;
            beamWidth = 1.1f;
            pulseRadius = 6.1f;
            coolantUse = 0.16f;
            coolantMultiplier = 1.6f;
            acceptCoolant = true;
            ambientSoundVolume = 1.25f;
            placeableLiquid = true;
        }};
        ammoSupply = new AmmoSupplyBlock("ammo-supply"){{
            requirements(Category.units, with(AtlantisItems.structuralFrame, 40, AtlantisItems.crystal, 30));
            size = 2;
            range = 180f;
        }};
        supplyTerminal = new GenericCrafter("supply-terminal"){{
            requirements(Category.crafting, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 30));
            size = 2;
            craftTime = 60f;
            consumeItems(with(AtlantisItems.coral, 2, AtlantisItems.crystal, 1));
            consumePower(1f);
            outputItem = new ItemStack(Items.copper, 1);
            craftEffect = Fx.smeltsmoke;
            placeableLiquid = true;
        }};
        starnetHub = new GenericCrafter("starnet-hub"){{
            requirements(Category.crafting, with(AtlantisItems.starnetAlloy, 60, AtlantisItems.structuralFrame, 80));
            size = 3;
            craftTime = 300f;
            consumeItems(with(AtlantisItems.starnetAlloy, 2, AtlantisItems.highEnergyFuel, 1));
            consumePower(4f);
            outputItem = new ItemStack(AtlantisItems.starnetFuel, 1);
            craftEffect = Fx.smeltsmoke;
            placeableLiquid = true;
        }};
        starDock = new UnitCargoLoader("star-dock"){{
            requirements(Category.units, with(AtlantisItems.starnetAlloy, 80, AtlantisItems.structuralFrame, 80));
            unitType = AtlantisUnits.starnetShuttle;
            unitBuildTime = 600f;
            size = 3;
            consumePower(8f / 60f);
            placeableLiquid = true;
        }};
        radar = new Radar("radar"){{
            requirements(Category.effect, with(AtlantisItems.crystal, 40, AtlantisItems.sonarChip, 20));
            fogRadius = 34;
            consumePower(0.6f);
            placeableLiquid = true;
        }};
        sonarStation = new Radar("sonar-station"){{
            requirements(Category.effect, with(AtlantisItems.crystal, 80, AtlantisItems.sonarChip, 40));
            fogRadius = 40;
            discoveryTime = 400f;
            consumePower(1.2f);
            placeableLiquid = true;
        }};
        starchartTerminal = new StarchartTerminalBlock("starchart-terminal"){{
            requirements(Category.effect, with(AtlantisItems.starchart, 1, AtlantisItems.crystal, 40));
            placeableLiquid = true;
        }};
    }
}
