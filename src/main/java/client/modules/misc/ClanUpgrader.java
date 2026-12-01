package client.modules.misc;

import client.events.RecoveredType290;
import client.mixins.MinecraftClientMixin7;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.ChatUtils;
import client.utils.RecoveredType230;
import client.utils.RecoveredType330;
import client.utils.RecoveredType51;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "ClanUpgrader", description = "Быстро прокачивает клан с помощью редстоуна и факела.", category = Category.MISC)
public final class ClanUpgrader extends Module {

    private static ClanUpgrader field5186;

    private int field5187 = -1;

    private final EventListener<RecoveredType290> field5188 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
            int intValue2 = RecoveredType118.operation1688(Items.REDSTONE);
            int intValue3 = RecoveredType118.operation1688(Items.TORCH);
            int intValue4 = intValue2 != -1 ? intValue2 : intValue3;
            if (intValue4 == -1) {
                ChatUtils.operation2021(field5189);
                this.toggle();
            } else {
                float floatValue5 = (float) (Math.sin(System.currentTimeMillis() / field5190) * (Math.abs(field5191 - DELUXE_CLIENT.player.getPitch()) / field5192)) + RecoveredType51.operation1108(field5193, field5194);
                RecoveredType230 value6 = new RecoveredType230(DELUXE_CLIENT.player.getYaw() + RecoveredType51.operation1108(field5195, 1.0F), MathHelper.clamp(field5196 + floatValue5, field5197, field5198));
                RecoveredType330.getInstance().operation3013(value6, new RecoveredType171(field5199, field5200, field5201, field5202));
                if (this.field5187 == -1) {
                    this.field5187 = RecoveredType118.operation1682();
                }
                if (RecoveredType118.operation1682() != intValue4) {
                    DELUXE_CLIENT.player.getInventory().setSelectedSlot(intValue4);
                }
                if (!(Math.hypot(Math.abs(MathHelper.wrapDegrees(value6.getField15265() - DELUXE_CLIENT.player.getYaw())), Math.abs(MathHelper.wrapDegrees(value6.getField15266() - DELUXE_CLIENT.player.getPitch()))) > 1.0)) {
                    BlockPos value7 = DELUXE_CLIENT.player.getBlockPos();
                    if (!DELUXE_CLIENT.world.getBlockState(value7).isOf(Blocks.REDSTONE_WIRE) && !DELUXE_CLIENT.world.getBlockState(value7).isOf(Blocks.TORCH)) {
                        ((MinecraftClientMixin7) DELUXE_CLIENT).invokeStartUseItem();
                    } else {
                        DELUXE_CLIENT.interactionManager.attackBlock(value7, Direction.UP);
                        DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
                    }
                }
            }
        }
    };

    private static final String field5189 = "Вам необходимо иметь факел или редстоун в хотбаре";

    private static final double field5190 = 1220.0;

    private static final float field5191 = 90.0F;

    private static final float field5192 = 8.0F;

    private static final float field5193 = -0.1F;

    private static final float field5194 = 0.1F;

    private static final float field5195 = -1.0F;

    private static final float field5196 = 88.0F;

    private static final float field5197 = -90.0F;

    private static final float field5198 = 90.0F;

    private static final float field5199 = 90.0F;

    private static final float field5200 = 90.0F;

    private static final float field5201 = 90.0F;

    private static final float field5202 = 90.0F;

    @Override
    protected void onDisable() {
        if (DELUXE_CLIENT.player != null && this.field5187 != -1) {
            DELUXE_CLIENT.player.getInventory().setSelectedSlot(this.field5187);
            this.field5187 = -1;
        }
    }

    public static ClanUpgrader getInstance() {
        if (field5186 == null) {
            field5186 = new ClanUpgrader();
        }
        return field5186;
    }

    private ClanUpgrader() {
    }
}
