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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType320 implements AutoCloseable {

    private static final int field8038 = 4;

    private static final int field8039 = 64;

    private static final int field8040 = 30;

    private static final int field8041 = 4096;

    private static volatile RecoveredType320 field8042;

    private static final VertexFormat field8043 = VertexFormat.builder().add(RecoveredType320.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType320.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType320.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType320.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field8044 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2828(RecoveredType320.field8054)).withVertexShader(operation2828(RecoveredType320.field8055)).withFragmentShader(operation2828(RecoveredType320.field8056)).withVertexFormat(field8043, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType320.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType320.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType320.TEXT_WARPTEXTPARAMS_2, UniformType.UNIFORM_BUFFER).withSampler(RecoveredType320.TEXT_SAMPLER0).build();

    private final List<RecoveredType6> field8045 = new ArrayList<>(2);

    private DrawContext field8046;

    private GpuBuffer field8047;

    private boolean field8048;

    private static final String TEXT_WARPTEXTPARAMS = "WarpTextParams";

    private static final String field8049 = "[WarpTextRenderer] submit failed";

    private static final long field8050 = 1000000000000L;

    private static final float field8051 = 1.0E9F;

    private static final long field8052 = 4096L;

    private static final long field8053 = 4096L;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_WARP_TEXT_PARAMS = "deluxe_warp_text_params";

    private static final String TEXT_DELUXE_WARP_TEXT_PARAMS_2 = "deluxe_warp_text_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field8054 = "pipeline/warp_text";

    private static final String field8055 = "core/warp_text";

    private static final String field8056 = "core/warp_text";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_WARPTEXTPARAMS_2 = "WarpTextParams";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    public void operation2819() {
        if (!this.field8045.isEmpty() && this.field8048) {
            GpuBuffer buffer1 = this.operation2831();
            if (buffer1 != null) {
                try {
                    MemoryStack value2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation2824(value2);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field8048 = false;
                    } catch (Throwable exception6) {
                        if (value2 != null) {
                            try {
                                value2.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2 != null) {
                        value2.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field8048 = true;
                }
            }
        }
    }

    private TextureSetup operation2820(Identifier value1) {
        if (MinecraftClient.getInstance() != null && MinecraftClient.getInstance().getTextureManager() != null) {
            AbstractTexture value2_2 = MinecraftClient.getInstance().getTextureManager().getTexture(value1);
            return value2_2 != null && value2_2.getGlTextureView() != null ? TextureSetup.of(value2_2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR)) : null;
        } else {
            return null;
        }
    }

    int operation2821(RecoveredType6 value1_2) {
        if (this.field8045.size() >= 4) {
            return -1;
        } else {
            this.field8045.add(value1_2);
            this.field8048 = true;
            return this.field8045.size() - 1;
        }
    }

    public void operation2822() {
        this.field8046 = null;
    }

    public void operation2823(RecoveredType6 value1_3) {
        if (this.field8046 != null && value1_3 != null && value1_3.glyphQuads().length != 0) {
            try {
                TextureSetup set2 = this.operation2820(value1_3.atlasTexture());
                if (set2 == null) {
                    return;
                }
                GuiRenderState value3 = ((DrawContextAccessor) this.field8046).getGuiRenderState();
                value3.addSimpleElement(new RecoveredType301(RecoveredType70.operation3204(this.field8046), set2, RecoveredType324.operation2920(), value1_3));
            } catch (RuntimeException exception4) {
                DeluxeClient.logger().warn(field8049, exception4);
            }
        }
    }

    private ByteBuffer operation2824(MemoryStack value1_4) {
        ByteBuffer buffer2 = value1_4.calloc(4096);
        float floatValue3 = (float) (System.nanoTime() % field8050) / field8051;
        for (int index4 = 0; index4 < this.field8045.size(); index4++) {
            int index5 = index4 * 64 * 4 * 4;
            int index6 = Math.min(30, this.field8045.get(index4).glyphQuads().length / 8);
            buffer2.putFloat(index5, index6);
            buffer2.putFloat(index5 + 4, this.field8045.get(index4).pxRange());
            buffer2.putFloat(index5 + 8, this.field8045.get(index4).influenceRadiusPx());
            buffer2.putFloat(index5 + 12, this.field8045.get(index4).cellPx());
            buffer2.putFloat(index5 + 16, this.field8045.get(index4).mouseLocalX());
            buffer2.putFloat(index5 + 20, this.field8045.get(index4).mouseLocalY());
            buffer2.putFloat(index5 + 24, this.field8045.get(index4).width());
            buffer2.putFloat(index5 + 28, this.field8045.get(index4).height());
            buffer2.putFloat(index5 + 32, floatValue3);
            for (int index7 = 0; index7 < index6; index7++) {
                int index8 = index5 + (3 + index7 * 2) * 4 * 4;
                for (int index9 = 0; index9 < 8; index9++) {
                    buffer2.putFloat(index8 + index9 * 4, this.field8045.get(index4).glyphQuads()[index7 * 8 + index9]);
                }
            }
        }
        buffer2.position(0);
        return buffer2;
    }

    public boolean operation2825(RenderPipeline value1_5) {
        return value1_5 == field8044;
    }

    private GpuBuffer operation2827() {
        if (!this.field8048 && this.field8047 != null) {
            return this.field8047;
        } else {
            this.operation2819();
            if (!this.field8048 && this.field8047 != null) {
                return this.field8047;
            } else {
                this.operation2832();
                MemoryStack value1_7 = MemoryStack.stackPush();
                GpuBuffer buffer2_2;
                try {
                    this.field8047 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WARP_TEXT_PARAMS_2, 128, this.operation2824(value1_7));
                    this.field8048 = false;
                    buffer2_2 = this.field8047;
                } catch (Throwable exception5_2) {
                    if (value1_7 != null) {
                        try {
                            value1_7.close();
                        } catch (Throwable exception4_2) {
                            exception5_2.addSuppressed(exception4_2);
                        }
                    }
                    throw exception5_2;
                }
                if (value1_7 != null) {
                    value1_7.close();
                }
                return buffer2_2;
            }
        }
    }

    private static Identifier operation2828(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void setField8046(DrawContext drawContext1) {
        this.field8046 = drawContext1;
    }

    @Override
    public void close() {
        this.field8045.clear();
        this.operation2832();
        this.field8046 = null;
    }

    public void operation2830() {
        this.field8045.clear();
        this.field8048 = false;
    }

    private GpuBuffer operation2831() {
        if (this.field8047 != null && !this.field8047.isClosed() && this.field8047.size() >= field8052) {
            return this.field8047;
        } else {
            this.operation2832();
            try {
                this.field8047 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WARP_TEXT_PARAMS, 136, field8053);
                return this.field8047;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private void operation2832() {
        if (this.field8047 != null) {
            this.field8047.close();
            this.field8047 = null;
        }
    }

    private RecoveredType320() {
    }

    public static void operation2834() {
        RecoveredType320 value0 = field8042;
        if (value0 != null) {
            value0.close();
            field8042 = null;
        }
    }

    public void operation2835(RenderPass value1_6) {
        if (value1_6 != null && !this.field8045.isEmpty()) {
            GpuBuffer buffer2_3 = this.operation2827();
            if (buffer2_3 != null) {
                value1_6.setUniform(TEXT_WARPTEXTPARAMS, buffer2_3);
            }
        }
    }

    public static RecoveredType320 operation2836() {
        RecoveredType320 value0_2 = field8042;
        if (value0_2 == null) {
            synchronized (RecoveredType320.class) {
                value0_2 = field8042;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType320();
                    field8042 = value0_2;
                }
            }
        }
        return value0_2;
    }
}
