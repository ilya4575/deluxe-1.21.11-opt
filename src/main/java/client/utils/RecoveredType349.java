package client.utils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;

public final class RecoveredType349 {

    public static final Pattern field9214 = Pattern.compile(RecoveredType349.field9298);

    public static final Pattern field9215 = Pattern.compile(RecoveredType349.field9299);

    private static final String[][] field9216 = new String[][] { { RecoveredType349.TEXT_KARANDASH, RecoveredType349.TEXT_HELPER, RecoveredType349.field9300, RecoveredType349.field9301 }, { RecoveredType349.TEXT_SMDXYXZ, RecoveredType349.TEXT_TESTER, RecoveredType349.field9302, RecoveredType349.field9303 }, { RecoveredType349.field9304, RecoveredType349.TEXT_MODER, RecoveredType349.field9305, RecoveredType349.field9306 } };

    private static final Map<String, RecoveredType349.NestedType634> field9217 = new LinkedHashMap<>();

    private static final HashMap<String, Long> field9218 = new HashMap<>();

    private static final List<RecoveredType349.NestedType634> field9219 = new ArrayList<>();

    private static final RecoveredType53 field9220 = new RecoveredType53();

    private static final RecoveredType53 field9221 = new RecoveredType53();

    private static final RecoveredType53 field9222 = new RecoveredType53();

    private static final RecoveredType53 field9223 = new RecoveredType53();

    private static float field9224;

    private static float field9225;

    private static long field9226;

    private static int field9227;

    private static final IdentityHashMap<PlayerListEntry, RecoveredType349.NestedType635> field9228 = new IdentityHashMap<>();

    private static final HashSet<String> field9229 = new HashSet<>();

    private static Object field9230;

    private static long field9231;

    private static final String TEXT_STAFFS = "Staffs";

    private static final float field9232 = 13.0F;

    private static final float field9233 = 6.0F;

    private static final float field9234 = 14.0F;

    private static final double field9235 = 0.4;

    private static final double field9236 = 0.6;

    private static final double field9237 = 0.6;

    private static final double field9238 = 0.6;

    private static final float field9239 = 0.001F;

    private static final String TEXT_STAFFS_2 = "staffs";

    private static final String TEXT_STAFFS_3 = "staffs";

    private static final String TEXT_STAFFS_4 = "Staffs";

    private static final float field9240 = 15.0F;

    private static final float field9241 = 13.0F;

    private static final long field9242 = 250L;

    private static final double field9243 = 0.001;

    private static final double field9244 = 0.6;

    private static final long field9245 = 5000L;

    private static final String TEXT_STAFF = "Staff";

    private static final String field9246 = "%02d:%02d";

    private static final long field9247 = 60000L;

    private static final long field9248 = 1000L;

    private static final long field9249 = 60L;

    private static final String field9250 = "ι";

    private static final String field9251 = "κ";

    private static final float field9252 = 6.0F;

    private static final float field9253 = 15.0F;

    private static final float field9254 = 6.0F;

    private static final float field9255 = 4.0F;

    private static final float field9256 = 6.0F;

    private static final float field9257 = 3.0F;

    private static final float field9258 = 0.001F;

    private static final float field9259 = 6.0F;

    private static final float field9260 = 11.0F;

    private static final float field9261 = 5.5F;

    private static final float field9262 = 4.0F;

    private static final float field9263 = 4.0F;

    private static final float field9264 = 8.0F;

    private static final float field9265 = 8.0F;

    private static final float field9266 = 3.5F;

    private static final float field9267 = 0.25F;

    private static final float field9268 = 0.125F;

    private static final float field9269 = 0.125F;

    private static final float field9270 = 0.25F;

    private static final float field9271 = 0.25F;

    private static final float field9272 = 4.0F;

    private static final float field9273 = 8.0F;

    private static final float field9274 = 8.0F;

    private static final float field9275 = 3.5F;

    private static final float field9276 = 0.25F;

    private static final float field9277 = 0.625F;

    private static final float field9278 = 0.125F;

    private static final float field9279 = 0.75F;

    private static final float field9280 = 0.25F;

    private static final float field9281 = 4.0F;

    private static final float field9282 = 8.0F;

    private static final float field9283 = 3.0F;

    private static final float field9284 = 6.0F;

    private static final float field9285 = 6.0F;

    private static final float field9286 = 6.0F;

    private static final float field9287 = 11.0F;

    private static final float field9288 = 6.0F;

    private static final float field9289 = 0.25F;

    private static final float field9290 = 5.5F;

    private static final float field9291 = 3.0F;

    private static final float field9292 = 6.0F;

    private static final float field9293 = 3.0F;

