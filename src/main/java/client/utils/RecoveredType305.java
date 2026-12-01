package client.utils;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class RecoveredType305 implements MinecraftAccess {

    private static final Matrix4f field7902 = new Matrix4f();

    private static final Matrix4f field7903 = new Matrix4f();

    private static final Matrix4f field7904 = new Matrix4f();

    private static final FrustumIntersection field7905 = new FrustumIntersection();

    private static final Vector4f field7906 = new Vector4f();

    private static final float field7907 = 0.05F;

    private static final float field7908 = 0.5F;

    private static final float field7909 = 0.5F;

    private static final float field7910 = 0.5F;

    private static final float field7911 = 0.5F;

    private static final float field7912 = 0.25F;

    private static final float field7913 = 1.25F;

    private static final float field7914 = 0.25F;

    private static final float field7915 = 1.25F;

    private static final float field7916 = 0.05F;

    private static final float field7917 = 0.5F;

    private static final float field7918 = 0.5F;

    private static final float field7919 = 0.5F;

    private static final float field7920 = 0.5F;

    private static final float field7921 = 0.25F;

    private static final float field7922 = 1.25F;

    private static final float field7923 = 0.25F;

    private static final float field7924 = 1.25F;

    private static final float field7925 = Float.MAX_VALUE;

    private static final float field7926 = Float.MAX_VALUE;

    private static final float field7927 = -Float.MAX_VALUE;

    private static final float field7928 = -Float.MAX_VALUE;

    private static final float field7929 = 0.05F;

    private static final float field7930 = 0.5F;

    private static final float field7931 = 0.5F;

    private static final float field7932 = 0.5F;

    private static final float field7933 = 0.5F;

    private static final float field7934 = 0.5F;

    private static final float field7935 = 0.5F;

    private static final float field7936 = 0.5F;

    private static final float field7937 = 0.5F;

    public static boolean operation2800(Vec3d position0, float floatValue1, float floatValue2) {
        if (DELUXE_CLIENT.gameRenderer == null) {
            return false;
        } else {
            Vec3d position3 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            field7906.set((float) (position0.x - position3.x), (float) (position0.y - position3.y), (float) (position0.z - position3.z), 1.0F);
            field7904.transform(field7906);
            if (field7906.w <= field7916) {
                return false;
            } else {
                float floatValue4 = (field7906.x / field7906.w * field7917 + field7918) * floatValue1;
                float floatValue5 = (field7919 - field7906.y / field7906.w * field7920) * floatValue2;
                return !(floatValue4 < -floatValue1 * field7921) && !(floatValue4 > floatValue1 * field7922) && !(floatValue5 < -floatValue2 * field7923) && !(floatValue5 > floatValue2 * field7924);
            }
        }
    }

    public static void operation2801(Matrix4f value0, Matrix4f value1) {
        field7902.set(value0);
        field7903.set(value1);
        field7904.set(value1).mul(value0);
        field7905.set(field7904);
    }

    public static Vec3d operation2802(Vec3d position0_2, float floatValue1_2, float floatValue2_2) {
        if (DELUXE_CLIENT.gameRenderer == null) {
            return null;
        } else {
            Vec3d position3_2 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            Vector4f value4 = field7904.transform(new Vector4f((float) (position0_2.x - position3_2.x), (float) (position0_2.y - position3_2.y), (float) (position0_2.z - position3_2.z), 1.0F));
            return value4.w <= field7907 ? null : new Vec3d((value4.x / value4.w * field7908 + field7909) * floatValue1_2, (field7910 - value4.y / value4.w * field7911) * floatValue2_2, value4.w);
        }
    }

    public static Matrix4f getField7902() {
        return field7902;
    }

    public static Matrix4f getField7903() {
        return field7903;
    }

    public static Vector4f operation2805(Box value0_2, float floatValue1_3, float floatValue2_3) {
        if (DELUXE_CLIENT.gameRenderer == null) {
            return null;
        } else {
            float floatValue3 = field7925;
            float floatValue4_2 = field7926;
            float floatValue5_2 = field7927;
            float floatValue6_2 = field7928;
            boolean flag7 = false;
            Vec3d position8 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            Vector4f value9 = new Vector4f();
            for (int index10 = 0; index10 < 8; index10++) {
                value9.set((float) ((index10 & 1) == 0 ? value0_2.minX : value0_2.maxX) - (float) position8.x, (float) ((index10 & 2) == 0 ? value0_2.minY : value0_2.maxY) - (float) position8.y, (float) ((index10 & 4) == 0 ? value0_2.minZ : value0_2.maxZ) - (float) position8.z, 1.0F);
                field7904.transform(value9);
                if (!(value9.w <= field7929)) {
                    flag7 = true;
                    floatValue3 = Math.min(floatValue3, (value9.x / value9.w * field7930 + field7931) * floatValue1_3);
                    floatValue5_2 = Math.max(floatValue5_2, (value9.x / value9.w * field7932 + field7933) * floatValue1_3);
                    floatValue4_2 = Math.min(floatValue4_2, (field7934 - value9.y / value9.w * field7935) * floatValue2_3);
                    floatValue6_2 = Math.max(floatValue6_2, (field7936 - value9.y / value9.w * field7937) * floatValue2_3);
                }
            }
            return flag7 ? new Vector4f(floatValue3, floatValue4_2, floatValue5_2 - floatValue3, floatValue6_2 - floatValue4_2) : null;
        }
    }

    public static Vec3d operation2806(Vec3d position0_3, float floatValue1_4, float floatValue2_4) {
        Vec3d position3_3 = operation2802(position0_3, floatValue1_4, floatValue2_4);
        return position3_3 != null && !(position3_3.x < -floatValue1_4 * field7912) && !(position3_3.x > floatValue1_4 * field7913) && !(position3_3.y < -floatValue2_4 * field7914) && !(position3_3.y > floatValue2_4 * field7915) ? position3_3 : null;
    }

    public static boolean operation2807(Box value0_3) {
        if (DELUXE_CLIENT.gameRenderer == null) {
            return true;
        } else {
            Vec3d position1 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            return field7905.testAab((float) (value0_3.minX - position1.x), (float) (value0_3.minY - position1.y), (float) (value0_3.minZ - position1.z), (float) (value0_3.maxX - position1.x), (float) (value0_3.maxY - position1.y), (float) (value0_3.maxZ - position1.z));
        }
    }

    public static boolean operation2808(double doubleValue0, double doubleValue2, double doubleValue4, float floatValue6) {
        if (DELUXE_CLIENT.gameRenderer == null) {
            return true;
        } else {
            Vec3d position7 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            return field7905.testSphere((float) (doubleValue0 - position7.x), (float) (doubleValue2 - position7.y), (float) (doubleValue4 - position7.z), floatValue6);
        }
    }
}
