package client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;

public class RecoveredType304 {

    private static final String field7778 = "minecraft:geometry";

    private static final String TEXT_DESCRIPTION = "description";

    private static final String TEXT_TEXTURE_WIDTH = "texture_width";

    private static final String TEXT_TEXTURE_WIDTH_2 = "texture_width";

    private static final String TEXT_TEXTURE_HEIGHT = "texture_height";

    private static final String TEXT_TEXTURE_HEIGHT_2 = "texture_height";

    private static final String TEXT_BONES = "bones";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_PARENT = "parent";

    private static final String TEXT_PARENT_2 = "parent";

    private static final String field7779 = "[Cosmetics] No minecraft:geometry found in model";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_PIVOT = "pivot";

    private static final String TEXT_PIVOT_2 = "pivot";

    private static final String TEXT_ROTATION = "rotation";

    private static final String TEXT_ROTATION_2 = "rotation";

    private static final String TEXT_CUBES = "cubes";

    private static final String TEXT_CUBES_2 = "cubes";

    private static final String TEXT_ORIGIN = "origin";

    private static final String TEXT_SIZE = "size";

    private static final String TEXT_PIVOT_3 = "pivot";

    private static final String TEXT_ROTATION_3 = "rotation";

    private static final String TEXT_INFLATE = "inflate";

    private static final String TEXT_INFLATE_2 = "inflate";

    private static final String TEXT_MIRROR = "mirror";

    private static final String TEXT_MIRROR_2 = "mirror";

    private static final String field7780 = "uv";

    private static final String field7781 = "uv";

    private static final float field7782 = 16.0F;

    private static final float field7783 = 16.0F;

    private static final float field7784 = 16.0F;

    private static final float field7785 = 16.0F;

    private static final float field7786 = 16.0F;

    private static final float field7787 = 16.0F;

    private static final String TEXT_WEST = "west";

    private static final float field7788 = -1.0F;

    private static final String TEXT_EAST = "east";

    private static final String TEXT_DOWN = "down";

    private static final float field7789 = -1.0F;

    private static final String field7790 = "up";

    private static final String TEXT_NORTH = "north";

    private static final float field7791 = -1.0F;

    private static final String TEXT_SOUTH = "south";

    private static final float field7792 = -1.0F;

    private static final String TEXT_WEST_2 = "west";

    private static final String TEXT_EAST_2 = "east";

    private static final float field7793 = -1.0F;

    private static final String TEXT_DOWN_2 = "down";

    private static final String field7794 = "up";

    private static final float field7795 = -1.0F;

    private static final String TEXT_NORTH_2 = "north";

    private static final String TEXT_SOUTH_2 = "south";

    private static final String field7796 = "uv";

    private static final String TEXT_UV_SIZE = "uv_size";

    private static final String TEXT_NORTH_3 = "north";

    private static final String TEXT_SOUTH_3 = "south";

    private static final String TEXT_EAST_3 = "east";

    private static final String TEXT_WEST_3 = "west";

    private static final String field7797 = "up";

    private static final String TEXT_DOWN_3 = "down";

    private static final String TEXT_NORTH_4 = "north";

    private static final String TEXT_SOUTH_4 = "south";

    private static final String TEXT_EAST_4 = "east";

    private static final String TEXT_WEST_4 = "west";

    private static final String field7798 = "up";

    private static final String TEXT_DOWN_4 = "down";

    public static RecoveredType281 operation2770(String text0) {
        try {
            JsonObject value1 = JsonParser.parseString(text0).getAsJsonObject();
            return operation2774(value1);
        } catch (Exception exception2) {
            System.err.println("[Cosmetics] Failed to parse Bedrock model: " + exception2);
            return null;
        }
    }

    private static float[] operation2771(JsonObject value0, String text1, float[] floatValue2) {
        if (!value0.has(text1)) {
            return floatValue2;
        } else {
            JsonArray value3 = value0.getAsJsonArray(text1);
            float[] floatValue4_4 = new float[value3.size()];
            for (int index5 = 0; index5 < value3.size(); index5++) {
                floatValue4_4[index5] = value3.get(index5).getAsFloat();
            }
            return floatValue4_4;
        }
    }

