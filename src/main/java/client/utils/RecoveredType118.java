package client.utils;

import client.mixins.ClientPlayerInteractionManagerMixin2;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.function.Predicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.GameMode;

public class RecoveredType118 implements MinecraftAccess {

    public static int operation1672(Item value0) {
        if (DELUXE_CLIENT.player == null) {
            return 0;
        } else {
            int intValue1_9 = 0;
            for (int index2 = 0; index2 < DELUXE_CLIENT.player.getInventory().size(); index2++) {
                if (DELUXE_CLIENT.player.getInventory().getStack(index2).isOf(value0)) {
                    intValue1_9 += DELUXE_CLIENT.player.getInventory().getStack(index2).getCount();
                }
            }
            return intValue1_9;
        }
    }

    public static ActionResult operation1673(Hand value0_2) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            return (ActionResult) (DELUXE_CLIENT.interactionManager.getCurrentGameMode() == GameMode.SPECTATOR ? ActionResult.PASS : DELUXE_CLIENT.interactionManager.interactItem(DELUXE_CLIENT.player, value0_2));
        } else {
            return ActionResult.PASS;
        }
    }

    public static void operation1674(int intValue0, int intValue1, int intValue2, SlotActionType value3, boolean flag4) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && intValue1 != -1) {
            if (flag4) {
                DELUXE_CLIENT.player.networkHandler.sendPacket(new ClickSlotC2SPacket(intValue0, DELUXE_CLIENT.player.currentScreenHandler.getRevision(), (short) intValue1, (byte) intValue2, value3, Int2ObjectMaps.emptyMap(), ItemStackHash.EMPTY));
            } else {
                DELUXE_CLIENT.interactionManager.clickSlot(intValue0, intValue1, intValue2, value3, DELUXE_CLIENT.player);
            }
        }
    }

    public static void operation1675(int intValue0_2, int intValue1_2, SlotActionType value2, boolean flag3) {
        if (DELUXE_CLIENT.player != null) {
            operation1674(DELUXE_CLIENT.player.currentScreenHandler.syncId, intValue0_2, intValue1_2, value2, flag3);
        }
    }

    public static void clickSlot(int slot, int button, SlotActionType actionType, boolean packetOnly) {
        operation1675(slot, button, actionType, packetOnly);
    }

    public static void operation1676(int intValue0_3) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && intValue0_3 >= 0 && intValue0_3 <= 8) {
            DELUXE_CLIENT.player.getInventory().setSelectedSlot(intValue0_3);
            ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeEnsureHasSentCarriedItem();
        }
    }

    public static void operation1677(Slot value0_3, int intValue1_3, SlotActionType value2_2, boolean flag3_2) {
        if (value0_3 != null) {
            operation1675(value0_3.id, intValue1_3, value2_2, flag3_2);
        }
    }

    public static void operation1678(int intValue0_4, Hand value1) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && intValue0_4 != -1) {
            operation1696(intValue0_4, value1);
            operation1673(value1);
            operation1696(intValue0_4, value1);
        }
    }

    public static void operation1679(int intValue0_5, int intValue1_4, boolean flag2) {
        if (intValue0_5 != intValue1_4 && intValue0_5 != -1 && intValue1_4 != -1) {
            operation1675(operation1692(intValue0_5), 0, SlotActionType.PICKUP, flag2);
            operation1675(operation1692(intValue1_4), 0, SlotActionType.PICKUP, flag2);
            operation1675(operation1692(intValue0_5), 0, SlotActionType.PICKUP, flag2);
        }
    }

    public static int operation1680(Item value0_4) {
        return operation1686(value1_2 -> value1_2.getItem() == value0_4, 0, 35);
    }

    public static int operation1682() {
        return DELUXE_CLIENT.player == null ? -1 : DELUXE_CLIENT.player.getInventory().getSelectedSlot();
    }

    public static int operation1683(Item value0_5) {
        return operation1686(value1_3 -> value1_3.getItem() == value0_5, 9, 35);
    }

    public static void operation1685() {
        operation1675(0, 0, SlotActionType.PICKUP_ALL, true);
    }

    public static int operation1686(Predicate<ItemStack> value0_6, int intValue1_5, int intValue2_2) {
        if (DELUXE_CLIENT.player == null) {
            return -1;
        } else {
            for (int index3 = intValue2_2; index3 >= intValue1_5; index3--) {
                if (value0_6.test(DELUXE_CLIENT.player.getInventory().getStack(index3))) {
                    return index3;
                }
            }
            return -1;
        }
    }

    public static void operation1687(boolean flag0) {
        if (DELUXE_CLIENT.player != null) {
            if (flag0) {
                if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
                    return;
                }
                DELUXE_CLIENT.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(DELUXE_CLIENT.player.currentScreenHandler.syncId));
            } else {
                DELUXE_CLIENT.player.closeHandledScreen();
            }
        }
    }

    public static int operation1688(Item value0_7) {
        return operation1686(value1_4 -> value1_4.getItem() == value0_7, 0, 8);
    }

    public static void operation1689(int intValue0_6, int intValue1_6, boolean flag2_2) {
        if (intValue0_6 != -1 && intValue1_6 >= 0 && intValue1_6 <= 8) {
            operation1675(intValue0_6, intValue1_6, SlotActionType.SWAP, flag2_2);
        }
    }

    public static int operation1690(Predicate<ItemStack> value0_8) {
        return operation1686(value0_8, 0, 35);
    }

    public static void operation1691(int intValue0_7, boolean flag1) {
        if (DELUXE_CLIENT.player != null && intValue0_7 >= 0 && intValue0_7 <= 8) {
            if (flag1) {
                DELUXE_CLIENT.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(intValue0_7));
            } else {
                DELUXE_CLIENT.player.getInventory().setSelectedSlot(intValue0_7);
            }
        }
    }

    public static int operation1692(int intValue0_8) {
        if (DELUXE_CLIENT.player == null) {
            return intValue0_8;
        } else {
            for (Slot value2_3 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                if (value2_3.inventory == DELUXE_CLIENT.player.getInventory() && value2_3.getIndex() == intValue0_8) {
                    return value2_3.id;
                }
            }
            return -1;
        }
    }

    public static void operation1693(int intValue0_9, int intValue1_7) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && intValue0_9 != -1 && intValue1_7 >= 0 && intValue1_7 <= 8) {
            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.currentScreenHandler.syncId, operation1692(intValue0_9), intValue1_7, SlotActionType.SWAP, DELUXE_CLIENT.player);
        }
    }

    public static void operation1694(int intValue0_10) {
        operation1678(intValue0_10, Hand.MAIN_HAND);
    }

    public static int operation1695(int intValue0_11, int intValue1_8) {
        return operation1686(value0x -> value0x.isEmpty(), intValue0_11, intValue1_8);
    }

    public static void operation1696(int intValue0_12, Hand value1_5) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && intValue0_12 != -1) {
            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.currentScreenHandler.syncId, operation1692(intValue0_12), value1_5 == Hand.OFF_HAND ? 40 : operation1682(), SlotActionType.SWAP, DELUXE_CLIENT.player);
        }
    }

    public static boolean operation1699(Item value0_9) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.currentScreen == null) {
            for (int index1 = 0; index1 < 36; index1++) {
                BundleContentsComponent value2_4 = (BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack(index1).get(DataComponentTypes.BUNDLE_CONTENTS);
                if (value2_4 != null && !value2_4.isEmpty()) {
                    int index3_2 = -1;
                    int index4 = 0;
                    for (ItemStack itemStack6 : value2_4.iterate()) {
                        if (itemStack6.getItem() == value0_9) {
                            index3_2 = index4;
                            break;
                        }
                        index4++;
                    }
                    if (index3_2 != -1) {
                        for (int index7 = 0; index7 <= index3_2 && operation1695(0, 35) != -1; index7++) {
                            operation1675(operation1692(index1), 1, SlotActionType.PICKUP, false);
                            operation1675(operation1692(operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
                        }
                        return true;
                    }
                }
            }
            return false;
        } else {
            return false;
        }
    }
}
