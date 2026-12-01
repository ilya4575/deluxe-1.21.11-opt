package client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public final class RecoveredType64 {

    private static final Map<Integer, RecoveredType346> field3223 = new ConcurrentHashMap<>();

    private static int field3224 = RecoveredType64.field3230;

    private static long field3225;

    private static final long field3226 = 1000L;

    private static final String TEXT_MODEL = "model";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_POS = "pos";

    private static final String TEXT_SCALE = "scale";

    private static final String field3227 = "x";

    private static final String field3228 = "y";

    private static final String field3229 = "z";

    private static final String TEXT_YAW = "yaw";

    private static final String TEXT_PITCH = "pitch";

    private static final String TEXT_ROLL = "roll";

    private static final String TEXT_ANIMATION = "animation";

    private static final String TEXT_ANIMATIONS = "animations";

    private static final String TEXT_LOOP = "loop";

    private static final String TEXT_ANIMATION_LENGTH = "animation_length";

    private static final String TEXT_BONES = "bones";

    private static final String TEXT_ROTATION = "rotation";

    private static final String TEXT_POSITION = "position";

    private static final String TEXT_SCALE_2 = "scale";

    private static final String TEXT_POST = "post";

    private static final String TEXT_POST_2 = "post";

    private static final String TEXT_PRE = "pre";

    private static final String TEXT_PRE_2 = "pre";

    private static final String TEXT_VECTOR = "vector";

    private static final String TEXT_VECTOR_2 = "vector";

    private static final int field3230 = Integer.MIN_VALUE;

    private static float[] operation1313(JsonElement value0, float[] floatValue1) {
        if (value0 == null || value0.isJsonNull()) {
            return (float[]) floatValue1.clone();
        } else if (value0.isJsonPrimitive()) {
            float floatValue8;
            try {
                floatValue8 = value0.getAsFloat();
            } catch (Exception exception6) {
                return (float[]) floatValue1.clone();
            }
            return new float[] { floatValue8, floatValue8, floatValue8 };
        } else if (!value0.isJsonArray()) {
            return (float[]) floatValue1.clone();
        } else {
            JsonArray value2 = value0.getAsJsonArray();
            float[] floatValue3 = (float[]) floatValue1.clone();
            for (int index4 = 0; index4 < Math.min(3, value2.size()); index4++) {
                try {
                    floatValue3[index4] = value2.get(index4).getAsFloat();
                } catch (Exception exception7) {
                }
            }
            return floatValue3;
        }
    }

    private static Map<String, RecoveredType346.NestedType630> operation1314(JsonObject value0_2) {
        LinkedHashMap map1 = new LinkedHashMap();
        JsonObject value2_2 = operation1316(value0_2, TEXT_ANIMATION);
        JsonObject value3 = value2_2 == null ? null : operation1316(value2_2, TEXT_ANIMATIONS);
        if (value3 == null) {
            return map1;
        } else {
            for (Entry entry5 : value3.entrySet()) {
                if (((JsonElement) entry5.getValue()).isJsonObject()) {
                    JsonObject value6 = ((JsonElement) entry5.getValue()).getAsJsonObject();
                    boolean flag7 = operation1324(value6, TEXT_LOOP, true);
                    float floatValue8_2 = operation1321(value6, TEXT_ANIMATION_LENGTH, 1.0F);
                    LinkedHashMap map9 = new LinkedHashMap();
                    JsonObject value10 = operation1316(value6, TEXT_BONES);
                    if (value10 != null) {
                        for (Entry entry12 : value10.entrySet()) {
                            if (((JsonElement) entry12.getValue()).isJsonObject()) {
                                JsonObject value13 = ((JsonElement) entry12.getValue()).getAsJsonObject();
                                map9.put((String) entry12.getKey(), new RecoveredType346.NestedType629(operation1325(value13.get(TEXT_ROTATION), new float[] { 0.0F, 0.0F, 0.0F }), operation1325(value13.get(TEXT_POSITION), new float[] { 0.0F, 0.0F, 0.0F }), operation1325(value13.get(TEXT_SCALE_2), new float[] { 1.0F, 1.0F, 1.0F })));
                            }
                        }
                    }
                    map1.put((String) entry5.getKey(), new RecoveredType346.NestedType630((String) entry5.getKey(), flag7, floatValue8_2, map9));
                }
            }
            return map1;
        }
    }

    private static float[] operation1315(JsonElement value0_3, float[] floatValue1_2) {
        if (value0_3 != null && value0_3.isJsonObject()) {
            JsonObject value2_3 = value0_3.getAsJsonObject();
            if (value2_3.has(TEXT_POST)) {
                return operation1313(value2_3.get(TEXT_POST_2), floatValue1_2);
            }
            if (value2_3.has(TEXT_PRE)) {
                return operation1313(value2_3.get(TEXT_PRE_2), floatValue1_2);
            }
            if (value2_3.has(TEXT_VECTOR)) {
                return operation1313(value2_3.get(TEXT_VECTOR_2), floatValue1_2);
            }
        }
        return operation1313(value0_3, floatValue1_2);
    }

    private static JsonObject operation1316(JsonObject value0_4, String text1) {
        return value0_4 != null && value0_4.has(text1) && value0_4.get(text1).isJsonObject() ? value0_4.getAsJsonObject(text1) : null;
    }

    static RecoveredType346 operation1318(RecoveredType271 value0_5) {
        if (value0_5 != null && value0_5.modelResource() != null) {
            RecoveredType346 value1 = field3223.get(value0_5.field16361());
            if (value1 == null && (value0_5.field16361() != field3224 || System.currentTimeMillis() - field3225 >= field3226)) {
                field3224 = value0_5.field16361();
                field3225 = System.currentTimeMillis();
                RecoveredType134.operation1795(value0_5);
            }
            return value1;
        } else {
            return null;
        }
    }

    private static String operation1319(JsonObject value0_6, String text1_2, String text2) {
        try {
            return value0_6.has(text1_2) ? value0_6.get(text1_2).getAsString() : text2;
        } catch (Exception exception4) {
            return text2;
        }
    }

    private RecoveredType64() {
    }

    public static RecoveredType64.NestedType480 operation1320(RecoveredType271 value0_7) {
        RecoveredType346 value1_2 = operation1318(value0_7);
        return value1_2 == null ? null : new RecoveredType64.NestedType480(value1_2.field17756, value1_2.field17757, value1_2.field17758);
    }

    private static float operation1321(JsonObject value0_8, String text1_3, float floatValue2) {
        try {
            return value0_8.has(text1_3) ? value0_8.get(text1_3).getAsFloat() : floatValue2;
        } catch (Exception exception4_2) {
            return floatValue2;
        }
    }

    private static RecoveredType346 operation1322(RecoveredType271 value0_9) {
        try {
            RecoveredType346 value5;
            try (ByteArrayInputStream value1_3 = new ByteArrayInputStream(RecoveredType288.operation4854(value0_9.modelResource()))) {
                if (value1_3 == null) {
                    return null;
                }
                JsonObject value2_4 = JsonParser.parseReader(new InputStreamReader(value1_3, StandardCharsets.UTF_8)).getAsJsonObject();
                JsonObject value3_2 = operation1316(value2_4, TEXT_MODEL);
                if (value3_2 == null) {
                    return null;
                }
                RecoveredType281 value4 = RecoveredType304.operation2770(value3_2.toString());
                value5 = value4 == null ? null : new RecoveredType346(value0_9.field16361(), operation1319(value2_4, TEXT_NAME, value0_9.name()), operation1326(value2_4, TEXT_POS, 1), operation1321(value2_4, TEXT_SCALE, 1.0F), operation1321(value2_4, field3227, 0.0F), operation1321(value2_4, field3228, 0.0F), operation1321(value2_4, field3229, 0.0F), operation1321(value2_4, TEXT_YAW, 0.0F), operation1321(value2_4, TEXT_PITCH, 0.0F), operation1321(value2_4, TEXT_ROLL, 0.0F), value4, operation1314(value2_4));
            }
            return value5;
        } catch (Exception exception8) {
            System.err.println("[Cosmetics] failed to load " + value0_9.name() + ": " + exception8);
            return null;
        }
    }

    public static boolean operation1323(RecoveredType271 value0_10) {
        if (field3223.containsKey(value0_10.field16361())) {
            return true;
        } else {
            RecoveredType346 value1_4 = operation1322(value0_10);
            return value1_4 != null && RecoveredType288.operation4853(value0_10.textureId(), value0_10.textureResource(), () -> field3223.put(value0_10.field16361(), value1_4));
        }
    }

    private static boolean operation1324(JsonObject value0_11, String text1_4, boolean flag2) {
        try {
            return value0_11.has(text1_4) ? value0_11.get(text1_4).getAsBoolean() : flag2;
        } catch (Exception exception4_3) {
            return flag2;
        }
    }

    private static RecoveredType346.NestedType631 operation1325(JsonElement value0_12, float[] floatValue1_3) {
        RecoveredType346.NestedType631 value2_5 = new RecoveredType346.NestedType631();
        if (value0_12 == null || value0_12.isJsonNull()) {
            return value2_5;
        } else if (value0_12.isJsonArray() || value0_12.isJsonPrimitive()) {
            value2_5.field17778 = operation1313(value0_12, floatValue1_3);
            return value2_5;
        } else if (!value0_12.isJsonObject()) {
            return value2_5;
        } else {
            JsonObject value3_3 = value0_12.getAsJsonObject();
            for (Entry entry5_2 : value3_3.entrySet()) {
                try {
                    float floatValue6 = Float.parseFloat((String) entry5_2.getKey());
                    value2_5.field17777.put(floatValue6, operation1315((JsonElement) entry5_2.getValue(), floatValue1_3));
                } catch (NumberFormatException exception7_2) {
                }
            }
            return value2_5;
        }
    }

    private static int operation1326(JsonObject value0_13, String text1_5, int intValue2) {
        try {
            return value0_13.has(text1_5) ? value0_13.get(text1_5).getAsInt() : intValue2;
        } catch (Exception exception4_4) {
            return intValue2;
        }
    }

    public record NestedType480(float x, float y, float field3233) {

        public float field3231() {
            return this.x;
        }

        public float field3232() {
            return this.y;
        }
    }
}
