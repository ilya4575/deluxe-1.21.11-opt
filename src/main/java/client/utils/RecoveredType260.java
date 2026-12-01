package client.utils;

import client.modules.misc.Globals;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer.HeadTransformation;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public final class RecoveredType260 extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {

    private static final long field16151 = System.nanoTime();

    private static final RecoveredType34[] field16152 = new RecoveredType34[] { RecoveredType34.BODYWEAR, RecoveredType34.WINGS, RecoveredType34.HAT, RecoveredType34.ACCESSORY };

    private static final long field16153 = 50L;

    private static final Int2ObjectOpenHashMap<RecoveredType271[]> field16154 = new Int2ObjectOpenHashMap();

    private static long field16155 = RecoveredType260.field16178;

    private static Object field16156;

    private static final double field16157 = 1.0E9;

    private static final float field16158 = 0.01F;

    private static final long field16159 = 50L;

    private static final float field16160 = 1.08F;

    private static final float field16161 = 1.08F;

    private static final float field16162 = 1.08F;

    private static final double field16163 = -0.365;

    private static final double field16164 = 0.06;

    private static final double field16165 = 0.0625;

    private static final double field16166 = -0.00625;

    private static final double field16167 = -0.06875;

    private static final double field16168 = -0.15;

    private static final double field16169 = 0.25;

    private static final double field16170 = 0.27;

    private static final String TEXT_SHOULDER = "shoulder";

    private static final float field16171 = 0.3F;

    private static final float field16172 = 0.05F;

    private static final float field16173 = -0.25F;

    private static final float field16174 = 16.0F;

    private static final float field16175 = 16.0F;

    private static final float field16176 = 0.05F;

    private static final float field16177 = 20.0F;

    private static final long field16178 = Long.MIN_VALUE;

    private void submitHostedModel(RecoveredType271 value1, RecoveredType229 value2, MatrixStack matrices3, OrderedRenderCommandQueue value4, int intValue5, PlayerEntityRenderState player6) {
        if (!value2.isPet()) {
            RecoveredType26 value7 = RecoveredType26.operation872(value1);
            if (value7 != null) {
                matrices3.push();
                ((PlayerEntityModel) this.getContextModel()).getRootPart().applyTransform(matrices3);
                if (value2.onBody()) {
                    ((PlayerEntityModel) this.getContextModel()).body.applyTransform(matrices3);
                } else {
                    ((PlayerEntityModel) this.getContextModel()).head.applyTransform(matrices3);
                }
                float floatValue8 = value2.anchor().equals(TEXT_SHOULDER) ? Math.max(field16171, Math.abs(value2.field6213())) : value2.field6213();
                matrices3.translate(floatValue8, value2.field6214(), value2.field6215());
                if (!value2.isAnimatedHead()) {
                    HeadFeatureRenderer.translate(matrices3, HeadTransformation.DEFAULT);
                }
                matrices3.multiply(RotationAxis.POSITIVE_X.rotationDegrees(value2.rotationX()));
                matrices3.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(value2.rotationY()));
                matrices3.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(value2.rotationZ()));
                if (value2.isAnimatedHead()) {
                    float floatValue9 = value2.alignScale() * Math.max(field16172, value2.scale());
                    matrices3.translate(0.0F, field16173, 0.0F);
                    matrices3.scale(floatValue9, -floatValue9, floatValue9);
                    matrices3.translate(-value2.alignX() / field16174, -value2.alignY() / field16175, 0.0F);
                } else {
                    float floatValue10 = Math.max(field16176, value2.scale());
                    matrices3.scale(floatValue10, floatValue10, floatValue10);
                    value7.operation882(matrices3);
                }
                value7.operation876(matrices3, value4, intValue5, player6.age / field16177, 0.0F);
                matrices3.pop();
            }
        }
    }

    private void submitGeometry(RecoveredType34 value1_2, MatrixStack matrices2, OrderedRenderCommandQueue value3, int intValue4, PlayerEntityRenderState player5, boolean flag6, float floatValue7) {
        RecoveredType271 value8 = equippedEntry(value1_2, player5);
        if (value8 != null) {
            if (value8.placement() != null) {
                this.submitHostedModel(value8, value8.placement(), matrices2, value3, intValue4, player5);
            } else {
                matrices2.push();
                if (value1_2 == RecoveredType34.HAT) {
                    ((PlayerEntityModel) this.getContextModel()).head.applyTransform(matrices2);
                    matrices2.scale(field16160, field16161, field16162);
                    switch(value8.field16361()) {
                        case 48:
                        case 49:
                        case 50:
                        case 53:
                        case 57:
                            matrices2.translate(0.0, field16163, 0.0);
                            break;
                        case 80:
                            matrices2.translate(0.0, field16164, 0.0);
                        case 85:
                        case 98:
                            break;
                        case 88:
                        case 97:
                        case 125:
                            matrices2.translate(0.0, field16165, 0.0);
                            break;
                        case 92:
                            matrices2.translate(0.0, 0.0, field16166);
                            break;
                        case 96:
                            matrices2.translate(0.0, 0.0, field16167);
                            break;
                        default:
                            matrices2.translate(0.0, field16168, 0.0);
                    }
                } else if (value1_2 == RecoveredType34.BODYWEAR) {
                    ((PlayerEntityModel) this.getContextModel()).body.applyTransform(matrices2);
                    matrices2.translate(0.0, field16169, 0.0);
                } else if (value1_2 == RecoveredType34.WINGS) {
                    ((PlayerEntityModel) this.getContextModel()).body.applyTransform(matrices2);
                    matrices2.translate(0.0, field16170, 0.0);
                }
                RecoveredType244.operation2445(value8, matrices2, value3, intValue4, player5.isGliding, player5.isSwimming, player5.isInSneakingPose, flag6, floatValue7);
                matrices2.pop();
            }
        }
    }

    // Adaptation: retain the vanilla override represented by the original bridge.
    @Override
    public void render(MatrixStack matrices1, OrderedRenderCommandQueue value2_2, int intValue3, PlayerEntityRenderState player4, float floatValue5, float floatValue6) {
        if (!player4.spectator && (isLocal(player4) || Globals.getInstance().operation4270())) {
            float floatValue7_2 = time();
            boolean flag8 = Math.abs(player4.limbSwingAmplitude) > field16158;
            this.submitGeometry(RecoveredType34.BODYWEAR, matrices1, value2_2, intValue3, player4, flag8, floatValue7_2);
            this.submitGeometry(RecoveredType34.WINGS, matrices1, value2_2, intValue3, player4, flag8, floatValue7_2);
            this.submitGeometry(RecoveredType34.HAT, matrices1, value2_2, intValue3, player4, flag8, floatValue7_2);
            this.submitGeometry(RecoveredType34.ACCESSORY, matrices1, value2_2, intValue3, player4, flag8, floatValue7_2);
        }
    }

    private static boolean isLocal(PlayerEntityRenderState player0) {
        MinecraftClient client1 = MinecraftClient.getInstance();
        return client1.player != null && client1.player.getId() == player0.id;
    }

    private static RecoveredType271[] syncedEntries(int intValue0) {
        MinecraftClient client1_2 = MinecraftClient.getInstance();
        if (client1_2.world == null) {
            return null;
        } else {
            long timestamp2 = System.currentTimeMillis() / field16159;
            if (timestamp2 != field16155 || client1_2.world != field16156) {
                field16154.clear();
                field16155 = timestamp2;
                field16156 = client1_2.world;
            }
            RecoveredType271[] value4_2 = (RecoveredType271[]) field16154.get(intValue0);
            if (value4_2 == null) {
                value4_2 = new RecoveredType271[field16152.length];
                if (client1_2.world.getEntityById(intValue0) instanceof AbstractClientPlayerEntity player5_2) {
                    String text8 = player5_2.getGameProfile().name();
                    for (int index7 = 0; index7 < field16152.length; index7++) {
                        value4_2[index7] = Globals.getInstance().operation4264(text8, field16152[index7]);
                    }
                }
                field16154.put(intValue0, value4_2);
            }
            return value4_2;
        }
    }

    private static int layerSlot(RecoveredType34 value0) {
        for (int index1 = 0; index1 < field16152.length; index1++) {
            if (field16152[index1] == value0) {
                return index1;
            }
        }
        return 0;
    }

    public RecoveredType260(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> value1_3) {
        super(value1_3);
    }

    public static float time() {
        return (float) ((System.nanoTime() - field16151) / field16157);
    }

    private static RecoveredType271 equippedEntry(RecoveredType34 value0_2, PlayerEntityRenderState player1) {
        if (isLocal(player1)) {
            return RecoveredType32.operation953(value0_2);
        } else {
            RecoveredType271[] value2_3 = syncedEntries(player1.id);
            return value2_3 == null ? null : value2_3[layerSlot(value0_2)];
        }
    }
}
