package client.utils;

import client.DeluxeClient;
import client.modules.render.CustomWorld;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType52 implements MinecraftAccess {

    private static RecoveredType52 field1936;

    private static final int field1937 = 8000;

    private static final float field1938 = 40.0F;

    private static final float field1939 = 30.0F;

    private static final float field1940 = 40.0F;

    private static final RenderPipeline field1941 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType52.field1968)).withVertexShader(DeluxeClient.operation994(RecoveredType52.field1969)).withFragmentShader(DeluxeClient.operation994(RecoveredType52.field1970)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType52.TEXT_SAMPLER0_2).withUniform(RecoveredType52.TEXT_AMBIENTPARTICLESPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private static final long field1942 = 5000L;

    private GpuBuffer field1943;

    private GpuBuffer field1944;

    private long field1945;

    private static final float field1946 = 0.002F;

    private static final long field1947 = 5000L;

    private static final long field1948 = 1592639215L;

    private static final float field1949 = 40.0F;

    private static final float field1950 = 30.0F;

    private static final float field1951 = 40.0F;

    private static final long field1952 = 192L;

    private static final float field1953 = 4000.0F;

    private static final float field1954 = 22.0F;

    private static final long field1955 = 2000000L;

    private static final float field1956 = 1000.0F;

    private static final float field1957 = 0.09F;

    private static final float field1958 = 0.4F;

    private static final float field1959 = 1.6F;

    private static final float field1960 = 40.0F;

    private static final float field1961 = 30.0F;

    private static final float field1962 = 40.0F;

    private static final float field1963 = 255.0F;

    private static final float field1964 = 255.0F;

    private static final float field1965 = 255.0F;

    private static final float field1966 = 64.0F;

    private static final long field1967 = 192L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_AMBIENTPARTICLESPARAMS = "AmbientParticlesParams";

    private static final String TEXT_DELUXE_WORLD_RAIN = "deluxe_world_rain";

    private static final String TEXT_DELUXE_WORLD_RAIN_PARAMS = "deluxe_world_rain_params";

    private static final String TEXT_DELUXE_WORLD_RAIN_MESH = "deluxe_world_rain_mesh";

    private static final String field1968 = "pipeline/world_rain";

    private static final String field1969 = "core/ambient_particles";

    private static final String field1970 = "core/ambient_particles";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_AMBIENTPARTICLESPARAMS_2 = "AmbientParticlesParams";

    public void operation1119(Matrix4f value1, Matrix4f value2) {
        CustomWorld value3 = CustomWorld.getInstance();
        if (value3.isEnabled() && value3.field8123.isValueRestored1601() && DELUXE_CLIENT.world != null) {
            float floatValue4 = value3.field8124.isValueRestored1601() ? DELUXE_CLIENT.world.getRainGradient(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false)) : 1.0F;
            float floatValue5 = value3.field8125.getValueRestored2128() * floatValue4;
            if (floatValue5 <= field1946) {
                if (this.field1943 != null && System.currentTimeMillis() - this.field1945 > field1947) {
                    this.operation1124();
                }
            } else {
                Framebuffer value6 = DELUXE_CLIENT.getFramebuffer();
                if (value6 != null && value6.getColorAttachmentView() != null && value6.getDepthAttachmentView() != null && value6.textureWidth > 0 && value6.textureHeight > 0) {
                    RecoveredType284.operation4880();
                    if (RecoveredType284.getField16484() != null) {
                        if (this.field1943 == null || this.field1943.isClosed()) {
                            Random value7 = new Random(field1948);
                            BufferAllocator buffer8 = new BufferAllocator(32000 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
                            try {
                                BufferBuilder buffer9 = new BufferBuilder(buffer8, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                                for (int index10 = 0; index10 < 8000; index10++) {
                                    float floatValue11 = value7.nextFloat() * field1949;
                                    float floatValue12 = value7.nextFloat() * field1950;
                                    float floatValue13 = value7.nextFloat() * field1951;
                                    int index14 = 160 + value7.nextInt(96) << 24 | value7.nextInt(256) << 16 | value7.nextInt(256) << 8 | value7.nextInt(256);
                                    buffer9.vertex(floatValue11, floatValue12, floatValue13).texture(0.0F, 0.0F).color(index14);
                                    buffer9.vertex(floatValue11, floatValue12, floatValue13).texture(0.0F, 1.0F).color(index14);
                                    buffer9.vertex(floatValue11, floatValue12, floatValue13).texture(1.0F, 1.0F).color(index14);
                                    buffer9.vertex(floatValue11, floatValue12, floatValue13).texture(1.0F, 0.0F).color(index14);
                                }
                                BuiltBuffer buffer26 = buffer9.end();
                                try {
                                    this.field1943 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WORLD_RAIN_MESH, 32, buffer26.getBuffer());
                                } catch (Throwable exception21) {
                                    if (buffer26 != null) {
                                        try {
                                            buffer26.close();
                                        } catch (Throwable exception18) {
                                            exception21.addSuppressed(exception18);
                                        }
                                    }
                                    throw exception21;
                                }
                                if (buffer26 != null) {
                                    buffer26.close();
                                }
                            } catch (Throwable exception22) {
                                try {
                                    buffer8.close();
                                } catch (Throwable exception17) {
                                    exception22.addSuppressed(exception17);
                                }
                                throw exception22;
                            }
                            buffer8.close();
                        }
                        if (this.field1944 == null || this.field1944.isClosed()) {
                            this.field1944 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_WORLD_RAIN_PARAMS, 136, field1952);
                        }
                        int intValue23 = MathHelper.clamp(Math.round(field1953 * value3.field8126.getValueRestored2128()), 1, 8000);
                        int intValue24 = value3.field8133.isValueRestored1601() ? value3.field8134.getArgbRestored5027() : CustomWorld.operation2851();
                        float floatValue25 = field1954 * value3.field8127.getValueRestored2128();
                        boolean flag27 = value3.field8132.isValueRestored1601();
                        MemoryStack value28 = MemoryStack.stackPush();
                        try {
                            ByteBuffer buffer30 = value28.calloc(192);
                            new Matrix4f(value2).mul(value1).get(0, buffer30);
                            buffer30.putFloat(64, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                            buffer30.putFloat(68, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                            buffer30.putFloat(72, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                            buffer30.putFloat(76, (float) (System.currentTimeMillis() % field1955) / field1956);
                            buffer30.putFloat(80, value1.m00());
                            buffer30.putFloat(84, value1.m10());
                            buffer30.putFloat(88, value1.m20());
                            buffer30.putFloat(92, field1957);
                            buffer30.putFloat(96, value1.m01());
                            buffer30.putFloat(100, value1.m11());
                            buffer30.putFloat(104, value1.m21());
                            buffer30.putFloat(108, field1958);
                            buffer30.putFloat(112, field1959 * value3.field8127.getValueRestored2128());
                            buffer30.putFloat(116, -floatValue25);
                            buffer30.putFloat(120, 1.0F * value3.field8127.getValueRestored2128());
                            buffer30.putFloat(124, 0.0F);
                            buffer30.putFloat(128, field1960);
                            buffer30.putFloat(132, field1961);
                            buffer30.putFloat(136, field1962);
                            buffer30.putFloat(140, value3.field8128.getValueRestored2128());
                            buffer30.putFloat(144, (intValue24 >> 16 & 0xFF) / field1963);
                            buffer30.putFloat(148, (intValue24 >> 8 & 0xFF) / field1964);
                            buffer30.putFloat(152, (intValue24 & 0xFF) / field1965);
                            buffer30.putFloat(156, floatValue5);
                            buffer30.putFloat(160, RecoveredType284.field16479);
                            buffer30.putFloat(164, RecoveredType284.field16480);
                            buffer30.putFloat(168, RecoveredType284.field16481);
                            buffer30.putFloat(172, flag27 ? 1.0F : 0.0F);
                            buffer30.putFloat(176, field1966);
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field1944.slice(0L, field1967), buffer30);
                        } catch (Throwable exception20) {
                            if (value28 != null) {
                                try {
                                    value28.close();
                                } catch (Throwable exception16) {
                                    exception20.addSuppressed(exception16);
                                }
                            }
                            throw exception20;
                        }
                        if (value28 != null) {
                            value28.close();
                        }
                        RenderPass value29 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_WORLD_RAIN, value6.getColorAttachmentView(), OptionalInt.empty(), value6.getDepthAttachmentView(), OptionalDouble.empty());
                        try {
                            value29.setPipeline(field1941);
                            value29.bindTexture(TEXT_SAMPLER0, RecoveredType284.getField16484(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            value29.setUniform(TEXT_AMBIENTPARTICLESPARAMS, this.field1944);
                            value29.setVertexBuffer(0, this.field1943);
                            value29.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue23 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value29.drawIndexed(0, 0, intValue23 * 6, 1);
                        } catch (Throwable exception19) {
                            if (value29 != null) {
                                try {
                                    value29.close();
                                } catch (Throwable exception15) {
                                    exception19.addSuppressed(exception15);
                                }
                            }
                            throw exception19;
                        }
                        if (value29 != null) {
                            value29.close();
                        }
                        this.field1945 = System.currentTimeMillis();
                    }
                }
            }
        } else {
            this.operation1124();
        }
    }

    public static RecoveredType52 getInstance() {
        if (field1936 == null) {
            field1936 = new RecoveredType52();
        }
        return field1936;
    }

    private RecoveredType52() {
    }

    public void operation1124() {
        if (this.field1943 != null && !this.field1943.isClosed()) {
            this.field1943.close();
        }
        this.field1943 = null;
        if (this.field1944 != null && !this.field1944.isClosed()) {
            this.field1944.close();
        }
        this.field1944 = null;
    }
}
