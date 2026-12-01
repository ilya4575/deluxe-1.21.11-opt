package client.utils;

import client.events.EventBus;
import client.events.EventHandler;
import client.events.RecoveredType202;
import client.managers.ModuleManager;
import client.modules.Module;
import client.modules.render.Interface;
import client.modules.render.StructureInfo;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;

public final class RecoveredType261 {

    private static final RecoveredType261 field16179 = new RecoveredType261();

    private final Map<Module, Boolean> field16180 = new IdentityHashMap<>();

    private boolean field16181;

    private long field16182;

    private float field16183;

    private float field16184;

    @EventHandler(Integer.MIN_VALUE)
    private final EventListener<RecoveredType202> field16185;

    private static final long field16186 = 1000000L;

    private static final String field16187 = "is Enabled!";

    private static final String field16188 = "is Disabled!";

    private static final long field16189 = 1000000L;

    private static final float field16190 = 0.05F;

    private static final float field16191 = 1000.0F;

    private static final String TEXT_COOLDOWNS = "cooldowns";

    private static final float field16192 = 0.001F;

    private static final String TEXT_WATERMARK = "watermark";

    private static final String TEXT_KEYBINDS = "keybinds";

    private static final String TEXT_POTIONS = "potions";

    private static final String TEXT_COOLDOWNS_2 = "cooldowns";

    private static final String TEXT_STAFFS = "staffs";

    private static final String TEXT_SERVERBINDS = "serverbinds";

    private static final String TEXT_INVENTORY = "inventory";

    private static final String TEXT_TARGET = "Target";

    private static final String TEXT_TARGET_2 = "target";

    private static final String TEXT_ARROWS = "arrows";

    private static final float field16193 = 12.0F;

    private static final float field16194 = 12.0F;

    private static final float field16195 = 12.0F;

    private static final float field16196 = 12.0F;

    private static final float field16197 = 12.0F;

    private static final float field16198 = 12.0F;

    private static final float field16199 = 12.0F;

    private static final float field16200 = 12.0F;

    private static final String TEXT_POTIONS_2 = "potions";

    private static final float field16201 = 12.0F;

    private static final float field16202 = 12.0F;

    private static final String TEXT_POTIONS_3 = "potions";

    private static final String TEXT_COOLDOWNS_3 = "cooldowns";

    private static final float field16203 = 34.0F;

    private static final float field16204 = 12.0F;

    private static final float field16205 = 20.0F;

    private static final float field16206 = 12.0F;

    private static final float field16207 = 30.0F;

    private static final String TEXT_NOTIFY = "notify";

    private static final String TEXT_TOASTS = "toasts";

    private static final float field16208 = 0.001F;

    private static final String TEXT_TOASTS_2 = "toasts";

    private static final String TEXT_TOASTS_3 = "toasts";

    private static final String TEXT_TOASTS_4 = "toasts";

    private static final String TEXT_TOASTS_5 = "toasts";

    public static void operation4783() {
        EventBus.getInstance().subscribe(field16179);
    }

