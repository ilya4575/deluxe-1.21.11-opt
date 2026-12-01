package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import client.utils.RecoveredType98;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.inventory.Inventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

@ModuleInfo(name = "ChestStealer", description = "Автоматически забирает все предметы из сундуков.", category = Category.MISC)
public final class ChestStealer extends Module {

    private static ChestStealer field16044;

    public RecoveredType311 field16045;

    public BooleanSetting field16046;

    public BooleanSetting field16047;

    private final RecoveredType98 field16048 = new RecoveredType98();

    private boolean field16049;

    public final EventListener<RecoveredType290> field16050 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.currentScreen != null) {
            if (!this.field16045.operation5067(TEXT_FUNTIME_3) || !DELUXE_CLIENT.currentScreen.getTitle().getString().contains(field16057)) {
                if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value2) {
                    Inventory value7 = value2.getInventory();
                    ArrayList list4 = new ArrayList();
                    for (int index5 = 0; index5 < value7.size(); index5++) {
                        if (!value7.getStack(index5).isEmpty()) {
                            list4.add(index5);
                        }
                    }
                    if (!list4.isEmpty() && this.field16048.operation3610(this.field16045.operation5067(TEXT_FUNTIME_4) ? field16058 : field16059)) {
                        RecoveredType118.operation1675((Integer) list4.get(ThreadLocalRandom.current().nextInt(list4.size())), 0, SlotActionType.QUICK_MOVE, false);
                        this.field16049 = true;
                        this.field16048.operation3616();
                    }
                    if (this.field16047.isValueRestored1601() && this.field16049) {
                        boolean flag8 = false;
                        for (int index6 = 0; index6 < value7.size(); index6++) {
                            if (!value7.getStack(index6).isEmpty()) {
                                flag8 = true;
                                break;
                            }
                        }
                        if (!flag8) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field16049 = false;
                        }
                    }
                }
            }
        }
    };

    private static final String field16051 = "Режим использования";

    private static final String field16052 = "Пауза между кликами под сервер.";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_VANILLA = "Vanilla";

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final String field16053 = "Отключить хитбоксы";

    private static final String field16054 = "Не целиться в сущности, пока модуль включён.";

    private static final String field16055 = "Авто-закрытие";

    private static final String field16056 = "Закрывает сундук, когда он опустел.";

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String field16057 = "☃ Аукцион ";

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final long field16058 = 400L;

    private static final long field16059 = 10L;

    private ChestStealer() {
        this.field16045 = this.addSetting(new RecoveredType311(field16051, field16052, TEXT_FUNTIME, TEXT_VANILLA, TEXT_FUNTIME_2));
        this.field16046 = this.addSetting(new BooleanSetting(field16053, field16054, true));
        this.field16047 = this.addSetting(new BooleanSetting(field16055, field16056, true));
    }

    public static ChestStealer getInstance() {
        if (field16044 == null) {
            field16044 = new ChestStealer();
        }
        return field16044;
    }
}
