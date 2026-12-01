package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;

@ModuleInfo(name = "AutoTool", description = "Сам берёт лучший инструмент из хотбара или инвентаря при копании блока.", category = Category.MISC)
public final class AutoTool extends Module {

    private static AutoTool field10080;

    private int field10081 = -1;

    private int field10082 = -1;

    private final EventListener<RecoveredType290> field10083 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null && !DELUXE_CLIENT.player.isCreative()) {
            if (!RecoveredType121.getInstance().operation1734()) {
                if (DELUXE_CLIENT.options.attackKey.isPressed() && DELUXE_CLIENT.crosshairTarget != null && DELUXE_CLIENT.crosshairTarget.getType() == Type.BLOCK && DELUXE_CLIENT.crosshairTarget instanceof BlockHitResult value2) {
                    BlockState value8 = DELUXE_CLIENT.world.getBlockState(value2.getBlockPos());
                    if (!value8.isAir()) {
                        int intValue4 = -1;
                        float floatValue5 = DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1682()).getMiningSpeedMultiplier(value8);
                        for (int index6 = 0; index6 < 36; index6++) {
                            float floatValue7 = DELUXE_CLIENT.player.getInventory().getStack(index6).getMiningSpeedMultiplier(value8);
                            if (floatValue7 > floatValue5 + field10084) {
                                floatValue5 = floatValue7;
                                intValue4 = index6;
                            }
                        }
                        if (intValue4 != -1 && intValue4 != RecoveredType118.operation1682()) {
                            if (this.field10081 == -1) {
                                this.field10081 = RecoveredType118.operation1682();
                            }
                            if (intValue4 < 9) {
                                RecoveredType118.operation1691(intValue4, false);
                            } else if (this.field10082 == -1) {
                                this.field10082 = intValue4;
                                RecoveredType121.getInstance().operation1746(intValue4, this.field10081, 1);
                            }
                        }
                    }
                } else if (this.field10081 != -1 && !DELUXE_CLIENT.options.attackKey.isPressed()) {
                    if (this.field10082 == -1) {
                        RecoveredType118.operation1691(this.field10081, false);
                    } else {
                        RecoveredType121.getInstance().operation1746(this.field10082, this.field10081, 1);
                    }
                    this.field10081 = -1;
                    this.field10082 = -1;
                }
            }
        }
    };

    private static final float field10084 = 0.01F;

    @Override
    protected void onEnable() {
        this.field10081 = -1;
        this.field10082 = -1;
    }

    public static AutoTool getInstance() {
        if (field10080 == null) {
            field10080 = new AutoTool();
        }
        return field10080;
    }
}
