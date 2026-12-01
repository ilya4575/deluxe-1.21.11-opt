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

public final class RecoveredType93 implements AutoCloseable {

    private static final int field3915 = 512;

    private static final int field3916 = 2;

    private static final int field3917 = 4;

    private static final int field3918 = 16384;

    private static volatile RecoveredType93 field3919;

    public static final RenderPipeline field3920 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1596(RecoveredType93.field3932)).withVertexShader(operation1596(RecoveredType93.field3933)).withFragmentShader(operation1596(RecoveredType93.field3934)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType93.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType93.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType93.TEXT_CIRCLEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType163> field3921 = new ArrayList<>(128);

    private DrawContext field3922;

    private GpuBuffer field3923;

    private boolean field3924 = true;

    private static final String TEXT_CIRCLEPARAMSARRAY = "CircleParamsArray";

    private static final long field3925 = 16384L;

    private static final long field3926 = 16384L;

    private static final float field3927 = 0.5F;

    private static final float field3928 = 255.0F;

    private static final float field3929 = 255.0F;

    private static final float field3930 = 255.0F;

    private static final float field3931 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_CIRCLE_PARAMS = "deluxe_circle_params";

    private static final String field3932 = "pipeline/circle";

    private static final String field3933 = "core/circle";

    private static final String field3934 = "core/circle";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_CIRCLEPARAMSARRAY_2 = "CircleParamsArray";

    public void operation1577() {
        this.field3921.clear();
        this.field3924 = false;
    }

    @Override
    public void close() {
        this.field3921.clear();
        this.field3922 = null;
        this.operation1579();
    }

    public void operation1578(RecoveredType163 value1) {
        this.operation1580(this.field3922, value1);
    }

    private void operation1579() {
        if (this.field3923 != null) {
            this.field3923.close();
            this.field3923 = null;
        }
    }

    private void operation1580(DrawContext drawContext1, RecoveredType163 value2) {
        if (drawContext1 != null && value2 != null && value2.visible()) {
            try {
                RecoveredType163 value3 = this.operation1589(value2);
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1);
                ((DrawContextAccessor) drawContext1).getGuiRenderState().addSimpleElement(new RecoveredType110(value4, value3, RecoveredType324.operation2920()));
            } catch (RuntimeException exception5) {
            }
        }
    }

    private ByteBuffer operation1581(MemoryStack value1_2, List<RecoveredType163> list2) {
        ByteBuffer buffer3 = value1_2.calloc(Math.min(16384, list2.size() * 2 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType163 value5 = (RecoveredType163) list2.get(index4);
            int index6 = index4 * 2 * 4 * 4;
            buffer3.putFloat(index6, value5.radius());
            buffer3.putFloat(index6 + 4, Math.max(value5.smoothness(), 0.0F));
            buffer3.putFloat(index6 + 8, value5.thickness());
            buffer3.putFloat(index6 + 12, 0.0F);
            operation1595(buffer3, index6 + 16, value5.color());
        }
        buffer3.position(0);
        return buffer3;
    }

    private RecoveredType93() {
    }

    public void operation1582(RenderPass value1_3) {
        if (value1_3 != null && !this.field3921.isEmpty()) {
            GpuBuffer buffer2 = this.operation1590();
            if (buffer2 != null) {
                value1_3.setUniform(TEXT_CIRCLEPARAMSARRAY, buffer2);
            }
        }
    }

    public void operation1583() {
        this.field3922 = null;
    }

    private GpuBuffer operation1585() {
        if (this.field3923 != null && !this.field3923.isClosed() && this.field3923.size() >= field3925) {
            return this.field3923;
        } else {
            this.operation1579();
            try {
                this.field3923 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_CIRCLE_PARAMS, 136, field3926);
                return this.field3923;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation1586() {
        if (!this.field3921.isEmpty() && this.field3924) {
            GpuBuffer buffer1 = this.operation1585();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_3 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation1581(value2_3, this.field3921);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field3924 = false;
                    } catch (Throwable exception6) {
                        if (value2_3 != null) {
                            try {
                                value2_3.close();
                            } catch (Throwable exception5_2) {
                                exception6.addSuppressed(exception5_2);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_3 != null) {
                        value2_3.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field3924 = true;
                }
            }
        }
    }

    int operation1587(RecoveredType163 value1_4) {
        int intValue2_2 = this.field3921.size();
        if (intValue2_2 == 512) {
            return -1;
        } else {
            this.field3921.add(value1_4);
            this.field3924 = true;
            return intValue2_2;
        }
    }

    public boolean operation1588(RenderPipeline value1_5) {
        return value1_5 == field3920;
    }

    private RecoveredType163 operation1589(RecoveredType163 value1_6) {
        return new RecoveredType163(value1_6.field11865(), value1_6.field11866(), Math.max(value1_6.radius(), 0.0F), operation1594(value1_6.thickness(), 0.0F, value1_6.radius()), Math.max(value1_6.smoothness(), field3927), value1_6.color());
    }

    private GpuBuffer operation1590() {
        if (!this.field3924 && this.field3923 != null) {
            return this.field3923;
        } else {
            this.operation1586();
            if (!this.field3924 && this.field3923 != null) {
                return this.field3923;
            } else {
                this.operation1579();
                this.operation1586();
                return this.field3923;
            }
        }
    }

    public static RecoveredType93 operation1591() {
        RecoveredType93 value0 = field3919;
        if (value0 == null) {
            synchronized (RecoveredType93.class) {
                value0 = field3919;
                if (value0 == null) {
                    value0 = new RecoveredType93();
                    field3919 = value0;
                }
            }
        }
        return value0;
    }

    public static void operation1592() {
        RecoveredType93 value0_2 = field3919;
        if (value0_2 != null) {
            value0_2.close();
            field3919 = null;
        }
    }

    public void operation1593(DrawContext drawContext1_2, RecoveredType163 value2_2) {
        this.setField3922(drawContext1_2);
        this.operation1578(value2_2);
        this.operation1583();
    }

    private static float operation1594(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    private static void operation1595(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field3928);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field3929);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field3930);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field3931);
    }

    private static Identifier operation1596(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void setField3922(DrawContext drawContext1_3) {
        this.field3922 = drawContext1_3;
    }
}
