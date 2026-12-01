package client.modules.combat;

import client.events.RecoveredType145;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.mixins.EntityS2CPacketAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.utils.EventListener;
import client.utils.RecoveredType323;
import client.utils.RecoveredType7;
import client.utils.RecoveredType98;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;

@ModuleInfo(name = "BackTrack", description = "Замораживает цель на прошлой позиции, реальную показывает боксом.", category = Category.COMBAT)
public final class BackTrack extends Module {

    private static BackTrack field13522;

    public RecoveredType2 field13523;

    public RecoveredType2 field13524;

    public BooleanSetting field13525;

    private volatile int field13526 = -1;

    private volatile Vec3d field13527;

    private final CopyOnWriteArrayList<BackTrack.NestedType566> field13528 = new CopyOnWriteArrayList<>();

    private final RecoveredType98 field13529 = new RecoveredType98();

    private Box field13530;

    private float field13531;

    private long field13532;

    private final EventListener<RecoveredType145> field13533 = value1 -> {
        if (!value1.operation1876()) {
            if (value1.getField4685() instanceof PlayerPositionLookS2CPacket) {
                this.field13526 = -1;
                this.field13527 = null;
            } else if (this.field13526 != -1) {
                Packet packet2 = value1.getField4685();
                if (packet2 instanceof EntityS2CPacket entity4 && ((EntityS2CPacketAccessor) entity4).entityId() == this.field13526) {
                    if (entity4.isPositionChanged() && this.field13527 != null) {
                        this.field13527 = this.field13527.add(entity4.getDeltaX() / field13565, entity4.getDeltaY() / field13566, entity4.getDeltaZ() / field13567);
                    }
                } else if (packet2 instanceof EntityPositionSyncS2CPacket entity5 && entity5.id() == this.field13526) {
                    this.field13527 = entity5.values().position();
                } else if (packet2 instanceof EntityPositionS2CPacket entity6 && entity6.entityId() == this.field13526) {
                    if (entity6.relatives().isEmpty()) {
                        this.field13527 = entity6.change().position();
                    }
                } else if (!(packet2 instanceof EntityVelocityUpdateS2CPacket entity3_2) || entity3_2.getEntityId() != this.field13526) {
                    return;
                }
                this.field13528.add(new BackTrack.NestedType566(packet2, System.currentTimeMillis()));
                value1.operation3820();
            }
        }
    };

    private final EventListener<RecoveredType290> field13534 = value1_2 -> {
        if (this.field13523.operation2127()) {
            this.field13523.operation2114(field13563);
        }
        Entity entity2 = this.field13526 != -1 && DELUXE_CLIENT.world != null ? DELUXE_CLIENT.world.getEntityById(this.field13526) : null;
        boolean flag3 = entity2 != null && this.field13527 != null && DELUXE_CLIENT.player != null && this.field13527.squaredDistanceTo(DELUXE_CLIENT.player.getEntityPos()) < entity2.getEntityPos().squaredDistanceTo(DELUXE_CLIENT.player.getEntityPos());
        this.operation4378(entity2 != null && !flag3 ? (long) this.field13523.getValueRestored2128() : 0L);
        if (this.field13526 != -1) {
            if (entity2 == null || !entity2.isAlive() || DELUXE_CLIENT.player == null || this.field13529.operation3610(field13564) || this.field13527 != null && this.field13527.distanceTo(entity2.getEntityPos()) > this.field13524.getValueRestored2128()) {
                this.operation4375();
            }
        }
    };

