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

public final class RecoveredType141 implements AutoCloseable {

    private static final int field11142 = 128;

    private static final int field11143 = 4;

    private static final int field11144 = 4;

    private static final int field11145 = 8192;

    private static volatile RecoveredType141 field11146;

    public static final RenderPipeline field11147 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3788(RecoveredType141.field11159)).withVertexShader(operation3788(RecoveredType141.field11160)).withFragmentShader(operation3788(RecoveredType141.field11161)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType141.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType141.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType141.TEXT_BLOBPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType208> field11148 = new ArrayList<>(16);

    private DrawContext field11149;

    private GpuBuffer field11150;

    private boolean field11151;

    private static final String TEXT_BLOBPARAMSARRAY = "BlobParamsArray";

    private static final long field11152 = 8192L;

    private static final long field11153 = 8192L;

    private static final float field11154 = 0.001F;

    private static final float field11155 = 255.0F;

    private static final float field11156 = 255.0F;

    private static final float field11157 = 255.0F;

    private static final float field11158 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_BLOB_PARAMS = "deluxe_blob_params";

    private static final String field11159 = "pipeline/blob";

    private static final String field11160 = "core/blob";

    private static final String field11161 = "core/blob";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_BLOBPARAMSARRAY_2 = "BlobParamsArray";

    @Override
    public void close() {
        this.field11148.clear();
        this.field11149 = null;
        this.operation3780();
    }

    int operation3774(RecoveredType208 value1) {
        int intValue2_2 = this.field11148.size();
        if (intValue2_2 == 128) {
            return -1;
        } else {
            this.field11148.add(value1);
            this.field11151 = true;
            return intValue2_2;
        }
    }

    public void operation3775(RenderPass value1_2) {
        if (value1_2 != null && !this.field11148.isEmpty()) {
            GpuBuffer buffer2 = this.operation3781();
            if (buffer2 != null) {
                value1_2.setUniform(TEXT_BLOBPARAMSARRAY, buffer2);
            }
        }
    }

    public static void operation3776() {
        RecoveredType141 value0 = field11146;
        if (value0 != null) {
            value0.close();
            field11146 = null;
        }
    }

    public void setField11149(DrawContext drawContext1) {
        this.field11149 = drawContext1;
    }

    public void operation3778() {
        this.field11149 = null;
    }

    private ByteBuffer operation3779(MemoryStack value1_3, List<RecoveredType208> list2) {
        ByteBuffer buffer3 = value1_3.calloc(Math.min(8192, list2.size() * 4 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType208 value5 = (RecoveredType208) list2.get(index4);
            int index6 = index4 * 4 * 4 * 4;
            buffer3.putFloat(index6, value5.field5295());
            buffer3.putFloat(index6 + 4, value5.field5296());
            buffer3.putFloat(index6 + 8, value5.centerX());
            buffer3.putFloat(index6 + 12, value5.centerY());
            buffer3.putFloat(index6 + 16, value5.radiusX());
            buffer3.putFloat(index6 + 20, value5.radiusY());
            buffer3.putFloat(index6 + 24, value5.falloff());
            buffer3.putFloat(index6 + 28, Math.max(value5.feather(), field11154));
            buffer3.putFloat(index6 + 32, value5.clipTL());
            buffer3.putFloat(index6 + 36, value5.clipTR());
            buffer3.putFloat(index6 + 40, value5.clipBR());
            buffer3.putFloat(index6 + 44, value5.clipBL());
            operation3783(buffer3, index6 + 48, value5.color());
        }
        buffer3.position(0);
        return buffer3;
    }

    private RecoveredType141() {
    }

    private void operation3780() {
        if (this.field11150 != null) {
            this.field11150.close();
            this.field11150 = null;
        }
    }

    private GpuBuffer operation3781() {
        if (!this.field11151 && this.field11150 != null) {
            return this.field11150;
        } else {
            this.operation3782();
            if (!this.field11151 && this.field11150 != null) {
                return this.field11150;
            } else {
                this.operation3780();
                this.operation3782();
                return this.field11150;
            }
        }
    }

    public void operation3782() {
        if (!this.field11148.isEmpty() && this.field11151) {
            GpuBuffer buffer1 = this.operation3784();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation3779(value2_2, this.field11148);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field11151 = false;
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
                    this.field11151 = true;
                }
            }
        }
    }

    private static void operation3783(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field11155);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field11156);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field11157);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field11158);
    }

    private GpuBuffer operation3784() {
        if (this.field11150 != null && !this.field11150.isClosed() && this.field11150.size() >= field11152) {
            return this.field11150;
        } else {
            this.operation3780();
            try {
                this.field11150 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BLOB_PARAMS, 136, field11153);
                return this.field11150;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation3785() {
        this.field11148.clear();
        this.field11151 = false;
    }

    public boolean operation3786(RenderPipeline value1_4) {
        return value1_4 == field11147;
    }

    public void operation3787(RecoveredType208 value1_5) {
        this.operation3791(this.field11149, value1_5);
    }

    private static Identifier operation3788(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public static RecoveredType141 operation3789() {
        RecoveredType141 value0_2 = field11146;
        if (value0_2 == null) {
            synchronized (RecoveredType141.class) {
                value0_2 = field11146;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType141();
                    field11146 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private void operation3791(DrawContext drawContext1_2, RecoveredType208 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType148(value3, value2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }
}
