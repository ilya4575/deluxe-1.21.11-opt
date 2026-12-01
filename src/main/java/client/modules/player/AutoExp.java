package client.modules.player;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.RecoveredType230;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import client.utils.RecoveredType330;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;

@ModuleInfo(name = "AutoExp", description = "Пока зажат бинд смотрит в пол, кидает пузырьки опыта и чинит броню мендингом.", category = Category.PLAYER)
public final class AutoExp extends Module {

    private static AutoExp field13488;

    private static final EquipmentSlot[] field13489 = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    public KeybindSetting field13490;

    public BooleanSetting field13491;

    private boolean field13492;

    private int field13493 = -1;

    private int field13494 = -1;

    private int field13495 = -1;

    private boolean field13496;

    private EquipmentSlot field13497;

    private int field13498;

    private final boolean[] field13499 = new boolean[4];

    private final Item[] field13500 = new Item[4];

    private final EventListener<RecoveredType290> field13501 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            boolean flag2 = this.field13490.operation1984() && this.field13490.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (!flag2) {
                if (this.field13492) {
                    this.operation4360();
                    this.operation4362();
                } else if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960() && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                    if (this.field13495 != -1) {
                        this.operation4361(this.field13494);
                    }
                    if (this.field13499[0] || this.field13499[1] || this.field13499[2] || this.field13499[3]) {
                        this.operation4362();
                    }
                }
                this.field13492 = false;
            } else {
                if (!this.field13492) {
                    for (int index3 = 0; index3 < 4; index3++) {
                        if (this.field13500[index3] == null) {
                            this.field13500[index3] = DELUXE_CLIENT.player.getEquippedStack(field13489[index3]).getItem();
                        }
                    }
                }
                this.field13492 = true;
                if (!ServerHelper.getInstance().operation4056()) {
                    RecoveredType330.getInstance().operation3013(new RecoveredType230(RecoveredType230.operation4555(), field13514), new RecoveredType171(field13515, field13516, field13517, field13518));
                }
                if (this.field13491.isValueRestored1601()) {
                    this.operation4372();
                }
                if (ServerHelper.getInstance().operation4056() || DELUXE_CLIENT.player.getPitch() > field13519) {
                    this.operation4363();
                }
            }
        }
    };

    private final EventListener<RecoveredType145> field13502 = value1_2 -> {
        if (value1_2.operation1876() && DELUXE_CLIENT.player != null && this.field13492 && ServerHelper.getInstance().operation4056() && value1_2.getField4685() instanceof PlayerInteractItemC2SPacket packet2) {
            value1_2.setField4685(new PlayerInteractItemC2SPacket(packet2.getHand(), packet2.getSequence(), packet2.getYaw(), field13513));
        }
    };

    private static final String field13503 = "Кидать опыт";

    private static final String field13504 = "Пока зажат смотрим в пол и кидаем пузырьки опыта из мешка, инвентаря или хотбара, отпустил всё вернулось.";

    private static final String field13505 = "Быстрая починка";

    private static final String field13506 = "Оставляет надетым только самый поломанный элемент брони и меняет его по мере починки.";

    private static final float field13507 = 1.3F;

    private static final float field13508 = 0.1F;

    private static final float field13509 = Float.MAX_VALUE;

    private static final float field13510 = -1.0F;

    private static final float field13511 = 10.0F;

    private static final String field13512 = "нет в инвентаре";

    private static final float field13513 = 90.0F;

    private static final float field13514 = 90.0F;

    private static final float field13515 = 360.0F;

    private static final float field13516 = 360.0F;

    private static final float field13517 = 44.0F;

    private static final float field13518 = 44.0F;

    private static final float field13519 = 85.0F;

    private void operation4360() {
        this.field13496 = false;
        if (this.field13493 != -1) {
            RecoveredType118.operation1691(this.field13493, false);
            this.field13493 = -1;
        }
        if (this.field13495 != -1) {
            this.operation4361(this.field13494);
        } else {
            this.field13494 = -1;
        }
    }

    private void operation4361(int intValue1) {
        if (this.field13495 == -1) {
            this.field13494 = -1;
        } else {
            RecoveredType121.getInstance().operation1746(intValue1, this.field13495, 1);
            this.field13495 = -1;
            this.field13494 = -1;
        }
    }

    private void operation4362() {
        this.field13497 = null;
        for (int index1 = 0; index1 < 4; index1++) {
            if (!this.field13499[index1]) {
                this.field13500[index1] = null;
            } else if (this.field13500[index1] == null) {
                this.field13499[index1] = false;
            } else {
                this.operation4366(index1, this.field13500[index1]);
            }
        }
    }

    private void operation4363() {
        if (!DELUXE_CLIENT.player.isUsingItem()) {
            if (this.field13494 != -1) {
                if (this.field13495 == -1) {
                    if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
                        this.field13494 = -1;
                    }
                } else if (RecoveredType118.operation1682() != this.field13495) {
                    RecoveredType118.operation1691(this.field13495, false);
                } else if (DELUXE_CLIENT.player.getMainHandStack().getItem() != Items.EXPERIENCE_BOTTLE) {
                    if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
                        this.operation4360();
                    }
                } else if (!DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack())) {
                    RecoveredType118.operation1673(Hand.MAIN_HAND);
                }
            } else if (this.field13493 == -1) {
                if (RecoveredType118.operation1688(Items.EXPERIENCE_BOTTLE) == -1) {
                    if (RecoveredType118.operation1683(Items.EXPERIENCE_BOTTLE) == -1) {
                        if (!RecoveredType118.operation1699(Items.EXPERIENCE_BOTTLE) && !this.field13496) {
                            this.field13496 = true;
                            RecoveredType282.operation4874(this.category.getIcon(), Items.EXPERIENCE_BOTTLE.getDefaultStack().getName().getString(), Text.literal(field13512).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
                        }
                    } else {
                        this.field13494 = RecoveredType118.operation1683(Items.EXPERIENCE_BOTTLE);
                        this.field13495 = RecoveredType118.operation1682();
                        RecoveredType121.getInstance().operation1746(this.field13494, this.field13495, 1);
                    }
                } else {
                    this.field13493 = RecoveredType118.operation1682();
                    RecoveredType118.operation1691(RecoveredType118.operation1688(Items.EXPERIENCE_BOTTLE), false);
                }
            } else if (DELUXE_CLIENT.player.getMainHandStack().getItem() != Items.EXPERIENCE_BOTTLE) {
                RecoveredType118.operation1691(this.field13493, false);
                this.field13493 = -1;
            } else if (!DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack())) {
                RecoveredType118.operation1673(Hand.MAIN_HAND);
            }
        }
    }

    private AutoExp() {
        this.field13490 = this.addSetting(new KeybindSetting(field13503, field13504));
        this.field13491 = this.addSetting(new BooleanSetting(field13505, field13506, false)).operation3277(() -> false);
    }

    private void operation4365(int intValue1_2) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            int intValue2 = RecoveredType118.operation1695(9, 35);
            if (intValue2 != -1 && !DELUXE_CLIENT.player.getEquippedStack(field13489[intValue1_2]).isEmpty()) {
                RecoveredType121.getInstance().operation1743(intValue2, 5 + intValue1_2, 1);
            }
        }
    }

    @Override
    protected void onDisable() {
        if (this.field13492) {
            this.operation4360();
            this.operation4362();
        }
        this.field13492 = false;
    }

    private void operation4366(int intValue1_3, Item value2) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && !this.field13492) {
            if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                if (DELUXE_CLIENT.player.getEquippedStack(field13489[intValue1_3]).getItem() != value2) {
                    if (value2 == Items.AIR) {
                        int intValue3 = RecoveredType118.operation1695(9, 35);
                        if (intValue3 == -1) {
                            return;
                        }
                        RecoveredType121.getInstance().operation1743(intValue3, 5 + intValue1_3, 1);
                    } else {
                        int intValue4 = RecoveredType118.operation1686(value1x -> value1x.getItem() == value2, 0, 35);
                        if (intValue4 != -1) {
                            RecoveredType121.getInstance().operation1743(intValue4, 5 + intValue1_3, 1);
                        }
                    }
                }
                this.field13499[intValue1_3] = false;
                this.field13500[intValue1_3] = null;
            }
        }
    }

    public static AutoExp getInstance() {
        if (field13488 == null) {
            field13488 = new AutoExp();
        }
        return field13488;
    }

    private boolean operation4369(ItemStack itemStack1) {
        return !itemStack1.isEmpty() && itemStack1.isDamaged() && EnchantmentHelper.hasAnyEnchantmentsWith(itemStack1, EnchantmentEffectComponentTypes.REPAIR_WITH_XP);
    }

    private void operation4370() {
        int intValue1_4 = 0;
        for (int index2 = 9; index2 <= 35; index2++) {
            if (DELUXE_CLIENT.player.getInventory().getStack(index2).isEmpty()) {
                intValue1_4++;
            }
        }
        boolean[] flag8 = new boolean[4];
        while (intValue1_4 > 0) {
            int intValue4_2 = -1;
            float floatValue5 = field13510;
            for (int index7 = 0; index7 < 4; index7++) {
                if (!flag8[index7] && field13489[index7] != this.field13497) {
                    ItemStack itemStack3 = DELUXE_CLIENT.player.getEquippedStack(field13489[index7]);
                    if (!itemStack3.isEmpty()) {
                        float floatValue6 = (this.operation4369(itemStack3) ? field13511 : 0.0F) + (float) (itemStack3.getMaxDamage() - itemStack3.getDamage()) / Math.max(1, itemStack3.getMaxDamage());
                        if (floatValue6 > floatValue5) {
                            floatValue5 = floatValue6;
                            intValue4_2 = index7;
                        }
                    }
                }
            }
            if (intValue4_2 == -1) {
                return;
            }
            flag8[intValue4_2] = true;
            intValue1_4--;
            this.field13499[intValue4_2] = true;
            this.operation4365(intValue4_2);
        }
    }

    private void operation4372() {
        if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
            if (this.field13497 != null) {
                ItemStack itemStack1_2 = DELUXE_CLIENT.player.getEquippedStack(this.field13497);
                if (!this.operation4369(itemStack1_2) || itemStack1_2.getMaxDamage() - itemStack1_2.getDamage() >= Math.max(this.field13498 * field13507, this.field13498 + itemStack1_2.getMaxDamage() * field13508)) {
                    this.field13497 = null;
                }
            }
            if (this.field13497 == null) {
                int intValue9 = -1;
                int intValue2_2 = -1;
                float floatValue4 = field13509;
                for (int index7_2 = 0; index7_2 < 4; index7_2++) {
                    ItemStack itemStack6 = DELUXE_CLIENT.player.getEquippedStack(field13489[index7_2]);
                    int index3_2 = -1;
                    if (!this.operation4369(itemStack6)) {
                        Item value8 = this.field13500[index7_2];
                        if (!this.field13499[index7_2] || value8 == null || value8 == Items.AIR) {
                            continue;
                        }
                        index3_2 = RecoveredType118.operation1686(value2x -> value2x.getItem() == value8 && this.operation4369(value2x), 0, 35);
                        if (index3_2 == -1) {
                            continue;
                        }
                        itemStack6 = DELUXE_CLIENT.player.getInventory().getStack(index3_2);
                    }
                    float floatValue5_2 = (float) (itemStack6.getMaxDamage() - itemStack6.getDamage()) / Math.max(1, itemStack6.getMaxDamage());
                    if (floatValue5_2 < floatValue4) {
                        floatValue4 = floatValue5_2;
                        intValue9 = index7_2;
                        intValue2_2 = index3_2;
                    }
                }
                if (intValue9 == -1) {
                    return;
                }
                this.field13497 = field13489[intValue9];
                if (intValue2_2 != -1) {
                    this.field13498 = DELUXE_CLIENT.player.getInventory().getStack(intValue2_2).getMaxDamage() - DELUXE_CLIENT.player.getInventory().getStack(intValue2_2).getDamage();
                    this.field13499[intValue9] = true;
                    RecoveredType121.getInstance().operation1743(intValue2_2, 5 + intValue9, 1);
                    return;
                }
                this.field13498 = DELUXE_CLIENT.player.getEquippedStack(this.field13497).getMaxDamage() - DELUXE_CLIENT.player.getEquippedStack(this.field13497).getDamage();
            }
            this.operation4370();
        }
    }
}
