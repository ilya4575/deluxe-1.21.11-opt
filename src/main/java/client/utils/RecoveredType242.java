package client.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gl.Framebuffer;

public final class RecoveredType242 implements MinecraftAccess {

    private static final long field15974 = 5000L;

    private static GpuTexture field15975;

    private static GpuTextureView field15976;

    private static boolean field15977;

    private static long field15978;

    private static final long field15979 = 5000L;

    private static final String TEXT_DELUXE_DEPTH_SNAPSHOT = "deluxe_depth_snapshot";

    public static void operation4672() {
        Framebuffer value0 = DELUXE_CLIENT.getFramebuffer();
        if (RenderSystem.getDevice() != null && value0 != null && value0.getDepthAttachment() != null) {
            operation4676();
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(value0.getDepthAttachment(), 1.0);
        }
    }

    private RecoveredType242() {
    }

    public static GpuTextureView operation4673() {
        return field15977 && field15976 != null && !field15976.isClosed() ? field15976 : DELUXE_CLIENT.getFramebuffer().getDepthAttachmentView();
    }

    public static void operation4674() {
        field15977 = false;
        if (field15975 != null && System.currentTimeMillis() - field15978 > field15979) {
            operation4675();
        }
    }

    public static void operation4675() {
        if (field15976 != null) {
            field15976.close();
            field15976 = null;
        }
        if (field15975 != null) {
            field15975.close();
            field15975 = null;
        }
        field15977 = false;
    }

    public static void operation4676() {
        if (!field15977) {
            Framebuffer value0_2 = DELUXE_CLIENT.getFramebuffer();
            if (RenderSystem.getDevice() != null && value0_2 != null && value0_2.getDepthAttachment() != null && value0_2.textureWidth > 0 && value0_2.textureHeight > 0) {
                GpuTexture value1 = value0_2.getDepthAttachment();
                if (field15975 != null && (field15975.isClosed() || field15975.getWidth(0) != value0_2.textureWidth || field15975.getHeight(0) != value0_2.textureHeight || field15975.getFormat() != value1.getFormat())) {
                    operation4675();
                }
                if (field15975 == null) {
                    field15975 = RenderSystem.getDevice().createTexture(() -> TEXT_DELUXE_DEPTH_SNAPSHOT, 15, value1.getFormat(), value0_2.textureWidth, value0_2.textureHeight, 1, 1);
                    field15976 = RenderSystem.getDevice().createTextureView(field15975);
                }
                RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(value1, field15975, 0, 0, 0, 0, 0, value0_2.textureWidth, value0_2.textureHeight);
                field15977 = true;
                field15978 = System.currentTimeMillis();
            }
        }
    }
}
