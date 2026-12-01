package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class RecoveredType61 extends Screen {

    private static RecoveredType61 field3269;

    private RecoveredType22 field3270 = new RecoveredType22();

    private long field3271 = System.currentTimeMillis();

    private static final String TEXT_DELUXE_AUTOCOLLECTOR = "cracked by t.me/readysrs";

    private static final float field3272 = 1.91F;

    private static final float field3273 = 640.0F;

    private static final float field3274 = 360.0F;

    private static final float field3275 = 1.91F;

    private static final float field3276 = 0.05F;

    private static final float field3277 = 1000.0F;

    private static final float field3278 = 0.003F;

    public boolean keyPressed(KeyInput value1) {
        if (value1.key() == 256) {
            if (!RecoveredType219.getInstance().operation2160()) {
                RecoveredType219.getInstance().operation2159();
            }
            return true;
        } else if (this.field3270.field1165 == null) {
            return super.keyPressed(value1);
        } else {
            if (value1.key() == 259) {
                this.field3270.field1165.operation5049();
            } else if (value1.key() == 261) {
                this.field3270.field1165.operation5061();
            } else if (value1.key() == 263) {
                this.field3270.field1165.operation5050(-1, (value1.modifiers() & 1) != 0);
            } else if (value1.key() == 262) {
                this.field3270.field1165.operation5050(1, (value1.modifiers() & 1) != 0);
            } else if (value1.key() == 268) {
                this.field3270.field1165.operation5054((value1.modifiers() & 1) != 0);
            } else if (value1.key() == 269) {
                this.field3270.field1165.operation5053((value1.modifiers() & 1) != 0);
            } else if (value1.key() == 65 && (value1.modifiers() & 2) != 0) {
                this.field3270.field1165.operation5060();
            } else if (value1.key() == 257) {
                this.field3270.field1165 = null;
            }
            return true;
        }
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean mouseReleased(Click value1_2) {
        return value1_2.button() == 0 && RecoveredType219.getInstance().operation2182((float) value1_2.x() * operation1125(), (float) value1_2.y() * operation1125()) ? true : super.mouseReleased(value1_2);
    }

    private static float operation1125() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        return RecoveredType219.getInstance().operation2140((float) doubleValue1 * operation1125(), (float) doubleValue3 * operation1125(), doubleValue7, this.field3270.field1149);
    }

    public boolean charTyped(CharInput value1_3) {
        if (this.field3270.field1165 == null) {
            return super.charTyped(value1_3);
        } else {
            if (value1_3.codepoint() >= 32) {
                this.field3270.field1165.operation3184(String.valueOf((char) value1_3.codepoint()));
            }
            return true;
        }
    }

    private RecoveredType61() {
        super(Text.literal(TEXT_DELUXE_AUTOCOLLECTOR));
    }

    public boolean mouseClicked(Click value1_4, boolean flag2) {
        if (value1_4.button() == 0) {
            this.field3270.field1165 = null;
        }
        for (int index3 = this.field3270.field1160.size() - 1; index3 >= this.field3270.field1161; index3--) {
            if (RecoveredType293.operation4920((float) value1_4.x() * operation1125(), (float) value1_4.y() * operation1125(), this.field3270.field1160.get(index3).field1239(), this.field3270.field1160.get(index3).field1240(), this.field3270.field1160.get(index3).field1241(), this.field3270.field1160.get(index3).field1242())) {
                if (value1_4.button() == 0) {
                    this.field3270.field1160.get(index3).action().run();
                    return true;
                }
                if (value1_4.button() == 1 && this.field3270.field1160.get(index3).rightAction() != null) {
                    this.field3270.field1160.get(index3).rightAction().run();
                    return true;
                }
            }
        }
        return true;
    }

    public static RecoveredType61 instance() {
        if (field3269 == null) {
            field3269 = new RecoveredType61();
        }
        return field3269;
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
        this.field3270.operation841(drawContext1_2, Math.min(field3272, Math.min(this.width * operation1125() / field3273, this.height * operation1125() / field3274) * field3275), intValue2_2 * operation1125(), intValue3_2 * operation1125());
        RecoveredType94.operation3352(drawContext1_2);
        RecoveredType44.setField2083(drawContext1_2);
        RecoveredType219.getInstance().operation2181(this.field3270, this.width * operation1125(), this.height * operation1125(), RecoveredType219.getInstance().operation2143(), Math.min(field3276, (float) (System.currentTimeMillis() - this.field3271) / field3277));
        this.field3271 = System.currentTimeMillis();
        RecoveredType94.operation3413();
        if (!RecoveredType219.getInstance().isField5316() && RecoveredType219.getInstance().operation2143() <= field3278) {
            MinecraftClient.getInstance().setScreen(null);
        }
    }
}
