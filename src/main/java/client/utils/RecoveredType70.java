package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import org.joml.Matrix3x2f;

public final class RecoveredType70 {

    private static final float field9636 = 2.0F;

    private static final Matrix3x2f field9637 = new Matrix3x2f();

    public static int operation3202() {
        MinecraftClient client0 = MinecraftClient.getInstance();
        if (client0 == null) {
            return 1;
        } else {
            Window value1 = client0.getWindow();
            return value1 == null ? 1 : Math.max(1, value1.getScaleFactor());
        }
    }

    public static float operation3203() {
        return 2.0F;
    }

    public static Matrix3x2f operation3204(DrawContext drawContext0) {
        Matrix3x2f value1_2 = field9637.set(drawContext0.getMatrices());
        operation3205(value1_2);
        return value1_2;
    }

    public static void operation3205(Matrix3x2f value0) {
        float floatValue1 = operation3208();
        if (floatValue1 != 1.0F) {
            value0.scale(floatValue1);
        }
    }

    public static int operation3206(float floatValue0) {
        return Math.round(operation3209(floatValue0));
    }

    public static float operation3207() {
        MinecraftClient client0_2 = MinecraftClient.getInstance();
        if (client0_2 == null) {
            return 0.0F;
        } else {
            Window value1_3 = client0_2.getWindow();
            return value1_3 == null ? 0.0F : value1_3.getFramebufferHeight();
        }
    }

    private RecoveredType70() {
    }

    public static float operation3208() {
        return 2.0F / operation3202();
    }

    public static float operation3209(float floatValue0_2) {
        return floatValue0_2 * operation3208();
    }
}
