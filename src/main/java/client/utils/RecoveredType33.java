package client.utils;

import client.events.EventBus;
import client.events.RecoveredType290;
import client.mixins.ClientPlayerInteractionManagerMixin2;
import client.modules.player.ServerHelper;
import java.util.ArrayList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class RecoveredType33 implements MinecraftAccess {

    private static RecoveredType33 field1491;

    private final ArrayList<RecoveredType33.NestedType469> field1492 = new ArrayList<>();

    private int field1493 = -1;

    private ItemStack field1494 = ItemStack.EMPTY;

    private int field1495;

    private final EventListener<RecoveredType290> field1496 = value1 -> {
        if (!this.field1492.isEmpty() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            RecoveredType33.NestedType469 value2_2 = this.field1492.get(0);
            int intValue3_2 = this.operation962(value2_2.field1498);
            int intValue4 = this.operation968(value2_2.field1498);
            if (value2_2.field1507 != -1 || (intValue3_2 != -1 || intValue4 != -1) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value2_2.field1498)) {
                if (value2_2.field1507 < 0 || !RecoveredType121.getInstance().operation1734()) {
                    value2_2.field1507++;
                    if (value2_2.field1507 == 0) {
                        value2_2.field1501 = RecoveredType118.operation1682();
                        if (intValue3_2 != -1) {
                            value2_2.field1502 = intValue3_2;
                            if (intValue3_2 != value2_2.field1501) {
                                RecoveredType118.operation1691(intValue3_2, false);
                            }
                        } else if (intValue4 != -1) {
                            int intValue5 = this.operation973(DELUXE_CLIENT.player.getInventory().getStack(intValue4), value2_2.field1498, this.operation972(value2_2.field1498));
                            if (intValue5 == -1) {
                                value2_2.field1502 = intValue4;
                                if (!value2_2.field1499) {
                                    RecoveredType121.getInstance().operation1746(intValue4, value2_2.field1501, 1);
                                } else {
                                    value2_2.field1504 = this.operation971(value2_2.field1501, intValue4, -1);
                                    this.operation956(value2_2.field1504);
                                    RecoveredType121.getInstance().operation1746(intValue4, value2_2.field1504, 1);
                                }
                            } else {
                                value2_2.field1503 = RecoveredType118.operation1695(9, 35);
                                if (value2_2.field1503 == -1) {
                                    value2_2.field1503 = RecoveredType118.operation1695(0, 8);
                                }
                                if (value2_2.field1503 == -1) {
                                    this.field1492.remove(value2_2);
                                } else {
                                    value2_2.field1505 = intValue4;
                                    if (!value2_2.field1499) {
                                        if (intValue4 == value2_2.field1501 && RecoveredType118.operation1695(0, 8) != -1) {
                                            value2_2.field1506 = value2_2.field1501;
                                            value2_2.field1501 = RecoveredType118.operation1695(0, 8);
                                            RecoveredType118.operation1691(value2_2.field1501, false);
                                        }
                                        value2_2.field1502 = value2_2.field1501;
                                        value2_2.field1500 = DELUXE_CLIENT.player.getInventory().getStack(value2_2.field1501).copy();
                                        RecoveredType121.getInstance().operation1735(intValue4, value2_2.field1501, value2_2.field1503, intValue5, 1);
                                    } else {
                                        value2_2.field1504 = this.operation971(value2_2.field1501, intValue4, value2_2.field1503);
                                        this.operation956(value2_2.field1504);
                                        value2_2.field1502 = value2_2.field1504;
                                        value2_2.field1500 = DELUXE_CLIENT.player.getInventory().getStack(value2_2.field1504).copy();
                                        RecoveredType121.getInstance().operation1735(intValue4, value2_2.field1504, value2_2.field1503, intValue5, 1);
                                    }
                                }
                            }
                        }
                    } else if (value2_2.field1507 == 1) {
                        if (value2_2.field1504 != -1) {
                            if (this.operation958(DELUXE_CLIENT.player.getInventory().getStack(value2_2.field1504), value2_2.field1498) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value2_2.field1498)) {
                                RecoveredType118.operation1691(value2_2.field1504, true);
                                ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, value0, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()));
                                RecoveredType118.operation1691(value2_2.field1501, true);
                            }
                            if (value2_2.field1505 != -1) {
                                if (!ItemStack.areItemsAndComponentsEqual(DELUXE_CLIENT.player.getInventory().getStack(value2_2.field1504), value2_2.field1500)) {
                                    RecoveredType121.getInstance().operation1748(value2_2.field1505, value2_2.field1504, value2_2.field1503, 1);
                                }
                            } else {
                                RecoveredType121.getInstance().operation1746(value2_2.field1504, value2_2.field1502, 1);
                            }
                            this.field1492.remove(value2_2);
                        } else {
                            if (this.operation958(DELUXE_CLIENT.player.getMainHandStack(), value2_2.field1498) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value2_2.field1498)) {
                                ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value0_2 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, value0_2, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()));
                            }
                            if (value2_2.field1505 != -1) {
                                if (!ItemStack.areItemsAndComponentsEqual(DELUXE_CLIENT.player.getInventory().getStack(value2_2.field1501), value2_2.field1500)) {
                                    RecoveredType121.getInstance().operation1748(value2_2.field1505, value2_2.field1501, value2_2.field1503, 1);
                                }
                                if (value2_2.field1506 != -1) {
                                    RecoveredType118.operation1691(value2_2.field1506, false);
                                }
                            } else if (value2_2.field1502 > 8) {
                                RecoveredType121.getInstance().operation1746(value2_2.field1501, value2_2.field1502, 1);
                            } else if (value2_2.field1501 != RecoveredType118.operation1682()) {
                                RecoveredType118.operation1691(value2_2.field1501, false);
                            }
                            this.field1492.remove(value2_2);
                        }
                    }
                }
            } else {
                this.field1492.remove(value2_2);
            }
        }
    };

    private final EventListener<RecoveredType290> field1497 = value1_2 -> {
        if (this.field1493 != -1) {
            if (this.field1492.isEmpty() && !RecoveredType121.getInstance().operation1734()) {
                if (--this.field1495 <= 0) {
                    this.field1493 = -1;
                }
            } else {
                this.field1495 = 4;
            }
        }
    };

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String TEXT_FUNTIME = "FunTime";

    public void operation955(ItemStack itemStack1) {
        this.field1492.add(new RecoveredType33.NestedType469(itemStack1, false));
    }

    private void operation956(int intValue1) {
        if (DELUXE_CLIENT.player != null && intValue1 != -1) {
            this.field1493 = intValue1;
            this.field1494 = DELUXE_CLIENT.player.getInventory().getStack(intValue1).copy();
            this.field1495 = 4;
        }
    }

    private boolean operation958(ItemStack itemStack1_2, ItemStack itemStack2) {
        return this.operation972(itemStack2) ? ItemStack.areItemsAndComponentsEqual(itemStack1_2, itemStack2) : itemStack1_2.getItem() == itemStack2.getItem();
    }

    public void operation959(ItemStack itemStack1_3) {
        this.operation967(itemStack1_3, false);
    }

    public boolean operation960() {
        return !this.field1492.isEmpty();
    }

    private int operation962(ItemStack itemStack1_4) {
        return RecoveredType118.operation1686(value2 -> this.operation958(value2, itemStack1_4), 0, 8);
    }

    public static RecoveredType33 getInstance() {
        if (field1491 == null) {
            field1491 = new RecoveredType33();
            EventBus.getInstance().subscribe(field1491);
        }
        return field1491;
    }

    public boolean operation965(ItemStack itemStack1_5) {
        return this.operation962(itemStack1_5) != -1 || this.operation968(itemStack1_5) != -1;
    }

    public void operation967(ItemStack itemStack1_6, boolean flag2) {
        if (!this.operation978() || !this.operation974(itemStack1_6)) {
            this.field1492.add(new RecoveredType33.NestedType469(itemStack1_6, flag2));
        }
    }

    private int operation968(ItemStack itemStack1_7) {
        int intValue2_2 = RecoveredType118.operation1686(value1x -> ItemStack.areItemsAndComponentsEqual(value1x, itemStack1_7), 9, 35);
        return intValue2_2 != -1 ? intValue2_2 : RecoveredType118.operation1686(value2x -> this.operation958(value2x, itemStack1_7) || this.operation973(value2x, itemStack1_7, this.operation972(itemStack1_7)) != -1, 0, 35);
    }

    private RecoveredType33() {
    }

    private int operation971(int intValue1_2, int intValue2, int intValue3) {
        if (DELUXE_CLIENT.player == null) {
            return -1;
        } else {
            for (int index4 = 8; index4 >= 0; index4--) {
                if (index4 != intValue1_2 && index4 != intValue2 && index4 != intValue3 && DELUXE_CLIENT.player.getInventory().getStack(index4).isEmpty()) {
                    return index4;
                }
            }
            for (int index5 = 8; index5 >= 0; index5--) {
                if (index5 != intValue1_2 && index5 != intValue2 && index5 != intValue3) {
                    return index5;
                }
            }
            return -1;
        }
    }

    private boolean operation972(ItemStack itemStack1_8) {
        return itemStack1_8.getItem() == Items.SPLASH_POTION || itemStack1_8.getItem() == Items.LINGERING_POTION || itemStack1_8.getItem() == Items.CROSSBOW;
    }

    private int operation973(ItemStack itemStack1_9, ItemStack itemStack2_2, boolean flag3) {
        if (itemStack1_9.get(DataComponentTypes.BUNDLE_CONTENTS) == null) {
            return -1;
        } else {
            for (int index4_2 = 0; index4_2 < ((BundleContentsComponent) itemStack1_9.get(DataComponentTypes.BUNDLE_CONTENTS)).size(); index4_2++) {
                if (ItemStack.areItemsAndComponentsEqual(((BundleContentsComponent) itemStack1_9.get(DataComponentTypes.BUNDLE_CONTENTS)).get(index4_2), itemStack2_2)) {
                    return index4_2;
                }
            }
            if (flag3) {
                return -1;
            } else {
                for (int index5_2 = 0; index5_2 < ((BundleContentsComponent) itemStack1_9.get(DataComponentTypes.BUNDLE_CONTENTS)).size(); index5_2++) {
                    if (ItemStack.areItemsEqual(((BundleContentsComponent) itemStack1_9.get(DataComponentTypes.BUNDLE_CONTENTS)).get(index5_2), itemStack2_2)) {
                        return index5_2;
                    }
                }
                return -1;
            }
        }
    }

    private boolean operation974(ItemStack itemStack1_10) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            int intValue2_3 = this.operation962(itemStack1_10);
            if (intValue2_3 != -1 && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(itemStack1_10)) {
                int intValue3_3 = RecoveredType118.operation1682();
                if (intValue2_3 != intValue3_3) {
                    RecoveredType118.operation1691(intValue2_3, true);
                }
                ((ClientPlayerInteractionManagerMixin2) DELUXE_CLIENT.interactionManager).invokeStartPrediction(DELUXE_CLIENT.world, value0_3 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, value0_3, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()));
                if (intValue2_3 != intValue3_3) {
                    RecoveredType118.operation1691(intValue3_3, true);
                }
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean operation977() {
        return ServerHelper.getInstance().field12049.operation5067(TEXT_FUNTIME) && !this.field1492.isEmpty() && this.field1492.get(0).field1507 < 1 && (this.field1492.get(0).field1498.isOf(Items.WIND_CHARGE) || this.field1492.get(0).field1498.isOf(Items.ENDER_PEARL) || this.field1492.get(0).field1498.isOf(Items.SNOWBALL) || this.field1492.get(0).field1498.isOf(Items.SPLASH_POTION) || this.field1492.get(0).field1498.isOf(Items.DRIED_KELP));
    }

    public boolean operation978() {
        return ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME);
    }

    public ItemStack operation979(int intValue1_3, ItemStack itemStack2_3) {
        return this.field1493 == intValue1_3 ? this.field1494 : itemStack2_3;
    }

    static final class NestedType469 {

        private final ItemStack field1498;

        private final boolean field1499;

        private ItemStack field1500 = ItemStack.EMPTY;

        private int field1501;

        private int field1502;

        private int field1503 = -1;

        private int field1504 = -1;

        private int field1505 = -1;

        private int field1506 = -1;

        private int field1507 = -1;

        private NestedType469(ItemStack itemStack1_11, boolean flag2_2) {
            this.field1498 = itemStack1_11;
            this.field1499 = flag2_2;
        }
    }
}
