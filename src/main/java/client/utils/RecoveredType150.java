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

public final class RecoveredType150 implements AutoCloseable {

    private static final int field11324 = 128;

    private static final int field11325 = 5;

    private static final int field11326 = 4;

    private static final int field11327 = 10240;

    private static volatile RecoveredType150 field11328;

    public static final RenderPipeline field11329 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3859(RecoveredType150.field11342)).withVertexShader(operation3859(RecoveredType150.field11343)).withFragmentShader(operation3859(RecoveredType150.field11344)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType150.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType150.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType150.TEXT_SOFTGLOWPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType212> field11330 = new ArrayList<>(64);

    private DrawContext field11331;

    private GpuBuffer field11332;

    private boolean field11333 = true;

    private static final String TEXT_SOFTGLOWPARAMS = "SoftGlowParams";

    private static final long field11334 = 10240L;

    private static final long field11335 = 10240L;

    private static final float field11336 = 1.0E-4F;

    private static final float field11337 = 255.0F;

    private static final float field11338 = 255.0F;

    private static final float field11339 = 255.0F;

    private static final float field11340 = 255.0F;

    private static final float field11341 = 0.25F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_SOFT_GLOW_PARAMS = "deluxe_soft_glow_params";

    private static final String field11342 = "pipeline/soft_glow";

    private static final String field11343 = "core/soft_glow";

    private static final String field11344 = "core/soft_glow";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_SOFTGLOWPARAMS_2 = "SoftGlowParams";

    public static RecoveredType150 operation3846() {
        RecoveredType150 value0 = field11328;
        if (value0 == null) {
            synchronized (RecoveredType150.class) {
                value0 = field11328;
                if (value0 == null) {
                    value0 = new RecoveredType150();
                    field11328 = value0;
                }
            }
        }
        return value0;
    }

    private GpuBuffer operation3847() {
        if (!this.field11333 && this.field11332 != null) {
            return this.field11332;
        } else {
            this.operation3856();
            if (!this.field11333 && this.field11332 != null) {
                return this.field11332;
            } else {
                this.operation3852();
                this.operation3856();
                return this.field11332;
            }
        }
    }

    private void operation3848(DrawContext drawContext1, RecoveredType212 value2) {
        if (drawContext1 != null && value2 != null && value2.visible()) {
            try {
                Matrix3x2f value3 = RecoveredType70.operation3204(drawContext1);
                ((DrawContextAccessor) drawContext1).getGuiRenderState().addSimpleElement(new RecoveredType10(value3, value2, RecoveredType324.operation2920()));
            } catch (RuntimeException exception4) {
            }
        }
    }

    int operation3849(RecoveredType212 value1) {
        int intValue2 = this.field11330.size();
        if (intValue2 >= 128) {
            return -1;
        } else {
            this.field11330.add(value1);
            this.field11333 = true;
            return intValue2;
        }
    }

    public void operation3850() {
        this.field11330.clear();
        this.field11333 = false;
    }

    private RecoveredType150() {
    }

    @Override
    public void close() {
        this.field11330.clear();
        this.field11331 = null;
        this.operation3852();
    }

    public void operation3851(RenderPass value1_2) {
        if (value1_2 != null && !this.field11330.isEmpty()) {
            GpuBuffer buffer2 = this.operation3847();
            if (buffer2 != null) {
                value1_2.setUniform(TEXT_SOFTGLOWPARAMS, buffer2);
            }
        }
    }

    private void operation3852() {
        if (this.field11332 != null) {
            this.field11332.close();
            this.field11332 = null;
        }
    }

    public boolean operation3853(RenderPipeline value1_3) {
        return value1_3 == field11329;
    }

    private ByteBuffer operation3855(MemoryStack value1_4, List<RecoveredType212> list2) {
        ByteBuffer buffer3 = value1_4.calloc(Math.min(10240, list2.size() * 5 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType212 value5 = (RecoveredType212) list2.get(index4);
            int index6 = index4 * 5 * 4 * 4;
            float floatValue7 = Math.max(value5.width() / 2.0F, 0.0F);
            float floatValue8 = Math.max(value5.height() / 2.0F, 0.0F);
            float floatValue9 = Math.min(floatValue7, floatValue8);
            buffer3.putFloat(index6, floatValue7);
            buffer3.putFloat(index6 + 4, floatValue8);
            buffer3.putFloat(index6 + 8, value5.pad());
            buffer3.putFloat(index6 + 12, Math.max(value5.softness(), field11336));
            buffer3.putFloat(index6 + 16, operation3863(value5.radiusTopLeft(), 0.0F, floatValue9));
            buffer3.putFloat(index6 + 20, operation3863(value5.radiusTopRight(), 0.0F, floatValue9));
            buffer3.putFloat(index6 + 24, operation3863(value5.radiusBottomRight(), 0.0F, floatValue9));
            buffer3.putFloat(index6 + 28, operation3863(value5.radiusBottomLeft(), 0.0F, floatValue9));
            int index10 = value5.color();
            float floatValue11 = (index10 >>> 24 & 0xFF) / field11337 * Math.max(value5.intensity(), 0.0F);
            buffer3.putFloat(index6 + 32, (index10 >>> 16 & 0xFF) / field11338);
            buffer3.putFloat(index6 + 36, (index10 >>> 8 & 0xFF) / field11339);
            buffer3.putFloat(index6 + 40, (index10 & 0xFF) / field11340);
            buffer3.putFloat(index6 + 44, floatValue11);
            buffer3.putFloat(index6 + 48, value5.dirX());
            buffer3.putFloat(index6 + 52, value5.dirY());
            buffer3.putFloat(index6 + 56, operation3863(value5.dirStrength(), 0.0F, 1.0F));
            buffer3.putFloat(index6 + 60, value5.mode());
            buffer3.putFloat(index6 + 64, Math.max(value5.falloff(), field11341));
            buffer3.putFloat(index6 + 68, 0.0F);
            buffer3.putFloat(index6 + 72, 0.0F);
            buffer3.putFloat(index6 + 76, 0.0F);
        }
        buffer3.position(0);
        return buffer3;
    }

    public void operation3856() {
        if (!this.field11330.isEmpty() && this.field11333) {
            GpuBuffer buffer1 = this.operation3858();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_3 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation3855(value2_3, this.field11330);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field11333 = false;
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
                    this.field11333 = true;
                }
            }
        }
    }

    public void setField11331(DrawContext drawContext1_2) {
        this.field11331 = drawContext1_2;
    }

    private GpuBuffer operation3858() {
        if (this.field11332 != null && !this.field11332.isClosed() && this.field11332.size() >= field11334) {
            return this.field11332;
        } else {
            this.operation3852();
            try {
                this.field11332 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SOFT_GLOW_PARAMS, 136, field11335);
                return this.field11332;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static Identifier operation3859(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation3860() {
        this.field11331 = null;
    }

    public void operation3861(DrawContext drawContext1_3, RecoveredType212 value2_2) {
        this.setField11331(drawContext1_3);
        this.operation3862(value2_2);
        this.operation3860();
    }

    public void operation3862(RecoveredType212 value1_5) {
        this.operation3848(this.field11331, value1_5);
    }

    private static float operation3863(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    public static void operation3864() {
        RecoveredType150 value0_2 = field11328;
        if (value0_2 != null) {
            value0_2.close();
            field11328 = null;
        }
    }
}
