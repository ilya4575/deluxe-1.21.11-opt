package client.modules.player;

import client.events.RecoveredType290;
import client.mixins.HandledScreenAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

@ModuleInfo(name = "ItemScroller", description = "Шифт с ЛКМ мгновенно перекидывает предметы под курсором.", category = Category.PLAYER)
public final class ItemScroller extends Module {

    private static ItemScroller field1537;

    private final NumberSetting field1538;

    private long field1539;

    private final EventListener<RecoveredType290> field1540;

    private static final String field1541 = "Задержка";

    private static final String field1542 = "Задержка между перекидываниями.";

    private static final float field1543 = 500.0F;

    private static final float field1544 = 10.0F;

    private static final float field1545 = 50.0F;

    private static final String field1546 = "ms";

    public static ItemScroller getInstance() {
        if (field1537 == null) {
            field1537 = new ItemScroller();
        }
        return field1537;
    }

    private ItemScroller() {
        this.field1538 = this.addSetting(new NumberSetting(field1541, field1542).operation2122(0.0F, field1543).operation2121(field1544).operation2114(field1545).operation2118(field1546));
        this.field1540 = value1 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.currentScreen instanceof HandledScreen value2) {
                if (InputUtil.isKeyPressed(DELUXE_CLIENT.getWindow(), 340) || InputUtil.isKeyPressed(DELUXE_CLIENT.getWindow(), 344)) {
                    if (GLFW.glfwGetMouseButton(DELUXE_CLIENT.getWindow().getHandle(), 0) == 1) {
                        if (!((float) (System.currentTimeMillis() - this.field1539) < this.field1538.getValueRestored2131())) {
                            Slot value4 = ((HandledScreenAccessor) value2).hoveredSlot();
                            if (value4 != null && value4.hasStack()) {
                                this.field1539 = System.currentTimeMillis();
                                RecoveredType118.operation1675(value4.id, 0, SlotActionType.QUICK_MOVE, false);
                            }
                        }
                    }
                }
            }
        };
    }
}
