package client.utils;

import client.modules.Module;
import client.settings.KeybindSetting;
import client.settings.NumberSetting;
import client.settings.ColorSetting;
import client.settings.TextSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.DrawContext;

public final class RecoveredType22 {

    public static final float field1147 = 30.0F;

    public DrawContext field1148;

    public float field1149 = 1.0F;

    public float field1150;

    public float field1151;

    private final Map<String, RecoveredType220> field1152 = new HashMap<>();

    private final Map<Object, RecoveredType220> field1153 = new IdentityHashMap<>();

    private final Map<RecoveredType22.NestedType460, List<String>> field1154;

    private final Map<Object, Boolean> field1155;

    private final Map<Object, Object> field1156;

    private final Map<ColorSetting, float[]> field1157;

    public final Map<Object, float[]> field1158;

    public final Map<Object, float[]> field1159;

    public final List<RecoveredType22.NestedType459> field1160;

    public int field1161;

    public NumberSetting field1162;

    public ColorSetting field1163;

    public int field1164;

    public TextSetting field1165;

    public KeybindSetting field1166;

    public Module field1167;

    public RecoveredType22.NestedType457 field1168;

    public String field1169;

    public Object field1170;

    public String field1171;

    public String field1172;

    public final List<Runnable> field1173;

    private Map<String, long[]> field1174;

    public Map<Object, Float> field1175;

    public Object field1176;

    public float[] field1177;

    public float field1178;

    private static final float field1179 = 0.75F;

    private static final float field1180 = 1.5F;

    private static final float field1181 = 3.0F;

    private static final long field1182 = 120L;

    private static final long field1183 = 700L;

    private static final float field1184 = 55.0F;

    private static final long field1185 = 650L;

    private static final long field1186 = 100L;

    private static final long field1187 = 2L;

    private static final long field1188 = 2L;

    private static final float field1189 = 3.0F;

    private static final long field1190 = 400L;

    private static final float field1191 = 4.0F;

    private static final float field1192 = 10.74F;

    private static final float field1193 = 6.64F;

    private static final float field1194 = 4.88F;

    private static final float field1195 = 0.5F;

    private static final float field1196 = 0.93F;

    private static final float field1197 = 1.86F;

    private static final float field1198 = 0.5F;

    private static final float field1199 = 1.0E-4F;

    private static final float field1200 = 0.4F;

    private static final long field1201 = 530L;

    private static final long field1202 = 2L;

    private static final float field1203 = 0.5F;

    private static final float field1204 = 0.5F;

    private static final float field1205 = 0.25F;

    private static final long field1206 = 220L;

    private static final float field1207 = 255.0F;

    private static final int field1208 = 16777215;

    private static final float field1209 = 0.8F;

    private static final float field1210 = 0.5F;

    private static final int field1211 = -1090519041;

    private static final float field1212 = 0.8F;

    private static final float field1213 = 0.5F;

    private static final float field1214 = 0.3F;

    private static final float field1215 = 0.3F;

    private static final float field1216 = 0.3F;

    private static final float field1217 = 30.0F;

    private static final float field1218 = 0.5F;

    private static final float field1219 = 0.5F;

    private static final float field1220 = 0.01F;

    private static final float field1221 = 0.5F;

    private static final float field1222 = 0.5F;

    private static final String TEXT_ICONS = "icons";

    private static final String TEXT_ICONS_2 = "icons";

    private static final float field1223 = 5.0F;

    private static final float field1224 = 7.0F;

    private static final float field1225 = 6.0F;

    private static final float field1226 = 5.5F;

    private static final float field1227 = 8.0F;

    private static final float field1228 = 5.0F;

    private static final float field1229 = 5.0F;

    private static final float field1230 = 6.0F;

    private static final long field1231 = 500L;

    private static final long field1232 = 2L;

    private static final String field1233 = "_";

    private static final float field1234 = 255.0F;

    private static final long field1235 = 440L;

    private static final long field1236 = 150L;

    private static final long field1237 = 150L;

    public void operation822(String text1, float floatValue2, float floatValue3, float floatValue4, int intValue5) {
        RecoveredType293.operation4915(text1, floatValue2, floatValue3 - field1219 * this.field1149, floatValue4, intValue5);
    }