    private static RecoveredType270 operation2772(float floatValue0, float floatValue1, float floatValue2_2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, float floatValue11, float floatValue12, float floatValue13, float floatValue14, float floatValue15, String text16) {
        float floatValue17;
        float floatValue18;
        float floatValue19;
        float floatValue20;
        switch(text16) {
            case TEXT_NORTH_3:
                floatValue17 = (floatValue9 + floatValue11 + floatValue13) / floatValue14;
                floatValue18 = (floatValue10 + floatValue11) / floatValue15;
                floatValue19 = floatValue13 / floatValue14;
                floatValue20 = floatValue12 / floatValue15;
                break;
            case TEXT_SOUTH_3:
                floatValue17 = (floatValue9 + floatValue11 + floatValue13 + floatValue11) / floatValue14;
                floatValue18 = (floatValue10 + floatValue11) / floatValue15;
                floatValue19 = floatValue13 / floatValue14;
                floatValue20 = floatValue12 / floatValue15;
                break;
            case TEXT_EAST_3:
                floatValue17 = floatValue9 / floatValue14;
                floatValue18 = (floatValue10 + floatValue11) / floatValue15;
                floatValue19 = floatValue11 / floatValue14;
                floatValue20 = floatValue12 / floatValue15;
                break;
            case TEXT_WEST_3:
                floatValue17 = (floatValue9 + floatValue11 + floatValue13) / floatValue14;
                floatValue18 = (floatValue10 + floatValue11) / floatValue15;
                floatValue19 = floatValue11 / floatValue14;
                floatValue20 = floatValue12 / floatValue15;
                break;
            case field7797:
                floatValue17 = (floatValue9 + floatValue11) / floatValue14;
                floatValue18 = floatValue10 / floatValue15;
                floatValue19 = floatValue13 / floatValue14;
                floatValue20 = floatValue11 / floatValue15;
                break;
            case TEXT_DOWN_3:
                floatValue17 = (floatValue9 + floatValue11 + floatValue13) / floatValue14;
                floatValue18 = floatValue10 / floatValue15;
                floatValue19 = floatValue13 / floatValue14;
                floatValue20 = floatValue11 / floatValue15;
                break;
            default:
                floatValue17 = 0.0F;
                floatValue18 = 0.0F;
                floatValue19 = 0.0F;
                floatValue20 = 0.0F;
        }
        RecoveredType345[] value21 = operation2777(text16, floatValue0, floatValue1, floatValue2_2, floatValue3, floatValue4, floatValue5, floatValue17, floatValue18, floatValue19, floatValue20);
        return new RecoveredType270(value21, floatValue6, floatValue7, floatValue8);
    }

    private static RecoveredType300 operation2773(JsonObject value0_2, int intValue1, int intValue2) {
        float[] floatValue3_5 = operation2771(value0_2, TEXT_ORIGIN, new float[] { 0.0F, 0.0F, 0.0F });
        float[] floatValue4_5 = operation2771(value0_2, TEXT_SIZE, new float[] { 1.0F, 1.0F, 1.0F });
        float[] floatValue5_4 = operation2771(value0_2, TEXT_PIVOT_3, (float[]) floatValue3_5.clone());
        float[] floatValue6_4 = operation2771(value0_2, TEXT_ROTATION_3, new float[] { 0.0F, 0.0F, 0.0F });
        float floatValue7_4 = value0_2.has(TEXT_INFLATE) ? value0_2.get(TEXT_INFLATE_2).getAsFloat() : 0.0F;
        boolean flag8 = value0_2.has(TEXT_MIRROR) && value0_2.get(TEXT_MIRROR_2).getAsBoolean();
        RecoveredType300 value9 = new RecoveredType300(floatValue4_5[0], floatValue4_5[1], floatValue4_5[2]);
        value9.field16796 = new RecoveredType54(-floatValue5_4[0], floatValue5_4[1], floatValue5_4[2]);
        value9.field16797 = new RecoveredType54((float) Math.toRadians(-floatValue6_4[0]), (float) Math.toRadians(-floatValue6_4[1]), (float) Math.toRadians(floatValue6_4[2]));
        value9.field16798 = floatValue7_4;
        value9.field16799 = flag8;
        operation2778(value9, floatValue3_5, floatValue4_5, floatValue7_4, flag8, value0_2, intValue1, intValue2);
        return value9;
    }

