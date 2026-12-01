package client.utils;

import client.modules.misc.Globals;
import java.util.HashMap;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AfterEntities;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType196 {

    private static final long field5120 = 50L;

    private static final HashMap<UUID, RecoveredType271> field5121 = new HashMap<>();

    private static long field5122 = RecoveredType196.field5130;

    private static Object field5123;

    private static final double field5124 = -3.0;

    private static final double field5125 = -2.0;

    private static final double field5126 = -1.0;

    private static final double field5127 = -0.5;

    private static final double field5128 = -1.0;

    private static final long field5129 = 50L;

    private static final long field5130 = Long.MIN_VALUE;

    public static void operation2054() {
        ClientTickEvents.END_CLIENT_TICK.register((EndTick) value0 -> RecoveredType179.getField11942().operation4025(value0));
        WorldRenderEvents.AFTER_ENTITIES.register((AfterEntities) value0_2 -> {
            MinecraftClient client1 = MinecraftClient.getInstance();
            if (client1.player != null && client1.world != null) {
                RecoveredType179.getField11942().operation4012(value0_2.matrices(), value0_2.consumers(), client1);
                if (!client1.options.getPerspective().isFirstPerson()) {
                    operation2055(value0_2.matrices(), value0_2.consumers(), client1, client1.player, RecoveredType32.operation953(RecoveredType34.PET));
                }
                if (Globals.getInstance().operation4270()) {
                    long timestamp2 = System.currentTimeMillis() / field5129;
                    if (timestamp2 != field5122 || client1.world != field5123) {
                        field5121.clear();
                        field5122 = timestamp2;
                        field5123 = client1.world;
                    }
                    for (AbstractClientPlayerEntity player5 : client1.world.getPlayers()) {
                        if (player5 != client1.player && !player5.isSpectator() && !player5.isInvisible()) {
                            RecoveredType271 value6;
                            if (field5121.containsKey(player5.getUuid())) {
                                value6 = field5121.get(player5.getUuid());
                            } else {
                                value6 = Globals.getInstance().operation4264(player5.getGameProfile().name(), RecoveredType34.PET);
                                field5121.put(player5.getUuid(), value6);
                            }
                            operation2055(value0_2.matrices(), value0_2.consumers(), client1, player5, value6);
                        }
                    }
                }
            }
        });
    }

    private static void operation2055(MatrixStack matrices0, VertexConsumerProvider value1, MinecraftClient client2, AbstractClientPlayerEntity player3, RecoveredType271 value4) {
        if (value4 != null && value4.placement() == null) {
            float floatValue5 = client2.getRenderTickCounter().getTickProgress(false);
            Vec3d position6 = player3.getLerpedPos(floatValue5);
            Vec3d position7 = client2.gameRenderer.getCamera().getCameraPos();
            RecoveredType64.NestedType480 value8 = RecoveredType64.operation1320(value4);
            if (value8 != null) {
                matrices0.push();
                matrices0.translate(position6.x - position7.x, position6.y - position7.y, position6.z - position7.z);
                matrices0.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-player3.getLerpedYaw(floatValue5)));
                matrices0.translate(value8.field3231(), player3.getHeight() - value8.field3232(), value8.field3233());
                switch(value4.field16361()) {
                    case 45:
                    case 46:
                    case 90:
                        matrices0.translate(0.0, field5124, 0.0);
                        break;
                    case 132:
                        matrices0.translate(0.0, field5125, 0.0);
                        break;
                    case 133:
                        matrices0.translate(field5126, field5127, 0.0);
                        break;
                    case 134:
                    case 135:
                        matrices0.translate(field5128, 0.0, 0.0);
                }
                RecoveredType244.operation2447(value4, matrices0, value1, WorldRenderer.getLightmapCoordinates(client2.world, BlockPos.ofFloored(position6)), player3.isGliding(), player3.isSwimming(), player3.isSneaking(), RecoveredType269.operation2628(player3), RecoveredType260.time());
                matrices0.pop();
            }
        }
    }

    private RecoveredType196() {
    }
}
