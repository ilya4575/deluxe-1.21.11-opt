package client.modules.player;

import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.mixins.PlayerListEntryMixin;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType267;
import client.utils.RecoveredType323;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType95;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdatePlayerAbilitiesC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.GameMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "GodMode", description = "Оставляет модельку на месте и 7 секунд даёт летать сквозь блоки, пока сервер видит тебя стоящим.", category = Category.PLAYER)
public final class GodMode extends Module {

    private static GodMode field3234;

    private OtherClientPlayerEntity field3235;

    private Vec3d field3236;

    private GameMode field3237;

    private long field3238;

    private final EventListener<RecoveredType290> field3239 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.isAlive()) {
            if (System.currentTimeMillis() - this.field3238 >= field3252) {
                ChatUtils.operation2021(field3253);
                this.field3236 = DELUXE_CLIENT.player.getEntityPos();
                DELUXE_CLIENT.player.networkHandler.getConnection().send(new PositionAndOnGround(this.field3236, DELUXE_CLIENT.player.isOnGround(), DELUXE_CLIENT.player.horizontalCollision), null);
                this.setEnabledWithCallbacks(false);
            } else {
                Vec3d position2 = Vec3d.ZERO;
                if (DELUXE_CLIENT.options.forwardKey.isPressed()) {
                    position2 = position2.add(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw()));
                }
                if (DELUXE_CLIENT.options.backKey.isPressed()) {
                    position2 = position2.subtract(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw()));
                }
                if (DELUXE_CLIENT.options.rightKey.isPressed()) {
                    position2 = position2.add(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw() + field3254));
                }
                if (DELUXE_CLIENT.options.leftKey.isPressed()) {
                    position2 = position2.subtract(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw() + field3255));
                }
                DELUXE_CLIENT.player.setVelocity((position2.lengthSquared() > 0.0 ? position2.normalize().multiply(field3256) : Vec3d.ZERO).add(0.0, DELUXE_CLIENT.options.sneakKey.isPressed() ? field3257 : (DELUXE_CLIENT.options.jumpKey.isPressed() ? field3258 : 0.0), 0.0));
            }
        } else {
            this.setEnabledWithCallbacks(false);
        }
    };

    private final EventListener<RecoveredType145> field3240 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !(value1_2.getField4685() instanceof GameJoinS2CPacket) && !(value1_2.getField4685() instanceof PlayerRespawnS2CPacket)) {
            if (value1_2.operation1876() && (value1_2.getField4685() instanceof PlayerMoveC2SPacket || value1_2.getField4685() instanceof UpdatePlayerAbilitiesC2SPacket || value1_2.getField4685() instanceof PlayerInputC2SPacket)) {
                value1_2.operation3820();
            }
            if (value1_2.getField4685() instanceof PlayerPositionLookS2CPacket) {
                value1_2.operation3820();
            }
        } else {
            DELUXE_CLIENT.execute(() -> this.setEnabledWithCallbacks(false));
        }
    };

    private final EventListener<RecoveredType202> field3241 = value1_3 -> {
        if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && this.field3236 != null) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, (int) Math.ceil((field3245 - (System.currentTimeMillis() - this.field3238)) / field3246) + "с", value1_3.getField5233() * RecoveredType70.operation3202() / RecoveredType70.operation3203() / 2.0F - RecoveredType267.operation4834(RecoveredType95.SEMI, (int) Math.ceil((field3247 - (System.currentTimeMillis() - this.field3238)) / field3248) + "с", field3249) / 2.0F, value1_3.getField5234() * RecoveredType70.operation3202() / RecoveredType70.operation3203() / 2.0F - field3250, field3251, -1);
        }
    };

    private final EventListener<RecoveredType277> field3242 = value1_4 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field3235 != null) {
            value1_4.getField16375().push();
            value1_4.getField16375().translate(this.field3235.getBoundingBox().minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, this.field3235.getBoundingBox().minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, this.field3235.getBoundingBox().minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
            Matrix4f value2 = value1_4.getField16375().peek().getPositionMatrix();
            float[] floatValue3 = new float[] { 0.0F, (float) this.field3235.getBoundingBox().getLengthX() };
            float[] floatValue4 = new float[] { 0.0F, (float) this.field3235.getBoundingBox().getLengthY() };
            float[] floatValue5 = new float[] { 0.0F, (float) this.field3235.getBoundingBox().getLengthZ() };
            VertexConsumer value6 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
            int[][] intValue7 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
            for (int[] index11 : intValue7) {
                for (int index15 : index11) {
                    value6.vertex(value2, floatValue3[index15 >> 2], floatValue4[index15 >> 1 & 1], floatValue5[index15 & 1]).color(RecoveredType323.operation2922(RecoveredType7.field403, field3243));
                }
            }
            VertexRendering.drawOutline(value1_4.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, floatValue3[1], floatValue4[1], floatValue5[1])), 0.0, 0.0, 0.0, RecoveredType323.operation2922(RecoveredType7.field403, field3244), 2.0F);
            DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
            value1_4.getField16375().pop();
        }
    };

    private static final float field3243 = 0.16F;

    private static final float field3244 = 0.85F;

    private static final long field3245 = 7000L;

    private static final double field3246 = 1000.0;

    private static final long field3247 = 7000L;

    private static final double field3248 = 1000.0;

    private static final float field3249 = 8.0F;

    private static final float field3250 = 30.0F;

    private static final float field3251 = 8.0F;

    private static final long field3252 = 7000L;

    private static final String field3253 = "§a7 секунд прошли §7— §bGodMode §7выключен.";

    private static final float field3254 = 90.0F;

    private static final float field3255 = 90.0F;

    private static final double field3256 = 1.5;

    private static final double field3257 = -1.125;

    private static final double field3258 = 1.125;

    @Override
    protected void onDisable() {
        if (this.field3235 != null) {
            if (DELUXE_CLIENT.player != null) {
                if (DELUXE_CLIENT.player.networkHandler.getPlayerListEntry(DELUXE_CLIENT.player.getUuid()) != null) {
                    ((PlayerListEntryMixin) DELUXE_CLIENT.player.networkHandler.getPlayerListEntry(DELUXE_CLIENT.player.getUuid())).invokeSetGameMode(this.field3237);
                }
                DELUXE_CLIENT.interactionManager.setGameMode(this.field3237);
                DELUXE_CLIENT.player.setVelocity(Vec3d.ZERO);
                DELUXE_CLIENT.player.setPosition(this.field3236.x, this.field3236.y, this.field3236.z);
                DELUXE_CLIENT.player.setSneaking(false);
            }
            this.field3235.discard();
            this.field3235 = null;
            this.field3236 = null;
        }
    }

    private GodMode() {
    }

    @Override
    protected void onEnable() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !DELUXE_CLIENT.player.hasVehicle()) {
            this.field3236 = DELUXE_CLIENT.player.getEntityPos();
            this.field3237 = DELUXE_CLIENT.interactionManager.getCurrentGameMode();
            if (DELUXE_CLIENT.player.networkHandler.getPlayerListEntry(DELUXE_CLIENT.player.getUuid()) != null) {
                ((PlayerListEntryMixin) DELUXE_CLIENT.player.networkHandler.getPlayerListEntry(DELUXE_CLIENT.player.getUuid())).invokeSetGameMode(GameMode.SPECTATOR);
            }
            this.field3235 = new OtherClientPlayerEntity(DELUXE_CLIENT.world, new GameProfile(UUID.randomUUID(), DELUXE_CLIENT.player.getGameProfile().name()));
            this.field3235.setId(-777);
            this.field3235.getInventory().clone(DELUXE_CLIENT.player.getInventory());
            this.field3235.setHealth(DELUXE_CLIENT.player.getHealth());
            this.field3235.setAbsorptionAmount(DELUXE_CLIENT.player.getAbsorptionAmount());
            this.field3235.refreshPositionAndAngles(this.field3236.x, this.field3236.y, this.field3236.z, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch());
            this.field3235.setHeadYaw(DELUXE_CLIENT.player.getHeadYaw());
            DELUXE_CLIENT.world.addEntity(this.field3235);
            DELUXE_CLIENT.interactionManager.setGameMode(GameMode.ADVENTURE);
            DELUXE_CLIENT.player.setSneaking(true);
            this.field3238 = System.currentTimeMillis();
        } else {
            this.setEnabledWithCallbacks(false);
        }
    }

    public static GodMode getInstance() {
        if (field3234 == null) {
            field3234 = new GodMode();
        }
        return field3234;
    }
}