    public void operation824(float floatValue1, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5, int intValue6, int intValue7) {
        RecoveredType94.operation3354(floatValue1, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5);
        RecoveredType94.operation3371(floatValue1, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5, RecoveredType24.field1283);
        RecoveredType94.operation3371(floatValue1, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5, RecoveredType24.field1287);
        RecoveredType94.operation3371(floatValue1, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5, intValue6);
        RecoveredType94.operation3397(floatValue1, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5, field1214, intValue7);
    }

    public float operation825(Object value1, boolean flag2) {
        RecoveredType220 value3 = this.field1153.get(value1);
        if (value3 == null) {
            this.field1153.put(value1, value3 = new RecoveredType220(field1206).operation4386(flag2 ? 1.0 : 0.0));
        }
        value3.operation4384(flag2 ? 1.0 : 0.0);
        return (float) value3.operation4387();
    }

    public void operation827(String text1_2, float floatValue2_3, float floatValue3_3, float floatValue4_3, int intValue5_2, float floatValue6) {
        float floatValue7 = RecoveredType267.operation4834(RecoveredType95.field9917, text1_2, floatValue4_3) - floatValue6;
        if (floatValue7 <= 0.0F) {
            RecoveredType267.operation4839(RecoveredType95.field9917, text1_2, floatValue2_3, floatValue3_3, floatValue4_3, intValue5_2);
        } else {
            String text8 = "marquee:" + text1_2 + ":" + Math.round(floatValue2_3) + ":" + Math.round(floatValue6);
            boolean flag9 = RecoveredType293.operation4920(this.field1150, this.field1151, floatValue2_3, floatValue3_3 - field1180 * this.field1149, floatValue6, floatValue4_3 + field1181 * this.field1149);
            long timestamp10 = System.currentTimeMillis();
            long[] longValue12 = this.field1174.get(text8);
            float floatValue13 = 0.0F;
            if (flag9) {
                if (longValue12 == null) {
                    this.field1174.put(text8, longValue12 = new long[] { timestamp10, timestamp10 });
                }
                if (timestamp10 - longValue12[1] > field1182) {
                    longValue12[0] = timestamp10;
                }
                longValue12[1] = timestamp10;
                long longValue14 = Math.max(field1183, (long) (floatValue7 / this.field1149 * field1184));
                long longValue16 = field1185;
                long longValue18 = timestamp10 - longValue12[0] - field1186;
                long longValue20 = Math.max(0L, longValue18) % (field1187 * (longValue14 + longValue16));
                floatValue13 = longValue18 < 0L ? 0.0F : (longValue20 < longValue14 ? (float) longValue20 / (float) longValue14 : (longValue20 < longValue14 + longValue16 ? 1.0F : (longValue20 < field1188 * longValue14 + longValue16 ? 1.0F - (float) (longValue20 - longValue14 - longValue16) / (float) longValue14 : 0.0F)));
                floatValue13 = floatValue13 * floatValue13 * (field1189 - 2.0F * floatValue13);
            }
            boolean flag23 = longValue12 != null && timestamp10 - longValue12[1] < field1190;
            float floatValue15 = flag23 ? floatValue7 * this.operation849(text8, floatValue13) : 0.0F;
            float floatValue24 = field1191 * this.field1149;
            RecoveredType267.operation4833(RecoveredType95.field9917, text1_2, floatValue2_3 - floatValue15, floatValue3_3, floatValue4_3, intValue5_2, floatValue2_3, floatValue2_3 + floatValue6, floatValue24, operation855(floatValue15 / floatValue24, 0.0F, 1.0F), operation855((floatValue7 - floatValue15) / floatValue24, 0.0F, 1.0F));
        }
    }

    public <T> T operation828(Object value1_2, T value2) {
        return (T) this.field1156.computeIfAbsent(value1_2, value1x -> value2);
    }

    private List<String> operation829(String text1_3, float floatValue2_4, float floatValue3_4) {
        RecoveredType22.NestedType460 value4 = new RecoveredType22.NestedType460(text1_3, floatValue2_4, floatValue3_4);
        List list5 = this.field1154.get(value4);
        if (list5 == null) {
            list5 = List.copyOf(RecoveredType293.operation4916(RecoveredType95.field9917, text1_3, floatValue2_4, floatValue3_4));
            this.field1154.put(value4, list5);
        }
        return list5;
    }

