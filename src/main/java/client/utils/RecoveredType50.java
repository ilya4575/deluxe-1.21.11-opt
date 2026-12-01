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

public final class RecoveredType50 implements AutoCloseable {

    private static final int field1900 = 2048;

    private static final int field1901 = 2;

    private static final int field1902 = 4;

    private static final int field1903 = 65536;

    private static volatile RecoveredType50 field1904;

    public static final RenderPipeline field1905 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1074(RecoveredType50.field1917)).withVertexShader(operation1074(RecoveredType50.field1918)).withFragmentShader(operation1074(RecoveredType50.field1919)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType50.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType50.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType50.TEXT_LINEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType27> field1906 = new ArrayList<>(128);

    private DrawContext field1907;

    private GpuBuffer field1908;

    private boolean field1909 = true;

    private static final String TEXT_LINEPARAMSARRAY = "LineParamsArray";

    private static final long field1910 = 65536L;

    private static final long field1911 = 65536L;

    private static final int field1912 = 65536;

    private static final float field1913 = 255.0F;

    private static final float field1914 = 255.0F;

    private static final float field1915 = 255.0F;

    private static final float field1916 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_LINE_PARAMS = "deluxe_line_params";

    private static final String field1917 = "pipeline/line";

    private static final String field1918 = "core/line";

    private static final String field1919 = "core/line";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_LINEPARAMSARRAY_2 = "LineParamsArray";

    public static void operation1070() {
        RecoveredType50 value0 = field1904;
        if (value0 != null) {
            value0.close();
            field1904 = null;
        }
    }

    private ByteBuffer operation1071(MemoryStack value1, List<RecoveredType27> list2) {
        ByteBuffer buffer3 = value1.calloc(Math.min(field1912, list2.size() * 2 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType27 value5 = (RecoveredType27) list2.get(index4);
            int index6 = value5.color();
            int index7 = index4 * 2 * 4 * 4;
            buffer3.putFloat(index7, (index6 >>> 16 & 0xFF) / field1913);
            buffer3.putFloat(index7 + 4, (index6 >>> 8 & 0xFF) / field1914);
            buffer3.putFloat(index7 + 8, (index6 & 0xFF) / field1915);
            buffer3.putFloat(index7 + 12, (index6 >>> 24 & 0xFF) / field1916);
            buffer3.putFloat(index7 + 16, value5.length());
            buffer3.putFloat(index7 + 20, value5.thickness());
            buffer3.putFloat(index7 + 24, value5.fadeStart());
            buffer3.putFloat(index7 + 28, value5.fadeEnd());
        }
        buffer3.position(0);
        return buffer3;
    }

    public boolean operation1072(RenderPipeline value1_2) {
        return value1_2 == field1905;
    }

    public static RecoveredType50 operation1073() {
        RecoveredType50 value0_2 = field1904;
        if (value0_2 == null) {
            synchronized (RecoveredType50.class) {
                value0_2 = field1904;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType50();
                    field1904 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private static Identifier operation1074(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private void operation1075(DrawContext drawContext1, RecoveredType27 value2) {
        if (drawContext1 != null && value2 != null && value2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1);
                ((DrawContextAccessor) drawContext1).getGuiRenderState().addSimpleElement(new RecoveredType319(value3, value2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }

    private GpuBuffer operation1076() {
        if (this.field1908 != null && !this.field1908.isClosed() && this.field1908.size() >= field1910) {
            return this.field1908;
        } else {
            this.operation1086();
            try {
                this.field1908 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_LINE_PARAMS, 136, field1911);
                return this.field1908;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation1077(RenderPass value1_3) {
        if (value1_3 != null && !this.field1906.isEmpty()) {
            GpuBuffer buffer2 = this.operation1082();
            if (buffer2 != null) {
                value1_3.setUniform(TEXT_LINEPARAMSARRAY, buffer2);
            }
        }
    }

    int operation1078(RecoveredType27 value1_4) {
        int intValue2 = this.field1906.size();
        if (intValue2 == 2048) {
            return -1;
        } else {
            this.field1906.add(value1_4);
            this.field1909 = true;
            return intValue2;
        }
    }

    public void operation1079() {
        this.field1907 = null;
    }

    public void operation1080(RecoveredType27 value1_5) {
        this.operation1075(this.field1907, value1_5);
    }

    public void operation1081() {
        this.field1906.clear();
        this.field1909 = false;
    }

    private GpuBuffer operation1082() {
        if (!this.field1909 && this.field1908 != null) {
            return this.field1908;
        } else {
            this.operation1085();
            if (!this.field1909 && this.field1908 != null) {
                return this.field1908;
            } else {
                this.operation1086();
                this.operation1085();
                return this.field1908;
            }
        }
    }

    public void setField1907(DrawContext drawContext1_2) {
        this.field1907 = drawContext1_2;
    }

    private RecoveredType50() {
    }

    public void operation1085() {
        if (!this.field1906.isEmpty() && this.field1909) {
            GpuBuffer buffer1 = this.operation1076();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation1071(value2_2, this.field1906);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field1909 = false;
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
                    this.field1909 = true;
                }
            }
        }
    }

    private void operation1086() {
        if (this.field1908 != null) {
            this.field1908.close();
            this.field1908 = null;
        }
    }

    @Override
    public void close() {
        this.field1906.clear();
        this.field1907 = null;
        this.operation1086();
    }
}