    private static final float field9294 = 5.5F;

    private static final float field9295 = 6.0F;

    private static final float field9296 = 6.0F;

    private static final double field9297 = 0.001;

    private static final String field9298 = "^\\w{3,16}$";

    private static final String field9299 = ".*(mod|der|adm|help|wne|мод|хелп|помо|адм|владе|отри|таф|taf|curat|курато|dev|раз|supp|сапп|yt|ютуб).*";

    private static final String TEXT_KARANDASH = "karandash";

    private static final String TEXT_HELPER = "Helper";

    private static final String field9300 = "26:08";

    private static final String field9301 = "ι";

    private static final String TEXT_SMDXYXZ = "smdxyxz";

    private static final String TEXT_TESTER = "Tester";

    private static final String field9302 = "08:56";

    private static final String field9303 = "κ";

    private static final String field9304 = "Кирейко";

    private static final String TEXT_MODER = "Moder";

    private static final String field9305 = "10:34";

    private static final String field9306 = "ι";

    private static float operation3089(RecoveredType349.NestedType634 value0) {
        return RecoveredType267.operation4834(RecoveredType95.SEMI, value0.field9310, field9252);
    }

    private static void operation3091(MinecraftClient client0) {
        field9219.clear();
        long timestamp1 = System.currentTimeMillis();
        if (timestamp1 - field9226 >= field9242) {
            operation3093(client0);
            field9226 = timestamp1;
        }
        boolean flag3 = field9227 > 0;
        if (!flag3 && RecoveredType44.operation1132()) {
            for (String[] text7 : field9216) {
                RecoveredType349.NestedType634 value8 = field9217.computeIfAbsent(text7[0], RecoveredType349.NestedType634::new);
                if (value8.field9313 == null) {
                    value8.field9313 = operation3099(client0, value8.field9307);
                }
                value8.field9308 = text7[1];
                value8.field9309 = null;
                value8.field9310 = text7[2];
                value8.field9311 = text7[3];
                value8.field9312 = true;
                value8.field9479 = true;
            }
        }
        for (RecoveredType349.NestedType634 value11 : field9217.values()) {
            if (value11.field9479 || value11.field9478.operation1174() > field9243) {
                field9219.add(value11);
            }
        }
        field9217.entrySet().removeIf(value0x -> !value0x.getValue().field9479 && value0x.getValue().field9478.operation1174() <= field9297 && value0x.getValue().field9478.operation1175());
        for (RecoveredType349.NestedType634 value12 : field9219) {
            value12.field9478.operation1171();
            value12.field9478.operation1173(value12.field9479 ? 1.0 : 0.0, field9244, RecoveredType189.field12307);
        }
    }

    private static String operation3092(PlayerListEntry list0, String text1, Team value2) {
        if (!RecoveredType225.operation2201(text1) && !field9214.matcher(text1).matches()) {
            return null;
        } else {
            String text3 = value2 == null ? "" : value2.getPrefix().getString().trim();
            String text4 = !text3.isEmpty() ? text3 : (list0.getDisplayName() == null ? "" : list0.getDisplayName().getString().replace(text1, "").trim());
            return RecoveredType225.operation2201(text1) || RecoveredType225.operation2198(text4) || !text4.isEmpty() && field9215.matcher(text4.toLowerCase(Locale.ROOT)).matches() ? text4 : null;
        }
    }

    private RecoveredType349() {
    }

