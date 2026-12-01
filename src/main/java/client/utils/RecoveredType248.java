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
import org.lwjgl.system.MemoryUtil;

public final class RecoveredType248 implements AutoCloseable {

    private static final int field16013 = 1024;

    private static final int field16014 = 65536;

    private static final int field16015 = 8;

    private static final int field16016 = 4;

    private static final int field16017 = 131072;

    private static volatile RecoveredType248 field16018;

    public static final RenderPipeline field16019 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4703(RecoveredType248.field16037)).withVertexShader(operation4703(RecoveredType248.field16038)).withFragmentShader(operation4703(RecoveredType248.field16039)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType248.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType248.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType248.TEXT_RECTANGLEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType248.TEXT_RECTANGLEPARAMSARRAY2_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType248.TEXT_PALETTEPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType245> field16020 = new ArrayList<>(128);

    private DrawContext field16021;

    private GpuBuffer field16022;

    private ByteBuffer field16023;

    private boolean field16024 = true;

    private static final String TEXT_RECTANGLEPARAMSARRAY = "RectangleParamsArray";

    private static final long field16025 = 65536L;

    private static final String TEXT_RECTANGLEPARAMSARRAY2 = "RectangleParamsArray2";

    private static final long field16026 = 65536L;

    private static final long field16027 = 65536L;

    private static final String TEXT_PALETTEPARAMS = "PaletteParams";

    private static final long field16028 = 131072L;

    private static final long field16029 = 131072L;

    private static final int field16030 = 131072;

    private static final int field16031 = 131072;

    private static final float field16032 = 0.5F;

    private static final float field16033 = 255.0F;

    private static final float field16034 = 255.0F;

    private static final float field16035 = 255.0F;

    private static final float field16036 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_RECT_DEFAULT_PARAMS = "deluxe_rect_default_params";

    private static final String field16037 = "pipeline/rect_default";

    private static final String field16038 = "core/rect_default";

    private static final String field16039 = "core/rect_default";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_RECTANGLEPARAMSARRAY_2 = "RectangleParamsArray";

    private static final String TEXT_RECTANGLEPARAMSARRAY2_2 = "RectangleParamsArray2";

    private static final String TEXT_PALETTEPARAMS_2 = "PaletteParams";

    public void operation4696() {
        if (!this.field16020.isEmpty() && this.field16024) {
            GpuBuffer buffer1 = this.operation4710();
            if (buffer1 != null) {
                ByteBuffer buffer2 = this.operation4698(this.field16020);
                if (buffer2 != null && buffer2.remaining() > 0) {
                    try {
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer2.remaining()), buffer2);
                        this.field16024 = false;
                    } catch (RuntimeException exception4) {
                        this.field16024 = true;
                    }
                }
            }
        }
    }

    public boolean operation4697(RenderPipeline value1) {
        return value1 == field16019;
    }

    private ByteBuffer operation4698(List<RecoveredType245> list1) {
        int intValue2_2 = Math.min(field16030, list1.size() * 8 * 4 * 4);
        if (intValue2_2 <= 0) {
            return null;
        } else {
            if (this.field16023 == null) {
                this.field16023 = MemoryUtil.memCalloc(field16031);
            }
            ByteBuffer buffer3 = this.field16023;
            buffer3.clear();
            MemoryUtil.memSet(MemoryUtil.memAddress(buffer3), 0, intValue2_2);
            for (int index4 = 0; index4 < list1.size(); index4++) {
                RecoveredType245 value5 = (RecoveredType245) list1.get(index4);
                int index6 = index4 * 8 * 4 * 4;
                buffer3.putFloat(index6, value5.radiusTopLeft());
                buffer3.putFloat(index6 + 4, value5.radiusTopRight());
                buffer3.putFloat(index6 + 8, value5.radiusBottomRight());
                buffer3.putFloat(index6 + 12, value5.radiusBottomLeft());
                buffer3.putFloat(index6 + 16, value5.width());
                buffer3.putFloat(index6 + 20, value5.height());
                buffer3.putFloat(index6 + 24, value5.smoothness());
                buffer3.putFloat(index6 + 28, value5.paletteMode());
                if (value5.paletteMode() != 0) {
                    buffer3.putFloat(index6 + 32, value5.paletteTint());
                    buffer3.putFloat(index6 + 36, value5.paletteAlpha());
                } else {
                    operation4701(buffer3, index6 + 32, value5.colorTopLeft());
                    operation4701(buffer3, index6 + 48, value5.colorTopRight());
                    operation4701(buffer3, index6 + 64, value5.colorBottomRight());
                    operation4701(buffer3, index6 + 80, value5.colorBottomLeft());
                }
                float floatValue7 = RecoveredType70.operation3203();
                float floatValue8 = RecoveredType70.operation3207();
                buffer3.putFloat(index6 + 96, value5.scissorX() * floatValue7);
                buffer3.putFloat(index6 + 100, floatValue8 - (value5.scissorY() + value5.scissorHeight()) * floatValue7);
                buffer3.putFloat(index6 + 104, value5.scissorWidth() * floatValue7);
                buffer3.putFloat(index6 + 108, value5.scissorHeight() * floatValue7);
                buffer3.putFloat(index6 + 112, value5.scissorRadiusBottomLeft() * floatValue7);
                buffer3.putFloat(index6 + 116, value5.scissorRadiusBottomRight() * floatValue7);
                buffer3.putFloat(index6 + 120, value5.scissorRadiusTopRight() * floatValue7);
                buffer3.putFloat(index6 + 124, value5.scissorRadiusTopLeft() * floatValue7);
            }
            buffer3.limit(intValue2_2).position(0);
            return buffer3;
        }
    }

    public void setField16021(DrawContext drawContext1) {
        this.field16021 = drawContext1;
    }

    int operation4700(RecoveredType245 value1_2) {
        int intValue2_3 = this.field16020.size();
        if (intValue2_3 == 1024) {
            return -1;
        } else {
            this.field16020.add(value1_2);
            this.field16024 = true;
            return intValue2_3;
        }
    }

    private static void operation4701(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field16033);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field16034);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field16035);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field16036);
    }

    private void operation4702(DrawContext drawContext1_2, RecoveredType245 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            try {
                RecoveredType245 value3 = this.operation4708(value2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType228(value4, value3, RecoveredType324.operation2920()));
            } catch (RuntimeException exception5) {
            }
        }
    }

    private static Identifier operation4703(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation4704(DrawContext drawContext1_3, RecoveredType245 value2_2) {
        this.setField16021(drawContext1_3);
        this.operation4714(value2_2);
        this.operation4711();
    }

    public static void operation4705() {
        RecoveredType248 value0 = field16018;
        if (value0 != null) {
            value0.close();
            field16018 = null;
        }
    }

    public static RecoveredType248 operation4706() {
        RecoveredType248 value0_2 = field16018;
        if (value0_2 == null) {
            synchronized (RecoveredType248.class) {
                value0_2 = field16018;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType248();
                    field16018 = value0_2;
                }
            }
        }
        return value0_2;
    }

    public void operation4707(RenderPass value1_3) {
        if (value1_3 != null && !this.field16020.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation4709();
            if (buffer2_2 != null) {
                value1_3.setUniform(TEXT_RECTANGLEPARAMSARRAY, buffer2_2.slice(0L, field16025));
                value1_3.setUniform(TEXT_RECTANGLEPARAMSARRAY2, buffer2_2.slice(field16026, field16027));
            }
            GpuBuffer buffer3_2 = RecoveredType133.operation1811();
            if (buffer3_2 != null) {
                value1_3.setUniform(TEXT_PALETTEPARAMS, buffer3_2);
            }
        }
    }

    private RecoveredType245 operation4708(RecoveredType245 value1_4) {
        float floatValue2_2 = Math.max(0.0F, Math.min(value1_4.width(), value1_4.height()) * field16032);
        float floatValue3 = 0.0F;
        float floatValue4 = 0.0F;
        float floatValue5 = 0.0F;
        float floatValue6 = 0.0F;
        float floatValue7_2 = 0.0F;
        float floatValue8_2 = 0.0F;
        float floatValue9 = 0.0F;
        float floatValue10 = 0.0F;
        if (RecoveredType195.isField12860()) {
            floatValue3 = RecoveredType195.getField12852();
            floatValue4 = RecoveredType195.getField12853();
            floatValue5 = RecoveredType195.getField12854();
            floatValue6 = RecoveredType195.getField12855();
            floatValue7_2 = RecoveredType195.getField12856();
            floatValue8_2 = RecoveredType195.getField12857();
            floatValue9 = RecoveredType195.getField12858();
            floatValue10 = RecoveredType195.getField12859();
        } else {
            floatValue3 = value1_4.scissorX();
            floatValue4 = value1_4.scissorY();
            floatValue5 = value1_4.scissorWidth();
            floatValue6 = value1_4.scissorHeight();
            floatValue7_2 = value1_4.scissorRadiusTopLeft();
            floatValue8_2 = value1_4.scissorRadiusTopRight();
            floatValue9 = value1_4.scissorRadiusBottomRight();
            floatValue10 = value1_4.scissorRadiusBottomLeft();
        }
        return new RecoveredType245(Math.round(value1_4.field6824() * RecoveredType70.operation3203()) / RecoveredType70.operation3203(), Math.round(value1_4.field6825() * RecoveredType70.operation3203()) / RecoveredType70.operation3203(), Math.max((Math.round((value1_4.field6824() + value1_4.width()) * RecoveredType70.operation3203()) - Math.round(value1_4.field6824() * RecoveredType70.operation3203())) / RecoveredType70.operation3203(), 1.0F / RecoveredType70.operation3203()), Math.max((Math.round((value1_4.field6825() + value1_4.height()) * RecoveredType70.operation3203()) - Math.round(value1_4.field6825() * RecoveredType70.operation3203())) / RecoveredType70.operation3203(), 1.0F / RecoveredType70.operation3203()), operation4716(value1_4.radiusTopLeft(), 0.0F, floatValue2_2), operation4716(value1_4.radiusTopRight(), 0.0F, floatValue2_2), operation4716(value1_4.radiusBottomRight(), 0.0F, floatValue2_2), operation4716(value1_4.radiusBottomLeft(), 0.0F, floatValue2_2), value1_4.colorTopLeft(), value1_4.colorTopRight(), value1_4.colorBottomRight(), value1_4.colorBottomLeft(), Math.max(value1_4.smoothness(), 0.0F), floatValue3, floatValue4, floatValue5, floatValue6, floatValue7_2, floatValue8_2, floatValue9, floatValue10, value1_4.paletteMode(), value1_4.paletteTint(), value1_4.paletteAlpha());
    }

    private GpuBuffer operation4709() {
        if (!this.field16024 && this.field16022 != null) {
            return this.field16022;
        } else {
            this.operation4696();
            if (!this.field16024 && this.field16022 != null) {
                return this.field16022;
            } else {
                this.operation4712();
                this.operation4696();
                return this.field16022;
            }
        }
    }

    private RecoveredType248() {
    }

    private GpuBuffer operation4710() {
        if (this.field16022 != null && !this.field16022.isClosed() && this.field16022.size() >= field16028) {
            return this.field16022;
        } else {
            this.operation4712();
            try {
                this.field16022 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_RECT_DEFAULT_PARAMS, 136, field16029);
                return this.field16022;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation4711() {
        this.field16021 = null;
    }

    private void operation4712() {
        if (this.field16022 != null) {
            this.field16022.close();
            this.field16022 = null;
        }
    }

    @Override
    public void close() {
        this.field16020.clear();
        this.field16021 = null;
        this.operation4712();
        if (this.field16023 != null) {
            MemoryUtil.memFree(this.field16023);
            this.field16023 = null;
        }
    }

    public void operation4714(RecoveredType245 value1_5) {
        this.operation4702(this.field16021, value1_5);
    }

    public void operation4715() {
        this.field16020.clear();
        this.field16024 = false;
    }

    private static float operation4716(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }
}
