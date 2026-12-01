package client.utils;

import java.util.IdentityHashMap;
import java.util.Map.Entry;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class RecoveredType244 {

    private static final int field6800 = 25;

    private static final float[] field6801 = new float[] { 0.0F, 0.0F, 0.0F };

    private static final float[] field6802 = new float[] { 1.0F, 1.0F, 1.0F };

    private static final float[] field6803 = new float[] { 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F };

    private static final float[] field6804 = new float[3];

    private static final MatrixStack field6805 = new MatrixStack();

    private static final Vector3f field6806 = new Vector3f();

    private static final Matrix4f field6807 = new Matrix4f();

    private static final Matrix4f field6808 = new Matrix4f();

    private static final Matrix3f field6809 = new Matrix3f();

    private static final Matrix3f field6810 = new Matrix3f();

    private static int field6811;

    private static final String field6812 = "\u0000none";

    private static final IdentityHashMap<RecoveredType346, Float> field6813 = new IdentityHashMap<>();

    private static final IdentityHashMap<RecoveredType346, String> field6814 = new IdentityHashMap<>();

    private static final float field6815 = 16.0F;

    private static final float field6816 = 16.0F;

    private static final float field6817 = 16.0F;

    private static final float field6818 = 180.0F;

    private static final float field6819 = -1.0F;

    private static final float field6820 = 180.0F;

    private static final float field6821 = -1.0F;

    private static final String field6822 = "\u0000none";

    private static final float field6823 = 180.0F;

    private static void operation2443(RecoveredType38 value0, MatrixStack matrices1, VertexConsumer value2, int intValue3) {
        if (!value0.field1560) {
            matrices1.push();
            operation2446(value0, matrices1);
            for (RecoveredType300 value5_2 : value0.field1558) {
                matrices1.push();
                operation2450(value5_2, matrices1);
                operation2453(value5_2, matrices1.peek().getPositionMatrix(), matrices1.peek().getNormalMatrix(), value2, intValue3);
                matrices1.pop();
            }
            for (RecoveredType38 value7 : value0.field1557) {
                operation2443(value7, matrices1, value2, intValue3);
            }
            matrices1.pop();
        }
    }

    public static boolean operation2445(RecoveredType271 value0_2, MatrixStack matrices1_2, OrderedRenderCommandQueue value2_2, int intValue3_2, boolean flag4, boolean flag5, boolean flag6, boolean flag7, float floatValue8) {
        RecoveredType346 value9 = operation2452(value0_2, flag4, flag5, flag6, flag7, floatValue8);
        if (value9 == null) {
            return false;
        } else {
            matrices1_2.push();
            operation2454(value9, matrices1_2, true);
            RenderLayer value10 = RenderLayers.entityCutoutNoCull(value0_2.textureId());
            boolean flag11 = RecoveredType137.operation3747();
            if (flag11) {
                RecoveredType137.operation3745(value0_2.textureId());
            }
            RecoveredType300[] value12 = new RecoveredType300[value9.field17768];
            float[] floatValue13 = new float[value9.field17768 * 25];
            field6805.peek().getPositionMatrix().identity();
            field6805.peek().getNormalMatrix().identity();
            field6811 = 0;
            Matrix4f value14 = matrices1_2.peek().getPositionMatrix();
            for (RecoveredType38 value16 : value9.field17762.field7591) {
                operation2448(value16, field6805, value12, floatValue13, flag11 ? value14 : null);
            }
            int intValue17 = field6811;
            if (intValue17 > 0) {
                value2_2.submitCustom(matrices1_2, value10, (value4x, value5x) -> operation2449(value12, floatValue13, intValue17, value4x.getPositionMatrix(), value4x.getNormalMatrix(), value5x, intValue3_2));
            }
            matrices1_2.pop();
            return true;
        }
    }

    private RecoveredType244() {
    }

    private static void operation2446(RecoveredType38 value0_3, MatrixStack matrices1_3) {
        RecoveredType263.operation2624(value0_3, matrices1_3);
        RecoveredType263.operation2620(value0_3, matrices1_3);
        RecoveredType263.operation2621(value0_3, matrices1_3);
        RecoveredType263.operation2618(value0_3, matrices1_3);
        RecoveredType263.operation2619(value0_3, matrices1_3);
    }

    public static boolean operation2447(RecoveredType271 value0_4, MatrixStack matrices1_4, VertexConsumerProvider value2_3, int intValue3_3, boolean flag4_2, boolean flag5_2, boolean flag6_2, boolean flag7_2, float floatValue8_2) {
        RecoveredType346 value9_2 = operation2452(value0_4, flag4_2, flag5_2, flag6_2, flag7_2, floatValue8_2);
        if (value9_2 == null) {
            return false;
        } else {
            matrices1_4.push();
            operation2454(value9_2, matrices1_4, false);
            if (!value9_2.field17762.field7591.isEmpty()) {
                RecoveredType38 value10_2 = value9_2.field17762.field7591.get(0);
                float floatValue11 = value10_2.getField1561() / field6815;
                float floatValue12 = value10_2.getField1562() / field6816;
                float floatValue13_2 = value10_2.getField1563() / field6817;
                matrices1_4.translate(floatValue11, floatValue12, floatValue13_2);
                matrices1_4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(field6818));
                matrices1_4.scale(1.0F, field6819, 1.0F);
                matrices1_4.translate(-floatValue11, -floatValue12, -floatValue13_2);
            } else {
                matrices1_4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(field6820));
                matrices1_4.scale(1.0F, field6821, 1.0F);
            }
            VertexConsumer value17 = value2_3.getBuffer(RenderLayers.entityCutoutNoCull(value0_4.textureId()));
            try {
                for (RecoveredType38 value19 : value9_2.field17762.field7591) {
                    operation2443(value19, matrices1_4, value17, intValue3_3);
                }
            } finally {
                matrices1_4.pop();
            }
            return true;
        }
    }

    private static void operation2448(RecoveredType38 value0_5, MatrixStack matrices1_5, RecoveredType300[] value2_4, float[] floatValue3, Matrix4f value4) {
        if (!value0_5.field1560) {
            matrices1_5.push();
            operation2446(value0_5, matrices1_5);
            for (RecoveredType300 value6 : value0_5.field1558) {
                matrices1_5.push();
                operation2450(value6, matrices1_5);
                int index7 = field6811++;
                value2_4[index7] = value6;
                matrices1_5.peek().getPositionMatrix().get(floatValue3, index7 * 25);
                matrices1_5.peek().getNormalMatrix().get(floatValue3, index7 * 25 + 16);
                if (value4 != null) {
                    RecoveredType137.operation3739(value6, field6807.set(value4).mul(matrices1_5.peek().getPositionMatrix()));
                }
                matrices1_5.pop();
            }
            for (RecoveredType38 value9_3 : value0_5.field1557) {
                operation2448(value9_3, matrices1_5, value2_4, floatValue3, value4);
            }
            matrices1_5.pop();
        }
    }

    private static void operation2449(RecoveredType300[] value0_6, float[] floatValue1, int intValue2, Matrix4f value3, Matrix3f value4_2, VertexConsumer value5, int intValue6) {
        for (int index7_2 = 0; index7_2 < intValue2; index7_2++) {
            int index8 = index7_2 * 25;
            field6807.set(value3).mul(field6808.set(floatValue1, index8));
            field6809.set(value4_2).mul(field6810.set(floatValue1, index8 + 16));
            operation2453(value0_6[index7_2], field6807, field6809, value5, intValue6);
        }
    }

    private static void operation2450(RecoveredType300 value0_7, MatrixStack matrices1_6) {
        RecoveredType263.operation2616(value0_7, matrices1_6);
        RecoveredType263.operation2617(value0_7, matrices1_6);
        RecoveredType263.operation2623(value0_7, matrices1_6);
    }

    static void operation2451(RecoveredType346 value0_8, RecoveredType346.NestedType630 value1, float floatValue2) {
        float floatValue3_2 = value1.field17770 ? floatValue2 % value1.field17771 : Math.min(floatValue2, value1.field17771);
        for (Entry entry5 : value1.field17772.entrySet()) {
            RecoveredType38 value6_2 = value0_8.operation5110((String) entry5.getKey());
            if (value6_2 != null) {
                float[] floatValue7 = value0_8.field17764.get(entry5.getKey());
                if (floatValue7 == null) {
                    floatValue7 = field6803;
                }
                RecoveredType346.NestedType629 value8 = (RecoveredType346.NestedType629) entry5.getValue();
                if (!value8.field17774.operation5114()) {
                    float[] floatValue9 = value8.field17774.operation5116(floatValue3_2, field6801, field6804);
                    value6_2.setField1564(floatValue7[0] + (float) Math.toRadians(-floatValue9[0]));
                    value6_2.setField1565(floatValue7[1] + (float) Math.toRadians(-floatValue9[1]));
                    value6_2.setField1566(floatValue7[2] + (float) Math.toRadians(floatValue9[2]));
                }
                if (!value8.field17775.operation5114()) {
                    float[] floatValue10 = value8.field17775.operation5116(floatValue3_2, field6801, field6804);
                    value6_2.setField1567(floatValue7[3] + floatValue10[0]);
                    value6_2.setField1568(floatValue7[4] + floatValue10[1]);
                    value6_2.setField1569(floatValue7[5] + floatValue10[2]);
                }
                if (!value8.field17776.operation5114()) {
                    float[] floatValue11_2 = value8.field17776.operation5116(floatValue3_2, field6802, field6804);
                    value6_2.setField1570(floatValue7[6] * floatValue11_2[0]);
                    value6_2.setField1571(floatValue7[7] * floatValue11_2[1]);
                    value6_2.setField1572(floatValue7[8] * floatValue11_2[2]);
                }
            }
        }
    }

    private static RecoveredType346 operation2452(RecoveredType271 value0_9, boolean flag1, boolean flag2, boolean flag3, boolean flag4_3, float floatValue5) {
        RecoveredType346 value6_3 = RecoveredType64.operation1318(value0_9);
        if (value6_3 != null && value0_9.textureId() != null) {
            String text7 = value6_3.operation5106(flag1, flag2, flag3, flag4_3);
            String text8 = text7 == null ? field6822 : text7;
            Float value9_4 = field6813.get(value6_3);
            if (value9_4 != null && value9_4 == floatValue5 && text8.equals(field6814.get(value6_3))) {
                return value6_3;
            } else {
                value6_3.operation5112();
                if (text7 != null) {
                    RecoveredType346.NestedType630 value10_3 = value6_3.field17763.get(text7);
                    if (value10_3 != null) {
                        operation2451(value6_3, value10_3, floatValue5);
                    }
                }
                if (field6813.size() > 64) {
                    field6813.clear();
                    field6814.clear();
                }
                field6813.put(value6_3, floatValue5);
                field6814.put(value6_3, text8);
                return value6_3;
            }
        } else {
            return null;
        }
    }

    private static void operation2453(RecoveredType300 value0_10, Matrix4f value1_2, Matrix3f value2_5, VertexConsumer value3_2, int intValue4) {
        for (RecoveredType270 value8_2 : value0_10.field16794) {
            if (value8_2 != null) {
                Vector3f position9 = field6806.set(value8_2.field7383.getField2420(), value8_2.field7383.getField2421(), value8_2.field7383.getField2422());
                value2_5.transform(position9);
                float floatValue10_2 = position9.x();
                float floatValue11_3 = position9.y();
                float floatValue12_2 = position9.z();
                if ((value0_10.field16795.getField2421() == 0.0F || value0_10.field16795.getField2422() == 0.0F) && floatValue10_2 < 0.0F) {
                    floatValue10_2 = -floatValue10_2;
                }
                if ((value0_10.field16795.getField2420() == 0.0F || value0_10.field16795.getField2422() == 0.0F) && floatValue11_3 < 0.0F) {
                    floatValue11_3 = -floatValue11_3;
                }
                if ((value0_10.field16795.getField2420() == 0.0F || value0_10.field16795.getField2421() == 0.0F) && floatValue12_2 < 0.0F) {
                    floatValue12_2 = -floatValue12_2;
                }
                for (RecoveredType345 value16_2 : value8_2.field7382) {
                    value3_2.vertex(value1_2, value16_2.field17804.getField2420(), value16_2.field17804.getField2421(), value16_2.field17804.getField2422()).color(255, 255, 255, 255).texture(value16_2.field17805, value16_2.field17806).overlay(OverlayTexture.DEFAULT_UV).light(intValue4).normal(floatValue10_2, floatValue11_3, floatValue12_2);
                }
            }
        }
    }

    private static void operation2454(RecoveredType346 value0_11, MatrixStack matrices1_7, boolean flag2_2) {
        matrices1_7.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(field6823));
        if (flag2_2) {
            matrices1_7.translate(value0_11.field17756, value0_11.field17757, value0_11.field17758);
        }
        if (value0_11.field17759 != 0.0F) {
            matrices1_7.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(value0_11.field17759));
        }
        if (value0_11.field17760 != 0.0F) {
            matrices1_7.multiply(RotationAxis.POSITIVE_X.rotationDegrees(value0_11.field17760));
        }
        if (value0_11.field17761 != 0.0F) {
            matrices1_7.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(value0_11.field17761));
        }
        matrices1_7.scale(value0_11.field17755, value0_11.field17755, value0_11.field17755);
    }
}
