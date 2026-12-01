package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;

public final class RecoveredType44 {

    private static boolean field2076;

    private static boolean field2077;

    private static float field2078;

    private static float field2079;

    private static long field2080;

    private static long field2081 = System.currentTimeMillis();

    private static int field2082;

    private static DrawContext field2083;

    private static final float field2084 = 180.0F;

    private static final float field2085 = 120.0F;

    private static final double field2086 = 3.0;

    private static final long field2087 = 1000L;

    private static final float field2088 = 0.01F;

    public static float getField2078() {
        return field2078;
    }

    public static int getField2082() {
        return field2082;
    }

    public static void operation1128(float floatValue0, float floatValue1, float floatValue2) {
        operation1129(floatValue0, floatValue1, 1.0F);
    }

    public static void operation1129(float floatValue0_2, float floatValue1_2, float floatValue2_2) {
        operation1136(floatValue0_2, floatValue1_2, floatValue2_2, floatValue2_2);
    }

    public static void setField2083(DrawContext drawContext0) {
        field2083 = drawContext0;
    }

    static void operation1131(MinecraftClient client0, float floatValue1_3) {
        field2076 = client0.currentScreen instanceof ChatScreen;
        long timestamp2 = System.currentTimeMillis();
        if (field2076 != field2077) {
            field2079 = field2078;
            field2080 = timestamp2;
            field2077 = field2076;
        }
        float floatValue4 = Math.min(1.0F, (float) (timestamp2 - field2080) / (field2076 ? field2084 : field2085));
        field2078 = field2079 + ((field2076 ? 1.0F : 0.0F) - field2079) * (1.0F - (float) Math.pow(1.0F - floatValue4, field2086));
        if (timestamp2 - field2081 >= field2087) {
            field2081 = timestamp2;
            field2082++;
        }
    }

    private RecoveredType44() {
    }

    public static boolean operation1132() {
        return field2078 > field2088;
    }

    public static DrawContext getField2083() {
        return field2083;
    }

    public static void operation1134() {
        if (field2083 != null) {
            field2083.getMatrices().popMatrix();
        }
    }

    public static boolean isField2076() {
        return field2076;
    }

    public static void operation1136(float floatValue0_3, float floatValue1_4, float floatValue2_3, float floatValue3) {
        if (field2083 != null) {
            float floatValue4_2 = RecoveredType70.operation3209(floatValue0_3);
            float floatValue5 = RecoveredType70.operation3209(floatValue1_4);
            field2083.getMatrices().pushMatrix();
            field2083.getMatrices().translate(floatValue4_2, floatValue5);
            field2083.getMatrices().scale(floatValue2_3, floatValue3);
            field2083.getMatrices().translate(-floatValue4_2, -floatValue5);
        }
    }
}
