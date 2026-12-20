package atlantis.content;

import arc.struct.Seq;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.blocks.units.*;
import mindustry.world.blocks.units.UnitFactory.UnitPlan;
import mindustry.world.meta.*;
import atlantis.world.blocks.AtlantisExtraBlocks.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 高级重工、旗舰与单位保障设施。
 * 补齐 docs/design/07-units.md 剩余条目。
 */
public final class AtlantisUnits2{

    private AtlantisUnits2(){}

    // 高级工厂
    public static UnitFactory navalPlant, amphibiousPlant, airPlant, flagshipDock;
    // 改装与复活
    public static Reconstructor unitRefit;
    public static RepairTower unitRespawn;
    // 保障
    public static StorageBlock unitSupply;
    public static UnitTrainingBlock unitTraining;

    public static void load(){
        loadPlants();
        loadSupport();
    }

    private static void loadPlants(){
        navalPlant = new UnitFactory("naval-plant"){{
            requirements(Category.units, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 150, AtlantisItems.nanofiber, 100));
            size = 4;
            floating = true;
            placeableLiquid = true;
            consumePower(2.2f);
            plans = Seq.with(
                new UnitPlan(AtlantisUnits.tidalBattleship, 60f * 45f, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40, AtlantisItems.crystalCapacitor, 20)),
                new UnitPlan(AtlantisUnits.abyssalCruiser, 60f * 50f, with(AtlantisItems.crystal, 80, AtlantisItems.structuralFrame, 50, AtlantisItems.highEnergyFuel, 20)),
                new UnitPlan(AtlantisUnits.phaseSub, 60f * 40f, with(AtlantisItems.crystal, 70, AtlantisItems.phaseChip, 30, AtlantisItems.structuralFrame, 40))
            );
        }};
        amphibiousPlant = new UnitFactory("amphibious-plant"){{
            requirements(Category.units, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 150, AtlantisItems.nanofiber, 100));
            size = 4;
            placeableLiquid = true;
            consumePower(2.2f);
            plans = Seq.with(
                new UnitPlan(AtlantisUnits.tidalHoverTank, 60f * 40f, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40, AtlantisItems.nanofiber, 20)),
                new UnitPlan(AtlantisUnits.phaseHover, 60f * 45f, with(AtlantisItems.crystal, 70, AtlantisItems.phaseChip, 30, AtlantisItems.structuralFrame, 40)),
                new UnitPlan(AtlantisUnits.quantumHover, 60f * 55f, with(AtlantisItems.crystal, 90, AtlantisItems.quantumCrystal, 30, AtlantisItems.structuralFrame, 50))
            );
        }};
        airPlant = new UnitFactory("air-plant"){{
            requirements(Category.units, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 150, AtlantisItems.nanofiber, 100));
            size = 4;
            placeableLiquid = true;
            consumePower(2.5f);
            plans = Seq.with(
                new UnitPlan(AtlantisUnits.abyssalBomber, 60f * 40f, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40, AtlantisItems.highEnergyFuel, 20)),
                new UnitPlan(AtlantisUnits.tidalGunship, 60f * 45f, with(AtlantisItems.crystal, 70, AtlantisItems.structuralFrame, 40, AtlantisItems.nanofiber, 20)),
                new UnitPlan(AtlantisUnits.plasmaFighter, 60f * 50f, with(AtlantisItems.crystal, 80, AtlantisItems.plasmaCell, 30, AtlantisItems.structuralFrame, 40)),
                new UnitPlan(AtlantisUnits.phaseFighter, 60f * 55f, with(AtlantisItems.crystal, 80, AtlantisItems.phaseChip, 30, AtlantisItems.structuralFrame, 40))
            );
        }};
        flagshipDock = new UnitFactory("flagship-dock"){{
            requirements(Category.units, with(AtlantisItems.crystal, 400, AtlantisItems.structuralFrame, 300, AtlantisItems.starnetAlloy, 150, AtlantisItems.phaseGem, 60));
            size = 5;
            floating = true;
            placeableLiquid = true;
            consumePower(4f);
            plans = Seq.with(
                new UnitPlan(AtlantisUnits.flagship, 60f * 90f, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 120, AtlantisItems.starnetAlloy, 60)),
                new UnitPlan(AtlantisUnits.amphibiousFlagship, 60f * 90f, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 120, AtlantisItems.starnetAlloy, 60)),
                new UnitPlan(AtlantisUnits.airFlagship, 60f * 90f, with(AtlantisItems.crystal, 200, AtlantisItems.structuralFrame, 120, AtlantisItems.starnetAlloy, 60))
            );
        }};
    }

    private static void loadSupport(){
        unitRefit = new Reconstructor("unit-refit"){{
            requirements(Category.units, with(AtlantisItems.crystal, 120, AtlantisItems.structuralFrame, 80, AtlantisItems.sonarChip, 40));
            size = 3;
            consumePower(3f);
            consumeItems(with(AtlantisItems.crystal, 40, AtlantisItems.structuralFrame, 40));
            constructTime = 60f * 10f;
            upgrades.addAll(
                new UnitType[]{AtlantisUnits.coralBoat, AtlantisUnits.tidalBoat},
                new UnitType[]{AtlantisUnits.tidalBoat, AtlantisUnits.tidalGunboat},
                new UnitType[]{AtlantisUnits.tideCrawler, AtlantisUnits.coralCrab},
                new UnitType[]{AtlantisUnits.tidalHover, AtlantisUnits.crystalHover},
                new UnitType[]{AtlantisUnits.gullDrone, AtlantisUnits.coralFlyer},
                new UnitType[]{AtlantisUnits.coralMech, AtlantisUnits.crystalMech}
            );
            placeableLiquid = true;
        }};
        unitRespawn = new RepairTower("unit-respawn"){{
            requirements(Category.units, with(AtlantisItems.crystal, 100, AtlantisItems.structuralFrame, 60));
            size = 2;
            range = 120f;
            healAmount = 2f;
            consumePower(2f);
            placeableLiquid = true;
        }};
        unitSupply = new StorageBlock("unit-supply"){{
            requirements(Category.units, with(AtlantisItems.structuralFrame, 60, AtlantisItems.crystal, 40));
            size = 2;
            itemCapacity = 300;
            placeableLiquid = true;
        }};
        unitTraining = new UnitTrainingBlock("unit-training"){{
            requirements(Category.units, with(AtlantisItems.crystal, 80, AtlantisItems.sonarChip, 40));
            size = 2;
            range = 150f;
            placeableLiquid = true;
        }};
    }
}
