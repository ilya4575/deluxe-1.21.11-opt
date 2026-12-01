package client.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType133 {

    public static final int field4479 = 6;

    private static final int field4480 = 4;

    private static final int[] field4481 = new int[] { RecoveredType133.field4518, RecoveredType133.field4519, RecoveredType133.field4520 };

    private static final int field4482 = 112;

    private static final int field4483 = 128;

    private static GpuBuffer field4484;

    private static int[] field4485 = new int[] { RecoveredType133.field4521 };

    private static int field4486 = 1;

    private static float field4487;

    private static long field4488;

    private static float field4489;

    private static float field4490;

    private static float field4491 = RecoveredType133.field4522;

    private static float field4492;

    private static final int[] field4493 = operation1819(field4481, 6);

    private static GpuBuffer field4494;

    private static float field4495 = Float.NaN;

    private static final int field4496 = 16777215;

    private static final float field4497 = 255.0F;

    private static final float field4498 = 255.0F;

    private static final float field4499 = 255.0F;

    private static final long field4500 = 128L;

    private static final int field4501 = 16777215;

    private static final int field4502 = 16777215;

    private static final int field4503 = 16777215;

    private static final float field4504 = 0.5F;

    private static final float field4505 = 0.5F;

    private static final float field4506 = (float) (Math.PI * 2);

    private static final float field4507 = 0.5F;

    private static final float field4508 = 5.0F;

    private static final float field4509 = 4.0F;

    private static final float field4510 = 3.0F;

    private static final float field4511 = 3.0F;

    private static final float field4512 = 255.0F;

    private static final float field4513 = 3.0F;

    private static final float field4514 = 3.0F;

    private static final float field4515 = 255.0F;

    private static final long field4516 = 128L;

    private static final long field4517 = 128L;

    private static final String TEXT_DELUXE_CLIENT_PALETTE = "deluxe_client_palette";

    private static final int field4518 = 8150271;

    private static final int field4519 = 6069759;

    private static final int field4520 = 16739229;

    private static final int field4521 = 16777215;

    private static final float field4522 = -1.0F;

    public static boolean operation1808() {
        return false;
    }

    public static float getField4490() {
        return field4490;
    }

    private static float operation1810(int[] intValue0, int intValue1, int intValue2) {
        int intValue3 = intValue0[Math.max(0, Math.min(intValue0.length - 1, intValue1))];
        return (intValue3 >> 16 - intValue2 * 8 & 0xFF) / field4515;
    }

    public static GpuBuffer operation1811() {
        return operation1818();
    }

    public static float getField4489() {
        return field4489;
    }

    public static float getField4492() {
        return field4492;
    }

    private static float operation1814(float floatValue0, int intValue1_2) {
        int[] intValue2_2 = field4485;
        int intValue3_2 = field4486;
        if (intValue3_2 <= 1) {
            return operation1810(intValue2_2, 0, intValue1_2);
        } else {
            float floatValue4 = Math.max(0.0F, Math.min(1.0F, floatValue0));
            float floatValue5 = floatValue4 * (intValue3_2 - 1);
            int intValue6 = Math.max(0, Math.min(intValue3_2 - 1, (int) Math.floor(floatValue5)));
            int intValue7 = Math.min(intValue6 + 1, intValue3_2 - 1);
            float floatValue8 = Math.max(0.0F, Math.min(1.0F, floatValue5 - intValue6));
            floatValue8 = floatValue8 * floatValue8 * (field4513 - 2.0F * floatValue8);
            float floatValue9 = operation1810(intValue2_2, intValue6, intValue1_2);
            float floatValue10 = operation1810(intValue2_2, intValue7, intValue1_2);
            return floatValue9 + (floatValue10 - floatValue9) * floatValue8;
        }
    }

    private static int operation1815(int intValue0_2, int intValue1_3, float floatValue2) {
        float floatValue3 = floatValue2 < 0.0F ? 0.0F : Math.min(floatValue2, 1.0F);
        int intValue4 = intValue0_2 >> 16 & 0xFF;
        int intValue5 = intValue0_2 >> 8 & 0xFF;
        int intValue6_2 = intValue0_2 & 0xFF;
        int intValue7_2 = intValue1_3 >> 16 & 0xFF;
        int intValue8 = intValue1_3 >> 8 & 0xFF;
        int intValue9 = intValue1_3 & 0xFF;
        int intValue10 = Math.round(intValue4 + (intValue7_2 - intValue4) * floatValue3);
        int intValue11 = Math.round(intValue5 + (intValue8 - intValue5) * floatValue3);
        int intValue12 = Math.round(intValue6_2 + (intValue9 - intValue6_2) * floatValue3);
        return intValue10 << 16 | intValue11 << 8 | intValue12;
    }

    private static float[] operation1816(float floatValue0_2) {
        int[] intValue1_5 = field4485;
        int intValue2_3 = field4486;
        if (intValue2_3 <= 1) {
            return new float[] { operation1810(intValue1_5, 0, 0), operation1810(intValue1_5, 0, 1), operation1810(intValue1_5, 0, 2) };
        } else {
            float floatValue3_2 = Math.max(0.0F, Math.min(1.0F, floatValue0_2));
            float floatValue4_2 = floatValue3_2 * (intValue2_3 - 1);
            int intValue5_2 = Math.max(0, Math.min(intValue2_3 - 1, (int) Math.floor(floatValue4_2)));
            int intValue6_3 = Math.min(intValue5_2 + 1, intValue2_3 - 1);
            float floatValue7 = Math.max(0.0F, Math.min(1.0F, floatValue4_2 - intValue5_2));
            floatValue7 = floatValue7 * floatValue7 * (field4514 - 2.0F * floatValue7);
            float[] floatValue8_2 = new float[3];
            for (int index9 = 0; index9 < 3; index9++) {
                float floatValue10_2 = operation1810(intValue1_5, intValue5_2, index9);
                float floatValue11 = operation1810(intValue1_5, intValue6_3, index9);
                floatValue8_2[index9] = floatValue10_2 + (floatValue11 - floatValue10_2) * floatValue7;
            }
            return floatValue8_2;
        }
    }

    public static float getField4487() {
        return field4487;
    }

    private static GpuBuffer operation1818() {
        if (field4484 != null && !field4484.isClosed() && field4484.size() >= field4516) {
            return field4484;
        } else {
            operation1822();
            try {
                field4484 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_CLIENT_PALETTE, 136, field4517);
                return field4484;
            } catch (RuntimeException exception1) {
                return null;
            }
        }
    }

    private static int[] operation1819(int[] intValue0_3, int intValue1_4) {
        int[] intValue2_4 = new int[intValue1_4];
        if (intValue0_3.length != 1) {
            for (int index7 = 0; index7 < intValue1_4; index7++) {
                float floatValue8_3 = intValue1_4 <= 1 ? 0.0F : (float) index7 / (intValue1_4 - 1);
                float floatValue5_2 = floatValue8_3 * (intValue0_3.length - 1);
                int index6 = (int) floatValue5_2;
                if (index6 > intValue0_3.length - 2) {
                    index6 = intValue0_3.length - 2;
                }
                intValue2_4[index7] = operation1815(intValue0_3[index6], intValue0_3[index6 + 1], floatValue5_2 - index6);
            }
            return intValue2_4;
        } else {
            int intValue3_3 = intValue0_3[0] & field4501;
            for (int index4 = 0; index4 < intValue1_4; index4++) {
                intValue2_4[index4] = intValue3_3;
            }
            return intValue2_4;
        }
    }

    private RecoveredType133() {
    }

    public static int operation1820(float floatValue0_3) {
        int[] intValue1_6 = field4485;
        int intValue2_5 = field4486;
        if (intValue1_6 == null || intValue1_6.length == 0) {
            return field4502;
        } else if (intValue2_5 <= 1) {
            return intValue1_6[0] & field4503;
        } else {
            float floatValue3_3 = floatValue0_3 - (float) Math.floor(floatValue0_3);
            float floatValue4_3 = floatValue3_3 * intValue2_5;
            int intValue5_3 = Math.max(0, Math.min(intValue2_5 - 1, (int) Math.floor(floatValue4_3)));
            float floatValue6 = Math.max(0.0F, Math.min(1.0F, floatValue4_3 - intValue5_3));
            int intValue7_3 = intValue5_3 - 1;
            if (intValue7_3 < 0) {
                intValue7_3 += intValue2_5;
            }
            int intValue8_2 = intValue5_3 + 1;
            if (intValue8_2 >= intValue2_5) {
                intValue8_2 -= intValue2_5;
            }
            int intValue9_2 = intValue5_3 + 2;
            if (intValue9_2 >= intValue2_5) {
                intValue9_2 -= intValue2_5;
            }
            float floatValue10_3 = floatValue6 * floatValue6;
            float floatValue11_2 = floatValue10_3 * floatValue6;
            float floatValue12 = field4504 - field4505 * (float) Math.cos(field4506 * floatValue3_3);
            float floatValue13 = Math.max(0.0F, Math.min(1.0F, field4492));
            int intValue14 = 0;
            for (int index15 = 0; index15 < 3; index15++) {
                float floatValue16 = operation1810(intValue1_6, intValue7_3, index15);
                float floatValue17 = operation1810(intValue1_6, intValue5_3, index15);
                float floatValue18 = operation1810(intValue1_6, intValue8_2, index15);
                float floatValue19 = operation1810(intValue1_6, intValue9_2, index15);
                float floatValue20 = field4507 * (2.0F * floatValue17 + (-floatValue16 + floatValue18) * floatValue6 + (2.0F * floatValue16 - field4508 * floatValue17 + field4509 * floatValue18 - floatValue19) * floatValue10_3 + (-floatValue16 + field4510 * floatValue17 - field4511 * floatValue18 + floatValue19) * floatValue11_2);
                float floatValue21 = operation1814(floatValue12, index15);
                float floatValue22 = floatValue21 + (floatValue20 - floatValue21) * floatValue13;
                int index23 = Math.round(Math.max(0.0F, Math.min(1.0F, floatValue22)) * field4512);
                intValue14 |= index23 << 16 - index15 * 8;
            }
            return intValue14;
        }
    }

    public static void operation1822() {
        if (field4484 != null) {
            field4484.close();
            field4484 = null;
        }
    }

    public static void operation1823() {
        int[] intValue0_4 = field4493;
        field4485 = intValue0_4;
        field4486 = 6;
        field4492 = 0.0F;
        field4488 = System.currentTimeMillis();
        field4489 = 1.0F;
        if (field4491 >= 0.0F && field4489 != field4491) {
            field4490 = field4491;
            RecoveredType246.operation4695();
        }
        field4491 = field4489;
        GpuBuffer buffer1 = operation1818();
        if (buffer1 != null) {
            float floatValue2_2 = RecoveredType246.operation4694();
            if (buffer1 != field4494 || floatValue2_2 != field4495) {
                field4494 = buffer1;
                field4495 = floatValue2_2;
                try {
                    MemoryStack value3 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer4 = value3.calloc(128);
                        buffer4.putFloat(0, field4486);
                        buffer4.putFloat(4, field4487);
                        buffer4.putFloat(8, field4489);
                        buffer4.putFloat(12, floatValue2_2);
                        buffer4.putFloat(112, field4490);
                        buffer4.putFloat(116, field4492);
                        for (int index5 = 0; index5 < field4486; index5++) {
                            int index6_2 = intValue0_4[index5] & field4496;
                            int index7_2 = (1 + index5) * 4 * 4;
                            buffer4.putFloat(index7_2, (index6_2 >>> 16 & 0xFF) / field4497);
                            buffer4.putFloat(index7_2 + 4, (index6_2 >>> 8 & 0xFF) / field4498);
                            buffer4.putFloat(index7_2 + 8, (index6_2 & 0xFF) / field4499);
                            buffer4.putFloat(index7_2 + 12, 1.0F);
                        }
                        buffer4.position(0);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, field4500), buffer4);
                    } catch (Throwable exception9) {
                        if (value3 != null) {
                            try {
                                value3.close();
                            } catch (Throwable exception8) {
                                exception9.addSuppressed(exception8);
                            }
                        }
                        throw exception9;
                    }
                    if (value3 != null) {
                        value3.close();
                    }
                } catch (RuntimeException exception10) {
                }
            }
        }
    }

    public static int getField4486() {
        return field4486;
    }

    public static int[] getField4485() {
        return field4485;
    }
}
