package client.modules.combat;

import client.events.RecoveredType36;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;
import client.utils.EventListener;
import net.minecraft.screen.slot.SlotActionType;

@ModuleInfo(name = "BlockSlot", description = "Не даёт выкинуть предмет из выбранных слотов хотбара.", category = Category.COMBAT)
public final class BlockSlot extends Module {

    private static BlockSlot field4660;

    public RecoveredType197 field4661;

    private final EventListener<RecoveredType36> field4662 = value1 -> {
        if (DELUXE_CLIENT.player != null && value1.getField1511() == SlotActionType.THROW && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            if (value1.getField1509() >= 36 && value1.getField1509() <= 44 && this.operation1873(value1.getField1509() - 36)) {
                value1.operation3820();
            }
        }
    };

    private static final String field4663 = "Слоты";

    private static final String field4664 = "Какие слоты хотбара защищать от выброса.";

    private static final String field4665 = "1";

    private static final String field4666 = "2";

    private static final String field4667 = "3";

    private static final String field4668 = "4";

    private static final String field4669 = "5";

    private static final String field4670 = "6";

    private static final String field4671 = "7";

    private static final String field4672 = "8";

    private static final String field4673 = "9";

    public boolean operation1873(int intValue1) {
        return this.isEnabled() && this.field4661.operation3991(intValue1);
    }

    public static BlockSlot getInstance() {
        if (field4660 == null) {
            field4660 = new BlockSlot();
        }
        return field4660;
    }

    private BlockSlot() {
        this.field4661 = this.addSetting(new RecoveredType197(field4663, field4664, new String[] { field4665, field4666, field4667, field4668, field4669, field4670, field4671, field4672, field4673 }));
    }
}