    private static void operation3093(MinecraftClient client0_2) {
        for (RecoveredType349.NestedType634 value2_2 : field9217.values()) {
            value2_2.field9479 = false;
        }
        field9227 = 0;
        if (client0_2.getNetworkHandler() != null && client0_2.world != null) {
            long timestamp15 = System.currentTimeMillis();
            if (client0_2.world != field9230 || timestamp15 - field9231 >= field9245) {
                field9228.clear();
                field9230 = client0_2.world;
                field9231 = timestamp15;
            }
            field9229.clear();
            Collection value3 = client0_2.getNetworkHandler().getPlayerList();
            if (field9228.size() > value3.size() * 2 + 16) {
                field9228.clear();
            }
            for (PlayerListEntry list5 : (Iterable<PlayerListEntry>) (Iterable<?>) (value3)) {
                String text6 = list5.getProfile().name();
                if (text6 != null && !text6.isEmpty()) {
                    Team value7 = client0_2.world.getScoreboard().getScoreHolderTeam(text6);
                    Text value8_2 = value7 == null ? null : value7.getPrefix();
                    Text value9 = list5.getDisplayName();
                    RecoveredType349.NestedType635 value10 = field9228.get(list5);
                    if (value10 == null || value10.team != value7 || value10.prefix != value8_2 || value10.display != value9 || !text6.equals(value10.name)) {
                        value10 = new RecoveredType349.NestedType635(text6, value7, value8_2, value9, operation3092(list5, text6, value7));
                        field9228.put(list5, value10);
                    }
                    String text11 = value10.rankText;
                    if (text11 != null) {
                        field9229.add(text6);
                        long timestamp12 = field9218.computeIfAbsent(text6, value0x_2 -> System.currentTimeMillis());
                        RecoveredType349.NestedType634 value14 = field9217.computeIfAbsent(text6, RecoveredType349.NestedType634::new);
                        value14.field9308 = text11.isEmpty() ? TEXT_STAFF : text11;
                        value14.field9309 = value7 != null && !value7.getPrefix().getString().trim().isEmpty() ? value7.getPrefix() : null;
                        value14.field9310 = String.format(field9246, (System.currentTimeMillis() - timestamp12) / field9247, (System.currentTimeMillis() - timestamp12) / field9248 % field9249);
                        value14.field9311 = list5.getGameMode() == GameMode.SPECTATOR ? field9250 : field9251;
                        value14.field9312 = false;
                        value14.field9479 = true;
                        value14.field9313 = operation3099(client0_2, text6);
                        field9227++;
                    }
                }
            }
            field9218.keySet().retainAll(field9229);
        } else {
            field9218.clear();
        }
    }

    static {
        field9221.operation1166(1.0);
    }

    private static float operation3094(RecoveredType349.NestedType634 value0_2) {
        return value0_2.field9308.isEmpty() ? 0.0F : RecoveredType267.operation4834(RecoveredType95.SEMI, value0_2.field9308, field9256) + field9257;
    }

