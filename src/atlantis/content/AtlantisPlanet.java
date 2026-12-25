package atlantis.content;

import arc.graphics.Color;
import arc.graphics.g2d.TextureRegion;
import arc.math.Rand;
import atlantis.AtlantisMod;
import atlantis.world.AtlantisPlanetGenerator;
import atlantis.world.AtlantisStationBlocks;
import mindustry.Vars;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.content.TechTree;
import mindustry.game.Waves;
import mindustry.game.Team;
import mindustry.graphics.g3d.HexMesh;
import mindustry.game.Schematic;
import mindustry.game.Schematic.Stile;
import mindustry.maps.Map;
import mindustry.maps.generators.FileMapGenerator;
import mindustry.type.Planet;
import arc.struct.Seq;
import arc.struct.StringMap;
import mindustry.type.Sector;
import mindustry.type.SectorPreset;
import mindustry.world.Tiles;
import mindustry.world.WorldParams;
import mindustry.world.meta.Env;

import static mindustry.content.TechTree.node;
import static mindustry.content.TechTree.nodeRoot;

/**
 * 亚特兰蒂斯 · 星球、区块与科技树。
 */
public final class AtlantisPlanet{

    public static Planet atlantisPlanet;
    public static SectorPreset tidalShallows;

    private AtlantisPlanet(){
    }

    public static void load(){
        atlantisPlanet = new Planet("ocean", Planets.sun, 1f, 2);
        atlantisPlanet.generator = new AtlantisPlanetGenerator();
        //初始着陆用潮汐核心（而不是原版核心）
        ((AtlantisPlanetGenerator)atlantisPlanet.generator).defaultLoadout = new Schematic(
            Seq.with(new Stile(AtlantisBlocks.tideCore, 0, 0, null, (byte)0)),
            new StringMap(), AtlantisBlocks.tideCore.size, AtlantisBlocks.tideCore.size
        );
        atlantisPlanet.meshLoader = () -> new HexMesh(atlantisPlanet, 6);
        atlantisPlanet.autoAssignPlanet = true;
        atlantisPlanet.alwaysUnlocked = true;
        atlantisPlanet.accessible = true;
        atlantisPlanet.allowLaunchLoadout = true;
        atlantisPlanet.allowLaunchSchematics = false;
        atlantisPlanet.allowSelfSectorLaunch = true;
        atlantisPlanet.allowLaunchToNumbered = true;
        atlantisPlanet.allowWaves = true;
        atlantisPlanet.allowSectorInvasion = false;
        atlantisPlanet.defaultCore = AtlantisBlocks.tideCore;
        atlantisPlanet.defaultEnv = Env.terrestrial | Env.groundWater | Env.oxygen;
        atlantisPlanet.ruleSetter = r -> {
            r.waveTeam = Team.crux;
            r.hideSpawns = true;
            r.placeRangeCheck = false;
            r.coreDestroyClear = true;
        };
        atlantisPlanet.iconColor = Color.valueOf("4fa3c7");
        atlantisPlanet.atmosphereColor = Color.valueOf("4fa3c7");
        atlantisPlanet.atmosphereRadIn = 0.02f;
        atlantisPlanet.atmosphereRadOut = 0.3f;
        atlantisPlanet.landCloudColor = Color.valueOf("e0f0f0").a(0.5f);
        atlantisPlanet.enemyFactoryActivationDelay = 60f * 60f * 2f;
        atlantisPlanet.launchCapacityMultiplier = 0.5f;
        atlantisPlanet.sectorSeed = 2;

        //===== 起始区块：潮汐浅滩 =====
        tidalShallows = new SectorPreset("tidal-shallows", Vars.mods.getMod(AtlantisMod.class));
        tidalShallows.alwaysUnlocked = true;
        tidalShallows.requireUnlock = false;
        tidalShallows.difficulty = 3f;
        tidalShallows.captureWave = 15;
        tidalShallows.showSectorLandInfo = true;
        //用一个尺寸与生成器一致的占位地图，这样区块信息校验（宽高）才能通过
        Map placeholder = new Map(Vars.tree.get("atlantis/tidal-shallows.msav"), AtlantisPlanetGenerator.SIZE, AtlantisPlanetGenerator.SIZE, new StringMap(), true, 0);
        tidalShallows.generator = new FileMapGenerator(placeholder, tidalShallows){
            @Override
            public void generate(Tiles tiles, WorldParams params){
                Sector sec = Vars.state.rules.sector;
                if(sec != null && atlantisPlanet.generator instanceof AtlantisPlanetGenerator g){
                    g.generate(tiles, sec, params);
                }
            }
        };
        tidalShallows.rules = r -> {
            r.winWave = tidalShallows.captureWave;
            r.waves = true;
            r.spawns = Waves.generate(0.35f, new Rand(2), false, false, true);
        };

        //找离正前方最近的区块作为起始点
        int center = 0;
        float best = Float.MAX_VALUE;
        for(int i = 0; i < atlantisPlanet.sectors.size; i++){
            Sector s = atlantisPlanet.sectors.get(i);
            float d = s.tile.v.dst(0f, 1f, 0f);
            if(d < best){
                best = d;
                center = i;
            }
        }
        //万一 bundle 没加载到，给个兜底描述，避免区块被判定为隐藏
        if(tidalShallows.description == null) tidalShallows.description = tidalShallows.localizedName;

        tidalShallows.initialize(atlantisPlanet, center, true);
        atlantisPlanet.startSector = center;

        //===== 星球间发射 =====
        if(!Planets.serpulo.launchCandidates.contains(atlantisPlanet, true)){
            Planets.serpulo.launchCandidates.add(atlantisPlanet);
        }
        if(!atlantisPlanet.launchCandidates.contains(Planets.serpulo, true)){
            atlantisPlanet.launchCandidates.add(Planets.serpulo);
        }

        //===== 科技树 =====
        TechTree.TechNode root = nodeRoot("atlantis", AtlantisBlocks.tideCore, true, () -> {
            node(tidalShallows, () -> {
                node(AtlantisStationBlocks.tidalStationLauncher, () -> {
                    node(AtlantisStationBlocks.tidalStationDelivery);
                    node(AtlantisStationBlocks.tidalStationReceiver);
                });
            });
        });
        root.each(n -> n.planet = atlantisPlanet);
        root.planet = atlantisPlanet;
        atlantisPlanet.techTree = root;

        //亚特兰蒂斯侧的空间站方块只在亚特兰蒂斯出现
        atlantisPlanet.techTree.addPlanet(atlantisPlanet);
        AtlantisStationBlocks.tidalStationLauncher.shownPlanets.add(atlantisPlanet);
        AtlantisStationBlocks.tidalStationDelivery.shownPlanets.add(atlantisPlanet);
        AtlantisStationBlocks.tidalStationReceiver.shownPlanets.add(atlantisPlanet);
    }
}
