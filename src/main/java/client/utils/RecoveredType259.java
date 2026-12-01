package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType259 implements AutoCloseable {

    private static final int field16124 = 438;

    private static final int field16125 = 7;

    private static final int field16126 = 4;

    private static final int field16127 = 49056;

    private static volatile RecoveredType259 field16128;

    public static final RenderPipeline field16129 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4763(RecoveredType259.field16148)).withVertexShader(operation4763(RecoveredType259.field16149)).withFragmentShader(operation4763(RecoveredType259.field16150)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType259.TEXT_SAMPLER0).withUniform(RecoveredType259.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType259.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType259.TEXT_GLASSOUTLINEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType156> field16130 = new ArrayList<>(128);

    private final List<RecoveredType177> field16131 = new ArrayList<>(128);

    private DrawContext field16132;

    private GpuBuffer field16133;

    private boolean field16134 = true;

    private static final String TEXT_GLASSOUTLINEPARAMSARRAY = "GlassOutlineParamsArray";

    private static final float field16135 = 30.0F;

    private static final long field16136 = 49056L;

    private static final long field16137 = 49056L;

    private static final int field16138 = 49056;

    private static final float field16139 = 0.001F;

    private static final float field16140 = 0.5F;

    private static final float field16141 = 0.5F;

    private static final float field16142 = 0.001F;

    private static final float field16143 = 0.001F;

    private static final float field16144 = 255.0F;

    private static final float field16145 = 255.0F;

    private static final float field16146 = 255.0F;

    private static final float field16147 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_OUTLINE_GLASS_PARAMS = "deluxe_outline_glass_params";

    private static final String field16148 = "pipeline/outline_glass";

    private static final String field16149 = "core/outline_glass";

    private static final String field16150 = "core/outline_glass";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_GLASSOUTLINEPARAMSARRAY_2 = "GlassOutlineParamsArray";

    public void operation4761() {
        if (!this.field16130.isEmpty() && this.field16134) {
            GpuBuffer buffer1 = this.operation4772();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_4 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation4767(value2_4, this.field16130);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field16134 = false;
                    } catch (Throwable exception6) {
                        if (value2_4 != null) {
                            try {
                                value2_4.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_4 != null) {
                        value2_4.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field16134 = true;
                }
            }
        }
    }

    private RecoveredType156 operation4762(RecoveredType156 value1) {
        float floatValue2_2 = Math.max(0.0F, Math.min(value1.width(), value1.height()) * field16140);
        float floatValue3 = Math.max(0.0F, Math.min(value1.width(), value1.height()) * field16141);
        return new RecoveredType156(value1.field11365(), value1.field11366(), value1.width(), value1.height(), operation4781(value1.radiusTopLeft(), 0.0F, floatValue2_2), operation4781(value1.radiusTopRight(), 0.0F, floatValue2_2), operation4781(value1.radiusBottomRight(), 0.0F, floatValue2_2), operation4781(value1.radiusBottomLeft(), 0.0F, floatValue2_2), operation4781(value1.thickness(), 0.0F, floatValue3), value1.color(), operation4781(value1.globalAlpha(), 0.0F, 1.0F), Math.max(value1.fresnelPower(), field16142), value1.fresnelColor(), operation4781(value1.baseAlpha(), 0.0F, 1.0F), value1.fresnelInvert(), operation4781(value1.fresnelMix(), 0.0F, 1.0F), value1.distortStrength(), Math.max(value1.squirt(), field16143), Math.max(value1.smoothness(), 0.0F), value1.field11367());
    }

    private static Identifier operation4763(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public static RecoveredType259 operation4764() {
        RecoveredType259 value0 = field16128;
        if (value0 == null) {
            synchronized (RecoveredType259.class) {
                value0 = field16128;
                if (value0 == null) {
                    value0 = new RecoveredType259();
                    field16128 = value0;
                }
            }
        }
        return value0;
    }

    private void operation4765() {
        if (this.field16133 != null) {
            this.field16133.close();
            this.field16133 = null;
        }
    }

    public boolean operation4766(RenderPipeline value1_2) {
        return value1_2 == field16129;
    }

    private ByteBuffer operation4767(MemoryStack value1_3, List<RecoveredType156> list2) {
        ByteBuffer buffer3_2 = value1_3.calloc(Math.min(field16138, list2.size() * 7 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType156 value5 = (RecoveredType156) list2.get(index4);
            int index6 = index4 * 7 * 4 * 4;
            buffer3_2.putFloat(index6, value5.radiusTopLeft());
            buffer3_2.putFloat(index6 + 4, value5.radiusTopRight());
            buffer3_2.putFloat(index6 + 8, value5.radiusBottomRight());
            buffer3_2.putFloat(index6 + 12, value5.radiusBottomLeft());
            buffer3_2.putFloat(index6 + 16, value5.width());
            buffer3_2.putFloat(index6 + 20, value5.height());
            buffer3_2.putFloat(index6 + 24, value5.thickness());
            buffer3_2.putFloat(index6 + 28, value5.smoothness());
            buffer3_2.putFloat(index6 + 32, value5.globalAlpha());
            buffer3_2.putFloat(index6 + 36, value5.fresnelPower());
            buffer3_2.putFloat(index6 + 40, value5.baseAlpha());
            buffer3_2.putFloat(index6 + 44, value5.fresnelMix());
            operation4779(buffer3_2, index6 + 48, value5.fresnelColor());
            buffer3_2.putFloat(index6 + 64, value5.fresnelInvert() ? 1.0F : 0.0F);
            buffer3_2.putFloat(index6 + 68, value5.distortStrength());
            buffer3_2.putFloat(index6 + 72, value5.field11367());
            buffer3_2.putFloat(index6 + 76, Math.max(value5.squirt(), field16139));
            operation4779(buffer3_2, index6 + 80, value5.color());
            RecoveredType177 value7 = index4 < this.field16131.size() ? this.field16131.get(index4) : null;
            if (value7 != null) {
                buffer3_2.putFloat(index6 + 96, value7.field11937);
                buffer3_2.putFloat(index6 + 100, value7.field11938);
                buffer3_2.putFloat(index6 + 104, value7.field11939);
                buffer3_2.putFloat(index6 + 108, value7.field11940);
            }
        }
        buffer3_2.position(0);
        return buffer3_2;
    }

    public void operation4768(RenderPass value1_4) {
        if (value1_4 != null && !this.field16130.isEmpty()) {
            GpuBuffer buffer2 = this.operation4770();
            if (buffer2 != null) {
                value1_4.setUniform(TEXT_GLASSOUTLINEPARAMSARRAY, buffer2);
            }
        }
    }

    private RecoveredType259() {
    }

    public void operation4769(DrawContext drawContext1, RecoveredType156 value2) {
        this.setField16132(drawContext1);
        this.operation4775(value2);
        this.operation4780();
    }

    private GpuBuffer operation4770() {
        if (!this.field16134 && this.field16133 != null) {
            return this.field16133;
        } else {
            this.operation4761();
            if (!this.field16134 && this.field16133 != null) {
                return this.field16133;
            } else {
                this.operation4765();
                this.operation4761();
                return this.field16133;
            }
        }
    }

    public static void operation4771() {
        RecoveredType259 value0_2 = field16128;
        if (value0_2 != null) {
            value0_2.close();
            field16128 = null;
        }
    }

    private GpuBuffer operation4772() {
        if (this.field16133 != null && !this.field16133.isClosed() && this.field16133.size() >= field16136) {
            return this.field16133;
        } else {
            this.operation4765();
            try {
                this.field16133 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_GLASS_PARAMS, 136, field16137);
                return this.field16133;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void setField16132(DrawContext drawContext1_2) {
        this.field16132 = drawContext1_2;
    }

    private void operation4774(DrawContext drawContext1_3, RecoveredType156 value2_2) {
        if (drawContext1_3 != null && value2_2 != null && value2_2.visible()) {
            try {
                RecoveredType156 value3 = this.operation4762(value2_2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_3);
                RecoveredType177 value5_2 = new RecoveredType177();
                RecoveredType256.operation2552().operation2571(drawContext1_3, new RecoveredType210(value3.field11365(), value3.field11366(), value3.width(), value3.height(), value3.radiusTopLeft(), value3.radiusTopRight(), value3.radiusBottomRight(), value3.radiusBottomLeft(), 1.0F, field16135, -1), value5_2);
                ((DrawContextAccessor) drawContext1_3).getGuiRenderState().addSimpleElement(new RecoveredType241(value4, value3, RecoveredType324.operation2920(), value5_2));
            } catch (RuntimeException exception6_2) {
            }
        }
    }

    public void operation4775(RecoveredType156 value1_5) {
        this.operation4774(this.field16132, value1_5);
    }

    @Override
    public void close() {
        this.field16130.clear();
        this.field16131.clear();
        this.field16132 = null;
        this.operation4765();
    }

    int operation4777(RecoveredType156 value1_6, RecoveredType177 value2_3) {
        int intValue3 = this.field16130.size();
        if (intValue3 == 438) {
            return -1;
        } else {
            this.field16130.add(value1_6);
            this.field16131.add(value2_3);
            this.field16134 = true;
            return intValue3;
        }
    }

    public void operation4778() {
        this.field16130.clear();
        this.field16131.clear();
        this.field16134 = false;
    }

    private static void operation4779(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field16144);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field16145);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field16146);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field16147);
    }

    public void operation4780() {
        this.field16132 = null;
    }

    private static float operation4781(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }
}