    private final EventListener<RecoveredType277> field13535 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field13525.isValueRestored1601()) {
            float floatValue2 = Math.max(1.0F, Math.min((float) (System.currentTimeMillis() - this.field13532), field13548)) / field13549;
            this.field13532 = System.currentTimeMillis();
            Entity entity3 = this.field13526 == -1 ? null : DELUXE_CLIENT.world.getEntityById(this.field13526);
            Vec3d position4 = this.field13527;
            Box value5 = entity3 != null && position4 != null && !(position4.distanceTo(entity3.getEntityPos()) < field13550) ? entity3.getBoundingBox().offset(position4.subtract(entity3.getEntityPos())) : null;
            if (value5 != null) {
                this.field13530 = this.field13530 != null && !(this.field13531 < field13551) ? new Box(MathHelper.lerp(Math.min(1.0F, field13552 * floatValue2), this.field13530.minX, value5.minX), MathHelper.lerp(Math.min(1.0F, field13553 * floatValue2), this.field13530.minY, value5.minY), MathHelper.lerp(Math.min(1.0F, field13554 * floatValue2), this.field13530.minZ, value5.minZ), MathHelper.lerp(Math.min(1.0F, field13555 * floatValue2), this.field13530.maxX, value5.maxX), MathHelper.lerp(Math.min(1.0F, field13556 * floatValue2), this.field13530.maxY, value5.maxY), MathHelper.lerp(Math.min(1.0F, field13557 * floatValue2), this.field13530.maxZ, value5.maxZ)) : value5;
            }
            this.field13531 = MathHelper.clamp(this.field13531 + (value5 == null ? field13558 : field13559) * floatValue2, 0.0F, 1.0F);
            if (this.field13530 != null && !(this.field13531 < field13560)) {
                value1_3.getField16375().push();
                value1_3.getField16375().translate(this.field13530.minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, this.field13530.minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, this.field13530.minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                Matrix4f value6 = value1_3.getField16375().peek().getPositionMatrix();
                VertexConsumer value7 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                float[] floatValue8 = new float[] { 0.0F, (float) (this.field13530.maxX - this.field13530.minX) };
                float[] floatValue9 = new float[] { 0.0F, (float) (this.field13530.maxY - this.field13530.minY) };
                float[] floatValue10 = new float[] { 0.0F, (float) (this.field13530.maxZ - this.field13530.minZ) };
                int[][] intValue11 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                for (int[] index15 : intValue11) {
                    for (int index19 : index15) {
                        value7.vertex(value6, floatValue8[index19 >> 2], floatValue9[index19 >> 1 & 1], floatValue10[index19 & 1]).color(RecoveredType323.operation2922(RecoveredType7.field403, field13561 * this.field13531));
                    }
                }
                VertexRendering.drawOutline(value1_3.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, floatValue8[1], floatValue9[1], floatValue10[1])), 0.0, 0.0, 0.0, RecoveredType323.operation2922(RecoveredType7.field403, field13562 * this.field13531), 2.0F);
                DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                value1_3.getField16375().pop();
            }
        } else {
            this.field13530 = null;
            this.field13531 = 0.0F;
        }
    };

    private static final String field13536 = "Задержка";

    private static final double field13537 = 10.0;

    private static final double field13538 = 10.0;

    private static final double field13539 = 600.0;

    private static final double field13540 = 10.0;

    private static final String field13541 = "Максимальный отрыв";

    private static final double field13542 = 3.7;

    private static final double field13543 = 0.5;

    private static final double field13544 = 6.0;

    private static final double field13545 = 0.1;

    private static final String field13546 = "Показывать бокс";

    private static final String field13547 = "Рисует реальную позицию цели боксом.";

    private static final float field13548 = 100.0F;

    private static final float field13549 = 16.666666F;

    private static final double field13550 = 0.3;

    private static final float field13551 = 0.003921569F;

    private static final float field13552 = 0.45F;

    private static final float field13553 = 0.45F;

    private static final float field13554 = 0.45F;

    private static final float field13555 = 0.45F;

    private static final float field13556 = 0.45F;

    private static final float field13557 = 0.45F;

    private static final float field13558 = -0.25F;

    private static final float field13559 = 0.25F;

    private static final float field13560 = 0.003921569F;

    private static final float field13561 = 0.14F;

    private static final float field13562 = 0.85F;

    private static final float field13563 = 10.0F;

    private static final long field13564 = 1500L;

    private static final double field13565 = 4096.0;

    private static final double field13566 = 4096.0;

    private static final double field13567 = 4096.0;

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private BackTrack() {
        this.field13523 = this.addSetting(new RecoveredType2(field13536, "", field13537, field13538, field13539, field13540));
        this.field13524 = this.addSetting(new RecoveredType2(field13541, "", field13542, field13543, field13544, field13545));
        this.field13525 = this.addSetting(new BooleanSetting(field13546, field13547, false));
        this.field13523.operation2111(() -> AttackAura.getInstance().field8659.operation5067(TEXT_SPOOKYTIME));
    }

    private void operation4375() {
        this.operation4378(0L);
        this.field13526 = -1;
        this.field13527 = null;
    }

    @Override
    protected void onDisable() {
        this.operation4375();
        this.field13530 = null;
        this.field13531 = 0.0F;
    }

    private void operation4378(long longValue1) {
        for (BackTrack.NestedType566 value4 : this.field13528) {
            if (System.currentTimeMillis() - value4.field13569 < longValue1) {
                break;
            }
            if (DELUXE_CLIENT.getNetworkHandler() != null) {
                ((net.minecraft.network.packet.Packet) value4.field13568).apply(DELUXE_CLIENT.getNetworkHandler());
            }
            this.field13528.remove(value4);
        }
    }

    public void operation4379(Entity entity1) {
        if (this.isEnabled() && entity1 instanceof LivingEntity && entity1 != DELUXE_CLIENT.player) {
            if (entity1.getId() != this.field13526) {
                this.operation4375();
                this.field13526 = entity1.getId();
                this.field13527 = entity1.getTrackedPosition().getPos();
            }
            this.field13529.operation3616();
        }
    }

    public static BackTrack getInstance() {
        if (field13522 == null) {
            field13522 = new BackTrack();
        }
        return field13522;
    }

    private static final class NestedType566 {

        private final Packet<?> field13568;

        private final long field13569;

        @Generated
        public NestedType566(Packet<?> packet1, long longValue2) {
            this.field13568 = packet1;
            this.field13569 = longValue2;
        }
    }
}
