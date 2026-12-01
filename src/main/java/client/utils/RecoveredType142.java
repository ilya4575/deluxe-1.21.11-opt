package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class RecoveredType142 extends Screen {

    private static RecoveredType142 field4674;

    private RecoveredType22 field4675 = new RecoveredType22();

    private long field4676 = System.currentTimeMillis();

    private static final String TEXT_DELUXE_POTIONCOMBINER = "cracked by t.me/readysrs";

    private static final float field4677 = 1.66F;

    private static final float field4678 = 640.0F;

    private static final float field4679 = 360.0F;

    private static final float field4680 = 1.66F;

    private static final float field4681 = 0.05F;

    private static final float field4682 = 1000.0F;

    private static final float field4683 = 0.003F;

    public static RecoveredType142 instance() {
        if (field4674 == null) {
            field4674 = new RecoveredType142();
        }
        return field4674;
    }

    public boolean charTyped(CharInput value1) {
        if (this.field4675.field1165 == null) {
            return super.charTyped(value1);
        } else {
            if (value1.codepoint() >= 32) {
                this.field4675.field1165.operation3184(String.valueOf((char) value1.codepoint()));
            }
            return true;
        }
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
        this.field4675.operation841(drawContext1_2, Math.min(field4677, Math.min(this.width * operation1125() / field4678, this.height * operation1125() / field4679) * field4680), intValue2_2 * operation1125(), intValue3_2 * operation1125());
        RecoveredType94.operation3352(drawContext1_2);
        RecoveredType44.setField2083(drawContext1_2);
        RecoveredType214.getInstance().operation4404(this.field4675, this.width * operation1125(), this.height * operation1125(), RecoveredType214.getInstance().operation4410(), Math.min(field4681, (float) (System.currentTimeMillis() - this.field4676) / field4682));
        this.field4676 = System.currentTimeMillis();
        RecoveredType94.operation3413();
        if (!RecoveredType214.getInstance().isField13684() && RecoveredType214.getInstance().operation4410() <= field4683) {
            MinecraftClient.getInstance().setScreen(null);
        }
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        return RecoveredType214.getInstance().operation4432((float) doubleValue1 * operation1125(), (float) doubleValue3 * operation1125(), doubleValue7, this.field4675.field1149);
    }

    public boolean mouseClicked(Click value1_2, boolean flag2) {
        if (this.field4675.field1166 != null) {
            if (value1_2.button() != 0) {
                this.field4675.field1166.operation1979(Keybind.operation4003(value1_2.button()));
            }
            this.field4675.field1166 = null;
            RecoveredType104.getInstance().operation3631();
            if (value1_2.button() != 0) {
                return true;
            }
        }
        if (value1_2.button() == 0) {
            this.field4675.field1165 = null;
        }
        for (int index3 = this.field4675.field1160.size() - 1; index3 >= this.field4675.field1161; index3--) {
            if (RecoveredType293.operation4920((float) value1_2.x() * operation1125(), (float) value1_2.y() * operation1125(), this.field4675.field1160.get(index3).field1239(), this.field4675.field1160.get(index3).field1240(), this.field4675.field1160.get(index3).field1241(), this.field4675.field1160.get(index3).field1242())) {
                if (value1_2.button() == 0) {
                    this.field4675.field1160.get(index3).action().run();
                    return true;
                }
                if (value1_2.button() == 1 && this.field4675.field1160.get(index3).rightAction() != null) {
                    this.field4675.field1160.get(index3).rightAction().run();
                    return true;
                }
            }
        }
        return true;
    }

    private RecoveredType142() {
        super(Text.literal(TEXT_DELUXE_POTIONCOMBINER));
    }

    public boolean shouldPause() {
        return false;
    }

    private static float operation1125() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean keyPressed(KeyInput value1_3) {
        if (this.field4675.field1166 != null) {
            this.field4675.field1166.operation1980(value1_3.key() != 256 && value1_3.key() != 261 ? value1_3.key() : -1);
            this.field4675.field1166 = null;
            RecoveredType104.getInstance().operation3631();
            return true;
        } else if (value1_3.key() == 256) {
            if (!RecoveredType214.getInstance().operation4418()) {
                RecoveredType214.getInstance().operation4425();
            }
            return true;
        } else if (this.field4675.field1165 == null) {
            return super.keyPressed(value1_3);
        } else {
            if (value1_3.key() == 259) {
                this.field4675.field1165.operation5049();
            } else if (value1_3.key() == 261) {
                this.field4675.field1165.operation5061();
            } else if (value1_3.key() == 263) {
                this.field4675.field1165.operation5050(-1, (value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 262) {
                this.field4675.field1165.operation5050(1, (value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 268) {
                this.field4675.field1165.operation5054((value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 269) {
                this.field4675.field1165.operation5053((value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 65 && (value1_3.modifiers() & 2) != 0) {
                this.field4675.field1165.operation5060();
            } else if (value1_3.key() == 257) {
                this.field4675.field1165 = null;
            }
            return true;
        }
    }
}
