package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType258 implements AutoCloseable {

    private static final int field7133 = 512;

    private static final int field7134 = 5;

    private static final int field7135 = 4;

    private static final int field7136 = 40960;

    private static volatile RecoveredType258 field7137;

    private static final VertexFormat field7138 = VertexFormat.builder().add(RecoveredType258.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType258.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType258.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field7139 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2526(RecoveredType258.field7151)).withVertexShader(operation2526(RecoveredType258.field7152)).withFragmentShader(operation2526(RecoveredType258.field7153)).withVertexFormat(field7138, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType258.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType258.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType258.TEXT_RIPPLEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType105> field7140 = new ArrayList<>(128);

    private DrawContext field7141;

    private GpuBuffer field7142;

    private boolean field7143 = true;

    private static final String TEXT_RIPPLEPARAMSARRAY = "RippleParamsArray";

    private static final long field7144 = 40960L;

    private static final long field7145 = 40960L;

    private static final int field7146 = 40960;

    private static final float field7147 = 255.0F;

    private static final float field7148 = 255.0F;

    private static final float field7149 = 255.0F;

    private static final float field7150 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_RIPPLE_PARAMS = "deluxe_ripple_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field7151 = "pipeline/ripple";

    private static final String field7152 = "core/ripple";

    private static final String field7153 = "core/ripple";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_RIPPLEPARAMSARRAY_2 = "RippleParamsArray";

    int operation2510(RecoveredType105 value1) {
        int intValue2_2 = this.field7140.size();
        if (intValue2_2 == 512) {
            return -1;
        } else {
            this.field7140.add(value1);
            this.field7143 = true;
            return intValue2_2;
        }
    }

    public void setField7141(DrawContext drawContext1) {
        this.field7141 = drawContext1;
    }

    public void operation2512() {
        this.field7141 = null;
    }

    public void operation2513(RecoveredType105 value1_2) {
        this.operation2527(this.field7141, value1_2);
    }

    public void operation2514() {
        if (!this.field7140.isEmpty() && this.field7143) {
            GpuBuffer buffer1 = this.operation2525();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation2522(value2_2, this.field7140);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field7143 = false;
                    } catch (Throwable exception6) {
                        if (value2_2 != null) {
                            try {
                                value2_2.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_2 != null) {
                        value2_2.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field7143 = true;
                }
            }
        }
    }

    public static RecoveredType258 operation2516() {
        RecoveredType258 value0 = field7137;
        if (value0 == null) {
            synchronized (RecoveredType258.class) {
                value0 = field7137;
                if (value0 == null) {
                    value0 = new RecoveredType258();
                    field7137 = value0;
                }
            }
        }
        return value0;
    }

    public boolean operation2517(RenderPipeline value1_3) {
        return value1_3 == field7139;
    }

    public static void operation2518() {
        RecoveredType258 value0_2 = field7137;
        if (value0_2 != null) {
            value0_2.close();
            field7137 = null;
        }
    }

    private RecoveredType258() {
    }

    public void operation2519() {
        this.field7140.clear();
        this.field7143 = false;
    }

    private void operation2520() {
        if (this.field7142 != null) {
            this.field7142.close();
            this.field7142 = null;
        }
    }

    public void operation2521(RenderPass value1_4) {
        if (value1_4 != null && !this.field7140.isEmpty()) {
            GpuBuffer buffer2 = this.operation2523();
            if (buffer2 != null) {
                value1_4.setUniform(TEXT_RIPPLEPARAMSARRAY, buffer2);
            }
        }
    }

    private ByteBuffer operation2522(MemoryStack value1_5, List<RecoveredType105> list2) {
        ByteBuffer buffer3_2 = value1_5.calloc(Math.min(field7146, list2.size() * 5 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType105 value5 = (RecoveredType105) list2.get(index4);
            int index6 = index4 * 5 * 4 * 4;
            buffer3_2.putFloat(index6, value5.radiusTopLeft());
            buffer3_2.putFloat(index6 + 4, value5.radiusTopRight());
            buffer3_2.putFloat(index6 + 8, value5.radiusBottomRight());
            buffer3_2.putFloat(index6 + 12, value5.radiusBottomLeft());
            buffer3_2.putFloat(index6 + 16, value5.width());
            buffer3_2.putFloat(index6 + 20, value5.height());
            buffer3_2.putFloat(index6 + 24, value5.smoothness());
            buffer3_2.putFloat(index6 + 28, value5.isTextured() ? 1.0F : 0.0F);
            buffer3_2.putFloat(index6 + 32, value5.centerX());
            buffer3_2.putFloat(index6 + 36, value5.centerY());
            buffer3_2.putFloat(index6 + 40, value5.rippleRadius());
            buffer3_2.putFloat(index6 + 44, value5.rippleSmoothness());
            operation2524(buffer3_2, index6 + 48, value5.sourceColor());
            operation2524(buffer3_2, index6 + 64, value5.targetColor());
        }
        buffer3_2.position(0);
        return buffer3_2;
    }

    @Override
    public void close() {
        this.field7140.clear();
        this.field7141 = null;
        this.operation2520();
    }

    private GpuBuffer operation2523() {
        if (!this.field7143 && this.field7142 != null) {
            return this.field7142;
        } else {
            this.operation2514();
            if (!this.field7143 && this.field7142 != null) {
                return this.field7142;
            } else {
                this.operation2520();
                this.operation2514();
                return this.field7142;
            }
        }
    }

    private static void operation2524(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field7147);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field7148);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field7149);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field7150);
    }

    private GpuBuffer operation2525() {
        if (this.field7142 != null && !this.field7142.isClosed() && this.field7142.size() >= field7144) {
            return this.field7142;
        } else {
            this.operation2520();
            try {
                this.field7142 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_RIPPLE_PARAMS, 136, field7145);
                return this.field7142;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static Identifier operation2526(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private void operation2527(DrawContext drawContext1_2, RecoveredType105 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType116(value3, value2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }
}
