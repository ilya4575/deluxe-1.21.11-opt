package client.utils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;

public final class RecoveredType57 {

    private static final Map<String, float[]> field3085 = new HashMap<>();

    private static final Map<String, float[]> field3086 = new HashMap<>();

    private static final Map<String, RecoveredType57.NestedType479> field3087 = new LinkedHashMap<>();

    private static final Map<String, float[]> field3088 = new HashMap<>();

    private static final Map<String, float[]> field3089 = new HashMap<>();

    private static final Map<String, Long> field3090 = new HashMap<>();

    private static final Map<String, Float> field3091 = new HashMap<>();

    private static final Map<String, float[]> field3092 = new HashMap<>();

    private static final RecoveredType220 field3093 = new RecoveredType220(RecoveredType57.field3201).operation4386(0.0);

    private static final RecoveredType220 field3094 = new RecoveredType220(RecoveredType57.field3202).operation4386(0.0);

    private static final Map<String, RecoveredType220> field3095 = new HashMap<>();

    private static final Map<String, RecoveredType220> field3096 = new HashMap<>();

    private static final RecoveredType220 field3097 = new RecoveredType220(RecoveredType57.field3203).operation4386(0.0);

    private static float[] field3098;

    private static float[] field3099;

    private static String field3100;

    private static final List<String> field3101 = new ArrayList<>(List.of(RecoveredType57.TEXT_WATERMARK, RecoveredType57.TEXT_KEYBINDS, RecoveredType57.TEXT_SERVERBINDS, RecoveredType57.TEXT_POTIONS, RecoveredType57.TEXT_COOLDOWNS, RecoveredType57.TEXT_STAFFS, RecoveredType57.TEXT_TARGET, RecoveredType57.TEXT_INVENTORY, RecoveredType57.TEXT_TARGET_2, RecoveredType57.TEXT_ARROWS));

    private static String field3102;

    private static String field3103;

    private static float field3104;

    private static float field3105;

    private static float field3106;

    private static float field3107;

    private static float field3108;

    private static float field3109;

    private static float field3110;

    private static float field3111;

    private static float field3112;

    private static boolean field3113;

    private static Path field3114;

    private static final float field3115 = 8.0F;

    private static final float field3116 = 8.0F;

    private static final float field3117 = 5.0F;

    private static final float field3118 = 5.0F;

    private static final float field3119 = 5.0F;

    private static final float field3120 = 5.0F;

    private static final float field3121 = 5.0F;

    private static final float field3122 = 5.0F;

    private static final float field3123 = 4.0F;

    private static final float field3124 = 5.0F;

    private static final float field3125 = 5.0F;

    private static final float field3126 = 5.0F;

    private static final int field3127 = Integer.MAX_VALUE;

    private static final float field3128 = 0.5F;

    private static final float field3129 = 0.25F;

    private static final float field3130 = 0.25F;

    private static final float field3131 = 0.5F;

    private static final float field3132 = 0.25F;

    private static final float field3133 = 9.0F;

    private static final float field3134 = 3.0F;

    private static final float field3135 = 4.0F;

    private static final float field3136 = 4.0F;

    private static final float field3137 = 0.01F;

    private static final float field3138 = 0.25F;

    private static final float field3139 = 0.5F;

    private static final float field3140 = 0.14F;

    private static final float field3141 = 0.25F;

    private static final float field3142 = 0.5F;

    private static final float field3143 = 0.14F;

    private static final float field3144 = 0.02F;

    private static final float field3145 = 50.0F;

    private static final float field3146 = 1.5F;

    private static final float field3147 = 1.5F;

    private static final float field3148 = 3.0F;

    private static final float field3149 = 3.0F;

    private static final float field3150 = 9.5F;

    private static final float field3151 = 0.5F;

    private static final float field3152 = 90.0F;

    private static final float field3153 = 360.0F;

    private static final float field3154 = 90.0F;

    private static final float field3155 = 0.3F;

    private static final float field3156 = 4.0F;

    private static final float field3157 = 4.0F;

    private static final float field3158 = 4.0F;

    private static final float field3159 = 4.0F;

    private static final float field3160 = 0.01F;

    private static final float field3161 = 0.9F;

    private static final float field3162 = 0.45F;

    private static final float field3163 = 1.5F;

    private static final float field3164 = 1.5F;

