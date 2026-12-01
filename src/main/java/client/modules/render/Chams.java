package client.modules.render;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@ModuleInfo(name = "Chams", description = "Показывает выбранных существ сквозь стены вместе с экипировкой.", category = Category.RENDER)
public final class Chams extends Module {

    private static Chams field3937;

    public RecoveredType197 field3938;

    private static final String field3939 = "Кого показывать";

    private static final String field3940 = "Кого видно сквозь стены.";

    private static final String field3941 = "Игроков";

    private static final String field3942 = "Мобов";

    private static final String field3943 = "Голых игроков";

    private static final String field3944 = "Игроков в незерите";

    private static final String field3945 = "Игроков";

    private static final String field3946 = "Мобов";

    private static final String field3947 = "Игроков";

    private static final String field3948 = "Голых игроков";

    private static final String field3949 = "Игроков в незерите";

    public boolean operation1603(LivingEntity entity1) {
        if (this.isEnabled() && entity1 != DELUXE_CLIENT.player && !(entity1 instanceof ArmorStandEntity)) {
            if (!(entity1 instanceof PlayerEntity player2)) {
                return this.field3938.operation3993(field3946);
            } else if (this.field3938.operation3993(field3947)) {
                return true;
            } else {
                int intValue3 = 0;
                int intValue4 = 0;
                for (EquipmentSlot value8 : new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET }) {
                    ItemStack itemStack9 = player2.getEquippedStack(value8);
                    if (!itemStack9.isEmpty()) {
                        intValue3++;
                        if (itemStack9.isOf(Items.NETHERITE_HELMET) || itemStack9.isOf(Items.NETHERITE_CHESTPLATE) || itemStack9.isOf(Items.NETHERITE_LEGGINGS) || itemStack9.isOf(Items.NETHERITE_BOOTS)) {
                            intValue4++;
                        }
                    }
                }
                return this.field3938.operation3993(field3948) && intValue3 == 0 || this.field3938.operation3993(field3949) && intValue4 > 0;
            }
        } else {
            return false;
        }
    }

    public static Chams getInstance() {
        if (field3937 == null) {
            field3937 = new Chams();
        }
        return field3937;
    }

    private Chams() {
        this.field3938 = this.addSetting(new RecoveredType197(field3939, field3940, new String[] { field3941, field3942, field3943, field3944 }, field3945));
    }
}
