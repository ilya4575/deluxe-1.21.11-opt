package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class RecoveredType317 extends Screen {

    private static RecoveredType317 field8411;

    private RecoveredType22 field8412 = new RecoveredType22();

    private long field8413 = System.currentTimeMillis();

    private static final String TEXT_DELUXE_BOTMANAGER = "cracked by t.me/readysrs";

    private static final float field8414 = 1.91F;

    private static final float field8415 = 640.0F;

    private static final float field8416 = 360.0F;

    private static final float field8417 = 1.91F;

    private static final float field8418 = 0.05F;

    private static final float field8419 = 1000.0F;

    private static final float field8420 = 0.003F;

    public boolean keyPressed(KeyInput value1) {
        if (value1.key() == 256) {
            if (!RecoveredType314.getInstance().operation5012()) {
                RecoveredType314.getInstance().operation4987();
            }
            return true;
        } else if (this.field8412.field1165 == null && this.client.options.dropKey.matchesKey(value1) && RecoveredType314.getInstance().operation5013((value1.modifiers() & 2) != 0)) {
            return true;
        } else if (this.field8412.field1165 == null) {
            return super.keyPressed(value1);
        } else {
            if (value1.key() == 259) {
                this.field8412.field1165.operation5049();
            } else if (value1.key() == 261) {
                this.field8412.field1165.operation5061();
            } else if (value1.key() == 263) {
                this.field8412.field1165.operation5050(-1, (value1.modifiers() & 1) != 0);
            } else if (value1.key() == 262) {
                this.field8412.field1165.operation5050(1, (value1.modifiers() & 1) != 0);
            } else if (value1.key() == 268) {
                this.field8412.field1165.operation5054((value1.modifiers() & 1) != 0);
            } else if (value1.key() == 269) {
                this.field8412.field1165.operation5053((value1.modifiers() & 1) != 0);
            } else if (value1.key() == 65 && (value1.modifiers() & 2) != 0) {
                this.field8412.field1165.operation5060();
            } else if (value1.key() == 86 && (value1.modifiers() & 2) != 0) {
                this.field8412.field1165.operation3184(MinecraftClient.getInstance().keyboard.getClipboard().trim());
            } else if (value1.key() == 257) {
                this.field8412.field1165 = null;
            }
            return true;
        }
    }

    public boolean mouseClicked(Click value1_2, boolean flag2) {
        if (value1_2.button() == 0) {
            this.field8412.field1165 = null;
        }
        for (int index3 = this.field8412.field1160.size() - 1; index3 >= this.field8412.field1161; index3--) {
            if (RecoveredType293.operation4920((float) value1_2.x() * operation1125(), (float) value1_2.y() * operation1125(), this.field8412.field1160.get(index3).field1239(), this.field8412.field1160.get(index3).field1240(), this.field8412.field1160.get(index3).field1241(), this.field8412.field1160.get(index3).field1242())) {
                if (value1_2.button() == 0) {
                    this.field8412.field1160.get(index3).action().run();
                    return true;
                }
                if (value1_2.button() == 1 && this.field8412.field1160.get(index3).rightAction() != null) {
                    this.field8412.field1160.get(index3).rightAction().run();
                    return true;
                }
            }
        }
        return true;
    }

    private static float operation1125() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean mouseReleased(Click value1_3) {
        return value1_3.button() == 0 && RecoveredType314.getInstance().operation5005((float) value1_3.x() * operation1125(), (float) value1_3.y() * operation1125()) ? true : super.mouseReleased(value1_3);
    }

    private RecoveredType317() {
        super(Text.literal(TEXT_DELUXE_BOTMANAGER));
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        return RecoveredType314.getInstance().operation5016((float) doubleValue1 * operation1125(), (float) doubleValue3 * operation1125(), doubleValue7, this.field8412.field1149);
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public boolean charTyped(CharInput value1_4) {
        if (this.field8412.field1165 == null) {
            return super.charTyped(value1_4);
        } else {
            if (value1_4.codepoint() >= 32) {
                this.field8412.field1165.operation3184(String.valueOf((char) value1_4.codepoint()));
            }
            return true;
        }
    }

    public static RecoveredType317 instance() {
        if (field8411 == null) {
            field8411 = new RecoveredType317();
        }
        return field8411;
    }

    public boolean shouldPause() {
        return false;
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
        this.field8412.operation841(drawContext1_2, Math.min(field8414, Math.min(this.width * operation1125() / field8415, this.height * operation1125() / field8416) * field8417), intValue2_2 * operation1125(), intValue3_2 * operation1125());
        RecoveredType94.operation3352(drawContext1_2);
        RecoveredType44.setField2083(drawContext1_2);
        RecoveredType314.getInstance().operation4997(this.field8412, this.width * operation1125(), this.height * operation1125(), RecoveredType314.getInstance().operation5018(), Math.min(field8418, (float) (System.currentTimeMillis() - this.field8413) / field8419));
        this.field8413 = System.currentTimeMillis();
        RecoveredType94.operation3413();
        if (!RecoveredType314.getInstance().getField17009().isEmpty()) {
            drawContext1_2.drawItemTooltip(this.textRenderer, RecoveredType314.getInstance().getField17009(), intValue2_2, intValue3_2);
        }
        if (!RecoveredType314.getInstance().isField17003() && RecoveredType314.getInstance().operation5018() <= field8420) {
            MinecraftClient.getInstance().setScreen(null);
        }
    }
}
