package client.utils;

import client.DeluxeClient;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.function.Function;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class TargetScanFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {

    private static final RenderPipeline field6233 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(TargetScanFeatureRenderer.field6249)).withVertexShader(DeluxeClient.operation994(TargetScanFeatureRenderer.field6250)).withFragmentShader(DeluxeClient.operation994(TargetScanFeatureRenderer.field6251)).withSampler(TargetScanFeatureRenderer.TEXT_SAMPLER0_2).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(true).withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS).build();

    private static final Function<Identifier, RenderLayer> field6234 = Util.memoize(value0 -> RenderLayer.of(TargetScanFeatureRenderer.TEXT_TARGET_SCAN_SURFACE, RenderSetup.builder(field6233).texture(TargetScanFeatureRenderer.TEXT_SAMPLER0, value0).expectedBufferSize(TargetScanFeatureRenderer.field6248).build()));

    private static final float field6235 = 0.001F;

    private static final int field6236 = 15728880;

    private static final int field6237 = 15728880;

    private static final int field6238 = 15728880;

    private static final int field6239 = 15728880;

    private static final int field6240 = 15728880;

    private static final int field6241 = 15728880;

    private static final float field6242 = 1.008F;

    private static final float field6243 = 0.018F;

    private static final float field6244 = 1.008F;

    private static final float field6245 = 0.018F;

    private static final float field6246 = 1.008F;

    private static final float field6247 = 0.018F;

    private static final String TEXT_TARGET_SCAN_SURFACE = "target_scan_surface";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final int field6248 = 32768;

    private static final String field6249 = "pipeline/target_scan_surface";

    private static final String field6250 = "core/target_scan_surface";

    private static final String field6251 = "core/target_scan_surface";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    // Adaptation: recover the vanilla FeatureRenderer override from its synthetic bridge.
    @Override
    public void render(MatrixStack matrices1, OrderedRenderCommandQueue value2, int intValue3, PlayerEntityRenderState player4, float floatValue5, float floatValue6) {
        if (MinecraftClient.getInstance().world != null && player4.skinTextures != null) {
            if (MinecraftClient.getInstance().world.getEntityById(player4.id) instanceof PlayerEntity player7) {
                RecoveredType226.NestedType575 value9 = RecoveredType226.getInstance().operation4534(player7);
                if (value9 != null && !(value9.alpha() <= field6235)) {
                    value2.getBatchingQueue(20).submitCustom(matrices1, field6234.apply(player4.skinTextures.body().texturePath()), (value3x, value4x) -> {
                        MatrixStack matrices5x = new MatrixStack();
                        matrices5x.peek().copy(value3x);
                        matrices5x.scale(field6242 - value9.hit() * field6243, field6244 - value9.hit() * field6245, field6246 - value9.hit() * field6247);
                        ((PlayerEntityModel) this.getContextModel()).setAngles(player4);
                        TargetScanFeatureRenderer.NestedType576 value6x = new TargetScanFeatureRenderer.NestedType576();
                        this.emitModelMesh(matrices5x, value6x);
                        if (value6x.validSpan()) {
                            this.emitModelMesh(matrices5x, new TargetScanFeatureRenderer.NestedType577(value4x, value6x, value9));
                        }
                    });
                }
            }
        }
    }

    private void emitModelMesh(MatrixStack matrices1_2, VertexConsumer value2_2) {
        ((PlayerEntityModel) this.getContextModel()).head.render(matrices1_2, value2_2, field6236, OverlayTexture.DEFAULT_UV, -1);
        ((PlayerEntityModel) this.getContextModel()).body.render(matrices1_2, value2_2, field6237, OverlayTexture.DEFAULT_UV, -1);
        ((PlayerEntityModel) this.getContextModel()).rightArm.render(matrices1_2, value2_2, field6238, OverlayTexture.DEFAULT_UV, -1);
        ((PlayerEntityModel) this.getContextModel()).leftArm.render(matrices1_2, value2_2, field6239, OverlayTexture.DEFAULT_UV, -1);
        ((PlayerEntityModel) this.getContextModel()).rightLeg.render(matrices1_2, value2_2, field6240, OverlayTexture.DEFAULT_UV, -1);
        ((PlayerEntityModel) this.getContextModel()).leftLeg.render(matrices1_2, value2_2, field6241, OverlayTexture.DEFAULT_UV, -1);
    }

    public TargetScanFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> value1) {
        super(value1);
    }

    private static final class NestedType576 implements VertexConsumer {

        private float field6252 = Float.POSITIVE_INFINITY;

        private float field6253 = Float.POSITIVE_INFINITY;

        private float field6254 = Float.NEGATIVE_INFINITY;

        private float field6255 = Float.NEGATIVE_INFINITY;

        private static final float field6256 = 1.0E-4F;

        private static final float field6257 = 1.0E-4F;

        public VertexConsumer lineWidth(float floatValue1) {
            return this;
        }

        public VertexConsumer color(int intValue1, int intValue2, int intValue3_2, int intValue4) {
            return this;
        }

        public VertexConsumer overlay(int intValue1_2, int intValue2_2) {
            return this;
        }

        private boolean validSpan() {
            return Float.isFinite(this.field6252) && Float.isFinite(this.field6253) && this.field6254 - this.field6252 > field6256 && this.field6255 - this.field6253 > field6257;
        }

        public VertexConsumer texture(float floatValue1_2, float floatValue2) {
            return this;
        }

        public VertexConsumer normal(float floatValue1_3, float floatValue2_2, float floatValue3) {
            return this;
        }

        public VertexConsumer vertex(float floatValue1_4, float floatValue2_3, float floatValue3_2) {
            this.field6252 = Math.min(this.field6252, floatValue1_4);
            this.field6253 = Math.min(this.field6253, floatValue2_3);
            this.field6254 = Math.max(this.field6254, floatValue1_4);
            this.field6255 = Math.max(this.field6255, floatValue2_3);
            return this;
        }

        public VertexConsumer color(int intValue1_3) {
            return this;
        }

        public VertexConsumer light(int intValue1_4, int intValue2_3) {
            return this;
        }
    }

    private static final class NestedType577 implements VertexConsumer {

        private VertexConsumer field6258;

        private TargetScanFeatureRenderer.NestedType576 field6259;

        private int field6260;

        private int field6261;

        private int field6262;

        private int field6263;

        private int field6264;

        private int field6265;

        private int field6266;

        private float field6267;

        private float field6268;

        private static final float field6269 = 255.0F;

        private static final float field6270 = 255.0F;

        private static final float field6271 = 127.5F;

        private static final float field6272 = 255.0F;

        private static final float field6273 = 255.0F;

        private static final float field6274 = 255.0F;

        private static final float field6275 = 1.0E-4F;

        private VertexConsumer setScanColor() {
            this.field6258.color(this.field6260, this.field6261, this.field6262, Math.round(spanPC(this.field6268, this.field6259.field6253, this.field6259.field6255) * field6273));
            return this;
        }

        public VertexConsumer color(int intValue1_5, int intValue2_4, int intValue3_3, int intValue4_2) {
            return this.setScanColor();
        }

        public VertexConsumer normal(float floatValue1_5, float floatValue2_4, float floatValue3_3) {
            this.field6258.normal(floatValue1_5, floatValue2_4, floatValue3_3);
            return this;
        }

        public VertexConsumer overlay(int intValue1_6, int intValue2_5) {
            this.field6258.overlay(this.field6263, this.field6264);
            return this;
        }

        public VertexConsumer color(int intValue1_7) {
            return this.setScanColor();
        }

        private static float spanPC(float floatValue0, float floatValue1_6, float floatValue2_5) {
            return MathHelper.clamp((floatValue0 - floatValue1_6) / Math.max(field6275, floatValue2_5 - floatValue1_6), 0.0F, 1.0F);
        }

        public VertexConsumer lineWidth(float floatValue1_7) {
            this.field6258.lineWidth(floatValue1_7);
            return this;
        }

        public VertexConsumer light(int intValue1_8, int intValue2_6) {
            this.field6258.light(this.field6265, this.field6266 | Math.round(spanPC(this.field6267, this.field6259.field6252, this.field6259.field6254) * field6274));
            return this;
        }

        private NestedType577(VertexConsumer value1_2, TargetScanFeatureRenderer.NestedType576 value2_3, RecoveredType226.NestedType575 value3) {
            this.field6258 = value1_2;
            this.field6259 = value2_3;
            this.field6260 = value3.primaryColor() >>> 16 & 0xFF;
            this.field6261 = value3.primaryColor() >>> 8 & 0xFF;
            this.field6262 = value3.primaryColor() & 0xFF;
            this.field6263 = (value3.secondaryColor() >>> 16 & 0xFF) << 8 | Math.round(MathHelper.clamp(value3.phase(), 0.0F, 1.0F) * field6269);
            this.field6264 = (value3.secondaryColor() >>> 8 & 0xFF) << 8 | Math.round(MathHelper.clamp(value3.alpha(), 0.0F, 1.0F) * field6270);
            this.field6265 = (value3.secondaryColor() & 0xFF) << 8 | Math.round(MathHelper.clamp(value3.glow(), 0.0F, 2.0F) * field6271);
            this.field6266 = Math.round(MathHelper.clamp(value3.hit(), 0.0F, 1.0F) * field6272) << 8;
        }

        public VertexConsumer texture(float floatValue1_8, float floatValue2_6) {
            this.field6258.texture(floatValue1_8, floatValue2_6);
            return this;
        }

        public VertexConsumer vertex(float floatValue1_9, float floatValue2_7, float floatValue3_4) {
            this.field6267 = floatValue1_9;
            this.field6268 = floatValue2_7;
            this.field6258.vertex(floatValue1_9, floatValue2_7, floatValue3_4);
            return this;
        }
    }
}
