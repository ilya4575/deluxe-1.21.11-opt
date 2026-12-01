package client.modules.movement;

import client.events.RecoveredType145;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.mixins.ClientPlayerInteractionManagerMixin2;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType138;
import client.utils.RecoveredType171;
import client.utils.RecoveredType230;
import client.utils.RecoveredType323;
import client.utils.RecoveredType330;
import client.utils.RecoveredType7;
import client.utils.RecoveredType98;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;

@ModuleInfo(name = "Flight", description = "Полёт обычным движением с постоянной скоростью.", category = Category.MOVEMENT)
public final class Flight extends Module {

    private static Flight field4984;

    public RecoveredType311 field4985;

    public NumberSetting field4986;

    private final HashMap<BlockPos, Long> field4987 = new HashMap<>();

    private final RecoveredType98 field4988 = new RecoveredType98();

    private int field4989 = -1;

    private final EventListener<RecoveredType290> field4990 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
            if (this.field4985.operation5067(field5019)) {
                Vec3d position2 = Vec3d.ZERO;
                if (DELUXE_CLIENT.options.forwardKey.isPressed()) {
                    position2 = position2.add(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw()));
                }
                if (DELUXE_CLIENT.options.backKey.isPressed()) {
                    position2 = position2.subtract(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw()));
                }
                if (DELUXE_CLIENT.options.rightKey.isPressed()) {
                    position2 = position2.add(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw() + field5020));
                }
                if (DELUXE_CLIENT.options.leftKey.isPressed()) {
                    position2 = position2.subtract(Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw() + field5021));
                }
                if (DELUXE_CLIENT.options.jumpKey.isPressed()) {
                    position2 = position2.add(0.0, 1.0, 0.0);
                }
                if (DELUXE_CLIENT.options.sneakKey.isPressed()) {
                    position2 = position2.subtract(0.0, 1.0, 0.0);
                }
                DELUXE_CLIENT.player.setVelocity(position2.lengthSquared() > 0.0 ? position2.normalize().multiply(this.field4986.getValueRestored2131()) : Vec3d.ZERO);
            }
        }
    };

    private final EventListener<RecoveredType145> field4991 = value1_2 -> {
        if (DELUXE_CLIENT.player != null) {
            if (value1_2.getField4685() instanceof OpenScreenS2CPacket packet2 && this.field4985.operation5067(TEXT_FUNTIME) && packet2.getName().getString().contains(field5016)) {
                DELUXE_CLIENT.execute(() -> {
                    if (DELUXE_CLIENT.player != null) {
                        DELUXE_CLIENT.player.networkHandler.sendPacket(new ClickSlotC2SPacket(packet2.getSyncId(), 0, (short) 14, (byte) 0, SlotActionType.QUICK_MOVE, Int2ObjectMaps.emptyMap(), ItemStackHash.EMPTY));
                        DELUXE_CLIENT.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(packet2.getSyncId()));
                        this.field4988.operation3611(field5017);
                    }
                });
                value1_2.operation3820();
            }
        }
    };

    private final EventListener<RecoveredType277> field4992 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !this.field4987.isEmpty()) {
            this.field4987.entrySet().removeIf(value0 -> System.currentTimeMillis() - value0.getValue() > field5015 || DELUXE_CLIENT.world.getBlockState(value0.getKey()).isAir());
            for (Entry entry3 : this.field4987.entrySet()) {
                float floatValue4 = 1.0F - MathHelper.clamp((float) (System.currentTimeMillis() - (Long) entry3.getValue()) / field5012, 0.0F, 1.0F);
                Box value5 = new Box((BlockPos) entry3.getKey());
                value1_3.getField16375().push();
                value1_3.getField16375().translate(value5.minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value5.minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, value5.minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                Matrix4f value6 = value1_3.getField16375().peek().getPositionMatrix();
                VertexConsumer value7 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                float[] floatValue8 = new float[] { 0.0F, 1.0F };
                float[] floatValue9 = new float[] { 0.0F, 1.0F };
                float[] floatValue10 = new float[] { 0.0F, 1.0F };
                int[][] index11 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                for (int[] index15 : index11) {
                    for (int index19 : index15) {
                        value7.vertex(value6, floatValue8[index19 >> 2], floatValue9[index19 >> 1 & 1], floatValue10[index19 & 1]).color(RecoveredType323.operation2922(RecoveredType7.field403, field5013 * floatValue4));
                    }
                }
                VertexRendering.drawOutline(value1_3.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)), 0.0, 0.0, 0.0, RecoveredType323.operation2922(RecoveredType7.field403, floatValue4), field5014);
                DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                value1_3.getField16375().pop();
            }
        }
    };

    private static final String field4993 = "Режим";

    private static final String field4994 = "Чем держаться в воздухе.";

    private static final String field4995 = "Обычный";

    private static final String field4996 = "Обычный";

    private static final String field4997 = "Скорость";

    private static final String field4998 = "Блоков за тик полёта.";

    private static final float field4999 = 0.1F;

    private static final float field5000 = 3.0F;

    private static final float field5001 = 0.1F;

    private static final double field5002 = 0.01;

    private static final long field5003 = 2000L;

    private static final float field5004 = 90.0F;

    private static final float field5005 = 180.0F;

    private static final float field5006 = 180.0F;

    private static final float field5007 = 20.0F;

    private static final float field5008 = 20.0F;

    private static final double field5009 = 0.02;

    private static final double field5010 = 4.45;

    private static final double field5011 = 1.0E-12;

    private static final float field5012 = 200.0F;

    private static final float field5013 = 0.16F;

    private static final float field5014 = 1.5F;

    private static final long field5015 = 200L;

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String field5016 = "Блок дамагер";

    private static final long field5017 = -5000L;

    private static final double field5018 = 0.5;

    private static final String field5019 = "Обычный";

    private static final float field5020 = 90.0F;

    private static final float field5021 = 90.0F;

    private static final String field5022 = "Обычный";

    public BlockHitResult operation1988(BlockPos value1_4, Direction value2) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            BlockPos value3 = value1_4.offset(value2).toImmutable();
            Vec3d position4 = DELUXE_CLIENT.player.getEyePos();
            Box value5_2 = new Box(value3).contract(field5009);
            Direction value6_2 = value2.getOpposite();
            Vec3d position7 = new Vec3d(value6_2.getOffsetX() == 0 ? MathHelper.clamp(position4.x, value5_2.minX, value5_2.maxX) : (value6_2.getOffsetX() > 0 ? value5_2.maxX : value5_2.minX), value6_2.getOffsetY() == 0 ? MathHelper.clamp(position4.y, value5_2.minY, value5_2.maxY) : (value6_2.getOffsetY() > 0 ? value5_2.maxY : value5_2.minY), value6_2.getOffsetZ() == 0 ? MathHelper.clamp(position4.z, value5_2.minZ, value5_2.maxZ) : (value6_2.getOffsetZ() > 0 ? value5_2.maxZ : value5_2.minZ));
            BlockHitResult value8 = Box.raycast(List.of(Box.from(Vec3d.ZERO)), position4, position7, value3);
            return value8 != null && value2.equals(value8.getSide().getOpposite()) && position4.distanceTo(position7) < field5010 ? new BlockHitResult(value8.getPos().add(Vec3d.of(value2.getVector()).multiply(field5011)), value8.getSide(), value8.getBlockPos(), value8.isInsideBlock()) : null;
        } else {
            return null;
        }
    }

    private Flight() {
        this.field4985 = this.addSetting(new RecoveredType311(field4993, field4994, field4995, field4996));
        this.field4986 = this.addSetting(new NumberSetting(field4997, field4998).operation2122(field4999, field5000).operation2121(field5001).operation2114(1.0F).operation3277(() -> this.field4985.operation5067(field5022)));
    }

    private void operation1989(BlockPos value1_5, BlockState value2_2) {
        if (this.field4989 != -1) {
            RecoveredType118.operation1691(this.field4989, true);
            this.field4989 = -1;
        } else {
            Box value3_2 = new Box(value1_5).contract(field5002);
            if (value2_2.getOutlineShape(DELUXE_CLIENT.world, BlockPos.ORIGIN).isEmpty() && this.operation1999(value3_2)) {
                if (!RecoveredType121.getInstance().operation1734() && !DELUXE_CLIENT.player.getBoundingBox().contains(value1_5)) {
                    if (BlockPos.ofFloored(RecoveredType138.operation1840(2).field4529).getY() <= value1_5.getY() && this.field4988.operation3610(field5003)) {
                        int intValue4 = RecoveredType118.operation1688(Items.JIGSAW);
                        if (intValue4 != -1) {
                            this.field4988.operation3616();
                            this.field4989 = RecoveredType118.operation1682();
                            RecoveredType330.getInstance().operation3014(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), field5004), new RecoveredType171(field5005, field5006, field5007, field5008), RecoveredType330.NestedType623.Smooth);
                            RecoveredType118.operation1691(intValue4, true);
                            ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value1x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(value1_5.toCenterPos().add(0.0, field5018, 0.0), Direction.UP, value1_5, false), value1x));
                            this.field4987.put(value1_5, System.currentTimeMillis());
                            DELUXE_CLIENT.world.setBlockState(value1_5, Blocks.JIGSAW.getDefaultState());
                            ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value2x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(value3_2.getCenter(), Direction.UP, value1_5, false), value2x));
                        }
                    }
                }
            }
        }
    }

    public boolean operation1993(BlockState value1_6) {
        return !value1_6.isReplaceable() && !value1_6.onUse(DELUXE_CLIENT.world, DELUXE_CLIENT.player, new BlockHitResult(BlockPos.ORIGIN.toCenterPos(), Direction.SOUTH, BlockPos.ORIGIN, false)).isAccepted();
    }

    public static Flight getInstance() {
        if (field4984 == null) {
            field4984 = new Flight();
        }
        return field4984;
    }

    @Override
    protected void onDisable() {
        this.field4987.clear();
        if (this.field4989 != -1) {
            RecoveredType118.operation1691(this.field4989, true);
            this.field4989 = -1;
        }
    }

    @Override
    protected void onEnable() {
        this.field4987.clear();
    }

    private boolean operation1999(Box value1_7) {
        if (DELUXE_CLIENT.player.getBoundingBox().intersects(value1_7)) {
            return false;
        } else {
            for (Entity entity3 : DELUXE_CLIENT.world.getEntities()) {
                if (entity3 != DELUXE_CLIENT.player && entity3.getBoundingBox().intersects(value1_7)) {
                    return false;
                }
            }
            return true;
        }
    }
}
