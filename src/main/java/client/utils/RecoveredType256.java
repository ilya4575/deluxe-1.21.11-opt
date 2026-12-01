package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType256 implements AutoCloseable {

    private static final int field7169 = 512;

    private static final int field7170 = 4;

    private static final int field7171 = 3;

    private static final int field7172 = 4;

    private static final int field7173 = 24576;

    private static final int field7174 = 64;

    private static final float field7175 = 0.5F;

    private static final float field7176 = 0.25F;

    private static volatile RecoveredType256 field7177;

    private static float field7178 = RecoveredType256.field7274;

    private static float field7179 = RecoveredType256.field7275;

    private static float field7180 = RecoveredType256.field7276;

    private static float field7181;

    public static final RenderPipeline field7182 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2536(RecoveredType256.field7277)).withVertexShader(operation2536(RecoveredType256.field7278)).withFragmentShader(operation2536(RecoveredType256.field7279)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType256.TEXT_SAMPLER0_3).withUniform(RecoveredType256.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType256.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType256.TEXT_BLURPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    public static final RenderPipeline field7183 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2536(RecoveredType256.field7280)).withVertexShader(operation2536(RecoveredType256.field7281)).withFragmentShader(operation2536(RecoveredType256.field7282)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType256.TEXT_SAMPLER0_4).withUniform(RecoveredType256.TEXT_KAWASEPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    public static final RenderPipeline field7184 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2536(RecoveredType256.field7283)).withVertexShader(operation2536(RecoveredType256.field7284)).withFragmentShader(operation2536(RecoveredType256.field7285)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType256.TEXT_SAMPLER0_5).withUniform(RecoveredType256.TEXT_KAWASEPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    public static final RenderPipeline field7185 = RenderPipeline.builder(new Snippet[0]).withLocation(operation2536(RecoveredType256.field7286)).withVertexShader(operation2536(RecoveredType256.field7287)).withFragmentShader(operation2536(RecoveredType256.field7288)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType256.TEXT_SAMPLER0_6).withUniform(RecoveredType256.TEXT_KAWASEPARAMS_5, UniformType.UNIFORM_BUFFER).build();

    private static final int field7186 = 64;

    private static final int field7187 = 64;

    private static final int field7188 = 65;

    private static final int field7189 = 66;

    private static final int field7190 = 67;

    private static final float field7191 = 0.25F;

    private static final float field7192 = 72.0F;

    private static final float field7193 = 1.25F;

    private static final float field7194 = 1.0F;

    private static final float field7195 = 0.78F;

    private static final long field7196 = 5000000000L;

    private final List<RecoveredType256.NestedType593> field7197 = new ArrayList<>(32);

    private final List<RecoveredType256.NestedType594> field7198 = new ArrayList<>(32);

    private DrawContext field7199;

    private final RecoveredType256.NestedType592 field7200;

    private final RecoveredType256.NestedType592 field7201;

    private final SimpleFramebuffer[] field7202;

    private final SimpleFramebuffer[] field7203;

    private SimpleFramebuffer field7204;

    private long field7205;

    private long field7206;

    private boolean field7207;

    private boolean field7208;

    private boolean field7209;

    private long field7210;

    private long field7211;

    private long field7212;

    private long field7213;

    private SimpleFramebuffer field7214;

    private boolean field7215;

    private float field7216;

    private SimpleFramebuffer field7217;

    private boolean field7218;

    private float field7219;

    private int field7220;

    private SimpleFramebuffer field7221;

    private SimpleFramebuffer field7222;

    private SimpleFramebuffer field7223;

    private static final float field7224 = 0.5F;

    private GpuBuffer field7225;

    private GpuBuffer field7226;

    private GpuBuffer field7227;

    private boolean field7228;

    private boolean field7229;

    private boolean field7230;

    private boolean field7231;

    private int field7232;

    private static final String TEXT_DELUXE_BLUR_RESULT = "deluxe_blur_result";

    private static final String TEXT_DELUXE_BLUR_SCRATCH = "deluxe_blur_scratch";

    private static final float field7233 = 0.004F;

    private static final String TEXT_DELUXE_BLUR_STRATUM = "deluxe_blur_stratum";

    private static final float field7234 = 5.0F;

    private static final float field7235 = 72.0F;

    private static final float field7236 = 0.25F;

    private static final float field7237 = 0.25F;

    private static final String TEXT_DELUXE_BLUR_STRATUM_HEAVY = "deluxe_blur_stratum_heavy";

    private static final float field7238 = -1.0F;

    private static final float field7239 = -1.0F;

    private static final String TEXT_DELUXE_BLUR_GLOBAL = "deluxe_blur_global";

    private static final String TEXT_DELUXE_BLUR_GLOBAL2 = "deluxe_blur_global2";

    private static final int field7240 = Integer.MAX_VALUE;

    private static final float field7241 = 72.0F;

    private static final String TEXT_BLURPARAMSARRAY = "BlurParamsArray";

    private static final long field7242 = 24576L;

    private static final long field7243 = 24576L;

    private static final long field7244 = 24576L;

    private static final long field7245 = 24576L;

    private static final long field7246 = 5000000000L;

    private static final long field7247 = 5000000000L;

    private static final long field7248 = 5000000000L;

    private static final long field7249 = 5000000000L;

    private static final long field7250 = 5000000000L;

    private static final long field7251 = 5000000000L;

    private static final float field7252 = 16.0F;

    private static final float field7253 = 0.5F;

    private static final float field7254 = 1080.0F;

    private static final float field7255 = 0.6F;

    private static final float field7256 = 12.0F;

    private static final float field7257 = 3.0F;

    private static final float field7258 = 1.25F;

    private static final float field7259 = 0.78F;

    private static final float field7260 = 40.0F;

    private static final float field7261 = 0.25F;

    private static final float field7262 = 0.5F;

    private static final float field7263 = 0.97F;

    private static final long field7264 = 64L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS = "KawaseParams";

    private static final float field7265 = 0.97F;

    private static final long field7266 = 64L;

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_2 = "KawaseParams";

    private static final long field7267 = 64L;

    private static final long field7268 = 64L;

    private static final float field7269 = -1.0F;

    private static final float field7270 = -1.0F;

    private static final float field7271 = -1.0F;

    private static final float field7272 = -1.0F;

    private static final float field7273 = 0.5F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_BLUR_FULLSCREEN_QUAD = "deluxe_blur_fullscreen_quad";

    private static final String TEXT_DELUXE_KAWASE_PARAMS = "deluxe_kawase_params";

    private static final String TEXT_DELUXE_KAWASE_BLUR = "deluxe_kawase_blur";

    private static final String TEXT_DELUXE_GAUSSIAN_BLUR = "deluxe_gaussian_blur";

    private static final String TEXT_DELUXE_BLUR_PARAMS = "deluxe_blur_params";

    private static final String TEXT_DELUXE_BLUR_PARAMS_2 = "deluxe_blur_params";

    private static final String TEXT_DELUXE_BLUR_PARAMS_3 = "deluxe_blur_params";

    private static final float field7274 = 0.55F;

    private static final float field7275 = 0.65F;

    private static final float field7276 = 0.78F;

    private static final String field7277 = "pipeline/batched_blur";

    private static final String field7278 = "ui/batched_blur/batched_blur";

    private static final String field7279 = "ui/batched_blur/batched_blur";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_BLURPARAMSARRAY_2 = "BlurParamsArray";

    private static final String field7280 = "pipeline/kawase_down";

    private static final String field7281 = "ui/kawase/down";

    private static final String field7282 = "ui/kawase/down";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_3 = "KawaseParams";

    private static final String field7283 = "pipeline/kawase_up";

    private static final String field7284 = "ui/kawase/down";

    private static final String field7285 = "ui/kawase/up";

    private static final String TEXT_SAMPLER0_5 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_4 = "KawaseParams";

    private static final String field7286 = "pipeline/gaussian_blur";

    private static final String field7287 = "ui/kawase/down";

    private static final String field7288 = "ui/kawase/gaussian";

    private static final String TEXT_SAMPLER0_6 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_5 = "KawaseParams";

    private GpuBuffer operation2532() {
        if (this.field7227 == null || this.field7227.isClosed() || this.field7227.size() < field7267) {
            this.operation2549();
            this.field7227 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_KAWASE_PARAMS, 136, field7268);
        }
        return this.field7227;
    }

    public static void operation2534() {
        RecoveredType256 value0 = field7177;
        if (value0 != null) {
            value0.close();
            field7177 = null;
        }
    }

    private BuiltBuffer operation2535(BufferAllocator buffer1) {
        BufferBuilder buffer2 = new BufferBuilder(buffer1, DrawMode.QUADS, VertexFormats.POSITION);
        buffer2.vertex(field7269, field7270, 0.0F);
        buffer2.vertex(field7271, 1.0F, 0.0F);
        buffer2.vertex(1.0F, 1.0F, 0.0F);
        buffer2.vertex(1.0F, field7272, 0.0F);
        return buffer2.end();
    }

    private static Identifier operation2536(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private static int operation2538(int intValue0, int intValue1) {
        return Math.floorDiv(intValue0, intValue1) * intValue1;
    }

    public void setField7199(DrawContext drawContext1) {
        this.field7199 = drawContext1;
    }

    private static int operation2540(int intValue0_2, int intValue1_2) {
        return -Math.floorDiv(-intValue0_2, intValue1_2) * intValue1_2;
    }

    private RecoveredType256.NestedType591 operation2541(RecoveredType256.NestedType593 value1, MinecraftClient client2, Framebuffer value3) {
        Window value4_4 = client2.getWindow();
        int intValue5 = Math.max(value4_4.getScaledWidth(), 1);
        int intValue6_2 = Math.max(value4_4.getScaledHeight(), 1);
        float floatValue7_4 = (float) value3.textureWidth / intValue5;
        float floatValue8_4 = (float) value3.textureHeight / intValue6_2;
        RecoveredType210 value9 = value1.getField7297();
        float floatValue10_3 = RecoveredType70.operation3209(Math.max(field7252, value9.blurRadius() * 2.0F));
        ScreenRect value11_3 = new ScreenRect(Math.round(value9.field13520()), Math.round(value9.field13521()), Math.round(value9.width()), Math.round(value9.height())).transformEachVertex(value1.getField7298());
        if (value1.getField7299() != null) {
            value11_3 = value1.getField7299().intersection(value11_3);
            if (value11_3 == null) {
                return null;
            }
        }
        float floatValue12 = operation2574(value11_3.getLeft() - floatValue10_3, 0.0F, intValue5);
        float floatValue13_2 = operation2574(value11_3.getTop() - floatValue10_3, 0.0F, intValue6_2);
        float floatValue14 = operation2574(value11_3.getRight() + floatValue10_3, floatValue12 + 1.0F, intValue5);
        float floatValue15 = operation2574(value11_3.getBottom() + floatValue10_3, floatValue13_2 + 1.0F, intValue6_2);
        byte byteValue16 = 64;
        int intValue17 = operation2570(operation2538((int) Math.floor(floatValue12 * floatValue7_4), byteValue16), 0, value3.textureWidth - 1);
        int intValue18 = operation2570(operation2540((int) Math.ceil(floatValue14 * floatValue7_4), byteValue16), intValue17 + 1, value3.textureWidth);
        int intValue19 = operation2570(operation2538((int) Math.floor((intValue6_2 - floatValue15) * floatValue8_4), byteValue16), 0, value3.textureHeight - 1);
        int intValue20 = operation2570(operation2540((int) Math.ceil((intValue6_2 - floatValue13_2) * floatValue8_4), byteValue16), intValue19 + 1, value3.textureHeight);
        int intValue21 = Math.max(intValue18 - intValue17, 1);
        int intValue22 = Math.max(intValue20 - intValue19, 1);
        return new RecoveredType256.NestedType591(intValue17, intValue19, intValue21, intValue22);
    }

    private void operation2542(GpuTextureView value1_2, GpuTextureView value2, float floatValue3, float floatValue4, float floatValue5, int intValue6, float floatValue7, float floatValue8, float floatValue9, GpuSampler value10) {
        if (value1_2 != null && value2 != null) {
            GpuBuffer buffer11 = this.operation2561();
            if (buffer11 != null) {
                CommandEncoder value12 = RenderSystem.getDevice().createCommandEncoder();
                ShapeIndexBuffer buffer13 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                GpuBuffer buffer14 = buffer13.getIndexBuffer(6);
                MemoryStack value15 = MemoryStack.stackPush();
                label86: {
                    try {
                        ByteBuffer buffer16 = value15.calloc(64);
                        buffer16.putFloat(0, 0.0F);
                        buffer16.putFloat(4, 0.0F);
                        buffer16.putFloat(8, 1.0F);
                        buffer16.putFloat(12, 1.0F);
                        buffer16.putFloat(16, floatValue3);
                        buffer16.putFloat(20, floatValue4);
                        buffer16.putFloat(24, floatValue5);
                        buffer16.putFloat(28, intValue6);
                        float floatValue17 = field7181 * field7263;
                        buffer16.putFloat(32, this.field7230 ? floatValue17 : field7178);
                        buffer16.putFloat(36, this.field7230 ? floatValue17 : field7179);
                        buffer16.putFloat(40, this.field7230 ? floatValue17 : field7180);
                        buffer16.putFloat(44, 1.0F);
                        buffer16.putFloat(48, floatValue7);
                        buffer16.putFloat(52, floatValue8);
                        buffer16.putFloat(56, floatValue9);
                        buffer16.putFloat(60, field7181);
                        buffer16.position(0);
                        GpuBuffer buffer18 = this.operation2532();
                        if (buffer18 == null) {
                            break label86;
                        }
                        value12.writeToBuffer(buffer18.slice(0L, field7264), buffer16);
                        RenderPass value19 = value12.createRenderPass(() -> TEXT_DELUXE_GAUSSIAN_BLUR, value2, OptionalInt.of(0), null, OptionalDouble.empty());
                        try {
                            value19.setPipeline(field7185);
                            value19.bindTexture(TEXT_SAMPLER0, value1_2, value10);
                            value19.setUniform(TEXT_KAWASEPARAMS, buffer18);
                            value19.setVertexBuffer(0, buffer11);
                            value19.setIndexBuffer(buffer14, buffer13.getIndexType());
                            value19.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception24) {
                            if (value19 != null) {
                                try {
                                    value19.close();
                                } catch (Throwable exception23) {
                                    exception24.addSuppressed(exception23);
                                }
                            }
                            throw exception24;
                        }
                        if (value19 != null) {
                            value19.close();
                        }
                    } catch (Throwable exception25) {
                        if (value15 != null) {
                            try {
                                value15.close();
                            } catch (Throwable exception22) {
                                exception25.addSuppressed(exception22);
                            }
                        }
                        throw exception25;
                    }
                    if (value15 != null) {
                        value15.close();
                    }
                    return;
                }
                if (value15 != null) {
                    value15.close();
                }
            }
        }
    }

    public static void operation2543(float floatValue0) {
        field7181 = Math.max(0.0F, Math.min(1.0F, floatValue0));
    }

    private void operation2544(RenderPipeline value1_3, GpuTextureView value2_2, int intValue3, int intValue4, GpuTextureView value5, float floatValue6, float floatValue7_2, float floatValue8_2, float floatValue9_2, float floatValue10, GpuSampler value11, boolean flag12, float floatValue13) {
        if (value2_2 != null && value5 != null) {
            GpuBuffer buffer14_2 = this.operation2561();
            if (buffer14_2 != null) {
                CommandEncoder value15_2 = RenderSystem.getDevice().createCommandEncoder();
                ShapeIndexBuffer buffer16_2 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                GpuBuffer buffer17 = buffer16_2.getIndexBuffer(6);
                MemoryStack value18 = MemoryStack.stackPush();
                label91: {
                    try {
                        ByteBuffer buffer19 = value18.calloc(64);
                        buffer19.putFloat(0, floatValue7_2);
                        buffer19.putFloat(4, floatValue8_2);
                        buffer19.putFloat(8, floatValue9_2);
                        buffer19.putFloat(12, floatValue10);
                        buffer19.putFloat(16, floatValue6 / Math.max(intValue3, 1));
                        buffer19.putFloat(20, floatValue6 / Math.max(intValue4, 1));
                        float floatValue20 = field7181 * field7265;
                        buffer19.putFloat(32, this.field7230 ? floatValue20 : field7178);
                        buffer19.putFloat(36, this.field7230 ? floatValue20 : field7179);
                        buffer19.putFloat(40, this.field7230 ? floatValue20 : field7180);
                        buffer19.putFloat(44, floatValue13);
                        buffer19.position(0);
                        GpuBuffer buffer21 = this.operation2532();
                        if (buffer21 == null) {
                            break label91;
                        }
                        value15_2.writeToBuffer(buffer21.slice(0L, field7266), buffer19);
                        RenderPass value22 = value15_2.createRenderPass(() -> TEXT_DELUXE_KAWASE_BLUR, value5, flag12 ? OptionalInt.of(0) : OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value22.setPipeline(value1_3);
                            value22.bindTexture(TEXT_SAMPLER0_2, value2_2, value11);
                            value22.setUniform(TEXT_KAWASEPARAMS_2, buffer21);
                            value22.setVertexBuffer(0, buffer14_2);
                            value22.setIndexBuffer(buffer17, buffer16_2.getIndexType());
                            value22.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception27) {
                            if (value22 != null) {
                                try {
                                    value22.close();
                                } catch (Throwable exception26) {
                                    exception27.addSuppressed(exception26);
                                }
                            }
                            throw exception27;
                        }
                        if (value22 != null) {
                            value22.close();
                        }
                    } catch (Throwable exception28) {
                        if (value18 != null) {
                            try {
                                value18.close();
                            } catch (Throwable exception25_2) {
                                exception28.addSuppressed(exception25_2);
                            }
                        }
                        throw exception28;
                    }
                    if (value18 != null) {
                        value18.close();
                    }
                    return;
                }
                if (value18 != null) {
                    value18.close();
                }
            }
        }
    }

    private int operation2546(float floatValue1) {
        return 2;
    }

    public void operation2547(DrawContext drawContext1_2, RecoveredType210 value2_3) {
        this.setField7199(drawContext1_2);
        this.operation2580(value2_3);
        this.operation2562();
    }

    public void operation2548() {
        MinecraftClient client1 = MinecraftClient.getInstance();
        Framebuffer value2_11 = client1 == null ? null : client1.getFramebuffer();
        if (value2_11 != null && value2_11.getColorAttachmentView() != null && this.field7229 && this.field7222 != null && this.field7222.getColorAttachmentView() != null) {
            if (this.field7209) {
                this.field7209 = false;
                this.operation2586(66, value2_11, this.field7222, new RecoveredType256.NestedType591(0, 0, value2_11.textureWidth, value2_11.textureHeight), field7235);
            }
        }
    }

    private void operation2549() {
        if (this.field7227 != null) {
            this.field7227.close();
            this.field7227 = null;
        }
    }

    public void operation2550() {
        if (!this.field7198.isEmpty() && this.field7231) {
            GpuBuffer buffer1_2 = this.operation2568();
            if (buffer1_2 != null) {
                try {
                    MemoryStack value2_12 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation2585(value2_12, this.field7198);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1_2.slice(0L, buffer3.remaining()), buffer3);
                        this.field7231 = false;
                    } catch (Throwable exception6) {
                        if (value2_12 != null) {
                            try {
                                value2_12.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_12 != null) {
                        value2_12.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field7231 = true;
                }
            }
        }
    }

    private void operation2551(long longValue1) {
        this.field7200.operation2589(longValue1, field7246);
        this.field7201.operation2589(longValue1, field7247);
        if (this.field7214 != null && longValue1 - this.field7210 > field7248) {
            this.field7214.delete();
            this.field7214 = null;
        }
        if (this.field7217 != null && longValue1 - this.field7211 > field7249) {
            this.field7217.delete();
            this.field7217 = null;
        }
        if (this.field7221 != null && longValue1 - this.field7212 > field7250) {
            this.field7221.delete();
            this.field7221 = null;
        }
        if (this.field7222 != null && longValue1 - this.field7213 > field7251) {
            this.field7222.delete();
            this.field7222 = null;
        }
    }

    public static RecoveredType256 operation2552() {
        RecoveredType256 value0_2 = field7177;
        if (value0_2 == null) {
            synchronized (RecoveredType256.class) {
                value0_2 = field7177;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType256();
                    field7177 = value0_2;
                }
            }
        }
        return value0_2;
    }

    public void operation2553(RenderPipeline value1_4, TextureSetup set2, int intValue3_2, int intValue4_2) {
        if (this.field7229 && value1_4 == field7182 && set2 != null && this.field7222 != null) {
            GpuTextureView value5_3 = this.field7222.getColorAttachmentView();
            if (value5_3 != null && set2.texure0() == value5_3) {
                if (intValue3_2 < intValue4_2) {
                    this.field7207 = true;
                } else {
                    this.field7208 = true;
                }
            }
        }
    }

    private void operation2555(DrawContext drawContext1_3, RecoveredType210 value2_4) {
        if (value2_4 != null && value2_4.visible()) {
            if (drawContext1_3 != null) {
                try {
                    RecoveredType210 value3_6 = this.operation2565(value2_4);
                    Matrix3x2f value4_5 = RecoveredType70.operation3204(drawContext1_3);
                    ScreenRect value5_4 = RecoveredType324.operation2920();
                    RecoveredType177 value6 = new RecoveredType177();
                    this.field7197.add(new RecoveredType256.NestedType593(value3_6, value4_5, value5_4, value6, false));
                    ((DrawContextAccessor) drawContext1_3).getGuiRenderState().addSimpleElement(new RecoveredType255(value4_5, value3_6, value5_4, value6));
                } catch (RuntimeException exception7_2) {
                }
            }
        }
    }

    public void operation2557() {
        if (!this.field7197.isEmpty()) {
            MinecraftClient client1_2 = MinecraftClient.getInstance();
            Framebuffer value2_13 = client1_2 == null ? null : client1_2.getFramebuffer();
            if (value2_13 != null && value2_13.getColorAttachment() != null) {
                this.field7232 = this.operation2546(0.0F);
                long longValue3_3 = System.nanoTime();
                long longValue5_2 = ++this.field7205;
                GpuSampler value7 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
                this.field7215 = false;
                this.field7218 = false;
                float floatValue8_5 = field7238;
                float floatValue9_4 = field7239;
                for (RecoveredType256.NestedType593 value11_4 : this.field7197) {
                    if (value11_4.isField7301()) {
                        if (value11_4.getField7305() == 0) {
                            floatValue8_5 = Math.max(floatValue8_5, value11_4.getField7297().blurRadius());
                        } else {
                            floatValue9_4 = Math.max(floatValue9_4, value11_4.getField7297().blurRadius());
                        }
                    }
                }
                if (floatValue8_5 >= 0.0F) {
                    float floatValue19 = this.operation2581(floatValue8_5, value2_13.textureWidth, value2_13.textureHeight);
                    int intValue22_2 = Math.max(Math.round(value2_13.textureWidth * floatValue19), 1);
                    int intValue12 = Math.max(Math.round(value2_13.textureHeight * floatValue19), 1);
                    this.field7214 = this.operation2576(this.field7214, TEXT_DELUXE_BLUR_GLOBAL, intValue22_2, intValue12);
                    this.field7210 = longValue3_3;
                    if (this.field7214 != null && this.field7214.getColorAttachmentView() != null) {
                        this.field7215 = true;
                        this.field7216 = floatValue8_5;
                        TextureSetup set13 = TextureSetup.of(this.field7214.getColorAttachmentView(), value7);
                        for (RecoveredType256.NestedType593 value15_3 : this.field7197) {
                            if (value15_3.isField7301() && value15_3.getField7305() == 0) {
                                RecoveredType177 value16 = value15_3.getField7300();
                                value16.field11937 = 0.0F;
                                value16.field11938 = 0.0F;
                                value16.field11939 = value2_13.textureWidth;
                                value16.field11940 = value2_13.textureHeight;
                                value16.field11941 = set13;
                            }
                        }
                        this.field7228 = true;
                    }
                }
                if (floatValue9_4 >= 0.0F) {
                    float floatValue20_2 = this.operation2581(floatValue9_4, value2_13.textureWidth, value2_13.textureHeight);
                    int intValue23 = Math.max(Math.round(value2_13.textureWidth * floatValue20_2), 1);
                    int intValue27 = Math.max(Math.round(value2_13.textureHeight * floatValue20_2), 1);
                    this.field7217 = this.operation2576(this.field7217, TEXT_DELUXE_BLUR_GLOBAL2, intValue23, intValue27);
                    this.field7211 = longValue3_3;
                    if (this.field7217 != null && this.field7217.getColorAttachmentView() != null) {
                        this.field7218 = true;
                        this.field7219 = floatValue9_4;
                        TextureSetup set31 = TextureSetup.of(this.field7217.getColorAttachmentView(), value7);
                        for (RecoveredType256.NestedType593 value37 : this.field7197) {
                            if (value37.isField7301() && value37.getField7305() == 1) {
                                RecoveredType177 value40 = value37.getField7300();
                                value40.field11937 = 0.0F;
                                value40.field11938 = 0.0F;
                                value40.field11939 = value2_13.textureWidth;
                                value40.field11940 = value2_13.textureHeight;
                                value40.field11941 = set31;
                            }
                        }
                        this.field7228 = true;
                    }
                }
                boolean flag21 = false;
                for (RecoveredType256.NestedType593 value28 : this.field7197) {
                    if (value28.isField7302()) {
                        flag21 = true;
                        break;
                    }
                }
                if (flag21) {
                    SimpleFramebuffer value25 = this.operation2564(value2_13.textureWidth, value2_13.textureHeight);
                    this.field7213 = longValue3_3;
                    if (value25 != null && value25.getColorAttachmentView() != null) {
                        this.field7229 = true;
                        TextureSetup set29 = TextureSetup.of(value25.getColorAttachmentView(), value7);
                        for (RecoveredType256.NestedType593 value35 : this.field7197) {
                            if (value35.isField7302()) {
                                RecoveredType177 value38 = value35.getField7300();
                                value38.field11937 = 0.0F;
                                value38.field11938 = 0.0F;
                                value38.field11939 = value2_13.textureWidth;
                                value38.field11940 = value2_13.textureHeight;
                                value38.field11941 = set29;
                            }
                        }
                        this.field7228 = true;
                    }
                }
                for (int index26 = 0; index26 < this.field7197.size() && index26 < 64; index26++) {
                    RecoveredType256.NestedType593 value30 = this.field7197.get(index26);
                    if (!value30.isField7301() && !value30.isField7302()) {
                        RecoveredType177 value33 = value30.getField7300();
                        RecoveredType256.NestedType591 value36 = this.operation2541(value30, client1_2, value2_13);
                        if (value36 != null) {
                            float floatValue39 = this.operation2581(value30.getField7297().blurRadius(), value36.width(), value36.height());
                            int index41 = Math.max(Math.round(value36.width() * floatValue39), 1);
                            int index17 = Math.max(Math.round(value36.height() * floatValue39), 1);
                            SimpleFramebuffer value18_2 = this.field7200.operation2590(index41, index17, longValue5_2, longValue3_3);
                            if (value18_2 != null && value18_2.getColorAttachmentView() != null) {
                                value30.setField7304(value18_2);
                                value30.setField7303(value36);
                                value33.field11937 = value36.field7292();
                                value33.field11938 = value36.field7293();
                                value33.field11939 = value36.width();
                                value33.field11940 = value36.height();
                                value33.field11941 = TextureSetup.of(value18_2.getColorAttachmentView(), value7);
                                this.field7228 = true;
                            }
                        }
                    }
                }
            } else {
                this.field7197.clear();
            }
        }
    }

    public void operation2558(int intValue1_3, int intValue2) {
        boolean flag3 = intValue2 > intValue1_3 && (RecoveredType68.isField3691() || RecoveredType68.isField3692());
        this.field7209 = !flag3 || this.field7208;
        if (!this.field7228) {
            this.field7197.clear();
        } else {
            MinecraftClient client4 = MinecraftClient.getInstance();
            Framebuffer value5_5 = client4 == null ? null : client4.getFramebuffer();
            if (value5_5 != null && value5_5.getColorAttachmentView() != null) {
                if (this.field7215 && this.field7214 != null) {
                    this.operation2586(64, value5_5, this.field7214, new RecoveredType256.NestedType591(0, 0, value5_5.textureWidth, value5_5.textureHeight), this.field7216);
                }
                if (this.field7229 && (this.field7207 || !flag3) && this.field7222 != null && this.field7222.getColorAttachmentView() != null) {
                    this.operation2586(66, value5_5, this.field7222, new RecoveredType256.NestedType591(0, 0, value5_5.textureWidth, value5_5.textureHeight), field7241);
                }
                for (int index6 = 0; index6 < this.field7197.size() && index6 < 64; index6++) {
                    RecoveredType256.NestedType593 value7_2 = this.field7197.get(index6);
                    if (!value7_2.isField7301() && !value7_2.isField7302()) {
                        RecoveredType256.NestedType591 value8 = value7_2.getField7303();
                        SimpleFramebuffer value9_2 = value7_2.getField7304();
                        if (value8 != null && value9_2 != null) {
                            this.operation2586(index6, value5_5, value9_2, value8, value7_2.getField7297().blurRadius());
                        }
                    }
                }
                this.field7197.clear();
            } else {
                this.field7197.clear();
            }
        }
    }

    private GpuBuffer operation2559() {
        if (this.field7231) {
            this.operation2550();
        }
        if (!this.field7231 && this.field7226 != null) {
            return this.field7226;
        } else if (this.field7231) {
            this.operation2578();
            MemoryStack value1_20 = MemoryStack.stackPush();
            try {
                ByteBuffer buffer2_2 = this.operation2585(value1_20, this.field7198);
                this.field7226 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BLUR_PARAMS_3, 136, buffer2_2);
            } catch (Throwable exception5_2) {
                if (value1_20 != null) {
                    try {
                        value1_20.close();
                    } catch (Throwable exception4) {
                        exception5_2.addSuppressed(exception4);
                    }
                }
                throw exception5_2;
            }
            if (value1_20 != null) {
                value1_20.close();
            }
            this.field7231 = false;
            return this.field7226;
        } else {
            if (this.field7226 == null || this.field7226.isClosed() || this.field7226.size() < field7242) {
                this.operation2578();
                this.field7226 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BLUR_PARAMS_2, 136, field7243);
            }
            return this.field7226;
        }
    }

    public void operation2560() {
        this.operation2558(field7240, 0);
    }

    private GpuBuffer operation2561() {
        if (this.field7225 != null) {
            return this.field7225;
        } else {
            BufferAllocator buffer1_3 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
            GpuBuffer buffer3_2;
            try {
                BuiltBuffer buffer2_3 = this.operation2535(buffer1_3);
                try {
                    this.field7225 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BLUR_FULLSCREEN_QUAD, 32, buffer2_3.getBuffer());
                    buffer3_2 = this.field7225;
                } catch (Throwable exception7_3) {
                    if (buffer2_3 != null) {
                        try {
                            buffer2_3.close();
                        } catch (Throwable exception6_2) {
                            exception7_3.addSuppressed(exception6_2);
                        }
                    }
                    throw exception7_3;
                }
                if (buffer2_3 != null) {
                    buffer2_3.close();
                }
            } catch (Throwable exception8) {
                try {
                    buffer1_3.close();
                } catch (Throwable exception5_3) {
                    exception8.addSuppressed(exception5_3);
                }
                throw exception8;
            }
            buffer1_3.close();
            return buffer3_2;
        }
    }

    public void operation2562() {
        this.field7199 = null;
    }

    @Override
    public void close() {
        this.field7197.clear();
        this.field7198.clear();
        this.field7199 = null;
        this.field7228 = false;
        this.operation2578();
        this.operation2549();
        this.field7200.operation2591();
        this.field7201.operation2591();
        Arrays.fill(this.field7202, null);
        Arrays.fill(this.field7203, null);
        this.field7204 = null;
        if (this.field7214 != null) {
            this.field7214.delete();
            this.field7214 = null;
        }
        if (this.field7217 != null) {
            this.field7217.delete();
            this.field7217 = null;
        }
        if (this.field7221 != null) {
            this.field7221.delete();
            this.field7221 = null;
        }
        if (this.field7222 != null) {
            this.field7222.delete();
            this.field7222 = null;
        }
        if (this.field7223 != null) {
            this.field7223.delete();
            this.field7223 = null;
        }
        this.field7215 = false;
        if (this.field7225 != null) {
            this.field7225.close();
            this.field7225 = null;
        }
    }

    public void operation2563(RenderPass value1_5) {
        if (value1_5 != null && !this.field7198.isEmpty()) {
            GpuBuffer buffer2_4 = this.operation2559();
            if (buffer2_4 != null) {
                value1_5.setUniform(TEXT_BLURPARAMSARRAY, buffer2_4);
            }
        }
    }

    private SimpleFramebuffer operation2564(int intValue1_4, int intValue2_2) {
        int intValue3_7 = Math.max(Math.round(intValue1_4 * field7236), 1);
        int intValue4_5 = Math.max(Math.round(intValue2_2 * field7237), 1);
        this.field7222 = this.operation2576(this.field7222, TEXT_DELUXE_BLUR_STRATUM_HEAVY, intValue3_7, intValue4_5);
        return this.field7222;
    }

    private RecoveredType210 operation2565(RecoveredType210 value1_6) {
        float floatValue2_4 = Math.max(0.0F, Math.min(value1_6.width(), value1_6.height()) * field7273);
        float floatValue3_2 = operation2574(value1_6.radiusTopLeft(), 0.0F, floatValue2_4);
        float floatValue4_2 = operation2574(value1_6.radiusTopRight(), 0.0F, floatValue2_4);
        float floatValue5_3 = operation2574(value1_6.radiusBottomRight(), 0.0F, floatValue2_4);
        float floatValue6_3 = operation2574(value1_6.radiusBottomLeft(), 0.0F, floatValue2_4);
        float floatValue7_5 = Math.max(0.0F, value1_6.smoothness());
        float floatValue8_6 = Math.max(0.0F, value1_6.blurRadius());
        return floatValue3_2 == value1_6.radiusTopLeft() && floatValue4_2 == value1_6.radiusTopRight() && floatValue5_3 == value1_6.radiusBottomRight() && floatValue6_3 == value1_6.radiusBottomLeft() && floatValue7_5 == value1_6.smoothness() && floatValue8_6 == value1_6.blurRadius() ? value1_6 : new RecoveredType210(value1_6.field13520(), value1_6.field13521(), value1_6.width(), value1_6.height(), floatValue3_2, floatValue4_2, floatValue5_3, floatValue6_3, floatValue7_5, floatValue8_6, value1_6.colorTopLeft(), value1_6.colorTopRight(), value1_6.colorBottomRight(), value1_6.colorBottomLeft());
    }

    public void operation2566(float floatValue1_2, float floatValue2) {
        MinecraftClient client3 = MinecraftClient.getInstance();
        Framebuffer value4_6 = client3 == null ? null : client3.getFramebuffer();
        if (value4_6 != null && value4_6.getColorAttachmentView() != null) {
            float floatValue5_4 = operation2574(floatValue2, 0.0F, 1.0F);
            if (floatValue5_4 > field7233) {
                float floatValue6_4 = this.operation2581(floatValue1_2, value4_6.textureWidth, value4_6.textureHeight);
                int intValue7 = Math.max(Math.round(value4_6.textureWidth * floatValue6_4), 1);
                int intValue8 = Math.max(Math.round(value4_6.textureHeight * floatValue6_4), 1);
                this.field7221 = this.operation2576(this.field7221, TEXT_DELUXE_BLUR_STRATUM, intValue7, intValue8);
                this.field7212 = System.nanoTime();
                if (this.field7221 != null && this.field7221.getColorAttachmentView() != null) {
                    this.operation2586(65, value4_6, this.field7221, new RecoveredType256.NestedType591(0, 0, value4_6.textureWidth, value4_6.textureHeight), floatValue1_2);
                    GpuSampler value9_3 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
                    float floatValue10_4 = field7234 * floatValue5_4 * floatValue5_4;
                    float floatValue11 = floatValue10_4 / Math.max(value4_6.textureWidth, 1);
                    float floatValue12_2 = floatValue10_4 / Math.max(value4_6.textureHeight, 1);
                    this.operation2544(field7184, this.field7221.getColorAttachmentView(), this.field7221.textureWidth, this.field7221.textureHeight, value4_6.getColorAttachmentView(), 1.0F, floatValue11, floatValue12_2, 1.0F - 2.0F * floatValue11, 1.0F - 2.0F * floatValue12_2, value9_3, false, floatValue5_4);
                }
            }
        }
    }

    public void operation2567(RecoveredType210 value1_7) {
        DrawContext drawContext2 = this.field7199;
        if (value1_7 != null && value1_7.visible() && drawContext2 != null) {
            try {
                RecoveredType210 value3_7 = this.operation2565(value1_7);
                Matrix3x2f value4_7 = RecoveredType70.operation3204(drawContext2);
                ScreenRect value5_6 = RecoveredType324.operation2920();
                RecoveredType177 value6_2 = new RecoveredType177();
                this.field7197.add(new RecoveredType256.NestedType593(value3_7, value4_7, value5_6, value6_2, false, true));
                ((DrawContextAccessor) drawContext2).getGuiRenderState().addSimpleElement(new RecoveredType255(value4_7, value3_7, value5_6, value6_2));
            } catch (RuntimeException exception7_4) {
            }
        }
    }

    private GpuBuffer operation2568() {
        if (this.field7226 != null && !this.field7226.isClosed() && this.field7226.size() >= field7244) {
            return this.field7226;
        } else {
            this.operation2578();
            try {
                this.field7226 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_BLUR_PARAMS, 136, field7245);
                return this.field7226;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    public boolean operation2569(RenderPipeline value1_8) {
        return value1_8 == field7182;
    }

    private static int operation2570(int intValue0_3, int intValue1_5, int intValue2_3) {
        return Math.max(intValue1_5, Math.min(intValue2_3, intValue0_3));
    }

    public void operation2571(DrawContext drawContext1_4, RecoveredType210 value2_5, RecoveredType177 value3_2) {
        if (drawContext1_4 != null && value2_5 != null && value3_2 != null && value2_5.visible()) {
            try {
                RecoveredType210 value4_8 = this.operation2565(value2_5);
                Matrix3x2f value5_7 = RecoveredType70.operation3204(drawContext1_4);
                this.field7197.add(new RecoveredType256.NestedType593(value4_8, value5_7, RecoveredType324.operation2920(), value3_2, true));
            } catch (RuntimeException exception6_3) {
            }
        }
    }

    public static void operation2572(float floatValue0_2, float floatValue1_3, float floatValue2_2) {
        if (Float.isFinite(floatValue0_2) && Float.isFinite(floatValue1_3) && Float.isFinite(floatValue2_2)) {
            field7178 = operation2574(floatValue0_2, 0.0F, 1.0F);
            field7179 = operation2574(floatValue1_3, 0.0F, 1.0F);
            field7180 = operation2574(floatValue2_2, 0.0F, 1.0F);
        }
    }

    private static float operation2574(float floatValue0_3, float floatValue1_4, float floatValue2_3) {
        return Math.max(floatValue1_4, Math.min(floatValue2_3, floatValue0_3));
    }

    private void operation2575(RenderPipeline value1_9, GpuTextureView value2_6, int intValue3_3, int intValue4_3, SimpleFramebuffer value5_2, float floatValue6_2, float floatValue7_3, float floatValue8_3, float floatValue9_3, float floatValue10_2, GpuSampler value11_2) {
        if (value5_2 != null) {
            this.operation2544(value1_9, value2_6, intValue3_3, intValue4_3, value5_2.getColorAttachmentView(), floatValue6_2, floatValue7_3, floatValue8_3, floatValue9_3, floatValue10_2, value11_2, true, 1.0F);
        }
    }

    private SimpleFramebuffer operation2576(SimpleFramebuffer value1_10, String text2, int intValue3_4, int intValue4_4) {
        if (value1_10 == null) {
            return new SimpleFramebuffer(text2, intValue3_4, intValue4_4, false);
        } else {
            if (value1_10.textureWidth != intValue3_4 || value1_10.textureHeight != intValue4_4) {
                value1_10.resize(intValue3_4, intValue4_4);
            }
            return value1_10;
        }
    }

    public void operation2577() {
        this.field7198.clear();
        this.field7207 = false;
        this.field7208 = false;
        this.field7209 = true;
        this.operation2551(System.nanoTime());
        this.field7228 = false;
        this.field7229 = false;
        this.field7218 = false;
        this.field7220 = 0;
        this.field7231 = false;
        this.field7232 = 0;
    }

    private RecoveredType256() {
        this.field7200 = new RecoveredType256.NestedType592(TEXT_DELUXE_BLUR_RESULT);
        this.field7201 = new RecoveredType256.NestedType592(TEXT_DELUXE_BLUR_SCRATCH);
        this.field7202 = new SimpleFramebuffer[4];
        this.field7203 = new SimpleFramebuffer[4];
        this.field7209 = true;
        this.field7231 = true;
    }

    private void operation2578() {
        if (this.field7226 != null) {
            this.field7226.close();
            this.field7226 = null;
        }
    }

    private void operation2579(int intValue1_6, int intValue2_4, int intValue3_5) {
        long longValue4_2 = ++this.field7206;
        long longValue6 = System.nanoTime();
        int intValue8_2 = Math.max(intValue1_6, 1);
        int intValue9 = Math.max(intValue2_4, 1);
        int intValue10 = intValue8_2;
        int intValue11 = intValue9;
        Arrays.fill(this.field7202, null);
        Arrays.fill(this.field7203, null);
        for (int index12 = 0; index12 < intValue3_5; index12++) {
            this.field7202[index12] = this.field7201.operation2590(intValue8_2, intValue9, longValue4_2, longValue6);
            if (index12 < intValue3_5 - 1) {
                this.field7203[index12] = this.field7201.operation2590(intValue8_2, intValue9, longValue4_2, longValue6);
            }
            intValue10 = intValue8_2;
            intValue11 = intValue9;
            intValue8_2 = Math.max(intValue8_2 / 2, 1);
            intValue9 = Math.max(intValue9 / 2, 1);
        }
        this.field7204 = this.field7201.operation2590(intValue10, intValue11, longValue4_2, longValue6);
    }

    public void operation2580(RecoveredType210 value1_11) {
        this.operation2555(this.field7199, value1_11);
    }

    private float operation2581(float floatValue1_5, int intValue2_5, int intValue3_6) {
        return floatValue1_5 >= field7260 ? field7261 : field7262;
    }

    public void operation2582(RecoveredType210 value1_12) {
        DrawContext drawContext2_2 = this.field7199;
        if (value1_12 != null && value1_12.visible() && drawContext2_2 != null) {
            try {
                RecoveredType210 value3_8 = this.operation2565(value1_12);
                Matrix3x2f value4_9 = RecoveredType70.operation3204(drawContext2_2);
                ScreenRect value5_8 = RecoveredType324.operation2920();
                RecoveredType177 value6_3 = new RecoveredType177();
                RecoveredType256.NestedType593 value7_3 = new RecoveredType256.NestedType593(value3_8, value4_9, value5_8, value6_3, true);
                value7_3.setField7305(this.field7220);
                this.field7197.add(value7_3);
                ((DrawContextAccessor) drawContext2_2).getGuiRenderState().addSimpleElement(new RecoveredType255(value4_9, value3_8, value5_8, value6_3));
            } catch (RuntimeException exception8_2) {
            }
        }
    }

    public static void operation2583(int intValue0_4) {
        operation2552().field7220 = Math.max(0, Math.min(1, intValue0_4));
    }

    private ByteBuffer operation2585(MemoryStack value1_13, List<RecoveredType256.NestedType594> list2) {
        int intValue3_8 = Math.max(1, list2.size()) * 3 * 4 * 4;
        ByteBuffer buffer4 = value1_13.calloc(intValue3_8);
        for (int index5 = 0; index5 < list2.size(); index5++) {
            RecoveredType256.NestedType594 value6_4 = (RecoveredType256.NestedType594) list2.get(index5);
            RecoveredType210 value7_4 = value6_4.blur();
            RecoveredType177 value8_2 = value6_4.capture();
            int index9 = index5 * 3 * 4 * 4;
            buffer4.putFloat(index9, value7_4.radiusTopLeft());
            buffer4.putFloat(index9 + 4, value7_4.radiusTopRight());
            buffer4.putFloat(index9 + 8, value7_4.radiusBottomRight());
            buffer4.putFloat(index9 + 12, value7_4.radiusBottomLeft());
            buffer4.putFloat(index9 + 16, value7_4.width());
            buffer4.putFloat(index9 + 20, value7_4.height());
            buffer4.putFloat(index9 + 24, value7_4.smoothness());
            buffer4.putFloat(index9 + 28, value7_4.blurRadius());
            buffer4.putFloat(index9 + 32, value8_2.field11937);
            buffer4.putFloat(index9 + 36, value8_2.field11938);
            buffer4.putFloat(index9 + 40, value8_2.field11939);
            buffer4.putFloat(index9 + 44, value8_2.field11940);
        }
        buffer4.position(0);
        return buffer4;
    }

    private void operation2586(int intValue1_7, Framebuffer value2_7, SimpleFramebuffer value3_3, RecoveredType256.NestedType591 value4, float floatValue5_2) {
        if (value3_3 != null && value4 != null) {
            int intValue6_3 = this.field7232 > 0 ? this.field7232 : this.operation2546(floatValue5_2);
            this.field7230 = intValue1_7 == 65 || intValue1_7 == 66;
            this.operation2579(value3_3.textureWidth, value3_3.textureHeight, intValue6_3);
            SimpleFramebuffer[] value7_5 = this.field7202;
            SimpleFramebuffer[] value8_3 = this.field7203;
            float floatValue9_5 = 1.0F;
            GpuSampler value10_2 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
            GpuTextureView value11_5 = value2_7.getColorAttachmentView();
            int intValue12_2 = value2_7.textureWidth;
            int intValue13 = value2_7.textureHeight;
            float floatValue14_2 = (float) value4.field7292() / Math.max(value2_7.textureWidth, 1);
            float floatValue15_2 = (float) value4.field7293() / Math.max(value2_7.textureHeight, 1);
            float floatValue16 = (float) value4.width() / Math.max(value2_7.textureWidth, 1);
            float floatValue17_2 = (float) value4.height() / Math.max(value2_7.textureHeight, 1);
            for (int index18 = 0; index18 < intValue6_3; index18++) {
                SimpleFramebuffer value19_2 = value7_5[index18];
                this.operation2575(field7183, value11_5, intValue12_2, intValue13, value19_2, floatValue9_5, floatValue14_2, floatValue15_2, floatValue16, floatValue17_2, value10_2);
                value11_5 = value19_2.getColorAttachmentView();
                intValue12_2 = value19_2.textureWidth;
                intValue13 = value19_2.textureHeight;
                floatValue14_2 = 0.0F;
                floatValue15_2 = 0.0F;
                floatValue16 = 1.0F;
                floatValue17_2 = 1.0F;
            }
            SimpleFramebuffer value24 = value7_5[intValue6_3 - 1];
            SimpleFramebuffer value25_2 = this.field7204;
            if (value24 != null && value25_2 != null && value25_2.getColorAttachmentView() != null) {
                float floatValue20_3 = floatValue5_2 * field7253 * (Math.max(value2_7.textureHeight, 1) / field7254);
                float floatValue21 = floatValue20_3 * ((float) value24.textureHeight / Math.max(value4.height(), 1));
                floatValue21 = operation2574(floatValue21, field7255, field7256);
                int intValue22_3 = Math.min(31, Math.max(2, (int) Math.ceil(floatValue21 * field7257)));
                boolean flag23 = intValue1_7 == 66;
                this.operation2542(value24.getColorAttachmentView(), value25_2.getColorAttachmentView(), 1.0F / Math.max(value24.textureWidth, 1), 0.0F, floatValue21, intValue22_3, 1.0F, 1.0F, 0.0F, value10_2);
                this.operation2542(value25_2.getColorAttachmentView(), value24.getColorAttachmentView(), 0.0F, 1.0F / Math.max(value24.textureHeight, 1), floatValue21, intValue22_3, flag23 ? field7258 : 1.0F, flag23 ? 1.0F : 1.0F, flag23 ? field7259 : 0.0F, value10_2);
                value11_5 = value24.getColorAttachmentView();
                intValue12_2 = value24.textureWidth;
                intValue13 = value24.textureHeight;
            }
            for (int index26_2 = intValue6_3 - 2; index26_2 >= 0; index26_2--) {
                SimpleFramebuffer value28_2 = value8_3[index26_2];
                this.operation2575(field7184, value11_5, intValue12_2, intValue13, value28_2, floatValue9_5, 0.0F, 0.0F, 1.0F, 1.0F, value10_2);
                value11_5 = value28_2.getColorAttachmentView();
                intValue12_2 = value28_2.textureWidth;
                intValue13 = value28_2.textureHeight;
            }
            this.operation2575(field7184, value11_5, intValue12_2, intValue13, value3_3, floatValue9_5, 0.0F, 0.0F, 1.0F, 1.0F, value10_2);
        }
    }

    int operation2587(RecoveredType210 value1_14, RecoveredType177 value2_8) {
        int intValue3_9 = this.field7198.size();
        if (intValue3_9 == 512) {
            return -1;
        } else {
            this.field7198.add(new RecoveredType256.NestedType594(value1_14, value2_8));
            this.field7231 = true;
            return intValue3_9;
        }
    }

    public void operation2588() {
        if (this.field7218 && this.field7217 != null && this.field7217.getColorAttachmentView() != null) {
            MinecraftClient client1_3 = MinecraftClient.getInstance();
            Framebuffer value2_14 = client1_3 == null ? null : client1_3.getFramebuffer();
            if (value2_14 != null && value2_14.getColorAttachmentView() != null) {
                this.operation2586(67, value2_14, this.field7217, new RecoveredType256.NestedType591(0, 0, value2_14.textureWidth, value2_14.textureHeight), this.field7219);
                this.field7218 = false;
            }
        }
    }

    private static final class NestedType590 {

        private final SimpleFramebuffer field7289;

        private long field7290;

        private long field7291;

        private NestedType590(SimpleFramebuffer value1_15, long longValue2, long longValue4) {
            this.field7289 = value1_15;
            this.field7290 = longValue2;
            this.field7291 = longValue4;
        }
    }

    private record NestedType591(int x, int y, int width, int height) {

        public int field7293() {
            return this.y;
        }

        public int field7292() {
            return this.x;
        }
    }

    private static final class NestedType592 {

        private final String field7294;

        private final List<RecoveredType256.NestedType590> field7295 = new ArrayList<>();

        private int field7296;

        private NestedType592(String text1) {
            this.field7294 = text1;
        }

        private void operation2589(long longValue1_2, long longValue3) {
            for (int index5_2 = this.field7295.size() - 1; index5_2 >= 0; index5_2--) {
                RecoveredType256.NestedType590 value6_5 = this.field7295.get(index5_2);
                if (longValue1_2 - value6_5.field7291 > longValue3) {
                    value6_5.field7289.delete();
                    this.field7295.remove(index5_2);
                }
            }
        }

        private SimpleFramebuffer operation2590(int intValue1_8, int intValue2_6, long longValue3_2, long longValue5) {
            if (intValue1_8 > 0 && intValue2_6 > 0) {
                for (int index7 = 0; index7 < this.field7295.size(); index7++) {
                    RecoveredType256.NestedType590 value8_4 = this.field7295.get(index7);
                    if (value8_4.field7290 != longValue3_2 && value8_4.field7289.textureWidth == intValue1_8 && value8_4.field7289.textureHeight == intValue2_6) {
                        value8_4.field7290 = longValue3_2;
                        value8_4.field7291 = longValue5;
                        return value8_4.field7289;
                    }
                }
                SimpleFramebuffer value9_4 = new SimpleFramebuffer(this.field7294 + "_" + this.field7296++, intValue1_8, intValue2_6, false);
                this.field7295.add(new RecoveredType256.NestedType590(value9_4, longValue3_2, longValue5));
                return value9_4;
            } else {
                return null;
            }
        }

        private void operation2591() {
            for (RecoveredType256.NestedType590 value2_15 : this.field7295) {
                value2_15.field7289.delete();
            }
            this.field7295.clear();
        }
    }

    private static final class NestedType593 {

        private final RecoveredType210 field7297;

        private final Matrix3x2f field7298;

        private final ScreenRect field7299;

        private final RecoveredType177 field7300;

        private final boolean field7301;

        private final boolean field7302;

        private RecoveredType256.NestedType591 field7303;

        private SimpleFramebuffer field7304;

        private int field7305;

        SimpleFramebuffer getField7304() {
            return this.field7304;
        }

        void setField7303(RecoveredType256.NestedType591 value1_16) {
            this.field7303 = value1_16;
        }

        ScreenRect getField7299() {
            return this.field7299;
        }

        RecoveredType177 getField7300() {
            return this.field7300;
        }

        void setField7305(int intValue1_9) {
            this.field7305 = intValue1_9;
        }

        Matrix3x2f getField7298() {
            return this.field7298;
        }

        int getField7305() {
            return this.field7305;
        }

        RecoveredType256.NestedType591 getField7303() {
            return this.field7303;
        }

        RecoveredType210 getField7297() {
            return this.field7297;
        }

        boolean isField7302() {
            return this.field7302;
        }

        void setField7304(SimpleFramebuffer value1_17) {
            this.field7304 = value1_17;
        }

        private NestedType593(RecoveredType210 value1_18, Matrix3x2f value2_9, ScreenRect value3_4, RecoveredType177 value4_2, boolean flag5) {
            this(value1_18, value2_9, value3_4, value4_2, flag5, false);
        }

        private NestedType593(RecoveredType210 value1_19, Matrix3x2f value2_10, ScreenRect value3_5, RecoveredType177 value4_3, boolean flag5_2, boolean flag6) {
            this.field7297 = value1_19;
            this.field7298 = value2_10;
            this.field7299 = value3_5;
            this.field7300 = value4_3;
            this.field7301 = flag5_2;
            this.field7302 = flag6;
        }

        boolean isField7301() {
            return this.field7301;
        }
    }

    private record NestedType594(RecoveredType210 blur, RecoveredType177 capture) {
    }
}
