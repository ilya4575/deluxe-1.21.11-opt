package client.modules.render;

import client.DeluxeClient;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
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
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import org.lwjgl.system.MemoryStack;

@ModuleInfo(name = "MotionBlur", description = "Смазывает картинку шлейфом из предыдущих кадров.", category = Category.RENDER)
public final class MotionBlur extends Module {

    private static MotionBlur field9610;

    private static final RenderPipeline field9611 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(MotionBlur.field9633)).withVertexShader(DeluxeClient.operation994(MotionBlur.field9634)).withFragmentShader(DeluxeClient.operation994(MotionBlur.field9635)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(MotionBlur.TEXT_SAMPLER0_2).withUniform(MotionBlur.TEXT_MOTIONBLURPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    public NumberSetting field9612;

    private SimpleFramebuffer field9613;

    private GpuBuffer field9614;

    private GpuBuffer field9615;

    private boolean field9616;

    private long field9617;

    private ClientWorld field9618;

    private static final String field9619 = "Сила";

    private static final String field9620 = "Насколько долго тянется шлейф за кадром.";

    private static final float field9621 = 10.0F;

    private static final float field9622 = 5.0F;

    private static final String TEXT_DELUXE_MOTION_BLUR_HISTORY = "deluxe_motion_blur_history";

    private static final float field9623 = -1.0F;

    private static final float field9624 = -1.0F;

    private static final float field9625 = -1.0F;

    private static final float field9626 = -1.0F;

    private static final long field9627 = 16L;

    private static final float field9628 = 100.0F;

    private static final float field9629 = 0.9F;

    private static final long field9630 = 100L;

    private static final double field9631 = 50.0;

    private static final long field9632 = 16L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_MOTIONBLURPARAMS = "MotionBlurParams";

    private static final String TEXT_DELUXE_MOTION_BLUR = "deluxe_motion_blur";

    private static final String TEXT_DELUXE_MOTION_BLUR_PARAMS = "deluxe_motion_blur_params";

    private static final String TEXT_DELUXE_MOTION_BLUR_QUAD = "deluxe_motion_blur_quad";

    private static final String field9633 = "pipeline/motion_blur";

    private static final String field9634 = "core/motion_blur";

    private static final String field9635 = "core/motion_blur";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_MOTIONBLURPARAMS_2 = "MotionBlurParams";

    private MotionBlur() {
        this.field9612 = this.addSetting(new NumberSetting(field9619, field9620).operation2122(1.0F, field9621).operation2121(1.0F).operation2114(field9622));
    }

    @Override
    protected void onEnable() {
        this.field9616 = false;
    }

    private void operation3196() {
        if (DELUXE_CLIENT.world != null && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null && DELUXE_CLIENT.getFramebuffer().textureWidth > 0 && DELUXE_CLIENT.getFramebuffer().textureHeight > 0) {
            if (this.field9618 != DELUXE_CLIENT.world) {
                this.field9618 = DELUXE_CLIENT.world;
                this.field9616 = false;
            }
            if (this.field9613 == null) {
                this.field9613 = new SimpleFramebuffer(TEXT_DELUXE_MOTION_BLUR_HISTORY, DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight, false);
                this.field9616 = false;
            }
            if (this.field9613.textureWidth != DELUXE_CLIENT.getFramebuffer().textureWidth || this.field9613.textureHeight != DELUXE_CLIENT.getFramebuffer().textureHeight) {
                this.field9613.resize(DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight);
                this.field9616 = false;
            }
            if (this.field9616) {
                if (this.field9614 == null || this.field9614.isClosed()) {
                    BufferAllocator buffer1 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                    try {
                        BufferBuilder buffer2 = new BufferBuilder(buffer1, DrawMode.QUADS, VertexFormats.POSITION);
                        buffer2.vertex(field9623, field9624, 0.0F);
                        buffer2.vertex(field9625, 1.0F, 0.0F);
                        buffer2.vertex(1.0F, 1.0F, 0.0F);
                        buffer2.vertex(1.0F, field9626, 0.0F);
                        BuiltBuffer buffer3 = buffer2.end();
                        try {
                            this.field9614 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_MOTION_BLUR_QUAD, 32, buffer3.getBuffer());
                        } catch (Throwable exception12) {
                            if (buffer3 != null) {
                                try {
                                    buffer3.close();
                                } catch (Throwable exception9) {
                                    exception12.addSuppressed(exception9);
                                }
                            }
                            throw exception12;
                        }
                        if (buffer3 != null) {
                            buffer3.close();
                        }
                    } catch (Throwable exception13) {
                        try {
                            buffer1.close();
                        } catch (Throwable exception8) {
                            exception13.addSuppressed(exception8);
                        }
                        throw exception13;
                    }
                    buffer1.close();
                }
                if (this.field9615 == null || this.field9615.isClosed()) {
                    this.field9615 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_MOTION_BLUR_PARAMS, 136, field9627);
                }
                MemoryStack value14 = MemoryStack.stackPush();
                try {
                    ByteBuffer buffer16 = value14.calloc(16);
                    buffer16.putFloat(0, (float) Math.pow(this.field9612.getValueRestored2131() / field9628 * field9629, Math.max(1L, Math.min(field9630, System.currentTimeMillis() - this.field9617)) / field9631));
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field9615.slice(0L, field9632), buffer16);
                } catch (Throwable exception11) {
                    if (value14 != null) {
                        try {
                            value14.close();
                        } catch (Throwable exception7) {
                            exception11.addSuppressed(exception7);
                        }
                    }
                    throw exception11;
                }
                if (value14 != null) {
                    value14.close();
                }
                RenderPass value15 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_MOTION_BLUR, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                try {
                    value15.setPipeline(field9611);
                    value15.bindTexture(TEXT_SAMPLER0, this.field9613.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                    value15.setUniform(TEXT_MOTIONBLURPARAMS, this.field9615);
                    value15.setVertexBuffer(0, this.field9614);
                    value15.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                    value15.drawIndexed(0, 0, 6, 1);
                } catch (Throwable exception10) {
                    if (value15 != null) {
                        try {
                            value15.close();
                        } catch (Throwable exception6) {
                            exception10.addSuppressed(exception6);
                        }
                    }
                    throw exception10;
                }
                if (value15 != null) {
                    value15.close();
                }
            }
            RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(DELUXE_CLIENT.getFramebuffer().getColorAttachment(), this.field9613.getColorAttachment(), 0, 0, 0, 0, 0, DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight);
            this.field9616 = true;
            this.field9617 = System.currentTimeMillis();
        }
    }

    @Override
    protected void onDisable() {
        this.field9616 = false;
        if (this.field9613 != null) {
            this.field9613.delete();
            this.field9613 = null;
        }
        if (this.field9614 != null && !this.field9614.isClosed()) {
            this.field9614.close();
        }
        this.field9614 = null;
        if (this.field9615 != null && !this.field9615.isClosed()) {
            this.field9615.close();
        }
        this.field9615 = null;
    }

    public static void operation3200() {
        if (field9610 != null && field9610.isEnabled()) {
            field9610.operation3196();
        }
    }

    public static MotionBlur getInstance() {
        if (field9610 == null) {
            field9610 = new MotionBlur();
        }
        return field9610;
    }
}