    private static RecoveredType281 operation2774(JsonObject value0_3) {
        JsonArray value1_2 = value0_3.getAsJsonArray(field7778);
        if (value1_2 != null && !value1_2.isEmpty()) {
            JsonObject value2 = value1_2.get(0).getAsJsonObject();
            JsonObject value3_2 = value2.getAsJsonObject(TEXT_DESCRIPTION);
            int intValue4 = value3_2.has(TEXT_TEXTURE_WIDTH) ? value3_2.get(TEXT_TEXTURE_WIDTH_2).getAsInt() : 64;
            int intValue5 = value3_2.has(TEXT_TEXTURE_HEIGHT) ? value3_2.get(TEXT_TEXTURE_HEIGHT_2).getAsInt() : 64;
            RecoveredType281 value6 = new RecoveredType281();
            value6.field7592 = intValue4;
            value6.field7593 = intValue5;
            JsonArray value7 = value2.getAsJsonArray(TEXT_BONES);
            if (value7 != null) {
                HashMap map8 = new HashMap();
                for (JsonElement value10 : value7) {
                    JsonObject value11 = value10.getAsJsonObject();
                    RecoveredType38 value12 = operation2776(value11, intValue4, intValue5);
                    map8.put(value12.field1559, value12);
                }
                for (JsonElement value17 : value7) {
                    JsonObject value18 = value17.getAsJsonObject();
                    String text19 = value18.get(TEXT_NAME).getAsString();
                    RecoveredType38 value13 = (RecoveredType38) map8.get(text19);
                    if (value18.has(TEXT_PARENT)) {
                        String text14 = value18.get(TEXT_PARENT_2).getAsString();
                        RecoveredType38 value15 = (RecoveredType38) map8.get(text14);
                        if (value15 != null) {
                            value15.field1557.add(value13);
                            value13.field1556 = value15;
                        }
                    } else {
                        value6.field7591.add(value13);
                    }
                }
            }
            return value6;
        } else {
            System.err.println(field7779);
            return null;
        }
    }

    private static RecoveredType270 operation2775(JsonObject value0_4, String text1_2, float floatValue2_3, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7_2, float floatValue8_2, float floatValue9_2, float floatValue10_2, int intValue11, int intValue12) {
        if (!value0_4.has(text1_2)) {
            return null;
        } else {
            JsonObject value13_2 = value0_4.getAsJsonObject(text1_2);
            JsonArray value14 = value13_2.getAsJsonArray(field7796);
            JsonArray value15_2 = value13_2.getAsJsonArray(TEXT_UV_SIZE);
            float floatValue16 = value14.get(0).getAsFloat() / intValue11;
            float floatValue17_2 = value14.get(1).getAsFloat() / intValue12;
            float floatValue18_2 = value15_2.get(0).getAsFloat() / intValue11;
            float floatValue19_2 = value15_2.get(1).getAsFloat() / intValue12;
            RecoveredType345[] value20 = operation2777(text1_2, floatValue2_3, floatValue3_2, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7_2, floatValue16, floatValue17_2, floatValue18_2, floatValue19_2);
            return new RecoveredType270(value20, floatValue8_2, floatValue9_2, floatValue10_2);
        }
    }

