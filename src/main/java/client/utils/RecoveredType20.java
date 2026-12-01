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

public final class RecoveredType20 implements AutoCloseable {

    private static final int field736 = 448;

    private static final int field737 = 8;

    private static final int field738 = 4;

    private static final int field739 = 57344;

    private static volatile RecoveredType20 field740;

    public static final RenderPipeline field741 = RenderPipeline.builder(new Snippet[0]).withLocation(operation730(RecoveredType20.field760)).withVertexShader(operation730(RecoveredType20.field761)).withFragmentShader(operation730(RecoveredType20.field762)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType20.TEXT_SAMPLER0).withUniform(RecoveredType20.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType20.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType20.TEXT_GLASSPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType20.TEXT_PALETTEPARAMS_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType20.TEXT_SPLITPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType181> field742 = new ArrayList<>(64);

    private final List<RecoveredType177> field743 = new ArrayList<>(64);

    private DrawContext field744;

    private GpuBuffer field745;

    private boolean field746 = true;

    private static final String TEXT_GLASSPARAMSARRAY = "GlassParamsArray";

    private static final String TEXT_PALETTEPARAMS = "PaletteParams";

    private static final String TEXT_SPLITPARAMS = "SplitParams";

    private static final long field747 = 57344L;

    private static final long field748 = 57344L;

    private static final float field749 = 0.001F;

    private static final float field750 = 0.5F;

    private static final float field751 = 0.001F;

    private static final float field752 = 0.001F;

    private static final float field753 = 0.1F;

    private static final float field754 = 64.0F;

    private static final float field755 = 0.1F;

    private static final float field756 = 255.0F;

    private static final float field757 = 255.0F;

    private static final float field758 = 255.0F;

    private static final float field759 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_GLASS_PARAMS = "deluxe_glass_params";

    private static final String TEXT_DELUXE_GLASS_PARAMS_2 = "deluxe_glass_params";

    private static final String field760 = "pipeline/glass";

    private static final String field761 = "ui/glass/glass";

    private static final String field762 = "ui/glass/glass";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_GLASSPARAMSARRAY_2 = "GlassParamsArray";

    private static final String TEXT_PALETTEPARAMS_2 = "PaletteParams";

    private static final String TEXT_SPLITPARAMS_2 = "SplitParams";

    private GpuBuffer operation727() {
        if (!this.field746 && this.field745 != null) {
            return this.field745;
        } else {
            this.operation731();
            if (!this.field746 && this.field745 != null) {
                return this.field745;
            } else {
                this.operation746();
                MemoryStack value1_7 = MemoryStack.stackPush();
                GpuBuffer buffer3;
                try {
                    ByteBuffer buffer2 = this.operation736(value1_7, this.field742);
                    this.field745 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLASS_PARAMS_2, 128, buffer2);
                    this.field746 = false;
                    buffer3 = this.field745;
                } catch (Throwable exception5) {
                    if (value1_7 != null) {
                        try {
                            value1_7.close();
                        } catch (Throwable exception4) {
                            exception5.addSuppressed(exception4);
                        }
                    }
                    throw exception5;
                }
                if (value1_7 != null) {
                    value1_7.close();
                }
                return buffer3;
            }
        }
    }

    public static RecoveredType20 operation728() {
        RecoveredType20 value0 = field740;
        if (value0 == null) {
            synchronized (RecoveredType20.class) {
                value0 = field740;
                if (value0 == null) {
                    value0 = new RecoveredType20();
                    field740 = value0;
                }
            }
        }
        return value0;
    }

    public void operation729() {
        this.field742.clear();
        this.field743.clear();
        this.field746 = false;
    }

