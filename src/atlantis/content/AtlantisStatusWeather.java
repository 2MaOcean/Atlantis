package atlantis.content;

import arc.graphics.Color;
import arc.util.Time;
import mindustry.content.Fx;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.type.weather.*;
import mindustry.world.meta.Attribute;

/**
 * 亚特兰蒂斯 · 状态效果（22）与天气（16）。
 * 天气基于原版 RainWeather / ParticleWeather，状态基于 StatusEffect。
 */
public final class AtlantisStatusWeather{

    private AtlantisStatusWeather(){}

    public static StatusEffect wet, saltCorrosion, highPressure, chilled, burning, corroded;
    public static StatusEffect splitMark, sonarLocked, empStunned, plasmaBurn, sporeInfected, sporeParasitized;
    public static StatusEffect memoryHeal, phaseInstability, quantumEntangled, tidalResonance, deepTerror;
    public static StatusEffect ventHeat, nanoRepair, starnetAdapted, sulfurPoisoned, regeneration;

    public static Weather tidalRain, coralStorm, seaFog, saltMist, abyssalStorm, springTide;
    public static Weather ventPlume, h2sFog, magneticStorm, aurora, acidRain, sporeCloud;
    public static Weather phaseTurbulence, quantumPulse, starnetColdFront, starnetRadRain;

    public static void load(){
        loadStatus();
        loadWeather();
    }

    private static StatusEffect status(String name, String hue){
        return new StatusEffect(name){{
            this.color = Color.valueOf(hue);
            effect = Fx.none;
            applyEffect = Fx.none;
            effectChance = 0.1f;
        }};
    }

    private static void loadStatus(){
        wet = status("wet", "4aa8ff");
        wet.speedMultiplier = 0.9f;

        saltCorrosion = status("salt-corrosion", "c8d8d8");
        saltCorrosion.damage = 0.1f;
        saltCorrosion.intervalDamageTime = 60f;
        saltCorrosion.intervalDamage = 4f;

        highPressure = status("high-pressure", "2a4a8a");
        highPressure.intervalDamageTime = 60f;
        highPressure.intervalDamage = 5f;

        chilled = status("chilled", "8fd8ff");
        chilled.speedMultiplier = 0.8f;

        burning = status("burning", "ff7a3a");
        burning.intervalDamageTime = 20f;
        burning.intervalDamage = 6f;

        corroded = status("corroded", "9fd04a");
        corroded.damageMultiplier = 0.85f;
        corroded.intervalDamageTime = 60f;
        corroded.intervalDamage = 5f;

        splitMark = status("split-mark", "ffb0b0");
        splitMark.damageMultiplier = 1.15f;

        sonarLocked = status("sonar-locked", "6fd0ff");

        empStunned = status("emp-stunned", "c0b0ff");
        empStunned.disarm = true;
        empStunned.speedMultiplier = 0.6f;

        plasmaBurn = status("plasma-burn", "ff8ae8");
        plasmaBurn.intervalDamageTime = 20f;
        plasmaBurn.intervalDamage = 9f;

        sporeInfected = status("spore-infected", "a85ac8");
        sporeInfected.intervalDamageTime = 40f;
        sporeInfected.intervalDamage = 4f;

        sporeParasitized = status("spore-parasitized", "8a3aa8");
        sporeParasitized.damageMultiplier = 0.7f;
        sporeParasitized.speedMultiplier = 0.8f;

        memoryHeal = status("memory-heal", "b0c8d8");
        memoryHeal.damage = -0.3f;

        phaseInstability = status("phase-instability", "d8c0ff");
        phaseInstability.speedMultiplier = 0.85f;

        quantumEntangled = status("quantum-entangled", "a8c8ff");
        quantumEntangled.damage = 0.2f;

        tidalResonance = status("tidal-resonance", "6fd8e8");
        tidalResonance.reloadMultiplier = 1.15f;

        deepTerror = status("deep-terror", "3a4a7a");
        deepTerror.speedMultiplier = 0.85f;
        deepTerror.damageMultiplier = 0.9f;

        ventHeat = status("vent-heat", "ff9a5a");
        ventHeat.intervalDamageTime = 30f;
        ventHeat.intervalDamage = 4f;

        nanoRepair = status("nano-repair", "a8ffd0");
        nanoRepair.damage = -0.6f;

        starnetAdapted = status("starnet-adapted", "b0c8d8");
        starnetAdapted.healthMultiplier = 1.1f;

        sulfurPoisoned = status("sulfur-poisoned", "d8e08a");
        sulfurPoisoned.intervalDamageTime = 40f;
        sulfurPoisoned.intervalDamage = 4f;

        regeneration = status("regeneration", "7fe0a8");
        regeneration.damage = -0.8f;
    }

