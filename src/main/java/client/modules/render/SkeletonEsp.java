package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType277;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.ColorSetting;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType293;
import client.utils.RecoveredType305;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@ModuleInfo(name = "SkeletonEsp", description = "Рисует скелет игроков по позе их модели сквозь стены.", category = Category.RENDER)
public final class SkeletonEsp extends Module {

    private static SkeletonEsp field6682;

    private static final Vector4f field6683 = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);

    private static final Vector3f field6684 = new Vector3f();

    private static final Matrix4f field6685 = new Matrix4f();

    private static final Matrix4f field6686 = new Matrix4f();

    private static final RenderPipeline field6687 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(SkeletonEsp.field6742)).withVertexShader(Identifier.ofVanilla(SkeletonEsp.field6743)).withFragmentShader(Identifier.ofVanilla(SkeletonEsp.field6744)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    public BooleanSetting field6688;

    public ColorSetting field6689;

    public ColorSetting field6690;

    private GpuBuffer field6691;

    private BufferAllocator field6692;

    private final ArrayList<AbstractClientPlayerEntity> field6693 = new ArrayList<>();

    private final IdentityHashMap<PlayerEntityRenderer<AbstractClientPlayerEntity>, PlayerEntityRenderState> field6694 = new IdentityHashMap<>();

    private final Vector3f field6695 = new Vector3f();

    private final Vector3f field6696 = new Vector3f();

    private final EventListener<RecoveredType277> field6697 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            ArrayList list2 = this.field6693;
            list2.clear();
            for (Entity entity4 : DELUXE_CLIENT.world.getEntities()) {
                if (entity4 instanceof AbstractClientPlayerEntity player5 && (DELUXE_CLIENT.options.getPerspective() != Perspective.FIRST_PERSON || player5 != DELUXE_CLIENT.player)) {
                    list2.add(player5);
                }
            }
            if (!list2.isEmpty()) {
                if (this.field6692 == null) {
                    this.field6692 = new BufferAllocator(520 * VertexFormats.POSITION_COLOR.getVertexSize());
                }
                CloseableBuffer buffer8 = this.field6692.getAllocated();
                if (buffer8 != null) {
                    buffer8.close();
                }
                BufferBuilder buffer9 = new BufferBuilder(this.field6692, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                int intValue10 = 0;
                for (AbstractClientPlayerEntity player7 : (Iterable<AbstractClientPlayerEntity>) (Iterable<?>) (list2)) {
                    intValue10 += this.operation2416(value1.getField16375(), buffer9, player7, value1.getField16376(), RecoveredType191.operation2041(player7.getGameProfile().name()) ? this.field6690.getArgbRestored5027() : (this.field6688.isValueRestored1601() ? this.field6689.getArgbRestored5027() : RecoveredType293.field16524));
                }
                this.operation2425(buffer9, intValue10);
                list2.clear();
            }
        }
    };

    private static final String field6698 = "Свой цвет";

    private static final String field6699 = "Красить кости своим цветом вместо ACCENT.";

    private static final String field6700 = "Цвет";

    private static final String field6701 = "Цвет костей скелета.";

    private static final String field6702 = "Цвет друзей";

    private static final String field6703 = "Цвет костей друзей.";

    private static final double field6704 = 0.9;

    private static final float field6705 = 3.0F;

    private static final float field6706 = 0.6F;

    private static final float field6707 = 0.7F;

    private static final float field6708 = 0.23F;

    private static final float field6709 = 1.05F;

    private static final float field6710 = 1.4F;

    private static final float field6711 = 1.05F;

    private static final float field6712 = 1.35F;

    private static final float field6713 = 0.35F;

    private static final float field6714 = 180.0F;

    private static final float field6715 = 90.0F;

    private static final float field6716 = -0.95F;

    private static final float field6717 = -0.37F;

    private static final float field6718 = 0.37F;

    private static final float field6719 = -0.15F;

    private static final float field6720 = 0.15F;

    private static final float field6721 = 0.15F;

    private static final float field6722 = 0.15F;

    private static final float field6723 = -0.6F;

    private static final float field6724 = -0.15F;

    private static final float field6725 = -0.6F;

    private static final float field6726 = 0.37F;

    private static final float field6727 = -0.55F;

    private static final float field6728 = -0.37F;

    private static final float field6729 = -0.55F;

    private static final float field6730 = 0.5F;

    private static final float field6731 = 0.5F;

    private static final float field6732 = 0.5F;

    private static final float field6733 = 1.0E-6F;

    private static final float field6734 = 0.008F;

    private static final float field6735 = 0.0022F;

    private static final float field6736 = 1.35F;

    private static final float field6737 = 80.0F;

    private static final float field6738 = 0.5F;

    private static final float field6739 = 1.9F;

    private static final int field6740 = 16777215;

    private static final float field6741 = 0.3F;

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_DELUXE_SKELETON = "deluxe_skeleton";

    private static final String TEXT_DELUXE_SKELETON_BONES = "deluxe_skeleton_bones";

    private static final String field6742 = "pipeline/skeleton_bones";

    private static final String field6743 = "core/position_color";

    private static final String field6744 = "core/position_color";

    @Override
    protected void onDisable() {
        if (this.field6691 != null && !this.field6691.isClosed()) {
            this.field6691.close();
        }
        this.field6691 = null;
        if (this.field6692 != null) {
            this.field6692.close();
            this.field6692 = null;
        }
        this.field6693.clear();
    }

    private int operation2416(MatrixStack matrices1, BufferBuilder buffer2, AbstractClientPlayerEntity player3, float floatValue4, int intValue5) {
        Vec3d position6 = player3.getLerpedPos(floatValue4);
        Vec3d position7 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
        if (!RecoveredType305.operation2808(position6.x, position6.y + field6704, position6.z, field6705)) {
            return 0;
        } else {
            PlayerEntityRenderer player8 = (PlayerEntityRenderer) DELUXE_CLIENT.getEntityRenderDispatcher().getRenderer(player3);
            PlayerEntityRenderState player9 = this.field6694.computeIfAbsent(player8, value1x -> player8.createRenderState());
            player8.updateRenderState(player3, player9, floatValue4);
            PlayerEntityModel player10 = (PlayerEntityModel) player8.getModel();
            player10.setAngles(player9);
            boolean flag11 = player3.isInSwimmingPose();
            boolean flag12 = player3.isGliding();
            boolean flag13 = player3.isSneaking() && !player3.getAbilities().flying;
            float floatValue14 = flag13 ? field6706 : field6707;
            float floatValue15 = flag13 ? field6708 : 0.0F;
            float floatValue16 = flag13 ? field6709 : field6710;
            float floatValue17 = flag13 ? field6711 : field6712;
            matrices1.push();
            matrices1.translate(position6.x - position7.x, position6.y - position7.y, position6.z - position7.z);
            if (flag11) {
                matrices1.translate(0.0F, field6713, 0.0F);
            }
            matrices1.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(MathHelper.lerp(floatValue4, player3.lastBodyYaw, player3.bodyYaw) + field6714));
            if (flag11 || flag12) {
                matrices1.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(field6715 + player3.getPitch(floatValue4)));
            }
            if (flag11) {
                matrices1.translate(0.0F, field6716, 0.0F);
            }
            int intValue18 = 0;
            intValue18 += this.operation2424(buffer2, matrices1.peek().getPositionMatrix(), 0.0F, floatValue14, floatValue15, 0.0F, floatValue16, 0.0F, intValue5);
            intValue18 += this.operation2424(buffer2, matrices1.peek().getPositionMatrix(), field6717, floatValue17, 0.0F, field6718, floatValue17, 0.0F, intValue5);
            intValue18 += this.operation2424(buffer2, matrices1.peek().getPositionMatrix(), field6719, floatValue14, floatValue15, field6720, floatValue14, floatValue15, intValue5);
            intValue18 += this.operation2417(matrices1, buffer2, player10.head, 0.0F, floatValue16, 0.0F, field6721, intValue5);
            intValue18 += this.operation2417(matrices1, buffer2, player10.rightLeg, field6722, floatValue14, floatValue15, field6723, intValue5);
            intValue18 += this.operation2417(matrices1, buffer2, player10.leftLeg, field6724, floatValue14, floatValue15, field6725, intValue5);
            intValue18 += this.operation2417(matrices1, buffer2, player10.rightArm, field6726, floatValue17, 0.0F, field6727, intValue5);
            intValue18 += this.operation2417(matrices1, buffer2, player10.leftArm, field6728, floatValue17, 0.0F, field6729, intValue5);
            matrices1.pop();
            return intValue18;
        }
    }

    private int operation2417(MatrixStack matrices1_2, BufferBuilder buffer2_2, ModelPart value3, float floatValue4_2, float floatValue5, float floatValue6, float floatValue7, int intValue8) {
        matrices1_2.push();
        matrices1_2.translate(floatValue4_2, floatValue5, floatValue6);
        if (value3.roll != 0.0F) {
            matrices1_2.multiply(RotationAxis.POSITIVE_Z.rotation(value3.roll));
        }
        if (value3.yaw != 0.0F) {
            matrices1_2.multiply(RotationAxis.NEGATIVE_Y.rotation(value3.yaw));
        }
        if (value3.pitch != 0.0F) {
            matrices1_2.multiply(RotationAxis.NEGATIVE_X.rotation(value3.pitch));
        }
        int intValue9_2 = this.operation2424(buffer2_2, matrices1_2.peek().getPositionMatrix(), 0.0F, 0.0F, 0.0F, 0.0F, floatValue7, 0.0F, intValue8);
        matrices1_2.pop();
        return intValue9_2;
    }

    public static SkeletonEsp getInstance() {
        if (field6682 == null) {
            field6682 = new SkeletonEsp();
        }
        return field6682;
    }

    private void operation2420(BufferBuilder buffer1, float floatValue2, float floatValue3, float floatValue4_3, float floatValue5_2, int intValue6) {
        buffer1.vertex(this.field6695.x - floatValue2 * floatValue5_2, this.field6695.y - floatValue3 * floatValue5_2, this.field6695.z - floatValue4_3 * floatValue5_2).color(intValue6);
        buffer1.vertex(this.field6695.x + floatValue2 * floatValue5_2, this.field6695.y + floatValue3 * floatValue5_2, this.field6695.z + floatValue4_3 * floatValue5_2).color(intValue6);
        buffer1.vertex(this.field6696.x + floatValue2 * floatValue5_2, this.field6696.y + floatValue3 * floatValue5_2, this.field6696.z + floatValue4_3 * floatValue5_2).color(intValue6);
        buffer1.vertex(this.field6696.x - floatValue2 * floatValue5_2, this.field6696.y - floatValue3 * floatValue5_2, this.field6696.z - floatValue4_3 * floatValue5_2).color(intValue6);
    }

    private SkeletonEsp() {
        this.field6688 = this.addSetting(new BooleanSetting(field6698, field6699, false));
        this.field6689 = this.addSetting(new ColorSetting(field6700, field6701));
        this.field6690 = this.addSetting(new ColorSetting(field6702, field6703, new Color(64, 255, 128, 255)));
        this.field6689.operation3277(() -> this.field6688.isValueRestored1601());
    }

    private int operation2424(BufferBuilder buffer1_2, Matrix4f value2, float floatValue3_2, float floatValue4_4, float floatValue5_3, float floatValue6_2, float floatValue7_2, float floatValue8, int intValue9) {
        value2.transformPosition(this.field6695.set(floatValue3_2, floatValue4_4, floatValue5_3));
        value2.transformPosition(this.field6696.set(floatValue6_2, floatValue7_2, floatValue8));
        float floatValue10 = this.field6696.x - this.field6695.x;
        float floatValue11 = this.field6696.y - this.field6695.y;
        float floatValue12 = this.field6696.z - this.field6695.z;
        float floatValue13 = (this.field6695.x + this.field6696.x) * field6730;
        float floatValue14_2 = (this.field6695.y + this.field6696.y) * field6731;
        float floatValue15_2 = (this.field6695.z + this.field6696.z) * field6732;
        float floatValue16_2 = floatValue11 * floatValue15_2 - floatValue12 * floatValue14_2;
        float floatValue17_2 = floatValue12 * floatValue13 - floatValue10 * floatValue15_2;
        float floatValue18 = floatValue10 * floatValue14_2 - floatValue11 * floatValue13;
        float floatValue19 = MathHelper.sqrt(floatValue16_2 * floatValue16_2 + floatValue17_2 * floatValue17_2 + floatValue18 * floatValue18);
        if (floatValue19 < field6733) {
            return 0;
        } else {
            float floatValue20 = MathHelper.sqrt(floatValue13 * floatValue13 + floatValue14_2 * floatValue14_2 + floatValue15_2 * floatValue15_2);
            float floatValue21 = Math.max(field6734, floatValue20 * field6735 * MathHelper.clamp(field6736 - floatValue20 / field6737, field6738, 1.0F)) / floatValue19;
            this.operation2420(buffer1_2, floatValue16_2, floatValue17_2, floatValue18, floatValue21 * field6739, intValue9 & field6740 | (int) ((intValue9 >>> 24) * field6741) << 24);
            this.operation2420(buffer1_2, floatValue16_2, floatValue17_2, floatValue18, floatValue21, intValue9);
            return 2;
        }
    }

    private void operation2425(BufferBuilder buffer1_3, int intValue2) {
        BuiltBuffer buffer3 = buffer1_3.endNullable();
        if (buffer3 != null) {
            BuiltBuffer buffer4 = buffer3;
            label88: {
                try {
                    if (intValue2 != 0 && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
                        if (this.field6691 != null && !this.field6691.isClosed() && this.field6691.size() >= buffer3.getBuffer().remaining()) {
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field6691.slice(0L, buffer3.getBuffer().remaining()), buffer3.getBuffer());
                        } else {
                            if (this.field6691 != null && !this.field6691.isClosed()) {
                                this.field6691.close();
                            }
                            this.field6691 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SKELETON_BONES, 40, buffer3.getBuffer());
                        }
                        GpuBufferSlice buffer5 = RenderSystem.getDynamicUniforms().write(field6686, field6683, field6684, field6685);
                        RenderPass value6 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SKELETON, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value6.setPipeline(field6687);
                            value6.setUniform(TEXT_DYNAMICTRANSFORMS, buffer5);
                            value6.setUniform(TEXT_PROJECTION, RenderSystem.getProjectionMatrixBuffer());
                            value6.setVertexBuffer(0, this.field6691);
                            value6.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue2 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value6.drawIndexed(0, 0, intValue2 * 6, 1);
                        } catch (Throwable exception11) {
                            if (value6 != null) {
                                try {
                                    value6.close();
                                } catch (Throwable exception10) {
                                    exception11.addSuppressed(exception10);
                                }
                            }
                            throw exception11;
                        }
                        if (value6 != null) {
                            value6.close();
                        }
                        break label88;
                    }
                } catch (Throwable exception12) {
                    if (buffer3 != null) {
                        try {
                            buffer4.close();
                        } catch (Throwable exception9) {
                            exception12.addSuppressed(exception9);
                        }
                    }
                    throw exception12;
                }
                if (buffer3 != null) {
                    buffer3.close();
                }
                return;
            }
            if (buffer3 != null) {
                buffer3.close();
            }
        }
    }
}
