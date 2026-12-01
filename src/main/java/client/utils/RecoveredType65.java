package client.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.Window;
import org.lwjgl.system.MemoryStack;

public enum RecoveredType65 {

    INSTANCE;

    private static final int field3551 = 3;

    private static final int field3552 = 2;

    private static final float[] field3553 = new float[] { 1.1F, 1.0F, 1.4F };

    private static final int[] field3554 = new int[] { 2, 3, 4 };

    private static final long field3555 = 16666666L;

    private static final long field3556 = 6944444L;

    private static final int field3557 = 32;

    private static final long field3558 = 3000000000L;

    private static final float field3559 = 3.0F;

    private static final float field3560 = 6.0F;

    private final SimpleFramebuffer[] field3561 = new SimpleFramebuffer[3];

    private final boolean[] field3562 = new boolean[3];

    private final boolean[] field3563 = new boolean[3];

    private SimpleFramebuffer[] field3564 = new SimpleFramebuffer[0];

    private final List<SimpleFramebuffer> field3565 = new ArrayList<>();

    private final List<GpuTextureView> field3566 = new ArrayList<>();

    private final List<Integer> field3567 = new ArrayList<>();

    private final List<float[]> field3568 = new ArrayList<>();

    private final List<RecoveredType65.NestedType482> field3569 = new ArrayList<>();

    private final int[] field3570 = new int[4];

    private final float[] field3571 = new float[4];

    private int field3572;

    private int field3573;

    private long field3574;

    private SimpleFramebuffer field3575;

    private GpuBuffer field3576;

    private long field3577;

    public void operation1419() {
        long longValue1 = System.nanoTime();
        if (this.field3572 >= this.field3573 || longValue1 - this.field3574 > 3000000000L) {
            this.field3573 = this.field3572;
            this.field3574 = longValue1;
        }
        while (this.field3565.size() > this.field3573) {
            int intValue3_3 = this.field3565.size() - 1;
            this.field3565.remove(intValue3_3).delete();
            this.field3566.remove(intValue3_3);
            this.field3567.remove(intValue3_3);
            this.field3568.remove(intValue3_3);
            this.field3569.remove(intValue3_3);
        }
        this.field3572 = 0;
    }

    public void operation1420() {
        long longValue1_2 = System.nanoTime();
        if (longValue1_2 - this.field3577 >= 16666666L) {
            this.field3577 = longValue1_2;
            this.operation1421();
        }
    }

    private void operation1421() {
        Framebuffer value1_5 = operation1439();
        if (value1_5 != null) {
            boolean flag2_2 = false;
            for (boolean flag6 : this.field3562) {
                flag2_2 |= flag6;
            }
            if (!flag2_2) {
                Arrays.fill(this.field3563, false);
            } else {
                Window value12 = MinecraftClient.getInstance().getWindow();
                int intValue13 = Math.max(1, value12.getFramebufferWidth() / 2);
                int intValue14 = Math.max(1, value12.getFramebufferHeight() / 2);
                GpuTextureView value15 = value1_5.getColorAttachmentView();
                try (RecoveredType21.NestedType456 value7 = RecoveredType21.operation696()) {
                    for (int index8 = 0; index8 < 3; index8++) {
                        this.field3563[index8] = this.field3562[index8];
                        this.field3562[index8] = false;
                        if (this.field3563[index8]) {
                            this.field3561[index8] = operation1440(this.field3561[index8], "deluxe_shape_blur_l" + index8, intValue13, intValue14);
                            this.operation1423(value15, operation1422(index8), field3553[index8], field3553[index8] * 2.0F, this.field3561[index8], null, 0.0F);
                        }
                    }
                }
            }
        }
    }

    private static int operation1422(int intValue0) {
        int intValue1_9 = 31 - Integer.numberOfLeadingZeros(Math.max(1, 2));
        return Math.max(1, field3554[intValue0] + 1 - intValue1_9);
    }

