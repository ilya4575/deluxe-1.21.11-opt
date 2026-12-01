package client.utils;

import client.modules.render.Tags;
import java.util.ArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class RecoveredType137 {

    public static final int field11044 = 5;

    private static float[] field11045 = new float[7680];

    private static int field11046;

    private static final ArrayList<Identifier> field11047 = new ArrayList<>(4);

    private static final ArrayList<int[]> field11048 = new ArrayList<>(4);

    private static final Vector3f field11049 = new Vector3f();

    public static void operation3739(RecoveredType300 value0, Matrix4f value1) {
        if (!field11048.isEmpty()) {
            for (RecoveredType270 value5 : value0.field16794) {
                if (value5 != null) {
                    if (field11046 + 20 > field11045.length) {
                        float[] floatValue6 = new float[Math.max(field11045.length * 2, field11046 + 20)];
                        System.arraycopy(field11045, 0, floatValue6, 0, field11046);
                        field11045 = floatValue6;
                    }
                    for (RecoveredType345 value9 : value5.field7382) {
                        value1.transformPosition(field11049.set(value9.field17804.getField2420(), value9.field17804.getField2421(), value9.field17804.getField2422()));
                        field11045[field11046++] = field11049.x;
                        field11045[field11046++] = field11049.y;
                        field11045[field11046++] = field11049.z;
                        field11045[field11046++] = value9.field17805;
                        field11045[field11046++] = value9.field17806;
                    }
                    field11048.get(field11048.size() - 1)[1]++;
                }
            }
        }
    }

    public static int operation3740() {
        return field11046 / 20;
    }

    private RecoveredType137() {
    }

    public static float operation3741(int intValue0) {
        return field11045[intValue0];
    }

    public static int operation3742(int intValue0_2) {
        return field11048.get(intValue0_2)[0];
    }

    public static int operation3743(int intValue0_3) {
        return field11048.get(intValue0_3)[1];
    }

    public static Identifier operation3744(int intValue0_4) {
        return field11047.get(intValue0_4);
    }

    public static void operation3745(Identifier value0_2) {
        field11047.add(value0_2);
        field11048.add(new int[] { field11046 / 20, 0 });
    }

    public static void operation3746() {
        field11046 = 0;
        field11047.clear();
        field11048.clear();
    }

    public static boolean operation3747() {
        return Tags.getInstance().isEnabled() && Tags.getInstance().field11.isValueRestored1601() && MinecraftClient.getInstance().player != null && Tags.getInstance().operation520(MinecraftClient.getInstance().player);
    }

    public static int operation3748() {
        return field11047.size();
    }
}
