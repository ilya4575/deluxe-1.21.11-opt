package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType145;
import client.events.RecoveredType277;
import client.managers.ModuleManager;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AutoTotem;
import client.utils.EventListener;
import client.utils.RecoveredType323;
import client.utils.RecoveredType7;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AfterClientWorldChange;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

@ModuleInfo(name = "TotemGhost", description = "Призрак модельки на месте лопнувшего тотема.", category = Category.RENDER)
public final class TotemGhost extends Module {

    private static TotemGhost field13213;

    private static final RenderPipeline field13214 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(TotemGhost.field13324)).withVertexShader(Identifier.ofVanilla(TotemGhost.field13325)).withFragmentShader(Identifier.ofVanilla(TotemGhost.field13326)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderPipeline field13215 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(TotemGhost.field13327)).withVertexShader(Identifier.ofVanilla(TotemGhost.field13328)).withFragmentShader(Identifier.ofVanilla(TotemGhost.field13329)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderPipeline field13216 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(TotemGhost.field13330)).withVertexShader(Identifier.ofVanilla(TotemGhost.field13331)).withFragmentShader(Identifier.ofVanilla(TotemGhost.field13332)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(TotemGhost.TEXT_SAMPLER0).build();

    private static final RenderLayer field13217 = RenderLayer.of(TotemGhost.TEXT_TOTEM_GHOST_FILL, RenderSetup.builder(field13214).expectedBufferSize(16384).build());

    private static final RenderLayer field13218 = RenderLayer.of(TotemGhost.TEXT_TOTEM_GHOST_LINES, RenderSetup.builder(field13215).expectedBufferSize(4096).build());

    private static final RenderLayer field13219 = RenderLayer.of(TotemGhost.TEXT_TOTEM_GHOST_GLOW, RenderSetup.builder(field13216).texture(TotemGhost.TEXT_SAMPLER0_2, DeluxeClient.operation994(TotemGhost.field13333)).expectedBufferSize(1024).build());

    private static final float[][] field13220 = new float[][] { { TotemGhost.field13334, TotemGhost.field13335, TotemGhost.field13336, TotemGhost.field13337, 2.0F, TotemGhost.field13338 }, { TotemGhost.field13339, TotemGhost.field13340, TotemGhost.field13341, TotemGhost.field13342, TotemGhost.field13343, TotemGhost.field13344 }, { TotemGhost.field13345, TotemGhost.field13346, TotemGhost.field13347, TotemGhost.field13348, TotemGhost.field13349, TotemGhost.field13350 }, { TotemGhost.field13351, TotemGhost.field13352, TotemGhost.field13353, TotemGhost.field13354, TotemGhost.field13355, TotemGhost.field13356 }, { 0.0F, 0.0F, TotemGhost.field13357, TotemGhost.field13358, TotemGhost.field13359, TotemGhost.field13360 }, { TotemGhost.field13361, 0.0F, TotemGhost.field13362, 0.0F, TotemGhost.field13363, TotemGhost.field13364 } };

    private static final float[][] field13221 = new float[][] { { 0.0F, TotemGhost.field13365, 0.0F }, { 0.0F, TotemGhost.field13366, 0.0F }, { TotemGhost.field13367, TotemGhost.field13368, 0.0F }, { TotemGhost.field13369, TotemGhost.field13370, 0.0F }, { TotemGhost.field13371, TotemGhost.field13372, 0.0F }, { TotemGhost.field13373, TotemGhost.field13374, 0.0F } };

    private static final int[][] field13222 = new int[][] { { 0, 1, 3, 2 }, { 4, 5, 7, 6 }, { 0, 1, 5, 4 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 3, 7, 5 } };

    private static final int[][] field13223 = new int[][] { { 0, 1 }, { 1, 3 }, { 3, 2 }, { 2, 0 }, { 4, 5 }, { 5, 7 }, { 7, 6 }, { 6, 4 }, { 0, 4 }, { 1, 5 }, { 2, 6 }, { 3, 7 } };

    private final ArrayList<TotemGhost.NestedType565> field13224 = new ArrayList<>();

    private BufferAllocator field13225;

    private Immediate field13226;

    private final EventListener<RecoveredType145> field13227;

    private final EventListener<RecoveredType277> field13228;

    private static final int field13229 = 131072;

    private static final float field13230 = (float) (Math.PI * 2);

    private static final float field13231 = 96.0F;

    private static final float field13232 = (float) (Math.PI * 2);

    private static final float field13233 = 96.0F;

    private static final float field13234 = (float) (Math.PI * 2);

    private static final float field13235 = 96.0F;

    private static final float field13236 = (float) (Math.PI * 2);

    private static final float field13237 = 96.0F;

    private static final float field13238 = (float) (Math.PI * 2);

    private static final float field13239 = 96.0F;

    private static final float field13240 = (float) (Math.PI * 2);

    private static final float field13241 = 96.0F;

    private static final float field13242 = (float) (Math.PI * 2);

    private static final float field13243 = 96.0F;

    private static final float field13244 = (float) (Math.PI * 2);

    private static final float field13245 = 96.0F;

    private static final float field13246 = 2000.0F;

    private static final float field13247 = 8.0F;

    private static final float field13248 = 0.55F;

    private static final float field13249 = 0.55F;

    private static final float field13250 = 0.45F;

    private static final float field13251 = 40.0F;

    private static final float field13252 = 2.16F;

    private static final float field13253 = 11.0F;

    private static final float field13254 = -4.0F;

    private static final double field13255 = 1.1F;

    private static final float field13256 = 0.25F;

    private static final float field13257 = 0.2F;

    private static final float field13258 = 0.3F;

    private static final float field13259 = 0.395F;

    private static final float field13260 = 0.2F;

    private static final float field13261 = 0.405F;

    private static final float field13262 = 0.5F;

    private static final float field13263 = 0.92F;

    private static final float field13264 = 0.92F;

    private static final float field13265 = 0.39F;

    private static final float field13266 = 0.41F;

    private static final float field13267 = 0.006F;

    private static final float field13268 = 0.92F;

    private static final float field13269 = 0.92F;

    private static final float field13270 = 0.39F;

    private static final float field13271 = 0.41F;

    private static final float field13272 = -0.006F;

    private static final float field13273 = (float) (Math.PI * 2);

    private static final float field13274 = 96.0F;

    private static final float field13275 = 0.41F;

    private static final float field13276 = -0.006F;

    private static final float field13277 = (float) (Math.PI * 2);

    private static final float field13278 = 96.0F;

    private static final float field13279 = 0.41F;

    private static final float field13280 = 0.92F;

    private static final float field13281 = (float) (Math.PI * 2);

    private static final float field13282 = 96.0F;

    private static final float field13283 = 0.41F;

    private static final float field13284 = -0.006F;

    private static final float field13285 = (float) (Math.PI * 2);

    private static final float field13286 = 96.0F;

    private static final float field13287 = 0.41F;

    private static final float field13288 = 0.92F;

    private static final float field13289 = (float) (Math.PI * 2);

    private static final float field13290 = 96.0F;

    private static final float field13291 = 0.41F;

    private static final float field13292 = 0.006F;

    private static final float field13293 = (float) (Math.PI * 2);

    private static final float field13294 = 96.0F;

    private static final float field13295 = 0.41F;

    private static final float field13296 = 0.92F;

    private static final float field13297 = (float) (Math.PI * 2);

    private static final float field13298 = 96.0F;

    private static final float field13299 = 0.41F;

    private static final float field13300 = 0.006F;

    private static final float field13301 = (float) (Math.PI * 2);

    private static final float field13302 = 96.0F;

    private static final float field13303 = 0.41F;

    private static final float field13304 = 0.92F;

    private static final float field13305 = 0.45F;

    private static final float field13306 = 0.45F;

    private static final float field13307 = 0.43F;

    private static final float field13308 = 1.5F;

    private static final float field13309 = 0.63F;

    private static final float field13310 = 0.7F;

    private static final float field13311 = 2000.0F;

    private static final float field13312 = -75.0F;

    private static final float field13313 = 75.0F;

    private static final float field13314 = 0.6662F;

    private static final float field13315 = (float) Math.PI;

    private static final float field13316 = 0.5F;

    private static final float field13317 = 0.6662F;

    private static final float field13318 = 0.5F;

    private static final float field13319 = 0.6662F;

    private static final float field13320 = 1.4F;

    private static final float field13321 = 0.6662F;

    private static final float field13322 = (float) Math.PI;

    private static final float field13323 = 1.4F;

    private static final String field13324 = "pipeline/totem_ghost_fill";

    private static final String field13325 = "core/position_color";

    private static final String field13326 = "core/position_color";

    private static final String field13327 = "pipeline/totem_ghost_lines";

    private static final String field13328 = "core/position_color";

    private static final String field13329 = "core/position_color";

    private static final String field13330 = "pipeline/totem_ghost_glow";

    private static final String field13331 = "core/position_tex_color";

    private static final String field13332 = "core/position_tex_color";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_TOTEM_GHOST_FILL = "totem_ghost_fill";

    private static final String TEXT_TOTEM_GHOST_LINES = "totem_ghost_lines";

    private static final String TEXT_TOTEM_GHOST_GLOW = "totem_ghost_glow";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String field13333 = "textures/particles/glow.png";

    private static final float field13334 = -0.25F;

    private static final float field13335 = 1.5F;

    private static final float field13336 = -0.25F;

    private static final float field13337 = 0.25F;

    private static final float field13338 = 0.25F;

    private static final float field13339 = -0.25F;

    private static final float field13340 = 0.75F;

    private static final float field13341 = -0.125F;

    private static final float field13342 = 0.25F;

    private static final float field13343 = 1.5F;

    private static final float field13344 = 0.125F;

    private static final float field13345 = 0.25F;

    private static final float field13346 = 0.75F;

    private static final float field13347 = -0.125F;

    private static final float field13348 = 0.5F;

    private static final float field13349 = 1.5F;

    private static final float field13350 = 0.125F;

    private static final float field13351 = -0.5F;

    private static final float field13352 = 0.75F;

    private static final float field13353 = -0.125F;

    private static final float field13354 = -0.25F;

    private static final float field13355 = 1.5F;

    private static final float field13356 = 0.125F;

    private static final float field13357 = -0.125F;

    private static final float field13358 = 0.25F;

    private static final float field13359 = 0.75F;

    private static final float field13360 = 0.125F;

    private static final float field13361 = -0.25F;

    private static final float field13362 = -0.125F;

    private static final float field13363 = 0.75F;

    private static final float field13364 = 0.125F;

    private static final float field13365 = 1.5F;

    private static final float field13366 = 0.75F;

    private static final float field13367 = 0.375F;

    private static final float field13368 = 1.4F;

    private static final float field13369 = -0.375F;

    private static final float field13370 = 1.4F;

    private static final float field13371 = 0.125F;

    private static final float field13372 = 0.75F;

    private static final float field13373 = -0.125F;

    private static final float field13374 = 0.75F;

    @Override
    protected void onDisable() {
        this.field13224.clear();
    }

    private void operation4351(VertexConsumer value1, Matrix4f value2, int intValue3, float floatValue4) {
        value1.vertex(value2, -floatValue4, -floatValue4, 0.0F).texture(0.0F, 1.0F).color(intValue3);
        value1.vertex(value2, floatValue4, -floatValue4, 0.0F).texture(1.0F, 1.0F).color(intValue3);
        value1.vertex(value2, floatValue4, floatValue4, 0.0F).texture(1.0F, 0.0F).color(intValue3);
        value1.vertex(value2, -floatValue4, floatValue4, 0.0F).texture(0.0F, 0.0F).color(intValue3);
    }

    private int getField403() {
        return RecoveredType7.field403;
    }

    private TotemGhost() {
        this.field13225 = new BufferAllocator(field13229);
        this.field13226 = VertexConsumerProvider.immediate(this.field13225);
        this.field13227 = value1_2 -> {
            if (AutoTotem.getInstance().field16252.isValueRestored1601() && value1_2.operation1880() && value1_2.getField4685() instanceof EntityStatusS2CPacket entity2 && entity2.getStatus() == 35) {
                DELUXE_CLIENT.execute(() -> {
                    if (DELUXE_CLIENT.world != null && entity2.getEntity(DELUXE_CLIENT.world) != null && entity2.getEntity(DELUXE_CLIENT.world) != DELUXE_CLIENT.player) {
                        TotemGhost.NestedType565 value2x = new TotemGhost.NestedType565(entity2.getEntity(DELUXE_CLIENT.world).getEntityPos().x, entity2.getEntity(DELUXE_CLIENT.world).getEntityPos().y, entity2.getEntity(DELUXE_CLIENT.world).getEntityPos().z, entity2.getEntity(DELUXE_CLIENT.world).getYaw());
                        if (entity2.getEntity(DELUXE_CLIENT.world) instanceof LivingEntity entity3) {
                            value2x.field13379 = entity3.bodyYaw;
                            value2x.field13380 = MathHelper.clamp(MathHelper.wrapDegrees(entity3.headYaw - entity3.bodyYaw), field13312, field13313);
                            value2x.field13381[0] = entity3.getPitch();
                            value2x.field13381[2] = (float) Math.toDegrees(MathHelper.cos(entity3.limbAnimator.getAnimationProgress() * field13314 + field13315) * 2.0F * Math.min(entity3.limbAnimator.getSpeed(), 1.0F) * field13316);
                            value2x.field13381[3] = (float) Math.toDegrees(MathHelper.cos(entity3.limbAnimator.getAnimationProgress() * field13317) * 2.0F * Math.min(entity3.limbAnimator.getSpeed(), 1.0F) * field13318);
                            value2x.field13381[4] = (float) Math.toDegrees(MathHelper.cos(entity3.limbAnimator.getAnimationProgress() * field13319) * field13320 * Math.min(entity3.limbAnimator.getSpeed(), 1.0F));
                            value2x.field13381[5] = (float) Math.toDegrees(MathHelper.cos(entity3.limbAnimator.getAnimationProgress() * field13321 + field13322) * field13323 * Math.min(entity3.limbAnimator.getSpeed(), 1.0F));
                        }
                        this.field13224.add(value2x);
                    }
                });
            }
        };
        this.field13228 = value1_3 -> {
            if (AutoTotem.getInstance().field16252.isValueRestored1601() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.gameRenderer != null) {
                this.field13224.removeIf(value0 -> (float) (System.currentTimeMillis() - value0.field13378) >= field13311);
                if (!this.field13224.isEmpty()) {
                    for (TotemGhost.NestedType565 value3 : this.field13224) {
                        value3.field13382 = (float) (System.currentTimeMillis() - value3.field13378) / field13246;
                        value3.field13383 = Math.min(value3.field13382 * field13247, 1.0F) * (value3.field13382 > field13248 ? 1.0F - (value3.field13382 - field13249) / field13250 : 1.0F);
                        value1_3.getField16375().push();
                        value1_3.getField16375().translate(value3.field13375 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value3.field13376 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y + (1.0F - (1.0F - value3.field13382) * (1.0F - value3.field13382) * (1.0F - value3.field13382)) * 2.0F, value3.field13377 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                        value1_3.getField16375().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-value3.field13379 + value3.field13382 * field13251));
                        value1_3.getField16375().push();
                        value1_3.getField16375().translate(0.0F, field13252, 0.0F);
                        value1_3.getField16375().multiply(RotationAxis.POSITIVE_X.rotationDegrees(field13253));
                        value1_3.getField16375().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(field13254));
                        value3.field13385.set(value1_3.getField16375().peek().getPositionMatrix());
                        value1_3.getField16375().pop();
                        for (int index4 = 0; index4 < field13220.length; index4++) {
                            if (value3.field13381[index4] != 0.0F || index4 == 0 && value3.field13380 != 0.0F) {
                                value1_3.getField16375().push();
                                value1_3.getField16375().translate(field13221[index4][0], field13221[index4][1], field13221[index4][2]);
                                if (index4 == 0 && value3.field13380 != 0.0F) {
                                    value1_3.getField16375().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-value3.field13380));
                                }
                                if (value3.field13381[index4] != 0.0F) {
                                    value1_3.getField16375().multiply(RotationAxis.POSITIVE_X.rotationDegrees(value3.field13381[index4]));
                                }
                                value1_3.getField16375().translate(-field13221[index4][0], -field13221[index4][1], -field13221[index4][2]);
                                value3.field13384[index4].set(value1_3.getField16375().peek().getPositionMatrix());
                                value1_3.getField16375().pop();
                            } else {
                                value3.field13384[index4].set(value1_3.getField16375().peek().getPositionMatrix());
                            }
                        }
                        value1_3.getField16375().pop();
                        value1_3.getField16375().push();
                        value1_3.getField16375().translate(value3.field13375 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value3.field13376 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y + (1.0F - (1.0F - value3.field13382) * (1.0F - value3.field13382) * (1.0F - value3.field13382)) * 2.0F + field13255, value3.field13377 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                        value1_3.getField16375().multiply(DELUXE_CLIENT.gameRenderer.getCamera().getRotation());
                        value3.field13386.set(value1_3.getField16375().peek().getPositionMatrix());
                        value1_3.getField16375().pop();
                    }
                    for (TotemGhost.NestedType565 value18 : this.field13224) {
                        if (!(value18.field13383 <= 0.0F)) {
                            for (int index23 = 0; index23 < field13220.length; index23++) {
                                for (int[] index8 : field13222) {
                                    for (int index12 : index8) {
                                        this.field13226.getBuffer(field13217).vertex(value18.field13384[index23], this.operation4356(field13220[index23], index12, 0), this.operation4356(field13220[index23], index12, 1), this.operation4356(field13220[index23], index12, 2)).color(RecoveredType323.operation2922(this.getField403(), value18.field13383 * field13256));
                                    }
                                }
                            }
                        }
                    }
                    for (TotemGhost.NestedType565 value19 : this.field13224) {
                        this.operation4355(this.field13226.getBuffer(field13217), value19.field13385, RecoveredType323.operation2922(this.getField403(), value19.field13383 * field13257), 0, field13258, field13259, 0.0F);
                        this.operation4355(this.field13226.getBuffer(field13217), value19.field13385, 0, RecoveredType323.operation2922(this.getField403(), value19.field13383 * field13260), field13261, field13262, 0.0F);
                    }
                    for (TotemGhost.NestedType565 value20 : this.field13224) {
                        this.operation4355(this.field13226.getBuffer(field13217), value20.field13385, RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13263), RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13264), field13265, field13266, field13267);
                        this.operation4355(this.field13226.getBuffer(field13217), value20.field13385, RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13268), RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13269), field13270, field13271, field13272);
                        for (int index24 = 0; index24 < 96; index24++) {
                            this.field13226.getBuffer(field13217).vertex(value20.field13385, MathHelper.cos(field13273 * index24 / field13274) * field13275, field13276, MathHelper.sin(field13277 * index24 / field13278) * field13279).color(RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13280));
                            this.field13226.getBuffer(field13217).vertex(value20.field13385, MathHelper.cos(field13281 * (index24 + 1) / field13282) * field13283, field13284, MathHelper.sin(field13285 * (index24 + 1) / field13286) * field13287).color(RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13288));
                            this.field13226.getBuffer(field13217).vertex(value20.field13385, MathHelper.cos(field13289 * (index24 + 1) / field13290) * field13291, field13292, MathHelper.sin(field13293 * (index24 + 1) / field13294) * field13295).color(RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13296));
                            this.field13226.getBuffer(field13217).vertex(value20.field13385, MathHelper.cos(field13297 * index24 / field13298) * field13299, field13300, MathHelper.sin(field13301 * index24 / field13302) * field13303).color(RecoveredType323.operation2922(this.getField403(), value20.field13383 * field13304));
                        }
                    }
                    for (TotemGhost.NestedType565 value21 : this.field13224) {
                        if (!(value21.field13383 <= 0.0F)) {
                            for (int index25 = 0; index25 < field13220.length; index25++) {
                                for (int[] index29 : field13223) {
                                    this.field13226.getBuffer(field13218).vertex(value21.field13384[index25], this.operation4356(field13220[index25], index29[0], 0), this.operation4356(field13220[index25], index29[0], 1), this.operation4356(field13220[index25], index29[0], 2)).color(RecoveredType323.operation2922(this.getField403(), value21.field13383 * field13305));
                                    this.field13226.getBuffer(field13218).vertex(value21.field13384[index25], this.operation4356(field13220[index25], index29[1], 0), this.operation4356(field13220[index25], index29[1], 1), this.operation4356(field13220[index25], index29[1], 2)).color(RecoveredType323.operation2922(this.getField403(), value21.field13383 * field13306));
                                }
                            }
                        }
                    }
                    for (TotemGhost.NestedType565 value22 : this.field13224) {
                        this.operation4351(this.field13226.getBuffer(field13219), value22.field13386, RecoveredType323.operation2922(this.getField403(), value22.field13383 * field13307), field13308);
                        this.operation4351(this.field13226.getBuffer(field13219), value22.field13386, RecoveredType323.operation2922(this.getField403(), value22.field13383 * field13309), field13310);
                    }
                    this.field13226.draw();
                }
            } else {
                this.field13224.clear();
            }
        };
        ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((AfterClientWorldChange) (value1_4, value2_2) -> this.field13224.clear());
        ModuleManager.unregister(this);
        this.setEnabledSilently(true);
    }

    private void operation4355(VertexConsumer value1_5, Matrix4f value2_3, int intValue3_2, int intValue4, float floatValue5, float floatValue6, float floatValue7) {
        if (intValue3_2 >>> 24 != 0 || intValue4 >>> 24 != 0) {
            for (int index8_2 = 0; index8_2 < 96; index8_2++) {
                value1_5.vertex(value2_3, MathHelper.cos(field13230 * index8_2 / field13231) * floatValue5, floatValue7, MathHelper.sin(field13232 * index8_2 / field13233) * floatValue5).color(intValue3_2);
                value1_5.vertex(value2_3, MathHelper.cos(field13234 * index8_2 / field13235) * floatValue6, floatValue7, MathHelper.sin(field13236 * index8_2 / field13237) * floatValue6).color(intValue4);
                value1_5.vertex(value2_3, MathHelper.cos(field13238 * (index8_2 + 1) / field13239) * floatValue6, floatValue7, MathHelper.sin(field13240 * (index8_2 + 1) / field13241) * floatValue6).color(intValue4);
                value1_5.vertex(value2_3, MathHelper.cos(field13242 * (index8_2 + 1) / field13243) * floatValue5, floatValue7, MathHelper.sin(field13244 * (index8_2 + 1) / field13245) * floatValue5).color(intValue3_2);
            }
        }
    }

    private float operation4356(float[] floatValue1, int intValue2, int intValue3_3) {
        return floatValue1[(intValue2 >> intValue3_3 & 1) * 3 + intValue3_3];
    }

    public static TotemGhost getInstance() {
        if (field13213 == null) {
            field13213 = new TotemGhost();
        }
        return field13213;
    }

    private static final class NestedType565 {

        private final double field13375;

        private final double field13376;

        private final double field13377;

        private final long field13378;

        private float field13379;

        private float field13380;

        private final float[] field13381 = new float[TotemGhost.field13220.length];

        private float field13382;

        private float field13383;

        private final Matrix4f[] field13384 = new Matrix4f[TotemGhost.field13220.length];

        private final Matrix4f field13385 = new Matrix4f();

        private final Matrix4f field13386 = new Matrix4f();

        private NestedType565(double doubleValue1, double doubleValue3, double doubleValue5, float floatValue7_2) {
            this.field13375 = doubleValue1;
            this.field13376 = doubleValue3;
            this.field13377 = doubleValue5;
            this.field13379 = floatValue7_2;
            this.field13378 = System.currentTimeMillis();
            for (int index8_3 = 0; index8_3 < TotemGhost.field13220.length; index8_3++) {
                this.field13384[index8_3] = new Matrix4f();
            }
        }
    }
}