    private static Weather particle(String name, String hue, int layers){
        return new ParticleWeather(name){{
            this.color = Color.valueOf(hue);
            this.noiseColor = Color.valueOf(hue);
            drawNoise = true;
            particleRegion = "particle";
            density = 1200f;
            sizeMax = 40f;
            sizeMin = 20f;
            minAlpha = 0.05f;
            maxAlpha = 0.25f;
            opacityMultiplier = 0.4f;
            attrs.set(Attribute.light, -0.1f);
        }};
    }

    private static void loadWeather(){
        tidalRain = new RainWeather("tidal-rain"){{
            attrs.set(Attribute.light, -0.2f);
            attrs.set(Attribute.water, 0.2f);
            status = wet;
            duration = 6f * Time.toMinutes;
            soundVol = 0.25f;
        }};
        coralStorm = new RainWeather("coral-storm"){{
            attrs.set(Attribute.light, -0.25f);
            attrs.set(Attribute.water, 0.4f);
            status = wet;
            duration = 5f * Time.toMinutes;
            soundVol = 0.35f;
        }};
        seaFog = particle("sea-fog", "9fb0c0", 2);
        seaFog.attrs.set(Attribute.light, -0.3f);
        saltMist = particle("salt-mist", "c8d8d8", 2);
        saltMist.status = saltCorrosion;
        abyssalStorm = particle("abyssal-storm", "2a3a5a", 3);
        abyssalStorm.attrs.set(Attribute.water, 0.5f);
        springTide = particle("spring-tide", "4a8ad8", 2);
        springTide.attrs.set(Attribute.water, 0.6f);
        ventPlume = particle("vent-plume-weather", "d8a878", 2);
        ventPlume.attrs.set(Attribute.heat, 0.5f);
        h2sFog = particle("h2s-fog", "d8e0a8", 2);
        h2sFog.status = sulfurPoisoned;
        magneticStorm = particle("magnetic-storm", "b0a8ff", 3);
        aurora = particle("aurora", "8fd8ff", 2);
        aurora.attrs.set(Attribute.light, -0.1f);
        acidRain = new RainWeather("acid-rain"){{
            attrs.set(Attribute.light, -0.2f);
            status = corroded;
            duration = 6f * Time.toMinutes;
            soundVol = 0.3f;
        }};
        sporeCloud = particle("spore-cloud", "7457ce", 3);
        sporeCloud.attrs.set(Attribute.spores, 1f);
        sporeCloud.status = sporeInfected;
        phaseTurbulence = particle("phase-turbulence", "d8c0ff", 3);
        phaseTurbulence.status = phaseInstability;
        quantumPulse = particle("quantum-pulse", "a8c8ff", 3);
        quantumPulse.status = quantumEntangled;
        starnetColdFront = particle("starnet-cold-front", "c8e8ff", 2);
        starnetColdFront.status = chilled;
        starnetRadRain = new RainWeather("starnet-rad-rain"){{
            attrs.set(Attribute.light, -0.2f);
            status = sulfurPoisoned;
            duration = 6f * Time.toMinutes;
            soundVol = 0.3f;
        }};
    }
}
