package client.modules.player;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.Keybind;
import client.utils.RecoveredType191;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;

@ModuleInfo(name = "ClickAction", description = "Бросок привязанных предметов из хотбара или инвентаря по клавише.", category = Category.PLAYER)
public final class ClickAction extends Module {

    private static ClickAction field12026;

    public KeybindSetting field12027;

    public KeybindSetting field12028;

    public BooleanSetting field12029;

    public KeybindSetting field12030;

    private boolean field12031;

    private boolean field12032;

    private int field12033 = -1;

    private int field12034 = -1;

    private int field12035 = -1;

    private boolean field12036;

    private final EventListener<RecoveredType290> field12037 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            this.operation4034();
            if (DELUXE_CLIENT.currentScreen == null && !DELUXE_CLIENT.player.isUsingItem()) {
                if (this.field12027.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field12031) {
                    this.operation4035(Items.ENDER_PEARL);
                }
                this.field12031 = this.field12027.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (this.field12028.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle())) {
                    this.operation4036();
                } else {
                    this.operation4040();
                }
            } else {
                this.field12031 = this.field12027.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                this.operation4040();
            }
        }
    };

    private static final String field12038 = "Эндер жемчуг";

    private static final String field12039 = "Кидает жемчуг по нажатию бинда.";

    private static final String field12040 = "Пузырьки опыта";

    private static final String field12041 = "Кидает пузырьки, пока бинд зажат.";

    private static final String field12042 = "Друг по клику";

    private static final String field12043 = "Клик по игроку выбранной кнопкой добавляет или убирает его из друзей.";

    private static final String field12044 = "Кнопка друга";

    private static final String field12045 = "Какой кнопкой отмечать друга.";

    private static final String TEXT_CLICKACTION = "ClickAction";

    private static final String TEXT_CLICKACTION_2 = "ClickAction";

    private static final String field12046 = "нет в инвентаре";

    private static final String field12047 = "нет в инвентаре";

    private void operation4034() {
        if (this.field12029.isValueRestored1601() && DELUXE_CLIENT.currentScreen == null) {
            boolean flag1 = this.field12030.operation1984() && this.field12030.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag1 && !this.field12032 && DELUXE_CLIENT.targetedEntity instanceof AbstractClientPlayerEntity player2 && player2 != DELUXE_CLIENT.player) {
                if (RecoveredType191.operation2041(player2.getGameProfile().name())) {
                    RecoveredType191.operation2036(player2.getGameProfile().name());
                    RecoveredType282.operation4872(this.category.getIcon(), TEXT_CLICKACTION, player2.getGameProfile().name() + " больше не друг", true);
                } else {
                    RecoveredType191.operation2040(player2.getGameProfile().name());
                    RecoveredType282.operation4872(this.category.getIcon(), TEXT_CLICKACTION_2, player2.getGameProfile().name() + " теперь друг", true);
                }
            }
            this.field12032 = flag1;
        } else {
            this.field12032 = false;
        }
    }

    private void operation4035(Item value1_2) {
        if (!RecoveredType33.getInstance().operation965(value1_2.getDefaultStack())) {
            RecoveredType282.operation4874(this.category.getIcon(), value1_2.getDefaultStack().getName().getString(), Text.literal(field12046).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
        } else if (!DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value1_2.getDefaultStack())) {
            RecoveredType33.getInstance().operation959(value1_2.getDefaultStack());
        }
    }

    private void operation4036() {
        if (this.field12034 != -1) {
            if (this.field12035 == -1) {
                if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
                    this.field12034 = -1;
                }
            } else if (RecoveredType118.operation1682() != this.field12035) {
                RecoveredType118.operation1691(this.field12035, false);
            } else if (DELUXE_CLIENT.player.getMainHandStack().getItem() != Items.EXPERIENCE_BOTTLE) {
                this.operation4040();
            } else if (!DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack())) {
                RecoveredType118.operation1673(Hand.MAIN_HAND);
            }
        } else if (this.field12033 != -1) {
            if (DELUXE_CLIENT.player.getMainHandStack().getItem() != Items.EXPERIENCE_BOTTLE) {
                RecoveredType118.operation1691(this.field12033, false);
                this.field12033 = -1;
            } else if (!DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack())) {
                RecoveredType118.operation1673(Hand.MAIN_HAND);
            }
        } else if (RecoveredType118.operation1688(Items.EXPERIENCE_BOTTLE) != -1) {
            this.field12033 = RecoveredType118.operation1682();
            RecoveredType118.operation1691(RecoveredType118.operation1688(Items.EXPERIENCE_BOTTLE), false);
        } else if (RecoveredType118.operation1683(Items.EXPERIENCE_BOTTLE) != -1) {
            this.field12034 = RecoveredType118.operation1683(Items.EXPERIENCE_BOTTLE);
            this.field12035 = RecoveredType118.operation1682();
            RecoveredType121.getInstance().operation1746(this.field12034, this.field12035, 1);
        } else {
            if (!RecoveredType118.operation1699(Items.EXPERIENCE_BOTTLE) && !this.field12036) {
                this.field12036 = true;
                RecoveredType282.operation4874(this.category.getIcon(), Items.EXPERIENCE_BOTTLE.getDefaultStack().getName().getString(), Text.literal(field12047).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
            }
        }
    }

    @Override
    protected void onDisable() {
        this.field12031 = false;
        this.operation4040();
    }

    private ClickAction() {
        this.field12027 = this.addSetting(new KeybindSetting(field12038, field12039));
        this.field12028 = new KeybindSetting(field12040, field12041);
        this.field12029 = this.addSetting(new BooleanSetting(field12042, field12043, false));
        this.field12030 = this.addSetting(new KeybindSetting(field12044, field12045, Keybind.operation4003(2)));
        this.field12030.operation3277(() -> this.field12029.isValueRestored1601());
    }

    public static ClickAction getInstance() {
        if (field12026 == null) {
            field12026 = new ClickAction();
        }
        return field12026;
    }

    private void operation4040() {
        this.field12036 = false;
        if (this.field12033 != -1) {
            RecoveredType118.operation1691(this.field12033, false);
            this.field12033 = -1;
        }
        if (this.field12034 != -1) {
            if (this.field12035 == -1) {
                if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960()) {
                    this.field12034 = -1;
                }
            } else if (!RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960() && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                RecoveredType121.getInstance().operation1746(this.field12034, this.field12035, 1);
                this.field12035 = -1;
                this.field12034 = -1;
            }
        }
    }
}
