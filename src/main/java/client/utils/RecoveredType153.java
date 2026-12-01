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

public final class RecoveredType153 implements AutoCloseable {

    private static final int field11299 = 64;

    private static final int field11300 = 8;

    private static final int field11301 = 2048;

    private static volatile RecoveredType153 field11302;

    private static final VertexFormat field11303 = VertexFormat.builder().add(RecoveredType153.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType153.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType153.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType153.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field11304 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3821(RecoveredType153.field11315)).withVertexShader(operation3821(RecoveredType153.field11316)).withFragmentShader(operation3821(RecoveredType153.field11317)).withVertexFormat(field11303, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType153.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType153.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType153.TEXT_MENUGRIDPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType184> field11305 = new ArrayList<>(4);

    private final Map<RecoveredType153.NestedType512, RecoveredType344> field11306 = new LinkedHashMap<>(4);

    private DrawContext field11307;

    private GpuBuffer field11308;

    private boolean field11309;

    private static final String TEXT_MENUGRIDPARAMSARRAY = "MenuGridParamsArray";

    private static final String field11310 = "[MenuGridRenderer] submit failed";

    private static final long field11311 = 1000000000000L;

    private static final float field11312 = 1.0E9F;

    private static final long field11313 = 2048L;

    private static final long field11314 = 2048L;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_MENU_GRID_PARAMS = "deluxe_menu_grid_params";

    private static final String TEXT_DELUXE_MENU_GRID_PARAMS_2 = "deluxe_menu_grid_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field11315 = "pipeline/menu_grid";

    private static final String field11316 = "core/menu_grid";

    private static final String field11317 = "core/menu_grid";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_MENUGRIDPARAMSARRAY_2 = "MenuGridParamsArray";

    private static Identifier operation3821(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    int operation3822(RecoveredType184 value1) {
        if (this.field11305.size() >= 64) {
            return -1;
        } else {
            this.field11305.add(value1);
            this.field11309 = true;
            return this.field11305.size() - 1;
        }
    }

    private GpuBuffer operation3823() {
        if (!this.field11309 && this.field11308 != null) {
            return this.field11308;
        } else {
            this.operation3836();
            if (!this.field11309 && this.field11308 != null) {
                return this.field11308;
            } else {
                this.operation3831();
                MemoryStack value1_6 = MemoryStack.stackPush();
                GpuBuffer buffer2;
                try {
                    this.field11308 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_MENU_GRID_PARAMS_2, 128, this.operation3828(value1_6));
                    this.field11309 = false;
                    buffer2 = this.field11308;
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

    public void operation3824(RenderPass value1_2) {
        if (value1_2 != null && !this.field11305.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation3823();
            if (buffer2_2 != null) {
                value1_2.setUniform(TEXT_MENUGRIDPARAMSARRAY, buffer2_2);
            }
        }
    }

    public boolean operation3826(RenderPipeline value1_3) {
        return value1_3 == field11304;
    }

    public static RecoveredType153 operation3827() {
        RecoveredType153 value0 = field11302;
        if (value0 == null) {
            synchronized (RecoveredType153.class) {
                value0 = field11302;
                if (value0 == null) {
                    value0 = new RecoveredType153();
                    field11302 = value0;
                }
            }
        }
        return value0;
    }

    private RecoveredType153() {
    }

    private ByteBuffer operation3828(MemoryStack value1_4) {
        ByteBuffer buffer2_3 = value1_4.calloc(2048);
        float floatValue3 = (float) (System.nanoTime() % field11311) / field11312;
        for (int index4 = 0; index4 < this.field11305.size(); index4++) {
            int index5 = index4 * 8 * 4;
            buffer2_3.putFloat(index5, this.field11305.get(index4).width());
            buffer2_3.putFloat(index5 + 4, this.field11305.get(index4).height());
            buffer2_3.putFloat(index5 + 8, this.field11305.get(index4).cellPx());
            buffer2_3.putFloat(index5 + 12, this.field11305.get(index4).lineWidthPx());
            buffer2_3.putFloat(index5 + 16, this.field11305.get(index4).mouseX() - this.field11305.get(index4).field5057());
            buffer2_3.putFloat(index5 + 20, this.field11305.get(index4).mouseY() - this.field11305.get(index4).field5058());
            buffer2_3.putFloat(index5 + 24, this.field11305.get(index4).influenceRadiusPx());
            buffer2_3.putFloat(index5 + 28, floatValue3);
        }
        buffer2_3.position(0);
        return buffer2_3;
    }

    @Override
    public void close() {
        this.field11305.clear();
        this.field11306.clear();
        this.operation3831();
        this.field11307 = null;
    }

    public void operation3829() {
        this.field11305.clear();
        this.field11309 = false;
    }

    public static void operation3830() {
        RecoveredType153 value0_2 = field11302;
        if (value0_2 != null) {
            value0_2.close();
            field11302 = null;
        }
    }

    private void operation3831() {
        if (this.field11308 != null) {
            this.field11308.close();
            this.field11308 = null;
        }
    }

    private GpuBuffer operation3832() {
        if (this.field11308 != null && !this.field11308.isClosed() && this.field11308.size() >= field11313) {
            return this.field11308;
        } else {
            this.operation3831();
            try {
                this.field11308 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_MENU_GRID_PARAMS, 136, field11314);
                return this.field11308;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation3833() {
        this.field11307 = null;
        this.field11306.clear();
    }

    public void operation3835(RecoveredType184 value1_5) {
        if (this.field11307 != null && value1_5 != null) {
            try {
                GuiRenderState value2 = ((DrawContextAccessor) this.field11307).getGuiRenderState();
                Matrix3x2f value3 = RecoveredType70.operation3204(this.field11307);
                ScreenRect value4 = RecoveredType324.operation2920();
                RecoveredType153.NestedType512 value5 = new RecoveredType153.NestedType512(value2, ((RecoveredType182) value2).getLayerSerial(), value4);
                RecoveredType344 value6 = this.field11306.get(value5);
                if (value6 == null) {
                    value6 = new RecoveredType344(value3, value4);
                    value6.add(value1_5);
                    this.field11306.put(value5, value6);
                    value2.addSimpleElement(value6);
                } else {
                    value6.add(value1_5);
                }
            } catch (RuntimeException exception7) {
                DeluxeClient.logger().warn(field11310, exception7);
            }
        }
    }

    public void operation3836() {
        if (!this.field11305.isEmpty() && this.field11309) {
            GpuBuffer buffer1 = this.operation3832();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation3828(value2_2);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field11309 = false;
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
                } catch (RuntimeException exception7_2) {
                    this.field11309 = true;
                }
            }
        }
    }

    public void operation3837(DrawContext drawContext1) {
        if (this.field11307 != drawContext1) {
            this.field11306.clear();
        }
        this.field11307 = drawContext1;
    }

    private record NestedType512(GuiRenderState state, int layer, ScreenRect scissor) {
    }
}
