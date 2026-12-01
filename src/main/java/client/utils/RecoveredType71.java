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
import net.minecraft.util.math.BlockPos;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType71 implements MinecraftAccess {

    private static RecoveredType71 field9638;

    private static final RenderPipeline field9639 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType71.field9659)).withVertexShader(DeluxeClient.operation994(RecoveredType71.field9660)).withFragmentShader(DeluxeClient.operation994(RecoveredType71.field9661)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType71.TEXT_SAMPLER0_2).withSampler(RecoveredType71.TEXT_SAMPLER1_2).withSampler(RecoveredType71.TEXT_SAMPLER2_2).withUniform(RecoveredType71.TEXT_RAINSCREENPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private GpuBuffer field9640;

    private GpuBuffer field9641;

    private float field9642;

    private static final float field9643 = 0.06F;

    private static final float field9644 = 0.002F;

    private static final float field9645 = 0.002F;

    private static final float field9646 = -1.0F;

    private static final float field9647 = -1.0F;

    private static final float field9648 = -1.0F;

    private static final float field9649 = -1.0F;

    private static final float field9650 = 0.002F;

    private static final long field9651 = 128L;

    private static final long field9652 = 100000L;

    private static final float field9653 = 1000.0F;

    private static final float field9654 = 255.0F;

    private static final float field9655 = 255.0F;

    private static final float field9656 = 255.0F;

    private static final float field9657 = 64.0F;

    private static final long field9658 = 128L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_SAMPLER2 = "Sampler2";

    private static final String TEXT_RAINSCREENPARAMS = "RainScreenParams";

    private static final String TEXT_DELUXE_RAIN_SCREEN = "deluxe_rain_screen";

    private static final String TEXT_DELUXE_RAIN_SCREEN_PARAMS = "deluxe_rain_screen_params";

    private static final String TEXT_DELUXE_RAIN_SCREEN_QUAD = "deluxe_rain_screen_quad";

    private static final String field9659 = "pipeline/rain_screen";

    private static final String field9660 = "core/rain_screen";

    private static final String field9661 = "core/rain_screen";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_SAMPLER2_2 = "Sampler2";

    private static final String TEXT_RAINSCREENPARAMS_2 = "RainScreenParams";

    public static RecoveredType71 getInstance() {
        if (field9638 == null) {
            field9638 = new RecoveredType71();
        }
        return field9638;
    }

    private RecoveredType71() {
    }

    public void operation3212() {
        RecoveredType233.operation2394();
        if (this.field9640 != null && !this.field9640.isClosed()) {
            this.field9640.close();
        }
        this.field9640 = null;
        if (this.field9641 != null && !this.field9641.isClosed()) {
            this.field9641.close();
        }
        this.field9641 = null;
    }

    public void operation3213(Matrix4f value1, Matrix4f value2) {
        CustomWorld value3 = CustomWorld.getInstance();
        if (value3.isEnabled() && value3.field8123.isValueRestored1601() && DELUXE_CLIENT.world != null) {
            float floatValue4 = value3.field8124.isValueRestored1601() ? DELUXE_CLIENT.world.getRainGradient(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false)) : 1.0F;
            boolean flag5 = DELUXE_CLIENT.world.hasRain(BlockPos.ofFloored(DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos()));
            this.field9642 = this.field9642 + ((!flag5 && value3.field8124.isValueRestored1601() ? 0.0F : 1.0F) - this.field9642) * field9643;
            float floatValue6 = value3.field8130.getValueRestored2128() * floatValue4 * this.field9642;
            float floatValue7 = value3.field8131.getValueRestored2128() * floatValue4;
            if (floatValue6 <= field9644 && floatValue7 <= field9645) {
                RecoveredType233.operation2394();
            } else {
                Framebuffer value8 = DELUXE_CLIENT.getFramebuffer();
                if (value8 != null && value8.getColorAttachment() != null && value8.getColorAttachmentView() != null && value8.getDepthAttachmentView() != null && value8.textureWidth > 0 && value8.textureHeight > 0) {
                    if (this.field9640 == null || this.field9640.isClosed()) {
                        BufferAllocator buffer9 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                        try {
                            BufferBuilder buffer10 = new BufferBuilder(buffer9, DrawMode.QUADS, VertexFormats.POSITION);
                            buffer10.vertex(field9646, field9647, 0.0F);
                            buffer10.vertex(field9648, 1.0F, 0.0F);
                            buffer10.vertex(1.0F, 1.0F, 0.0F);
                            buffer10.vertex(1.0F, field9649, 0.0F);
                            BuiltBuffer buffer11 = buffer10.end();
                            try {
                                this.field9640 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_RAIN_SCREEN_QUAD, 32, buffer11.getBuffer());
                            } catch (Throwable exception21) {
                                if (buffer11 != null) {
                                    try {
                                        buffer11.close();
                                    } catch (Throwable exception18) {
                                        exception21.addSuppressed(exception18);
                                    }
                                }
                                throw exception21;
                            }
                            if (buffer11 != null) {
                                buffer11.close();
                            }
                        } catch (Throwable exception22) {
                            try {
                                buffer9.close();
                            } catch (Throwable exception17) {
                                exception22.addSuppressed(exception17);
                            }
                            throw exception22;
                        }
                        buffer9.close();
                    }
                    RecoveredType284.operation4880();
                    if (RecoveredType284.getField16484() != null) {
                        GpuTextureView value23 = RecoveredType233.operation2395(value8);
                        if (value23 != null) {
                            boolean flag24 = value3.field8132.isValueRestored1601() && floatValue7 > field9650;
                            if (this.field9641 == null || this.field9641.isClosed()) {
                                this.field9641 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_RAIN_SCREEN_PARAMS, 136, field9651);
                            }
                            int intValue25 = value3.field8133.isValueRestored1601() ? value3.field8134.getArgbRestored5027() : CustomWorld.operation2851();
                            MemoryStack value12 = MemoryStack.stackPush();
                            try {
                                ByteBuffer buffer13 = value12.calloc(128);
                                new Matrix4f(value2).mul(value1).invert().get(0, buffer13);
                                buffer13.putFloat(64, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                                buffer13.putFloat(68, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                                buffer13.putFloat(72, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                                buffer13.putFloat(76, (float) (System.currentTimeMillis() % field9652) / field9653);
                                buffer13.putFloat(80, (intValue25 >> 16 & 0xFF) / field9654);
                                buffer13.putFloat(84, (intValue25 >> 8 & 0xFF) / field9655);
                                buffer13.putFloat(88, (intValue25 & 0xFF) / field9656);
                                buffer13.putFloat(92, (float) value8.textureWidth / value8.textureHeight);
                                buffer13.putFloat(96, floatValue6);
                                buffer13.putFloat(100, floatValue7);
                                buffer13.putFloat(104, field9657);
                                buffer13.putFloat(112, RecoveredType284.field16479);
                                buffer13.putFloat(116, RecoveredType284.field16480);
                                buffer13.putFloat(120, RecoveredType284.field16481);
                                buffer13.putFloat(124, flag24 ? 1.0F : 0.0F);
                                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field9641.slice(0L, field9658), buffer13);
                            } catch (Throwable exception20) {
                                if (value12 != null) {
                                    try {
                                        value12.close();
                                    } catch (Throwable exception16) {
                                        exception20.addSuppressed(exception16);
                                    }
                                }
                                throw exception20;
                            }
                            if (value12 != null) {
                                value12.close();
                            }
                            RenderPass value26 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_RAIN_SCREEN, value8.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                            try {
                                value26.setPipeline(field9639);
                                value26.bindTexture(TEXT_SAMPLER0, value23, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                                value26.bindTexture(TEXT_SAMPLER1, value8.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                                value26.bindTexture(TEXT_SAMPLER2, RecoveredType284.getField16484(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                                value26.setUniform(TEXT_RAINSCREENPARAMS, this.field9641);
                                value26.setVertexBuffer(0, this.field9640);
                                value26.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                                value26.drawIndexed(0, 0, 6, 1);
                            } catch (Throwable exception19) {
                                if (value26 != null) {
                                    try {
                                        value26.close();
                                    } catch (Throwable exception15) {
                                        exception19.addSuppressed(exception15);
                                    }
                                }
                                throw exception19;
                            }
                            if (value26 != null) {
                                value26.close();
                            }
                        }
                    }
                }
            }
        } else {
            this.operation3212();
        }
    }
}
