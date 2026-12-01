package client.utils;

import client.events.RecoveredType290;
import client.modules.misc.AuctionHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class RecoveredType199 implements MinecraftAccess {

    private static RecoveredType199 field5220;

    private static final int field5221 = 36;

    private static final int field5222 = 27;

    private static final long field5223 = 100L;

    private long field5224;

    private int field5225;

    private int field5226;

    private boolean field5227;

    private boolean field5228;

    private final EventListener<RecoveredType290> field5229 = value1 -> {
        if (this.field5227) {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.currentScreen instanceof HandledScreen && DELUXE_CLIENT.player.currentScreenHandler.syncId == this.field5225 && this.field5226 > 0) {
                if (System.currentTimeMillis() - this.field5224 >= field5230) {
                    ScreenHandler value2 = DELUXE_CLIENT.player.currentScreenHandler;
                    int intValue3_2 = value2.slots.size() - 36;
                    int intValue4_2 = this.field5228 ? 0 : intValue3_2;
                    int intValue5 = this.field5228 ? intValue3_2 : intValue3_2 + 27;
                    int intValue6 = this.field5228 ? intValue3_2 : 0;
                    int intValue7 = this.field5228 ? value2.slots.size() : intValue3_2;
                    for (int index8 = intValue4_2; index8 < intValue5; index8++) {
                        ItemStack itemStack9 = ((Slot) value2.slots.get(index8)).getStack();
                        if (!itemStack9.isEmpty() && this.operation2089(value2, itemStack9, intValue6, intValue7)) {
                            RecoveredType118.operation1675(index8, 0, SlotActionType.QUICK_MOVE, false);
                            this.field5224 = System.currentTimeMillis();
                            this.field5226--;
                            return;
                        }
                    }
                    this.field5227 = false;
                }
            } else {
                this.field5227 = false;
            }
        }
    };

    private static final long field5230 = 100L;

    public boolean operation2088(Screen value1_2) {
        return (value1_2 instanceof GenericContainerScreen || value1_2 instanceof ShulkerBoxScreen) && !AuctionHelper.getInstance().operation3475(value1_2.getTitle().getString());
    }

    private boolean operation2089(ScreenHandler value1_3, ItemStack itemStack2, int intValue3, int intValue4) {
        for (int index5 = intValue3; index5 < intValue4; index5++) {
            Slot value6 = (Slot) value1_3.slots.get(index5);
            if (value6.canInsert(itemStack2)) {
                ItemStack itemStack7 = value6.getStack();
                if (itemStack7.isEmpty() || ItemStack.areItemsAndComponentsEqual(itemStack7, itemStack2) && itemStack7.getCount() < value6.getMaxItemCount(itemStack7)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static RecoveredType199 getInstance() {
        if (field5220 == null) {
            field5220 = new RecoveredType199();
        }
        return field5220;
    }

    private RecoveredType199() {
    }

    public void operation2092(boolean flag1) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.currentScreenHandler.slots.size() > 36) {
            this.field5228 = flag1;
            this.field5225 = DELUXE_CLIENT.player.currentScreenHandler.syncId;
            this.field5226 = DELUXE_CLIENT.player.currentScreenHandler.slots.size();
            this.field5227 = true;
        }
    }
}
