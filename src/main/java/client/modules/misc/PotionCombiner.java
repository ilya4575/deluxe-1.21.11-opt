package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.KeybindSetting;
import client.utils.RecoveredType104;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType142;
import client.utils.ChatUtils;
import client.utils.RecoveredType214;
import client.utils.RecoveredType33;
import java.util.ArrayDeque;
import java.util.Random;
import net.minecraft.client.gui.screen.ChatScreen;

@ModuleInfo(name = "PotionCombiner", description = "Комбинирует бафы SpookyTime: по бинду кидает зелья пресета по очереди.", category = Category.MISC)
public final class PotionCombiner extends Module {

    private static PotionCombiner field8990;

    public KeybindSetting field8991;

    private final Random field8992 = new Random();

    private final ArrayDeque<String> field8993 = new ArrayDeque<>();

    private boolean field8994;

    private long field8995;

    private long field8996;

    private String field8997 = "";

    private final EventListener<RecoveredType290> field8998 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getWindow() != null) {
            if (this.field8991.operation1984() && this.field8991.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field8994 && !(DELUXE_CLIENT.currentScreen instanceof ChatScreen) && !(DELUXE_CLIENT.currentScreen instanceof RecoveredType142)) {
                RecoveredType214.getInstance().operation4409();
                DELUXE_CLIENT.setScreen(RecoveredType142.instance());
            }
            this.field8994 = this.field8991.operation1984() && this.field8991.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
                this.operation3044();
                this.operation3045();
            }
        }
    };

    private static final String field8999 = "Открыть меню";

    private static final String field9000 = "Клавиша, которая открывает окно Potion Combiner.";

    private static final long field9001 = 80L;

    private static final long field9002 = 2500L;

    public static PotionCombiner getInstance() {
        if (field8990 == null) {
            field8990 = new PotionCombiner();
        }
        return field8990;
    }

    @Override
    protected void onEnable() {
        this.field8997 = "";
        this.field8996 = 0L;
    }

    private void operation3043(String text1) {
        if (text1 != null && !text1.isBlank()) {
            if (!text1.equals(this.field8997) || System.currentTimeMillis() >= this.field8996) {
                ChatUtils.operation2021("&8[&dPotionCombiner&8] &f" + text1);
                this.field8997 = text1;
                this.field8996 = System.currentTimeMillis() + field9002;
            }
        }
    }

    private void operation3044() {
        for (RecoveredType104.NestedType497 value2 : RecoveredType104.getInstance().field10676) {
            boolean flag3 = value2.field10693.operation1984() && value2.field10693.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && DELUXE_CLIENT.currentScreen == null;
            if (value2.field10692 && flag3 && !value2.field10695 && this.field8993.isEmpty()) {
                for (RecoveredType104.NestedType498 value5 : value2.field10694) {
                    this.field8993.add(value5.field10699);
                }
                this.field8995 = System.currentTimeMillis();
                this.operation3043("Комбо &d" + value2.field10691 + "&f: кидаю " + value2.field10694.size() + " зелья по очереди.");
            }
            value2.field10695 = flag3;
        }
    }

    private void operation3045() {
        if (!this.field8993.isEmpty() && DELUXE_CLIENT.currentScreen == null && System.currentTimeMillis() >= this.field8995) {
            if (!RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
                String text1_3 = this.field8993.poll();
                for (ServerHelper.NestedType539 value3 : ServerHelper.getInstance().getField12059()) {
                    if (value3.getField12194() == null && value3.getField12195().name.equals(text1_3)) {
                        ServerHelper.getInstance().operation4045();
                        ServerHelper.getInstance().operation4043(value3);
                        break;
                    }
                }
                this.field8995 = System.currentTimeMillis() + field9001 + this.field8992.nextInt(40);
            }
        }
    }

    private PotionCombiner() {
        this.field8991 = this.addSetting(new KeybindSetting(field8999, field9000));
    }

    @Override
    protected void onDisable() {
        this.field8993.clear();
    }

    private void operation3047(String text1_2) {
        this.operation3043(text1_2);
        if (this.isEnabled()) {
            this.toggle();
        }
    }
}
