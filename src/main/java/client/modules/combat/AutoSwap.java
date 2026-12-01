package client.modules.combat;

import client.events.RecoveredType290;
import client.events.RecoveredType36;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType17;
import client.utils.Keybind;
import client.utils.ChatUtils;
import client.utils.RecoveredType237;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import client.utils.RecoveredType74;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

@ModuleInfo(name = "AutoSwap", description = "Свапает выбранные предметы в левую руку по клавише.", category = Category.COMBAT)
public final class AutoSwap extends Module {

    private static AutoSwap field446;

    public RecoveredType311 field447;

    public RecoveredType311 field448;

    public RecoveredType311 field449;

    public KeybindSetting field450;

    public KeybindSetting field451;

    public KeybindSetting field452;

    public KeybindSetting field453;

    public BooleanSetting field454;

    private boolean field455;

    private boolean field456;

    private Item field457;

    private ItemStack field458 = ItemStack.EMPTY;

    private boolean field459;

    private boolean field460;

    private boolean field461;

    private int field462 = -1;

    private final ItemStack[] field463 = new ItemStack[] { ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY };

    private final EventListener<RecoveredType290> field464 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            boolean flag2 = this.field447.operation5067(field514) && this.field453.operation1984() && this.field453.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag2 && !this.field455) {
                this.operation626();
            }
            this.field455 = flag2;
            boolean flag3 = this.field450.operation1984() && this.field450.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag3 && !this.field459) {
                this.operation643(field515);
            }
            this.field459 = flag3;
            boolean flag4 = this.field451.operation1984() && this.field451.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag4 && !this.field460) {
                this.operation643(field516);
            }
            this.field460 = flag4;
            boolean flag5 = this.field447.operation5067(field517) && this.field452.operation1984() && this.operation645() && (DELUXE_CLIENT.currentScreen == null || DELUXE_CLIENT.currentScreen instanceof RecoveredType74);
            if (flag5 && !this.field461 && (DELUXE_CLIENT.currentScreen == null || DELUXE_CLIENT.currentScreen instanceof RecoveredType74 value6 && value6.closing())) {
                DELUXE_CLIENT.setScreen(new RecoveredType74(this.field463, value1x -> this.setField462(value1x)));
            }
            if (!flag5 && this.field461 && DELUXE_CLIENT.currentScreen instanceof RecoveredType74 value8) {
                if (!value8.pickerOpen() && value8.hoveredSlot() != -1 && !this.field463[value8.hoveredSlot()].isEmpty()) {
                    this.operation643(Formatting.strip(this.field463[value8.hoveredSlot()].getName().getString()).toLowerCase());
                }
                if (!value8.pickerOpen()) {
                    value8.startClosing();
                }
            }
            this.field461 = flag5;
        }
    };

    private final EventListener<RecoveredType36> field465 = value1_2 -> {
        if (this.field462 != -1 && DELUXE_CLIENT.player != null && value1_2.getField1509() >= 0 && value1_2.getField1509() < DELUXE_CLIENT.player.currentScreenHandler.slots.size()) {
            value1_2.setField11298(true);
            if (!DELUXE_CLIENT.player.currentScreenHandler.getSlot(value1_2.getField1509()).getStack().isEmpty()) {
                this.field463[this.field462] = DELUXE_CLIENT.player.currentScreenHandler.getSlot(value1_2.getField1509()).getStack().copy();
            }
            this.field462 = -1;
            DELUXE_CLIENT.execute(() -> DELUXE_CLIENT.setScreen(null));
        }
    };

    private static final String field466 = "Режим свапа";

    private static final String field467 = "Двойной цикл из двух предметов, тройной колесо на три слота.";

    private static final String field468 = "Двойной свап";

    private static final String field469 = "Двойной свап";

    private static final String field470 = "Тройной свап";

    private static final String field471 = "Первый предмет";

    private static final String field472 = "Первый предмет в цикле свапа.";

    private static final String field473 = "Золотое яблоко";

    private static final String field474 = "Золотое яблоко";

    private static final String field475 = "Зачарованное золотое яблоко";

    private static final String field476 = "Тотем";

    private static final String field477 = "Щит";

    private static final String field478 = "Шар";

    private static final String field479 = "Второй предмет";

    private static final String field480 = "Второй предмет в цикле свапа.";

    private static final String field481 = "Тотем";

    private static final String field482 = "Золотое яблоко";

    private static final String field483 = "Зачарованное золотое яблоко";

    private static final String field484 = "Тотем";

    private static final String field485 = "Щит";

    private static final String field486 = "Шар";

    private static final String field487 = "Свап";

    private static final String field488 = "Клавиша свапа предмета.";

    private static final String field489 = "Церберка";

    private static final String field490 = "Свапает голову цербера в левую руку.";

    private static final String field491 = "Вихрь";

    private static final String field492 = "Свапает вихрь в левую руку.";

    private static final String field493 = "Колесо свапа";

    private static final String field494 = "Удерживай, наводи на слот и отпускай, чтобы свапнуть выбранный предмет.";

    private static final String field495 = "Уведомлять о свапе";

    private static final String field496 = "Показывать нотификацию с именем предмета, на который свапнулся.";

    private static final String field497 = "Свап";

    private static final String field498 = "Свап ";

    private static final String field499 = "Свап";

    private static final String field500 = "Свап ";

    private static final String field501 = "Свап";

    private static final String field502 = "Свап ";

    private static final String field503 = " [";

    private static final String field504 = "]";

    private static final String field505 = "Золотое яблоко";

    private static final String field506 = "Зачарованное золотое яблоко";

    private static final String field507 = "Тотем";

    private static final String field508 = "Щит";

    private static final String field509 = "Шар";

    private static final String field510 = "цербер";

    private static final String field511 = "Талисман Вихря";

    private static final String field512 = "Талисман Вихря";

    private static final String field513 = "голова";

    private static final String field514 = "Двойной свап";

    private static final String field515 = "цербер";

    private static final String field516 = "вихр";

    private static final String field517 = "Тройной свап";

    private static final String field518 = "Тройной свап";

    private static final String field519 = "Двойной свап";

    private static final String field520 = "Двойной свап";

    private static final String field521 = "Двойной свап";

    public void setField462(int intValue1) {
        this.field462 = intValue1;
        DELUXE_CLIENT.setScreen(new InventoryScreen(DELUXE_CLIENT.player));
    }

    private int operation618() {
        int intValue1_4 = RecoveredType118.operation1686(value1x_2 -> value1x_2.getItem() == Items.PLAYER_HEAD && value1x_2.contains(DataComponentTypes.ATTRIBUTE_MODIFIERS) && !((AttributeModifiersComponent) value1x_2.get(DataComponentTypes.ATTRIBUTE_MODIFIERS)).modifiers().isEmpty() && !this.operation619(value1x_2) && !Formatting.strip(value1x_2.getName().getString()).toLowerCase().contains(field513), 0, 35);
        return intValue1_4 != -1 ? intValue1_4 : RecoveredType118.operation1686(value1x_3 -> value1x_3.getItem() == Items.PLAYER_HEAD && value1x_3.contains(DataComponentTypes.ATTRIBUTE_MODIFIERS) && !((AttributeModifiersComponent) value1x_3.get(DataComponentTypes.ATTRIBUTE_MODIFIERS)).modifiers().isEmpty() && !this.operation619(value1x_3), 0, 35);
    }

    public boolean operation619(ItemStack itemStack1) {
        RecoveredType237.operation4602();
        return Formatting.strip(itemStack1.getName().getString()).toLowerCase().contains(field510) || itemStack1.getItem() == Items.TOTEM_OF_UNDYING && RecoveredType237.operation4615(field511) != null && RecoveredType17.CHECKER.test(itemStack1, RecoveredType237.operation4615(field512));
    }

    private int operation622(String text1) {
        return switch(text1) {
            case field505 ->
                RecoveredType118.operation1686(value1x_4 -> value1x_4.getItem() == Items.GOLDEN_APPLE && !this.operation619(value1x_4), 0, 35);
            case field506 ->
                RecoveredType118.operation1686(value1x_5 -> value1x_5.getItem() == Items.ENCHANTED_GOLDEN_APPLE && !this.operation619(value1x_5), 0, 35);
            case field507 ->
                this.operation631();
            case field508 ->
                RecoveredType118.operation1686(value1x_6 -> value1x_6.getItem() == Items.SHIELD && !this.operation619(value1x_6), 0, 35);
            case field509 ->
                this.operation618();
            default ->
                -1;
        };
    }

    private AutoSwap() {
        this.field447 = this.addSetting(new RecoveredType311(field466, field467, field468, field469, field470));
        this.field448 = this.addSetting(new RecoveredType311(field471, field472, field473, field474, field475, field476, field477, field478));
        this.field449 = this.addSetting(new RecoveredType311(field479, field480, field481, field482, field483, field484, field485, field486));
        this.field453 = this.addSetting(new KeybindSetting(field487, field488));
        this.field450 = this.addSetting(new KeybindSetting(field489, field490));
        this.field451 = this.addSetting(new KeybindSetting(field491, field492));
        this.field452 = this.addSetting(new KeybindSetting(field493, field494));
        this.field448.operation3277(() -> this.field447.operation5067(field521));
        this.field449.operation3277(() -> this.field447.operation5067(field520));
        this.field453.operation3277(() -> this.field447.operation5067(field519));
        this.field452.operation3277(() -> this.field447.operation5067(field518));
        this.field454 = this.addSetting(new BooleanSetting(field495, field496, false));
    }

    public void operation624(int intValue1_2, ItemStack itemStack2) {
        this.field463[intValue1_2] = itemStack2;
    }

    private void operation626() {
        if (!this.operation633()) {
            if (this.operation619(DELUXE_CLIENT.player.getOffHandStack()) && !this.field458.isEmpty()) {
                int intValue1_5 = RecoveredType118.operation1686(value1x_7 -> ItemStack.areItemsAndComponentsEqual(value1x_7, this.field458), 0, 35);
                if (intValue1_5 != -1) {
                    this.field458 = ItemStack.EMPTY;
                    this.field457 = DELUXE_CLIENT.player.getInventory().getStack(intValue1_5).getItem();
                    if (this.field454.isValueRestored1601()) {
                        RecoveredType282.operation4874(this.category.getIcon(), field499, this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue1_5)), true);
                        ChatUtils.operation2024(Text.literal(field500).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue1_5))));
                    }
                    RecoveredType121.getInstance().operation1747(intValue1_5, 40, 1);
                    return;
                }
            }
            if (DELUXE_CLIENT.player.getOffHandStack().getItem() != this.field457) {
                this.field456 = this.operation622(this.field448.operation5073()) == -1;
            }
            int intValue2 = this.operation622(this.field456 ? this.field449.operation5073() : this.field448.operation5073());
            if (intValue2 != -1) {
                this.field456 = !this.field456;
                this.field457 = DELUXE_CLIENT.player.getInventory().getStack(intValue2).getItem();
                if (this.field454.isValueRestored1601()) {
                    RecoveredType282.operation4874(this.category.getIcon(), field501, this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue2)), true);
                    ChatUtils.operation2024(Text.literal(field502).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue2))));
                }
                RecoveredType121.getInstance().operation1747(intValue2, 40, 1);
            }
        }
    }

    public static AutoSwap getInstance() {
        if (field446 == null) {
            field446 = new AutoSwap();
        }
        return field446;
    }

    private int operation631() {
        int intValue1_6 = RecoveredType118.operation1686(value1x_8 -> RecoveredType12.operation656(value1x_8) && !this.operation619(value1x_8) && !this.operation639(value1x_8), 0, 35);
        if (intValue1_6 != -1) {
            return intValue1_6;
        } else {
            int intValue2_2 = RecoveredType118.operation1686(value1x_9 -> value1x_9.getItem() == Items.TOTEM_OF_UNDYING && value1x_9.hasEnchantments() && !this.operation619(value1x_9) && !this.operation639(value1x_9), 0, 35);
            return intValue2_2 != -1 ? intValue2_2 : RecoveredType118.operation1686(value1x_10 -> value1x_10.getItem() == Items.TOTEM_OF_UNDYING && !this.operation619(value1x_10) && !this.operation639(value1x_10), 0, 35);
        }
    }

    private boolean operation633() {
        return DELUXE_CLIENT.player == null || AutoTotem.getInstance().operation4807() || RecoveredType121.getInstance().operation1734() || RecoveredType33.getInstance().operation960();
    }

    private boolean operation639(ItemStack itemStack1_2) {
        return AutoTotem.getInstance().field16250.isValueRestored1601() && !AutoTotem.getInstance().field16251.getValue().isEmpty() && AutoTotem.getInstance().operation4802(itemStack1_2);
    }

    private MutableText operation642(ItemStack itemStack1_3) {
        MutableText value2 = Text.empty();
        value2.append(itemStack1_3.getName().copy().styled(value1x_11 -> value1x_11.getColor() == null ? value1x_11.withColor(itemStack1_3.getRarity().getFormatting()) : value1x_11));
        if (itemStack1_3.getCount() > 1) {
            value2.append(Text.literal(field503).setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
            value2.append(Text.literal("x" + itemStack1_3.getCount()).setStyle(Style.EMPTY.withColor(Formatting.WHITE)));
            value2.append(Text.literal(field504).setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
        }
        return value2;
    }

    private void operation643(String text1_2) {
        if (!this.operation633()) {
            int intValue2_3 = RecoveredType118.operation1686(value1x_12 -> Formatting.strip(value1x_12.getName().getString()).toLowerCase().contains(text1_2), 0, 35);
            if (intValue2_3 != -1) {
                this.field457 = DELUXE_CLIENT.player.getInventory().getStack(intValue2_3).getItem();
                if (this.field454.isValueRestored1601()) {
                    RecoveredType282.operation4874(this.category.getIcon(), field497, this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue2_3)), true);
                    ChatUtils.operation2024(Text.literal(field498).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(this.operation642(DELUXE_CLIENT.player.getInventory().getStack(intValue2_3))));
                }
                if (!this.operation619(DELUXE_CLIENT.player.getOffHandStack())) {
                    this.field458 = DELUXE_CLIENT.player.getOffHandStack().copy();
                }
                RecoveredType121.getInstance().operation1747(intValue2_3, 40, 1);
            }
        }
    }

    private boolean operation645() {
        return this.field452.getField4981().getField11928() == Keybind.NestedType537.MOUSE ? GLFW.glfwGetMouseButton(DELUXE_CLIENT.getWindow().getHandle(), this.field452.getField4981().getField11929()) == 1 : GLFW.glfwGetKey(DELUXE_CLIENT.getWindow().getHandle(), this.field452.getField4981().getField11929()) == 1;
    }

    public ItemStack operation646(int intValue1_3) {
        return this.field463[intValue1_3];
    }
}
