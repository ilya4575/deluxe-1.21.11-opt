package client.modules.misc;

import client.events.RecoveredType290;
import client.mixins.HandledScreenAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.KeybindSetting;
import client.utils.EventListener;
import client.utils.ChatUtils;
import java.util.ArrayList;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.Component;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "Dev", description = "По бинду расписывает в чат всё, что известно о предмете под курсором.", category = Category.MISC)
public final class Dev extends Module {

    private static Dev field12982;

    public KeybindSetting field12983;

    private boolean field12984;

    private final EventListener<RecoveredType290> field12985 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.getWindow() != null) {
            if (!this.field12983.operation1984() || !this.field12983.getField4981().operation4002(DELUXE_CLIENT.getWindow().getHandle(), true)) {
                this.field12984 = false;
            } else if (!this.field12984) {
                this.field12984 = true;
                if (DELUXE_CLIENT.currentScreen instanceof HandledScreen value2 && ((HandledScreenAccessor) value2).hoveredSlot() != null) {
                    ItemStack itemStack7 = ((HandledScreenAccessor) value2).hoveredSlot().getStack();
                    if (!itemStack7.isEmpty()) {
                        ArrayList list4 = new ArrayList();
                        list4.add("предмет: " + Registries.ITEM.getId(itemStack7.getItem()) + " x" + itemStack7.getCount());
                        list4.add("имя: " + itemStack7.getName().getString());
                        list4.add("слот: " + ((HandledScreenAccessor) value2).hoveredSlot().id + " в контейнере " + ((HandledScreenAccessor) value2).hoveredSlot().getIndex());
                        for (Component value6 : itemStack7.getComponents()) {
                            list4.add(Registries.DATA_COMPONENT_TYPE.getId(value6.type()) + ": " + value6.value());
                        }
                        for (Text value9 : itemStack7.getTooltip(TooltipContext.create(DELUXE_CLIENT.world), DELUXE_CLIENT.player, TooltipType.ADVANCED)) {
                            list4.add("лор: " + Formatting.strip(value9.getString()));
                        }
                        DELUXE_CLIENT.keyboard.setClipboard(String.join(field12988, list4));
                        ChatUtils.operation2021("Скопировано в буфер: &7" + itemStack7.getName().getString() + "&r, строк &7" + list4.size());
                    }
                }
            }
        }
    };

    private static final String field12986 = "Инфо о предмете";

    private static final String field12987 = "Клавиша, по которой предмет под курсором расписывается в чат.";

    private static final String field12988 = "\n";

    private Dev() {
        this.field12983 = this.addSetting(new KeybindSetting(field12986, field12987));
    }

    public static Dev getInstance() {
        if (field12982 == null) {
            field12982 = new Dev();
        }
        return field12982;
    }
}
