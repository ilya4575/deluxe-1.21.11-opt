package client.utils;

import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class RecoveredType263 {

    private static final Vector3f field7346 = new Vector3f(1.0F, 0.0F, 0.0F);

    private static final Vector3f field7347 = new Vector3f(0.0F, 1.0F, 0.0F);

    private static final Vector3f field7348 = new Vector3f(0.0F, 0.0F, 1.0F);

    private static final Quaternionf field7349 = new Quaternionf();

    private static final float field7350 = 16.0F;

    private static final float field7351 = 16.0F;

    private static final float field7352 = 16.0F;

    private static final float field7353 = 16.0F;

    private static final float field7354 = 16.0F;

    private static final float field7355 = 16.0F;

    private static final float field7356 = 16.0F;

    private static final float field7357 = 16.0F;

    private static final float field7358 = 16.0F;

    private static final float field7359 = 16.0F;

    private static final float field7360 = 16.0F;

    private static final float field7361 = 16.0F;

    private static final float field7362 = 16.0F;

    private static final float field7363 = 16.0F;

    private static final float field7364 = 16.0F;

    public static void operation2616(RecoveredType300 value0, MatrixStack matrices1) {
        matrices1.translate(value0.field16796.getField2420() / field7359, value0.field16796.getField2421() / field7360, value0.field16796.getField2422() / field7361);
    }

    public static void operation2617(RecoveredType300 value0_2, MatrixStack matrices1_2) {
        if (value0_2.field16797.getField2422() != 0.0F) {
            matrices1_2.multiply(operation2622(field7348, value0_2.field16797.getField2422()));
        }
        if (value0_2.field16797.getField2421() != 0.0F) {
            matrices1_2.multiply(operation2622(field7347, value0_2.field16797.getField2421()));
        }
        if (value0_2.field16797.getField2420() != 0.0F) {
            matrices1_2.multiply(operation2622(field7346, value0_2.field16797.getField2420()));
        }
    }

    public static void operation2618(RecoveredType38 value0_3, MatrixStack matrices1_3) {
        matrices1_3.scale(value0_3.getField1570(), value0_3.getField1571(), value0_3.getField1572());
    }

    public static void operation2619(RecoveredType38 value0_4, MatrixStack matrices1_4) {
        matrices1_4.translate(-value0_4.getField1561() / field7356, -value0_4.getField1562() / field7357, -value0_4.getField1563() / field7358);
    }

    public static void operation2620(RecoveredType38 value0_5, MatrixStack matrices1_5) {
        matrices1_5.translate(value0_5.getField1561() / field7353, value0_5.getField1562() / field7354, value0_5.getField1563() / field7355);
    }

    public static void operation2621(RecoveredType38 value0_6, MatrixStack matrices1_6) {
        if (value0_6.getField1566() != 0.0F) {
            matrices1_6.multiply(operation2622(field7348, value0_6.getField1566()));
        }
        if (value0_6.getField1565() != 0.0F) {
            matrices1_6.multiply(operation2622(field7347, value0_6.getField1565()));
        }
        if (value0_6.getField1564() != 0.0F) {
            matrices1_6.multiply(operation2622(field7346, value0_6.getField1564()));
        }
    }

    private static Quaternionf operation2622(Vector3f position0, float floatValue1) {
        float floatValue2 = (float) Math.sin(floatValue1 / 2.0F);
        return field7349.set(position0.x() * floatValue2, position0.y() * floatValue2, position0.z() * floatValue2, (float) Math.cos(floatValue1 / 2.0F));
    }

    public static void operation2623(RecoveredType300 value0_7, MatrixStack matrices1_7) {
        matrices1_7.translate(-value0_7.field16796.getField2420() / field7362, -value0_7.field16796.getField2421() / field7363, -value0_7.field16796.getField2422() / field7364);
    }

    public static void operation2624(RecoveredType38 value0_8, MatrixStack matrices1_8) {
        matrices1_8.translate(-value0_8.getField1567() / field7350, value0_8.getField1568() / field7351, value0_8.getField1569() / field7352);
    }

    public static Quaternionf operation2625(Vector3f position0_2, float floatValue1_2) {
        float floatValue2_2 = (float) Math.sin(floatValue1_2 / 2.0F);
        float floatValue3 = position0_2.x() * floatValue2_2;
        float floatValue4 = position0_2.y() * floatValue2_2;
        float floatValue5 = position0_2.z() * floatValue2_2;
        float floatValue6 = (float) Math.cos(floatValue1_2 / 2.0F);
        return new Quaternionf(floatValue3, floatValue4, floatValue5, floatValue6);
    }
}
