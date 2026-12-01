package client.modules.player;

import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "ElytraHelper", description = "Выполняет действия с элитрой по нажатию назначенной клавиши.", category = Category.PLAYER)
public final class ElytraHelper extends Module {

    private static ElytraHelper field17452;

    public KeybindSetting field17453;

    public KeybindSetting field17454;

    public BooleanSetting field17455;

    public BooleanSetting field17456;

    public BooleanSetting field17457;

    public BooleanSetting field17458;

    private boolean field17459;

    private boolean field17460;

    private int field17461;

    private boolean field17462;

    private boolean field17463;

    private final EventListener<RecoveredType290> field17464 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            if (DELUXE_CLIENT.currentScreen != null) {
                this.field17462 = this.field17453.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                this.field17463 = this.field17454.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            } else {
                if (this.field17453.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field17462) {
                    this.operation5038();
                }
                this.field17462 = this.field17453.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (this.field17454.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field17463) {
                    this.operation5041();
                }
                this.field17463 = this.field17454.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            }
        }
    };

    private final EventListener<RecoveredType162> field17465 = value1_2 -> {
        if (DELUXE_CLIENT.player != null) {
            if (DELUXE_CLIENT.player.age < 5) {
                this.field17459 = false;
            } else if (this.field17459 && this.operation5039()) {
                this.operation5033(value1_2);
            }
        }
    };

    public final EventListener<RecoveredType145> field17466 = value1_3 -> {
        if (value1_3.operation1880() && value1_3.getField4685() instanceof GameMessageS2CPacket packet2 && this.field17459 && packet2.content().getString().contains(field17482)) {
            this.field17460 = true;
        }
    };

    private static final String field17467 = "Кнопка переключения";

    private static final String field17468 = "Надевает элитры вместо нагрудника и обратно.";

    private static final String field17469 = "Кнопка фейерверка";

    private static final String field17470 = "Использует фейерверк в полёте по нажатию.";

    private static final String field17471 = "Свап использованием";

    private static final String field17472 = "Меняет нагрудник правым кликом по надеваемому предмету (1.21.2+) вместо трёх кликов по слотам брони.";

    private static final String field17473 = "Автостарт после свапа";

    private static final String field17474 = "Сам взлетает после свапа на элитры.";

    private static final String field17475 = "Использовать /fly при свапе";

    private static final String field17476 = "Взлетает через /fly, пока сервер разрешает.";

    private static final String field17477 = "Автофейерверк";

    private static final String field17478 = "Запускает фейерверк, как только полёт начался.";

    private static final String field17479 = "нет в инвентаре";

    private static final String TEXT_FLY = "fly";

    private static final double field17480 = 0.19999997F;

    private static final String field17481 = "нет в инвентаре";

    private static final String field17482 = "Эту команду могут писать только донатеры выше рангом";

    public static ElytraHelper getInstance() {
        if (field17452 == null) {
            field17452 = new ElytraHelper();
        }
        return field17452;
    }

    private void operation5033(RecoveredType162 value1_4) {
        boolean flag2 = DELUXE_CLIENT.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
        if (!DELUXE_CLIENT.player.isGliding() && flag2) {
            value1_4.setField4979(DELUXE_CLIENT.player.age % 2 == 0);
            this.field17461 = DELUXE_CLIENT.player.age;
            if (!this.field17458.isValueRestored1601()) {
                this.field17459 = false;
            }
        }
        if (DELUXE_CLIENT.player.isGliding() && this.field17458.isValueRestored1601() && !DELUXE_CLIENT.player.isTouchingWater() && !DELUXE_CLIENT.player.isOnGround() && this.operation5036(2)) {
            this.operation5041();
            this.field17459 = false;
        }
        if (this.operation5036(10)) {
            this.field17459 = false;
        }
    }

    @Override
    protected void onDisable() {
        this.field17459 = false;
    }

    private boolean operation5036(int intValue1) {
        return this.field17461 + intValue1 < DELUXE_CLIENT.player.age;
    }

    private void operation5038() {
        if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
            boolean flag1 = DELUXE_CLIENT.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
            int intValue2 = flag1 ? this.operation5040() : RecoveredType118.operation1680(Items.ELYTRA);
            if (intValue2 == -1) {
                RecoveredType282.operation4874(this.category.getIcon(), (flag1 ? Items.NETHERITE_CHESTPLATE : Items.ELYTRA).getDefaultStack().getName().getString(), Text.literal(field17479).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
            } else {
                if (this.field17455.isValueRestored1601()) {
                    RecoveredType33.getInstance().operation967(DELUXE_CLIENT.player.getInventory().getStack(intValue2).copy(), true);
                } else {
                    RecoveredType121.getInstance().operation1743(intValue2, 6, 1);
                }
                if (this.field17456.isValueRestored1601() && !flag1) {
                    this.field17461 = DELUXE_CLIENT.player.age;
                    this.field17459 = true;
                }
            }
        }
    }

    private boolean operation5039() {
        if (this.field17457.isValueRestored1601() && !this.field17460) {
            if (this.field17461 + 1 == DELUXE_CLIENT.player.age) {
                DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_FLY);
            }
            if (DELUXE_CLIENT.player.getAbilities().allowFlying && this.field17461 <= DELUXE_CLIENT.player.age && DELUXE_CLIENT.player.isOnGround()) {
                double doubleValue1 = DELUXE_CLIENT.player.getX();
                double doubleValue3 = DELUXE_CLIENT.player.getY() + field17480;
                double doubleValue5 = DELUXE_CLIENT.player.getZ();
                DELUXE_CLIENT.player.networkHandler.sendPacket(new PositionAndOnGround(doubleValue1, doubleValue3, doubleValue5, false, DELUXE_CLIENT.player.horizontalCollision));
                DELUXE_CLIENT.player.setPosition(doubleValue1, doubleValue3, doubleValue5);
                this.field17461 = DELUXE_CLIENT.player.age + 9;
            }
            if (DELUXE_CLIENT.player.getAbilities().allowFlying && !DELUXE_CLIENT.player.isOnGround()) {
                DELUXE_CLIENT.player.getAbilities().flying = true;
                DELUXE_CLIENT.player.setVelocity(Vec3d.ZERO);
                DELUXE_CLIENT.player.sendAbilitiesUpdate();
                this.field17459 = false;
            }
            if (!this.operation5036(15) && (!this.operation5036(3) || DELUXE_CLIENT.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA)) {
                return false;
            } else {
                this.field17459 = false;
                return false;
            }
        } else {
            return true;
        }
    }

    private int operation5040() {
        Reference value1_5 = DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION);
        int intValue2_2 = -1;
        double doubleValue3_2 = 0.0;
        for (int index5 = 0; index5 < 36; index5++) {
            ItemStack itemStack6 = DELUXE_CLIENT.player.getInventory().getStack(index5);
            if (!itemStack6.isEmpty() && itemStack6.getItem() != Items.ELYTRA && itemStack6.get(DataComponentTypes.EQUIPPABLE) != null && ((EquippableComponent) itemStack6.get(DataComponentTypes.EQUIPPABLE)).slot() == EquipmentSlot.CHEST) {
                double doubleValue7 = EnchantmentHelper.getLevel(value1_5, itemStack6);
                AttributeModifiersComponent value9 = (AttributeModifiersComponent) itemStack6.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
                if (value9 != null) {
                    for (Entry entry11 : value9.modifiers()) {
                        if (entry11.attribute() == EntityAttributes.ARMOR || entry11.attribute() == EntityAttributes.ARMOR_TOUGHNESS) {
                            doubleValue7 += entry11.modifier().value();
                        }
                    }
                }
                if (doubleValue7 > doubleValue3_2) {
                    doubleValue3_2 = doubleValue7;
                    intValue2_2 = index5;
                }
            }
        }
        return intValue2_2;
    }

    private void operation5041() {
        if (DELUXE_CLIENT.player.isGliding()) {
            if (!RecoveredType33.getInstance().operation965(Items.FIREWORK_ROCKET.getDefaultStack())) {
                RecoveredType282.operation4874(this.category.getIcon(), Items.FIREWORK_ROCKET.getDefaultStack().getName().getString(), Text.literal(field17481).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
            } else {
                RecoveredType33.getInstance().operation967(Items.FIREWORK_ROCKET.getDefaultStack(), true);
            }
        }
    }

    private ElytraHelper() {
        this.field17453 = this.addSetting(new KeybindSetting(field17467, field17468));
        this.field17454 = this.addSetting(new KeybindSetting(field17469, field17470));
        this.field17455 = this.addSetting(new BooleanSetting(field17471, field17472, true));
        this.field17456 = this.addSetting(new BooleanSetting(field17473, field17474, false));
        this.field17457 = this.addSetting(new BooleanSetting(field17475, field17476, false).operation3277(() -> this.field17456.isValueRestored1601()));
        this.field17458 = this.addSetting(new BooleanSetting(field17477, field17478, false).operation3277(() -> this.field17456.isValueRestored1601()));
    }
}