    private static RecoveredType38 operation2776(JsonObject value0_5, int intValue1_2, int intValue2_2) {
        String text3 = value0_5.get(TEXT_NAME_2).getAsString();
        RecoveredType38 value4 = new RecoveredType38(text3);
        if (value0_5.has(TEXT_PIVOT)) {
            JsonArray value5_2 = value0_5.getAsJsonArray(TEXT_PIVOT_2);
            value4.field1561 = -value5_2.get(0).getAsFloat();
            value4.field1562 = value5_2.get(1).getAsFloat();
            value4.field1563 = value5_2.get(2).getAsFloat();
        }
        if (value0_5.has(TEXT_ROTATION)) {
            JsonArray value9_2 = value0_5.getAsJsonArray(TEXT_ROTATION_2);
            value4.setField1564((float) Math.toRadians(-value9_2.get(0).getAsFloat()));
            value4.setField1565((float) Math.toRadians(-value9_2.get(1).getAsFloat()));
            value4.setField1566((float) Math.toRadians(value9_2.get(2).getAsFloat()));
        }
        if (value0_5.has(TEXT_CUBES)) {
            for (JsonElement value6_2 : value0_5.getAsJsonArray(TEXT_CUBES_2)) {
                JsonObject value7_2 = value6_2.getAsJsonObject();
                RecoveredType300 value8 = operation2773(value7_2, intValue1_2, intValue2_2);
                value4.field1558.add(value8);
            }
        }
        return value4;
    }

