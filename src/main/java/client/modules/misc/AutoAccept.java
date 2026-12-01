package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.MultiSelectSetting;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType282;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

@ModuleInfo(name = "AutoAccept", description = "Сам принимает телепорты, приглашения в клан и командные дуэли.", category = Category.MISC)
public final class AutoAccept extends Module {

    private static AutoAccept field7940;

    public MultiSelectSetting field7941;

    public BooleanSetting field7942;

    private static final String[] field7943 = new String[] { AutoAccept.field7964, AutoAccept.field7965, AutoAccept.field7966, AutoAccept.field7967, AutoAccept.field7968, AutoAccept.TEXT_HAS_REQUESTED_TO_TELEPORT, AutoAccept.TEXT_TELEPORT_TO_YOU, AutoAccept.TEXT_THIS_REQUEST_WILL_TIMEOUT_AFTER, AutoAccept.field7969 };

    private static final Pattern field7944 = Pattern.compile(AutoAccept.field7970);

    private static final Pattern field7945 = Pattern.compile(AutoAccept.field7971);

    private long field7946;

    private boolean field7947;

    public final EventListener<RecoveredType290> field7948 = value1 -> {
        if (this.field7947 && DELUXE_CLIENT.player != null && DELUXE_CLIENT.currentScreen != null) {
            if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value2) {
                if (DELUXE_CLIENT.currentScreen.getTitle().getString().contains(field7963)) {
                    Inventory value5 = value2.getInventory();
                    for (int index4 = 0; index4 < value5.size(); index4++) {
                        if (value5.getStack(index4).getItem() == Items.GREEN_STAINED_GLASS_PANE) {
                            RecoveredType118.operation1675(index4, 0, SlotActionType.QUICK_MOVE, true);
                            DELUXE_CLIENT.player.closeHandledScreen();
                            break;
                        }
                    }
                }
                this.field7947 = false;
            }
        }
    };

    private static final String field7949 = "Принимать что/куда?";

    private static final String field7950 = "Какие приглашения принимать самому.";

    private static final String field7951 = "Телепортации";

    private static final String field7952 = "В клан";

    private static final String field7953 = "В командные дуэли";

    private static final String field7954 = "Телепортации";

    private static final String field7955 = "В клан";

    private static final String field7956 = "В командные дуэли";

    private static final String field7957 = "Только друзья";

    private static final String field7958 = "Принимать, только если в сообщении есть ник друга.";

    private static final String field7959 = "Телепортации";

    private static final String TEXT_TPACCEPT = "tpaccept";

    private static final String TEXT_AUTOACCEPT = "AutoAccept";

    private static final String field7960 = "Принял телепорт";

    private static final String field7961 = "В клан";

    private static final String TEXT_AUTOACCEPT_2 = "AutoAccept";

    private static final String field7962 = "В командные дуэли";

    private static final String TEXT_AUTOACCEPT_3 = "AutoAccept";

    private static final String field7963 = "Приглашение в команду";

    private static final String field7964 = "просит телепортироваться";

    private static final String field7965 = "хочет телепортироваться";

    private static final String field7966 = "Заявка буудет автоматически отменена через";

    private static final String field7967 = "просит телепортироваться к Вам.";

    private static final String field7968 = "120 секунд";

    private static final String TEXT_HAS_REQUESTED_TO_TELEPORT = "has requested to teleport";

    private static final String TEXT_TELEPORT_TO_YOU = "teleport to you";

    private static final String TEXT_THIS_REQUEST_WILL_TIMEOUT_AFTER = "This request will timeout after";

    private static final String field7969 = "120 seconds";

    private static final String field7970 = "\\[⚔] (\\w+) приглашает Вас в клан";

    private static final String field7971 = "\\[⚔] Игрок (.+?) приглашает вас в свою дуэльную команду!";

    public static AutoAccept getInstance() {
        if (field7940 == null) {
            field7940 = new AutoAccept();
        }
        return field7940;
    }

    private boolean operation2817(String text1) {
        for (String text3 : RecoveredType191.operation2037()) {
            if (text1.toLowerCase(Locale.ROOT).contains(text3.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    private AutoAccept() {
        this.field7941 = this.addSetting(new MultiSelectSetting(field7949, field7950).operation3987(field7951, field7952, field7953).operation3995(field7954, field7955, field7956));
        this.field7942 = this.addSetting(new BooleanSetting(field7957, field7958, true));
    }

    public void operation2818(String text1_2) {
        if (this.isEnabled() && DELUXE_CLIENT.player != null && text1_2 != null) {
            if (!this.field7942.isValueRestored1601() || this.operation2817(text1_2)) {
                if (this.field7941.operation3993(field7959)) {
                    for (String text5 : field7943) {
                        if (text1_2.contains(text5)) {
                            this.field7946 = System.currentTimeMillis();
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_TPACCEPT);
                            RecoveredType282.operation4872(this.category.getIcon(), TEXT_AUTOACCEPT, field7960, true);
                            return;
                        }
                    }
                }
                if (this.field7941.operation3993(field7961)) {
                    Matcher value6 = field7944.matcher(text1_2);
                    if (value6.find()) {
                        this.field7946 = System.currentTimeMillis();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("clan accept " + value6.group(1));
                        RecoveredType282.operation4872(this.category.getIcon(), TEXT_AUTOACCEPT_2, "Принял в клан от " + value6.group(1), true);
                        return;
                    }
                }
                if (this.field7941.operation3993(field7962)) {
                    Matcher value7 = field7945.matcher(text1_2);
                    if (value7.find()) {
                        this.field7946 = System.currentTimeMillis();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("duel team accept " + value7.group(1));
                        this.field7947 = true;
                        RecoveredType282.operation4872(this.category.getIcon(), TEXT_AUTOACCEPT_3, "Принял дуэль от " + value7.group(1), true);
                    }
                }
            }
        }
    }
}