    private void operation1423(GpuTextureView value1, int intValue2, float floatValue3, float floatValue4, SimpleFramebuffer value5, float[] floatValue6, float floatValue7) {
        this.operation1427(intValue2, value5.textureWidth, value5.textureHeight);
        GpuSampler value8 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        GpuTextureView value9 = value1;
        float floatValue10 = floatValue3 + 1.0F;
        float floatValue11 = floatValue3 * 0.5F + 1.0F;
        for (int index12 = 0; index12 < intValue2; index12++) {
            int[] index13 = null;
            if (floatValue6 != null) {
                float floatValue14 = operation1424(floatValue7, floatValue10, intValue2 - 1);
                for (int index15 = intValue2 - 1; index15 > index12; index15--) {
                    floatValue14 += floatValue11 * (1 << index15);
                }
                index13 = this.operation1426(this.field3564[index12], value5, floatValue6, floatValue14);
            }
            RecoveredType21.operation694(RecoveredType235.field15294, this.field3564[index12], value9, value8, index12 == 0 ? floatValue4 : floatValue3, index13);
            value9 = this.field3564[index12].getColorAttachmentView();
        }
        for (int index16 = intValue2 - 2; index16 >= 0; index16--) {
            int[] index18 = floatValue6 == null ? null : this.operation1426(this.field3564[index16], value5, floatValue6, operation1424(floatValue7, floatValue10, index16));
            RecoveredType21.operation694(RecoveredType235.field15295, this.field3564[index16], this.field3564[index16 + 1].getColorAttachmentView(), value8, floatValue3, index18);
        }
        int[] intValue17 = floatValue6 == null ? null : this.operation1426(value5, value5, floatValue6, floatValue7);
        RecoveredType21.operation694(RecoveredType235.field15295, value5, this.field3564[0].getColorAttachmentView(), value8, floatValue3, intValue17);
    }

    private static float operation1424(float floatValue0, float floatValue1, int intValue2_2) {
        return floatValue0 + floatValue1 * ((1 << intValue2_2 + 2) - 2);
    }

    private static float operation1425(float floatValue0_2, int intValue1, float floatValue2, float floatValue3_2) {
        float floatValue4_5 = operation1424(floatValue0_2, floatValue2 + 1.0F, intValue1 - 1);
        for (int index5 = intValue1 - 1; index5 > 0; index5--) {
            floatValue4_5 += (floatValue2 * 0.5F + 1.0F) * (1 << index5);
        }
        return floatValue4_5 + floatValue3_2 * 0.5F + 1.0F;
    }

    private int[] operation1426(Framebuffer value1_2, SimpleFramebuffer value2, float[] floatValue3_3, float floatValue4_2) {
        int intValue5 = Math.max(1, value1_2.textureWidth);
        int intValue6 = Math.max(1, value1_2.textureHeight);
        float floatValue7_3 = floatValue4_2 / Math.max(1, value2.textureWidth);
        float floatValue8 = floatValue4_2 / Math.max(1, value2.textureHeight);
        int intValue9 = Math.max(0, (int) Math.floor((floatValue3_3[0] - floatValue7_3) * intValue5) - 1);
        int intValue10 = Math.max(0, (int) Math.floor((floatValue3_3[1] - floatValue8) * intValue6) - 1);
        int intValue11 = Math.min(intValue5, (int) Math.ceil((floatValue3_3[2] + floatValue7_3) * intValue5) + 1);
        int intValue12 = Math.min(intValue6, (int) Math.ceil((floatValue3_3[3] + floatValue8) * intValue6) + 1);
        int[] intValue13_2 = this.field3570;
        intValue13_2[0] = Math.min(intValue9, intValue5 - 1);
        intValue13_2[1] = Math.min(intValue10, intValue6 - 1);
        intValue13_2[2] = Math.max(1, intValue11 - intValue13_2[0]);
        intValue13_2[3] = Math.max(1, intValue12 - intValue13_2[1]);
        return intValue13_2;
    }

