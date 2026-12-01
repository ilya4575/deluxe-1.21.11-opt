package client.utils;

import client.DeluxeClient;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType113 implements AutoCloseable {

    private static final int field4252 = 256;

    private static final int field4253 = 8;

    private static final int field4254 = 8192;

    private static volatile RecoveredType113 field4255;

    private static final VertexFormat field4256 = VertexFormat.builder().add(RecoveredType113.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType113.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType113.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType113.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field4257 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1728(RecoveredType113.field4269)).withVertexShader(operation1728(RecoveredType113.field4270)).withFragmentShader(operation1728(RecoveredType113.field4271)).withVertexFormat(field4256, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType113.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType113.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType113.TEXT_DITHERPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType23> field4258 = new ArrayList<>(16);

    private final Map<RecoveredType113.NestedType502, RecoveredType343> field4259 = new LinkedHashMap<>(8);

    private DrawContext field4260;

    private GpuBuffer field4261;

    private boolean field4262;

    private static final String TEXT_DITHERPARAMSARRAY = "DitherParamsArray";

    private static final String field4263 = "[DitherRenderer] submit failed";

    private static final long field4264 = 1000000000000L;

    private static final float field4265 = 1.0E9F;

    private static final float field4266 = 7.31F;

    private static final long field4267 = 8192L;

    private static final long field4268 = 8192L;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_DITHER_PARAMS = "deluxe_dither_params";

    private static final String TEXT_DELUXE_DITHER_PARAMS_2 = "deluxe_dither_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field4269 = "pipeline/dither";

    private static final String field4270 = "core/dither";

    private static final String field4271 = "core/dither";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_DITHERPARAMSARRAY_2 = "DitherParamsArray";

    public void operation1713() {
        this.field4258.clear();
        this.field4262 = false;
    }

    private RecoveredType113() {
    }

    public void operation1714(RenderPass value1) {
        if (value1 != null && !this.field4258.isEmpty()) {
            GpuBuffer buffer2 = this.operation1723();
            if (buffer2 != null) {
                value1.setUniform(TEXT_DITHERPARAMSARRAY, buffer2);
            }
        }
    }

    @Override
    public void close() {
        this.field4258.clear();
        this.field4259.clear();
        this.operation1726();
        this.field4260 = null;
    }

    private ByteBuffer operation1715(MemoryStack value1_2) {
        ByteBuffer buffer2_2 = value1_2.calloc(8192);
        float floatValue3 = (float) (System.nanoTime() % field4264) / field4265;
        for (int index4 = 0; index4 < this.field4258.size(); index4++) {
            RecoveredType23 value5 = this.field4258.get(index4);
            int index6 = index4 * 8 * 4;
            buffer2_2.putFloat(index6, value5.cellSize());
            buffer2_2.putFloat(index6 + 4, value5.width());
            buffer2_2.putFloat(index6 + 8, value5.height());
            buffer2_2.putFloat(index6 + 12, value5.radius());
            buffer2_2.putFloat(index6 + 16, floatValue3);
            buffer2_2.putFloat(index6 + 20, field4266);
            buffer2_2.putFloat(index6 + 24, value5.spread());
            buffer2_2.putFloat(index6 + 28, 0.0F);
        }
        buffer2_2.position(0);
        return buffer2_2;
    }

    int operation1716(RecoveredType23 value1_3) {
        int intValue2 = this.field4258.size();
        if (intValue2 >= 256) {
            return -1;
        } else {
            this.field4258.add(value1_3);
            this.field4262 = true;
            return intValue2;
        }
    }

    public void operation1717(DrawContext drawContext1) {
        if (this.field4260 != drawContext1) {
            this.field4259.clear();
        }
        this.field4260 = drawContext1;
    }

    public boolean operation1718(RenderPipeline value1_4) {
        return value1_4 == field4257;
    }

    public static RecoveredType113 operation1720() {
        RecoveredType113 value0 = field4255;
        if (value0 == null) {
            synchronized (RecoveredType113.class) {
                value0 = field4255;
                if (value0 == null) {
                    value0 = new RecoveredType113();
                    field4255 = value0;
                }
            }
        }
        return value0;
    }

    private GpuBuffer operation1721() {
        if (this.field4261 != null && !this.field4261.isClosed() && this.field4261.size() >= field4267) {
            return this.field4261;
        } else {
            this.operation1726();
            try {
                this.field4261 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_DITHER_PARAMS, 136, field4268);
                return this.field4261;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation1722(RecoveredType23 value1_5) {
        if (this.field4260 != null && value1_5 != null) {
            try {
                GuiRenderState value2 = ((DrawContextAccessor) this.field4260).getGuiRenderState();
                int intValue3 = ((RecoveredType182) value2).getLayerSerial();
                Matrix3x2f value4 = RecoveredType70.operation3204(this.field4260);
                ScreenRect value5_2 = RecoveredType324.operation2920();
                RecoveredType113.NestedType502 value6 = new RecoveredType113.NestedType502(value2, intValue3, value5_2);
                RecoveredType343 value7 = this.field4259.get(value6);
                if (value7 == null) {
                    value7 = new RecoveredType343(value4, value5_2);
                    value7.add(value1_5);
                    this.field4259.put(value6, value7);
                    value2.addSimpleElement(value7);
                } else {
                    value7.add(value1_5);
                }
            } catch (RuntimeException exception8) {
                DeluxeClient.logger().warn(field4263, exception8);
            }
        }
    }

    private GpuBuffer operation1723() {
        if (!this.field4262 && this.field4261 != null) {
            return this.field4261;
        } else {
            this.operation1729();
            if (!this.field4262 && this.field4261 != null) {
                return this.field4261;
            } else {
                this.operation1726();
                MemoryStack value1_6 = MemoryStack.stackPush();
                GpuBuffer buffer2_3;
                try {
                    this.field4261 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_DITHER_PARAMS_2, 128, this.operation1715(value1_6));
                    this.field4262 = false;
                    buffer2_3 = this.field4261;
                } catch (Throwable exception5) {
                    if (value1_6 != null) {
                        try {
                            value1_6.close();
                        } catch (Throwable exception4) {
                            exception5.addSuppressed(exception4);
                        }
                    }
                    throw exception5;
                }
                if (value1_6 != null) {
                    value1_6.close();
                }
                return buffer2_3;
            }
        }
    }

    public void operation1724() {
        this.field4260 = null;
        this.field4259.clear();
    }

    public static void operation1725() {
        RecoveredType113 value0_2 = field4255;
        if (value0_2 != null) {
            value0_2.close();
            field4255 = null;
        }
    }

    private void operation1726() {
        if (this.field4261 != null) {
            this.field4261.close();
            this.field4261 = null;
        }
    }

    private static Identifier operation1728(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation1729() {
        if (!this.field4258.isEmpty() && this.field4262) {
            GpuBuffer buffer1 = this.operation1721();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation1715(value2_2);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field4262 = false;
                    } catch (Throwable exception6) {
                        if (value2_2 != null) {
                            try {
                                value2_2.close();
                            } catch (Throwable exception5_2) {
                                exception6.addSuppressed(exception5_2);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_2 != null) {
                        value2_2.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field4262 = true;
                }
            }
        }
    }

    private record NestedType502(GuiRenderState state, int layer, ScreenRect scissor) {
    }
}
