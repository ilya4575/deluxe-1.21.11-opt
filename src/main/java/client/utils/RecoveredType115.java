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
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class RecoveredType115 implements AutoCloseable {

    private static final float field4073 = 1.0F;

    private static final int field4074 = 2048;

    private static final int field4075 = 2048;

    private static final int field4076 = 256;

    private static final long field4077 = 3000000000L;

    private static final int field4078 = 8;

    private static final int field4079 = 224;

    private static final int field4080 = 5;

    private static final int field4081 = 4;

    private static final int field4082 = 17920;

    private static final int field4083 = 48;

    private static final int field4084 = 4;

    private static final int field4085 = 64;

    private static final int field4086 = 70;

    private static final int field4087 = 8;

    private static final int field4088 = 78;

    private static final int field4089 = 1248;

    private static volatile RecoveredType115 field4090;

    public static final RenderPipeline field4091 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4152)).withVertexShader(operation1618(RecoveredType115.field4153)).withFragmentShader(operation1618(RecoveredType115.field4154)).withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType115.TEXT_SAMPLER0_3).withUniform(RecoveredType115.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType115.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType115.TEXT_GLOWPARAMSARRAY_4, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field4092 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4155)).withVertexShader(operation1618(RecoveredType115.field4156)).withFragmentShader(operation1618(RecoveredType115.field4157)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType115.TEXT_GLOWPARAMSARRAY_5, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType115.TEXT_SPLITPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field4093 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4158)).withVertexShader(operation1618(RecoveredType115.field4159)).withFragmentShader(operation1618(RecoveredType115.field4160)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType115.TEXT_GLOWPARAMSARRAY_6, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType115.TEXT_SPLITPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field4094 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4161)).withVertexShader(operation1618(RecoveredType115.field4162)).withFragmentShader(operation1618(RecoveredType115.field4163)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType115.TEXT_SAMPLER0_4).withUniform(RecoveredType115.TEXT_KAWASEPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field4095 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4164)).withVertexShader(operation1618(RecoveredType115.field4165)).withFragmentShader(operation1618(RecoveredType115.field4166)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType115.TEXT_SAMPLER0_5).withUniform(RecoveredType115.TEXT_KAWASEPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field4096 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1618(RecoveredType115.field4167)).withVertexShader(operation1618(RecoveredType115.field4168)).withFragmentShader(operation1618(RecoveredType115.field4169)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType115.TEXT_SAMPLER0_6).withSampler(RecoveredType115.TEXT_SAMPLER1_2).withUniform(RecoveredType115.TEXT_KAWASEPARAMS_5, UniformType.UNIFORM_BUFFER).build();

    private final List<SimpleFramebuffer[]> field4097 = new ArrayList<>(224);

    private final List<SimpleFramebuffer[]> field4098 = new ArrayList<>(224);

    private final List<SimpleFramebuffer> field4099 = new ArrayList<>(224);

    private final List<SimpleFramebuffer> field4100 = new ArrayList<>(224);

    private final List<SimpleFramebuffer> field4101 = new ArrayList<>(224);

    private int field4102;

    private long field4103;

    private final List<RecoveredType115.NestedType503> field4104 = new ArrayList<>(32);

    private final List<RecoveredType266> field4105 = new ArrayList<>(32);

    private final List<RecoveredType218> field4106 = new ArrayList<>(32);

    private int[] field4107 = new int[224];

    private int[] field4108 = new int[224];

    private int[] field4109 = new int[224];

    private int[] field4110 = new int[224];

    private DrawContext field4111;

    private GpuBuffer field4112;

    private GpuBuffer field4113;

    private GpuBuffer field4114;

    private GpuBuffer field4115;

    private GpuBuffer field4116;

    private ByteBuffer field4117;

    private ByteBuffer field4118;

    private boolean field4119 = true;

    private boolean field4120;

    private final RecoveredType218 field4121 = new RecoveredType218();

    private static final String TEXT_GLOWPARAMSARRAY = "GlowParamsArray";

    private static final long field4122 = 3000000000L;

    private static final float field4123 = 20.0F;

    private static final float field4124 = 0.5F;

    private static final float field4125 = 4.0F;

    private static final float field4126 = 8.0F;

    private static final float field4127 = 1.0E-6F;

    private static final float field4128 = 1.0E-6F;

    private static final long field4129 = 1248L;

    private static final String TEXT_SPLITPARAMS = "SplitParams";

    private static final String TEXT_GLOWPARAMSARRAY_2 = "GlowParamsArray";

    private static final long field4130 = 1248L;

    private static final String TEXT_GLOWPARAMSARRAY_3 = "GlowParamsArray";

    private static final String TEXT_SPLITPARAMS_2 = "SplitParams";

    private static final long field4131 = 48L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS = "KawaseParams";

    private static final long field4132 = 48L;

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_KAWASEPARAMS_2 = "KawaseParams";

    private static final float field4133 = 255.0F;

    private static final float field4134 = 255.0F;

    private static final float field4135 = 255.0F;

    private static final float field4136 = 255.0F;

    private static final float field4137 = 255.0F;

    private static final float field4138 = 255.0F;

    private static final int field4139 = 16777215;

    private static final float field4140 = 255.0F;

    private static final float field4141 = 255.0F;

    private static final float field4142 = 255.0F;

    private static final float field4143 = 0.5F;

    private static final long field4144 = 17920L;

    private static final long field4145 = 17920L;

    private static final long field4146 = 48L;

    private static final long field4147 = 48L;

    private static final float field4148 = -1.0F;

    private static final float field4149 = -1.0F;

    private static final float field4150 = -1.0F;

    private static final float field4151 = -1.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_GLOW_FULLSCREEN_QUAD = "deluxe_glow_fullscreen_quad";

    private static final String TEXT_DELUXE_GLOW_KAWASE_PARAMS = "deluxe_glow_kawase_params";

    private static final String TEXT_DELUXE_GLOW_PARAMS = "deluxe_glow_params";

    private static final String TEXT_DELUXE_GLOW_PARAMS_2 = "deluxe_glow_params";

    private static final String TEXT_DELUXE_GLOW_CUTOUT = "deluxe_glow_cutout";

    private static final String TEXT_DELUXE_GLOW_KAWASE = "deluxe_glow_kawase";

    private static final String TEXT_DELUXE_GLOW_SRC_PARAMS = "deluxe_glow_src_params";

    private static final String TEXT_DELUXE_GLOW_SRC_QUADS = "deluxe_glow_src_quads";

    private static final String TEXT_DELUXE_GLOW_SOURCE = "deluxe_glow_source";

    private static final String TEXT_DELUXE_GLOW_CLEAR = "deluxe_glow_clear";

    private static final String field4152 = "pipeline/glow_composite";

    private static final String field4153 = "ui/glow/glow_composite";

    private static final String field4154 = "ui/glow/glow_composite";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_GLOWPARAMSARRAY_4 = "GlowParamsArray";

    private static final String field4155 = "pipeline/glow_shape";

    private static final String field4156 = "ui/glow/glow_shape";

    private static final String field4157 = "ui/glow/glow_shape";

    private static final String TEXT_GLOWPARAMSARRAY_5 = "GlowParamsArray";

    private static final String TEXT_SPLITPARAMS_3 = "SplitParams";

    private static final String field4158 = "pipeline/glow_source";

    private static final String field4159 = "ui/glow/glow_source";

    private static final String field4160 = "ui/glow/glow_shape";

    private static final String TEXT_GLOWPARAMSARRAY_6 = "GlowParamsArray";

    private static final String TEXT_SPLITPARAMS_4 = "SplitParams";

    private static final String field4161 = "pipeline/glow_blur_down";

    private static final String field4162 = "ui/glow/glow_blur";

    private static final String field4163 = "ui/glow/glow_blur_down";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_3 = "KawaseParams";

    private static final String field4164 = "pipeline/glow_blur_up";

    private static final String field4165 = "ui/glow/glow_blur";

    private static final String field4166 = "ui/glow/glow_blur_up";

    private static final String TEXT_SAMPLER0_5 = "Sampler0";

    private static final String TEXT_KAWASEPARAMS_4 = "KawaseParams";

    private static final String field4167 = "pipeline/glow_cutout";

    private static final String field4168 = "ui/glow/glow_blur";

    private static final String field4169 = "ui/glow/glow_cutout";

    private static final String TEXT_SAMPLER0_6 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_KAWASEPARAMS_5 = "KawaseParams";

    public void operation1617(RecoveredType266 value1) {
        this.operation1640(this.field4111, value1);
    }

    private static Identifier operation1618(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public static void operation1620() {
        RecoveredType115 value0 = field4090;
        if (value0 != null) {
            value0.close();
            field4090 = null;
        }
    }

    private static float operation1621(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    public static RecoveredType115 operation1622() {
        RecoveredType115 value0_2 = field4090;
        if (value0_2 == null) {
            synchronized (RecoveredType115.class) {
                value0_2 = field4090;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType115();
                    field4090 = value0_2;
                }
            }
        }
        return value0_2;
    }

    public void setField4111(DrawContext drawContext1) {
        this.field4111 = drawContext1;
    }

    private static void operation1625(ByteBuffer buffer0, RecoveredType266 value1_2) {
        float[] floatValue2_3 = value1_2.spans();
        int intValue3_8 = value1_2.spanCount();
        if (floatValue2_3 != null && intValue3_8 > 0) {
            float floatValue4_2 = value1_2.effectivePad();
            float floatValue5_2 = Math.min(Math.min(value1_2.radiusTopLeft(), value1_2.radiusTopRight()), Math.min(value1_2.radiusBottomRight(), value1_2.radiusBottomLeft()));
            byte byteValue6 = 80;
            buffer0.putFloat(byteValue6, Math.min(intValue3_8, 64));
            buffer0.putFloat(byteValue6 + 4, floatValue5_2);
            buffer0.putFloat(byteValue6 + 8, value1_2.leftAligned());
            buffer0.putFloat(byteValue6 + 12, value1_2.bottomAnchored() > field4143 ? 0.0F : 1.0F);
            int intValue7 = byteValue6 + 16;
            int intValue8 = Math.min(intValue3_8, 64);
            float floatValue9_2 = value1_2.height() + floatValue4_2 * 2.0F;
            for (int index10 = 0; index10 < intValue8; index10++) {
                int index11 = index10 * 4;
                float floatValue12 = floatValue2_3[index11] + floatValue4_2;
                float floatValue13 = floatValue2_3[index11 + 1] + floatValue4_2;
                float floatValue14 = floatValue2_3[index11 + 2] + floatValue4_2;
                float floatValue15 = floatValue2_3[index11 + 3] + floatValue4_2;
                float floatValue16 = floatValue9_2 - floatValue15;
                float floatValue17 = floatValue9_2 - floatValue14;
                int index18 = intValue7 + index10 * 4 * 4;
                buffer0.putFloat(index18, floatValue12);
                buffer0.putFloat(index18 + 4, floatValue13);
                buffer0.putFloat(index18 + 8, floatValue16);
                buffer0.putFloat(index18 + 12, floatValue17);
            }
        }
    }

    private GpuBuffer operation1627(int intValue1) {
        if (this.field4116 == null || this.field4116.isClosed() || this.field4116.size() < intValue1) {
            if (this.field4116 != null) {
                this.field4116.close();
            }
            int intValue2_6 = Integer.highestOneBit(Math.max(intValue1, 2) - 1) << 1;
            this.field4116 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_SRC_PARAMS, 136, intValue2_6);
        }
        return this.field4116;
    }

    int operation1628(RecoveredType266 value1_3, RecoveredType218 value2) {
        int intValue3_9 = this.field4105.size();
        if (intValue3_9 >= 224) {
            return -1;
        } else {
            this.field4105.add(value1_3);
            this.field4106.add(value2);
            this.field4119 = true;
            return intValue3_9;
        }
    }

    public void operation1629(DrawContext drawContext1_2, RecoveredType266 value2_2) {
        this.setField4111(drawContext1_2);
        this.operation1617(value2_2);
        this.operation1639();
    }

    private static void operation1630(ByteBuffer buffer0_2, int intValue1_2, RecoveredType266 value2_3, float floatValue3, float floatValue4, float floatValue5, float floatValue6) {
        int intValue7_2 = intValue1_2 * 5 * 4 * 4;
        buffer0_2.putFloat(intValue7_2, value2_3.radiusTopLeft());
        buffer0_2.putFloat(intValue7_2 + 4, value2_3.radiusTopRight());
        buffer0_2.putFloat(intValue7_2 + 8, value2_3.radiusBottomRight());
        buffer0_2.putFloat(intValue7_2 + 12, value2_3.radiusBottomLeft());
        buffer0_2.putFloat(intValue7_2 + 16, value2_3.width());
        buffer0_2.putFloat(intValue7_2 + 20, value2_3.height());
        buffer0_2.putFloat(intValue7_2 + 24, value2_3.effectivePad());
        buffer0_2.putFloat(intValue7_2 + 28, 2.0F);
        int intValue8_2 = value2_3.color();
        buffer0_2.putFloat(intValue7_2 + 32, (intValue8_2 >>> 16 & 0xFF) / field4133);
        buffer0_2.putFloat(intValue7_2 + 36, (intValue8_2 >>> 8 & 0xFF) / field4134);
        buffer0_2.putFloat(intValue7_2 + 40, (intValue8_2 & 0xFF) / field4135);
        buffer0_2.putFloat(intValue7_2 + 44, value2_3.intensity() * value2_3.alpha());
        buffer0_2.putFloat(intValue7_2 + 48, floatValue3);
        buffer0_2.putFloat(intValue7_2 + 52, floatValue4);
        buffer0_2.putFloat(intValue7_2 + 56, floatValue5);
        buffer0_2.putFloat(intValue7_2 + 60, floatValue6);
        int intValue9 = value2_3.secondColor();
        buffer0_2.putFloat(intValue7_2 + 64, (intValue9 >>> 16 & 0xFF) / field4136);
        buffer0_2.putFloat(intValue7_2 + 68, (intValue9 >>> 8 & 0xFF) / field4137);
        buffer0_2.putFloat(intValue7_2 + 72, (intValue9 & 0xFF) / field4138);
        buffer0_2.putFloat(intValue7_2 + 76, value2_3.colorOffset());
    }

    private GpuBuffer operation1631() {
        if (this.field4114 != null) {
            return this.field4114;
        } else {
            BufferAllocator buffer1_2 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
            try {
                BuiltBuffer buffer2 = this.operation1671(buffer1_2);
                try {
                    this.field4114 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_FULLSCREEN_QUAD, 32, buffer2.getBuffer());
                } catch (Throwable exception7) {
                    if (buffer2 != null) {
                        try {
                            buffer2.close();
                        } catch (Throwable exception6) {
                            exception7.addSuppressed(exception6);
                        }
                    }
                    throw exception7;
                }
                if (buffer2 != null) {
                    buffer2.close();
                }
            } catch (Throwable exception8) {
                try {
                    buffer1_2.close();
                } catch (Throwable exception5) {
                    exception8.addSuppressed(exception5);
                }
                throw exception8;
            }
            buffer1_2.close();
            return this.field4114;
        }
    }

    private SimpleFramebuffer operation1634(int intValue1_3, int intValue2, int intValue3) {
        while (this.field4101.size() <= intValue1_3) {
            this.field4101.add(null);
        }
        SimpleFramebuffer value4_2 = this.operation1637(this.field4101.get(intValue1_3), "deluxe_glow_result_" + intValue1_3, intValue2, intValue3);
        this.field4101.set(intValue1_3, value4_2);
        return value4_2;
    }

    public void operation1635() {
        this.field4105.clear();
        this.field4106.clear();
        this.field4119 = false;
        this.field4120 = false;
    }

    public void operation1636(RenderPass value1_4) {
        if (value1_4 != null && !this.field4105.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation1662();
            if (buffer2_2 != null) {
                value1_4.setUniform(TEXT_GLOWPARAMSARRAY, buffer2_2);
            }
        }
    }

    private SimpleFramebuffer operation1637(SimpleFramebuffer value1_5, String text2, int intValue3_2, int intValue4) {
        if (value1_5 == null) {
            return new SimpleFramebuffer(text2, intValue3_2, intValue4, false);
        } else {
            if (value1_5.textureWidth != intValue3_2 || value1_5.textureHeight != intValue4) {
                value1_5.resize(intValue3_2, intValue4);
            }
            return value1_5;
        }
    }

    private SimpleFramebuffer operation1638(int intValue1_4, int intValue2_2, int intValue3_3) {
        while (this.field4099.size() <= intValue1_4) {
            this.field4099.add(null);
        }
        SimpleFramebuffer value4_3 = this.operation1637(this.field4099.get(intValue1_4), "deluxe_glow_shape_" + intValue1_4, intValue2_2, intValue3_3);
        this.field4099.set(intValue1_4, value4_3);
        return value4_3;
    }

    public void operation1639() {
        this.field4111 = null;
    }

    private void operation1640(DrawContext drawContext1_3, RecoveredType266 value2_4) {
        if (drawContext1_3 != null && value2_4 != null && value2_4.visible()) {
            try {
                Matrix3x2f value3_3 = RecoveredType70.operation3204(drawContext1_3);
                RecoveredType218 value4_4 = new RecoveredType218();
                if (this.field4104.size() < 224) {
                    value4_4.field13576 = this.field4104.size();
                    this.field4104.add(new RecoveredType115.NestedType503(value2_4, value4_4, value3_3));
                }
                ((DrawContextAccessor) drawContext1_3).getGuiRenderState().addSimpleElement(new RecoveredType223(value3_3, value2_4, RecoveredType324.operation2920(), value4_4));
            } catch (RuntimeException exception5_2) {
            }
        }
    }

    private void operation1641() {
        if (this.field4112 != null) {
            this.field4112.close();
            this.field4112 = null;
        }
    }

    private static void operation1642(List<SimpleFramebuffer[]> list0) {
        for (SimpleFramebuffer[] value2_8 : list0) {
            for (int index3 = 0; index3 < value2_8.length; index3++) {
                if (value2_8[index3] != null) {
                    value2_8[index3].delete();
                    value2_8[index3] = null;
                }
            }
        }
        list0.clear();
    }

    private void operation1643(int intValue1_5, RecoveredType266 value2_5, SimpleFramebuffer value3) {
        GpuBuffer buffer4 = this.operation1631();
        if (buffer4 != null && value3 != null) {
            GpuBuffer buffer5 = null;
            try {
                MemoryStack value6 = MemoryStack.stackPush();
                try {
                    ByteBuffer buffer7 = value6.calloc(1248);
                    operation1630(buffer7, 0, value2_5, 0.0F, 0.0F, 1.0F, 1.0F);
                    buffer7.putFloat(48, value2_5.splitIndex());
                    operation1625(buffer7, value2_5);
                    operation1669(buffer7);
                    buffer7.position(0);
                    buffer5 = RenderSystem.getDevice().createBuffer(() -> "deluxe_glow_shape_params_" + intValue1_5, 136, buffer7);
                } catch (Throwable exception21) {
                    if (value6 != null) {
                        try {
                            value6.close();
                        } catch (Throwable exception20) {
                            exception21.addSuppressed(exception20);
                        }
                    }
                    throw exception21;
                }
                if (value6 != null) {
                    value6.close();
                }
            } catch (RuntimeException exception24) {
                return;
            }
            try {
                CommandEncoder value26 = RenderSystem.getDevice().createCommandEncoder();
                ShapeIndexBuffer buffer27 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                GpuBuffer buffer8 = buffer27.getIndexBuffer(6);
                RenderPass value9 = value26.createRenderPass(() -> "deluxe_glow_shape_" + intValue1_5, value3.getColorAttachmentView(), OptionalInt.of(0), null, OptionalDouble.empty());
                try {
                    value9.setPipeline(field4092);
                    value9.setUniform(TEXT_GLOWPARAMSARRAY_3, buffer5);
                    GpuBuffer buffer10 = RecoveredType274.operation2635();
                    if (buffer10 != null) {
                        value9.setUniform(TEXT_SPLITPARAMS_2, buffer10);
                    }
                    value9.setVertexBuffer(0, buffer4);
                    value9.setIndexBuffer(buffer8, buffer27.getIndexType());
                    value9.drawIndexed(0, 0, 6, 1);
                } catch (Throwable exception22) {
                    if (value9 != null) {
                        try {
                            value9.close();
                        } catch (Throwable exception19) {
                            exception22.addSuppressed(exception19);
                        }
                    }
                    throw exception22;
                }
                if (value9 != null) {
                    value9.close();
                }
            } finally {
                buffer5.close();
            }
        }
    }

    private int operation1644(int intValue1_6) {
        int intValue2_7 = this.field4104.size();
        if (this.field4107.length < intValue2_7) {
            this.field4107 = new int[intValue2_7];
            this.field4108 = new int[intValue2_7];
            this.field4109 = new int[intValue2_7];
            this.field4110 = new int[intValue2_7];
        }
        float floatValue3_3 = field4126;
        for (int index4 = 0; index4 < intValue2_7; index4++) {
            floatValue3_3 = Math.max(floatValue3_3, this.field4104.get(index4).glow().effectivePad());
        }
        int intValue13 = Math.max(8, Math.round(floatValue3_3 * 1.0F));
        int intValue5 = intValue13;
        int intValue6 = intValue13;
        int intValue7_3 = 0;
        for (int index8 = 0; index8 < intValue2_7; index8++) {
            RecoveredType266 value9_2 = this.field4104.get(index8).glow();
            float floatValue10_2 = value9_2.effectivePad();
            int index11_2 = Math.max(Math.round((value9_2.width() + floatValue10_2 * 2.0F) * 1.0F), 1);
            int index12 = Math.max(Math.round((value9_2.height() + floatValue10_2 * 2.0F) * 1.0F), 1);
            if (intValue5 + index11_2 + intValue13 > intValue1_6) {
                intValue5 = intValue13;
                intValue6 += intValue7_3 + intValue13;
                intValue7_3 = 0;
            }
            if (index11_2 + intValue13 * 2 <= intValue1_6 && intValue6 + index12 + intValue13 <= 2048) {
                this.field4107[index8] = intValue5;
                this.field4108[index8] = intValue6;
                this.field4109[index8] = index11_2;
                this.field4110[index8] = index12;
                intValue5 += index11_2 + intValue13;
                intValue7_3 = Math.max(intValue7_3, index12);
            } else {
                this.field4109[index8] = 0;
                this.field4110[index8] = 0;
            }
        }
        return intValue6 + intValue7_3 + intValue13;
    }

    private GpuBuffer operation1645() {
        if (this.field4112 != null && !this.field4112.isClosed() && this.field4112.size() >= field4144) {
            return this.field4112;
        } else {
            this.operation1641();
            try {
                this.field4112 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_PARAMS, 136, field4145);
                return this.field4112;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static void operation1646(ByteBuffer buffer0_3, int intValue1_7, float floatValue2_2, float floatValue3_2) {
        buffer0_3.putFloat(intValue1_7, floatValue2_2);
        buffer0_3.putFloat(intValue1_7 + 4, floatValue3_2);
        buffer0_3.putFloat(intValue1_7 + 8, 0.0F);
    }

    public boolean operation1647(RenderPipeline value1_6) {
        return value1_6 == field4091;
    }

    private ByteBuffer operation1648(int intValue1_8) {
        if (this.field4117 == null || this.field4117.capacity() < intValue1_8) {
            if (this.field4117 != null) {
                MemoryUtil.memFree(this.field4117);
            }
            this.field4117 = MemoryUtil.memAlloc(Math.max(intValue1_8, 64 * VertexFormats.POSITION.getVertexSize()));
        }
        this.field4117.clear();
        return this.field4117;
    }

    private SimpleFramebuffer operation1649(int intValue1_9, int intValue2_3, int intValue3_4) {
        while (this.field4100.size() <= intValue1_9) {
            this.field4100.add(null);
        }
        SimpleFramebuffer value4_5 = this.operation1637(this.field4100.get(intValue1_9), "deluxe_glow_blur_" + intValue1_9, intValue2_3, intValue3_4);
        this.field4100.set(intValue1_9, value4_5);
        return value4_5;
    }

    private RecoveredType115() {
    }

    private GpuBuffer operation1651(int intValue1_10) {
        if (this.field4115 == null || this.field4115.isClosed() || this.field4115.size() < intValue1_10) {
            if (this.field4115 != null) {
                this.field4115.close();
            }
            int intValue2_8 = Math.max(intValue1_10, 64 * VertexFormats.POSITION.getVertexSize());
            intValue2_8 = Integer.highestOneBit(intValue2_8 - 1) << 1;
            this.field4115 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_SRC_QUADS, 40, intValue2_8);
        }
        return this.field4115;
    }

    @Override
    public void close() {
        this.field4105.clear();
        this.field4111 = null;
        this.field4102 = 0;
        this.operation1641();
        this.operation1668();
        if (this.field4114 != null) {
            this.field4114.close();
            this.field4114 = null;
        }
        if (this.field4115 != null) {
            this.field4115.close();
            this.field4115 = null;
        }
        if (this.field4116 != null) {
            this.field4116.close();
            this.field4116 = null;
        }
        if (this.field4117 != null) {
            MemoryUtil.memFree(this.field4117);
            this.field4117 = null;
        }
        if (this.field4118 != null) {
            MemoryUtil.memFree(this.field4118);
            this.field4118 = null;
        }
        for (SimpleFramebuffer value2_9 : this.field4099) {
            if (value2_9 != null) {
                value2_9.delete();
            }
        }
        for (SimpleFramebuffer value5_2 : this.field4100) {
            if (value5_2 != null) {
                value5_2.delete();
            }
        }
        for (SimpleFramebuffer value6_2 : this.field4101) {
            if (value6_2 != null) {
                value6_2.delete();
            }
        }
        this.field4099.clear();
        this.field4100.clear();
        this.field4101.clear();
        operation1642(this.field4097);
        operation1642(this.field4098);
    }

    public void operation1652() {
        if (!this.field4104.isEmpty()) {
            MinecraftClient client1 = MinecraftClient.getInstance();
            if (client1 != null && client1.getWindow() != null) {
                int intValue2_9 = this.operation1644(2048);
                short value3_4 = 2048;
                int intValue4_4 = Math.max(256, Math.min(2048, (intValue2_9 + 256 - 1) / 256 * 256));
                long longValue5 = System.nanoTime();
                if (intValue4_4 >= this.field4102) {
                    this.field4102 = intValue4_4;
                    this.field4103 = longValue5;
                } else if (longValue5 - this.field4103 > field4122) {
                    this.field4102 = intValue4_4;
                    this.field4103 = longValue5;
                }
                int intValue7_4 = this.field4102;
                SimpleFramebuffer value8 = this.operation1638(0, value3_4, intValue7_4);
                SimpleFramebuffer value9_3 = this.operation1649(0, value3_4, intValue7_4);
                SimpleFramebuffer value10 = this.operation1634(0, value3_4, intValue7_4);
                if (value8 != null && value9_3 != null && value10 != null) {
                    GpuSampler value11_2 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
                    this.operation1660(value8);
                    float floatValue12_2 = 0.0F;
                    for (int index13 = 0; index13 < this.field4104.size(); index13++) {
                        floatValue12_2 = Math.max(floatValue12_2, this.field4104.get(index13).glow().blurRadius());
                    }
                    this.operation1661(value8, value3_4, intValue7_4);
                    byte byteValue22 = 3;
                    float floatValue14_2 = operation1621(floatValue12_2 / field4123, field4124, field4125) * 1.0F;
                    this.operation1659(0, value3_4, intValue7_4, byteValue22);
                    SimpleFramebuffer[] value15 = this.field4097.get(0);
                    SimpleFramebuffer[] value16 = this.field4098.get(0);
                    GpuTextureView value17 = value8.getColorAttachmentView();
                    int intValue18 = value8.textureWidth;
                    int intValue19 = value8.textureHeight;
                    for (int index20 = 0; index20 < byteValue22; index20++) {
                        this.operation1656(field4094, value17, intValue18, intValue19, value15[index20], floatValue14_2, 0.0F, 0.0F, 1.0F, 1.0F, value11_2);
                        value17 = value15[index20].getColorAttachmentView();
                        intValue18 = value15[index20].textureWidth;
                        intValue19 = value15[index20].textureHeight;
                    }
                    for (int index23 = byteValue22 - 2; index23 >= 0; index23--) {
                        this.operation1656(field4095, value17, intValue18, intValue19, value16[index23], floatValue14_2, 0.0F, 0.0F, 1.0F, 1.0F, value11_2);
                        value17 = value16[index23].getColorAttachmentView();
                        intValue18 = value16[index23].textureWidth;
                        intValue19 = value16[index23].textureHeight;
                    }
                    this.operation1656(field4095, value17, intValue18, intValue19, value9_3, floatValue14_2, 0.0F, 0.0F, 1.0F, 1.0F, value11_2);
                    this.operation1664(value9_3, value8, value10, value11_2);
                    TextureSetup set24 = TextureSetup.of(value10.getColorAttachmentView(), value11_2);
                    for (int index21 = 0; index21 < this.field4104.size(); index21++) {
                        this.field4104.get(index21).capture().field13577 = set24;
                    }
                    this.field4104.clear();
                } else {
                    this.field4104.clear();
                }
            } else {
                this.field4104.clear();
            }
        }
    }

    private GpuBuffer operation1654() {
        if (this.field4113 != null && !this.field4113.isClosed() && this.field4113.size() >= field4146) {
            return this.field4113;
        } else {
            this.operation1668();
            try {
                this.field4113 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_KAWASE_PARAMS, 136, field4147);
                return this.field4113;
            } catch (RuntimeException exception2_2) {
                return null;
            }
        }
    }

    private void operation1656(RenderPipeline value1_7, GpuTextureView value2_6, int intValue3_5, int intValue4_2, SimpleFramebuffer value5, float floatValue6_2, float floatValue7, float floatValue8, float floatValue9, float floatValue10, GpuSampler value11) {
        if (value2_6 != null && value5 != null) {
            GpuBuffer buffer12 = this.operation1631();
            if (buffer12 != null) {
                GpuBuffer buffer13 = this.operation1654();
                if (buffer13 != null) {
                    CommandEncoder value14 = RenderSystem.getDevice().createCommandEncoder();
                    ShapeIndexBuffer buffer15 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                    GpuBuffer buffer16 = buffer15.getIndexBuffer(6);
                    MemoryStack value17_2 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer18 = value17_2.calloc(48);
                        buffer18.putFloat(0, floatValue7);
                        buffer18.putFloat(4, floatValue8);
                        buffer18.putFloat(8, floatValue9);
                        buffer18.putFloat(12, floatValue10);
                        buffer18.putFloat(16, floatValue6_2 / Math.max(intValue3_5, 1));
                        buffer18.putFloat(20, floatValue6_2 / Math.max(intValue4_2, 1));
                        buffer18.putFloat(32, 0.0F);
                        buffer18.putFloat(36, 0.0F);
                        buffer18.putFloat(40, 0.0F);
                        buffer18.putFloat(44, 0.0F);
                        buffer18.position(0);
                        value14.writeToBuffer(buffer13.slice(0L, field4131), buffer18);
                    } catch (Throwable exception23) {
                        if (value17_2 != null) {
                            try {
                                value17_2.close();
                            } catch (Throwable exception21_2) {
                                exception23.addSuppressed(exception21_2);
                            }
                        }
                        throw exception23;
                    }
                    if (value17_2 != null) {
                        value17_2.close();
                    }
                    RenderPass value24 = value14.createRenderPass(() -> TEXT_DELUXE_GLOW_KAWASE, value5.getColorAttachmentView(), OptionalInt.of(0), null, OptionalDouble.empty());
                    try {
                        value24.setPipeline(value1_7);
                        value24.bindTexture(TEXT_SAMPLER0, value2_6, value11);
                        value24.setUniform(TEXT_KAWASEPARAMS, buffer13);
                        value24.setVertexBuffer(0, buffer12);
                        value24.setIndexBuffer(buffer16, buffer15.getIndexType());
                        value24.drawIndexed(0, 0, 6, 1);
                    } catch (Throwable exception22_2) {
                        if (value24 != null) {
                            try {
                                value24.close();
                            } catch (Throwable exception20_2) {
                                exception22_2.addSuppressed(exception20_2);
                            }
                        }
                        throw exception22_2;
                    }
                    if (value24 != null) {
                        value24.close();
                    }
                }
            }
        }
    }

    private ByteBuffer operation1657(MemoryStack value1_8) {
        int intValue2_10 = Math.max(1, this.field4105.size());
        int intValue3_10 = intValue2_10 * 5 * 4 * 4;
        ByteBuffer buffer4_2 = value1_8.calloc(intValue3_10);
        for (int index5 = 0; index5 < this.field4105.size(); index5++) {
            RecoveredType266 value6_3 = this.field4105.get(index5);
            RecoveredType218 value7 = index5 < this.field4106.size() ? this.field4106.get(index5) : null;
            float floatValue8_2 = value7 != null ? value7.field13572 : 0.0F;
            float floatValue9_3 = value7 != null ? value7.field13573 : 0.0F;
            float floatValue10_3 = value7 != null ? value7.field13574 : 1.0F;
            float floatValue11 = value7 != null ? value7.field13575 : 1.0F;
            operation1630(buffer4_2, index5, value6_3, floatValue8_2, floatValue9_3, floatValue10_3, floatValue11);
        }
        buffer4_2.position(0);
        return buffer4_2;
    }

    private void operation1659(int intValue1_11, int intValue2_4, int intValue3_6, int intValue4_3) {
        while (this.field4097.size() <= intValue1_11) {
            this.field4097.add(new SimpleFramebuffer[4]);
            this.field4098.add(new SimpleFramebuffer[4]);
        }
        SimpleFramebuffer[] value5_3 = this.field4097.get(intValue1_11);
        SimpleFramebuffer[] value6_4 = this.field4098.get(intValue1_11);
        int intValue7_5 = Math.max(intValue2_4, 1);
        int intValue8_3 = Math.max(intValue3_6, 1);
        for (int index9 = 0; index9 < intValue4_3; index9++) {
            value5_3[index9] = this.operation1637(value5_3[index9], "deluxe_glow_down_" + intValue1_11 + "_" + index9, intValue7_5, intValue8_3);
            if (index9 < intValue4_3 - 1) {
                value6_4[index9] = this.operation1637(value6_4[index9], "deluxe_glow_up_" + intValue1_11 + "_" + index9, intValue7_5, intValue8_3);
            }
            intValue7_5 = Math.max(intValue7_5 / 2, 1);
            intValue8_3 = Math.max(intValue8_3 / 2, 1);
        }
    }

    private void operation1660(SimpleFramebuffer value1_9) {
        if (value1_9 != null) {
            CommandEncoder value2_10 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass value3_5 = value2_10.createRenderPass(() -> TEXT_DELUXE_GLOW_CLEAR, value1_9.getColorAttachmentView(), OptionalInt.of(0), null, OptionalDouble.empty());
            if (value3_5 != null) {
                value3_5.close();
            }
        }
    }

    private void operation1661(SimpleFramebuffer value1_10, int intValue2_5, int intValue3_7) {
        int intValue4_5 = this.field4104.size();
        if (value1_10 != null && intValue4_5 != 0) {
            int intValue5_2 = Math.max(1, RenderSystem.getDevice().getUniformOffsetAlignment());
            int intValue6_2 = (1248 + intValue5_2 - 1) / intValue5_2 * intValue5_2;
            int intValue7_6 = 4 * VertexFormats.POSITION.getVertexSize();
            ByteBuffer buffer8_2 = this.operation1648(intValue4_5 * intValue7_6);
            ByteBuffer buffer9 = this.operation1670(intValue4_5 * intValue6_2);
            int intValue10 = 0;
            for (int index11_3 = 0; index11_3 < intValue4_5; index11_3++) {
                RecoveredType115.NestedType503 value12 = this.field4104.get(index11_3);
                RecoveredType218 value13 = value12.capture();
                if (this.field4109[index11_3] > 0 && this.field4110[index11_3] > 0) {
                    RecoveredType266 value14_2 = value12.glow();
                    int index15 = this.field4107[index11_3];
                    int index16 = this.field4108[index11_3];
                    float floatValue17_2 = value14_2.effectivePad();
                    float floatValue18 = Math.min((value14_2.width() + floatValue17_2 * 2.0F) * 1.0F, (float) this.field4109[index11_3]);
                    float floatValue19 = Math.min((value14_2.height() + floatValue17_2 * 2.0F) * 1.0F, (float) this.field4110[index11_3]);
                    value13.field13572 = (float) index15 / intValue2_5;
                    value13.field13573 = (float) index16 / intValue3_7;
                    value13.field13574 = Math.max(floatValue18 / intValue2_5, field4127);
                    value13.field13575 = Math.max(floatValue19 / intValue3_7, field4128);
                    float floatValue20 = (float) index15 / intValue2_5 * 2.0F - 1.0F;
                    float floatValue21 = (float) index16 / intValue3_7 * 2.0F - 1.0F;
                    float floatValue22 = (index15 + floatValue18) / intValue2_5 * 2.0F - 1.0F;
                    float floatValue23 = (index16 + floatValue19) / intValue3_7 * 2.0F - 1.0F;
                    int index24 = intValue10 * intValue7_6;
                    operation1646(buffer8_2, index24, floatValue20, floatValue21);
                    operation1646(buffer8_2, index24 + 12, floatValue20, floatValue23);
                    operation1646(buffer8_2, index24 + 24, floatValue22, floatValue23);
                    operation1646(buffer8_2, index24 + 36, floatValue22, floatValue21);
                    ByteBuffer buffer25 = buffer9.slice(intValue10 * intValue6_2, 1248).order(buffer9.order());
                    MemoryUtil.memSet(MemoryUtil.memAddress(buffer25), 0, field4129);
                    operation1630(buffer25, 0, value14_2, 0.0F, 0.0F, 1.0F, 1.0F);
                    buffer25.putFloat(48, value14_2.splitIndex());
                    operation1625(buffer25, value14_2);
                    operation1669(buffer25);
                    intValue10++;
                } else {
                    value13.field13572 = 0.0F;
                    value13.field13573 = 0.0F;
                    value13.field13574 = 0.0F;
                    value13.field13575 = 0.0F;
                }
            }
            if (intValue10 != 0) {
                int intValue29 = intValue10 * intValue7_6;
                int intValue30 = intValue10 * intValue6_2;
                try {
                    CommandEncoder value31 = RenderSystem.getDevice().createCommandEncoder();
                    GpuBuffer buffer32 = this.operation1651(intValue29);
                    GpuBuffer buffer33 = this.operation1627(intValue30);
                    buffer8_2.position(0).limit(intValue29);
                    value31.writeToBuffer(buffer32.slice(0L, intValue29), buffer8_2);
                    buffer9.position(0).limit(intValue30);
                    value31.writeToBuffer(buffer33.slice(0L, intValue30), buffer9);
                    buffer8_2.clear();
                    buffer9.clear();
                    ShapeIndexBuffer buffer34 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                    GpuBuffer buffer35 = buffer34.getIndexBuffer(6 * intValue10);
                    RenderPass value36 = value31.createRenderPass(() -> TEXT_DELUXE_GLOW_SOURCE, value1_10.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value36.setPipeline(field4093);
                        GpuBuffer buffer37 = RecoveredType274.operation2635();
                        if (buffer37 != null) {
                            value36.setUniform(TEXT_SPLITPARAMS, buffer37);
                        }
                        value36.setVertexBuffer(0, buffer32);
                        value36.setIndexBuffer(buffer35, buffer34.getIndexType());
                        for (int index38 = 0; index38 < intValue10; index38++) {
                            value36.setUniform(TEXT_GLOWPARAMSARRAY_2, buffer33.slice((long) index38 * intValue6_2, field4130));
                            value36.drawIndexed(0, index38 * 6, 6, 1);
                        }
                    } catch (Throwable exception27) {
                        if (value36 != null) {
                            try {
                                value36.close();
                            } catch (Throwable exception26) {
                                exception27.addSuppressed(exception26);
                            }
                        }
                        throw exception27;
                    }
                    if (value36 != null) {
                        value36.close();
                    }
                } catch (RuntimeException exception28) {
                    buffer8_2.clear();
                    buffer9.clear();
                }
            }
        }
    }

    private GpuBuffer operation1662() {
        if (!this.field4119 && this.field4112 != null) {
            return this.field4112;
        } else {
            this.operation1665();
            if (!this.field4119 && this.field4112 != null) {
                return this.field4112;
            } else {
                this.operation1641();
                MemoryStack value1_12 = MemoryStack.stackPush();
                GpuBuffer buffer3;
                try {
                    ByteBuffer buffer2_3 = this.operation1657(value1_12);
                    this.field4112 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_GLOW_PARAMS_2, 128, buffer2_3);
                    this.field4119 = false;
                    buffer3 = this.field4112;
                } catch (Throwable exception5_3) {
                    if (value1_12 != null) {
                        try {
                            value1_12.close();
                        } catch (Throwable exception4) {
                            exception5_3.addSuppressed(exception4);
                        }
                    }
                    throw exception5_3;
                }
                if (value1_12 != null) {
                    value1_12.close();
                }
                return buffer3;
            }
        }
    }

    private void operation1664(SimpleFramebuffer value1_11, SimpleFramebuffer value2_7, SimpleFramebuffer value3_2, GpuSampler value4) {
        if (value1_11 != null && value2_7 != null && value3_2 != null) {
            GpuBuffer buffer5_2 = this.operation1631();
            GpuBuffer buffer6 = this.operation1654();
            if (buffer5_2 != null && buffer6 != null) {
                CommandEncoder value7_2 = RenderSystem.getDevice().createCommandEncoder();
                ShapeIndexBuffer buffer8_3 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
                GpuBuffer buffer9_2 = buffer8_3.getIndexBuffer(6);
                MemoryStack value10_2 = MemoryStack.stackPush();
                try {
                    ByteBuffer buffer11 = value10_2.calloc(48);
                    buffer11.putFloat(0, 0.0F);
                    buffer11.putFloat(4, 0.0F);
                    buffer11.putFloat(8, 1.0F);
                    buffer11.putFloat(12, 1.0F);
                    buffer11.position(0);
                    value7_2.writeToBuffer(buffer6.slice(0L, field4132), buffer11);
                } catch (Throwable exception16) {
                    if (value10_2 != null) {
                        try {
                            value10_2.close();
                        } catch (Throwable exception14) {
                            exception16.addSuppressed(exception14);
                        }
                    }
                    throw exception16;
                }
                if (value10_2 != null) {
                    value10_2.close();
                }
                RenderPass value17_3 = value7_2.createRenderPass(() -> TEXT_DELUXE_GLOW_CUTOUT, value3_2.getColorAttachmentView(), OptionalInt.of(0), null, OptionalDouble.empty());
                try {
                    value17_3.setPipeline(field4096);
                    value17_3.bindTexture(TEXT_SAMPLER0_2, value1_11.getColorAttachmentView(), value4);
                    value17_3.bindTexture(TEXT_SAMPLER1, value2_7.getColorAttachmentView(), value4);
                    value17_3.setUniform(TEXT_KAWASEPARAMS_2, buffer6);
                    value17_3.setVertexBuffer(0, buffer5_2);
                    value17_3.setIndexBuffer(buffer9_2, buffer8_3.getIndexType());
                    value17_3.drawIndexed(0, 0, 6, 1);
                } catch (Throwable exception15) {
                    if (value17_3 != null) {
                        try {
                            value17_3.close();
                        } catch (Throwable exception13) {
                            exception15.addSuppressed(exception13);
                        }
                    }
                    throw exception15;
                }
                if (value17_3 != null) {
                    value17_3.close();
                }
            }
        }
    }

    public void operation1665() {
        if (!this.field4105.isEmpty() && this.field4119) {
            GpuBuffer buffer1_3 = this.operation1645();
            if (buffer1_3 != null) {
                try {
                    MemoryStack value2_11 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3_2 = this.operation1657(value2_11);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1_3.slice(0L, buffer3_2.remaining()), buffer3_2);
                        this.field4119 = false;
                    } catch (Throwable exception6_2) {
                        if (value2_11 != null) {
                            try {
                                value2_11.close();
                            } catch (Throwable exception5_4) {
                                exception6_2.addSuppressed(exception5_4);
                            }
                        }
                        throw exception6_2;
                    }
                    if (value2_11 != null) {
                        value2_11.close();
                    }
                } catch (RuntimeException exception7_2) {
                    this.field4119 = true;
                }
            }
        }
    }

    private void operation1668() {
        if (this.field4113 != null) {
            this.field4113.close();
            this.field4113 = null;
        }
    }

    private static void operation1669(ByteBuffer buffer0_4) {
        short value1_13 = 1120;
        int intValue2_11 = Math.max(1, Math.min(RecoveredType133.getField4486(), 6));
        int[] intValue3_11 = RecoveredType133.getField4485();
        buffer0_4.putFloat(value1_13, intValue2_11);
        buffer0_4.putFloat(value1_13 + 4, RecoveredType133.getField4487());
        buffer0_4.putFloat(value1_13 + 8, RecoveredType133.getField4489());
        buffer0_4.putFloat(value1_13 + 12, RecoveredType246.operation4694());
        int intValue4_6 = value1_13 + 112;
        buffer0_4.putFloat(intValue4_6, RecoveredType133.getField4490());
        buffer0_4.putFloat(intValue4_6 + 4, RecoveredType133.getField4492());
        for (int index5_2 = 0; index5_2 < intValue2_11 && index5_2 < intValue3_11.length; index5_2++) {
            int index6 = intValue3_11[index5_2] & field4139;
            int index7 = value1_13 + (1 + index5_2) * 4 * 4;
            buffer0_4.putFloat(index7, (index6 >>> 16 & 0xFF) / field4140);
            buffer0_4.putFloat(index7 + 4, (index6 >>> 8 & 0xFF) / field4141);
            buffer0_4.putFloat(index7 + 8, (index6 & 0xFF) / field4142);
            buffer0_4.putFloat(index7 + 12, 1.0F);
        }
    }

    private ByteBuffer operation1670(int intValue1_12) {
        if (this.field4118 == null || this.field4118.capacity() < intValue1_12) {
            if (this.field4118 != null) {
                MemoryUtil.memFree(this.field4118);
            }
            this.field4118 = MemoryUtil.memAlloc(intValue1_12);
        }
        this.field4118.clear();
        return this.field4118;
    }

    private BuiltBuffer operation1671(BufferAllocator buffer1) {
        BufferBuilder buffer2_4 = new BufferBuilder(buffer1, DrawMode.QUADS, VertexFormats.POSITION);
        buffer2_4.vertex(field4148, field4149, 0.0F);
        buffer2_4.vertex(field4150, 1.0F, 0.0F);
        buffer2_4.vertex(1.0F, 1.0F, 0.0F);
        buffer2_4.vertex(1.0F, field4151, 0.0F);
        return buffer2_4.end();
    }

    private record NestedType503(RecoveredType266 glow, RecoveredType218 capture, Matrix3x2f pose) {
    }
}