    private void operation1427(int intValue1_2, int intValue2_3, int intValue3) {
        if (this.field3564.length < intValue1_2) {
            this.field3564 = Arrays.copyOf(this.field3564, intValue1_2);
        }
        for (int index4 = 0; index4 < intValue1_2; index4++) {
            this.field3564[index4] = operation1440(this.field3564[index4], "deluxe_shape_blur_mip" + index4, Math.max(1, intValue2_3 >> index4 + 1), Math.max(1, intValue3 >> index4 + 1));
        }
    }

    public int operation1428(int intValue1_3, float floatValue2_2, float floatValue3_4, float floatValue4_3, float floatValue5, float floatValue6_2) {
        Window value7_2 = MinecraftClient.getInstance().getWindow();
        int intValue8 = Math.max(1, value7_2.getFramebufferWidth() / 2);
        int intValue9_2 = Math.max(1, value7_2.getFramebufferHeight() / 2);
        int intValue10_2 = this.field3572++;
        while (this.field3565.size() <= intValue10_2) {
            this.field3565.add(new SimpleFramebuffer("deluxe_shape_blur_2d_res_" + this.field3565.size(), intValue8, intValue9_2, false));
            this.field3566.add(null);
            this.field3567.add(0);
            this.field3568.add(new float[5]);
            this.field3569.add(new RecoveredType65.NestedType482());
        }
        SimpleFramebuffer value11 = this.field3565.get(intValue10_2);
        if (value11.textureWidth != intValue8 || value11.textureHeight != intValue9_2) {
            value11.resize(intValue8, intValue9_2);
            this.field3569.get(intValue10_2).field3578 = false;
        }
        this.field3566.set(intValue10_2, value11.getColorAttachmentView());
        this.field3567.set(intValue10_2, operation1438(intValue1_3));
        float[] floatValue12 = this.field3568.get(intValue10_2);
        floatValue12[0] = floatValue2_2;
        floatValue12[1] = floatValue3_4;
        floatValue12[2] = floatValue4_3;
        floatValue12[3] = floatValue5;
        floatValue12[4] = floatValue6_2;
        return intValue10_2;
    }

    private TextureSetup operation1429(int intValue1_4) {
        if (intValue1_4 >= 0 && intValue1_4 < this.field3566.size()) {
            GpuTextureView value2_5 = this.field3566.get(intValue1_4);
            return value2_5 != null && !value2_5.isClosed() ? TextureSetup.of(value2_5, RenderSystem.getSamplerCache().get(FilterMode.LINEAR)) : null;
        } else {
            return null;
        }
    }

    public int operation1430(GpuTextureView value1_3) {
        if (value1_3 == null) {
            return -1;
        } else {
            for (int index2 = 0; index2 < this.field3566.size(); index2++) {
                if (this.field3566.get(index2) == value1_3) {
                    return index2;
                }
            }
            return -1;
        }
    }

    public boolean operation1431(int intValue1_5) {
        return intValue1_5 >= 0 && intValue1_5 < this.field3565.size() && this.operation1432(intValue1_5, System.nanoTime());
    }

    private boolean operation1432(int intValue1_6, long longValue2) {
        RecoveredType65.NestedType482 value4 = this.field3569.get(intValue1_6);
        if (!value4.field3578) {
            return true;
        } else {
            float[] floatValue5_3 = this.field3568.get(intValue1_6);
            if (value4.field3581 == this.field3567.get(intValue1_6) && !operation1433(value4.field3582, floatValue5_3)) {
                boolean flag6_2 = !Arrays.equals(value4.field3582, floatValue5_3);
                return flag6_2 && !value4.operation1442(floatValue5_3, this.field3565.get(intValue1_6)) ? true : longValue2 - value4.field3580 >= (flag6_2 ? 6944444L : 16666666L);
            } else {
                return true;
            }
        }
    }

