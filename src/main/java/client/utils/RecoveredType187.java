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

public final class RecoveredType187 implements AutoCloseable {

    private static final int field12695 = 1024;

    private static final int field12696 = 65536;

    private static final int field12697 = 8;

    private static final int field12698 = 4;

    private static final int field12699 = 131072;

    private static volatile RecoveredType187 field12700;

    public static final RenderPipeline field12701 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4218(RecoveredType187.field12720)).withVertexShader(operation4218(RecoveredType187.field12721)).withFragmentShader(operation4218(RecoveredType187.field12722)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType187.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType187.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType187.TEXT_OUTLINEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType187.TEXT_OUTLINEPARAMSARRAY2_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType59> field12702 = new ArrayList<>(128);

    private DrawContext field12703;

    private GpuBuffer field12704;

    private ByteBuffer field12705;

    private boolean field12706 = true;

    private static final String TEXT_OUTLINEPARAMSARRAY = "OutlineParamsArray";

    private static final long field12707 = 65536L;

    private static final String TEXT_OUTLINEPARAMSARRAY2 = "OutlineParamsArray2";

    private static final long field12708 = 65536L;

    private static final long field12709 = 65536L;

    private static final long field12710 = 131072L;

    private static final long field12711 = 131072L;

    private static final int field12712 = 131072;

    private static final int field12713 = 131072;

    private static final float field12714 = 0.5F;

    private static final float field12715 = 0.5F;

    private static final float field12716 = 255.0F;

    private static final float field12717 = 255.0F;

    private static final float field12718 = 255.0F;

    private static final float field12719 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_OUTLINE_DEFAULT_PARAMS = "deluxe_outline_default_params";

    private static final String field12720 = "pipeline/outline_default";

    private static final String field12721 = "core/outline_default";

    private static final String field12722 = "core/outline_default";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_OUTLINEPARAMSARRAY_2 = "OutlineParamsArray";

    private static final String TEXT_OUTLINEPARAMSARRAY2_2 = "OutlineParamsArray2";

    public void setField12703(DrawContext drawContext1) {
        this.field12703 = drawContext1;
    }

    private void operation4210() {
        if (this.field12704 != null) {
            this.field12704.close();
            this.field12704 = null;
        }
    }

    private static void operation4211(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field12716);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field12717);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field12718);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field12719);
    }

    public void operation4212() {
        if (!this.field12702.isEmpty() && this.field12706) {
            GpuBuffer buffer1 = this.operation4223();
            if (buffer1 != null) {
                ByteBuffer buffer2 = this.operation4213(this.field12702);
                if (buffer2 != null && buffer2.remaining() > 0) {
                    try {
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer2.remaining()), buffer2);
                        this.field12706 = false;
                    } catch (RuntimeException exception4) {
                        this.field12706 = true;
                    }
                }
            }
        }
    }

    private ByteBuffer operation4213(List<RecoveredType59> list1) {
        int intValue2_2 = Math.min(field12712, list1.size() * 8 * 4 * 4);
        if (intValue2_2 <= 0) {
            return null;
        } else {
            if (this.field12705 == null) {
                this.field12705 = MemoryUtil.memCalloc(field12713);
            }
            ByteBuffer buffer3 = this.field12705;
            buffer3.clear();
            MemoryUtil.memSet(MemoryUtil.memAddress(buffer3), 0, intValue2_2);
            for (int index4 = 0; index4 < list1.size(); index4++) {
                RecoveredType59 value5 = (RecoveredType59) list1.get(index4);
                int index6 = index4 * 8 * 4 * 4;
                buffer3.putFloat(index6, value5.radiusTopLeft());
                buffer3.putFloat(index6 + 4, value5.radiusTopRight());
                buffer3.putFloat(index6 + 8, value5.radiusBottomRight());
                buffer3.putFloat(index6 + 12, value5.radiusBottomLeft());
                buffer3.putFloat(index6 + 16, value5.width());
                buffer3.putFloat(index6 + 20, value5.height());
                buffer3.putFloat(index6 + 24, value5.thickness());
                buffer3.putFloat(index6 + 28, value5.smoothness());
                operation4211(buffer3, index6 + 32, value5.colorTopLeft());
                operation4211(buffer3, index6 + 48, value5.colorTopRight());
                operation4211(buffer3, index6 + 64, value5.colorBottomRight());
                operation4211(buffer3, index6 + 80, value5.colorBottomLeft());
                float[] floatValue7 = value5.scissor();
                if (floatValue7 != null) {
                    float floatValue8 = RecoveredType70.operation3203();
                    float floatValue9 = RecoveredType70.operation3207();
                    buffer3.putFloat(index6 + 96, floatValue7[0] * floatValue8);
                    buffer3.putFloat(index6 + 100, floatValue9 - (floatValue7[1] + floatValue7[3]) * floatValue8);
                    buffer3.putFloat(index6 + 104, floatValue7[2] * floatValue8);
                    buffer3.putFloat(index6 + 108, floatValue7[3] * floatValue8);
                    buffer3.putFloat(index6 + 112, floatValue7[7] * floatValue8);
                    buffer3.putFloat(index6 + 116, floatValue7[6] * floatValue8);
                    buffer3.putFloat(index6 + 120, floatValue7[5] * floatValue8);
                    buffer3.putFloat(index6 + 124, floatValue7[4] * floatValue8);
                }
            }
            buffer3.limit(intValue2_2).position(0);
            return buffer3;
        }
    }

    public void operation4214(DrawContext drawContext1_2, RecoveredType59 value2) {
        this.setField12703(drawContext1_2);
        this.operation4221(value2);
        this.operation4216();
    }

    private static float operation4215(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    public void operation4216() {
        this.field12703 = null;
    }

    public static void operation4217() {
        RecoveredType187 value0 = field12700;
        if (value0 != null) {
            value0.close();
            field12700 = null;
        }
    }

    private static Identifier operation4218(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    @Override
    public void close() {
        this.field12702.clear();
        this.field12703 = null;
        this.operation4210();
        if (this.field12705 != null) {
            MemoryUtil.memFree(this.field12705);
            this.field12705 = null;
        }
    }

    int operation4219(RecoveredType59 value1) {
        int intValue2_3 = this.field12702.size();
        if (intValue2_3 == 1024) {
            return -1;
        } else {
            this.field12702.add(value1);
            this.field12706 = true;
            return intValue2_3;
        }
    }

    public boolean operation4220(RenderPipeline value1_2) {
        return value1_2 == field12701;
    }

    public void operation4221(RecoveredType59 value1_3) {
        this.operation4222(this.field12703, value1_3);
    }

    private void operation4222(DrawContext drawContext1_3, RecoveredType59 value2_2) {
        if (drawContext1_3 != null && value2_2 != null && value2_2.visible()) {
            try {
                RecoveredType59 value3 = this.operation4227(value2_2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_3);
                ((DrawContextAccessor) drawContext1_3).getGuiRenderState().addSimpleElement(new RecoveredType275(value4, value3, RecoveredType324.operation2920()));
            } catch (RuntimeException exception5) {
            }
        }
    }

    private GpuBuffer operation4223() {
        if (this.field12704 != null && !this.field12704.isClosed() && this.field12704.size() >= field12710) {
            return this.field12704;
        } else {
            this.operation4210();
            try {
                this.field12704 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_DEFAULT_PARAMS, 136, field12711);
                return this.field12704;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private RecoveredType187() {
    }

    public void operation4225(RenderPass value1_4) {
        if (value1_4 != null && !this.field12702.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation4229();
            if (buffer2_2 != null) {
                value1_4.setUniform(TEXT_OUTLINEPARAMSARRAY, buffer2_2.slice(0L, field12707));
                value1_4.setUniform(TEXT_OUTLINEPARAMSARRAY2, buffer2_2.slice(field12708, field12709));
            }
        }
    }

    public static RecoveredType187 operation4226() {
        RecoveredType187 value0_2 = field12700;
        if (value0_2 == null) {
            synchronized (RecoveredType187.class) {
                value0_2 = field12700;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType187();
                    field12700 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private RecoveredType59 operation4227(RecoveredType59 value1_5) {
        float floatValue2_2 = Math.max(0.0F, Math.min(value1_5.width(), value1_5.height()) * field12714);
        float floatValue3 = Math.max(0.0F, Math.min(value1_5.width(), value1_5.height()) * field12715);
        float[] floatValue4 = null;
        if (RecoveredType195.isField12860()) {
            floatValue4 = new float[] { RecoveredType195.getField12852(), RecoveredType195.getField12853(), RecoveredType195.getField12854(), RecoveredType195.getField12855(), RecoveredType195.getField12856(), RecoveredType195.getField12857(), RecoveredType195.getField12858(), RecoveredType195.getField12859() };
        }
        return new RecoveredType59(value1_5.field3264(), value1_5.field3265(), value1_5.width(), value1_5.height(), operation4215(value1_5.radiusTopLeft(), 0.0F, floatValue2_2), operation4215(value1_5.radiusTopRight(), 0.0F, floatValue2_2), operation4215(value1_5.radiusBottomRight(), 0.0F, floatValue2_2), operation4215(value1_5.radiusBottomLeft(), 0.0F, floatValue2_2), operation4215(value1_5.thickness(), 0.0F, floatValue3), value1_5.colorTopLeft(), value1_5.colorTopRight(), value1_5.colorBottomRight(), value1_5.colorBottomLeft(), Math.max(value1_5.smoothness(), 0.0F), floatValue4);
    }

    public void operation4228() {
        this.field12702.clear();
        this.field12706 = false;
    }

    private GpuBuffer operation4229() {
        if (!this.field12706 && this.field12704 != null) {
            return this.field12704;
        } else {
            this.operation4212();
            if (!this.field12706 && this.field12704 != null) {
                return this.field12704;
            } else {
                this.operation4210();
                this.operation4212();
                return this.field12704;
            }
        }
    }
}
