package client.utils;

import client.events.EventBus;
import client.events.RecoveredType290;
import java.util.ArrayList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.slot.SlotActionType;

public class RecoveredType121 implements MinecraftAccess {

    private static RecoveredType121 field4293;

    private final ArrayList<RecoveredType121.NestedType504> field4294 = new ArrayList<>();

    private boolean field4295;

    private final EventListener<RecoveredType290> field4296 = value1 -> {
        if (!this.field4294.isEmpty() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            RecoveredType121.NestedType504 value2 = this.field4294.get(0);
            if (RecoveredType56.getInstance().getField2900() < value2.field4299) {
                this.field4295 = false;
                int intValue3_13 = !value2.field4301.isEmpty() && !ItemStack.areItemsAndComponentsEqual(DELUXE_CLIENT.player.getInventory().getStack(value2.field4297), value2.field4301) ? RecoveredType118.operation1686(value1x -> ItemStack.areItemsAndComponentsEqual(value1x, value2.field4301), 0, 35) : value2.field4297;
                if (intValue3_13 != -1 && (intValue3_13 != value2.field4298 || value2.field4300)) {
                    int intValue4_4 = this.operation1740(intValue3_13);
                    int intValue5_3 = value2.field4300 ? value2.field4298 : this.operation1740(value2.field4298);
                    if (!value2.field4304.isEmpty()) {
                        this.operation1745(value2.field4304, value2.field4298);
                    } else if (value2.field4302 != -1) {
                        this.operation1741(value2, intValue4_4, intValue5_3);
                    } else if (!value2.field4305 && DELUXE_CLIENT.player.playerScreenHandler.getSlot(intValue4_4).getStack().get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
                        this.operation1737(intValue4_4, 1, SlotActionType.PICKUP);
                        this.operation1737(intValue5_3, 0, SlotActionType.PICKUP);
                        if (!DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
                            this.operation1737(intValue4_4, 0, SlotActionType.PICKUP);
                        }
                    } else {
                        int intValue6 = this.operation1733(value2.field4298, intValue5_3);
                        if (intValue6 != -1) {
                            this.operation1737(intValue4_4, intValue6, SlotActionType.SWAP);
                        } else {
                            int intValue7 = this.operation1733(intValue3_13, intValue4_4);
                            if (intValue7 != -1) {
                                this.operation1737(intValue5_3, intValue7, SlotActionType.SWAP);
                            } else if (intValue4_4 != intValue5_3) {
                                this.operation1737(intValue4_4, 0, SlotActionType.SWAP);
                                this.operation1737(intValue5_3, 0, SlotActionType.SWAP);
                                this.operation1737(intValue4_4, 0, SlotActionType.SWAP);
                            }
                        }
                    }
                    DELUXE_CLIENT.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(DELUXE_CLIENT.player.currentScreenHandler.syncId));
                    this.operation1742(value2);
                } else {
                    this.operation1742(value2);
                }
            }
        }
    };

    private int operation1733(int intValue1, int intValue2) {
        if (intValue1 == 40 || intValue1 == 45 || intValue2 == 45) {
            return 40;
        } else {
            return intValue2 >= 36 && intValue2 <= 44 ? intValue2 - 36 : -1;
        }
    }

    public boolean operation1734() {
        return !this.field4294.isEmpty();
    }

    public void operation1735(int intValue1_2, int intValue2_2, int intValue3, int intValue4, int intValue5) {
        if (intValue3 != -1 && intValue4 != -1) {
            this.operation1738(new RecoveredType121.NestedType504(intValue1_2, intValue2_2, intValue3, intValue4, intValue5));
        }
    }

    private RecoveredType121() {
    }

    private void operation1737(int intValue1_3, int intValue2_3, SlotActionType value3) {
        if (intValue1_3 != -1 && intValue2_3 != -1) {
            if (this.field4295) {
                DELUXE_CLIENT.player.playerScreenHandler.nextRevision();
            }
            this.field4295 = true;
            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, intValue1_3, intValue2_3, value3, DELUXE_CLIENT.player);
        }
    }

    private void operation1738(RecoveredType121.NestedType504 value1_2) {
        if (value1_2.field4297 != -1 && value1_2.field4298 != -1) {
            if (this.field4294.isEmpty() && value1_2.field4299 > 0) {
                RecoveredType56.getInstance().setField2900(value1_2.field4299);
            }
            this.field4294.add(value1_2);
        }
    }

    public void operation1739(int intValue1_4, int intValue2_4, int intValue3_2) {
        this.operation1738(new RecoveredType121.NestedType504(intValue1_4, intValue2_4, intValue3_2, true));
    }

    private int operation1740(int intValue1_5) {
        return intValue1_5 >= 0 && intValue1_5 <= 8 ? intValue1_5 + 36 : intValue1_5;
    }

    private void operation1741(RecoveredType121.NestedType504 value1_3, int intValue2_5, int intValue3_3) {
        int intValue4_5 = this.operation1740(value1_3.field4302);
        int intValue5_4 = this.operation1733(value1_3.field4298, intValue3_3);
        if (value1_3.field4303 == -1) {
            this.operation1737(intValue4_5, intValue5_4, SlotActionType.SWAP);
        } else if (DELUXE_CLIENT.player.getInventory().getStack(value1_3.field4302).isEmpty() && DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
            if (BundleItem.getSelectedStackIndex(DELUXE_CLIENT.player.playerScreenHandler.getSlot(intValue2_5).getStack()) != value1_3.field4303) {
                DELUXE_CLIENT.player.playerScreenHandler.selectBundleStack(intValue2_5, value1_3.field4303);
                DELUXE_CLIENT.player.networkHandler.sendPacket(new BundleItemSelectedC2SPacket(intValue2_5, value1_3.field4303));
            }
            this.operation1737(intValue2_5, 1, SlotActionType.PICKUP);
            this.operation1737(intValue4_5, 0, SlotActionType.PICKUP);
            this.operation1737(intValue4_5, intValue5_4, SlotActionType.SWAP);
        }
    }

    private void operation1742(RecoveredType121.NestedType504 value1_4) {
        this.field4294.remove(value1_4);
        if (!this.field4294.isEmpty()) {
            RecoveredType56.getInstance().setField2900(this.field4294.get(0).field4299);
        }
    }

    public void operation1743(int intValue1_6, int intValue2_6, int intValue3_4) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            this.operation1738(new RecoveredType121.NestedType504(intValue1_6, intValue2_6, intValue3_4, true, ItemStack.EMPTY));
        }
    }

    private void operation1745(ArrayList<Integer> list1, int intValue2_7) {
        if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler && DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty() && DELUXE_CLIENT.player.getInventory().getStack(intValue2_7).get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
            for (int index4 : list1) {
                if (!DELUXE_CLIENT.player.getInventory().getStack(index4).isEmpty()) {
                    this.operation1737(RecoveredType118.operation1692(index4), 0, SlotActionType.PICKUP);
                    this.operation1737(RecoveredType118.operation1692(intValue2_7), 0, SlotActionType.PICKUP);
                    if (!DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
                        this.operation1737(RecoveredType118.operation1692(index4), 0, SlotActionType.PICKUP);
                    }
                }
            }
        }
    }

    public void operation1746(int intValue1_7, int intValue2_8, int intValue3_5) {
        this.operation1738(new RecoveredType121.NestedType504(intValue1_7, intValue2_8, intValue3_5, false, ItemStack.EMPTY));
    }

    public void operation1747(int intValue1_8, int intValue2_9, int intValue3_6) {
        this.operation1738(new RecoveredType121.NestedType504(intValue1_8, intValue2_9, intValue3_6, false, DELUXE_CLIENT.player != null && intValue1_8 >= 0 && intValue1_8 <= 35 ? DELUXE_CLIENT.player.getInventory().getStack(intValue1_8).copy() : ItemStack.EMPTY));
    }

    public void operation1748(int intValue1_9, int intValue2_10, int intValue3_7, int intValue4_2) {
        if (intValue3_7 != -1) {
            this.operation1738(new RecoveredType121.NestedType504(intValue1_9, intValue2_10, intValue3_7, -1, intValue4_2));
        }
    }

    public void operation1749(ArrayList<Integer> list1_2, int intValue2_11, int intValue3_8) {
        if (!list1_2.isEmpty()) {
            this.operation1738(new RecoveredType121.NestedType504(list1_2, intValue2_11, intValue3_8));
        }
    }

    public static RecoveredType121 getInstance() {
        if (field4293 == null) {
            field4293 = new RecoveredType121();
            EventBus.getInstance().subscribe(field4293);
        }
        return field4293;
    }

    static final class NestedType504 {

        private final int field4297;

        private final int field4298;

        private final int field4299;

        private final boolean field4300;

        private final ItemStack field4301;

        private final int field4302;

        private final int field4303;

        private final ArrayList<Integer> field4304;

        private final boolean field4305;

        private NestedType504(int intValue1_10, int intValue2_12, int intValue3_9, boolean flag4) {
            this.field4297 = intValue1_10;
            this.field4298 = intValue2_12;
            this.field4299 = intValue3_9;
            this.field4300 = false;
            this.field4301 = ItemStack.EMPTY;
            this.field4302 = -1;
            this.field4303 = -1;
            this.field4304 = new ArrayList<>();
            this.field4305 = flag4;
        }

        private NestedType504(int intValue1_11, int intValue2_13, int intValue3_10, int intValue4_3, int intValue5_2) {
            this.field4297 = intValue1_11;
            this.field4298 = intValue2_13;
            this.field4299 = intValue5_2;
            this.field4300 = false;
            this.field4301 = ItemStack.EMPTY;
            this.field4302 = intValue3_10;
            this.field4303 = intValue4_3;
            this.field4304 = new ArrayList<>();
            this.field4305 = false;
        }

        private NestedType504(int intValue1_12, int intValue2_14, int intValue3_11, boolean flag4_2, ItemStack itemStack5) {
            this.field4297 = intValue1_12;
            this.field4298 = intValue2_14;
            this.field4299 = intValue3_11;
            this.field4300 = flag4_2;
            this.field4301 = itemStack5;
            this.field4302 = -1;
            this.field4303 = -1;
            this.field4304 = new ArrayList<>();
            this.field4305 = false;
        }

        private NestedType504(ArrayList<Integer> list1_3, int intValue2_15, int intValue3_12) {
            this.field4297 = (Integer) list1_3.get(0);
            this.field4298 = intValue2_15;
            this.field4299 = intValue3_12;
            this.field4300 = false;
            this.field4301 = ItemStack.EMPTY;
            this.field4302 = -1;
            this.field4303 = -1;
            this.field4304 = list1_3;
            this.field4305 = false;
        }
    }
}
