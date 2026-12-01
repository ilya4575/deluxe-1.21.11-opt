package client.modules.movement;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.events.RecoveredType310;
import client.mixins.LivingEntityAccessor;
import client.mixins.ClientCommonNetworkHandlerAccessor;
import client.mixins.ClientPlayerInteractionManagerMixin2;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType138;
import client.utils.RecoveredType171;
import client.utils.RecoveredType230;
import client.utils.RecoveredType330;
import client.utils.RecoveredType98;
import java.util.ArrayList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "Spider", description = "Позволяет лазить по стенам.", category = Category.MOVEMENT)
public final class Spider extends Module {

    private static Spider field12648;

    public RecoveredType311 field12649;

    private final RecoveredType98 field12650 = new RecoveredType98();

    private final RecoveredType98 field12651 = new RecoveredType98();

    private Integer field12652;

    private BlockHitResult field12653;

    private int field12654 = -1;

    private boolean field12655;

    private boolean field12656;

    private volatile KeepAliveC2SPacket field12657;

    private volatile ClientConnection field12658;

    private volatile long field12659;

    private final EventListener<RecoveredType310> field12660 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null && this.field12649.operation5067(TEXT_LADDERS_2)) {
            this.operation4206(value1);
        }
    };

    private final EventListener<ClientTickEvent> field12661 = value1_2 -> {
        if (value1_2.operation1701()) {
            if (this.field12657 != null && System.currentTimeMillis() - this.field12659 >= MathHelper.clamp(field12683 - field12684 * this.operation4198(), 0L, field12685)) {
                this.operation4205();
            }
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
                if (this.field12656 && (!this.field12649.operation5067(TEXT_FUNTIME_8) || this.field12650.operation3610(field12686))) {
                    this.setField12656(false);
                }
                if (this.field12649.operation5067(TEXT_FUNTIME_9)) {
                    if (this.field12650.operation3610(field12687)) {
                        int intValue2 = this.operation4194();
                        if (intValue2 != -1) {
                            if (!DELUXE_CLIENT.player.getMainHandStack().isOf(Items.PLAYER_HEAD)) {
                                Box value5 = this.operation4196(RecoveredType138.operation1840(1).field4531.contract(field12688));
                                if (!this.operation4192(value5).isEmpty() && this.field12654 == -1 && !RecoveredType121.getInstance().operation1734() && this.field12651.operation3610(field12689)) {
                                    this.field12654 = intValue2;
                                    RecoveredType121.getInstance().operation1746(intValue2, RecoveredType118.operation1682(), 1);
                                    this.field12651.operation3616();
                                }
                            } else {
                                ArrayList list3 = this.operation4192(this.operation4196(DELUXE_CLIENT.player.getBoundingBox().contract(field12690)));
                                if (!list3.isEmpty()) {
                                    this.field12653 = (BlockHitResult) list3.getFirst();
                                    float[] floatValue4 = RecoveredType12.operation670(this.field12653.getPos(), DELUXE_CLIENT.player.getEyePos());
                                    RecoveredType330.getInstance().operation3014(new RecoveredType230(RecoveredType230.operation4555(), floatValue4[1]), new RecoveredType171(field12691, field12692, field12693, field12694), RecoveredType330.NestedType623.Smooth);
                                    this.field12650.operation3616();
                                    this.setField12656(true);
                                } else {
                                    if (this.field12654 != -1 && !RecoveredType121.getInstance().operation1734()) {
                                        RecoveredType121.getInstance().operation1746(this.field12654, RecoveredType118.operation1682(), 1);
                                        this.field12654 = -1;
                                        this.field12651.operation3616();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field12662 = value1_3 -> {
        if (this.field12653 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
            BlockHitResult value2 = this.field12653;
            this.field12653 = null;
            this.operation4201();
            ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value1x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, value2, value1x));
            this.field12655 = true;
        }
    };

    private final EventListener<RecoveredType162> field12663 = value1_4 -> {
        if (this.field12649.operation5067(TEXT_FUNTIME_7) && !this.field12650.operation3610(field12682)) {
            value1_4.setField4979(true);
        }
    };

    private final EventListener<RecoveredType145> field12664 = value1_5 -> {
        if (DELUXE_CLIENT.player != null && this.field12649.operation5067(TEXT_FUNTIME_6)) {
            if (value1_5.operation1876()) {
                if (value1_5.getField4685() instanceof KeepAliveC2SPacket packet4 && this.field12657 == null && DELUXE_CLIENT.getNetworkHandler() != null) {
                    this.field12659 = System.currentTimeMillis();
                    this.field12658 = ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection();
                    this.field12657 = packet4;
                    value1_5.operation3820();
                }
            } else {
                if (value1_5.getField4685() instanceof ScreenHandlerSlotUpdateS2CPacket packet2 && packet2.getSlot() == DELUXE_CLIENT.player.getInventory().getSelectedSlot() + 36 && DELUXE_CLIENT.player.getOffHandStack().getItem() == packet2.getStack().getItem() && !this.field12650.operation3610(field12681)) {
                    value1_5.operation3820();
                }
            }
        }
    };

    private static final String field12665 = "Режим";

    private static final String field12666 = "Под какую проверку подгонять залаз.";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final String TEXT_LADDERS = "Ladders";

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final long field12667 = 100L;

    private static final String field12668 = "-";

    private static final String field12669 = "\\D";

    private static final String field12670 = "\\D";

    private static final double field12671 = 0.5;

    private static final double field12672 = 0.5;

    private static final float field12673 = -59.0F;

    private static final float field12674 = 60.0F;

    private static final float field12675 = 60.0F;

    private static final float field12676 = 10.0F;

    private static final float field12677 = 10.0F;

    private static final double field12678 = 2.0;

    private static final double field12679 = 0.6;

    private static final String TEXT_FUNTIME_5 = "FunTime";

    private static final String field12680 = "Попрыгун";

    private static final String TEXT_FUNTIME_6 = "FunTime";

    private static final long field12681 = 300L;

    private static final String TEXT_FUNTIME_7 = "FunTime";

    private static final long field12682 = 100L;

    private static final long field12683 = 480L;

    private static final long field12684 = 3L;

    private static final long field12685 = 800L;

    private static final String TEXT_FUNTIME_8 = "FunTime";

    private static final long field12686 = 100L;

    private static final String TEXT_FUNTIME_9 = "FunTime";

    private static final long field12687 = 100L;

    private static final double field12688 = 1.0E-5;

    private static final long field12689 = 400L;

    private static final double field12690 = 1.0E-5;

    private static final float field12691 = 360.0F;

    private static final float field12692 = 360.0F;

    private static final float field12693 = 20.0F;

    private static final float field12694 = 20.0F;

    private static final String TEXT_LADDERS_2 = "Ladders";

    public void operation4191() {
        if (this.isEnabled() && this.field12649.operation5067(TEXT_FUNTIME_3) && DELUXE_CLIENT.player != null && this.field12655) {
            this.field12655 = false;
            this.operation4201();
            DELUXE_CLIENT.player.setVelocity(DELUXE_CLIENT.player.getVelocity().x, ((LivingEntityAccessor) DELUXE_CLIENT.player).invokeGetJumpPower(), DELUXE_CLIENT.player.getVelocity().z);
            DELUXE_CLIENT.player.setOnGround(true);
        }
    }

    private ArrayList<BlockHitResult> operation4192(Box value1_6) {
        ArrayList list2 = new ArrayList();
        for (BlockPos value4 : BlockPos.iterate(value1_6)) {
            for (Direction value8 : Direction.values()) {
                if (value8.getOffsetY() == 0 && this.operation4204(value4.offset(value8))) {
                    BlockHitResult value9 = Flight.getInstance().operation1988(value4.toImmutable(), value8);
                    if (value9 != null) {
                        list2.add(value9);
                    }
                }
            }
        }
        return list2;
    }

    public static Spider getInstance() {
        if (field12648 == null) {
            field12648 = new Spider();
        }
        return field12648;
    }

    private int operation4194() {
        return DELUXE_CLIENT.player.getOffHandStack().isOf(Items.PLAYER_HEAD) ? ((Slot) DELUXE_CLIENT.player.playerScreenHandler.slots.getLast()).id : RecoveredType118.operation1680(Items.PLAYER_HEAD);
    }

    @Override
    protected void onDisable() {
        if (this.field12652 != null) {
            RecoveredType118.operation1696(this.field12652, Hand.MAIN_HAND);
            this.field12652 = null;
        }
        if (this.field12654 != -1) {
            RecoveredType121.getInstance().operation1746(this.field12654, RecoveredType118.operation1682(), 1);
            this.field12654 = -1;
        }
        this.field12653 = null;
        this.field12655 = false;
        if (this.field12656) {
            this.setField12656(false);
        }
        this.operation4205();
    }

    private Box operation4196(Box value1_7) {
        return value1_7.withMaxY(value1_7.minY + 1.0).withMinY(value1_7.minY + field12671);
    }

    private int operation4198() {
        return DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null && DELUXE_CLIENT.getNetworkHandler().getPlayerListEntry(DELUXE_CLIENT.player.getUuid()) != null ? DELUXE_CLIENT.getNetworkHandler().getPlayerListEntry(DELUXE_CLIENT.player.getUuid()).getLatency() : 0;
    }

    public boolean operation4199() {
        return this.isEnabled() && this.field12649.operation5067(TEXT_FUNTIME_4) ? !this.field12650.operation3610(field12667) : false;
    }

    private void operation4201() {
        if (DELUXE_CLIENT.world != null && DELUXE_CLIENT.getNetworkHandler() != null) {
            ScoreboardObjective value1_10 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            if (value1_10 != null) {
                String[] text2 = value1_10.getDisplayName().getString().split(field12668);
                if (text2.length >= 2 && !text2[1].replaceAll(field12669, "").isEmpty() && Integer.parseInt(text2[1].replaceAll(field12670, "")) > 100) {
                    ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection().send(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), null);
                }
            }
        }
    }

    private void setField12656(boolean flag1) {
        this.field12656 = flag1;
        DELUXE_CLIENT.options.sneakKey.setPressed(flag1);
    }

    private boolean operation4204(BlockPos value1_8) {
        BlockState value2_2 = DELUXE_CLIENT.world.getBlockState(value1_8);
        return Flight.getInstance().operation1993(value2_2) && !value2_2.getOutlineShape(DELUXE_CLIENT.world, BlockPos.ORIGIN).isEmpty();
    }

    private void operation4205() {
        KeepAliveC2SPacket packet1 = this.field12657;
        ClientConnection value2_3 = this.field12658;
        this.field12657 = null;
        this.field12658 = null;
        if (packet1 != null && value2_3 != null && DELUXE_CLIENT.getNetworkHandler() != null && ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection() == value2_3) {
            value2_3.send(packet1, null);
        }
    }

    private void operation4206(RecoveredType310 value1_9) {
        int intValue2_2 = RecoveredType118.operation1680(Items.LADDER);
        if (intValue2_2 != -1) {
            if (!DELUXE_CLIENT.player.getMainHandStack().isOf(Items.LADDER)) {
                this.field12652 = intValue2_2;
                RecoveredType118.operation1696(intValue2_2, Hand.MAIN_HAND);
            } else if (DELUXE_CLIENT.options.jumpKey.isPressed()) {
                Vec3d position3 = new Vec3d(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getY() + 1.0, DELUXE_CLIENT.player.getZ());
                BlockHitResult value4_2 = DELUXE_CLIENT.world.raycast(new RaycastContext(position3, position3.add(Vec3d.of(DELUXE_CLIENT.player.getHorizontalFacing().getVector()).multiply(field12672)), ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player));
                if (value4_2.getType() != Type.BLOCK) {
                    return;
                }
                RecoveredType330.getInstance().operation3014(new RecoveredType230(RecoveredType12.operation670(value4_2.getPos(), DELUXE_CLIENT.player.getEyePos())[0], field12673), new RecoveredType171(field12674, field12675, field12676, field12677), RecoveredType330.NestedType623.Empty);
                if (!DELUXE_CLIENT.player.horizontalCollision && DELUXE_CLIENT.world.getBlockState(value4_2.getBlockPos().offset(value4_2.getSide())).isAir()) {
                    DELUXE_CLIENT.interactionManager.interactBlock(DELUXE_CLIENT.player, Hand.MAIN_HAND, value4_2);
                    DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
                    this.field12650.operation3616();
                }
                if (DELUXE_CLIENT.world.getBlockState(BlockPos.ofFloored(DELUXE_CLIENT.player.getX(), (DELUXE_CLIENT.player.getBoundingBox().minY + DELUXE_CLIENT.player.getBoundingBox().maxY) / field12678, DELUXE_CLIENT.player.getZ())).isOf(Blocks.LADDER)) {
                    value1_9.setField7901(true);
                    DELUXE_CLIENT.player.setOnGround(true);
                    value1_9.setField7899(field12679);
                    value1_9.setField11298(true);
                }
            }
        }
    }

    private Spider() {
        this.field12649 = this.addSetting(new RecoveredType311(field12665, field12666, TEXT_FUNTIME, TEXT_FUNTIME_2, TEXT_LADDERS));
    }

    @Override
    protected void onEnable() {
        this.field12653 = null;
        this.field12655 = false;
        if (this.field12649.operation5067(TEXT_FUNTIME_5) && DELUXE_CLIENT.player != null) {
            StatusEffectInstance value1_11 = DELUXE_CLIENT.player.getStatusEffect(StatusEffects.JUMP_BOOST);
            if (value1_11 == null || value1_11.getDuration() <= 200) {
                int intValue2_3 = RecoveredType118.operation1690(value0 -> {
                    EquippableComponent value1x_2 = (EquippableComponent) value0.get(DataComponentTypes.EQUIPPABLE);
                    return value1x_2 != null && value1x_2.slot() == EquipmentSlot.FEET && ((LoreComponent) value0.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).toString().contains(field12680);
                });
                if (intValue2_3 != -1) {
                    RecoveredType121.getInstance().operation1743(intValue2_3, 8, 1);
                }
            }
        }
    }
}