    private static void operation3096(MinecraftClient client0_3, float floatValue1, float floatValue2, float floatValue3, RecoveredType349.NestedType634 value4) {
        float floatValue5 = value4.field9478.operation1174() * floatValue3;
        if (!(floatValue5 <= field9258)) {
            float floatValue6 = RecoveredType243.operation2439(floatValue5);
            float floatValue7 = operation3089(value4);
            float floatValue8 = RecoveredType243.operation2432(field9259, floatValue7);
            float floatValue9 = operation3098(value4);
            float floatValue10 = floatValue1 - floatValue6;
            float floatValue11 = floatValue1 + field9223.operation1174() + 2.0F - floatValue6;
            floatValue9 = Math.max(floatValue9, field9222.operation1174() - field9223.operation1174() - 2.0F);
            float floatValue12 = RecoveredType243.operation2440(floatValue2);
            RecoveredType243.operation2436(floatValue11, floatValue2, floatValue9, field9260, floatValue5);
            String text13 = value4.field9313 != null ? value4.field9313 : operation3099(client0_3, value4.field9307);
            float floatValue14 = floatValue2 + field9261 - field9262;
            int intValue15 = RecoveredType293.operation4922(-1, floatValue5);
            RecoveredType94.operation3375(text13, floatValue11 + field9263, floatValue14, field9264, field9265, field9266, field9267, field9268, field9269, field9270, field9271, intValue15);
            RecoveredType94.operation3375(text13, floatValue11 + field9272, floatValue14, field9273, field9274, field9275, field9276, field9277, field9278, field9279, field9280, intValue15);
            float floatValue16 = floatValue11 + field9281 + field9282 + field9283;
            if (value4.field9309 != null) {
                RecoveredType267.operation4837(RecoveredType95.SEMI, value4.field9309, floatValue16, floatValue12, field9284, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue5));
            } else if (!value4.field9308.isEmpty()) {
                RecoveredType267.operation4839(RecoveredType95.SEMI, value4.field9308, floatValue16, floatValue12, field9285, RecoveredType293.operation4922(RecoveredType243.operation2429(1.0F), floatValue5));
            }
            RecoveredType267.operation4839(RecoveredType95.SEMI, value4.field9307, floatValue16 + operation3094(value4), floatValue12, field9286, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue5));
            RecoveredType243.operation2436(floatValue10, floatValue2, floatValue8, field9287, floatValue5);
            float floatValue17 = floatValue10 + 2.0F + field9288 + 1.0F;
            float floatValue18 = floatValue17 + field9289;
            RecoveredType243.operation2435(floatValue17, floatValue2 + field9290, floatValue5, field9291);
            RecoveredType7.operation609(value4.field9311, floatValue10 + (floatValue18 - floatValue10 - field9292) / 2.0F + field9293, floatValue2 + field9294, field9295, RecoveredType293.operation4922(RecoveredType243.operation2429(1.0F), floatValue5));
            RecoveredType267.operation4839(RecoveredType95.SEMI, value4.field9310, floatValue18 + (floatValue10 + floatValue8 - floatValue18 - floatValue7) / 2.0F, floatValue12, field9296, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue5));
        }
    }

    public static float operation3097(float floatValue0, float floatValue1_2) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        operation3091(client2);
        float floatValue3_2 = RecoveredType243.operation2430(TEXT_STAFFS);
        float floatValue4 = 0.0F;
        float floatValue5_2 = 0.0F;
        float floatValue6_2 = field9232;
        for (RecoveredType349.NestedType634 value8_3 : field9219) {
            floatValue4 = Math.max(floatValue4, RecoveredType243.operation2432(field9233, operation3089(value8_3)));
            floatValue5_2 = Math.max(floatValue5_2, operation3098(value8_3));
            floatValue6_2 += field9234 * value8_3.field9478.operation1174();
        }
        float floatValue17_2 = floatValue4 + (floatValue4 > 0.0F && floatValue5_2 > 0.0F ? 2.0F : 0.0F) + floatValue5_2;
        float floatValue18_2 = Math.max(floatValue3_2, Math.max(floatValue17_2, 1.0F));
        boolean flag9 = !field9219.isEmpty() || RecoveredType44.operation1132();
        field9220.operation1171();
        field9220.operation1173(flag9 ? 1.0 : 0.0, field9235, RecoveredType189.field12307);
        field9221.operation1171();
        if (!field9219.isEmpty()) {
            field9221.operation1173(Math.max(floatValue18_2, 1.0F), field9236, RecoveredType189.field12307);
        }
        field9222.operation1171();
        if (!field9219.isEmpty()) {
            field9222.operation1173(Math.max(floatValue18_2, 1.0F), field9237, RecoveredType189.field12307);
        }
        field9223.operation1171();
        if (!field9219.isEmpty()) {
            field9223.operation1173(Math.max(floatValue4, 0.0F), field9238, RecoveredType189.field12307);
        }
        field9224 = field9221.operation1174();
        field9225 = Math.max(floatValue6_2, 1.0F);
        float floatValue10_2 = field9220.operation1174();
        if (floatValue10_2 <= field9239) {
            return 0.0F;
        } else {
            float[] floatValue11_2 = RecoveredType57.operation1303(TEXT_STAFFS_2, floatValue0 - field9224, floatValue1_2);
            float floatValue12_2 = floatValue11_2[0];
            float floatValue13 = floatValue11_2[1];
            RecoveredType57.operation1281(TEXT_STAFFS_3, floatValue12_2, floatValue13, field9224, field9225);
            RecoveredType44.operation1128(floatValue12_2 + field9224 / 2.0F, floatValue13 + field9225 / 2.0F, floatValue10_2);
            RecoveredType243.operation2438(floatValue12_2, floatValue13, Math.max(field9222.operation1174(), 1.0F), floatValue10_2, RecoveredType286.STAFF, TEXT_STAFFS_4);
            float floatValue14_2 = floatValue13 + field9240;
            for (RecoveredType349.NestedType634 value16 : field9219) {
                operation3096(client2, floatValue12_2, floatValue14_2, floatValue10_2, value16);
                floatValue14_2 += field9241 * value16.field9478.operation1174();
            }
            RecoveredType44.operation1134();
            return field9225 * floatValue10_2;
        }
    }

    private static float operation3098(RecoveredType349.NestedType634 value0_3) {
        return field9253 + operation3094(value0_3) + RecoveredType267.operation4834(RecoveredType95.SEMI, value0_3.field9307, field9254) + field9255;
    }

    private static String operation3099(MinecraftClient client0_4, String text1_2) {
        if (client0_4.getNetworkHandler() != null) {
            PlayerListEntry list2 = client0_4.getNetworkHandler().getPlayerListEntry(text1_2);
            if (list2 != null) {
                return list2.getSkinTextures().body().texturePath().toString();
            }
        }
        UUID value3_2 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + text1_2).getBytes(StandardCharsets.UTF_8));
        return DefaultSkinHelper.getSkinTextures(value3_2).body().texturePath().toString();
    }

    private static final class NestedType634 extends RecoveredType347 {

        final String field9307;

        String field9308 = "";

        Text field9309;

        String field9310 = "";

        String field9311;

        boolean field9312;

        String field9313;

        private static final String field9314 = "κ";

        NestedType634(String text1_3) {
            this.field9311 = field9314;
            this.field9307 = text1_3;
        }
    }

    private record NestedType635(String name, Object team, Object prefix, Object display, String rankText) {
    }
}