    private static Identifier operation730(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation731() {
        if (!this.field742.isEmpty() && this.field746) {
            GpuBuffer buffer1 = this.operation741();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_4 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation736(value2_4, this.field742);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field746 = false;
                    } catch (Throwable exception6) {
                        if (value2_4 != null) {
                            try {
                                value2_4.close();
                            } catch (Throwable exception5_2) {
                                exception6.addSuppressed(exception5_2);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_4 != null) {
                        value2_4.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field746 = true;
                }
            }
        }
    }

    public boolean operation732(RenderPipeline value1) {
        return value1 == field741;
    }

    public void operation733(RenderPass value1_2) {
        if (value1_2 != null && !this.field742.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation727();
            if (buffer2_2 != null) {
                value1_2.setUniform(TEXT_GLASSPARAMSARRAY, buffer2_2);
            }
            GpuBuffer buffer3_3 = RecoveredType133.operation1811();
            if (buffer3_3 != null) {
                value1_2.setUniform(TEXT_PALETTEPARAMS, buffer3_3);
            }
            GpuBuffer buffer4 = RecoveredType274.operation2635();
            if (buffer4 != null) {
                value1_2.setUniform(TEXT_SPLITPARAMS, buffer4);
            }
        }
    }

    public void operation734(DrawContext drawContext1, RecoveredType181 value2) {
        this.setField744(drawContext1);
        this.operation737(value2);
        this.operation743();
    }

    private static void operation735(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field756);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field757);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field758);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field759);
    }

    private ByteBuffer operation736(MemoryStack value1_3, List<RecoveredType181> list2) {
        int intValue3 = Math.max(1, list2.size()) * 8 * 4 * 4;
        ByteBuffer buffer4_2 = value1_3.calloc(intValue3);
        for (int index5 = 0; index5 < list2.size(); index5++) {
            RecoveredType181 value6 = (RecoveredType181) list2.get(index5);
            int index7 = index5 * 8 * 4 * 4;
            buffer4_2.putFloat(index7, value6.radiusTopLeft());
            buffer4_2.putFloat(index7 + 4, value6.radiusTopRight());
            buffer4_2.putFloat(index7 + 8, value6.radiusBottomRight());
            buffer4_2.putFloat(index7 + 12, value6.radiusBottomLeft());
            buffer4_2.putFloat(index7 + 16, value6.width());
            buffer4_2.putFloat(index7 + 20, value6.height());
            buffer4_2.putFloat(index7 + 24, value6.splitIndex());
            buffer4_2.putFloat(index7 + 28, Math.max(value6.squirt(), field749));
            buffer4_2.putFloat(index7 + 32, value6.globalAlpha());
            buffer4_2.putFloat(index7 + 36, value6.fresnelPower());
            buffer4_2.putFloat(index7 + 40, value6.baseAlpha());
            buffer4_2.putFloat(index7 + 44, value6.fresnelMix());
            operation735(buffer4_2, index7 + 48, value6.fresnelColor());
            buffer4_2.putFloat(index7 + 64, value6.fresnelInvert() ? 1.0F : 0.0F);
            buffer4_2.putFloat(index7 + 68, value6.distortStrength());
            buffer4_2.putFloat(index7 + 72, value6.field5038());
            buffer4_2.putFloat(index7 + 76, value6.colorOffset());
            operation735(buffer4_2, index7 + 80, value6.color());
            operation735(buffer4_2, index7 + 96, value6.secondColor());
            RecoveredType177 value8 = index5 < this.field743.size() ? this.field743.get(index5) : null;
            if (value8 != null) {
                buffer4_2.putFloat(index7 + 112, value8.field11937);
                buffer4_2.putFloat(index7 + 116, value8.field11938);
                buffer4_2.putFloat(index7 + 120, value8.field11939);
                buffer4_2.putFloat(index7 + 124, value8.field11940);
            }
        }
        buffer4_2.position(0);
        return buffer4_2;
    }

    public void operation737(RecoveredType181 value1_4) {
        this.operation745(this.field744, value1_4);
    }

    private RecoveredType20() {
    }

    public void setField744(DrawContext drawContext1_2) {
        this.field744 = drawContext1_2;
    }

    private static float operation740(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    private GpuBuffer operation741() {
        if (this.field745 != null && !this.field745.isClosed() && this.field745.size() >= field747) {
            return this.field745;
        } else {
            this.operation746();
            try {
                this.field745 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLASS_PARAMS, 136, field748);
                return this.field745;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation743() {
        this.field744 = null;
    }

    public static void operation744() {
        RecoveredType20 value0_2 = field740;
        if (value0_2 != null) {
            value0_2.close();
            field740 = null;
        }
    }

    private void operation745(DrawContext drawContext1_3, RecoveredType181 value2_2) {
        if (drawContext1_3 != null && value2_2 != null && value2_2.visible()) {
            try {
                RecoveredType181 value3 = this.operation748(value2_2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_3);
                RecoveredType177 value5 = new RecoveredType177();
                RecoveredType256.operation2552().operation2571(drawContext1_3, new RecoveredType210(value3.field5036(), value3.field5037(), value3.width(), value3.height(), value3.radiusTopLeft(), value3.radiusTopRight(), value3.radiusBottomRight(), value3.radiusBottomLeft(), 1.0F, value3.blurRadius(), -1), value5);
                ((DrawContextAccessor) drawContext1_3).getGuiRenderState().addSimpleElement(new RecoveredType178(value4, value3, RecoveredType324.operation2920(), value5));
            } catch (RuntimeException exception6_2) {
            }
        }
    }

    private void operation746() {
        if (this.field745 != null) {
            this.field745.close();
            this.field745 = null;
        }
    }

    @Override
    public void close() {
        this.field742.clear();
        this.field744 = null;
        this.operation746();
    }

    int operation747(RecoveredType181 value1_5, RecoveredType177 value2_3) {
        int intValue3_2 = this.field742.size();
        if (intValue3_2 == 448) {
            return -1;
        } else {
            this.field742.add(value1_5);
            this.field743.add(value2_3);
            this.field746 = true;
            return intValue3_2;
        }
    }

    private RecoveredType181 operation748(RecoveredType181 value1_6) {
        float floatValue2_2 = Math.max(0.0F, Math.min(value1_6.width(), value1_6.height()) * field750);
        float floatValue3 = operation740(value1_6.radiusTopLeft(), 0.0F, floatValue2_2);
        float floatValue4 = operation740(value1_6.radiusTopRight(), 0.0F, floatValue2_2);
        float floatValue5 = operation740(value1_6.radiusBottomRight(), 0.0F, floatValue2_2);
        float floatValue6 = operation740(value1_6.radiusBottomLeft(), 0.0F, floatValue2_2);
        float floatValue7 = operation740(value1_6.globalAlpha(), 0.0F, 1.0F);
        float floatValue8 = Math.max(value1_6.fresnelPower(), field751);
        float floatValue9 = operation740(value1_6.baseAlpha(), 0.0F, 1.0F);
        float floatValue10 = operation740(value1_6.fresnelMix(), 0.0F, 1.0F);
        float floatValue11 = Math.max(value1_6.squirt(), field752);
        float floatValue12 = Float.isFinite(value1_6.blurRadius()) ? operation740(value1_6.blurRadius(), field753, field754) : field755;
        float floatValue13 = Float.isFinite(value1_6.colorOffset()) ? value1_6.colorOffset() : 0.0F;
        floatValue13 -= (float) Math.floor(floatValue13);
        return floatValue3 == value1_6.radiusTopLeft() && floatValue4 == value1_6.radiusTopRight() && floatValue5 == value1_6.radiusBottomRight() && floatValue6 == value1_6.radiusBottomLeft() && floatValue7 == value1_6.globalAlpha() && floatValue8 == value1_6.fresnelPower() && floatValue9 == value1_6.baseAlpha() && floatValue10 == value1_6.fresnelMix() && floatValue11 == value1_6.squirt() && floatValue12 == value1_6.blurRadius() && floatValue13 == value1_6.colorOffset() ? value1_6 : new RecoveredType181(value1_6.field5036(), value1_6.field5037(), value1_6.width(), value1_6.height(), floatValue3, floatValue4, floatValue5, floatValue6, value1_6.color(), floatValue7, floatValue8, value1_6.fresnelColor(), floatValue9, value1_6.fresnelInvert(), floatValue10, value1_6.distortStrength(), floatValue11, value1_6.field5038(), floatValue12, value1_6.secondColor(), floatValue13).withSplitIndex(value1_6.splitIndex());
    }
}
