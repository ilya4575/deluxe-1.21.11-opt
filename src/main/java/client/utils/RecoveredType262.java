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
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType262 implements MinecraftAccess {

    private static RecoveredType262 field16209;

    private static final RenderPipeline field16210 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType262.field16235)).withVertexShader(DeluxeClient.operation994(RecoveredType262.field16236)).withFragmentShader(DeluxeClient.operation994(RecoveredType262.field16237)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType262.TEXT_SAMPLER0_2).withSampler(RecoveredType262.TEXT_SAMPLER1_2).withUniform(RecoveredType262.TEXT_WETWORLDPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private GpuBuffer field16211;

    private GpuBuffer field16212;

    private static final float field16213 = 0.002F;

    private static final float field16214 = 0.002F;

    private static final float field16215 = 0.002F;

    private static final float field16216 = -1.0F;

    private static final float field16217 = -1.0F;

    private static final float field16218 = -1.0F;

    private static final float field16219 = -1.0F;

    private static final long field16220 = 208L;

    private static final long field16221 = 24000L;

    private static final float field16222 = 24000.0F;

    private static final float field16223 = 0.25F;

    private static final double field16224 = Math.PI;

    private static final double field16225 = 2.0;

    private static final float field16226 = 3.0F;

    private static final float field16227 = (float) (Math.PI * 2);

    private static final long field16228 = 100000L;

    private static final float field16229 = 1000.0F;

    private static final float field16230 = 255.0F;

    private static final float field16231 = 255.0F;

    private static final float field16232 = 255.0F;

    private static final float field16233 = 8.0F;

    private static final long field16234 = 208L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_WETWORLDPARAMS = "WetWorldParams";

    private static final String TEXT_DELUXE_WET_WORLD = "deluxe_wet_world";

    private static final String TEXT_DELUXE_WET_WORLD_PARAMS = "deluxe_wet_world_params";

    private static final String TEXT_DELUXE_WET_WORLD_QUAD = "deluxe_wet_world_quad";

    private static final String field16235 = "pipeline/wet_world";

    private static final String field16236 = "core/wet_world";

    private static final String field16237 = "core/wet_world";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_WETWORLDPARAMS_2 = "WetWorldParams";

    public static RecoveredType262 getInstance() {
        if (field16209 == null) {
            field16209 = new RecoveredType262();
        }
        return field16209;
    }

    private RecoveredType262() {
    }

    public void operation4786() {
        RecoveredType233.operation2394();
        if (this.field16211 != null && !this.field16211.isClosed()) {
            this.field16211.close();
        }
        this.field16211 = null;
        if (this.field16212 != null && !this.field16212.isClosed()) {
            this.field16212.close();
        }
        this.field16212 = null;
    }

    public void operation4788(Matrix4f value1, Matrix4f value2) {
        CustomWorld value3 = CustomWorld.getInstance();
        if (value3.isEnabled() && value3.field8111.isValueRestored1601() && DELUXE_CLIENT.world != null) {
            float floatValue4 = value3.field8112.isValueRestored1601() ? DELUXE_CLIENT.world.getRainGradient(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false)) : 1.0F;
            float floatValue5 = value3.field8114.getValueRestored2128() * floatValue4;
            float floatValue6 = value3.field8113.getValueRestored2128() * floatValue4;
            float floatValue7 = value3.field8115.getValueRestored2128() * floatValue4;
            if (floatValue5 <= field16213 && floatValue6 <= field16214 && floatValue7 <= field16215) {
                RecoveredType233.operation2394();
            } else {
                Framebuffer value8 = DELUXE_CLIENT.getFramebuffer();
                if (value8 != null && value8.getColorAttachment() != null && value8.getColorAttachmentView() != null && value8.getDepthAttachmentView() != null && value8.textureWidth > 0 && value8.textureHeight > 0) {
                    GpuTextureView value9 = RecoveredType233.operation2395(value8);
                    if (value9 != null) {
                        if (this.field16211 == null || this.field16211.isClosed()) {
                            BufferAllocator buffer10 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                            try {
                                BufferBuilder buffer11 = new BufferBuilder(buffer10, DrawMode.QUADS, VertexFormats.POSITION);
                                buffer11.vertex(field16216, field16217, 0.0F);
                                buffer11.vertex(field16218, 1.0F, 0.0F);
                                buffer11.vertex(1.0F, 1.0F, 0.0F);
                                buffer11.vertex(1.0F, field16219, 0.0F);
                                BuiltBuffer buffer12 = buffer11.end();
                                try {
                                    this.field16211 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WET_WORLD_QUAD, 32, buffer12.getBuffer());
                                } catch (Throwable exception23) {
                                    if (buffer12 != null) {
                                        try {
                                            buffer12.close();
                                        } catch (Throwable exception20) {
                                            exception23.addSuppressed(exception20);
                                        }
                                    }
                                    throw exception23;
                                }
                                if (buffer12 != null) {
                                    buffer12.close();
                                }
                            } catch (Throwable exception24) {
                                try {
                                    buffer10.close();
                                } catch (Throwable exception19) {
                                    exception24.addSuppressed(exception19);
                                }
                                throw exception24;
                            }
                            buffer10.close();
                        }
                        if (this.field16212 == null || this.field16212.isClosed()) {
                            this.field16212 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WET_WORLD_PARAMS, 136, field16220);
                        }
                        float floatValue25 = (float) (DELUXE_CLIENT.world.getTimeOfDay() % field16221) / field16222 - field16223;
                        if (floatValue25 < 0.0F) {
                            floatValue25++;
                        }
                        float floatValue26 = floatValue25 + (1.0F - (float) ((Math.cos(floatValue25 * field16224) + 1.0) / field16225) - floatValue25) / field16226;
                        float floatValue27 = floatValue26 * field16227;
                        int intValue13 = value3.field8119.isValueRestored1601() ? value3.field8120.getArgbRestored5027() : CustomWorld.operation2851();
                        MemoryStack value14 = MemoryStack.stackPush();
                        try {
                            ByteBuffer buffer15 = value14.calloc(208);
                            new Matrix4f(value2).mul(value1).get(0, buffer15);
                            new Matrix4f(value2).mul(value1).invert().get(64, buffer15);
                            buffer15.putFloat(128, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                            buffer15.putFloat(132, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                            buffer15.putFloat(136, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                            buffer15.putFloat(140, (float) (System.currentTimeMillis() % field16228) / field16229);
                            buffer15.putFloat(144, (intValue13 >> 16 & 0xFF) / field16230);
                            buffer15.putFloat(148, (intValue13 >> 8 & 0xFF) / field16231);
                            buffer15.putFloat(152, (intValue13 & 0xFF) / field16232);
                            buffer15.putFloat(156, floatValue5);
                            buffer15.putFloat(160, 0.0F);
                            buffer15.putFloat(164, (float) Math.cos(floatValue27));
                            buffer15.putFloat(168, (float) Math.sin(floatValue27));
                            buffer15.putFloat(172, floatValue7);
                            buffer15.putFloat(176, floatValue6);
                            buffer15.putFloat(180, value3.field8116.getValueRestored2128());
                            buffer15.putFloat(184, value3.field8117.isValueRestored1601() ? 1.0F : 0.0F);
                            buffer15.putFloat(188, value3.field8118.getValueRestored2128());
                            buffer15.putFloat(192, field16233);
                            buffer15.putFloat(196, value3.field8121.getValueRestored2128());
                            buffer15.putFloat(200, value3.field8122.getValueRestored2128());
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16212.slice(0L, field16234), buffer15);
                        } catch (Throwable exception22) {
                            if (value14 != null) {
                                try {
                                    value14.close();
                                } catch (Throwable exception18) {
                                    exception22.addSuppressed(exception18);
                                }
                            }
                            throw exception22;
                        }
                        if (value14 != null) {
                            value14.close();
                        }
                        RenderPass value28 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_WET_WORLD, value8.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value28.setPipeline(field16210);
                            value28.bindTexture(TEXT_SAMPLER0, value9, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            value28.bindTexture(TEXT_SAMPLER1, value8.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            value28.setUniform(TEXT_WETWORLDPARAMS, this.field16212);
                            value28.setVertexBuffer(0, this.field16211);
                            value28.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value28.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception21) {
                            if (value28 != null) {
                                try {
                                    value28.close();
                                } catch (Throwable exception17) {
                                    exception21.addSuppressed(exception17);
                                }
                            }
                            throw exception21;
                        }
                        if (value28 != null) {
                            value28.close();
                        }
                    }
                }
            }
        } else {
            this.operation4786();
        }
    }
}
