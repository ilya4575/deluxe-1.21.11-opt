package client.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType274 {

    public static final int field7399 = 16;

    private static final int field7400 = 3;

    private static final int field7401 = 4;

    private static final int field7402 = 192;

    private static final int field7403 = 768;

    private static final float[] field7404 = new float[192];

    private static int field7405;

    private static GpuBuffer field7406;

    private static GpuBuffer field7407;

    private static boolean field7408 = true;

    private static final long field7409 = 768L;

    private static final long field7410 = 768L;

    private static final long field7411 = 768L;

    private static final String TEXT_DELUXE_CLIENT_SPLITS = "deluxe_client_splits";

    private static GpuBuffer operation2631() {
        if (field7406 != null && !field7406.isClosed() && field7406.size() >= field7410) {
            return field7406;
        } else {
            operation2632();
            try {
                field7406 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_CLIENT_SPLITS, 136, field7411);
                return field7406;
            } catch (RuntimeException exception1) {
                return null;
            }
        }
    }

    private RecoveredType274() {
    }

    public static void operation2632() {
        if (field7406 != null) {
            field7406.close();
            field7406 = null;
        }
    }

    public static void operation2633() {
        GpuBuffer buffer0 = operation2631();
        if (buffer0 != null) {
            if (buffer0 != field7407 || field7408) {
                field7407 = buffer0;
                field7408 = false;
                try {
                    MemoryStack value1 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer2 = value1.calloc(768);
                        for (int index3 = 0; index3 < 192; index3++) {
                            buffer2.putFloat(index3 * 4, field7404[index3]);
                        }
                        buffer2.position(0);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer0.slice(0L, field7409), buffer2);
                    } catch (Throwable exception5) {
                        if (value1 != null) {
                            try {
                                value1.close();
                            } catch (Throwable exception4) {
                                exception5.addSuppressed(exception4);
                            }
                        }
                        throw exception5;
                    }
                    if (value1 != null) {
                        value1.close();
                    }
                } catch (RuntimeException exception6) {
                }
            }
        }
    }

    public static GpuBuffer operation2635() {
        return operation2631();
    }

    public static int operation2636(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9) {
        if (field7405 >= 16) {
            return 0;
        } else {
            field7408 = true;
            int intValue10 = field7405++;
            int intValue11 = intValue10 * 3 * 4;
            field7404[intValue11] = floatValue0;
            field7404[intValue11 + 1] = floatValue1;
            field7404[intValue11 + 2] = floatValue2;
            field7404[intValue11 + 3] = floatValue3;
            field7404[intValue11 + 4] = floatValue4;
            field7404[intValue11 + 5] = floatValue5;
            field7404[intValue11 + 6] = floatValue6;
            field7404[intValue11 + 7] = floatValue7;
            field7404[intValue11 + 8] = floatValue8;
            field7404[intValue11 + 9] = floatValue9;
            return intValue10 + 1;
        }
    }

    public static void operation2637() {
        field7408 = true;
        field7405 = 0;
        Arrays.fill(field7404, 0.0F);
    }
}