    private static final float field3165 = 2.6F;

    private static final float field3166 = 2.2F;

    private static final float field3167 = 2.6F;

    private static final float field3168 = 2.2F;

    private static final float field3169 = 1.1F;

    private static final float field3170 = 1.1F;

    private static final float field3171 = 0.55F;

    private static final float field3172 = 0.01F;

    private static final float field3173 = 100.0F;

    private static final float field3174 = 5.0F;

    private static final float field3175 = 5.0F;

    private static final float field3176 = 10.0F;

    private static final float field3177 = 3.0F;

    private static final float field3178 = 5.0F;

    private static final float field3179 = 0.8F;

    private static final float field3180 = 0.01F;

    private static final String field3181 = "Зажмите LCTRL для перемещения по сетке";

    private static final String field3182 = "Зажмите LCTRL для перемещения по сетке";

    private static final float field3183 = 5.0F;

    private static final float field3184 = 4.0F;

    private static final float field3185 = 3.0F;

    private static final float field3186 = 5.0F;

    private static final float field3187 = 0.7F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DRAGGABLES_JSON = "draggables.json";

    private static final String field3188 = "x";

    private static final String field3189 = "y";

    private static final String field3190 = "x";

    private static final String field3191 = "y";

    private static final String TEXT_SCALE = "scale";

    private static final String TEXT_AUTO = "auto";

    private static final String TEXT_HIDEF1 = "hideF1";

    private static final String TEXT_PIN = "pin";

    private static final String TEXT_SCALE_2 = "scale";

    private static final String TEXT_SCALE_3 = "scale";

    private static final String TEXT_AUTO_2 = "auto";

    private static final String TEXT_AUTO_3 = "auto";

    private static final String TEXT_HIDEF1_2 = "hideF1";

    private static final String TEXT_HIDEF1_3 = "hideF1";

    private static final String TEXT_PIN_2 = "pin";

    private static final String TEXT_PIN_3 = "pin";

    private static final String field3192 = "x";

    private static final String field3193 = "y";

    private static final String TEXT_SCALE_4 = "scale";

    private static final String TEXT_AUTO_4 = "auto";

    private static final float field3194 = 0.5F;

    private static final String TEXT_HIDEF1_4 = "hideF1";

    private static final float field3195 = 0.5F;

    private static final String TEXT_PIN_4 = "pin";

    private static final float field3196 = 0.5F;

    private static final float field3197 = 0.9F;

    private static final long field3198 = 160L;

    private static final long field3199 = 140L;

    private static final float field3200 = 0.9F;

    private static final long field3201 = 160L;

    private static final long field3202 = 160L;

    private static final long field3203 = 160L;

    private static final String TEXT_WATERMARK = "watermark";

    private static final String TEXT_KEYBINDS = "keybinds";

    private static final String TEXT_SERVERBINDS = "serverbinds";

    private static final String TEXT_POTIONS = "potions";

    private static final String TEXT_COOLDOWNS = "cooldowns";

    private static final String TEXT_STAFFS = "staffs";

    private static final String TEXT_TARGET = "target";

    private static final String TEXT_INVENTORY = "inventory";

    private static final String TEXT_TARGET_2 = "Target";

    private static final String TEXT_ARROWS = "arrows";

    public static void operation1266() {
        operation1274();
    }

    public static boolean operation1267() {
        return MinecraftClient.getInstance().getWindow() != null && InputUtil.isKeyPressed(MinecraftClient.getInstance().getWindow(), 341);
    }

    public static List<String> getField3101() {
        return field3101;
    }

