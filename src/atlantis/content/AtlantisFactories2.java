package atlantis.content;

import mindustry.world.blocks.production.*;
import mindustry.world.meta.*;
import mindustry.type.*;
import mindustry.content.*;

import static mindustry.type.ItemStack.with;


/**
 * 亚特兰蒂斯 · 第二批工厂（按 docs/design/05-production.md 自动落地）。
 *
 * 每个工厂都由设计稿配方生成：物品/流体消耗、产物、耗电与尺寸按阶段 T0–T5 统一取值。
 * 这里只包含 GenericCrafter / AttributeCrafter 两类；其余钻机、泵、采集器等见 AtlantisMachines。
 */
public final class AtlantisFactories2{

    private AtlantisFactories2(){}

    public static void load(){

        new GenericCrafter("seawater-electrolyzer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.oxygen, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("steam-boiler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.steam, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.pureWater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("vent-condenser"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.ventCondensate, 1);
            consumeItems(with(AtlantisItems.ventCore, 1, AtlantisItems.seaGlass, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("brine-evaporator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 50f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.seaSalt, 1);
            outputLiquids = LiquidStack.with(AtlantisLiquids.concentratedBrine, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.brine, 0.10f));
            size = 2;
        }};
        new GenericCrafter("coral-breeder"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.coral, 1);
            consumeItems(with(AtlantisItems.kelp, 1, AtlantisItems.seaSalt, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("tissue-culture"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.biogel, 1);
            consumeItems(with(AtlantisItems.cultureBroth, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("kelp-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.kelpJuice, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.kelp, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("crystal-refiner"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.crystal, 1);
            consumeItems(with(AtlantisItems.rawCrystal, 2));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.catalystLiquid, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("honeycomb-extruder"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.honeycombPanel, 1);
            consumeItems(with(AtlantisItems.compositeArmor, 1, AtlantisItems.carbonFiber, 1, AtlantisItems.adhesive, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("ballast-press"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.ballastStone, 1);
            consumeItems(with(AtlantisItems.coralGravel, 1, AtlantisItems.abyssalMud, 1, AtlantisItems.coralConcrete, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("titanium-foam-kiln"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.titaniumFoam, 1);
            consumeItems(with(AtlantisItems.titaniumSponge, 1, AtlantisItems.foamPolymer, 1, AtlantisItems.seaSand, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("lattice-frame-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.latticeFrame, 1);
            consumeItems(with(AtlantisItems.crystalLattice, 1, AtlantisItems.structuralFrame, 1, AtlantisItems.crystal, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("memory-alloy-kiln"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.memoryAlloy, 1);
            consumeItems(with(AtlantisItems.titanalloy, 1, AtlantisItems.phaseChip, 1, AtlantisItems.phosphor, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("self-heal-gel-vat"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.selfHealGel, 1);
            consumeItems(with(AtlantisItems.biogel, 1, AtlantisItems.nanofiber, 1, AtlantisItems.titanalloy, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("land-brick-kiln"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.landBrick, 1);
            consumeItems(with(AtlantisItems.coralConcrete, 1, AtlantisItems.deepSteel, 1, AtlantisItems.reinforcedConcrete, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("adhesive-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.adhesive, 1);
            consumeItems(with(AtlantisItems.polymerResin, 1, AtlantisItems.coralDust, 1, AtlantisItems.bromine, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("raw-crystal-washer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.rawCrystal, 1);
            consumeItems(with(AtlantisItems.rawCrystal, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("nitration-bed"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.nitrate, 1);
            consumeItems(with(AtlantisItems.abyssalMud, 1, AtlantisItems.kelp, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("nitric-tower"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.nitricAcid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.nitrate, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.sulfuricAcid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("foamer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.foamPolymer, 1);
            consumeItems(with(AtlantisItems.deepPolymer, 1, AtlantisItems.bromine, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.catalystLiquid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("composite-resin-vat"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.compositeResin, 1);
            consumeItems(with(AtlantisItems.polymerResin, 1, AtlantisItems.glassFiber, 1, AtlantisItems.seaSalt, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("polyester-reactor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.polyester, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.glassFiber, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.resinLiquid, 0.10f, AtlantisLiquids.ammoniaSolution, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("coating-resin-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.coatingResin, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.compositeResin, 1, AtlantisItems.bromine, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("etch-resist-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.etchResist, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.polymerResin, 1, AtlantisItems.phosphorGlow, 1, AtlantisItems.seaSalt, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("general-electrolyzer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.causticSoda, 1);
            outputLiquids = LiquidStack.with(AtlantisLiquids.chlorine, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.saltSolution, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("hcl-absorber"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.hydrochloricAcid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.chlorine, 0.10f, AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("desalinator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.pureWater, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("hf-reactor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.hydrofluoricAcid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.quartz, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.sulfuricAcid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("wash-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.warshWash, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.causticSoda, 1, AtlantisItems.coralDust, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.pureWater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("strip-liquid-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.stripLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.warshWash, 0.10f, AtlantisLiquids.sulfuricAcid, 0.10f, AtlantisLiquids.hydrofluoricAcid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("sonar-crystal-furnace"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.sonarCrystal, 1);
            consumeItems(with(AtlantisItems.sonarChip, 1, AtlantisItems.crystalPrism, 1, AtlantisItems.seaSalt, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("laser-crystal-furnace"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.laserCrystal, 1);
            consumeItems(with(AtlantisItems.opticalCrystal, 1, AtlantisItems.phosphor, 1, AtlantisItems.ventCrystal, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("quantum-dot-synthesizer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.quantumDot, 1);
            consumeItems(with(AtlantisItems.laserCrystal, 1, AtlantisItems.sonarCrystal, 1, AtlantisItems.crystalPowder, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("neural-crystal-grower"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.neuralCrystal, 1);
            consumeItems(with(AtlantisItems.biogel, 1, AtlantisItems.phosphor, 1, AtlantisItems.crystal, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("neural-chip-cultivator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.neuralChip, 1);
            consumeItems(with(AtlantisItems.neuralCrystal, 1, AtlantisItems.biogel, 1, AtlantisItems.kelpFiber, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("phase-gem-furnace"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.phaseGem, 1);
            consumeItems(with(AtlantisItems.phaseCrystal, 1, AtlantisItems.sonarCrystal, 1, AtlantisItems.crystalLattice, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("quantum-crystal-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.quantumCrystal, 1);
            consumeItems(with(AtlantisItems.laserCrystal, 1, AtlantisItems.sonarCrystal, 1, AtlantisItems.crystalLattice, 1));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("bio-gel-refiner"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.bioGel, 1);
            consumeItems(with(AtlantisItems.coral, 1, AtlantisItems.sulfur, 1, AtlantisItems.kelp, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("biogel-vat"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.biogel, 1);
            consumeItems(with(AtlantisItems.bioGel, 1, AtlantisItems.kelp, 1, AtlantisItems.chlorophyll, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("antibiotic-fermenter"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.antibiotic, 1);
            consumeItems(with(AtlantisItems.biogel, 1, AtlantisItems.trehalose, 1, AtlantisItems.phosphorGlow, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("medkit-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.medkit, 1);
            consumeItems(with(AtlantisItems.bioGel, 1, AtlantisItems.antibiotic, 1, AtlantisItems.kelpFiber, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("toxin-vat"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.neurotoxin, 1);
            consumeItems(with(AtlantisItems.kelp, 1, AtlantisItems.phosphate, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.acid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("hormone-synthesizer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.growthHormone, 1);
            consumeItems(with(AtlantisItems.nitrate, 1, AtlantisItems.phosphate, 1, AtlantisItems.kelp, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("serum-purifier"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.sporeSerum, 1);
            consumeItems(with(AtlantisItems.antibiotic, 1, AtlantisItems.biogel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.h2s, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("enzyme-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.deepEnzyme, 1);
            consumeItems(with(AtlantisItems.abyssalMud, 1, AtlantisItems.bioGel, 1, AtlantisItems.kelp, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("corrosive-enzyme-reactor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.corrosiveEnzyme, 1);
            consumeItems(with(AtlantisItems.deepEnzyme, 1, AtlantisItems.sulfurDust, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.acid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("nano-repair-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.nanoRepair, 1);
            consumeItems(with(AtlantisItems.selfHealGel, 1, AtlantisItems.neuralChip, 1, AtlantisItems.trehalose, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("chlorophyll-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.chlorophyll, 1);
            consumeItems(with(AtlantisItems.kelp, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("phosphor-glow-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.phosphorGlow, 1);
            consumeItems(with(AtlantisItems.phosphor, 1, AtlantisItems.phycobilin, 1, AtlantisItems.chlorophyll, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("trehalose-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.trehalose, 1);
            consumeItems(with(AtlantisItems.kelp, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("culture-broth-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.cultureBroth, 1);
            consumeItems(with(AtlantisItems.bioGel, 1, AtlantisItems.trehalose, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("neural-medium-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.neuralMedium, 1);
            consumeItems(with(AtlantisItems.cultureBroth, 1, AtlantisItems.biogel, 1, AtlantisItems.neurotoxin, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("fuel-synthesizer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.geothermalFuel, 1);
            consumeItems(with(AtlantisItems.ventPowder, 1, AtlantisItems.sulfurDust, 1, AtlantisItems.abyssalMud, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("high-energy-fuel-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.highEnergyFuel, 1);
            consumeItems(with(AtlantisItems.ventCore, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f, AtlantisLiquids.acid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("fuel-rod-press"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.fuelRod, 1);
            consumeItems(with(AtlantisItems.ventPowder, 1, AtlantisItems.titanalloy, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("fusion-fuel-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.fusionFuel, 1);
            consumeItems(with(AtlantisItems.highEnergyFuel, 1, AtlantisItems.lithiumDeuteride, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("lithium-deuteride-reactor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.lithiumDeuteride, 1);
            consumeItems(with(AtlantisItems.seaSalt, 1, AtlantisItems.titaniumSponge, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("curvature-stabilizer-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.curvatureStabilizer, 1);
            consumeItems(with(AtlantisItems.quantumDot, 1, AtlantisItems.memoryAlloy, 1, AtlantisItems.phaseGem, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("antimatter-containment-fab"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.antimatterContainment, 1);
            consumeItems(with(AtlantisItems.antimatterDrop, 1, AtlantisItems.phaseGem, 1, AtlantisItems.curvatureStabilizer, 1));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("starnet-fuel-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.starnetFuel, 1);
            consumeItems(with(AtlantisItems.highEnergyFuel, 1, AtlantisItems.ventCore, 1, AtlantisItems.fusionFuel, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("cold-plasma-generator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.coldPlasma, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.plasmaCell, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.superfluidHelium, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("superfluid-helium-liquefier"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.superfluidHelium, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.phaseGem, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f, AtlantisLiquids.cryoCoolant, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("vent-coolant-cycler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.ventCoolant, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.ventPowder, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.thermalFluid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("quantum-cyclotron"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.antimatterDrop, 1);
            consumeItems(with(AtlantisItems.ventCore, 1, AtlantisItems.phaseCrystal, 1));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("quantum-engine-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.quantumEngine, 1);
            consumeItems(with(AtlantisItems.antimatterDrop, 1, AtlantisItems.curvatureStabilizer, 1, AtlantisItems.phaseChip, 1, AtlantisItems.starnetAlloy, 1));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("sonar-chip-etcher"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.sonarCrystal, 1);
            consumeItems(with(AtlantisItems.sonarChip, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.acid, 0.10f, AtlantisLiquids.hydrofluoricAcid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("tidal-chip-mounter"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.tidalChip, 1);
            consumeItems(with(AtlantisItems.sonarCrystal, 1, AtlantisItems.neuralChip, 1, AtlantisItems.piezoChip, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("starnet-alloy-forge"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.starnetAlloy, 1);
            consumeItems(with(AtlantisItems.abyssalPlate, 1, AtlantisItems.curvatureStabilizer, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("supply-crate-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.supplyCrate, 1);
            consumeItems(with(AtlantisItems.landBrick, 1, AtlantisItems.structuralFrame, 1, AtlantisItems.logicCore, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("beacon-fab"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.supplyBeacon, 1);
            consumeItems(with(AtlantisItems.logicCore, 1, AtlantisItems.starnetAlloy, 1, AtlantisItems.sonarCore, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("depth-charge-line"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.depthCharge, 1);
            consumeItems(with(AtlantisItems.torpedoWarhead, 1, AtlantisItems.sulfurIncendiary, 1, AtlantisItems.rubber, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("armor-piercer-mill"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.armorPiercer, 1);
            consumeItems(with(AtlantisItems.crystalRound, 1, AtlantisItems.titanalloy, 1, AtlantisItems.ceramicArmor, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("split-round-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.splitRound, 1);
            consumeItems(with(AtlantisItems.coralSlug, 1, AtlantisItems.deepPolymer, 1, AtlantisItems.sonarChip, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("torpedo-fuel-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.torpedoFuel, 1);
            consumeItems(with(AtlantisItems.deepEnzyme, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.h2s, 0.10f, AtlantisLiquids.acid, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("guidance-line"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.torpedoGuidance, 1);
            consumeItems(with(AtlantisItems.sonarCore, 1, AtlantisItems.piezoChip, 1, AtlantisItems.logicCore, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("warhead-assembler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.torpedoWarhead, 1);
            consumeItems(with(AtlantisItems.crystalRound, 1, AtlantisItems.sulfur, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("jammer-generator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.sonarJammer, 1);
            consumeItems(with(AtlantisItems.sonarCrystal, 1, AtlantisItems.phosphorGlow, 1, AtlantisItems.crystalCapacitor, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("emp-round-winder"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.empRound, 1);
            consumeItems(with(AtlantisItems.crystalCapacitor, 2, AtlantisItems.phaseGem, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("plasma-round-filler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.plasmaRound, 1);
            consumeItems(with(AtlantisItems.plasmaCell, 1, AtlantisItems.opticalCrystal, 1, AtlantisItems.crystal, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("phase-round-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.phaseRound, 1);
            consumeItems(with(AtlantisItems.phaseGem, 1, AtlantisItems.armorPiercer, 1, AtlantisItems.phaseChip, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("antimatter-round-containment"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.antimatterRound, 1);
            consumeItems(with(AtlantisItems.antimatterDrop, 1, AtlantisItems.phaseRound, 1, AtlantisItems.antimatterContainment, 1));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("rocket-propellant-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.rocketPropellant, 1);
            consumeItems(with(AtlantisItems.highEnergyFuel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f, AtlantisLiquids.coolant, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("land-kit-line"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.landKit, 1);
            consumeItems(with(AtlantisItems.landBrick, 1, AtlantisItems.structuralFrame, 1, AtlantisItems.logicCore, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("star-crystal-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.starCrystal, 1);
            consumeItems(with(AtlantisItems.phaseCrystal, 1, AtlantisItems.starnetAlloy, 1, AtlantisItems.ventCrystal, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("spore-filter-fab"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputItem = new ItemStack(AtlantisItems.sporeFilter, 1);
            consumeItems(with(AtlantisItems.bioGel, 1, AtlantisItems.glassFiber, 1, AtlantisItems.crystal, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("terraform-stim-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.terraformStim, 1);
            consumeItems(with(AtlantisItems.growthHormone, 1, AtlantisItems.deepEnzyme, 1, AtlantisItems.phosphate, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("tidal-module-line"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.tidalModule, 1);
            consumeItems(with(AtlantisItems.piezoChip, 1, AtlantisItems.crystal, 1, AtlantisItems.titanalloy, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("crux-plate-press"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.cruxPlate, 1);
            consumeItems(with(AtlantisItems.abyssalPlate, 1, AtlantisItems.sulfurDust, 1, AtlantisItems.coralConcrete, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("relic-restorer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.relic, 1);
            consumeItems(with(AtlantisItems.ancientFossil, 1, AtlantisItems.lostTablet, 1, AtlantisItems.quantumEngine, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("starchart-decoder"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.starchart, 1);
            consumeItems(with(AtlantisItems.lostTablet, 1, AtlantisItems.xenoSample, 1, AtlantisItems.logicCore, 1));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("command-center"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputItem = new ItemStack(AtlantisItems.counterplan, 1);
            consumeItems(with(AtlantisItems.coreFragment, 1, AtlantisItems.starchart, 1, AtlantisItems.tidalChip, 1));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("reverse-osmosis"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 50f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.pureWater, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            size = 2;
        }};
        new GenericCrafter("brine-concentrator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.concentratedBrine, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.brine, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("salt-dissolver"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 50f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.saltSolution, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.seaSalt, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            size = 2;
        }};
        new GenericCrafter("magnesium-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.magnesiumBrine, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.brine, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("chlor-alkali-absorber"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.sodiumHypochlorite, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.causticSoda, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.chlorine, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("kelp-press"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 50f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.kelpJuice, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.kelp, 1));
            size = 2;
        }};
        new GenericCrafter("kelp-extract-tower"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.kelpExtract, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.kelpJuice, 0.10f, AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("bio-gel-dissolver"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.bioGelLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.bioGel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.pureWater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("biofuel-refiner"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.biofuel, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.kelp, 1, AtlantisItems.deepEnzyme, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("enzyme-dissolver"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.deepEnzymeLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.deepEnzyme, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("coral-glue-cooker"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.coralGlue, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.coralDust, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.kelpJuice, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("spore-culture-vat"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.sporeCulture, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.xenoSample, 1, AtlantisItems.cultureBroth, 1, AtlantisItems.sulfur, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("biodiesel-esterifier"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.biodiesel, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.causticSoda, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.biofuel, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("resin-dissolver"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.resinLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.polymerResin, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.seawater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("polymer-melter"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.moltenPolymer, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.deepPolymer, 1));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("cryo-cooler"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.cryoCoolant, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.coolant, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("thermal-fluid-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.thermalFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.abyssalMud, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.brine, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("phase-change-coolant-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.phaseChangeCoolant, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.ceramicArmor, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.coolant, 0.10f, AtlantisLiquids.hydrofluoricAcid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("biogas-digester"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.biomethane, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.kelp, 1, AtlantisItems.abyssalMud, 1));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("water-electrolyzer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 60f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.oxygen, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.pureWater, 0.10f));
            consumePower(0.5f);
            size = 2;
        }};
        new GenericCrafter("helium-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.helium, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f, AtlantisLiquids.geothermalSteam, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("heavy-water-electrolyzer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.deuterium, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.heavyWater, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("syngas-reactor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.syngas, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.steam, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("shielding-gas-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.shieldingGas, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.helium, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new GenericCrafter("ozone-generator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.ozone, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.oxygen, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new AttributeCrafter("geothermal-well"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.geothermalSteam, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.thermalFluid, 0.10f));
            consumePower(1.2f);
            size = 2;
            attribute = Attribute.heat;
            baseEfficiency = 0.35f; minEfficiency = 0f;
        }};
        new GenericCrafter("high-energy-fuel-liquefier"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.highEnergyFuelLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.highEnergyFuel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.coolant, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("nuclear-fuel-dissolver"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.nuclearFuelLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.fuelRod, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.sulfuricAcid, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("fusion-fuel-liquefier"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.fusionFuelLiquid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.fusionFuel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.cryoCoolant, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("plasma-fuel-injector"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.plasmaFuel, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.plasmaCell, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.h2s, 0.10f));
            consumePower(2.0f);
            size = 2;
        }};
        new GenericCrafter("propellant-synth"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.starnetPropellant, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.rocketPropellant, 1, AtlantisItems.starnetFuel, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.coldPlasma, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("torpedo-propellant-mixer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 70f;
            placeableLiquid = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.torpedoPropellant, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeLiquids(LiquidStack.with(AtlantisLiquids.h2s, 0.10f, AtlantisLiquids.acid, 0.10f, AtlantisLiquids.biofuel, 0.10f));
            consumePower(1.2f);
            size = 2;
        }};
        new AttributeCrafter("vent-melter"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 80f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.ventMelt, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.ventPowder, 1, AtlantisItems.abyssalMud, 1));
            consumePower(2.0f);
            size = 2;
            attribute = Attribute.heat;
            baseEfficiency = 0.35f; minEfficiency = 0f;
        }};
        new GenericCrafter("quantum-fluid-stabilizer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.quantumFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.quantumCrystal, 1, AtlantisItems.quantumDot, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.superfluidHelium, 0.10f));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("phase-fluid-modulator"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 100f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.phaseFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.phaseCrystal, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.quantumFluid, 0.10f, AtlantisLiquids.catalystLiquid, 0.10f));
            consumePower(4.0f);
            size = 3;
        }};
        new GenericCrafter("antimatter-fluid-stabilizer"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.antimatterFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.antimatterDrop, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.quantumFluid, 0.10f));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("curvature-fluid-injector"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.curvatureFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.curvatureStabilizer, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.antimatterFluid, 0.10f));
            consumePower(8.0f);
            size = 4;
        }};
        new GenericCrafter("relic-extractor"){{
            requirements(Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20));
            craftTime = 120f;
            placeableLiquid = true;
            floating = true;
            outputLiquids = LiquidStack.with(AtlantisLiquids.relicFluid, 0.10f);
            liquidOutputDirections = new int[]{-1};
            consumeItems(with(AtlantisItems.relic, 1));
            consumeLiquids(LiquidStack.with(AtlantisLiquids.phaseFluid, 0.10f));
            consumePower(8.0f);
            size = 4;
        }};
    }
}