    private RecoveredType261() {
        this.field16182 = System.nanoTime() / field16186;
        this.field16185 = value1 -> {
            RecoveredType68.setField3692(false);
            Interface.getInstance().operation3767();
            MinecraftClient client2 = MinecraftClient.getInstance();
            if (client2 != null && client2.player != null && client2.world != null) {
                if (!(client2.currentScreen instanceof LevelLoadingScreen) && !(client2.currentScreen instanceof ProgressScreen) && !(client2.currentScreen instanceof MessageScreen)) {
                    long longValue3 = System.nanoTime() / field16189;
                    float floatValue5 = Math.min(field16190, (float) (longValue3 - this.field16182) / field16191);
                    this.field16182 = longValue3;
                    float floatValue6 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
                    float floatValue7 = value1.getField5233() * floatValue6;
                    float floatValue8 = value1.getField5234() * floatValue6;
                    RecoveredType44.operation1131(client2, floatValue5);
                    RecoveredType44.setField2083(value1.getField5231());
                    RecoveredType57.operation1298();
                    RecoveredType57.operation1273((float) (client2.mouse.getScaledX(client2.getWindow()) * floatValue6), (float) (client2.mouse.getScaledY(client2.getWindow()) * floatValue6), RecoveredType44.isField2076(), floatValue7, floatValue8);
                    RecoveredType282.operation4876(RecoveredType44.isField2076());
                    this.operation4784();
                    if (StructureInfo.getInstance().isEnabled()) {
                        StructureInfo.getInstance().operation4400(value1);
                        RecoveredType94.operation3314(value1.getField5231());
                    }
                    if (!client2.options.hudHidden && Interface.getInstance().operation3762(TEXT_COOLDOWNS)) {
                        RecoveredType127.operation3671(client2, value1.getField5233(), value1.getField5234());
                        RecoveredType94.operation3314(value1.getField5231());
                    }
                    String text9 = "";
                    boolean flag10 = false;
                    for (String text12 : new ArrayList<>(RecoveredType57.getField3101())) {
                        if ((!RecoveredType57.operation1302(text12) || !client2.options.hudHidden) && Interface.getInstance().operation3762(text12)) {
                            if (client2.currentScreen == null && text12.equals(text9)) {
                                RecoveredType68.setField3692(true);
                                value1.getField5231().createNewRootLayer();
                                value1.getField5231().applyBlur();
                                RecoveredType94.operation3367(1);
                                flag10 = true;
                            } else {
                                value1.getField5231().createNewRootLayer();
                            }
                            float floatValue13 = RecoveredType57.operation1286(text12);
                            float[] floatValue14 = RecoveredType57.operation1290(text12);
                            boolean flag15 = Math.abs(floatValue13 - 1.0F) > field16192 && floatValue14 != null;
                            if (flag15) {
                                RecoveredType44.operation1129(floatValue14[0], floatValue14[1], floatValue13);
                            }
                            switch(text12) {
                                case TEXT_WATERMARK:
                                    RecoveredType39.operation1036(client2, field16193, field16194);
                                    break;
                                case TEXT_KEYBINDS:
                                    RecoveredType112.operation1707(field16195, floatValue8 - field16196);
                                    break;
                                case TEXT_POTIONS:
                                    this.field16183 = RecoveredType158.operation3877(client2, floatValue7 - field16197, field16198);
                                    break;
                                case TEXT_COOLDOWNS_2:
                                    this.field16184 = RecoveredType127.operation3663(client2, floatValue7 - field16199, field16200 + (!RecoveredType57.operation1270(TEXT_POTIONS_2) ? this.field16183 : 0.0F));
                                    break;
                                case TEXT_STAFFS:
                                    RecoveredType349.operation3097(floatValue7 - field16201, field16202 + (!RecoveredType57.operation1270(TEXT_POTIONS_3) ? this.field16183 : 0.0F) + (!RecoveredType57.operation1270(TEXT_COOLDOWNS_3) ? this.field16184 : 0.0F));
                                    break;
                                case TEXT_SERVERBINDS:
                                    RecoveredType302.operation2751(client2, floatValue7 / 2.0F, floatValue8 - field16203);
                                    break;
                                case TEXT_INVENTORY:
                                    RecoveredType43.operation1047(client2, field16204, floatValue8 / 2.0F - field16205);
                                    break;
                                case TEXT_TARGET:
                                    RecoveredType166.operation1920(client2, field16206, floatValue8 / 2.0F + field16207);
                                    break;
                                case TEXT_TARGET_2:
                                    RecoveredType299.operation4944(client2, floatValue7, floatValue8, floatValue5);
                                    break;
                                case TEXT_ARROWS:
                                    RecoveredType240.operation2426(floatValue7, floatValue8);
                            }
                            if (flag15) {
                                RecoveredType44.operation1134();
                            }
                        }
                    }
                    if (flag10) {
                        RecoveredType94.operation3367(0);
                    }
                    value1.getField5231().createNewRootLayer();
                    if (Interface.getInstance().operation3762(TEXT_NOTIFY)) {
                        boolean flag18 = Math.abs(RecoveredType57.operation1286(TEXT_TOASTS) - 1.0F) > field16208 && RecoveredType57.operation1290(TEXT_TOASTS_2) != null;
                        if (flag18) {
                            RecoveredType44.operation1129(RecoveredType57.operation1290(TEXT_TOASTS_3)[0], RecoveredType57.operation1290(TEXT_TOASTS_4)[1], RecoveredType57.operation1286(TEXT_TOASTS_5));
                        }
                        RecoveredType282.operation4878(floatValue7, floatValue8);
                        if (flag18) {
                            RecoveredType44.operation1134();
                        }
                    }
                    value1.getField5231().createNewRootLayer();
                    RecoveredType57.operation1269((float) (client2.mouse.getScaledX(client2.getWindow()) * floatValue6), (float) (client2.mouse.getScaledY(client2.getWindow()) * floatValue6), RecoveredType44.isField2076());
                    if (RecoveredType76.operation1489()) {
                        value1.getField5231().createNewRootLayer();
                    }
                    RecoveredType76.operation1485((float) (client2.mouse.getScaledX(client2.getWindow()) * floatValue6), (float) (client2.mouse.getScaledY(client2.getWindow()) * floatValue6), RecoveredType44.isField2076());
                    if (!RecoveredType174.operation4032()) {
                        RecoveredType94.operation3314(value1.getField5231());
                        RecoveredType174.operation4029(value1.getField5231());
                    }
                }
            } else {
                this.field16181 = false;
                this.field16180.clear();
            }
        };
    }

    private void operation4784() {
        boolean flag1 = !this.field16181;
        for (Module module3 : ModuleManager.getModules()) {
            Boolean value4 = this.field16180.put(module3, module3.isEnabled());
            if (!flag1 && value4 != null && value4 != module3.isEnabled()) {
                RecoveredType282.operation4872(module3.category.getIcon(), module3.name, module3.isEnabled() ? field16187 : field16188, module3.isEnabled());
            }
        }
        this.field16181 = true;
    }
}
