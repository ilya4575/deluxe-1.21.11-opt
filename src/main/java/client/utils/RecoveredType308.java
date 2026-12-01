package client.utils;

import client.DeluxeClient;
import client.modules.render.Tags;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType308 {

    private static RecoveredType308 field16908;

    private static final RenderPipeline field16909 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType308.field16977)).withVertexShader(DeluxeClient.operation994(RecoveredType308.field16978)).withFragmentShader(DeluxeClient.operation994(RecoveredType308.field16979)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType308.TEXT_SAMPLER0_4).withSampler(RecoveredType308.TEXT_SAMPLER1_2).withUniform(RecoveredType308.TEXT_PLAYEROUTLINEPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field16910 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType308.field16980)).withVertexShader(DeluxeClient.operation994(RecoveredType308.field16981)).withFragmentShader(DeluxeClient.operation994(RecoveredType308.field16982)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType308.TEXT_SAMPLER0_5).withUniform(RecoveredType308.TEXT_PLAYEROUTLINEPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field16911 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType308.field16983)).withVertexShader(DeluxeClient.operation994(RecoveredType308.field16984)).withFragmentShader(DeluxeClient.operation994(RecoveredType308.field16985)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withUniform(RecoveredType308.TEXT_HITBOXMASKPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field16912 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType308.field16986)).withVertexShader(DeluxeClient.operation994(RecoveredType308.field16987)).withFragmentShader(DeluxeClient.operation994(RecoveredType308.field16988)).withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType308.TEXT_SAMPLER0_6).withUniform(RecoveredType308.TEXT_HITBOXMASKPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    private static final int[][] field16913 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };

    private static final double field16914 = 2.5;

    private static final double field16915 = 2.0;

    private static final int field16916 = 50;

    private static final int field16917 = 100;

    private SimpleFramebuffer field16918;

    private GpuBuffer field16919;

    private GpuBuffer field16920;

    private GpuBuffer field16921;

    private GpuBuffer field16922;

    private GpuBuffer field16923;

    private BufferAllocator field16924;

    private BufferAllocator field16925;

    private final ArrayList<Box> field16926 = new ArrayList<>();

    private final Matrix4f field16927 = new Matrix4f();

    private final Vector4f field16928 = new Vector4f();

    private boolean field16929;

    private boolean field16930;

    private float field16931;

    private float field16932;

    private float field16933;

    private float field16934;

    private boolean field16935;

    private float field16936;

    private float field16937;

    private float field16938;

    private float field16939;

    private static final long field16940 = 80L;

    private static final long field16941 = 80L;

    private static final String TEXT_HITBOXMASKPARAMS = "HitboxMaskParams";

    private static final long field16942 = 80L;

    private static final long field16943 = 80L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_HITBOXMASKPARAMS_2 = "HitboxMaskParams";

    private static final float field16944 = 0.05F;

    private static final double field16945 = 2.5;

    private static final double field16946 = 2.5;

    private static final double field16947 = 2.0;

    private static final double field16948 = 2.0;

    private static final double field16949 = 2.5;

    private static final double field16950 = 2.5;

    private static final float field16951 = 0.05F;

    private static final float field16952 = 4.0F;

    private static final float field16953 = -4.0F;

    private static final float field16954 = 4.0F;

    private static final float field16955 = -4.0F;

    private static final float field16956 = 4.0F;

    private static final float field16957 = -4.0F;

    private static final float field16958 = 4.0F;

    private static final float field16959 = -4.0F;

    private static final float field16960 = 0.5F;

    private static final float field16961 = 0.5F;

    private static final float field16962 = 0.5F;

    private static final float field16963 = 0.5F;

    private static final float field16964 = 0.5F;

    private static final float field16965 = 0.5F;

    private static final float field16966 = 0.5F;

    private static final float field16967 = 0.5F;

    private static final float field16968 = -1.0F;

    private static final float field16969 = -1.0F;

    private static final float field16970 = -1.0F;

    private static final float field16971 = -1.0F;

    private static final long field16972 = 48L;

    private static final float field16973 = 255.0F;

    private static final float field16974 = 255.0F;

    private static final float field16975 = 255.0F;

    private static final long field16976 = 48L;

    private static final String TEXT_DELUXE_PLAYER_OUTLINE_BLUR = "deluxe_player_outline_blur";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_PLAYEROUTLINEPARAMS = "PlayerOutlineParams";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_PLAYEROUTLINEPARAMS_2 = "PlayerOutlineParams";

    private static final String TEXT_DELUXE_PLAYER_OUTLINE = "deluxe_player_outline";

    private static final String TEXT_DELUXE_PLAYER_OUTLINE_BLUR_2 = "deluxe_player_outline_blur";

    private static final String TEXT_DELUXE_PLAYER_OUTLINE_PARAMS = "deluxe_player_outline_params";

    private static final String TEXT_DELUXE_PLAYER_OUTLINE_QUAD = "deluxe_player_outline_quad";

    private static final String TEXT_DELUXE_COSMETIC_MASK = "deluxe_cosmetic_mask";

    private static final String TEXT_DELUXE_COSMETIC_MASK_MESH = "deluxe_cosmetic_mask_mesh";

    private static final String TEXT_DELUXE_HITBOX_MASK_PARAMS = "deluxe_hitbox_mask_params";

    private static final String TEXT_DELUXE_HITBOX_MASK = "deluxe_hitbox_mask";

    private static final String TEXT_DELUXE_HITBOX_MASK_MESH = "deluxe_hitbox_mask_mesh";

    private static final String TEXT_DELUXE_HITBOX_MASK_PARAMS_2 = "deluxe_hitbox_mask_params";

    private static final String field16977 = "pipeline/player_outline";

    private static final String field16978 = "core/player_outline";

    private static final String field16979 = "core/player_outline";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_PLAYEROUTLINEPARAMS_3 = "PlayerOutlineParams";

    private static final String field16980 = "pipeline/player_outline_blur";

    private static final String field16981 = "core/player_outline_blur";

    private static final String field16982 = "core/player_outline_blur";

    private static final String TEXT_SAMPLER0_5 = "Sampler0";

    private static final String TEXT_PLAYEROUTLINEPARAMS_4 = "PlayerOutlineParams";

    private static final String field16983 = "pipeline/hitbox_mask";

    private static final String field16984 = "core/hitbox_mask";

    private static final String field16985 = "core/hitbox_mask";

    private static final String TEXT_HITBOXMASKPARAMS_3 = "HitboxMaskParams";

    private static final String field16986 = "pipeline/cosmetic_mask";

    private static final String field16987 = "core/cosmetic_mask";

    private static final String field16988 = "core/cosmetic_mask";

    private static final String TEXT_SAMPLER0_6 = "Sampler0";

    private static final String TEXT_HITBOXMASKPARAMS_4 = "HitboxMaskParams";

    private void operation4961(float floatValue1, float floatValue2, float floatValue3) {
        if (!this.field16930) {
            this.field16928.set(floatValue1, floatValue2, floatValue3, 1.0F);
            this.field16927.transform(this.field16928);
            if (this.field16928.w <= field16944) {
                this.field16930 = true;
            } else {
                float floatValue4 = this.field16928.x / this.field16928.w;
                float floatValue5 = this.field16928.y / this.field16928.w;
                if (!this.field16929) {
                    this.field16931 = this.field16933 = floatValue4;
                    this.field16932 = this.field16934 = floatValue5;
                    this.field16929 = true;
                } else {
                    this.field16931 = Math.min(this.field16931, floatValue4);
                    this.field16933 = Math.max(this.field16933, floatValue4);
                    this.field16932 = Math.min(this.field16932, floatValue5);
                    this.field16934 = Math.max(this.field16934, floatValue5);
                }
            }
        }
    }

    public static RecoveredType308 getInstance() {
        if (field16908 == null) {
            field16908 = new RecoveredType308();
        }
        return field16908;
    }

    public void operation4963(Framebuffer value1, boolean flag2) {
        if (value1 != null && value1.getColorAttachmentView() != null && MinecraftClient.getInstance().world != null && MinecraftClient.getInstance().gameRenderer != null) {
            ArrayList list3 = this.field16926;
            list3.clear();
            for (Entity entity5 : MinecraftClient.getInstance().world.getEntities()) {
                if (entity5 instanceof AbstractClientPlayerEntity player6 && (player6 != MinecraftClient.getInstance().player || !MinecraftClient.getInstance().options.getPerspective().isFirstPerson()) && Tags.getInstance().operation520(player6)) {
                    list3.add(player6.getBoundingBox().offset(player6.getLerpedPos(MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false)).subtract(player6.getEntityPos()).subtract(MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos())));
                }
            }
            if (!list3.isEmpty()) {
                if (this.field16921 == null || this.field16921.isClosed()) {
                    this.field16921 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HITBOX_MASK_PARAMS_2, 136, field16940);
                }
                MemoryStack value22 = MemoryStack.stackPush();
                try {
                    ByteBuffer buffer24 = value22.calloc(80);
                    this.field16927.set(RecoveredType305.getField7903()).mul(RecoveredType305.getField7902()).get(0, buffer24);
                    buffer24.putFloat(64, 1.0F);
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16921.slice(0L, field16941), buffer24);
                } catch (Throwable exception20) {
                    if (value22 != null) {
                        try {
                            value22.close();
                        } catch (Throwable exception18) {
                            exception20.addSuppressed(exception18);
                        }
                    }
                    throw exception20;
                }
                if (value22 != null) {
                    value22.close();
                }
                if (this.field16924 == null) {
                    this.field16924 = new BufferAllocator(384 * VertexFormats.POSITION.getVertexSize());
                }
                CloseableBuffer buffer23 = this.field16924.getAllocated();
                if (buffer23 != null) {
                    buffer23.close();
                }
                BufferBuilder buffer25 = new BufferBuilder(this.field16924, DrawMode.QUADS, VertexFormats.POSITION);
                for (Box value7 : (Iterable<Box>) (Iterable<?>) (list3)) {
                    for (int[] index11 : field16913) {
                        for (int index15 : index11) {
                            buffer25.vertex((float) (index15 >> 2 == 0 ? value7.minX : value7.maxX), (float) ((index15 >> 1 & 1) == 0 ? value7.minY : value7.maxY), (float) ((index15 & 1) == 0 ? value7.minZ : value7.maxZ));
                        }
                    }
                }
                BuiltBuffer buffer27 = buffer25.end();
                try {
                    if (this.field16922 != null && !this.field16922.isClosed() && this.field16922.size() >= buffer27.getBuffer().remaining()) {
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16922.slice(0L, buffer27.getBuffer().remaining()), buffer27.getBuffer());
                    } else {
                        if (this.field16922 != null && !this.field16922.isClosed()) {
                            this.field16922.close();
                        }
                        this.field16922 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HITBOX_MASK_MESH, 40, buffer27.getBuffer());
                    }
                    RenderPass value28 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_HITBOX_MASK, value1.getColorAttachmentView(), flag2 ? OptionalInt.of(0) : OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value28.setPipeline(field16911);
                        value28.setUniform(TEXT_HITBOXMASKPARAMS, this.field16921);
                        value28.setVertexBuffer(0, this.field16922);
                        value28.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(list3.size() * 36), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value28.drawIndexed(0, 0, list3.size() * 36, 1);
                    } catch (Throwable exception19) {
                        if (value28 != null) {
                            try {
                                value28.close();
                            } catch (Throwable exception17) {
                                exception19.addSuppressed(exception17);
                            }
                        }
                        throw exception19;
                    }
                    if (value28 != null) {
                        value28.close();
                    }
                } catch (Throwable exception21) {
                    if (buffer27 != null) {
                        try {
                            buffer27.close();
                        } catch (Throwable exception16) {
                            exception21.addSuppressed(exception16);
                        }
                    }
                    throw exception21;
                }
                if (buffer27 != null) {
                    buffer27.close();
                }
            }
        }
    }

    private boolean operation4964() {
        MinecraftClient client1 = MinecraftClient.getInstance();
        this.field16935 = this.field16930;
        if (this.field16935) {
            return true;
        } else {
            boolean flag2_2 = this.field16929;
            if (flag2_2) {
                this.field16936 = this.field16931;
                this.field16938 = this.field16933;
                this.field16937 = this.field16932;
                this.field16939 = this.field16934;
            }
            if (client1.world != null && client1.gameRenderer != null) {
                this.field16927.set(RecoveredType305.getField7903()).mul(RecoveredType305.getField7902());
                float floatValue3_2 = client1.getRenderTickCounter().getTickProgress(false);
                double doubleValue4 = client1.gameRenderer.getCamera().getCameraPos().x;
                double doubleValue6 = client1.gameRenderer.getCamera().getCameraPos().y;
                double doubleValue8 = client1.gameRenderer.getCamera().getCameraPos().z;
                for (Entity entity11 : client1.world.getEntities()) {
                    if (entity11 instanceof AbstractClientPlayerEntity player12 && (player12 != client1.player || !client1.options.getPerspective().isFirstPerson()) && Tags.getInstance().operation520(player12)) {
                        Box value13 = player12.getBoundingBox();
                        double doubleValue14 = player12.getLerpedPos(floatValue3_2).x - player12.getEntityPos().x - doubleValue4;
                        double doubleValue16 = player12.getLerpedPos(floatValue3_2).y - player12.getEntityPos().y - doubleValue6;
                        double doubleValue18 = player12.getLerpedPos(floatValue3_2).z - player12.getEntityPos().z - doubleValue8;
                        float floatValue20 = (float) (value13.minX + doubleValue14 - field16945);
                        float floatValue21 = (float) (value13.maxX + doubleValue14 + field16946);
                        float floatValue22 = (float) (value13.minY + doubleValue16 - field16947);
                        float floatValue23 = (float) (value13.maxY + doubleValue16 + field16948);
                        float floatValue24 = (float) (value13.minZ + doubleValue18 - field16949);
                        float floatValue25 = (float) (value13.maxZ + doubleValue18 + field16950);
                        for (int index26 = 0; index26 < 8; index26++) {
                            this.field16928.set((index26 & 4) == 0 ? floatValue20 : floatValue21, (index26 & 2) == 0 ? floatValue22 : floatValue23, (index26 & 1) == 0 ? floatValue24 : floatValue25, 1.0F);
                            this.field16927.transform(this.field16928);
                            if (this.field16928.w <= field16951) {
                                this.field16935 = true;
                                return true;
                            }
                            float floatValue27 = this.field16928.x / this.field16928.w;
                            float floatValue28 = this.field16928.y / this.field16928.w;
                            if (!flag2_2) {
                                this.field16936 = this.field16938 = floatValue27;
                                this.field16937 = this.field16939 = floatValue28;
                                flag2_2 = true;
                            } else {
                                this.field16936 = Math.min(this.field16936, floatValue27);
                                this.field16938 = Math.max(this.field16938, floatValue27);
                                this.field16937 = Math.min(this.field16937, floatValue28);
                                this.field16939 = Math.max(this.field16939, floatValue28);
                            }
                        }
                    }
                }
                return flag2_2;
            } else {
                this.field16935 = true;
                return true;
            }
        }
    }

    public void operation4966(Framebuffer value1_2) {
        int intValue2_3 = RecoveredType137.operation3740();
        this.field16929 = false;
        this.field16930 = false;
        if (intValue2_3 != 0 && value1_2 != null && value1_2.getColorAttachmentView() != null && Tags.getInstance().operation505()) {
            if (this.field16921 == null || this.field16921.isClosed()) {
                this.field16921 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HITBOX_MASK_PARAMS, 136, field16942);
            }
            MemoryStack value3 = MemoryStack.stackPush();
            try {
                ByteBuffer buffer4 = value3.calloc(80);
                this.field16927.set(RecoveredType305.getField7903()).mul(RecoveredType305.getField7902()).get(0, buffer4);
                buffer4.putFloat(64, 1.0F);
                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16921.slice(0L, field16943), buffer4);
            } catch (Throwable exception15) {
                if (value3 != null) {
                    try {
                        value3.close();
                    } catch (Throwable exception13) {
                        exception15.addSuppressed(exception13);
                    }
                }
                throw exception15;
            }
            if (value3 != null) {
                value3.close();
            }
            if (this.field16925 == null) {
                this.field16925 = new BufferAllocator(Math.max(256, intValue2_3) * 4 * VertexFormats.POSITION_TEXTURE.getVertexSize());
            }
            CloseableBuffer buffer17 = this.field16925.getAllocated();
            if (buffer17 != null) {
                buffer17.close();
            }
            BufferBuilder buffer18 = new BufferBuilder(this.field16925, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
            for (int index5 = 0; index5 < intValue2_3 * 4; index5++) {
                int index6 = index5 * 5;
                buffer18.vertex(RecoveredType137.operation3741(index6), RecoveredType137.operation3741(index6 + 1), RecoveredType137.operation3741(index6 + 2)).texture(RecoveredType137.operation3741(index6 + 3), RecoveredType137.operation3741(index6 + 4));
                this.operation4961(RecoveredType137.operation3741(index6), RecoveredType137.operation3741(index6 + 1), RecoveredType137.operation3741(index6 + 2));
            }
            BuiltBuffer buffer19 = buffer18.end();
            try {
                if (this.field16923 != null && !this.field16923.isClosed() && this.field16923.size() >= buffer19.getBuffer().remaining()) {
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16923.slice(0L, buffer19.getBuffer().remaining()), buffer19.getBuffer());
                } else {
                    if (this.field16923 != null && !this.field16923.isClosed()) {
                        this.field16923.close();
                    }
                    this.field16923 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_COSMETIC_MASK_MESH, 40, buffer19.getBuffer());
                }
                for (int index20 = 0; index20 < RecoveredType137.operation3748(); index20++) {
                    if (RecoveredType137.operation3743(index20) != 0) {
                        GpuTextureView value7_2 = MinecraftClient.getInstance().getTextureManager().getTexture(RecoveredType137.operation3744(index20)).getGlTextureView();
                        if (value7_2 != null) {
                            RenderPass value8 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_COSMETIC_MASK, value1_2.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                            try {
                                value8.setPipeline(field16912);
                                value8.bindTexture(TEXT_SAMPLER0, value7_2, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                                value8.setUniform(TEXT_HITBOXMASKPARAMS_2, this.field16921);
                                value8.setVertexBuffer(0, this.field16923);
                                value8.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue2_3 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                                value8.drawIndexed(0, RecoveredType137.operation3742(index20) * 6, RecoveredType137.operation3743(index20) * 6, 1);
                            } catch (Throwable exception14) {
                                if (value8 != null) {
                                    try {
                                        value8.close();
                                    } catch (Throwable exception12) {
                                        exception14.addSuppressed(exception12);
                                    }
                                }
                                throw exception14;
                            }
                            if (value8 != null) {
                                value8.close();
                            }
                        }
                    }
                }
            } catch (Throwable exception16_2) {
                if (buffer19 != null) {
                    try {
                        buffer19.close();
                    } catch (Throwable exception11) {
                        exception16_2.addSuppressed(exception11);
                    }
                }
                throw exception16_2;
            }
            if (buffer19 != null) {
                buffer19.close();
            }
            RecoveredType137.operation3746();
        } else {
            RecoveredType137.operation3746();
        }
    }

    public void operation4967() {
        if (this.field16918 != null) {
            this.field16918.delete();
            this.field16918 = null;
        }
        if (this.field16924 != null) {
            this.field16924.close();
            this.field16924 = null;
        }
        if (this.field16925 != null) {
            this.field16925.close();
            this.field16925 = null;
        }
        this.field16926.clear();
        this.field16929 = false;
        this.field16930 = false;
        if (this.field16919 != null && !this.field16919.isClosed()) {
            this.field16919.close();
        }
        this.field16919 = null;
        if (this.field16920 != null && !this.field16920.isClosed()) {
            this.field16920.close();
        }
        this.field16920 = null;
        if (this.field16921 != null && !this.field16921.isClosed()) {
            this.field16921.close();
        }
        this.field16921 = null;
        if (this.field16922 != null && !this.field16922.isClosed()) {
            this.field16922.close();
        }
        this.field16922 = null;
        if (this.field16923 != null && !this.field16923.isClosed()) {
            this.field16923.close();
        }
        this.field16923 = null;
        RecoveredType137.operation3746();
    }

    private RecoveredType308() {
    }

    private int[] operation4973(int intValue1, int intValue2, int intValue3) {
        if (this.field16935) {
            return new int[] { 0, 0, intValue2, intValue3 };
        } else {
            float floatValue4_2 = Math.max(Math.min(this.field16936, field16952), field16953);
            float floatValue5_2 = Math.max(Math.min(this.field16938, field16954), field16955);
            float floatValue6 = Math.max(Math.min(this.field16937, field16956), field16957);
            float floatValue7 = Math.max(Math.min(this.field16939, field16958), field16959);
            int intValue8 = Math.max(0, (int) Math.floor((floatValue4_2 * field16960 + field16961) * intValue2) - intValue1);
            int intValue9 = Math.min(intValue2, (int) Math.ceil((floatValue5_2 * field16962 + field16963) * intValue2) + intValue1);
            int intValue10 = Math.max(0, (int) Math.floor((floatValue6 * field16964 + field16965) * intValue3) - intValue1);
            int intValue11 = Math.min(intValue3, (int) Math.ceil((floatValue7 * field16966 + field16967) * intValue3) + intValue1);
            return intValue9 > intValue8 && intValue11 > intValue10 ? new int[] { intValue8, intValue10, intValue9 - intValue8, intValue11 - intValue10 } : null;
        }
    }

    public void operation4977(Framebuffer value1_3) {
        if (Tags.getInstance().operation505()) {
            Framebuffer value2 = MinecraftClient.getInstance().getFramebuffer();
            if (value2 != null && value2.getColorAttachmentView() != null && value1_3 != null && value1_3.getColorAttachmentView() != null) {
                if (value1_3.textureWidth == value2.textureWidth && value1_3.textureHeight == value2.textureHeight) {
                    this.field16935 = true;
                    this.field16929 = false;
                    this.field16930 = false;
                    int[] intValue3_2 = this.operation4973(50, value2.textureWidth, value2.textureHeight);
                    if (intValue3_2 != null) {
                        int[] intValue4 = this.operation4973(100, value2.textureWidth, value2.textureHeight);
                        if (intValue4 != null) {
                            if (this.field16919 == null || this.field16919.isClosed()) {
                                BufferAllocator buffer5 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                                try {
                                    BufferBuilder buffer6 = new BufferBuilder(buffer5, DrawMode.QUADS, VertexFormats.POSITION);
                                    buffer6.vertex(field16968, field16969, 0.0F);
                                    buffer6.vertex(field16970, 1.0F, 0.0F);
                                    buffer6.vertex(1.0F, 1.0F, 0.0F);
                                    buffer6.vertex(1.0F, field16971, 0.0F);
                                    BuiltBuffer buffer7 = buffer6.end();
                                    try {
                                        this.field16919 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_PLAYER_OUTLINE_QUAD, 32, buffer7.getBuffer());
                                    } catch (Throwable exception18_2) {
                                        if (buffer7 != null) {
                                            try {
                                                buffer7.close();
                                            } catch (Throwable exception14_2) {
                                                exception18_2.addSuppressed(exception14_2);
                                            }
                                        }
                                        throw exception18_2;
                                    }
                                    if (buffer7 != null) {
                                        buffer7.close();
                                    }
                                } catch (Throwable exception19_2) {
                                    try {
                                        buffer5.close();
                                    } catch (Throwable exception13_2) {
                                        exception19_2.addSuppressed(exception13_2);
                                    }
                                    throw exception19_2;
                                }
                                buffer5.close();
                            }
                            if (this.field16920 == null || this.field16920.isClosed()) {
                                this.field16920 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_PLAYER_OUTLINE_PARAMS, 136, field16972);
                            }
                            MemoryStack value20 = MemoryStack.stackPush();
                            try {
                                ByteBuffer buffer23_2 = value20.calloc(48);
                                buffer23_2.putFloat(0, (Tags.getInstance().operation517() >> 16 & 0xFF) / field16973);
                                buffer23_2.putFloat(4, (Tags.getInstance().operation517() >> 8 & 0xFF) / field16974);
                                buffer23_2.putFloat(8, (Tags.getInstance().operation517() & 0xFF) / field16975);
                                buffer23_2.putFloat(12, Tags.getInstance().field14.getValueRestored2128());
                                buffer23_2.putFloat(24, Tags.getInstance().field12.getValueRestored2128());
                                buffer23_2.putFloat(28, Tags.getInstance().field13.getValueRestored2128());
                                buffer23_2.putFloat(32, 1.0F / value2.textureWidth);
                                buffer23_2.putFloat(36, 1.0F / value2.textureHeight);
                                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field16920.slice(0L, field16976), buffer23_2);
                            } catch (Throwable exception17_2) {
                                if (value20 != null) {
                                    try {
                                        value20.close();
                                    } catch (Throwable exception12_2) {
                                        exception17_2.addSuppressed(exception12_2);
                                    }
                                }
                                throw exception17_2;
                            }
                            if (value20 != null) {
                                value20.close();
                            }
                            if (this.field16918 == null) {
                                this.field16918 = new SimpleFramebuffer(TEXT_DELUXE_PLAYER_OUTLINE_BLUR, value2.textureWidth, value2.textureHeight, false);
                            }
                            if (this.field16918.textureWidth != value2.textureWidth || this.field16918.textureHeight != value2.textureHeight) {
                                this.field16918.resize(value2.textureWidth, value2.textureHeight);
                            }
                            RenderPass value21 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_PLAYER_OUTLINE_BLUR_2, this.field16918.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                            try {
                                value21.setPipeline(field16910);
                                value21.bindTexture(TEXT_SAMPLER0_2, value1_3.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                                value21.setUniform(TEXT_PLAYEROUTLINEPARAMS, this.field16920);
                                this.operation4978(value21, intValue4);
                            } catch (Throwable exception16_3) {
                                if (value21 != null) {
                                    try {
                                        value21.close();
                                    } catch (Throwable exception11_2) {
                                        exception16_3.addSuppressed(exception11_2);
                                    }
                                }
                                throw exception16_3;
                            }
                            if (value21 != null) {
                                value21.close();
                            }
                            RenderPass value22_2 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_PLAYER_OUTLINE, value2.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                            try {
                                value22_2.setPipeline(field16909);
                                value22_2.bindTexture(TEXT_SAMPLER0_3, this.field16918.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                                value22_2.bindTexture(TEXT_SAMPLER1, value1_3.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                                value22_2.setUniform(TEXT_PLAYEROUTLINEPARAMS_2, this.field16920);
                                this.operation4978(value22_2, intValue3_2);
                            } catch (Throwable exception15_2) {
                                if (value22_2 != null) {
                                    try {
                                        value22_2.close();
                                    } catch (Throwable exception10) {
                                        exception15_2.addSuppressed(exception10);
                                    }
                                }
                                throw exception15_2;
                            }
                            if (value22_2 != null) {
                                value22_2.close();
                            }
                        }
                    }
                }
            }
        }
    }

    private void operation4978(RenderPass value1_4, int[] intValue2_2) {
        if (!this.field16935) {
            value1_4.enableScissor(intValue2_2[0], intValue2_2[1], intValue2_2[2], intValue2_2[3]);
        }
        value1_4.setVertexBuffer(0, this.field16919);
        value1_4.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
        value1_4.drawIndexed(0, 0, 6, 1);
    }
}
