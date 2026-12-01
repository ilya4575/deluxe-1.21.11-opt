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

public final class RecoveredType198 implements AutoCloseable {

    private static final int field5166 = 256;

    private static final int field5167 = 3;

    private static final int field5168 = 4;

    private static final int field5169 = 12288;

    private static volatile RecoveredType198 field5170;

    public static final RenderPipeline field5171 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2066(RecoveredType198.field5183)).withVertexShader(operation2066(RecoveredType198.field5184)).withFragmentShader(operation2066(RecoveredType198.field5185)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType198.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType198.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType198.TEXT_PICKERPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType276> field5172 = new ArrayList<>(64);

    private DrawContext field5173;

    private GpuBuffer field5174;

    private boolean field5175 = true;

    private static final String TEXT_PICKERPARAMSARRAY = "PickerParamsArray";

    private static final long field5176 = 12288L;

    private static final long field5177 = 12288L;

    private static final float field5178 = 0.5F;

    private static final float field5179 = 255.0F;

    private static final float field5180 = 255.0F;

    private static final float field5181 = 255.0F;

    private static final float field5182 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_PICKER_PARAMS = "deluxe_picker_params";

    private static final String field5183 = "pipeline/picker";

    private static final String field5184 = "core/picker";

    private static final String field5185 = "core/picker";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_PICKERPARAMSARRAY_2 = "PickerParamsArray";

    private static void operation2063(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field5179);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field5180);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field5181);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field5182);
    }

    public boolean operation2064(RenderPipeline value1) {
        return value1 == field5171;
    }

    @Override
    public void close() {
        this.field5172.clear();
        this.field5173 = null;
        this.operation2071();
    }

    public static void operation2065() {
        RecoveredType198 value0 = field5170;
        if (value0 != null) {
            value0.close();
            field5170 = null;
        }
    }

    private static Identifier operation2066(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation2068(DrawContext drawContext1, RecoveredType276 value2) {
        this.setField5173(drawContext1);
        this.operation2079(value2);
        this.operation2073();
    }

    private void operation2069(DrawContext drawContext1_2, RecoveredType276 value2_2) {
        if (drawContext1_2 != null && value2_2 != null && value2_2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType336(value3, value2_2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }

    private ByteBuffer operation2070(MemoryStack value1_2, List<RecoveredType276> list2) {
        ByteBuffer buffer3 = value1_2.calloc(Math.min(12288, list2.size() * 3 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType276 value5 = (RecoveredType276) list2.get(index4);
            int index6 = index4 * 3 * 4 * 4;
            buffer3.putFloat(index6, value5.mode());
            buffer3.putFloat(index6 + 4, Math.max(value5.radius(), 0.0F));
            buffer3.putFloat(index6 + 8, Math.max(value5.smoothness(), field5178));
            buffer3.putFloat(index6 + 12, Math.max(0.0F, Math.min(1.0F, value5.alpha())));
            buffer3.putFloat(index6 + 16, value5.field16373());
            buffer3.putFloat(index6 + 20, value5.field16374());
            buffer3.putFloat(index6 + 24, Math.max(value5.checkerPx(), 1.0F));
            buffer3.putFloat(index6 + 28, 0.0F);
            operation2063(buffer3, index6 + 32, value5.solidColor());
        }
        buffer3.position(0);
        return buffer3;
    }

    private void operation2071() {
        if (this.field5174 != null) {
            this.field5174.close();
            this.field5174 = null;
        }
    }

    public static RecoveredType198 operation2072() {
        RecoveredType198 value0_2 = field5170;
        if (value0_2 == null) {
            synchronized (RecoveredType198.class) {
                value0_2 = field5170;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType198();
                    field5170 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private RecoveredType198() {
    }

    public void operation2073() {
        this.field5173 = null;
    }

    public void operation2074() {
        this.field5172.clear();
        this.field5175 = false;
    }

    public void setField5173(DrawContext drawContext1_3) {
        this.field5173 = drawContext1_3;
    }

    private GpuBuffer operation2076() {
        if (this.field5174 != null && !this.field5174.isClosed() && this.field5174.size() >= field5176) {
            return this.field5174;
        } else {
            this.operation2071();
            try {
                this.field5174 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_PICKER_PARAMS, 136, field5177);
                return this.field5174;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation2077(RenderPass value1_3) {
        if (value1_3 != null && !this.field5172.isEmpty()) {
            GpuBuffer buffer2 = this.operation2081();
            if (buffer2 != null) {
                value1_3.setUniform(TEXT_PICKERPARAMSARRAY, buffer2);
            }
        }
    }

    public void operation2078() {
        if (!this.field5172.isEmpty() && this.field5175) {
            GpuBuffer buffer1 = this.operation2076();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_3 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation2070(value2_3, this.field5172);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field5175 = false;
                    } catch (Throwable exception6) {
                        if (value2_3 != null) {
                            try {
                                value2_3.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_3 != null) {
                        value2_3.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field5175 = true;
                }
            }
        }
    }

    public void operation2079(RecoveredType276 value1_4) {
        this.operation2069(this.field5173, value1_4);
    }

    int operation2080(RecoveredType276 value1_5) {
        int intValue2_2 = this.field5172.size();
        if (intValue2_2 == 256) {
            return -1;
        } else {
            this.field5172.add(value1_5);
            this.field5175 = true;
            return intValue2_2;
        }
    }

    private GpuBuffer operation2081() {
        if (!this.field5175 && this.field5174 != null) {
            return this.field5174;
        } else {
            this.operation2078();
            if (!this.field5175 && this.field5174 != null) {
                return this.field5174;
            } else {
                this.operation2071();
                this.operation2078();
                return this.field5174;
            }
        }
    }
}
