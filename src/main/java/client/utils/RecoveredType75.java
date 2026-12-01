package client.utils;

import client.DeluxeClient;
import client.modules.render.CustomWorld;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType75 {

    private static RecoveredType75 field9725;

    private static final RenderPipeline field9726 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType75.field9735)).withVertexShader(DeluxeClient.operation994(RecoveredType75.field9736)).withFragmentShader(DeluxeClient.operation994(RecoveredType75.field9737)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType75.TEXT_SAMPLER0_2).withUniform(RecoveredType75.TEXT_SATURATIONPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private GpuBuffer field9727;

    private GpuBuffer field9728;

    private static final float field9729 = -1.0F;

    private static final float field9730 = -1.0F;

    private static final float field9731 = -1.0F;

    private static final float field9732 = -1.0F;

    private static final long field9733 = 16L;

    private static final long field9734 = 16L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SATURATIONPARAMS = "SaturationParams";

    private static final String TEXT_DELUXE_SATURATION = "deluxe_saturation";

    private static final String TEXT_DELUXE_SATURATION_PARAMS = "deluxe_saturation_params";

    private static final String TEXT_DELUXE_SATURATION_QUAD = "deluxe_saturation_quad";

    private static final String field9735 = "pipeline/saturation";

    private static final String field9736 = "core/saturation";

    private static final String field9737 = "core/saturation";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SATURATIONPARAMS_2 = "SaturationParams";

    public void operation3229() {
        RecoveredType233.operation2394();
        if (this.field9727 != null && !this.field9727.isClosed()) {
            this.field9727.close();
        }
        this.field9727 = null;
        if (this.field9728 != null && !this.field9728.isClosed()) {
            this.field9728.close();
        }
        this.field9728 = null;
    }

    public static RecoveredType75 getInstance() {
        if (field9725 == null) {
            field9725 = new RecoveredType75();
        }
        return field9725;
    }

    public void operation3232() {
        if (CustomWorld.getInstance().isEnabled() && CustomWorld.getInstance().field8101.getValueRestored2128() != 1.0F) {
            Framebuffer value1 = MinecraftClient.getInstance().getFramebuffer();
            if (value1 != null && value1.getColorAttachment() != null && value1.getColorAttachmentView() != null && value1.textureWidth > 0 && value1.textureHeight > 0) {
                GpuTextureView value2 = RecoveredType233.operation2395(value1);
                if (value2 != null) {
                    if (this.field9727 == null || this.field9727.isClosed()) {
                        BufferAllocator buffer3 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                        try {
                            BufferBuilder buffer4 = new BufferBuilder(buffer3, DrawMode.QUADS, VertexFormats.POSITION);
                            buffer4.vertex(field9729, field9730, 0.0F);
                            buffer4.vertex(field9731, 1.0F, 0.0F);
                            buffer4.vertex(1.0F, 1.0F, 0.0F);
                            buffer4.vertex(1.0F, field9732, 0.0F);
                            BuiltBuffer buffer5 = buffer4.end();
                            try {
                                this.field9727 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SATURATION_QUAD, 32, buffer5.getBuffer());
                            } catch (Throwable exception14) {
                                if (buffer5 != null) {
                                    try {
                                        buffer5.close();
                                    } catch (Throwable exception11) {
                                        exception14.addSuppressed(exception11);
                                    }
                                }
                                throw exception14;
                            }
                            if (buffer5 != null) {
                                buffer5.close();
                            }
                        } catch (Throwable exception15) {
                            try {
                                buffer3.close();
                            } catch (Throwable exception10) {
                                exception15.addSuppressed(exception10);
                            }
                            throw exception15;
                        }
                        buffer3.close();
                    }
                    if (this.field9728 == null || this.field9728.isClosed()) {
                        this.field9728 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SATURATION_PARAMS, 136, field9733);
                    }
                    MemoryStack value16 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer18 = value16.calloc(16);
                        buffer18.putFloat(0, CustomWorld.getInstance().field8101.getValueRestored2128());
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field9728.slice(0L, field9734), buffer18);
                    } catch (Throwable exception13) {
                        if (value16 != null) {
                            try {
                                value16.close();
                            } catch (Throwable exception9) {
                                exception13.addSuppressed(exception9);
                            }
                        }
                        throw exception13;
                    }
                    if (value16 != null) {
                        value16.close();
                    }
                    RenderPass value17 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SATURATION, value1.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value17.setPipeline(field9726);
                        value17.bindTexture(TEXT_SAMPLER0, value2, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                        value17.setUniform(TEXT_SATURATIONPARAMS, this.field9728);
                        value17.setVertexBuffer(0, this.field9727);
                        value17.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value17.drawIndexed(0, 0, 6, 1);
                    } catch (Throwable exception12) {
                        if (value17 != null) {
                            try {
                                value17.close();
                            } catch (Throwable exception8) {
                                exception12.addSuppressed(exception8);
                            }
                        }
                        throw exception12;
                    }
                    if (value17 != null) {
                        value17.close();
                    }
                }
            }
        } else {
            this.operation3229();
        }
    }

    private RecoveredType75() {
    }
}