    public void operation830() {
        if (!this.field1173.isEmpty()) {
            RecoveredType94.operation3314(this.field1148);
            if (!RecoveredType68.isField3691()) {
                RecoveredType68.setField3692(true);
            }
            this.field1148.createNewRootLayer();
            try {
                this.field1148.applyBlur();
            } catch (IllegalStateException exception3) {
            }
            RecoveredType94.operation3367(1);
            for (Runnable value2_2 : List.copyOf(this.field1173)) {
                value2_2.run();
            }
            RecoveredType94.operation3314(this.field1148);
            RecoveredType94.operation3367(0);
        }
    }

    public void operation831(float floatValue1_2, float floatValue2_5, float floatValue3_5, float floatValue4_4, float[] floatValue5_2, Runnable value6, Runnable value7, Runnable value8) {
        if (floatValue5_2 != null) {
            float floatValue9 = Math.min(floatValue1_2 + floatValue3_5, floatValue5_2[0] + floatValue5_2[2]);
            float floatValue10 = Math.min(floatValue2_5 + floatValue4_4, floatValue5_2[1] + floatValue5_2[3]);
            floatValue1_2 = Math.max(floatValue1_2, floatValue5_2[0]);
            floatValue2_5 = Math.max(floatValue2_5, floatValue5_2[1]);
            floatValue3_5 = floatValue9 - floatValue1_2;
            floatValue4_4 = floatValue10 - floatValue2_5;
            if (floatValue3_5 <= 0.0F || floatValue4_4 <= 0.0F) {
                return;
            }
        }
        this.field1160.add(new RecoveredType22.NestedType459(floatValue1_2, floatValue2_5, floatValue3_5, floatValue4_4, value6, value7, value8));
    }

    public void operation832(float floatValue1_3, float floatValue2_6, float floatValue3_6, float floatValue4_5, float floatValue5_3, int intValue6_2, int intValue7_2) {
        RecoveredType94.operation3400(floatValue1_3, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_3, field1211);
        RecoveredType94.operation3371(floatValue1_3, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_3, RecoveredType24.field1283);
        RecoveredType94.operation3371(floatValue1_3, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_3, RecoveredType323.operation2922(intValue6_2, field1212));
        RecoveredType94.operation3397(floatValue1_3, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_3, field1213, intValue7_2);
    }

    public boolean operation833(Object value1_3, boolean flag2_2) {
        return this.field1155.getOrDefault(value1_3, flag2_2);
    }

    public static float[] operation835(float[] floatValue0, float floatValue1_4, float floatValue2_7, float floatValue3_7, float floatValue4_6) {
        if (floatValue0 == null) {
            return new float[] { floatValue1_4, floatValue2_7, Math.max(0.0F, floatValue3_7), Math.max(0.0F, floatValue4_6) };
        } else {
            float floatValue5_12 = Math.max(floatValue0[0], floatValue1_4);
            float floatValue6_4 = Math.max(floatValue0[1], floatValue2_7);
            float floatValue7_2 = Math.min(floatValue0[0] + floatValue0[2], floatValue1_4 + floatValue3_7);
            return new float[] { floatValue5_12, floatValue6_4, Math.max(0.0F, floatValue7_2 - floatValue5_12), Math.max(0.0F, Math.min(floatValue0[1] + floatValue0[3], floatValue2_7 + floatValue4_6) - floatValue6_4) };
        }
    }

    public float operation836(String text1_4) {
        RecoveredType220 value2_3 = this.field1152.computeIfAbsent(text1_4, value0 -> new RecoveredType220(field1235));
        value2_3.operation4384(1.0);
        return (float) value2_3.operation4387();
    }

