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

public final class RecoveredType136 implements AutoCloseable {

    static final int field11011 = 16;

    static final int field11012 = 64;

    static final int field11013 = 73;

    private static final int field11014 = 4;

    private static final int field11015 = 18688;

    private static volatile RecoveredType136 field11016;

    public static final RenderPipeline field11017 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3737(RecoveredType136.field11041)).withVertexShader(operation3737(RecoveredType136.field11042)).withFragmentShader(operation3737(RecoveredType136.field11043)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType136.TEXT_SAMPLER0).withUniform(RecoveredType136.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType136.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType136.TEXT_SHAPEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType136.TEXT_PALETTEPARAMS_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType136.TEXT_SPLITPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType342> field11018 = new ArrayList<>(32);

    private final List<RecoveredType177> field11019 = new ArrayList<>(32);

    private DrawContext field11020;

    private GpuBuffer field11021;

    private boolean field11022 = true;

    private static final String TEXT_SHAPEPARAMSARRAY = "ShapeParamsArray";

    private static final String TEXT_PALETTEPARAMS = "PaletteParams";

    private static final String TEXT_SPLITPARAMS = "SplitParams";

    private static final long field11023 = 18688L;

    private static final long field11024 = 18688L;

    private static final float field11025 = 0.001F;

    private static final float field11026 = 0.5F;

    private static final float field11027 = 0.001F;

    private static final float field11028 = 0.001F;

    private static final float field11029 = 0.1F;

    private static final float field11030 = 64.0F;

    private static final float field11031 = 0.1F;

    private static final float field11032 = Float.MAX_VALUE;

    private static final float field11033 = 0.001F;

    private static final float field11034 = Float.MAX_VALUE;

    private static final float field11035 = 0.5F;

    private static final float field11036 = 1.5F;

    private static final float field11037 = 255.0F;

    private static final float field11038 = 255.0F;

    private static final float field11039 = 255.0F;

    private static final float field11040 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_SHAPE_PARAMS = "deluxe_shape_params";

    private static final String TEXT_DELUXE_SHAPE_PARAMS_2 = "deluxe_shape_params";

    private static final String field11041 = "pipeline/shape";

    private static final String field11042 = "ui/shape/shape";

    private static final String field11043 = "ui/shape/shape";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_SHAPEPARAMSARRAY_2 = "ShapeParamsArray";

    private static final String TEXT_PALETTEPARAMS_2 = "PaletteParams";

    private static final String TEXT_SPLITPARAMS_2 = "SplitParams";

    private static float operation3716(RecoveredType342 value0) {
        int intValue1_2 = Math.min(value0.spanCount(), 64);
        float[] floatValue2_2 = value0.spans();
        if (intValue1_2 > 0 && floatValue2_2 != null) {
            float floatValue3 = field11032;
            for (int index4 = 0; index4 < intValue1_2; index4++) {
                float floatValue5 = floatValue2_2[index4 * 4 + 2];
                float floatValue6 = floatValue2_2[index4 * 4 + 3];
                float floatValue7 = floatValue6 - floatValue5;
                if (floatValue7 > field11033) {
                    floatValue3 = Math.min(floatValue3, floatValue7);
                }
            }
            return floatValue3 == field11034 ? 0.0F : Math.max(floatValue3 * field11035, field11036);
        } else {
            return 0.0F;
        }
    }

    private void operation3717() {
        if (this.field11021 != null) {
            this.field11021.close();
            this.field11021 = null;
        }
    }

    int operation3718(RecoveredType342 value1, RecoveredType177 value2) {
        int intValue3 = this.field11018.size();
        if (intValue3 == 16) {
            return -1;
        } else {
            this.field11018.add(value1);
            this.field11019.add(value2);
            this.field11022 = true;
            return intValue3;
        }
    }

    private static float operation3719(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    private static void operation3720(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field11037);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field11038);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field11039);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field11040);
    }

    private ByteBuffer operation3722(MemoryStack value1_2, List<RecoveredType342> list2) {
        int intValue3_2 = Math.max(1, list2.size()) * 73 * 4 * 4;
        ByteBuffer buffer4 = value1_2.calloc(intValue3_2);
        for (int index5 = 0; index5 < list2.size(); index5++) {
            RecoveredType342 value6 = (RecoveredType342) list2.get(index5);
            int index7 = index5 * 73 * 4 * 4;
            buffer4.putFloat(index7, value6.radiusTopLeft());
            buffer4.putFloat(index7 + 4, value6.radiusTopRight());
            buffer4.putFloat(index7 + 8, value6.radiusBottomRight());
            buffer4.putFloat(index7 + 12, value6.radiusBottomLeft());
            buffer4.putFloat(index7 + 16, value6.width());
            buffer4.putFloat(index7 + 20, value6.height());
            buffer4.putFloat(index7 + 24, operation3716(value6));
            buffer4.putFloat(index7 + 28, Math.max(value6.squirt(), field11025));
            buffer4.putFloat(index7 + 32, value6.globalAlpha());
            buffer4.putFloat(index7 + 36, value6.fresnelPower());
            buffer4.putFloat(index7 + 40, value6.baseAlpha());
            buffer4.putFloat(index7 + 44, value6.fresnelMix());
            operation3720(buffer4, index7 + 48, value6.fresnelColor());
            buffer4.putFloat(index7 + 48, value6.splitIndex());
            buffer4.putFloat(index7 + 64, value6.fresnelInvert() ? 1.0F : 0.0F);
            buffer4.putFloat(index7 + 68, value6.distortStrength());
            buffer4.putFloat(index7 + 72, value6.field17751());
            buffer4.putFloat(index7 + 76, value6.colorOffset());
            operation3720(buffer4, index7 + 80, value6.color());
            operation3720(buffer4, index7 + 96, value6.secondColor());
            RecoveredType177 value8 = index5 < this.field11019.size() ? this.field11019.get(index5) : null;
            if (value8 != null) {
                buffer4.putFloat(index7 + 112, value8.field11937);
                buffer4.putFloat(index7 + 116, value8.field11938);
                buffer4.putFloat(index7 + 120, value8.field11939);
                buffer4.putFloat(index7 + 124, value8.field11940);
            }
            int index9 = value6.spanCount();
            buffer4.putFloat(index7 + 128, index9);
            buffer4.putFloat(index7 + 132, value6.innerRadius());
            buffer4.putFloat(index7 + 136, value6.leftAligned());
            buffer4.putFloat(index7 + 140, value6.bottomAnchored());
            float[] floatValue10 = value6.spans();
            int index11 = Math.min(index9, 64);
            for (int index12 = 0; index12 < index11; index12++) {
                int index13 = index12 * 4;
                buffer4.putFloat(index7 + 144 + index12 * 16, floatValue10[index13]);
                buffer4.putFloat(index7 + 144 + index12 * 16 + 4, floatValue10[index13 + 1]);
                buffer4.putFloat(index7 + 144 + index12 * 16 + 8, floatValue10[index13 + 2]);
                buffer4.putFloat(index7 + 144 + index12 * 16 + 12, floatValue10[index13 + 3]);
            }
        }
        buffer4.position(0);
        return buffer4;
    }

    public static RecoveredType136 operation3723() {
        RecoveredType136 value0_2 = field11016;
        if (value0_2 == null) {
            synchronized (RecoveredType136.class) {
                value0_2 = field11016;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType136();
                    field11016 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private RecoveredType342 operation3724(RecoveredType342 value1_3) {
        float floatValue2_3 = Math.max(0.0F, Math.min(value1_3.width(), value1_3.height()) * field11026);
        float floatValue3_2 = operation3719(value1_3.radiusTopLeft(), 0.0F, floatValue2_3);
        float floatValue4 = operation3719(value1_3.radiusTopRight(), 0.0F, floatValue2_3);
        float floatValue5_2 = operation3719(value1_3.radiusBottomRight(), 0.0F, floatValue2_3);
        float floatValue6_2 = operation3719(value1_3.radiusBottomLeft(), 0.0F, floatValue2_3);
        float floatValue7_2 = operation3719(value1_3.globalAlpha(), 0.0F, 1.0F);
        float floatValue8 = Math.max(value1_3.fresnelPower(), field11027);
        float floatValue9 = operation3719(value1_3.baseAlpha(), 0.0F, 1.0F);
        float floatValue10_2 = operation3719(value1_3.fresnelMix(), 0.0F, 1.0F);
        float floatValue11 = Math.max(value1_3.squirt(), field11028);
        float floatValue12 = Float.isFinite(value1_3.blurRadius()) ? operation3719(value1_3.blurRadius(), field11029, field11030) : field11031;
        float floatValue13 = Float.isFinite(value1_3.colorOffset()) ? value1_3.colorOffset() : 0.0F;
        floatValue13 -= (float) Math.floor(floatValue13);
        return floatValue3_2 == value1_3.radiusTopLeft() && floatValue4 == value1_3.radiusTopRight() && floatValue5_2 == value1_3.radiusBottomRight() && floatValue6_2 == value1_3.radiusBottomLeft() && floatValue7_2 == value1_3.globalAlpha() && floatValue8 == value1_3.fresnelPower() && floatValue9 == value1_3.baseAlpha() && floatValue10_2 == value1_3.fresnelMix() && floatValue11 == value1_3.squirt() && floatValue12 == value1_3.blurRadius() && floatValue13 == value1_3.colorOffset() ? value1_3 : new RecoveredType342(value1_3.field17749(), value1_3.field17750(), value1_3.width(), value1_3.height(), value1_3.spans(), value1_3.spanCount(), value1_3.innerRadius(), floatValue3_2, floatValue4, floatValue5_2, floatValue6_2, value1_3.color(), floatValue7_2, floatValue8, value1_3.fresnelColor(), floatValue9, value1_3.fresnelInvert(), floatValue10_2, value1_3.distortStrength(), floatValue11, value1_3.field17751(), floatValue12, value1_3.secondColor(), floatValue13, value1_3.leftAligned(), value1_3.bottomAnchored(), value1_3.splitIndex());
    }

    private RecoveredType136() {
    }

    public void operation3725(RecoveredType342 value1_4) {
        this.operation3726(this.field11020, value1_4);
    }

    private void operation3726(DrawContext drawContext1, RecoveredType342 value2_2) {
        if (drawContext1 != null && value2_2 != null && value2_2.visible()) {
            try {
                RecoveredType342 value3 = this.operation3724(value2_2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1);
                RecoveredType177 value5 = new RecoveredType177();
                RecoveredType256.operation2552().operation2571(drawContext1, new RecoveredType210(value3.field17749(), value3.field17750(), value3.width(), value3.height(), value3.radiusTopLeft(), value3.radiusTopRight(), value3.radiusBottomRight(), value3.radiusBottomLeft(), 1.0F, value3.blurRadius(), -1), value5);
                ((DrawContextAccessor) drawContext1).getGuiRenderState().addSimpleElement(new RecoveredType111(value4, value3, RecoveredType324.operation2920(), value5));
            } catch (RuntimeException exception6) {
            }
        }
    }

    public void operation3727() {
        this.field11018.clear();
        this.field11019.clear();
        this.field11022 = false;
    }

    public void setField11020(DrawContext drawContext1_2) {
        this.field11020 = drawContext1_2;
    }

    public void operation3729() {
        this.field11020 = null;
    }

    public void operation3730(DrawContext drawContext1_3, RecoveredType342 value2_3) {
        this.setField11020(drawContext1_3);
        this.operation3725(value2_3);
        this.operation3729();
    }

    public void operation3731(RenderPass value1_5) {
        if (value1_5 != null && !this.field11018.isEmpty()) {
            GpuBuffer buffer2 = this.operation3736();
            if (buffer2 != null) {
                value1_5.setUniform(TEXT_SHAPEPARAMSARRAY, buffer2);
            }
            GpuBuffer buffer3 = RecoveredType133.operation1811();
            if (buffer3 != null) {
                value1_5.setUniform(TEXT_PALETTEPARAMS, buffer3);
            }
            GpuBuffer buffer4_2 = RecoveredType274.operation2635();
            if (buffer4_2 != null) {
                value1_5.setUniform(TEXT_SPLITPARAMS, buffer4_2);
            }
        }
    }

    @Override
    public void close() {
        this.field11018.clear();
        this.field11020 = null;
        this.operation3717();
    }

    public void operation3732() {
        if (!this.field11018.isEmpty() && this.field11022) {
            GpuBuffer buffer1 = this.operation3734();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_4 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation3722(value2_4, this.field11018);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field11022 = false;
                    } catch (Throwable exception6_2) {
                        if (value2_4 != null) {
                            try {
                                value2_4.close();
                            } catch (Throwable exception5) {
                                exception6_2.addSuppressed(exception5);
                            }
                        }
                        throw exception6_2;
                    }
                    if (value2_4 != null) {
                        value2_4.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field11022 = true;
                }
            }
        }
    }

    public boolean operation3733(RenderPipeline value1_6) {
        return value1_6 == field11017;
    }

    private GpuBuffer operation3734() {
        if (this.field11021 != null && !this.field11021.isClosed() && this.field11021.size() >= field11023) {
            return this.field11021;
        } else {
            this.operation3717();
            try {
                this.field11021 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SHAPE_PARAMS, 136, field11024);
                return this.field11021;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private GpuBuffer operation3736() {
        if (!this.field11022 && this.field11021 != null) {
            return this.field11021;
        } else {
            this.operation3732();
            if (!this.field11022 && this.field11021 != null) {
                return this.field11021;
            } else {
                this.operation3717();
                MemoryStack value1_7 = MemoryStack.stackPush();
                GpuBuffer buffer3_3;
                try {
                    ByteBuffer buffer2_2 = this.operation3722(value1_7, this.field11018);
                    this.field11021 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SHAPE_PARAMS_2, 128, buffer2_2);
                    this.field11022 = false;
                    buffer3_3 = this.field11021;
                } catch (Throwable exception5_2) {
                    if (value1_7 != null) {
                        try {
                            value1_7.close();
                        } catch (Throwable exception4) {
                            exception5_2.addSuppressed(exception4);
                        }
                    }
                    throw exception5_2;
                }
                if (value1_7 != null) {
                    value1_7.close();
                }
                return buffer3_3;
            }
        }
    }

    private static Identifier operation3737(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public static void operation3738() {
        RecoveredType136 value0_3 = field11016;
        if (value0_3 != null) {
            value0_3.close();
            field11016 = null;
        }
    }
}
