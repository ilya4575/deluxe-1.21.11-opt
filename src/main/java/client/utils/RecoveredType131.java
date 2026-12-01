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

public final class RecoveredType131 implements AutoCloseable {

    private static final int field10990 = 256;

    private static final int field10991 = 2;

    private static final int field10992 = 4;

    private static final int field10993 = 8192;

    private static volatile RecoveredType131 field10994;

    public static final RenderPipeline field10995 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3700(RecoveredType131.field11008)).withVertexShader(operation3700(RecoveredType131.field11009)).withFragmentShader(operation3700(RecoveredType131.field11010)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType131.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType131.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType131.TEXT_ARCPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType85> field10996 = new ArrayList<>(64);

    private DrawContext field10997;

    private GpuBuffer field10998;

    private boolean field10999 = true;

    private static final String TEXT_ARCPARAMSARRAY = "ArcParamsArray";

    private static final long field11000 = 8192L;

    private static final long field11001 = 8192L;

    private static final float field11002 = 0.5F;

    private static final float field11003 = 0.5F;

    private static final float field11004 = 255.0F;

    private static final float field11005 = 255.0F;

    private static final float field11006 = 255.0F;

    private static final float field11007 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_ARC_PARAMS = "deluxe_arc_params";

    private static final String field11008 = "pipeline/arc_divider";

    private static final String field11009 = "core/arc_divider";

    private static final String field11010 = "core/arc_divider";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_ARCPARAMSARRAY_2 = "ArcParamsArray";

    public boolean operation3698(RenderPipeline value1) {
        return value1 == field10995;
    }

    private GpuBuffer operation3699() {
        if (this.field10998 != null && !this.field10998.isClosed() && this.field10998.size() >= field11000) {
            return this.field10998;
        } else {
            this.operation3703();
            try {
                this.field10998 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_ARC_PARAMS, 136, field11001);
                return this.field10998;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static Identifier operation3700(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private ByteBuffer operation3701(MemoryStack value1_2, List<RecoveredType85> list2) {
        ByteBuffer buffer3 = value1_2.calloc(Math.min(8192, list2.size() * 2 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType85 value5 = (RecoveredType85) list2.get(index4);
            int index6 = index4 * 2 * 4 * 4;
            buffer3.putFloat(index6, value5.halfWidth());
            buffer3.putFloat(index6 + 4, Math.max(value5.lift(), 0.0F));
            buffer3.putFloat(index6 + 8, Math.max(value5.thickness(), field11002));
            buffer3.putFloat(index6 + 12, Math.max(value5.feather(), field11003));
            operation3705(buffer3, index6 + 16, value5.color());
        }
        buffer3.position(0);
        return buffer3;
    }

    public void setField10997(DrawContext drawContext1) {
        this.field10997 = drawContext1;
    }

    private void operation3703() {
        if (this.field10998 != null) {
            this.field10998.close();
            this.field10998 = null;
        }
    }

    int operation3704(RecoveredType85 value1_3) {
        int intValue2_2 = this.field10996.size();
        if (intValue2_2 == 256) {
            return -1;
        } else {
            this.field10996.add(value1_3);
            this.field10999 = true;
            return intValue2_2;
        }
    }

    private static void operation3705(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field11004);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field11005);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field11006);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field11007);
    }

    public void operation3706(RecoveredType85 value1_4) {
        this.operation3710(this.field10997, value1_4);
    }

    public void operation3708() {
        this.field10996.clear();
        this.field10999 = false;
    }

    public static void operation3709() {
        RecoveredType131 value0 = field10994;
        if (value0 != null) {
            value0.close();
            field10994 = null;
        }
    }

    private void operation3710(DrawContext drawContext1_2, RecoveredType85 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType291(value3, value2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }

    private GpuBuffer operation3711() {
        if (!this.field10999 && this.field10998 != null) {
            return this.field10998;
        } else {
            this.operation3714();
            if (!this.field10999 && this.field10998 != null) {
                return this.field10998;
            } else {
                this.operation3703();
                this.operation3714();
                return this.field10998;
            }
        }
    }

    public void operation3712(RenderPass value1_5) {
        if (value1_5 != null && !this.field10996.isEmpty()) {
            GpuBuffer buffer2 = this.operation3711();
            if (buffer2 != null) {
                value1_5.setUniform(TEXT_ARCPARAMSARRAY, buffer2);
            }
        }
    }

    private RecoveredType131() {
    }

    public void operation3713() {
        this.field10997 = null;
    }

    public void operation3714() {
        if (!this.field10996.isEmpty() && this.field10999) {
            GpuBuffer buffer1 = this.operation3699();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation3701(value2_2, this.field10996);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field10999 = false;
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
                    this.field10999 = true;
                }
            }
        }
    }

    public static RecoveredType131 operation3715() {
        RecoveredType131 value0_2 = field10994;
        if (value0_2 == null) {
            synchronized (RecoveredType131.class) {
                value0_2 = field10994;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType131();
                    field10994 = value0_2;
                }
            }
        }
        return value0_2;
    }

    @Override
    public void close() {
        this.field10996.clear();
        this.field10997 = null;
        this.operation3703();
    }
}
