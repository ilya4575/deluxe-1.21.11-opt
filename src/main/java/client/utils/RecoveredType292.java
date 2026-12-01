package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.Window;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public final class RecoveredType292 {

    private static final float field16509 = 16.0F;

    private static final float field16510 = 0.65F;

    private static final float field16511 = 0.8F;

    private static final float field16512 = 5.0E-4F;

    private static final float field16513 = 255.0F;

    private static final float field16514 = -0.5F;

    private static final float field16515 = 0.5F;

    private static final int field16516 = 16777215;

    private static final float field16517 = 16.0F;

    private static float operation4892(float floatValue0) {
        return Math.round(floatValue0 * 2.0F) / 2.0F;
    }

    public static void operation4893(float floatValue0_2, float floatValue1, float floatValue2, float floatValue3, int intValue4, float floatValue5, RecoveredType249 value6) {
        RecoveredType306.operation4960(operation4904(), operation4901(), floatValue0_2, floatValue1, floatValue2, floatValue3, value6, 0.0F, 0.0F, floatValue5, intValue4, intValue4, intValue4, intValue4, 0);
    }

    static int operation4894(int intValue0, float floatValue1_2) {
        int intValue2 = Math.round((intValue0 >>> 24 & 0xFF) * MathHelper.clamp(floatValue1_2, 0.0F, 1.0F));
        return intValue2 << 24 | intValue0 & field16516;
    }

    static short operation4895(float floatValue0_3, boolean flag1) {
        int intValue2_2 = MathHelper.clamp(Math.round(Math.max(0.0F, floatValue0_3) * field16517), 0, 32767);
        return (short) (flag1 ? -intValue2_2 : intValue2_2);
    }

    public static void operation4896(float floatValue0_4, float floatValue1_3, float floatValue2_2, float floatValue3_2, float floatValue4, int intValue5, float floatValue6, RecoveredType249 value7) {
        RecoveredType306.operation4960(operation4904(), operation4901(), floatValue0_4, floatValue1_3, floatValue2_2, floatValue3_2, value7, 0.0F, floatValue4, floatValue6, intValue5, intValue5, intValue5, intValue5, 4);
    }

    public static void operation4897(RecoveredType292.NestedType603 value0, float floatValue1_4, float floatValue2_3, float floatValue3_3, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7, int intValue8, float floatValue9, float floatValue10) {
        TextureSetup set11 = RecoveredType65.INSTANCE.operation1437(value0.ordinal(), false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        if (set11 == null) {
            RecoveredType200.operation4278(operation4904(), null, operation4901(), floatValue1_4, floatValue2_3, floatValue3_3, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7, intValue8, floatValue10 * floatValue9, 1.0F);
        } else {
            RecoveredType200.operation4278(operation4904(), set11, operation4901(), floatValue1_4, floatValue2_3, floatValue3_3, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7, intValue8, floatValue10, floatValue9);
        }
    }

    static ScreenRect operation4898(Matrix3x2f value0_2, ScreenRect value1, float floatValue2_4, float floatValue3_4, float floatValue4_3, float floatValue5_3) {
        ScreenRect value6_4 = new ScreenRect(Math.round(floatValue2_4), Math.round(floatValue3_4), Math.max(1, Math.round(floatValue4_3)), Math.max(1, Math.round(floatValue5_3))).transformEachVertex(value0_2);
        return value1 == null ? value6_4 : value1.intersection(value6_4);
    }

    public static void operation4899(float floatValue0_5, float floatValue1_5, float floatValue2_5, float floatValue3_5, float floatValue4_4, RecoveredType249 value5, RecoveredType292.NestedType603 value6_2, boolean flag7) {
        operation4902(operation4901(), floatValue0_5, floatValue1_5, floatValue2_5, floatValue3_5, -1, 0.0F, floatValue4_4, value5, value6_2, flag7);
    }

    public static void operation4900(float floatValue0_6, float floatValue1_6, float floatValue2_6, float floatValue3_6, float floatValue4_5, float floatValue5_4, float floatValue6_3, int intValue7, float floatValue8) {
        RecoveredType200.operation4278(operation4904(), null, operation4901(), floatValue0_6, floatValue1_6, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_4, floatValue6_3, intValue7, floatValue8, 1.0F);
    }

    private static Matrix3x2f operation4901() {
        DrawContext drawContext0 = operation4904();
        return drawContext0 == null ? new Matrix3x2f() : new Matrix3x2f(RecoveredType70.operation3204(drawContext0));
    }

    private static void operation4902(Matrix3x2f value0_3, float floatValue1_7, float floatValue2_7, float floatValue3_7, float floatValue4_6, int intValue5_2, float floatValue6_4, float floatValue7_2, RecoveredType249 value8, RecoveredType292.NestedType603 value9, boolean flag10) {
        TextureSetup set11_2 = operation4908(value0_3, floatValue1_7, floatValue2_7, floatValue3_7, floatValue4_6, 0.0F, value8, value9, flag10);
        if (set11_2 != null) {
            RecoveredType273.operation2629(operation4904(), set11_2, value0_3, floatValue1_7, floatValue2_7, floatValue3_7, floatValue4_6, 0.0F, 0.0F, 1.0F, 1.0F, value8, floatValue6_4, field16514, field16515, floatValue7_2, intValue5_2, intValue5_2, 3, flag10);
        }
    }

    public static void operation4903(float floatValue0_7, float floatValue1_8, float floatValue2_8, float floatValue3_8, int intValue4_2, int intValue5_3, int intValue6, int intValue7_2, float floatValue8_2, RecoveredType249 value9_2) {
        RecoveredType306.operation4960(operation4904(), operation4901(), floatValue0_7, floatValue1_8, floatValue2_8, floatValue3_8, value9_2, 0.0F, 0.0F, floatValue8_2, intValue7_2, intValue6, intValue4_2, intValue5_3, 0);
    }

    private static DrawContext operation4904() {
        return RecoveredType44.getField2083();
    }

    public static void operation4905(float floatValue0_8, float floatValue1_9, float floatValue2_9, float floatValue3_9, float floatValue4_7, int intValue5_4, float floatValue6_5, RecoveredType249 value7_2) {
        RecoveredType306.operation4960(operation4904(), operation4901(), floatValue0_8 - floatValue4_7, floatValue1_9 - floatValue4_7, floatValue2_9 + floatValue4_7 * 2.0F, floatValue3_9 + floatValue4_7 * 2.0F, value7_2, floatValue4_7, 0.0F, floatValue6_5, intValue5_4, intValue5_4, intValue5_4, intValue5_4, 1);
    }

    private RecoveredType292() {
    }

    public static void operation4906(RecoveredType292.NestedType603 value0_4, float floatValue1_10, float floatValue2_10, float floatValue3_10, float floatValue4_8, float floatValue5_5, float floatValue6_6, float floatValue7_3, float floatValue8_3, int intValue9, float floatValue10_2, float floatValue11) {
        TextureSetup set12 = RecoveredType65.INSTANCE.operation1437(value0_4.ordinal(), false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        if (set12 == null) {
            RecoveredType200.operation4279(operation4904(), null, operation4901(), floatValue1_10, floatValue2_10, floatValue3_10, floatValue4_8, floatValue5_5, floatValue6_6, floatValue7_3, floatValue8_3, intValue9, floatValue11 * floatValue10_2, 1.0F);
        } else {
            RecoveredType200.operation4279(operation4904(), set12, operation4901(), floatValue1_10, floatValue2_10, floatValue3_10, floatValue4_8, floatValue5_5, floatValue6_6, floatValue7_3, floatValue8_3, intValue9, floatValue11, floatValue10_2);
        }
    }

    public static void operation4907(RecoveredType292.NestedType603 value0_5, boolean flag1_2, float floatValue2_11, float floatValue3_11, float floatValue4_9, float floatValue5_6, float floatValue6_7, RecoveredType249 value7_3, int intValue8_2, float floatValue9_2, int intValue10) {
        floatValue2_11 = operation4892(floatValue2_11);
        floatValue3_11 = operation4892(floatValue3_11);
        floatValue4_9 = operation4892(floatValue4_9);
        floatValue5_6 = operation4892(floatValue5_6);
        float floatValue11_2 = value7_3.operation2457() * field16510;
        float floatValue12 = floatValue6_7 * floatValue6_7 * field16511;
        Matrix3x2f value13 = operation4901();
        if (!(floatValue11_2 <= 0.0F) && !(floatValue12 <= field16512)) {
            TextureSetup set14 = operation4908(value13, floatValue2_11, floatValue3_11, floatValue4_9, floatValue5_6, 0.0F, value7_3, value0_5, flag1_2);
            TextureSetup set15 = RecoveredType139.operation1804(RecoveredType189.field12300);
            if (set14 != null && set14.texure0() != null && set15 != null) {
                TextureSetup set16 = TextureSetup.of(set14.texure0(), set14.sampler0(), set15.texure0(), set15.sampler0());
                float floatValue17 = (intValue10 >>> 24 & 0xFF) / field16513 * floatValue12;
                RecoveredType168.operation3944(operation4904(), set16, value13, floatValue2_11 - floatValue11_2, floatValue3_11 - floatValue11_2, floatValue4_9 + floatValue11_2 * 2.0F, floatValue5_6 + floatValue11_2 * 2.0F, value7_3, floatValue11_2, intValue8_2, floatValue6_7, floatValue9_2, intValue10, floatValue17, flag1_2);
            }
        } else {
            operation4902(value13, floatValue2_11, floatValue3_11, floatValue4_9, floatValue5_6, intValue8_2, floatValue9_2, floatValue6_7, value7_3, value0_5, flag1_2);
        }
    }

    private static TextureSetup operation4908(Matrix3x2f value0_6, float floatValue1_11, float floatValue2_12, float floatValue3_12, float floatValue4_10, float floatValue5_7, RecoveredType249 value6_3, RecoveredType292.NestedType603 value7_4, boolean flag8) {
        float floatValue9_3 = 0.0F;
        float floatValue10_3 = 0.0F;
        float floatValue11_3 = 0.0F;
        float floatValue12_2 = 0.0F;
        float floatValue13 = 0.0F;
        if (flag8) {
            float floatValue14 = floatValue1_11 - floatValue5_7;
            float floatValue15 = floatValue2_12 - floatValue5_7;
            float floatValue16 = floatValue3_12 + floatValue5_7 * 2.0F;
            float floatValue17_2 = floatValue4_10 + floatValue5_7 * 2.0F;
            Vector2f vector18 = value0_6.transformPosition(floatValue14, floatValue15, new Vector2f());
            Vector2f vector19 = value0_6.transformPosition(floatValue14 + floatValue16, floatValue15 + floatValue17_2, new Vector2f());
            float floatValue20 = Math.min(vector18.x, vector19.x);
            float floatValue21 = Math.min(vector18.y, vector19.y);
            float floatValue22 = Math.max(vector18.x, vector19.x);
            float floatValue23 = Math.max(vector18.y, vector19.y);
            Window value24 = MinecraftClient.getInstance().getWindow();
            float floatValue25 = value24.getScaleFactor();
            float floatValue26 = floatValue25 <= 0.0F ? value24.getScaledWidth() : value24.getFramebufferWidth() / floatValue25;
            float floatValue27 = floatValue25 <= 0.0F ? value24.getScaledHeight() : value24.getFramebufferHeight() / floatValue25;
            floatValue9_3 = floatValue20 / floatValue26;
            floatValue11_3 = floatValue22 / floatValue26;
            floatValue10_3 = 1.0F - floatValue23 / floatValue27;
            floatValue12_2 = 1.0F - floatValue21 / floatValue27;
            floatValue13 = value6_3.operation2457() * floatValue25 * value0_6.m00();
        }
        return RecoveredType65.INSTANCE.operation1437(value7_4.ordinal(), flag8, floatValue9_3, floatValue10_3, floatValue11_3, floatValue12_2, floatValue13);
    }

    public static enum NestedType603 {

        LOW, MIDDLE, MAX
    }
}
