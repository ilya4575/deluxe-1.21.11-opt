package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;

@ModuleInfo(name = "AutoEat", description = "Сам ест из хотбара, когда голод падает ниже порога.", category = Category.MISC)
public final class AutoEat extends Module {

    private static AutoEat field1547;

    public RecoveredType2 field1548;

    private int field1549 = -1;

    private boolean field1550;

    private final EventListener<RecoveredType290> field1551 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null && !DELUXE_CLIENT.player.isCreative() && !DELUXE_CLIENT.player.isSpectator()) {
            boolean flag2 = DELUXE_CLIENT.player.getHungerManager().getFoodLevel() <= this.field1548.operation2119();
            if (!this.field1550) {
                if (!flag2) {
                    return;
                }
                int intValue3 = this.operation997();
                if (intValue3 == -1) {
                    return;
                }
                this.field1549 = RecoveredType118.operation1682();
                if (intValue3 != this.field1549) {
                    RecoveredType118.operation1691(intValue3, false);
                }
                this.field1550 = true;
            }
            if (!DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1682()).contains(DataComponentTypes.FOOD)) {
                int intValue5 = this.operation997();
                if (intValue5 == -1) {
                    this.operation999();
                    return;
                }
                RecoveredType118.operation1691(intValue5, false);
            }
            if (!DELUXE_CLIENT.player.isUsingItem() && DELUXE_CLIENT.interactionManager.interactItem(DELUXE_CLIENT.player, Hand.MAIN_HAND) instanceof Success value6 && value6.swingSource() == SwingSource.CLIENT) {
                DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
            }
            if (!flag2 && !DELUXE_CLIENT.player.isUsingItem()) {
                this.operation999();
            }
        } else {
            this.operation999();
        }
    };

    private static final String field1552 = "Голод";

    private static final String field1553 = "Есть, когда уровень голода не выше этого.";

    private static final double field1554 = 16.0;

    private static final double field1555 = 19.0;

    @Override
    protected void onDisable() {
        this.operation999();
    }

    private AutoEat() {
        this.field1548 = this.addSetting(new RecoveredType2(field1552, field1553, field1554, 1.0, field1555, 1.0));
    }

    private int operation997() {
        int intValue1 = -1;
        int intValue2 = 0;
        for (int index5 = 0; index5 < 9; index5++) {
            ItemStack itemStack3 = DELUXE_CLIENT.player.getInventory().getStack(index5);
            FoodComponent value4 = (FoodComponent) itemStack3.get(DataComponentTypes.FOOD);
            if (value4 != null && !itemStack3.isOf(Items.ROTTEN_FLESH) && !itemStack3.isOf(Items.SPIDER_EYE) && !itemStack3.isOf(Items.POISONOUS_POTATO) && !itemStack3.isOf(Items.PUFFERFISH) && !itemStack3.isOf(Items.CHORUS_FRUIT) && value4.nutrition() > intValue2) {
                intValue2 = value4.nutrition();
                intValue1 = index5;
            }
        }
        return intValue1;
    }

    private void operation999() {
        if (this.field1550) {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.player.isUsingItem()) {
                DELUXE_CLIENT.interactionManager.stopUsingItem(DELUXE_CLIENT.player);
            }
            int intValue1_2 = this.field1549;
            if (intValue1_2 != -1 && intValue1_2 != RecoveredType118.operation1682()) {
                RecoveredType118.operation1691(intValue1_2, false);
            }
        }
        this.field1550 = false;
        this.field1549 = -1;
    }

    public static AutoEat getInstance() {
        if (field1547 == null) {
            field1547 = new AutoEat();
        }
        return field1547;
    }
}