    static void operation1269(float floatValue0, float floatValue1, boolean flag2) {
        if (flag2) {
            field3093.operation4384(operation1267() && field3102 != null ? 1.0 : 0.0);
            float floatValue3_5 = (float) field3093.operation4387();
            if (floatValue3_5 > field3137 && field3111 > 0.0F && field3112 > 0.0F) {
                RecoveredType94.operation3371(field3111 / 2.0F - field3138, field3112 / 2.0F * (1.0F - floatValue3_5), field3139, field3112 * floatValue3_5, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field3140 * floatValue3_5));
                RecoveredType94.operation3371(field3111 / 2.0F * (1.0F - floatValue3_5), field3112 / 2.0F - field3141, field3111 * floatValue3_5, field3142, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field3143 * floatValue3_5));
            }
            long timestamp4 = System.currentTimeMillis();
            for (Entry entry7 : field3087.entrySet()) {
                RecoveredType57.NestedType479 value8 = (RecoveredType57.NestedType479) entry7.getValue();
                boolean flag9 = ((String) entry7.getKey()).equals(field3102) || floatValue0 >= value8.field3204 && floatValue0 <= value8.field3204 + value8.field3206 && floatValue1 >= value8.field3205 && floatValue1 <= value8.field3205 + value8.field3207;
                if (!flag9) {
                    field3090.remove(entry7.getKey());
                } else {
                    float floatValue10 = Math.min(1.0F, Math.max(field3144, (float) (timestamp4 - field3090.computeIfAbsent((String) entry7.getKey(), value2x -> timestamp4)) / field3145));
                    RecoveredType94.operation3362(value8.field3204 - field3146, value8.field3205 - field3147, value8.field3206 + field3148, value8.field3207 + field3149, field3150, field3151, 0, RecoveredType180.operation2006(field3152 - floatValue10 * field3153, field3154, RecoveredType293.operation4922(RecoveredType293.field16518, field3155)));
                }
            }
            String text17 = operation1282(floatValue0, floatValue1);
            for (Entry entry20 : field3087.entrySet()) {
                RecoveredType57.NestedType479 value23 = (RecoveredType57.NestedType479) entry20.getValue();
                RecoveredType220 value25 = field3096.computeIfAbsent((String) entry20.getKey(), value0x -> new RecoveredType220(field3198).operation4386(0.0));
                value25.operation4384(!((String) entry20.getKey()).equals(field3103) && (!(floatValue0 >= value23.field3204 - field3156) || !(floatValue0 <= value23.field3204 + value23.field3206 + field3157) || !(floatValue1 >= value23.field3205 - field3158) || !(floatValue1 <= value23.field3205 + value23.field3207 + field3159)) ? 0.0 : 1.0);
                float floatValue11 = (float) value25.operation4387();
                if (!(floatValue11 < field3160)) {
                    float floatValue12 = floatValue11 * (!((String) entry20.getKey()).equals(field3103) && !((String) entry20.getKey()).equals(text17) ? field3162 : field3161);
                    float floatValue13 = value23.field3204 + value23.field3206 + field3163;
                    float floatValue14 = value23.field3205 + value23.field3207 + field3164;
                    for (int index15 = 0; index15 < 3; index15++) {
                        for (int index16 = 0; index16 < 3; index16++) {
                            if (index15 + index16 >= 2) {
                                RecoveredType94.operation3371(floatValue13 - field3165 - (2 - index15) * field3166, floatValue14 - field3167 - (2 - index16) * field3168, field3169, field3170, field3171, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue12));
                            }
                        }
                    }
                }
            }
            field3097.operation4384(field3103 != null && field3087.containsKey(field3103) ? 1.0 : 0.0);
            if (field3103 != null && field3087.containsKey(field3103)) {
                field3099 = operation1293(field3103);
                field3100 = field3103;
            }
            float floatValue19 = (float) field3097.operation4387();
            if (floatValue19 > field3172 && field3099 != null) {
                String text21 = Math.round(operation1288(field3100) * field3173) + "%";
                float floatValue24 = RecoveredType267.operation4834(RecoveredType95.SEMI, text21, field3174);
                float floatValue26 = field3099[0] + field3099[2] + field3175;
                if (floatValue26 + floatValue24 > field3111 - 2.0F) {
                    floatValue26 = field3099[0] + field3099[2] - field3176 - floatValue24;
                }
                RecoveredType267.operation4839(RecoveredType95.SEMI, text21, floatValue26, field3099[1] + field3099[3] + field3177 + (1.0F - floatValue19) * 2.0F, field3178, RecoveredType293.operation4922(RecoveredType293.field16518, field3179 * floatValue19));
            }
            field3094.operation4384(field3102 != null && field3087.containsKey(field3102) ? 1.0 : 0.0);
            if (field3102 != null && field3087.containsKey(field3102)) {
                field3098 = operation1293(field3102);
            }
            float floatValue22 = (float) field3094.operation4387();
            if (floatValue22 > field3180 && field3098 != null) {
                RecoveredType267.operation4839(RecoveredType95.SEMI, field3181, field3098[0] + field3098[2] / 2.0F - RecoveredType267.operation4834(RecoveredType95.SEMI, field3182, field3183) / 2.0F, field3098[1] + field3098[3] + field3184 + (1.0F - floatValue22) * field3185, field3186, RecoveredType293.operation4922(RecoveredType293.field16518, field3187 * floatValue22));
            }
        }
    }

    public static boolean operation1270(String text0) {
        operation1297();
        return field3085.containsKey(text0);
    }

    public static void operation1272(String text0_2, float floatValue1_2) {
        operation1285(text0_2)[0] = Math.max(field3130, Math.min(2.0F, floatValue1_2));
    }

    static void operation1273(float floatValue0_2, float floatValue1_3, boolean flag2_2, float floatValue3, float floatValue4) {
        field3111 = floatValue3;
        field3112 = floatValue4;
        if (!flag2_2) {
            if (field3102 != null) {
                operation1274();
                field3102 = null;
            }
            if (field3103 != null) {
                operation1274();
                field3103 = null;
            }
            field3090.clear();
        } else {
            if (field3103 != null) {
                operation1272(field3103, field3108 + ((floatValue0_2 - field3106) / field3109 + (floatValue1_3 - field3107) / field3110) / 2.0F);
            }
            if (field3102 != null) {
                float[] floatValue5_2 = field3088.get(field3102);
                float floatValue6_2 = floatValue5_2 != null ? floatValue5_2[2] : 0.0F;
                float floatValue7 = floatValue5_2 != null ? floatValue5_2[3] : 0.0F;
                float floatValue8 = floatValue0_2 - field3104;
                float floatValue9 = floatValue1_3 - field3105;
                if (operation1267() && floatValue5_2 != null) {
                    if (Math.abs(floatValue8 - floatValue6_2 + floatValue5_2[0] / 2.0F - field3111 / 2.0F) < field3115) {
                        floatValue8 = field3111 / 2.0F - floatValue5_2[0] / 2.0F + floatValue6_2;
                    }
                    if (Math.abs(floatValue9 - floatValue7 + floatValue5_2[1] / 2.0F - field3112 / 2.0F) < field3116) {
                        floatValue9 = field3112 / 2.0F - floatValue5_2[1] / 2.0F + floatValue7;
                    }
                }
                field3085.put(field3102, new float[] { floatValue8, floatValue9 });
                if (operation1305(field3102) && floatValue5_2 != null) {
                    field3091.put(field3102, floatValue8 - floatValue6_2 + floatValue5_2[0] / 2.0F);
                }
            }
        }
    }

    private static void operation1274() {
        operation1297();
        try {
            ConfigManager.operation926(field3114, operation1276().toString());
        } catch (Exception exception1) {
        }
    }

    private RecoveredType57() {
    }

    public static void operation1275(String text0_3, float floatValue1_4, float floatValue2, float floatValue3_2, float floatValue4_2, float floatValue5, float floatValue6) {
        float floatValue7_2 = operation1286(text0_3);
        float floatValue8_2 = floatValue1_4 + floatValue3_2 / 2.0F;
        float floatValue9_2 = floatValue2 + floatValue4_2 / 2.0F;
        RecoveredType57.NestedType479 value10 = new RecoveredType57.NestedType479();
        value10.field3204 = floatValue8_2 - floatValue3_2 * floatValue7_2 / 2.0F;
        value10.field3205 = floatValue9_2 - floatValue4_2 * floatValue7_2 / 2.0F;
        value10.field3206 = floatValue3_2 * floatValue7_2;
        value10.field3207 = floatValue4_2 * floatValue7_2;
        value10.field3208 = floatValue5;
        value10.field3209 = floatValue6;
        field3087.put(text0_3, value10);
        field3088.put(text0_3, new float[] { value10.field3206, value10.field3207, floatValue5 - value10.field3204, floatValue6 - value10.field3205 });
        field3089.put(text0_3, new float[] { floatValue8_2, floatValue9_2 });
        if (operation1305(text0_3)) {
            field3092.put(text0_3, new float[] { value10.field3204, value10.field3205, value10.field3206, value10.field3207 });
            field3091.putIfAbsent(text0_3, floatValue8_2);
        } else {
            field3092.remove(text0_3);
        }
    }

    public static JsonObject operation1276() {
        operation1297();
        JsonObject value0_3 = new JsonObject();
        LinkedHashSet set1 = new LinkedHashSet<>(field3085.keySet());
        set1.addAll(field3086.keySet());
        for (String text3 : (Iterable<String>) (Iterable<?>) (set1)) {
            JsonObject value4 = new JsonObject();
            float[] floatValue5_3 = field3085.get(text3);
            if (floatValue5_3 != null) {
                value4.addProperty(field3192, floatValue5_3[0]);
                value4.addProperty(field3193, floatValue5_3[1]);
            }
            float[] floatValue6_3 = field3086.get(text3);
            if (floatValue6_3 != null) {
                value4.addProperty(TEXT_SCALE_4, floatValue6_3[0]);
                value4.addProperty(TEXT_AUTO_4, floatValue6_3[1] > field3194);
                value4.addProperty(TEXT_HIDEF1_4, floatValue6_3[2] > field3195);
                value4.addProperty(TEXT_PIN_4, floatValue6_3.length > 3 && floatValue6_3[3] > field3196);
            }
            value0_3.add(text3, value4);
        }
        return value0_3;
    }

    public static float getField3112() {
        return field3112;
    }

    public static void operation1278(String text0_4, boolean flag1) {
        operation1285(text0_4)[1] = flag1 ? 1.0F : 0.0F;
        operation1274();
    }

    public static float[] operation1279(double doubleValue0, double doubleValue2) {
        float floatValue4_5 = operation1306();
        return new float[] { (float) (doubleValue0 * floatValue4_5), (float) (doubleValue2 * floatValue4_5) };
    }

    public static boolean operation1280() {
        return field3102 != null;
    }

    public static void operation1281(String text0_5, float floatValue1_5, float floatValue2_2, float floatValue3_3, float floatValue4_3) {
        operation1275(text0_5, floatValue1_5, floatValue2_2, floatValue3_3, floatValue4_3, floatValue1_5, floatValue2_2);
    }

    private static String operation1282(float floatValue0_3, float floatValue1_6) {
        ArrayList list2 = new ArrayList<>(field3087.entrySet());
        for (int index3 = list2.size() - 1; index3 >= 0; index3--) {
            RecoveredType57.NestedType479 value4_2 = (RecoveredType57.NestedType479) ((Entry) list2.get(index3)).getValue();
            float floatValue5_4 = Math.min(field3133, Math.min(value4_2.field3206, value4_2.field3207) / field3134);
            if (floatValue0_3 >= value4_2.field3204 + value4_2.field3206 - floatValue5_4 && floatValue0_3 <= value4_2.field3204 + value4_2.field3206 + field3135 && floatValue1_6 >= value4_2.field3205 + value4_2.field3207 - floatValue5_4 && floatValue1_6 <= value4_2.field3205 + value4_2.field3207 + field3136) {
                return (String) ((Entry) list2.get(index3)).getKey();
            }
        }
        return null;
    }

    public static void operation1284(String text0_6, boolean flag1_2) {
        operation1285(text0_6)[3] = flag1_2 ? 1.0F : 0.0F;
        if (flag1_2) {
            field3091.put(text0_6, field3089.containsKey(text0_6) ? field3089.get(text0_6)[0] : field3111 / 2.0F);
        } else {
            field3091.remove(text0_6);
        }
        operation1274();
    }

    private static float[] operation1285(String text0_7) {
        operation1297();
        return field3086.computeIfAbsent(text0_7, value0x_2 -> new float[] { field3200, 1.0F, 0.0F, 0.0F });
    }

    public static float operation1286(String text0_8) {
        float floatValue1_10 = Math.max(field3129, Math.min(2.0F, operation1285(text0_8)[0]));
        RecoveredType220 value2 = field3095.computeIfAbsent(text0_8, value1x -> new RecoveredType220(field3199).operation4386(floatValue1_10));
        value2.operation4384(floatValue1_10);
        return (float) value2.operation4387();
    }

    public static float getField3111() {
        return field3111;
    }

    public static float operation1288(String text0_9) {
        return operation1285(text0_9)[0];
    }

    public static boolean operation1289(String text0_10) {
        return false;
    }

    public static float[] operation1290(String text0_11) {
        return field3089.get(text0_11);
    }

    public static void operation1292(JsonObject value0) {
        operation1297();
        field3085.clear();
        field3086.clear();
        field3091.clear();
        operation1296(value0);
        operation1274();
    }

    public static float[] operation1293(String text0_12) {
        RecoveredType57.NestedType479 value1 = field3087.get(text0_12);
        return value1 == null ? null : new float[] { value1.field3204, value1.field3205, value1.field3206, value1.field3207 };
    }

    public static boolean operation1294(double doubleValue0_2, double doubleValue2_2, int intValue4) {
        if (intValue4 != 0) {
            return false;
        } else {
            float floatValue5_5 = operation1306();
            float floatValue6_4 = (float) (doubleValue0_2 * floatValue5_5);
            float floatValue7_3 = (float) (doubleValue2_2 * floatValue5_5);
            String text8 = operation1282(floatValue6_4, floatValue7_3);
            if (text8 != null) {
                RecoveredType57.NestedType479 value11 = field3087.get(text8);
                field3103 = text8;
                field3106 = floatValue6_4;
                field3107 = floatValue7_3;
                field3108 = Math.max(field3132, Math.min(2.0F, operation1288(text8)));
                field3109 = Math.max(1.0F, value11.field3206 / operation1286(text8) / 2.0F);
                field3110 = Math.max(1.0F, value11.field3207 / operation1286(text8) / 2.0F);
                if (field3101.remove(field3103)) {
                    field3101.add(field3103);
                }
                return true;
            } else {
                String text9 = operation1301(floatValue6_4, floatValue7_3);
                if (text9 == null) {
                    return false;
                } else {
                    RecoveredType57.NestedType479 value10_2 = field3087.get(text9);
                    field3102 = text9;
                    field3104 = floatValue6_4 - value10_2.field3208;
                    field3105 = floatValue7_3 - value10_2.field3209;
                    if (field3101.remove(field3102)) {
                        field3101.add(field3102);
                    }
                    return true;
                }
            }
        }
    }

    private static float operation1295(String text0_13, float floatValue1_7, float floatValue2_3, float floatValue3_4, float floatValue4_4) {
        for (Entry entry6 : field3092.entrySet()) {
            if (!((String) entry6.getKey()).equals(text0_13) && (!operation1305(text0_13) || operation1308((String) entry6.getKey()) < operation1308(text0_13))) {
                float[] floatValue7_4 = (float[]) entry6.getValue();
                if (floatValue1_7 < floatValue7_4[0] + floatValue7_4[2] && floatValue1_7 + floatValue3_4 > floatValue7_4[0] && floatValue2_3 < floatValue7_4[1] + floatValue7_4[3] && floatValue2_3 + floatValue4_4 > floatValue7_4[1]) {
                    floatValue2_3 = floatValue7_4[1] + floatValue7_4[3] + field3123;
                }
            }
        }
        return Math.max(field3124, Math.min(Math.max(field3125, field3112 - floatValue4_4 - field3126), floatValue2_3));
    }

    private static void operation1296(JsonObject value0_2) {
        for (String text2 : value0_2.keySet()) {
            JsonObject value3 = value0_2.getAsJsonObject(text2);
            if (value3.has(field3188) && value3.has(field3189)) {
                field3085.put(text2, new float[] { value3.get(field3190).getAsFloat(), value3.get(field3191).getAsFloat() });
            }
            if (value3.has(TEXT_SCALE) || value3.has(TEXT_AUTO) || value3.has(TEXT_HIDEF1) || value3.has(TEXT_PIN)) {
                float[] floatValue4_6 = field3086.computeIfAbsent(text2, value0x_3 -> new float[] { field3197, 1.0F, 0.0F, 0.0F });
                if (value3.has(TEXT_SCALE_2)) {
                    floatValue4_6[0] = value3.get(TEXT_SCALE_3).getAsFloat();
                }
                if (value3.has(TEXT_AUTO_2)) {
                    floatValue4_6[1] = value3.get(TEXT_AUTO_3).getAsBoolean() ? 1.0F : 0.0F;
                }
                if (value3.has(TEXT_HIDEF1_2)) {
                    floatValue4_6[2] = value3.get(TEXT_HIDEF1_3).getAsBoolean() ? 1.0F : 0.0F;
                }
                if (value3.has(TEXT_PIN_2)) {
                    floatValue4_6[3] = value3.get(TEXT_PIN_3).getAsBoolean() ? 1.0F : 0.0F;
                }
            }
        }
    }

    private static void operation1297() {
        if (!field3113) {
            field3113 = true;
            field3114 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_DRAGGABLES_JSON);
            try {
                if (!Files.exists(field3114)) {
                    return;
                }
                operation1296(JsonParser.parseString(Files.readString(field3114, StandardCharsets.UTF_8)).getAsJsonObject());
            } catch (Exception exception1_2) {
            }
        }
    }

    static void operation1298() {
        field3087.clear();
    }

    public static void operation1299(int intValue0) {
        if (intValue0 == 0 && field3102 != null) {
            operation1274();
            field3102 = null;
        }
        if (intValue0 == 0 && field3103 != null) {
            operation1274();
            field3103 = null;
        }
    }

    public static void operation1300() {
        if (field3102 != null) {
            operation1274();
            field3102 = null;
        }
        if (field3103 != null) {
            operation1274();
            field3103 = null;
        }
        field3090.clear();
    }

    public static String operation1301(float floatValue0_4, float floatValue1_8) {
        ArrayList list2_2 = new ArrayList<>(field3087.entrySet());
        for (int index3_2 = list2_2.size() - 1; index3_2 >= 0; index3_2--) {
            RecoveredType57.NestedType479 value4_3 = (RecoveredType57.NestedType479) ((Entry) list2_2.get(index3_2)).getValue();
            if (floatValue0_4 >= value4_3.field3204 && floatValue0_4 <= value4_3.field3204 + value4_3.field3206 && floatValue1_8 >= value4_3.field3205 && floatValue1_8 <= value4_3.field3205 + value4_3.field3207) {
                return (String) ((Entry) list2_2.get(index3_2)).getKey();
            }
        }
        return null;
    }

    public static boolean operation1302(String text0_14) {
        return operation1285(text0_14)[2] > field3131;
    }

    public static float[] operation1303(String text0_15, float floatValue1_9, float floatValue2_4) {
        operation1297();
        float[] floatValue3_6 = field3085.get(text0_15);
        float floatValue4_7 = floatValue3_6 != null ? floatValue3_6[0] : floatValue1_9;
        float floatValue5_6 = floatValue3_6 != null ? floatValue3_6[1] : floatValue2_4;
        if (!(field3111 <= 0.0F) && !(field3112 <= 0.0F)) {
            float[] floatValue6_5 = field3088.get(text0_15);
            float floatValue7_5 = floatValue6_5 != null ? floatValue6_5[0] : 0.0F;
            float floatValue8_3 = floatValue6_5 != null ? floatValue6_5[1] : 0.0F;
            float floatValue9_3 = floatValue6_5 != null ? floatValue6_5[2] : 0.0F;
            float floatValue10_2 = floatValue6_5 != null ? floatValue6_5[3] : 0.0F;
            if (operation1305(text0_15) && floatValue6_5 != null && field3091.containsKey(text0_15)) {
                floatValue4_7 = field3091.get(text0_15) + floatValue9_3 - floatValue7_5 / 2.0F;
            }
            float floatValue11_2 = Math.max(field3117, Math.min(Math.max(field3118, field3111 - floatValue7_5 - field3119), floatValue4_7 - floatValue9_3));
            float floatValue12_2 = Math.max(field3120, Math.min(Math.max(field3121, field3112 - floatValue8_3 - field3122), floatValue5_6 - floatValue10_2));
            if (floatValue6_5 != null) {
                floatValue12_2 = operation1295(text0_15, floatValue11_2, floatValue12_2, floatValue7_5, floatValue8_3);
            }
            return new float[] { floatValue11_2 + floatValue9_3, floatValue12_2 + floatValue10_2 };
        } else {
            return new float[] { floatValue4_7, floatValue5_6 };
        }
    }

    public static boolean operation1305(String text0_16) {
        return operation1285(text0_16)[3] > field3128;
    }

    private static float operation1306() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public static void operation1307(String text0_17, boolean flag1_3) {
        operation1285(text0_17)[2] = flag1_3 ? 1.0F : 0.0F;
        operation1274();
    }

    private static int operation1308(String text0_18) {
        int intValue1 = field3101.indexOf(text0_18);
        return intValue1 < 0 ? field3127 : intValue1;
    }

    private static final class NestedType479 {

        float field3204;

        float field3205;

        float field3206;

        float field3207;

        float field3208;

        float field3209;
    }
}