    private static boolean operation1433(float[] floatValue0_3, float[] floatValue1_2) {
        if (floatValue0_3 != null && floatValue1_2 != null) {
            float floatValue2_3 = Math.max(0.0F, Math.min(floatValue0_3[2], floatValue1_2[2]) - Math.max(floatValue0_3[0], floatValue1_2[0]));
            float floatValue3_7 = Math.max(0.0F, Math.min(floatValue0_3[3], floatValue1_2[3]) - Math.max(floatValue0_3[1], floatValue1_2[1]));
            float floatValue4_6 = floatValue2_3 * floatValue3_7;
            float floatValue5_4 = Math.max(0.0F, floatValue0_3[2] - floatValue0_3[0]) * Math.max(0.0F, floatValue0_3[3] - floatValue0_3[1]);
            float floatValue6_4 = Math.max(0.0F, floatValue1_2[2] - floatValue1_2[0]) * Math.max(0.0F, floatValue1_2[3] - floatValue1_2[1]);
            float floatValue7_4 = floatValue5_4 + floatValue6_4 - floatValue4_6;
            return floatValue7_4 > 1.0E-9F && floatValue4_6 / floatValue7_4 < 0.75F;
        } else {
            return floatValue0_3 != floatValue1_2;
        }
    }

    public void operation1434(int intValue1_7, Framebuffer value2_2) {
        if (intValue1_7 >= 0 && intValue1_7 < this.field3565.size() && value2_2 != null && value2_2.getColorAttachmentView() != null && !value2_2.getColorAttachmentView().isClosed()) {
            SimpleFramebuffer value3 = this.field3565.get(intValue1_7);
            long longValue4 = System.nanoTime();
            if (this.operation1432(intValue1_7, longValue4)) {
                float[] floatValue6_5 = this.field3568.get(intValue1_7);
                int intValue7 = this.field3567.get(intValue1_7);
                boolean flag8 = this.operation1435(value2_2, value3, floatValue6_5, intValue7);
                RecoveredType65.NestedType482 value9_2 = this.field3569.get(intValue1_7);
                value9_2.field3578 = true;
                value9_2.field3580 = longValue4;
                value9_2.field3581 = intValue7;
                System.arraycopy(floatValue6_5, 0, value9_2.field3582, 0, 5);
                value9_2.field3579 = flag8;
            }
        }
    }

    private boolean operation1435(Framebuffer value1_4, SimpleFramebuffer value2_3, float[] floatValue3_5, int intValue4) {
        GpuTextureView value5_2 = value1_4.getColorAttachmentView();
        float floatValue6_6 = field3553[intValue4] * 2.0F;
        boolean flag7 = false;
        try (RecoveredType21.NestedType456 value8_2 = RecoveredType21.operation696()) {
            float[] floatValue9 = null;
            float floatValue10_2 = 9.0F;
            if (floatValue3_5 != null && floatValue3_5[2] > floatValue3_5[0] && floatValue3_5[3] > floatValue3_5[1]) {
                floatValue6_6 = field3553[intValue4];
                floatValue9 = this.field3571;
                System.arraycopy(floatValue3_5, 0, floatValue9, 0, 4);
                flag7 = true;
                this.field3575 = operation1440(this.field3575, "deluxe_shape_blur_clamp", value2_3.textureWidth, value2_3.textureHeight);
                int[] intValue11_2 = this.operation1426(this.field3575, value2_3, floatValue9, operation1425(floatValue10_2, operation1422(intValue4), field3553[intValue4], floatValue6_6));
                RecoveredType21.operation693(RecoveredType235.field15296, this.field3575, value5_2, RenderSystem.getSamplerCache().get(FilterMode.LINEAR), this.operation1436(floatValue3_5), intValue11_2);
                value5_2 = this.field3575.getColorAttachmentView();
            }
            this.operation1423(value5_2, operation1422(intValue4), field3553[intValue4], floatValue6_6, value2_3, floatValue9, floatValue10_2);
        }
        return flag7;
    }

