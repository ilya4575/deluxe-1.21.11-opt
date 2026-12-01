package client.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;

public final class RecoveredType233 {

    private static final long field6534 = 5000L;

    private static SimpleFramebuffer field6535;

    private static long field6536;

    private static final String TEXT_DELUXE_SCENE_COPY = "deluxe_scene_copy";

    private static final long field6537 = 5000L;

    public static void operation2393() {
        if (field6535 != null) {
            field6535.delete();
            field6535 = null;
        }
    }

    public static void operation2394() {
        if (field6535 != null && System.currentTimeMillis() - field6536 > field6537) {
            operation2393();
        }
    }

    private RecoveredType233() {
    }

    public static GpuTextureView operation2395(Framebuffer value0) {
        if (value0 != null && value0.getColorAttachment() != null && value0.textureWidth > 0 && value0.textureHeight > 0) {
            if (field6535 == null) {
                field6535 = new SimpleFramebuffer(TEXT_DELUXE_SCENE_COPY, value0.textureWidth, value0.textureHeight, false);
            }
            if (field6535.textureWidth != value0.textureWidth || field6535.textureHeight != value0.textureHeight) {
                field6535.resize(value0.textureWidth, value0.textureHeight);
            }
            if (field6535.getColorAttachment() == null) {
                return null;
            } else {
                RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(value0.getColorAttachment(), field6535.getColorAttachment(), 0, 0, 0, 0, 0, value0.textureWidth, value0.textureHeight);
                field6536 = System.currentTimeMillis();
                return field6535.getColorAttachmentView();
            }
        } else {
            return null;
        }
    }
}
