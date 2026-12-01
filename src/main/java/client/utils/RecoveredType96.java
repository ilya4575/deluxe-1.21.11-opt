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

public final class RecoveredType96 implements AutoCloseable {

    private static final int field10331 = 256;

    private static final int field10332 = 2;

    private static final int field10333 = 4;

    private static final int field10334 = 8192;

    private static volatile RecoveredType96 field10335;

    public static final RenderPipeline field10336 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3518(RecoveredType96.field10349)).withVertexShader(operation3518(RecoveredType96.field10350)).withFragmentShader(operation3518(RecoveredType96.field10351)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType96.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType96.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType96.TEXT_BRACKETPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType31> field10337 = new ArrayList<>(32);

    private DrawContext field10338;

    private GpuBuffer field10339;

    private boolean field10340 = true;

    private static final String TEXT_BRACKETPARAMSARRAY = "BracketParamsArray";

    private static final long field10341 = 8192L;

    private static final long field10342 = 8192L;

    private static final float field10343 = 0.05F;

    private static final float field10344 = 0.05F;

    private static final float field10345 = 255.0F;

    private static final float field10346 = 255.0F;

    private static final float field10347 = 255.0F;

    private static final float field10348 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_BRACKET_PARAMS = "deluxe_bracket_params";

    private static final String field10349 = "pipeline/corner_bracket";

    private static final String field10350 = "core/corner_bracket";

    private static final String field10351 = "core/corner_bracket";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_BRACKETPARAMSARRAY_2 = "BracketParamsArray";

    private static void operation3512(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field10345);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field10346);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field10347);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field10348);
    }

    public void operation3513(RecoveredType31 value1) {
        this.operation3525(this.field10338, value1);
    }

    private RecoveredType96() {
    }

    private RecoveredType31 operation3514(RecoveredType31 value1_2) {
        float floatValue2_2 = Math.max(value1_2.size(), 0.0F);
        float floatValue3 = operation3517(value1_2.radius(), 0.0F, floatValue2_2);
        float floatValue4 = operation3517(value1_2.stroke(), 0.0F, floatValue3 * 2.0F);
        return new RecoveredType31(value1_2.field1482(), value1_2.field1483(), floatValue2_2, floatValue3, floatValue4, Math.max(value1_2.smoothness(), field10344), value1_2.quadrant() & 3, value1_2.color());
    }

    private void operation3515() {
        if (this.field10339 != null) {
            this.field10339.close();
            this.field10339 = null;
        }
    }

    public static RecoveredType96 operation3516() {
        RecoveredType96 value0 = field10335;
        if (value0 == null) {
            synchronized (RecoveredType96.class) {
                value0 = field10335;
                if (value0 == null) {
                    value0 = new RecoveredType96();
                    field10335 = value0;
                }
            }
        }
        return value0;
    }

    private static float operation3517(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    private static Identifier operation3518(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation3519() {
        if (!this.field10337.isEmpty() && this.field10340) {
            GpuBuffer buffer1 = this.operation3526();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_3 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation3530(value2_3, this.field10337);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field10340 = false;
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
                    this.field10340 = true;
                }
            }
        }
    }

    public boolean operation3520(RenderPipeline value1_3) {
        return value1_3 == field10336;
    }

    public void operation3521() {
        this.field10337.clear();
        this.field10340 = false;
    }

    public void setField10338(DrawContext drawContext1) {
        this.field10338 = drawContext1;
    }

    int operation3523(RecoveredType31 value1_4) {
        int intValue2_2 = this.field10337.size();
        if (intValue2_2 == 256) {
            return -1;
        } else {
            this.field10337.add(value1_4);
            this.field10340 = true;
            return intValue2_2;
        }
    }

    public void operation3524(RenderPass value1_5) {
        if (value1_5 != null && !this.field10337.isEmpty()) {
            GpuBuffer buffer2 = this.operation3532();
            if (buffer2 != null) {
                value1_5.setUniform(TEXT_BRACKETPARAMSARRAY, buffer2);
            }
        }
    }

    private void operation3525(DrawContext drawContext1_2, RecoveredType31 value2) {
        if (drawContext1_2 != null && value2 != null) {
            try {
                RecoveredType31 value3 = this.operation3514(value2);
                if (!value3.visible()) {
                    return;
                }
                Matrix3x2f value4 = RecoveredType70.operation3204(drawContext1_2);
                ((DrawContextAccessor) drawContext1_2).getGuiRenderState().addSimpleElement(new RecoveredType58(value4, value3, RecoveredType324.operation2920()));
            } catch (RuntimeException exception5_2) {
            }
        }
    }

    private GpuBuffer operation3526() {
        if (this.field10339 != null && !this.field10339.isClosed() && this.field10339.size() >= field10341) {
            return this.field10339;
        } else {
            this.operation3515();
            try {
                this.field10339 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BRACKET_PARAMS, 136, field10342);
                return this.field10339;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public void operation3527(DrawContext drawContext1_3, RecoveredType31 value2_2) {
        this.setField10338(drawContext1_3);
        this.operation3513(value2_2);
        this.operation3529();
    }

    public static void operation3528() {
        RecoveredType96 value0_2 = field10335;
        if (value0_2 != null) {
            value0_2.close();
            field10335 = null;
        }
    }

    public void operation3529() {
        this.field10338 = null;
    }

    private ByteBuffer operation3530(MemoryStack value1_6, List<RecoveredType31> list2) {
        ByteBuffer buffer3_2 = value1_6.calloc(Math.min(8192, list2.size() * 2 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType31 value5 = (RecoveredType31) list2.get(index4);
            int index6 = index4 * 2 * 4 * 4;
            buffer3_2.putFloat(index6, value5.size());
            buffer3_2.putFloat(index6 + 4, value5.radius());
            buffer3_2.putFloat(index6 + 8, value5.stroke());
            buffer3_2.putFloat(index6 + 12, Math.max(value5.smoothness(), field10343));
            operation3512(buffer3_2, index6 + 16, value5.color());
        }
        buffer3_2.position(0);
        return buffer3_2;
    }

    @Override
    public void close() {
        this.field10337.clear();
        this.field10338 = null;
        this.operation3515();
    }

    private GpuBuffer operation3532() {
        if (!this.field10340 && this.field10339 != null) {
            return this.field10339;
        } else {
            this.operation3519();
            if (!this.field10340 && this.field10339 != null) {
                return this.field10339;
            } else {
                this.operation3515();
                this.operation3519();
                return this.field10339;
            }
        }
    }
}
