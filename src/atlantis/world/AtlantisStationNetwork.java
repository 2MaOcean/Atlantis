package atlantis.world;

import arc.*;
import arc.struct.*;
import arc.util.*;
import arc.util.io.*;
import arc.util.serialization.*;
import mindustry.Vars;
import mindustry.gen.*;
import mindustry.world.modules.*;
import mindustry.type.*;
import mindustry.world.blocks.payloads.*;

import java.io.*;

import static mindustry.Vars.*;

/**
 * 亚特兰蒂斯 · 跨星球空间站物流网络。
 *
 * 发射器把载荷/物品/流体写入本网络，另一个星球的接收器按目的地取出。
 * 网络是全局的（保存在 Core.settings 里，跨存档、跨星球），按目的地 planet.name 区分。
 * 只做物流，不做交易。
 */
public final class AtlantisStationNetwork{

    private static final String KEY = "atlantis-station-net";

    /** 目的地：赛普罗星 / 亚特兰蒂斯星。 */
    public static final String SERPULO = "serpulo";
    public static final String ATLANTIS = "atlantis-ocean";

    /** 空间站区块（sector）名字，供界面/提示使用。 */
    public static final String STATION_SECTOR = "space-station";

    /** 存档结构，UBJson 可直接序列化。 */
    public static class Data{
        public Seq<String> payloads = new Seq<>();
        public Seq<String> items = new Seq<>();
        public Seq<String> liquids = new Seq<>();
    }

    private static Data data;

    private AtlantisStationNetwork(){
    }

    private static Data data(){
        if(data == null){
            try{
                data = Core.settings.getJson(KEY, Data.class, Data::new);
            }catch(Throwable t){
                data = null;
            }
            if(data == null){
                data = new Data();
            }
            if(data.payloads == null) data.payloads = new Seq<>();
            if(data.items == null) data.items = new Seq<>();
            if(data.liquids == null) data.liquids = new Seq<>();
        }
        return data;
    }

    private static void save(){
        try{
            Core.settings.putJson(KEY, data());
        }catch(Throwable ignored){
        }
    }

    /** 玩家当前所在星球名（用于默认目的地）。 */
    public static String currentPlanet(){
        Planet planet = state.getPlanet();
        if(planet != null) return planet.name;
        if(state.rules.sector != null) return state.rules.sector.planet.name;
        return SERPULO;
    }

    /** 当前位置的对面星球：赛普罗 <-> 亚特兰蒂斯。 */
    public static String otherPlanet(){
        String now = currentPlanet();
        return now.equals(ATLANTIS) ? SERPULO : ATLANTIS;
    }

    // ===== 载荷 =====

    public static boolean sendPayload(String dest, Payload payload){
        if(payload == null) return false;
        try{
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(out);
            Writes w = new Writes(dos);
            Payload.write(payload, w);
            dos.flush();
            String encoded = new String(Base64Coder.encode(out.toByteArray()));
            data().payloads.add(dest + ":" + encoded);
            save();
            return true;
        }catch(Throwable t){
            Log.err("[亚特兰蒂斯] 空间站载荷编码失败", t);
            return false;
        }
    }

    /** 取出一个发往 dest 的载荷，没有则返回 null。 */
    public static Payload takePayload(String dest){
        Seq<String> list = data().payloads;
        for(int i = 0; i < list.size; i++){
            String entry = list.get(i);
            if(!entry.startsWith(dest + ":")) continue;
            list.remove(i);
            save();
            try{
                byte[] bytes = Base64Coder.decode(entry.substring(dest.length() + 1));
                Reads read = new Reads(new DataInputStream(new java.io.ByteArrayInputStream(bytes)));
                return Payload.read(read);
            }catch(Throwable t){
                Log.err("[亚特兰蒂斯] 空间站载荷解码失败", t);
                return null;
            }
        }
        return null;
    }

    public static boolean hasPayload(String dest){
        return data().payloads.contains(s -> s.startsWith(dest + ":"));
    }

    // ===== 物品 =====

    /** 发送一批物品（会从 module 里扣除）。 */
    public static int sendItems(String dest, ItemModule module, int amount){
        if(module == null || amount <= 0) return 0;
        int sent = 0;
        for(Item item : Vars.content.items()){
            if(sent >= amount) break;
            int have = module.get(item);
            if(have <= 0) continue;
            int take = Math.min(have, amount - sent);
            module.remove(item, take);
            data().items.add(dest + ":" + item.name + ":" + take);
            sent += take;
        }
        if(sent > 0) save();
        return sent;
    }

    public static int sendItem(String dest, Item item, int amount){
        if(item == null || amount <= 0) return 0;
        data().items.add(dest + ":" + item.name + ":" + amount);
        save();
        return amount;
    }

    /** 取出一个发往 dest 的物品条目：[item, amount]。没有则返回 null。 */
    public static @Nullable ItemStack takeItemStack(String dest){
        Seq<String> list = data().items;
        for(int i = 0; i < list.size; i++){
            String entry = list.get(i);
            if(!entry.startsWith(dest + ":")) continue;
            list.remove(i);
            save();
            String[] parts = entry.split(":");
            if(parts.length < 3) continue;
            Item item = Vars.content.item(parts[1]);
            if(item == null) continue;
            return new ItemStack(item, Integer.parseInt(parts[2]));
        }
        return null;
    }

    public static boolean hasItems(String dest){
        return data().items.contains(s -> s.startsWith(dest + ":"));
    }

    // ===== 流体 =====

    public static float sendLiquid(String dest, Liquid liquid, float amount){
        if(liquid == null || amount <= 0f) return 0f;
        data().liquids.add(dest + ":" + liquid.name + ":" + amount);
        save();
        return amount;
    }

    /** 取出一个发往 dest 的流体条目：[liquid, amount]。 */
    public static @Nullable LiquidStack takeLiquidStack(String dest){
        Seq<String> list = data().liquids;
        for(int i = 0; i < list.size; i++){
            String entry = list.get(i);
            if(!entry.startsWith(dest + ":")) continue;
            list.remove(i);
            save();
            String[] parts = entry.split(":");
            if(parts.length < 3) continue;
            Liquid liquid = Vars.content.liquid(parts[1]);
            if(liquid == null) continue;
            return new LiquidStack(liquid, Float.parseFloat(parts[2]));
        }
        return null;
    }

    public static boolean hasLiquids(String dest){
        return data().liquids.contains(s -> s.startsWith(dest + ":"));
    }

    /** 目的地是否为亚特兰蒂斯星。 */
    public static boolean isAtlantisDest(String dest){
        return ATLANTIS.equals(dest);
    }
}