    private static RecoveredType345[] operation2777(String text0_2, float floatValue1_2, float floatValue2_4, float floatValue3_3, float floatValue4_3, float floatValue5_3, float floatValue6_3, float floatValue7_3, float floatValue8_3, float floatValue9_3, float floatValue10_3) {
        RecoveredType345[] value11_2 = new RecoveredType345[4];
        float floatValue12_2 = floatValue7_3 + floatValue9_3;
        float floatValue13_2 = floatValue8_3 + floatValue10_3;
        switch(text0_2) {
            case TEXT_NORTH_4:
                value11_2[0] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue3_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue3_3, floatValue12_2, floatValue8_3);
                value11_2[2] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue3_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue3_3, floatValue7_3, floatValue13_2);
                break;
            case TEXT_SOUTH_4:
                value11_2[0] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue6_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue6_3, floatValue12_2, floatValue8_3);
                value11_2[2] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue6_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue6_3, floatValue7_3, floatValue13_2);
                break;
            case TEXT_EAST_4:
                value11_2[0] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue6_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue3_3, floatValue12_2, floatValue8_3);
                value11_2[2] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue3_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue6_3, floatValue7_3, floatValue13_2);
                break;
            case TEXT_WEST_4:
                value11_2[0] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue3_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue6_3, floatValue12_2, floatValue8_3);
                value11_2[2] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue6_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue3_3, floatValue7_3, floatValue13_2);
                break;
            case field7798:
                value11_2[0] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue3_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue1_2, floatValue5_3, floatValue6_3, floatValue7_3, floatValue13_2);
                value11_2[2] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue6_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue4_3, floatValue5_3, floatValue3_3, floatValue12_2, floatValue8_3);
                break;
            case TEXT_DOWN_4:
                value11_2[0] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue3_3, floatValue7_3, floatValue8_3);
                value11_2[1] = new RecoveredType345(floatValue4_3, floatValue2_4, floatValue6_3, floatValue7_3, floatValue13_2);
                value11_2[2] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue6_3, floatValue12_2, floatValue13_2);
                value11_2[3] = new RecoveredType345(floatValue1_2, floatValue2_4, floatValue3_3, floatValue12_2, floatValue8_3);
        }
        return value11_2;
    }

    private static void operation2778(RecoveredType300 value0_6, float[] floatValue1_3, float[] floatValue2_5, float floatValue3_4, boolean flag4, JsonObject value5, int intValue6, int intValue7) {
        float floatValue8_4 = floatValue1_3[0];
        float floatValue9_4 = floatValue1_3[1];
        float floatValue10_4 = floatValue1_3[2];
        float floatValue11_2 = floatValue2_5[0];
        float floatValue12_3 = floatValue2_5[1];
        float floatValue13_3 = floatValue2_5[2];
        floatValue8_4 -= floatValue3_4;
        floatValue9_4 -= floatValue3_4;
        floatValue10_4 -= floatValue3_4;
        floatValue11_2 += floatValue3_4 * 2.0F;
        floatValue12_3 += floatValue3_4 * 2.0F;
        floatValue13_3 += floatValue3_4 * 2.0F;
        float floatValue14_2 = 0.0F;
        float floatValue15_2 = 0.0F;
        boolean flag16 = false;
        JsonObject value17_2 = null;
        if (value5.has(field7780)) {
            JsonElement value18_2 = value5.get(field7781);
            if (value18_2.isJsonArray()) {
                JsonArray value19 = value18_2.getAsJsonArray();
                floatValue14_2 = value19.get(0).getAsFloat();
                floatValue15_2 = value19.get(1).getAsFloat();
            } else if (value18_2.isJsonObject()) {
                flag16 = true;
                value17_2 = value18_2.getAsJsonObject();
            }
        }
        float floatValue32 = -(floatValue8_4 + floatValue11_2) / field7782;
        float floatValue33 = floatValue9_4 / field7783;
        float floatValue20_2 = floatValue10_4 / field7784;
        float floatValue21 = -floatValue8_4 / field7785;
        float floatValue22 = (floatValue9_4 + floatValue12_3) / field7786;
        float floatValue23 = (floatValue10_4 + floatValue13_3) / field7787;
        if (flag16 && value17_2 != null) {
            value0_6.field16794[0] = operation2775(value17_2, TEXT_WEST, floatValue32, floatValue33, floatValue20_2, floatValue32, floatValue22, floatValue23, field7788, 0.0F, 0.0F, intValue6, intValue7);
            value0_6.field16794[1] = operation2775(value17_2, TEXT_EAST, floatValue21, floatValue33, floatValue20_2, floatValue21, floatValue22, floatValue23, 1.0F, 0.0F, 0.0F, intValue6, intValue7);
            value0_6.field16794[2] = operation2775(value17_2, TEXT_DOWN, floatValue32, floatValue33, floatValue20_2, floatValue21, floatValue33, floatValue23, 0.0F, field7789, 0.0F, intValue6, intValue7);
            value0_6.field16794[3] = operation2775(value17_2, field7790, floatValue32, floatValue22, floatValue20_2, floatValue21, floatValue22, floatValue23, 0.0F, 1.0F, 0.0F, intValue6, intValue7);
            value0_6.field16794[4] = operation2775(value17_2, TEXT_NORTH, floatValue32, floatValue33, floatValue20_2, floatValue21, floatValue22, floatValue20_2, 0.0F, 0.0F, field7791, intValue6, intValue7);
            value0_6.field16794[5] = operation2775(value17_2, TEXT_SOUTH, floatValue32, floatValue33, floatValue23, floatValue21, floatValue22, floatValue23, 0.0F, 0.0F, 1.0F, intValue6, intValue7);
        } else {
            float floatValue24 = intValue6;
            float floatValue25 = intValue7;
            value0_6.field16794[0] = operation2772(floatValue32, floatValue33, floatValue20_2, floatValue32, floatValue22, floatValue23, field7792, 0.0F, 0.0F, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, TEXT_WEST_2);
            value0_6.field16794[1] = operation2772(floatValue21, floatValue33, floatValue20_2, floatValue21, floatValue22, floatValue23, 1.0F, 0.0F, 0.0F, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, TEXT_EAST_2);
            value0_6.field16794[2] = operation2772(floatValue32, floatValue33, floatValue20_2, floatValue21, floatValue33, floatValue23, 0.0F, field7793, 0.0F, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, TEXT_DOWN_2);
            value0_6.field16794[3] = operation2772(floatValue32, floatValue22, floatValue20_2, floatValue21, floatValue22, floatValue23, 0.0F, 1.0F, 0.0F, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, field7794);
            value0_6.field16794[4] = operation2772(floatValue32, floatValue33, floatValue20_2, floatValue21, floatValue22, floatValue20_2, 0.0F, 0.0F, field7795, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, TEXT_NORTH_2);
            value0_6.field16794[5] = operation2772(floatValue32, floatValue33, floatValue23, floatValue21, floatValue22, floatValue23, 0.0F, 0.0F, 1.0F, floatValue14_2, floatValue15_2, floatValue13_3, floatValue12_3, floatValue11_2, floatValue24, floatValue25, TEXT_SOUTH_2);
        }
    }
}
