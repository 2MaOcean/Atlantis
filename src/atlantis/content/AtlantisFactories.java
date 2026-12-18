package atlantis.content;

import arc.graphics.Color;
import mindustry.content.*;
import mindustry.entities.effect.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.blocks.production.*;
import mindustry.world.meta.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 工厂与合成链。
 *
 * 对应 docs/design/05-production.md 的配方；所有工厂默认可在水下放置。
 * 输入加 "(补给)" 的原版物品先直接使用对应原版物品，
 * 后续由「星际补给终端」统一产出。
 */
public final class AtlantisFactories{

    private AtlantisFactories(){}

    private static GenericCrafter crafter(String name, Category cat, ItemStack[] req,
            ItemStack[] inputs, ItemStack output, float craftTime, float power){
        GenericCrafter b = new GenericCrafter(name){{
            requirements(cat, req);
            craftTime = craftTime;
            outputItem = output;
            placeableLiquid = true;
            if(power > 0f) consumePower(power);
            if(inputs != null && inputs.length > 0) consumeItems(inputs);
        }};
        return b;
    }

    private static GenericCrafter liquidCrafter(String name, Category cat, ItemStack[] req,
            LiquidStack[] liqIn, LiquidStack liqOut, ItemStack output, float craftTime, float power){
        GenericCrafter b = new GenericCrafter(name){{
            requirements(cat, req);
            craftTime = craftTime;
            outputItem = output;
            outputLiquid = liqOut;
            placeableLiquid = true;
            if(power > 0f) consumePower(power);
            if(liqIn != null && liqIn.length > 0) consumeLiquids(liqIn);
        }};
        return b;
    }

    public static void load(){
        basic();
        chemistry();
        optics();
        structure();
        energy();
        ammo();
    }

