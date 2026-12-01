package client.utils;

import client.DeluxeClient;
import client.modules.render.SwordAnimations;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType45 {

    private static RecoveredType45 field1810;

    private static final RenderPipeline field1811 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType45.field1831)).withVertexShader(DeluxeClient.operation994(RecoveredType45.field1832)).withFragmentShader(DeluxeClient.operation994(RecoveredType45.field1833)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType45.TEXT_SAMPLER0_3).withSampler(RecoveredType45.TEXT_SAMPLER1_2).withUniform(RecoveredType45.TEXT_HANDOUTLINEPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field1812 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType45.field1834)).withVertexShader(DeluxeClient.operation994(RecoveredType45.field1835)).withFragmentShader(DeluxeClient.operation994(RecoveredType45.field1836)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType45.TEXT_SAMPLER0_4).withUniform(RecoveredType45.TEXT_HANDOUTLINEPARAMS_4, UniformType.UNIFORM_BUFFER).build();

    private SimpleFramebuffer field1813;

    private SimpleFramebuffer field1814;

    private GpuTexture field1815;

    private GpuTextureView field1816;

    private SimpleFramebuffer field1817;

    private GpuBuffer field1818;

    private GpuBuffer field1819;

    private boolean field1820;

    private boolean field1821;

    private static final float field1822 = -1.0F;

    private static final float field1823 = -1.0F;

    private static final float field1824 = -1.0F;

    private static final float field1825 = -1.0F;

    private static final long field1826 = 48L;

    private static final float field1827 = 255.0F;

    private static final float field1828 = 255.0F;

    private static final float field1829 = 255.0F;

    private static final long field1830 = 48L;

    private static final String TEXT_DELUXE_HAND_OUTLINE_BLUR = "deluxe_hand_outline_blur";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_HANDOUTLINEPARAMS = "HandOutlineParams";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_HANDOUTLINEPARAMS_2 = "HandOutlineParams";

    private static final String TEXT_DELUXE_HAND_OUTLINE = "deluxe_hand_outline";

    private static final String TEXT_DELUXE_HAND_OUTLINE_BLUR_2 = "deluxe_hand_outline_blur";

    private static final String TEXT_DELUXE_HAND_OUTLINE_PARAMS = "deluxe_hand_outline_params";

    private static final String TEXT_DELUXE_HAND_OUTLINE_QUAD = "deluxe_hand_outline_quad";

    private static final String TEXT_DELUXE_HAND_DEPTH = "deluxe_hand_depth";

    private static final String field1831 = "pipeline/hand_outline";

    private static final String field1832 = "core/hand_outline";

    private static final String field1833 = "core/hand_outline";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_HANDOUTLINEPARAMS_3 = "HandOutlineParams";

    private static final String field1834 = "pipeline/hand_outline_blur";

    private static final String field1835 = "core/hand_outline_blur";

    private static final String field1836 = "core/hand_outline_blur";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String TEXT_HANDOUTLINEPARAMS_4 = "HandOutlineParams";

    public void operation1048() {
        this.field1820 = false;
        this.field1821 = false;
        if (this.field1813 != null) {
            this.field1813.delete();
            this.field1813 = null;
        }
        if (this.field1814 != null) {
            this.field1814.delete();
            this.field1814 = null;
        }
        this.operation1050();
        if (this.field1817 != null) {
            this.field1817.delete();
            this.field1817 = null;
        }
        if (this.field1818 != null && !this.field1818.isClosed()) {
            this.field1818.close();
        }
        this.field1818 = null;
        if (this.field1819 != null && !this.field1819.isClosed()) {
            this.field1819.close();
        }
        this.field1819 = null;
    }

    private SimpleFramebuffer operation1049(SimpleFramebuffer value1, String text2, int intValue3, int intValue4) {
        if (value1 == null) {
            return new SimpleFramebuffer(text2, intValue3, intValue4, false);
        } else {
            if (value1.textureWidth != intValue3 || value1.textureHeight != intValue4) {
                value1.resize(intValue3, intValue4);
            }
            return value1;
        }
    }

    private RecoveredType45() {
    }

    private void operation1050() {
        if (this.field1816 != null) {
            if (!this.field1816.isClosed()) {
                this.field1816.close();
            }
            this.field1816 = null;
        }
        if (this.field1815 != null) {
            if (!this.field1815.isClosed()) {
                this.field1815.close();
            }
            this.field1815 = null;
        }
    }

    public void operation1051() {
        if (this.field1820 && SwordAnimations.getInstance().operation752()) {
            Framebuffer value1_3 = MinecraftClient.getInstance().getFramebuffer();
            if (value1_3 != null && value1_3.getDepthAttachment() != null) {
                GpuTexture value2 = value1_3.getDepthAttachment();
                if (this.field1815 != null && (this.field1815.isClosed() || this.field1815.getWidth(0) != value1_3.textureWidth || this.field1815.getHeight(0) != value1_3.textureHeight || this.field1815.getFormat() != value2.getFormat())) {
                    this.operation1050();
                }
                if (this.field1815 == null) {
                    this.field1815 = RenderSystem.getDevice().createTexture(() -> TEXT_DELUXE_HAND_DEPTH, 15, value2.getFormat(), value1_3.textureWidth, value1_3.textureHeight, 1, 1);
                    this.field1816 = RenderSystem.getDevice().createTextureView(this.field1815);
                }
                RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(value2, this.field1815, 0, 0, 0, 0, 0, value1_3.textureWidth, value1_3.textureHeight);
                this.field1821 = true;
            }
        }
    }

    public void operation1052() {
        if (this.field1821) {
            this.field1821 = false;
            this.field1820 = false;
            if (SwordAnimations.getInstance().operation752()) {
                Framebuffer value1_4 = MinecraftClient.getInstance().getFramebuffer();
                if (value1_4 != null && value1_4.getColorAttachmentView() != null && this.field1815 != null && this.field1816 != null && !this.field1816.isClosed()) {
                    if (this.field1815.getWidth(0) == value1_4.textureWidth && this.field1815.getHeight(0) == value1_4.textureHeight) {
                        if (this.field1818 == null || this.field1818.isClosed()) {
                            BufferAllocator buffer2 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                            try {
                                BufferBuilder buffer3 = new BufferBuilder(buffer2, DrawMode.QUADS, VertexFormats.POSITION);
                                buffer3.vertex(field1822, field1823, 0.0F);
                                buffer3.vertex(field1824, 1.0F, 0.0F);
                                buffer3.vertex(1.0F, 1.0F, 0.0F);
                                buffer3.vertex(1.0F, field1825, 0.0F);
                                BuiltBuffer buffer4 = buffer3.end();
                                try {
                                    this.field1818 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HAND_OUTLINE_QUAD, 32, buffer4.getBuffer());
                                } catch (Throwable exception15) {
                                    if (buffer4 != null) {
                                        try {
                                            buffer4.close();
                                        } catch (Throwable exception11) {
                                            exception15.addSuppressed(exception11);
                                        }
                                    }
                                    throw exception15;
                                }
                                if (buffer4 != null) {
                                    buffer4.close();
                                }
                            } catch (Throwable exception16) {
                                try {
                                    buffer2.close();
                                } catch (Throwable exception10) {
                                    exception16.addSuppressed(exception10);
                                }
                                throw exception16;
                            }
                            buffer2.close();
                        }
                        if (this.field1819 == null || this.field1819.isClosed()) {
                            this.field1819 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HAND_OUTLINE_PARAMS, 136, field1826);
                        }
                        MemoryStack value17 = MemoryStack.stackPush();
                        try {
                            ByteBuffer buffer20 = value17.calloc(48);
                            buffer20.putFloat(0, (SwordAnimations.getInstance().operation750() >> 16 & 0xFF) / field1827);
                            buffer20.putFloat(4, (SwordAnimations.getInstance().operation750() >> 8 & 0xFF) / field1828);
                            buffer20.putFloat(8, (SwordAnimations.getInstance().operation750() & 0xFF) / field1829);
                            buffer20.putFloat(12, SwordAnimations.getInstance().field773.getValueRestored2128());
                            buffer20.putFloat(24, SwordAnimations.getInstance().field772.getValueRestored2128());
                            buffer20.putFloat(28, SwordAnimations.getInstance().field774.getValueRestored2128());
                            buffer20.putFloat(32, 1.0F / value1_4.textureWidth);
                            buffer20.putFloat(36, 1.0F / value1_4.textureHeight);
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field1819.slice(0L, field1830), buffer20);
                        } catch (Throwable exception14) {
                            if (value17 != null) {
                                try {
                                    value17.close();
                                } catch (Throwable exception9) {
                                    exception14.addSuppressed(exception9);
                                }
                            }
                            throw exception14;
                        }
                        if (value17 != null) {
                            value17.close();
                        }
                        this.field1817 = this.operation1049(this.field1817, TEXT_DELUXE_HAND_OUTLINE_BLUR, value1_4.textureWidth, value1_4.textureHeight);
                        RenderPass value18 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_HAND_OUTLINE_BLUR_2, this.field1817.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value18.setPipeline(field1812);
                            value18.bindTexture(TEXT_SAMPLER0, this.field1816, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            value18.setUniform(TEXT_HANDOUTLINEPARAMS, this.field1819);
                            this.operation1058(value18);
                        } catch (Throwable exception13) {
                            if (value18 != null) {
                                try {
                                    value18.close();
                                } catch (Throwable exception8) {
                                    exception13.addSuppressed(exception8);
                                }
                            }
                            throw exception13;
                        }
                        if (value18 != null) {
                            value18.close();
                        }
                        RenderPass value19 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_HAND_OUTLINE, value1_4.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value19.setPipeline(field1811);
                            value19.bindTexture(TEXT_SAMPLER0_2, this.field1817.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            value19.bindTexture(TEXT_SAMPLER1, this.field1816, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            value19.setUniform(TEXT_HANDOUTLINEPARAMS_2, this.field1819);
                            this.operation1058(value19);
                        } catch (Throwable exception12) {
                            if (value19 != null) {
                                try {
                                    value19.close();
                                } catch (Throwable exception7) {
                                    exception12.addSuppressed(exception7);
                                }
                            }
                            throw exception12;
                        }
                        if (value19 != null) {
                            value19.close();
                        }
                    }
                }
            }
        }
    }

    public static RecoveredType45 getInstance() {
        if (field1810 == null) {
            field1810 = new RecoveredType45();
        }
        return field1810;
    }

    public void operation1056() {
        if (!SwordAnimations.getInstance().operation752()) {
            this.operation1048();
        } else {
            Framebuffer value1_5 = MinecraftClient.getInstance().getFramebuffer();
            if (value1_5 != null && value1_5.getDepthAttachment() != null && value1_5.textureWidth > 0 && value1_5.textureHeight > 0) {
                this.field1820 = true;
            }
        }
    }

    private void operation1058(RenderPass value1_2) {
        value1_2.setVertexBuffer(0, this.field1818);
        value1_2.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
        value1_2.drawIndexed(0, 0, 6, 1);
    }
}
