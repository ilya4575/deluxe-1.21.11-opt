package client.utils;

import client.DeluxeClient;
import client.modules.render.JumpCircle;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType221 {

    private static RecoveredType221 field5994;

    private static final RenderPipeline field5995 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType221.field6034)).withVertexShader(DeluxeClient.operation994(RecoveredType221.field6035)).withFragmentShader(DeluxeClient.operation994(RecoveredType221.field6036)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType221.TEXT_SAMPLER0_2).withSampler(RecoveredType221.TEXT_SAMPLER1_2).withUniform(RecoveredType221.TEXT_JUMPCIRCLEPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private SimpleFramebuffer field5996;

    private GpuBuffer field5997;

    private GpuBuffer field5998;

    private static final long field5999 = 5000L;

    private long field6000;

    private static final long field6001 = 5000L;

    private static final String TEXT_DELUXE_JUMP_CIRCLE_SCENE = "deluxe_jump_circle_scene";

    private static final float field6002 = -1.0F;

    private static final float field6003 = -1.0F;

    private static final float field6004 = -1.0F;

    private static final float field6005 = -1.0F;

    private static final long field6006 = 2416L;

    private static final float field6007 = 3.0F;

    private static final float field6008 = 0.5F;

    private static final float field6009 = -1.0F;

    private static final float field6010 = -1.0F;

    private static final float field6011 = 255.0F;

    private static final float field6012 = 255.0F;

    private static final float field6013 = 255.0F;

    private static final String field6014 = "Вода";

    private static final float field6015 = 0.05F;

    private static final float field6016 = -1.0F;

    private static final float field6017 = -1.0F;

    private static final float field6018 = 1.35F;

    private static final float field6019 = 1.35F;

    private static final float field6020 = 0.05F;

    private static final float field6021 = -1.0F;

    private static final float field6022 = -1.0F;

    private static final long field6023 = 2416L;

    private static final float field6024 = -1.0F;

    private static final float field6025 = 0.5F;

    private static final float field6026 = 0.5F;

    private static final float field6027 = -1.0F;

    private static final float field6028 = 0.5F;

    private static final float field6029 = 0.5F;

    private static final float field6030 = 0.5F;

    private static final float field6031 = 0.5F;

    private static final float field6032 = 0.5F;

    private static final float field6033 = 0.5F;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_JUMPCIRCLEPARAMS = "JumpCircleParams";

    private static final String TEXT_DELUXE_JUMP_CIRCLE = "deluxe_jump_circle";

    private static final String TEXT_DELUXE_JUMP_CIRCLE_PARAMS = "deluxe_jump_circle_params";

    private static final String TEXT_DELUXE_JUMP_CIRCLE_QUAD = "deluxe_jump_circle_quad";

    private static final String field6034 = "pipeline/jump_circle";

    private static final String field6035 = "core/jump_circle";

    private static final String field6036 = "core/jump_circle";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_JUMPCIRCLEPARAMS_2 = "JumpCircleParams";

    private RecoveredType221() {
    }

    public static RecoveredType221 getInstance() {
        if (field5994 == null) {
            field5994 = new RecoveredType221();
        }
        return field5994;
    }

    public void operation2190(Matrix4f value1, Matrix4f value2) {
        JumpCircle value3 = JumpCircle.getInstance();
        MinecraftClient client4 = MinecraftClient.getInstance();
        if (!value3.isEnabled() || client4.world == null || client4.player == null) {
            this.operation2192();
        } else if (value3.getField5244().isEmpty()) {
            if (this.field6000 == 0L) {
                this.field6000 = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.field6000 > field6001) {
                this.operation2192();
            }
        } else {
            this.field6000 = 0L;
            Framebuffer value5 = client4.getFramebuffer();
            if (value5 != null && value5.getColorAttachment() != null && value5.getColorAttachmentView() != null && value5.getDepthAttachmentView() != null && value5.textureWidth > 0 && value5.textureHeight > 0) {
                if (this.field5996 == null) {
                    this.field5996 = new SimpleFramebuffer(TEXT_DELUXE_JUMP_CIRCLE_SCENE, value5.textureWidth, value5.textureHeight, false);
                }
                if (this.field5996.textureWidth != value5.textureWidth || this.field5996.textureHeight != value5.textureHeight) {
                    this.field5996.resize(value5.textureWidth, value5.textureHeight);
                }
                if (this.field5997 == null || this.field5997.isClosed()) {
                    BufferAllocator buffer6 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                    try {
                        BufferBuilder buffer7 = new BufferBuilder(buffer6, DrawMode.QUADS, VertexFormats.POSITION);
                        buffer7.vertex(field6002, field6003, 0.0F);
                        buffer7.vertex(field6004, 1.0F, 0.0F);
                        buffer7.vertex(1.0F, 1.0F, 0.0F);
                        buffer7.vertex(1.0F, field6005, 0.0F);
                        BuiltBuffer buffer8 = buffer7.end();
                        try {
                            this.field5997 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_JUMP_CIRCLE_QUAD, 32, buffer8.getBuffer());
                        } catch (Throwable exception35) {
                            if (buffer8 != null) {
                                try {
                                    buffer8.close();
                                } catch (Throwable exception33) {
                                    exception35.addSuppressed(exception33);
                                }
                            }
                            throw exception35;
                        }
                        if (buffer8 != null) {
                            buffer8.close();
                        }
                    } catch (Throwable exception37) {
                        try {
                            buffer6.close();
                        } catch (Throwable exception32) {
                            exception37.addSuppressed(exception32);
                        }
                        throw exception37;
                    }
                    buffer6.close();
                }
                if (this.field5998 == null || this.field5998.isClosed()) {
                    this.field5998 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_JUMP_CIRCLE_PARAMS, 136, field6006);
                }
                Matrix4f value38 = new Matrix4f(value2).mul(value1);
                Vec3d position39 = client4.gameRenderer.getCamera().getCameraPos();
                int intValue40 = value3.field5242.isValueRestored1601() ? value3.field5243.getArgbRestored5027() : RecoveredType293.field16524;
                float floatValue9 = value3.field5236.getValueRestored2128() + value3.field5237.getValueRestored2128() * field6007 + field6008;
                Vector4f value10 = new Vector4f();
                float floatValue11 = 1.0F;
                float floatValue12 = 1.0F;
                float floatValue13 = field6009;
                float floatValue14 = field6010;
                boolean flag15 = false;
                int intValue16 = 0;
                MemoryStack value17 = MemoryStack.stackPush();
                label290: {
                    try {
                        ByteBuffer buffer18 = value17.calloc(2416);
                        new Matrix4f(value38).invert().get(0, buffer18);
                        buffer18.putFloat(64, value3.field5236.getValueRestored2128());
                        buffer18.putFloat(68, value3.field5237.getValueRestored2128());
                        buffer18.putFloat(76, value3.field5238.getValueRestored2128());
                        buffer18.putFloat(80, (intValue40 >> 16 & 0xFF) / field6011);
                        buffer18.putFloat(84, (intValue40 >> 8 & 0xFF) / field6012);
                        buffer18.putFloat(88, (intValue40 & 0xFF) / field6013);
                        buffer18.putFloat(92, 1.0F);
                        buffer18.putFloat(96, value3.field5240.isValueRestored1601() ? 1.0F : 0.0F);
                        buffer18.putFloat(100, value3.field5239.operation5067(field6014) ? 1.0F : 0.0F);
                        Iterator value19 = value3.getField5244().iterator();
                        label215: while (true) {
                            JumpCircle.NestedType556 value20;
                            float floatValue21;
                            float floatValue22;
                            float floatValue23;
                            while (true) {
                                if (!value19.hasNext()) {
                                    break label215;
                                }
                                value20 = (JumpCircle.NestedType556) value19.next();
                                if (intValue16 >= 16) {
                                    break label215;
                                }
                                floatValue21 = (float) (value20.field5290() - position39.x);
                                floatValue22 = (float) (value20.field5291() - position39.y);
                                floatValue23 = (float) (value20.field5292() - position39.z);
                                value10.set(floatValue21, floatValue22, floatValue23, 1.0F);
                                value38.transform(value10);
                                if (!(value10.w <= field6015)) {
                                    boolean flag24 = false;
                                    float floatValue25 = 1.0F;
                                    float floatValue26 = 1.0F;
                                    float floatValue27 = field6016;
                                    float floatValue28 = field6017;
                                    for (int index29 = 0; index29 < 8; index29++) {
                                        value10.set((index29 & 1) == 0 ? floatValue21 - floatValue9 : floatValue21 + floatValue9, (index29 & 2) == 0 ? floatValue22 - field6018 : floatValue22 + field6019, (index29 & 4) == 0 ? floatValue23 - floatValue9 : floatValue23 + floatValue9, 1.0F);
                                        value38.transform(value10);
                                        if (value10.w <= field6020) {
                                            flag24 = true;
                                            break;
                                        }
                                        floatValue25 = Math.min(floatValue25, value10.x / value10.w);
                                        floatValue27 = Math.max(floatValue27, value10.x / value10.w);
                                        floatValue26 = Math.min(floatValue26, value10.y / value10.w);
                                        floatValue28 = Math.max(floatValue28, value10.y / value10.w);
                                    }
                                    if (flag24) {
                                        flag15 = true;
                                        break;
                                    }
                                    if (!(floatValue27 < field6021) && !(floatValue25 > 1.0F) && !(floatValue28 < field6022) && !(floatValue26 > 1.0F)) {
                                        floatValue11 = Math.min(floatValue11, floatValue25);
                                        floatValue13 = Math.max(floatValue13, floatValue27);
                                        floatValue12 = Math.min(floatValue12, floatValue26);
                                        floatValue14 = Math.max(floatValue14, floatValue28);
                                        break;
                                    }
                                }
                            }
                            buffer18.putFloat(112 + intValue16 * 16, floatValue21);
                            buffer18.putFloat(116 + intValue16 * 16, floatValue22);
                            buffer18.putFloat(120 + intValue16 * 16, floatValue23);
                            buffer18.putFloat(124 + intValue16 * 16, value3.operation2100(value20));
                            for (int index46 = 0; index46 < 32; index46++) {
                                buffer18.putFloat(368 + intValue16 * 128 + index46 * 4, value20.wallDistBlocks()[index46]);
                            }
                            intValue16++;
                        }
                        if (intValue16 == 0) {
                            break label290;
                        }
                        buffer18.putFloat(72, intValue16);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field5998.slice(0L, field6023), buffer18);
                    } catch (Throwable exception36) {
                        if (value17 != null) {
                            try {
                                value17.close();
                            } catch (Throwable exception31) {
                                exception36.addSuppressed(exception31);
                            }
                        }
                        throw exception36;
                    }
                    if (value17 != null) {
                        value17.close();
                    }
                    int intValue41 = 0;
                    int intValue42 = 0;
                    int intValue43 = value5.textureWidth;
                    int intValue44 = value5.textureHeight;
                    if (!flag15) {
                        intValue41 = Math.max(0, (int) Math.floor((Math.max(floatValue11, field6024) * field6025 + field6026) * value5.textureWidth) - 8);
                        intValue42 = Math.max(0, (int) Math.floor((Math.max(floatValue12, field6027) * field6028 + field6029) * value5.textureHeight) - 8);
                        intValue43 = Math.min(value5.textureWidth, (int) Math.ceil((Math.min(floatValue13, 1.0F) * field6030 + field6031) * value5.textureWidth) + 8) - intValue41;
                        intValue44 = Math.min(value5.textureHeight, (int) Math.ceil((Math.min(floatValue14, 1.0F) * field6032 + field6033) * value5.textureHeight) + 8) - intValue42;
                        if (intValue43 <= 0 || intValue44 <= 0) {
                            return;
                        }
                    }
                    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(value5.getColorAttachment(), this.field5996.getColorAttachment(), 0, 0, 0, 0, 0, value5.textureWidth, value5.textureHeight);
                    RenderPass value45 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_JUMP_CIRCLE, value5.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value45.setPipeline(field5995);
                        value45.enableScissor(intValue41, intValue42, intValue43, intValue44);
                        value45.bindTexture(TEXT_SAMPLER0, value5.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                        value45.bindTexture(TEXT_SAMPLER1, this.field5996.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                        value45.setUniform(TEXT_JUMPCIRCLEPARAMS, this.field5998);
                        value45.setVertexBuffer(0, this.field5997);
                        value45.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value45.drawIndexed(0, 0, 6, 1);
                    } catch (Throwable exception34) {
                        if (value45 != null) {
                            try {
                                value45.close();
                            } catch (Throwable exception30) {
                                exception34.addSuppressed(exception30);
                            }
                        }
                        throw exception34;
                    }
                    if (value45 != null) {
                        value45.close();
                    }
                    return;
                }
                if (value17 != null) {
                    value17.close();
                }
            }
        }
    }

    public void operation2192() {
        if (this.field5996 != null) {
            this.field5996.delete();
            this.field5996 = null;
        }
        if (this.field5997 != null && !this.field5997.isClosed()) {
            this.field5997.close();
        }
        this.field5997 = null;
        if (this.field5998 != null && !this.field5998.isClosed()) {
            this.field5998.close();
        }
        this.field5998 = null;
    }
}