    private static void basic(){
        crafter("coral-crusher", Category.crafting, with(AtlantisItems.coral, 30),
            with(AtlantisItems.coral, 2), new ItemStack(AtlantisItems.coralDust, 1), 60f, 0f);
        crafter("sulfur-crusher", Category.crafting, with(AtlantisItems.coral, 30, AtlantisItems.coralDust, 20),
            with(AtlantisItems.sulfur, 2), new ItemStack(AtlantisItems.sulfurDust, 1), 60f, 0f);
        crafter("lime-kiln", Category.crafting, with(AtlantisItems.coralDust, 30),
            with(AtlantisItems.coralDust, 3), new ItemStack(AtlantisItems.lime, 1), 90f, 0f);
        crafter("kelp-fiber-mill", Category.crafting, with(AtlantisItems.kelp, 20, AtlantisItems.glassBatch, 10),
            with(AtlantisItems.kelp, 2), new ItemStack(AtlantisItems.kelpFiber, 1), 60f, 0f);
        crafter("coral-gravel-sifter", Category.crafting, with(AtlantisItems.coral, 25),
            with(AtlantisItems.coral, 2), new ItemStack(AtlantisItems.coralGravel, 2), 60f, 0f);
        crafter("carbon-black-kiln", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.glassBatch, 20),
            with(AtlantisItems.kelp, 2, AtlantisItems.seaSand, 1), new ItemStack(AtlantisItems.carbonBlack, 1), 80f, 0f);
        crafter("calciner", Category.crafting, with(AtlantisItems.coralDust, 30, AtlantisItems.coral, 30),
            with(AtlantisItems.seaSalt, 2, AtlantisItems.lime, 1), new ItemStack(AtlantisItems.sodaAsh, 1), 90f, 0f);
        crafter("glass-batch-mixer", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.coralDust, 20),
            with(AtlantisItems.seaSand, 2, AtlantisItems.lime, 1, AtlantisItems.sodaAsh, 1),
            new ItemStack(AtlantisItems.glassBatch, 1), 80f, 0f);
        crafter("sea-glass-furnace", Category.crafting, with(AtlantisItems.glassBatch, 30, AtlantisItems.coral, 30),
            with(AtlantisItems.glassBatch, 2), new ItemStack(AtlantisItems.seaGlass, 1), 60f, 0f);
        crafter("glass-fiber-drawer", Category.crafting, with(AtlantisItems.seaGlass, 30, AtlantisItems.coral, 40),
            with(AtlantisItems.seaGlass, 2), new ItemStack(AtlantisItems.glassFiber, 1), 60f, 0f);
        crafter("optical-glass-kiln", Category.crafting, with(AtlantisItems.seaGlass, 40, AtlantisItems.coral, 40),
            with(AtlantisItems.seaGlass, 2, AtlantisItems.quartz, 1), new ItemStack(AtlantisItems.opticalGlass, 1), 80f, 0f);
        crafter("concrete-mixer", Category.crafting, with(AtlantisItems.coral, 40),
            with(AtlantisItems.coralGravel, 2, AtlantisItems.lime, 1, AtlantisItems.seaSand, 1),
            new ItemStack(AtlantisItems.coralConcrete, 1), 80f, 0f);
        crafter("reinforced-concrete-mixer", Category.crafting, with(AtlantisItems.coralConcrete, 30, AtlantisItems.coral, 30),
            with(AtlantisItems.coralConcrete, 1, AtlantisItems.kelpFiber, 1),
            new ItemStack(AtlantisItems.reinforcedConcrete, 1), 80f, 0f);
        crafter("crystal-crusher", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 20),
            with(AtlantisItems.crystal, 1), new ItemStack(AtlantisItems.crystalPowder, 2), 60f, 0f);
        crafter("phosphor-furnace", Category.crafting, with(AtlantisItems.coralConcrete, 30, AtlantisItems.coral, 50),
            with(AtlantisItems.phosphate, 2, AtlantisItems.seaSand, 1, AtlantisItems.carbonBlack, 1),
            new ItemStack(AtlantisItems.phosphor, 1), 90f, 0f);
        crafter("chlor-alkali-cell", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.seaGlass, 20),
            with(AtlantisItems.seaSalt, 1), new ItemStack(AtlantisItems.causticSoda, 1), 60f, 0.5f);
        crafter("bromine-extractor", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.seaGlass, 30),
            with(AtlantisItems.seaSalt, 2, AtlantisItems.seaSand, 1), new ItemStack(AtlantisItems.bromine, 1), 90f, 0.5f);
    }

    private static void chemistry(){
        liquidCrafter("polymer-vat", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.glassBatch, 30),
            new LiquidStack[]{new LiquidStack(AtlantisLiquids.h2s, 0.1f)}, null,
            new ItemStack(AtlantisItems.polymerResin, 1), 60f, 1f);
        liquidCrafter("resin-curing-oven", Category.crafting, with(AtlantisItems.polymerResin, 30, AtlantisItems.coral, 40),
            new LiquidStack[]{new LiquidStack(AtlantisLiquids.catalystLiquid, 0.1f)},
            null, new ItemStack(AtlantisItems.deepPolymer, 1), 70f, 1.5f);
        crafter("vulcanizer", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.polymerResin, 20),
            with(AtlantisItems.kelpFiber, 1, AtlantisItems.sulfurDust, 1, AtlantisItems.carbonBlack, 1),
            new ItemStack(AtlantisItems.rubber, 1), 70f, 0f);
        crafter("sealant-mixer", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.polymerResin, 30),
            with(AtlantisItems.rubber, 1, AtlantisItems.deepPolymer, 1, AtlantisItems.bromine, 1),
            new ItemStack(AtlantisItems.sealant, 1), 80f, 0f);
        liquidCrafter("sulfuric-acid-plant", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.glassBatch, 20),
            new LiquidStack[]{new LiquidStack(AtlantisLiquids.seawater, 0.2f)},
            new LiquidStack(AtlantisLiquids.sulfuricAcid, 0.1f), null, 60f, 0.5f);
        liquidCrafter("catalyst-kiln", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.coralDust, 40),
            null, new LiquidStack(AtlantisLiquids.catalystLiquid, 0.1f), null, 60f, 1f);
        liquidCrafter("acid-blender", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.seaGlass, 30),
            null, new LiquidStack(AtlantisLiquids.acid, 0.1f), null, 60f, 0.5f);
        liquidCrafter("heavy-water-still", Category.crafting, with(AtlantisItems.coral, 50, AtlantisItems.seaGlass, 40),
            null, new LiquidStack(AtlantisLiquids.heavyWater, 0.08f), null, 60f, 1f);
        liquidCrafter("coolant-mixer", Category.crafting, with(AtlantisItems.coral, 60, AtlantisItems.crystal, 30),
            null, new LiquidStack(AtlantisLiquids.coolant, 0.1f), null, 60f, 1f);
    }

    private static void optics(){
        crafter("sonar-array", Category.crafting, with(AtlantisItems.crystal, 40, AtlantisItems.coral, 60),
            with(AtlantisItems.crystal, 1, AtlantisItems.quartz, 1, AtlantisItems.kelpFiber, 1),
            new ItemStack(AtlantisItems.sonarChip, 1), 70f, 1f);
        crafter("logic-core-line", Category.crafting, with(AtlantisItems.sonarChip, 30, AtlantisItems.crystal, 40),
            with(AtlantisItems.crystal, 1, AtlantisItems.sonarChip, 1, AtlantisItems.phosphor, 1),
            new ItemStack(AtlantisItems.logicCore, 1), 80f, 1.5f);
        crafter("sonar-core-packager", Category.crafting, with(AtlantisItems.sonarChip, 30, AtlantisItems.logicCore, 20),
            with(AtlantisItems.sonarChip, 1, AtlantisItems.logicCore, 1, AtlantisItems.kelpFiber, 1),
            new ItemStack(AtlantisItems.sonarCore, 1), 80f, 1.5f);
        crafter("piezo-press", Category.crafting, with(AtlantisItems.crystal, 30, AtlantisItems.coral, 40),
            with(AtlantisItems.crystal, 1, AtlantisItems.kelpFiber, 1, AtlantisItems.quartz, 1),
            new ItemStack(AtlantisItems.piezoChip, 1), 70f, 0.5f);
        crafter("crystal-prism-grinder", Category.crafting, with(AtlantisItems.crystal, 40, AtlantisItems.opticalGlass, 20),
            with(AtlantisItems.crystal, 1, AtlantisItems.opticalGlass, 1, AtlantisItems.phosphor, 1),
            new ItemStack(AtlantisItems.crystalPrism, 1), 80f, 1f);
        crafter("optical-crystal-furnace", Category.crafting, with(AtlantisItems.opticalGlass, 40, AtlantisItems.crystalPrism, 20),
            with(AtlantisItems.opticalGlass, 2, AtlantisItems.crystalPowder, 1, AtlantisItems.crystalPrism, 1),
            new ItemStack(AtlantisItems.opticalCrystal, 1), 90f, 1.5f);
        liquidCrafter("crystal-capacitor-winder", Category.crafting, with(AtlantisItems.crystal, 40, AtlantisItems.coral, 60),
            new LiquidStack[]{new LiquidStack(AtlantisLiquids.acid, 0.1f)},
            null, null, 80f, 1.5f);
    }

    private static void structure(){
        crafter("titanium-sponge-kiln", Category.crafting, with(AtlantisItems.coralConcrete, 40, AtlantisItems.coral, 60),
            with(Items.titanium, 1, AtlantisItems.sulfur, 1), new ItemStack(AtlantisItems.titaniumSponge, 1), 90f, 1f);
        crafter("alloy-forge", Category.crafting, with(AtlantisItems.coralConcrete, 50, AtlantisItems.titaniumSponge, 20),
            with(AtlantisItems.titaniumSponge, 2, AtlantisItems.coralDust, 1, AtlantisItems.carbonBlack, 1),
            new ItemStack(AtlantisItems.titanalloy, 1), 90f, 1.5f);
        crafter("steel-furnace", Category.crafting, with(AtlantisItems.coralConcrete, 50, AtlantisItems.coral, 80),
            with(Items.coal, 2, AtlantisItems.sulfurDust, 1, AtlantisItems.coralDust, 1),
            new ItemStack(AtlantisItems.deepSteel, 1), 90f, 1f);
        crafter("carbon-fiber-spinner", Category.crafting, with(AtlantisItems.deepSteel, 30, AtlantisItems.coral, 80),
            with(AtlantisItems.carbonBlack, 1, AtlantisItems.polymerResin, 1, Items.coal, 1),
            new ItemStack(AtlantisItems.carbonFiber, 1), 80f, 1.5f);
        crafter("nanofiber-mill", Category.crafting, with(AtlantisItems.carbonFiber, 30, AtlantisItems.deepSteel, 30),
            with(AtlantisItems.carbonFiber, 1, AtlantisItems.glassFiber, 1, AtlantisItems.kelpFiber, 1),
            new ItemStack(AtlantisItems.nanofiber, 1), 90f, 2f);
        crafter("frame-assembler", Category.crafting, with(AtlantisItems.deepSteel, 40, AtlantisItems.titanalloy, 40),
            with(AtlantisItems.deepSteel, 1, AtlantisItems.titanalloy, 1, AtlantisItems.coralConcrete, 1),
            new ItemStack(AtlantisItems.structuralFrame, 1), 80f, 1.5f);
        crafter("armor-press", Category.crafting, with(AtlantisItems.deepSteel, 50, AtlantisItems.titanalloy, 40),
            with(AtlantisItems.titanalloy, 2, AtlantisItems.deepPolymer, 1, AtlantisItems.structuralFrame, 1),
            new ItemStack(AtlantisItems.abyssalPlate, 1), 90f, 2f);
        crafter("composite-armor-laminator", Category.crafting, with(AtlantisItems.abyssalPlate, 40, AtlantisItems.deepPolymer, 30),
            with(AtlantisItems.abyssalPlate, 2, AtlantisItems.compositeResin, 1, AtlantisItems.crystalPowder, 1),
            new ItemStack(AtlantisItems.compositeArmor, 1), 90f, 2f);
        crafter("ceramic-kiln", Category.crafting, with(AtlantisItems.coralConcrete, 50, AtlantisItems.coral, 100),
            with(AtlantisItems.glassBatch, 1, AtlantisItems.crystalPowder, 1, AtlantisItems.phosphor, 1),
            new ItemStack(AtlantisItems.ceramicArmor, 1), 90f, 2f);
        crafter("lattice-weaver", Category.crafting, with(AtlantisItems.crystal, 50, AtlantisItems.carbonFiber, 30),
            with(AtlantisItems.crystal, 1, AtlantisItems.nanofiber, 1, AtlantisItems.glassFiber, 1),
            new ItemStack(AtlantisItems.crystalLattice, 1), 90f, 2f);
    }

    private static void energy(){
        ventRefiner();
        crafter("vent-core-crusher", Category.crafting, with(AtlantisItems.ventCore, 30, AtlantisItems.coralConcrete, 50),
            with(AtlantisItems.ventCore, 1), new ItemStack(AtlantisItems.ventPowder, 2), 60f, 1f);
        crafter("vent-crystallizer", Category.crafting, with(AtlantisItems.ventCore, 40, AtlantisItems.coralConcrete, 60),
            with(AtlantisItems.ventCore, 1, AtlantisItems.sulfur, 1, AtlantisItems.seaSalt, 1),
            new ItemStack(AtlantisItems.ventCrystal, 1), 90f, 1.5f);
        crafter("plasma-containment", Category.crafting, with(AtlantisItems.ventCrystal, 30, AtlantisItems.opticalCrystal, 20),
            with(AtlantisItems.ventCrystal, 1, AtlantisItems.opticalCrystal, 1), new ItemStack(AtlantisItems.plasmaCell, 1), 90f, 2f);
        crafter("geothermal-fuel-synth", Category.crafting, with(AtlantisItems.ventPowder, 30, AtlantisItems.coralConcrete, 50),
            with(AtlantisItems.ventPowder, 1, AtlantisItems.sulfurDust, 1, AtlantisItems.deepPolymer, 1),
            new ItemStack(AtlantisItems.geothermalFuel, 1), 80f, 1f);
        crafter("cooling-core-fab", Category.crafting, with(AtlantisItems.coralConcrete, 50, AtlantisItems.titanalloy, 20),
            with(AtlantisItems.crystal, 1, AtlantisItems.titaniumSponge, 1, AtlantisItems.coralDust, 1),
            new ItemStack(AtlantisItems.coolingCore, 1), 80f, 1.5f);
    }

    private static void ammo(){
        crafter("slug-press", Category.crafting, with(AtlantisItems.coral, 30),
            with(AtlantisItems.coralDust, 1, AtlantisItems.seaSalt, 1, AtlantisItems.lime, 1),
            new ItemStack(AtlantisItems.coralSlug, 1), 70f, 0f);
        crafter("ammo-assembler", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.crystal, 30),
            with(AtlantisItems.crystal, 1, AtlantisItems.coralSlug, 1, AtlantisItems.phosphor, 1),
            new ItemStack(AtlantisItems.crystalRound, 1), 80f, 1f);
        crafter("incendiary-filler", Category.crafting, with(AtlantisItems.coral, 40, AtlantisItems.coralDust, 30),
            with(AtlantisItems.sulfurDust, 1, AtlantisItems.phosphor, 1, AtlantisItems.kelpFiber, 1),
            new ItemStack(AtlantisItems.sulfurIncendiary, 1), 70f, 0f);
    }

    /** 热泉浓缩炉：需靠近热泉（heat 属性）。 */
    private static void ventRefiner(){
        new AttributeCrafter("vent-refiner"){{
            requirements(Category.crafting, with(AtlantisItems.crystal, 40, AtlantisItems.coralConcrete, 60));
            craftTime = 120f;
            outputItem = new ItemStack(AtlantisItems.ventCore, 1);
            consumeItems(with(AtlantisItems.crystal, 1));
            consumeLiquid(AtlantisLiquids.h2s, 0.05f);
            consumePower(2f);
            attribute = Attribute.heat;
            minEfficiency = 0.0001f;
            placeableLiquid = true;
            floating = true;
        }};
    }
}
