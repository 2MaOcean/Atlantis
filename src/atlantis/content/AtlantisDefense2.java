package atlantis.content;

import mindustry.content.*;
import mindustry.gen.Sounds;
import mindustry.type.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.units.*;
import mindustry.world.meta.*;
import atlantis.world.blocks.AtlantisExtraBlocks.*;

import static mindustry.type.ItemStack.with;

/**
 * 亚特兰蒂斯 · 防御辅助（第二批）。
 * 补齐 docs/design/06-defense.md 剩余条目。
 */
public final class AtlantisDefense2{

    private AtlantisDefense2(){}

    public static AlarmBlock alarm;
    public static FuseBlock fuse;
    public static SporeSuppressorBlock sporeSuppressor;
    public static SporePurifierBlock sporePurifier;
    public static OverdriveProjector turretStabilizer;
    public static DefenseBeaconBlock defenseBeacon;
    public static AmmoSupplyBlock ammoTower;
    public static RepairTower repairDroneStation;
    public static PointDefenseTurret antiMissile;

    public static void load(){
        alarm = new AlarmBlock("alarm"){{
            requirements(Category.logic, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 10));
            range = 150f;
            placeableLiquid = true;
        }};
        fuse = new FuseBlock("fuse"){{
            requirements(Category.power, with(AtlantisItems.crystal, 20, AtlantisItems.coralDust, 10));
            placeableLiquid = true;
        }};
        sporeSuppressor = new SporeSuppressorBlock("spore-suppressor"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 80, AtlantisItems.nanofiber, 40));
            range = 180f;
            size = 2;
            placeableLiquid = true;
        }};
        sporePurifier = new SporePurifierBlock("spore-purifier"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 60, AtlantisItems.nanofiber, 40));
            range = 120f;
            size = 2;
            placeableLiquid = true;
        }};
        turretStabilizer = new OverdriveProjector("turret-stabilizer"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 60, AtlantisItems.sonarChip, 30));
            size = 2;
            range = 110f;
            speedBoost = 1.25f;
            consumePower(1.5f);
            placeableLiquid = true;
        }};
        ammoTower = new AmmoSupplyBlock("ammo-tower"){{
            requirements(Category.defense, with(AtlantisItems.structuralFrame, 80, AtlantisItems.crystal, 60));
            size = 3;
            range = 220f;
            itemCapacity = 400;
        }};
        repairDroneStation = new RepairTower("repair-drone-station"){{
            requirements(Category.defense, with(AtlantisItems.structuralFrame, 60, AtlantisItems.crystal, 60));
            size = 2;
            range = 100f;
            healAmount = 1.5f;
            consumePower(1f);
            consumeLiquid(AtlantisLiquids.ozone, 3f / 60f);
            placeableLiquid = true;
        }};
        antiMissile = new PointDefenseTurret("anti-missile"){{
            requirements(Category.turret, with(AtlantisItems.crystal, 100, AtlantisItems.sonarChip, 60, AtlantisItems.titanalloy, 40));
            size = 2;
            range = 180f;
            consumePower(8f);
            shootLength = 5f;
            bulletDamage = 30f;
            reload = 8f;
            envEnabled |= Env.space | Env.underwater;
            shootSound = Sounds.shootSegment;
            placeableLiquid = true;
        }};
        defenseBeacon = new DefenseBeaconBlock("defense-beacon"){{
            requirements(Category.defense, with(AtlantisItems.crystal, 60, AtlantisItems.structuralFrame, 40));
            size = 2;
            health = 2000;
        }};
    }
}
