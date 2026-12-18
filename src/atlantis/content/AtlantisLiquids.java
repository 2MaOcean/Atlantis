package atlantis.content;

import arc.graphics.Color;
import mindustry.type.Liquid;

/**
 * 亚特兰蒂斯 · 流体与气体。
 * 对应 docs/design/02-liquids.md（64 项）。气体设 gas=true。
 */
public final class AtlantisLiquids{

    private AtlantisLiquids(){}

    public static Liquid seawater, pureWater, brine, concentratedBrine, heavyWater, saltSolution;
    public static Liquid magnesiumBrine, deepWater, sulfuricAcid, hydrochloricAcid, nitricAcid, hydrofluoricAcid;
    public static Liquid acid, chlorine, sodiumHypochlorite, ammoniaSolution, warshWash, etchResist;
    public static Liquid kelpJuice, kelpExtract, bioGelLiquid, biofuel, deepEnzymeLiquid, cultureBroth;
    public static Liquid coralGlue, neuralMedium, sporeCulture, biodiesel, resinLiquid, moltenPolymer;
    public static Liquid adhesiveLiquid, coatingResin, catalystLiquid, polyester, stripLiquid, coolant;
    public static Liquid cryoCoolant, thermalFluid, ventCoolant, phaseChangeCoolant, superfluidHelium, coldPlasma;
    public static Liquid h2s, steam, biomethane, oxygen, helium, deuterium, syngas, shieldingGas, ozone;
    public static Liquid geothermalSteam, highEnergyFuelLiquid, nuclearFuelLiquid, fusionFuelLiquid, plasmaFuel;
    public static Liquid starnetPropellant, torpedoPropellant, ventMelt, quantumFluid, phaseFluid;
    public static Liquid antimatterFluid, curvatureFluid, relicFluid;

    public static void load(){
        // A. 海水与盐卤
        seawater = liquid("seawater", "3b8fd8", false);
        pureWater = liquid("pure-water", "c8f0ff", false);
        brine = liquid("brine", "5fa8c8", false);
        concentratedBrine = liquid("concentrated-brine", "6fb8d8", false);
        heavyWater = liquid("heavy-water", "6fc8f0", false);
        saltSolution = liquid("salt-solution", "a8d8e8", false);
        magnesiumBrine = liquid("magnesium-brine", "8fbfc8", false);
        deepWater = liquid("deep-water", "1f4f8f", false);

        // B. 酸碱与溶剂
        sulfuricAcid = liquid("sulfuric-acid", "e8d86a", false);
        hydrochloricAcid = liquid("hydrochloric-acid", "d8e8c8", false);
        nitricAcid = liquid("nitric-acid", "e8d8b0", false);
        hydrofluoricAcid = liquid("hydrofluoric-acid", "c8e8e8", false);
        acid = liquid("acid", "b8e04a", false);
        chlorine = gas("chlorine", "c8e08a");
        sodiumHypochlorite = liquid("sodium-hypochlorite", "d8f0e0", false);
        ammoniaSolution = liquid("ammonia-solution", "b8e0f0", false);
        warshWash = liquid("warsh-wash", "d0e8f0", false);
        etchResist = liquid("etch-resist", "a8b8d8", false);

        // C. 有机与生物
        kelpJuice = liquid("kelp-juice", "3f8f4a", false);
        kelpExtract = liquid("kelp-extract", "5aa85f", false);
        bioGelLiquid = liquid("bio-gel-liquid", "7fe0a8", false);
        biofuel = liquid("biofuel", "8fc04a", false);
        deepEnzymeLiquid = liquid("deep-enzyme-liquid", "5fb8a0", false);
        cultureBroth = liquid("culture-broth", "c8e8b8", false);
        coralGlue = liquid("coral-glue", "d8a88a", false);
        neuralMedium = liquid("neural-medium", "c8a8e8", false);
        sporeCulture = liquid("spore-culture", "a85ac8", false);
        biodiesel = liquid("biodiesel", "a8c060", false);

        // D. 聚合物与树脂
        resinLiquid = liquid("resin-liquid", "7a8fb0", false);
        moltenPolymer = liquid("molten-polymer", "4a5f9a", false);
        adhesiveLiquid = liquid("adhesive-fluid", "d8e2f0", false);
        coatingResin = liquid("coating-resin", "6f7fa8", false);
        catalystLiquid = liquid("catalyst-liquid", "ffb86a", false);
        polyester = liquid("polyester", "b0c0d0", false);
        stripLiquid = liquid("strip-liquid", "c8d0e0", false);

        // E. 冷却与导热
        coolant = liquid("coolant", "6fd0ff", false);
        cryoCoolant = liquid("cryo-coolant", "b8f0ff", false);
        thermalFluid = liquid("thermal-fluid", "d8906a", false);
        ventCoolant = liquid("vent-coolant", "ff9a6a", false);
        phaseChangeCoolant = liquid("phase-change-coolant", "8fd8f0", false);
        superfluidHelium = liquid("superfluid-helium", "d8f8ff", false);
        coldPlasma = gas("cold-plasma", "b8c8ff");

        // F. 气体
        h2s = gas("h2s", "d8e0a8");
        steam = gas("steam", "e0f0f8");
        biomethane = gas("biomethane", "a8d8a8");
        oxygen = gas("oxygen", "b8d8ff");
        helium = gas("helium", "d8f0f8");
        deuterium = gas("deuterium", "a8e8f0");
        syngas = gas("syngas", "c8c0a8");
        shieldingGas = gas("shielding-gas", "c8d0d8");
        ozone = gas("ozone", "a8d8e8");

        // G. 燃料与推进
        geothermalSteam = gas("geothermal-steam", "ffd8a8");
        highEnergyFuelLiquid = liquid("high-energy-fuel-liquid", "ff8a4a", false);
        nuclearFuelLiquid = liquid("nuclear-fuel-liquid", "9fe08a", false);
        fusionFuelLiquid = liquid("fusion-fuel-liquid", "a8f0ff", false);
        plasmaFuel = gas("plasma-fuel", "ff8ae8");
        starnetPropellant = liquid("starnet-propellant", "ffd0a8", false);
        torpedoPropellant = liquid("torpedo-propellant", "8fc8a8", false);
        ventMelt = liquid("vent-melt", "ffb06a", false);

        // H. 特殊与终局
        quantumFluid = liquid("quantum-fluid", "d8b0ff", false);
        phaseFluid = liquid("phase-fluid", "e8d0ff", false);
        antimatterFluid = liquid("antimatter-fluid", "f0c0ff", false);
        curvatureFluid = liquid("curvature-fluid", "b0a8ff", false);
        relicFluid = liquid("relic-fluid", "e8d8a0", false);
    }

    private static Liquid liquid(String name, String color, boolean flowery){
        Liquid l = new Liquid(name, Color.valueOf(color));
        l.gas = false;
        l.temperature = 0.5f;
        return l;
    }

    private static Liquid gas(String name, String color){
        Liquid l = new Liquid(name, Color.valueOf(color));
        l.gas = true;
        l.temperature = 0.5f;
        return l;
    }
}