    public void operation837(String text1_5, String text2, float floatValue3_8, float floatValue4_7, float floatValue5_4, float floatValue6_2) {
        this.operation827(text1_5, floatValue3_8, floatValue4_7, field1226 * this.field1149, RecoveredType293.operation4911(RecoveredType293.field16519, RecoveredType293.field16518, floatValue6_2), floatValue5_4);
        if (text2 != null && !text2.isEmpty()) {
            float floatValue7_3 = floatValue4_7 + field1227 * this.field1149;
            for (String text9 : this.operation829(text2, field1228 * this.field1149, floatValue5_4)) {
                RecoveredType267.operation4839(RecoveredType95.field9917, text9, floatValue3_8, floatValue7_3, field1229 * this.field1149, RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16519, floatValue6_2));
                floatValue7_3 += field1230 * this.field1149;
            }
        }
    }

    public void operation838(float floatValue1_5, float floatValue2_8, float floatValue3_9, float floatValue4_8, float[] floatValue5_5, Runnable value6_2) {
        this.operation859(floatValue1_5, floatValue2_8, floatValue3_9, floatValue4_8, floatValue5_5, value6_2, null);
    }

    public float[] operation839(ColorSetting value1_4) {
        return this.field1157.computeIfAbsent(value1_4, value0_2 -> new float[] { value0_2.operation5026(), value0_2.operation5025(), value0_2.operation5024(), value0_2.operation5019() / field1234 });
    }

    public static String operation840() {
        return System.currentTimeMillis() / field1231 % field1232 == 0L ? field1233 : "";
    }

    public void operation841(DrawContext drawContext1, float floatValue2_9, float floatValue3_10, float floatValue4_9) {
        this.field1148 = drawContext1;
        this.field1149 = floatValue2_9;
        this.field1150 = floatValue3_10;
        this.field1151 = floatValue4_9;
        this.field1160.clear();
        this.field1161 = 0;
        this.field1158.clear();
        this.field1159.clear();
        this.field1171 = null;
        this.field1173.clear();
        this.field1176 = null;
        this.field1177 = null;
    }

    public void operation842(float floatValue1_6, float floatValue2_10, float floatValue3_11, float floatValue4_10, float floatValue5_6, int intValue6_3) {
        RecoveredType94.operation3405(floatValue1_6, floatValue2_10, floatValue3_11, floatValue4_10, floatValue5_6, field1217, 1.0F, RecoveredType24.field1288);
        RecoveredType94.operation3371(floatValue1_6, floatValue2_10, floatValue3_11, floatValue4_10, floatValue5_6, RecoveredType24.field1283);
        RecoveredType94.operation3371(floatValue1_6, floatValue2_10, floatValue3_11, floatValue4_10, floatValue5_6, RecoveredType24.field1284);
        RecoveredType94.operation3397(floatValue1_6, floatValue2_10, floatValue3_11, floatValue4_10, floatValue5_6, field1218, intValue6_3);
    }

    public static float operation843(float floatValue0_2) {
        return RecoveredType70.operation3209(floatValue0_2);
    }

    public void operation844(TextSetting value1_5, float floatValue2_11, float floatValue3_12, float floatValue4_11, int intValue5_3) {
        if (value1_5.operation5045()) {
            RecoveredType94.operation3371(floatValue2_11 + RecoveredType267.operation4834(RecoveredType95.field9917, value1_5.getValueRestored5059().substring(0, value1_5.operation5062()), floatValue4_11), floatValue3_12 - 1.0F * this.field1149, RecoveredType267.operation4834(RecoveredType95.field9917, value1_5.getValueRestored5059().substring(value1_5.operation5062(), value1_5.operation5044()), floatValue4_11), floatValue4_11 + 2.0F * this.field1149, 1.0F * this.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field1200));
        }
        RecoveredType267.operation4839(RecoveredType95.field9917, value1_5.getValueRestored5059(), floatValue2_11, floatValue3_12, floatValue4_11, intValue5_3);
        if (System.currentTimeMillis() / field1201 % field1202 == 0L) {
            RecoveredType94.operation3371(floatValue2_11 + RecoveredType267.operation4834(RecoveredType95.field9917, value1_5.getValueRestored5059().substring(0, value1_5.getField17487()), floatValue4_11), floatValue3_12 - field1203 * this.field1149, field1204 * this.field1149, floatValue4_11 + 1.0F * this.field1149, field1205 * this.field1149, intValue5_3);
        }
    }

    public void operation845(ColorSetting value1_6, float[] floatValue2_12) {
        value1_6.operation5030(Math.round(Math.max(0.0F, Math.min(1.0F, floatValue2_12[3])) * field1207) << 24 | Color.HSBtoRGB(floatValue2_12[0], floatValue2_12[1], floatValue2_12[2]) & field1208);
    }

    public static float operation846(float floatValue0_3) {
        float floatValue1_13 = RecoveredType70.operation3203() / RecoveredType70.operation3202();
        return floatValue1_13 > field1199 ? Math.round(floatValue0_3 * floatValue1_13) / floatValue1_13 : floatValue0_3;
    }

    public int operation847(String text1_6, float floatValue2_13) {
        return text1_6 != null && !text1_6.isEmpty() ? this.operation829(text1_6, field1223 * this.field1149, floatValue2_13).size() : 0;
    }

    public void operation848(float floatValue1_7, float floatValue2_14, float floatValue3_13) {
        float floatValue4_18 = field1192 * this.field1149;
        float floatValue5_13 = field1193 * this.field1149;
        float floatValue6_5 = field1194 * this.field1149;
        RecoveredType94.operation3286(new RecoveredType245(floatValue1_7, floatValue2_14, floatValue4_18, floatValue5_13, floatValue5_13 / 2.0F, floatValue5_13 / 2.0F, floatValue5_13 / 2.0F, floatValue5_13 / 2.0F, RecoveredType94.operation3396(RecoveredType293.operation4911(RecoveredType24.field1257, RecoveredType24.field1259, floatValue3_13))).withSmoothness(field1195));
        RecoveredType94.operation3386(floatValue1_7 + field1196 * this.field1149 + floatValue3_13 * (floatValue4_18 - floatValue6_5 - field1197 * this.field1149) + floatValue6_5 / 2.0F, floatValue2_14 + floatValue5_13 / 2.0F, floatValue6_5 / 2.0F, field1198, RecoveredType94.operation3396(RecoveredType293.operation4911(RecoveredType24.field1258, RecoveredType293.field16524, floatValue3_13)));
    }

    public float operation849(String text1_7, float floatValue2_15) {
        RecoveredType220 value3_2 = this.field1152.computeIfAbsent(text1_7, value1x_2 -> new RecoveredType220(field1236).operation4386(floatValue2_15));
        value3_2.operation4384(floatValue2_15);
        return (float) value3_2.operation4387();
    }

    public float operation850(String text1_8, float floatValue2_16) {
        int intValue3 = this.operation847(text1_8, floatValue2_16);
        return field1224 * this.field1149 + (intValue3 > 0 ? 1.0F * this.field1149 + intValue3 * field1225 * this.field1149 : 0.0F);
    }

    public void operation851(Object value1_7, boolean flag2_3) {
        this.field1155.put(value1_7, !this.operation833(value1_7, flag2_3));
    }

    public void operation852(String text1_9, float floatValue2_17, float floatValue3_14, float floatValue4_12, float floatValue5_7) {
        if (text1_9 != null && !text1_9.isEmpty()) {
            if (RecoveredType293.operation4920(this.field1150, this.field1151, floatValue2_17, floatValue3_14, floatValue4_12, floatValue5_7)) {
                this.field1171 = text1_9;
            }
        }
    }

    public void operation853(float floatValue1_8, float floatValue2_18, float floatValue3_15, float floatValue4_13, float floatValue5_8, int intValue6_4) {
        RecoveredType94.operation3354(floatValue1_8, floatValue2_18, floatValue3_15, floatValue4_13, floatValue5_8);
        RecoveredType94.operation3371(floatValue1_8, floatValue2_18, floatValue3_15, floatValue4_13, floatValue5_8, RecoveredType24.field1283);
        RecoveredType94.operation3371(floatValue1_8, floatValue2_18, floatValue3_15, floatValue4_13, floatValue5_8, RecoveredType24.field1285);
        RecoveredType94.operation3371(floatValue1_8, floatValue2_18, floatValue3_15, floatValue4_13, floatValue5_8, RecoveredType24.field1286);
        RecoveredType94.operation3397(floatValue1_8, floatValue2_18, floatValue3_15, floatValue4_13, floatValue5_8, field1216, intValue6_4);
    }

    public void operation854(float floatValue1_9, float floatValue2_19, float floatValue3_16, float floatValue4_14, float floatValue5_9, int intValue6_5, int intValue7_3) {
        RecoveredType94.operation3354(floatValue1_9, floatValue2_19, floatValue3_16, floatValue4_14, floatValue5_9);
        RecoveredType94.operation3371(floatValue1_9, floatValue2_19, floatValue3_16, floatValue4_14, floatValue5_9, RecoveredType24.field1283);
        RecoveredType94.operation3371(floatValue1_9, floatValue2_19, floatValue3_16, floatValue4_14, floatValue5_9, RecoveredType323.operation2922(intValue6_5, field1209));
        RecoveredType94.operation3397(floatValue1_9, floatValue2_19, floatValue3_16, floatValue4_14, floatValue5_9, field1210, intValue7_3);
    }

    public static float operation855(float floatValue0_4, float floatValue1_10, float floatValue2_20) {
        return Math.max(floatValue1_10, Math.min(floatValue2_20, floatValue0_4));
    }

    public RecoveredType22() {
        this.field1154 = new LinkedHashMap<RecoveredType22.NestedType460, List<String>>(64, field1179, true) {

            @Override
            protected boolean removeEldestEntry(Entry<RecoveredType22.NestedType460, List<String>> entry1) {
                return this.size() > 256;
            }
        };
        this.field1155 = new HashMap<>();
        this.field1156 = new IdentityHashMap<>();
        this.field1157 = new IdentityHashMap<>();
        this.field1158 = new IdentityHashMap<>();
        this.field1159 = new IdentityHashMap<>();
        this.field1160 = new ArrayList<>();
        this.field1169 = "";
        this.field1172 = "";
        this.field1173 = new ArrayList<>();
        this.field1174 = new HashMap<>();
        this.field1175 = new IdentityHashMap<>();
    }

    public void operation857(float floatValue1_11, float floatValue2_21, float floatValue3_17, float floatValue4_15, float floatValue5_10, int intValue6_6, int intValue7_4) {
        RecoveredType94.operation3371(floatValue1_11, floatValue2_21, floatValue3_17, floatValue4_15, floatValue5_10, RecoveredType24.field1287);
        RecoveredType94.operation3371(floatValue1_11, floatValue2_21, floatValue3_17, floatValue4_15, floatValue5_10, intValue6_6);
        RecoveredType94.operation3397(floatValue1_11, floatValue2_21, floatValue3_17, floatValue4_15, floatValue5_10, field1215, intValue7_4);
    }

    public void operation858(String text1_10, float floatValue2_22, float floatValue3_18, float floatValue4_16, int intValue5_4, float floatValue6_3) {
        if (Math.abs(floatValue6_3) < field1220) {
            RecoveredType293.operation4915(text1_10, floatValue2_22, floatValue3_18 - field1221 * this.field1149, floatValue4_16, intValue5_4);
        } else {
            float floatValue7_4 = floatValue3_18 - field1222 * this.field1149;
            float[] floatValue8 = RecoveredType94.operation3385(TEXT_ICONS, text1_10, floatValue4_16);
            float floatValue9_2 = floatValue2_22 - (floatValue8[0] + floatValue8[2]) / 2.0F;
            RecoveredType94.operation3363(TEXT_ICONS_2, text1_10, floatValue9_2, floatValue7_4 - (floatValue8[1] + floatValue8[3]) / 2.0F + 1.0F, floatValue4_16, intValue5_4, floatValue6_3, floatValue2_22, floatValue7_4 + 1.0F);
        }
    }

    public void operation859(float floatValue1_12, float floatValue2_23, float floatValue3_19, float floatValue4_17, float[] floatValue5_11, Runnable value6_3, Runnable value7_2) {
        this.operation831(floatValue1_12, floatValue2_23, floatValue3_19, floatValue4_17, floatValue5_11, value6_3, value7_2, null);
    }

    public float operation860(String text1_11, boolean flag2_4) {
        RecoveredType220 value3_3 = this.field1152.computeIfAbsent(text1_11, value1x_3 -> new RecoveredType220(field1237).operation4386(flag2_4 ? 1.0 : 0.0));
        value3_3.operation4384(flag2_4 ? 1.0 : 0.0);
        return (float) value3_3.operation4387();
    }

    public interface NestedType457 {

        void operation862(char character1);

        void operation863(int intValue1);
    }

    public record NestedType459(float x, float y, float field1241, float field1242, Runnable action, Runnable rightAction, Runnable middleAction) {

        public float field1239() {
            return this.x;
        }

        public float field1240() {
            return this.y;
        }
    }

    private record NestedType460(String text, float size, float width) {
    }
}