    private GpuBuffer operation1436(float[] floatValue1_3) {
        if (this.field3576 == null || this.field3576.isClosed()) {
            this.field3576 = RenderSystem.getDevice().createBuffer(() -> "deluxe_shape_blur_rect", 136, 32L);
        }
        MemoryStack value2_6 = MemoryStack.stackPush();
        try {
            ByteBuffer buffer3 = value2_6.calloc(32);
            buffer3.putFloat(0, floatValue1_3[0]);
            buffer3.putFloat(4, floatValue1_3[1]);
            buffer3.putFloat(8, floatValue1_3[2]);
            buffer3.putFloat(12, floatValue1_3[3]);
            buffer3.putFloat(16, floatValue1_3[4]);
            buffer3.position(0);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field3576.slice(0L, 32L), buffer3);
        } catch (Throwable exception6) {
            if (value2_6 != null) {
                try {
                    value2_6.close();
                } catch (Throwable exception5) {
                    exception6.addSuppressed(exception5);
                }
            }
            throw exception6;
        }
        if (value2_6 != null) {
            value2_6.close();
        }
        return this.field3576;
    }

    public TextureSetup operation1437(int intValue1_8, boolean flag2, float floatValue3_6, float floatValue4_4, float floatValue5_2, float floatValue6_3, float floatValue7_2) {
        int intValue8_2 = operation1438(intValue1_8);
        if (flag2) {
            int intValue9_3 = this.operation1428(intValue8_2, floatValue3_6, floatValue4_4, floatValue5_2, floatValue6_3, floatValue7_2);
            TextureSetup set10 = this.operation1429(intValue9_3);
            if (set10 != null) {
                return set10;
            }
        }
        this.field3562[intValue8_2] = true;
        if (!this.field3563[intValue8_2]) {
            return null;
        } else {
            SimpleFramebuffer value11_2 = this.field3561[intValue8_2];
            return value11_2 != null && value11_2.getColorAttachmentView() != null && !value11_2.getColorAttachmentView().isClosed() ? TextureSetup.of(value11_2.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR)) : null;
        }
    }

    private static int operation1438(int intValue0_2) {
        return intValue0_2 < 0 ? 0 : Math.min(intValue0_2, 2);
    }

    private static Framebuffer operation1439() {
        MinecraftClient client0 = MinecraftClient.getInstance();
        if (client0 == null) {
            return null;
        } else {
            Framebuffer value1_6 = client0.getFramebuffer();
            if (value1_6 != null && value1_6.getColorAttachment() != null && value1_6.getColorAttachment().getFormat() == TextureFormat.RGBA8) {
                return value1_6.getColorAttachmentView() != null && !value1_6.getColorAttachmentView().isClosed() ? value1_6 : null;
            } else {
                return null;
            }
        }
    }

    private static SimpleFramebuffer operation1440(SimpleFramebuffer value0, String text1, int intValue2_4, int intValue3_2) {
        if (value0 == null) {
            return new SimpleFramebuffer(text1, intValue2_4, intValue3_2, false);
        } else {
            if (value0.textureWidth != intValue2_4 || value0.textureHeight != intValue3_2) {
                value0.resize(intValue2_4, intValue3_2);
            }
            return value0;
        }
    }

    private static final class NestedType482 {

        private boolean field3578;

        private boolean field3579;

        private long field3580;

        private int field3581;

        private final float[] field3582 = new float[5];

        private static final float field3583 = 6.0F;

        private static final float field3584 = 6.0F;

        private boolean operation1442(float[] floatValue1_4, SimpleFramebuffer value2_4) {
            if (!this.field3579) {
                return true;
            } else {
                float floatValue3_8 = field3583 / Math.max(1, value2_4.textureWidth);
                float floatValue4_7 = field3584 / Math.max(1, value2_4.textureHeight);
                return floatValue1_4[0] >= this.field3582[0] - floatValue3_8 && floatValue1_4[1] >= this.field3582[1] - floatValue4_7 && floatValue1_4[2] <= this.field3582[2] + floatValue3_8 && floatValue1_4[3] <= this.field3582[3] + floatValue4_7;
            }
        }
    }
}
