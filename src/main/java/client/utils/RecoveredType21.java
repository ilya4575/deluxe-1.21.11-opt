package client.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.util.BufferAllocator;

final class RecoveredType21 {

    private static final Map<Float, GpuBuffer> field715 = new HashMap<>();

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DELUXEBLURRECT = "DeluxeBlurRect";

    private static final float field716 = -1.0F;

    private static final float field717 = -1.0F;

    private static final float field718 = -1.0F;

    private static final float field719 = -1.0F;

    private static final String TEXT_DELUXE_SHAPE_BLUR_QUAD = "deluxe_shape_blur_quad";

    private static final String TEXT_DELUXE_SHAPE_BLUR_PASS = "deluxe_shape_blur_pass";

    static void operation693(RenderPipeline value0, Framebuffer value1, GpuTextureView value2, GpuSampler value3, GpuBuffer buffer4, int[] intValue5) {
        operation700(value0, value1, value2, value3, 0.0F, buffer4, intValue5);
    }

    static void operation694(RenderPipeline value0_2, Framebuffer value1_2, GpuTextureView value2_2, GpuSampler value3_2, float floatValue4, int[] intValue5_2) {
        operation700(value0_2, value1_2, value2_2, value3_2, floatValue4, null, intValue5_2);
    }

    static void operation695(RenderPipeline value0_3, Framebuffer value1_3, GpuTextureView value2_3, GpuSampler value3_3, float floatValue4_2) {
        operation700(value0_3, value1_3, value2_3, value3_3, floatValue4_2, null, null);
    }

    static RecoveredType21.NestedType456 operation696() {
        return new RecoveredType21.NestedType456();
    }

    private RecoveredType21() {
    }

    private static GpuBuffer operation698(float floatValue0) {
        GpuBuffer buffer1 = field715.get(floatValue0);
        if (buffer1 != null && !buffer1.isClosed()) {
            return buffer1;
        } else {
            BufferAllocator buffer2 = new BufferAllocator(4 * RecoveredType316.field8037.getVertexSize());
            GpuBuffer buffer6;
            try {
                BufferBuilder buffer3 = new BufferBuilder(buffer2, DrawMode.QUADS, RecoveredType316.field8037);
                buffer3.vertex(field716, 1.0F, 0.0F).texture(0.0F, 1.0F).lineWidth(floatValue0);
                buffer3.vertex(field717, field718, 0.0F).texture(0.0F, 0.0F).lineWidth(floatValue0);
                buffer3.vertex(1.0F, field719, 0.0F).texture(1.0F, 0.0F).lineWidth(floatValue0);
                buffer3.vertex(1.0F, 1.0F, 0.0F).texture(1.0F, 1.0F).lineWidth(floatValue0);
                BuiltBuffer buffer4_3 = buffer3.end();
                try {
                    GpuBuffer buffer5_2 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SHAPE_BLUR_QUAD, 32, buffer4_3.getBuffer());
                    field715.put(floatValue0, buffer5_2);
                    buffer6 = buffer5_2;
                } catch (Throwable exception9) {
                    if (buffer4_3 != null) {
                        try {
                            buffer4_3.close();
                        } catch (Throwable exception8) {
                            exception9.addSuppressed(exception8);
                        }
                    }
                    throw exception9;
                }
                if (buffer4_3 != null) {
                    buffer4_3.close();
                }
            } catch (Throwable exception10) {
                try {
                    buffer2.close();
                } catch (Throwable exception7) {
                    exception10.addSuppressed(exception7);
                }
                throw exception10;
            }
            buffer2.close();
            return buffer6;
        }
    }

    static void operation699(RenderPipeline value0_4, Framebuffer value1_4, GpuTextureView value2_4, GpuSampler value3_4, GpuBuffer buffer4_2) {
        operation700(value0_4, value1_4, value2_4, value3_4, 0.0F, buffer4_2, null);
    }

    private static void operation700(RenderPipeline value0_5, Framebuffer value1_5, GpuTextureView value2_5, GpuSampler value3_5, float floatValue4_3, GpuBuffer buffer5, int[] intValue6) {
        if (value0_5 != null && value1_5 != null && value2_5 != null && value3_5 != null && value1_5.getColorAttachmentView() != null) {
            GpuBuffer buffer7 = operation698(floatValue4_3);
            ShapeIndexBuffer buffer8 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
            GpuBuffer buffer9 = buffer8.getIndexBuffer(6);
            RenderPass value10 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SHAPE_BLUR_PASS, value1_5.getColorAttachmentView(), intValue6 == null ? OptionalInt.of(0) : OptionalInt.empty());
            try {
                value10.setPipeline(value0_5);
                if (intValue6 != null) {
                    value10.enableScissor(intValue6[0], intValue6[1], intValue6[2], intValue6[3]);
                }
                value10.bindTexture(TEXT_SAMPLER0, value2_5, value3_5);
                if (buffer5 != null) {
                    value10.setUniform(TEXT_DELUXEBLURRECT, buffer5);
                }
                value10.setVertexBuffer(0, buffer7);
                value10.setIndexBuffer(buffer9, buffer8.getIndexType());
                value10.drawIndexed(0, 0, 6, 1);
            } catch (Throwable exception14) {
                if (value10 != null) {
                    try {
                        value10.close();
                    } catch (Throwable exception13) {
                        exception14.addSuppressed(exception13);
                    }
                }
                throw exception14;
            }
            if (value10 != null) {
                value10.close();
            }
        }
    }

    static final class NestedType456 implements AutoCloseable {

        private static final int field720 = 36160;

        @Override
        public void close() {
            GlStateManager._glBindFramebuffer(field720, 0);
            Framebuffer value1_6 = MinecraftClient.getInstance().getFramebuffer();
            if (value1_6 != null) {
                GlStateManager._viewport(0, 0, value1_6.textureWidth, value1_6.textureHeight);
            }
            GlStateManager._disableScissorTest();
        }
    }
}
