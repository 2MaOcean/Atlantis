package atlantis.world;

import arc.graphics.Color;
import mindustry.game.Team;

/**
 * 亚特兰蒂斯阵营队伍。
 *
 * Mindustry 的 Team 是固定 256 个槽位（0-6 原版、7-255 占位），无法新增，
 * 因此这里占用高编号槽位，重新命名并着色。
 * 255 被原版用于国际/占领标记（coreCapture 时的 derelict 标记），故避开。
 */
public final class AtlantisTeams{

    /** 玩家阵营：原住民（浅蓝）。 */
    public static final int NATIVE_ID = 252;
    /** 反叛军（深蓝，敌方）。 */
    public static final int REBEL_ID = 253;
    /** 孢子（紫色，主要敌人之一）。 */
    public static final int SPORE_ID = 254;

    public static final Team nativeTeam = Team.get(NATIVE_ID);
    public static final Team rebelTeam = Team.get(REBEL_ID);
    public static final Team sporeTeam = Team.get(SPORE_ID);

    private AtlantisTeams(){}

    /** 在模组构造阶段调用，完成队伍改名与着色。 */
    public static void load(){
        configure(nativeTeam, "atlantis-native", Color.valueOf("7fd8ff"));
        configure(rebelTeam, "atlantis-rebel", Color.valueOf("2448b8"));
        configure(sporeTeam, "atlantis-spore", Color.valueOf("a35bd6"));
    }

    private static void configure(Team team, String name, Color color){
        // 若是其它模组已经占用的槽位（名字不再是 team#占位名），保留并告警
        if(team.name != null && !team.name.startsWith("team#")){
            arc.util.Log.warn("[亚特兰蒂斯] 队伍槽位 @ 已被 '@' 占用，跳过。", team.id, team.name);
            return;
        }
        team.name = name;
        team.emoji = "";
        team.setPalette(color);
    }
}
