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

public final class RecoveredType287 implements AutoCloseable {

    private static final int field7604 = 256;

    private static final int field7605 = 1024;

    private static final int field7606 = 4;

    private static final int field7607 = 2;

    private static final int field7608 = 4;

    private static final int field7609 = 16384;

    private static final int field7610 = 32768;

    private static volatile RecoveredType287 field7611;

    public static final RenderPipeline field7612 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2676(RecoveredType287.field7630)).withVertexShader(operation2676(RecoveredType287.field7631)).withFragmentShader(operation2676(RecoveredType287.field7632)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType287.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType287.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType287.TEXT_OUTLINE360PARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType287.TEXT_OUTLINE360RANGESARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType278> field7613 = new ArrayList<>(64);

    private DrawContext field7614;

    private GpuBuffer field7615;

    private GpuBuffer field7616;

    private boolean field7617 = true;

    private static final String TEXT_OUTLINE360PARAMSARRAY = "Outline360ParamsArray";

    private static final String TEXT_OUTLINE360RANGESARRAY = "Outline360RangesArray";

    private static final int field7618 = 32768;

    private static final int field7619 = 32768;

    private static final long field7620 = 16384L;

    private static final long field7621 = 32768L;

    private static final long field7622 = 16384L;

    private static final long field7623 = 32768L;

    private static final float field7624 = 0.5F;

    private static final float field7625 = 0.5F;

    private static final float field7626 = 255.0F;

    private static final float field7627 = 255.0F;

    private static final float field7628 = 255.0F;

    private static final float field7629 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_OUTLINE_360_RANGES = "deluxe_outline_360_ranges";

    private static final String TEXT_DELUXE_OUTLINE_360_PARAMS = "deluxe_outline_360_params";

    private static final String TEXT_DELUXE_OUTLINE_360_RANGES_2 = "deluxe_outline_360_ranges";

    private static final String TEXT_DELUXE_OUTLINE_360_PARAMS_2 = "deluxe_outline_360_params";

    private static final String field7630 = "pipeline/outline_360";

    private static final String field7631 = "core/outline_360";

    private static final String field7632 = "core/outline_360";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_OUTLINE360PARAMSARRAY_2 = "Outline360ParamsArray";

    private static final String TEXT_OUTLINE360RANGESARRAY_2 = "Outline360RangesArray";

    public void operation2673(DrawContext drawContext1, RecoveredType278 value2) {
        this.setField7614(drawContext1);
        this.operation2691(value2);
        this.operation2675();
    }

    private static void operation2674(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field7626);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field7627);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field7628);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field7629);
    }

    public void operation2675() {
        this.field7614 = null;
    }

    private static Identifier operation2676(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation2677(RenderPass value1) {
        if (value1 != null && !this.field7613.isEmpty()) {
            this.operation2685();
            if (this.field7615 != null) {
                value1.setUniform(TEXT_OUTLINE360PARAMSARRAY, this.field7615);
            }
            if (this.field7616 != null) {
                value1.setUniform(TEXT_OUTLINE360RANGESARRAY, this.field7616);
            }
        }
    }

    public static RecoveredType287 operation2678() {
        RecoveredType287 value0 = field7611;
        if (value0 == null) {
            synchronized (RecoveredType287.class) {
                value0 = field7611;
                if (value0 == null) {
                    value0 = new RecoveredType287();
                    field7611 = value0;
                }
            }
        }
        return value0;
    }

    public static void operation2682() {
        RecoveredType287 value0_2 = field7611;
        if (value0_2 != null) {
            value0_2.close();
            field7611 = null;
        }
    }

    private RecoveredType278 operation2683(RecoveredType278 value1_2) {
        float floatValue2_2 = Math.max(0.0F, Math.min(value1_2.width(), value1_2.height()) * field7624);
        float floatValue3 = Math.max(0.0F, Math.min(value1_2.width(), value1_2.height()) * field7625);
        return new RecoveredType278(value1_2.field16408(), value1_2.field16409(), value1_2.width(), value1_2.height(), operation2689(value1_2.radiusTopLeft(), 0.0F, floatValue2_2), operation2689(value1_2.radiusTopRight(), 0.0F, floatValue2_2), operation2689(value1_2.radiusBottomRight(), 0.0F, floatValue2_2), operation2689(value1_2.radiusBottomLeft(), 0.0F, floatValue2_2), operation2689(value1_2.thickness(), 0.0F, floatValue3), value1_2.defaultColor(), Math.max(value1_2.smoothness(), 0.0F), Math.max(value1_2.blendDegrees(), 0.0F), value1_2.angleOffsetDegrees(), value1_2.ranges());
    }

    private void operation2684(DrawContext drawContext1_2, RecoveredType278 value2_2) {
        if (drawContext1_2 != null && value2_2 != null && value2_2.visible()) {
            try {
                RecoveredType278 value3 = this.operation2683(value2_2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType332(value4, value3));
            } catch (RuntimeException exception5) {
            }
        }
    }

    private void operation2685() {
        if (this.field7617 || this.field7615 == null || this.field7616 == null) {
            this.operation2687();
            if (this.field7617 || this.field7615 == null || this.field7616 == null) {
                this.operation2694();
                MemoryStack value1_6 = MemoryStack.stackPush();
                try {
                    ByteBuffer buffer2_2 = value1_6.calloc(16384);
                    ByteBuffer buffer3 = value1_6.calloc(field7619);
                    this.operation2695(buffer2_2, buffer3, this.field7613);
                    this.field7615 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_360_PARAMS_2, 128, buffer2_2);
                    this.field7616 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_360_RANGES_2, 128, buffer3);
                    this.field7617 = false;
                } catch (Throwable exception5_2) {
                    if (value1_6 != null) {
                        try {
                            value1_6.close();
                        } catch (Throwable exception4) {
                            exception5_2.addSuppressed(exception4);
                        }
                    }
                    throw exception5_2;
                }
                if (value1_6 != null) {
                    value1_6.close();
                }
            }
        }
    }

    private boolean operation2686() {
        boolean flag1 = this.field7615 != null && !this.field7615.isClosed() && this.field7615.size() >= field7620;
        boolean flag2 = this.field7616 != null && !this.field7616.isClosed() && this.field7616.size() >= field7621;
        if (flag1 && flag2) {
            return true;
        } else {
            this.operation2694();
            try {
                this.field7615 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_360_PARAMS, 136, field7622);
                this.field7616 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_OUTLINE_360_RANGES, 136, field7623);
                return true;
            } catch (RuntimeException exception4_2) {
                this.operation2694();
                return false;
            }
        }
    }

    public void operation2687() {
        if (!this.field7613.isEmpty() && this.field7617) {
            if (this.operation2686()) {
                try {
                    MemoryStack value1_7 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer2_3 = value1_7.calloc(16384);
                        ByteBuffer buffer3_2 = value1_7.calloc(field7618);
                        this.operation2695(buffer2_3, buffer3_2, this.field7613);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field7615.slice(0L, buffer2_3.remaining()), buffer2_3);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field7616.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field7617 = false;
                    } catch (Throwable exception5_3) {
                        if (value1_7 != null) {
                            try {
                                value1_7.close();
                            } catch (Throwable exception4_3) {
                                exception5_3.addSuppressed(exception4_3);
                            }
                        }
                        throw exception5_3;
                    }
                    if (value1_7 != null) {
                        value1_7.close();
                    }
                } catch (RuntimeException exception6) {
                    this.field7617 = true;
                }
            }
        }
    }

    public boolean operation2688(RenderPipeline value1_3) {
        return value1_3 == field7612;
    }

    @Override
    public void close() {
        this.field7613.clear();
        this.field7614 = null;
        this.operation2694();
    }

    private static float operation2689(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    int operation2690(RecoveredType278 value1_4) {
        int intValue2_2 = this.field7613.size();
        if (intValue2_2 == 256) {
            return -1;
        } else {
            this.field7613.add(value1_4);
            this.field7617 = true;
            return intValue2_2;
        }
    }

    public void operation2691(RecoveredType278 value1_5) {
        this.operation2684(this.field7614, value1_5);
    }

    public void operation2692() {
        this.field7613.clear();
        this.field7617 = false;
    }

    public void setField7614(DrawContext drawContext1_3) {
        this.field7614 = drawContext1_3;
    }

    private RecoveredType287() {
    }

    private void operation2694() {
        if (this.field7615 != null) {
            this.field7615.close();
            this.field7615 = null;
        }
        if (this.field7616 != null) {
            this.field7616.close();
            this.field7616 = null;
        }
    }

    private void operation2695(ByteBuffer buffer1, ByteBuffer buffer2, List<RecoveredType278> list3) {
        int intValue4 = 0;
        for (int index5 = 0; index5 < list3.size(); index5++) {
            RecoveredType278 value6 = (RecoveredType278) list3.get(index5);
            int index7 = index5 * 4 * 4 * 4;
            int index8 = Math.min(value6.ranges().size(), 1024 - intValue4);
            buffer1.putFloat(index7, value6.radiusTopLeft());
            buffer1.putFloat(index7 + 4, value6.radiusTopRight());
            buffer1.putFloat(index7 + 8, value6.radiusBottomRight());
            buffer1.putFloat(index7 + 12, value6.radiusBottomLeft());
            buffer1.putFloat(index7 + 16, value6.width());
            buffer1.putFloat(index7 + 20, value6.height());
            buffer1.putFloat(index7 + 24, value6.thickness());
            buffer1.putFloat(index7 + 28, value6.smoothness());
            operation2674(buffer1, index7 + 32, value6.defaultColor());
            buffer1.putFloat(index7 + 48, intValue4);
            buffer1.putFloat(index7 + 52, index8);
            buffer1.putFloat(index7 + 56, value6.blendDegrees());
            buffer1.putFloat(index7 + 60, value6.angleOffsetDegrees());
            for (int index9 = 0; index9 < index8; index9++) {
                RecoveredType180 value10 = value6.ranges().get(index9);
                int index11 = (intValue4 + index9) * 2 * 4 * 4;
                buffer2.putFloat(index11, value10.startDegrees());
                buffer2.putFloat(index11 + 4, value10.endDegrees());
                buffer2.putFloat(index11 + 8, 0.0F);
                buffer2.putFloat(index11 + 12, 0.0F);
                operation2674(buffer2, index11 + 16, value10.color());
            }
            intValue4 += index8;
        }
        buffer1.position(0);
        buffer2.position(0);
    }
}
