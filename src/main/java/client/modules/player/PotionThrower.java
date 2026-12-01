package client.modules.player;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.KeybindSetting;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType17;
import client.utils.Keybind;
import client.utils.RecoveredType211;
import client.utils.RecoveredType237;
import client.utils.RecoveredType33;
import java.util.ArrayList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;

@ModuleInfo(name = "PotionThrower", description = "Быстрое метание бафов через колесо.", category = Category.PLAYER)
public final class PotionThrower extends Module {

    private static PotionThrower field15269;

    public KeybindSetting field15270;

    public RecoveredType2 field15271;

    public RecoveredType213 field15272;

    private final ArrayList<String> field15273 = new ArrayList<>();

    private final RecoveredType211 field15274 = new RecoveredType211();

    private boolean field15275;

    private final EventListener<RecoveredType290> field15276 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            this.operation4573();
        }
    };

    private static final String field15277 = "Открыть колесо";

    private static final String field15278 = "Удерживай клавишу, наводи на зелье и отпускай, чтобы кинуть.";

    private static final String field15279 = "Количество зелий";

    private static final String field15280 = "Сколько секторов в колесе.";

    private static final double field15281 = 3.0;

    private static final double field15282 = 2.0;

    private static final double field15283 = 7.0;

    private static final String field15284 = "Слоты колеса";

    private static final String field15285 = ";";

    private static final String field15286 = ";";

    public void operation4557() {
        String text1 = String.join(field15286, this.field15273);
        ArrayList list2 = new ArrayList<>(this.field15273);
        this.field15272.operation5055(text1);
        this.field15273.clear();
        this.field15273.addAll(list2);
    }

    public boolean operation4559() {
        return this.field15270.operation1984() && this.operation4562();
    }

    public ArrayList<String> operation4560() {
        if (this.field15273.isEmpty()) {
            for (String text4 : this.field15272.getValueRestored5059().split(field15285, -1)) {
                this.field15273.add(text4);
            }
        }
        int intValue5 = Math.max(2, Math.min(7, this.field15271.operation2119()));
        while (this.field15273.size() < intValue5) {
            this.field15273.add("");
        }
        while (this.field15273.size() > intValue5) {
            this.field15273.remove(this.field15273.size() - 1);
        }
        return this.field15273;
    }

    private PotionThrower() {
        this.field15270 = this.addSetting(new KeybindSetting(field15277, field15278, Keybind.operation4001(86)));
        this.field15271 = this.addSetting(new RecoveredType2(field15279, field15280, field15281, field15282, field15283, 1.0));
        this.field15272 = this.addSetting(new RecoveredType213(field15284, "", "", 512));
        this.field15272.operation3277(() -> false);
        this.field15272.operation3279(this.field15273::clear);
    }

    public void operation4561(RecoveredType17 value1_2) {
        if (value1_2 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && !RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
            if (RecoveredType118.operation1690(value1x -> RecoveredType17.CHECKER.test(value1x, value1_2)) != -1) {
                ServerHelper.getInstance().operation4060(value1_2.name());
                RecoveredType33.getInstance().operation967(DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1690(value1x_2 -> RecoveredType17.CHECKER.test(value1x_2, value1_2))).copy(), true);
            } else if (RecoveredType118.operation1690(value2 -> this.operation4567(value2, value1_2) != -1) != -1 && RecoveredType118.operation1695(0, 35) != -1) {
                ServerHelper.getInstance().operation4060(value1_2.name());
                RecoveredType33.getInstance().operation967(((BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1690(value2_2 -> this.operation4567(value2_2, value1_2) != -1)).get(DataComponentTypes.BUNDLE_CONTENTS)).get(this.operation4567(DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1690(value2_3 -> this.operation4567(value2_3, value1_2) != -1)), value1_2)).copy(), true);
            }
        }
    }

    private boolean operation4562() {
        return this.field15270.getField4981().getField11928() == Keybind.NestedType537.MOUSE ? GLFW.glfwGetMouseButton(DELUXE_CLIENT.getWindow().getHandle(), this.field15270.getField4981().getField11929()) == 1 : GLFW.glfwGetKey(DELUXE_CLIENT.getWindow().getHandle(), this.field15270.getField4981().getField11929()) == 1;
    }

    public static PotionThrower getInstance() {
        if (field15269 == null) {
            field15269 = new PotionThrower();
        }
        return field15269;
    }

    private int operation4567(ItemStack itemStack1, RecoveredType17 value2_4) {
        if (itemStack1.get(DataComponentTypes.BUNDLE_CONTENTS) == null) {
            return -1;
        } else {
            for (int index3 = 0; index3 < ((BundleContentsComponent) itemStack1.get(DataComponentTypes.BUNDLE_CONTENTS)).size(); index3++) {
                if (RecoveredType17.CHECKER.test(((BundleContentsComponent) itemStack1.get(DataComponentTypes.BUNDLE_CONTENTS)).get(index3), value2_4)) {
                    return index3;
                }
            }
            return -1;
        }
    }

    public ArrayList<RecoveredType17> operation4569() {
        ArrayList list1 = new ArrayList();
        RecoveredType237.operation4602();
        for (RecoveredType17 value3 : RecoveredType237.getField15515()) {
            if (value3.item() == Items.SPLASH_POTION) {
                list1.add(value3);
            }
        }
        return list1;
    }

    public RecoveredType17 operation4570(int intValue1) {
        if (intValue1 >= 0 && intValue1 < this.operation4560().size() && !this.operation4560().get(intValue1).isEmpty()) {
            for (RecoveredType17 value3_2 : RecoveredType237.getField15515()) {
                if (value3_2.name().equals(this.operation4560().get(intValue1))) {
                    return value3_2;
                }
            }
            return null;
        } else {
            return null;
        }
    }

    private void operation4573() {
        if (this.field15270.operation1984()) {
            boolean flag1 = this.operation4562() && (DELUXE_CLIENT.currentScreen == null || DELUXE_CLIENT.currentScreen == this.field15274);
            if (flag1 && !this.field15275 && (DELUXE_CLIENT.currentScreen == null || this.field15274.closing())) {
                DELUXE_CLIENT.setScreen(this.field15274);
            }
            if (!flag1 && this.field15275 && DELUXE_CLIENT.currentScreen == this.field15274 && !this.field15274.pickerOpen() && !this.field15274.closing()) {
                if (this.field15274.draggedSlot() != -1) {
                    this.field15274.releaseHeldSlot(this.field15274.hoveredSlot());
                } else if (this.field15274.hoveredSlot() != -1) {
                    this.operation4561(this.operation4570(this.field15274.hoveredSlot()));
                }
                this.field15274.startClosing();
            }
            this.field15275 = flag1;
        }
    }
}
