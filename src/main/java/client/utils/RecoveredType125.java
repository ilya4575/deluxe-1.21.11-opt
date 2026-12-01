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

public final class RecoveredType125 implements AutoCloseable {

    private static final int field4357 = 256;

    private static final int field4358 = 4;

    private static final int field4359 = 4096;

    private static volatile RecoveredType125 field4360;

    private static final VertexFormat field4361 = VertexFormat.builder().add(RecoveredType125.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType125.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType125.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType125.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field4362 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1768(RecoveredType125.field4371)).withVertexShader(operation1768(RecoveredType125.field4372)).withFragmentShader(operation1768(RecoveredType125.field4373)).withVertexFormat(field4361, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType125.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType125.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType125.TEXT_SHIMMERPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType315> field4363 = new ArrayList<>(32);

    private final Map<RecoveredType125.NestedType505, RecoveredType8> field4364 = new LinkedHashMap<>(16);

    private DrawContext field4365;

    private GpuBuffer field4366;

    private boolean field4367;

    private static final String TEXT_SHIMMERPARAMSARRAY = "ShimmerParamsArray";

    private static final String field4368 = "[ShimmerRenderer] submit failed";

    private static final long field4369 = 4096L;

    private static final long field4370 = 4096L;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_SHIMMER_PARAMS = "deluxe_shimmer_params";

    private static final String TEXT_DELUXE_SHIMMER_PARAMS_2 = "deluxe_shimmer_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field4371 = "pipeline/shimmer";

    private static final String field4372 = "core/shimmer";

    private static final String field4373 = "core/shimmer";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_SHIMMERPARAMSARRAY_2 = "ShimmerParamsArray";

    public boolean operation1761(RenderPipeline value1) {
        return value1 == field4362;
    }

    public void operation1762() {
        this.field4365 = null;
        this.field4364.clear();
    }

    @Override
    public void close() {
        this.field4363.clear();
        this.field4364.clear();
        this.operation1773();
        this.field4365 = null;
    }

    private GpuBuffer operation1763() {
        if (!this.field4367 && this.field4366 != null) {
            return this.field4366;
        } else {
            this.operation1766();
            if (!this.field4367 && this.field4366 != null) {
                return this.field4366;
            } else {
                this.operation1773();
                MemoryStack value1_6 = MemoryStack.stackPush();
                GpuBuffer buffer2;
                try {
                    this.field4366 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SHIMMER_PARAMS_2, 128, this.operation1764(value1_6));
                    this.field4367 = false;
                    buffer2 = this.field4366;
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
                return buffer2;
            }
        }
    }

    private ByteBuffer operation1764(MemoryStack value1_2) {
        ByteBuffer buffer2_2 = value1_2.calloc(4096);
        for (int index3 = 0; index3 < this.field4363.size(); index3++) {
            RecoveredType315 value4 = this.field4363.get(index3);
            int index5 = index3 * 4 * 4;
            buffer2_2.putFloat(index5, value4.progress());
            buffer2_2.putFloat(index5 + 4, value4.halfWidth());
            buffer2_2.putFloat(index5 + 8, value4.intensity());
            buffer2_2.putFloat(index5 + 12, 0.0F);
        }
        buffer2_2.position(0);
        return buffer2_2;
    }

    public void operation1765(RenderPass value1_3) {
        if (value1_3 != null && !this.field4363.isEmpty()) {
            GpuBuffer buffer2_3 = this.operation1763();
            if (buffer2_3 != null) {
                value1_3.setUniform(TEXT_SHIMMERPARAMSARRAY, buffer2_3);
            }
        }
    }

    public void operation1766() {
        if (!this.field4363.isEmpty() && this.field4367) {
            GpuBuffer buffer1 = this.operation1775();
            if (buffer1 != null) {
                try {
                    MemoryStack value2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation1764(value2);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field4367 = false;
                    } catch (Throwable exception6) {
                        if (value2 != null) {
                            try {
                                value2.close();
                            } catch (Throwable exception5_2) {
                                exception6.addSuppressed(exception5_2);
                            }
                        }
                        throw exception6;
                    }
                    if (value2 != null) {
                        value2.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field4367 = true;
                }
            }
        }
    }

    private static Identifier operation1768(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation1769(DrawContext drawContext1) {
        if (this.field4365 != drawContext1) {
            this.field4364.clear();
        }
        this.field4365 = drawContext1;
    }

    public void operation1770() {
        this.field4363.clear();
        this.field4367 = false;
    }

    public void operation1771(RecoveredType315 value1_4) {
        if (this.field4365 != null && value1_4 != null) {
            try {
                GuiRenderState value2_2 = ((DrawContextAccessor) this.field4365).getGuiRenderState();
                int intValue3 = ((RecoveredType182) value2_2).getLayerSerial();
                Matrix3x2f value4_2 = RecoveredType70.operation3204(this.field4365);
                ScreenRect value5 = RecoveredType324.operation2920();
                RecoveredType125.NestedType505 value6 = new RecoveredType125.NestedType505(value2_2, intValue3, value5);
                RecoveredType8 value7 = this.field4364.get(value6);
                if (value7 == null) {
                    value7 = new RecoveredType8(value4_2, value1_4, value5);
                    this.field4364.put(value6, value7);
                    value2_2.addSimpleElement(value7);
                }
            } catch (RuntimeException exception8) {
                DeluxeClient.logger().warn(field4368, exception8);
            }
        }
    }

    int operation1772(RecoveredType8 value1_5) {
        int intValue2 = this.field4363.size();
        if (intValue2 >= 256) {
            return -1;
        } else {
            this.field4363.add(value1_5.shimmer());
            this.field4367 = true;
            return intValue2;
        }
    }

    private void operation1773() {
        if (this.field4366 != null) {
            this.field4366.close();
            this.field4366 = null;
        }
    }

    private RecoveredType125() {
    }

    public static RecoveredType125 operation1774() {
        RecoveredType125 value0 = field4360;
        if (value0 == null) {
            synchronized (RecoveredType125.class) {
                value0 = field4360;
                if (value0 == null) {
                    value0 = new RecoveredType125();
                    field4360 = value0;
                }
            }
        }
        return value0;
    }

    private GpuBuffer operation1775() {
        if (this.field4366 != null && !this.field4366.isClosed() && this.field4366.size() >= field4369) {
            return this.field4366;
        } else {
            this.operation1773();
            try {
                this.field4366 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SHIMMER_PARAMS, 136, field4370);
                return this.field4366;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public static void operation1776() {
        RecoveredType125 value0_2 = field4360;
        if (value0_2 != null) {
            value0_2.close();
            field4360 = null;
        }
    }

    private record NestedType505(GuiRenderState state, int layer, ScreenRect scissor) {
    }
}
