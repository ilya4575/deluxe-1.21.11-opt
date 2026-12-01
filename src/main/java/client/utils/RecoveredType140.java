package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class RecoveredType140 extends Screen {

    private static RecoveredType140 field11058;

    private RecoveredType22 field11059 = new RecoveredType22();

    private long field11060 = System.currentTimeMillis();

    private static final String TEXT_DELUXE_AUTOBUY = "cracked by t.me/readysrs";

    private static final float field11061 = 640.0F;

    private static final float field11062 = 360.0F;

    private static final float field11063 = 0.05F;

    private static final float field11064 = 1000.0F;

    private static final float field11065 = 0.003F;

    public void render(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
        this.field11059.operation841(drawContext1, Math.min(1.0F, Math.min(this.width * operation1125() / field11061, this.height * operation1125() / field11062)), intValue2 * operation1125(), intValue3 * operation1125());
        RecoveredType94.operation3352(drawContext1);
        RecoveredType44.setField2083(drawContext1);
        RecoveredType334.getInstance().operation5097(this.field11059, this.width * operation1125(), this.height * operation1125(), RecoveredType334.getInstance().operation5091(), Math.min(field11063, (float) (System.currentTimeMillis() - this.field11060) / field11064));
        if (this.field11059.field1162 != null && GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), 0) != 1) {
            this.field11059.field1162 = null;
        } else if (this.field11059.field1162 != null && this.field11059.field1158.get(this.field11059.field1162) != null) {
            this.field11059.field1162.operation2126(RecoveredType22.operation855((intValue2 * operation1125() - this.field11059.field1158.get(this.field11059.field1162)[0]) / this.field11059.field1158.get(this.field11059.field1162)[1], 0.0F, 1.0F));
        }
        this.field11060 = System.currentTimeMillis();
        RecoveredType94.operation3413();
        if (!RecoveredType334.getInstance().isField17612() && RecoveredType334.getInstance().operation5091() <= field11065) {
            MinecraftClient.getInstance().setScreen(null);
        }
    }

    public boolean mouseReleased(Click value1) {
        this.field11059.field1162 = null;
        return super.mouseReleased(value1);
    }

    public boolean shouldPause() {
        return false;
    }

    private static float operation1125() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean charTyped(CharInput value1_2) {
        if (this.field11059.field1165 == null) {
            return super.charTyped(value1_2);
        } else {
            if (value1_2.codepoint() >= 32) {
                this.field11059.field1165.operation3184(String.valueOf((char) value1_2.codepoint()));
            }
            return true;
        }
    }

    private RecoveredType140() {
        super(Text.literal(TEXT_DELUXE_AUTOBUY));
    }

    public boolean keyPressed(KeyInput value1_3) {
        if (value1_3.key() == 256) {
            if (!RecoveredType334.getInstance().operation5084()) {
                RecoveredType334.getInstance().operation5081();
            }
            return true;
        } else if (this.field11059.field1165 == null) {
            return super.keyPressed(value1_3);
        } else {
            if (value1_3.key() == 259) {
                this.field11059.field1165.operation5049();
            } else if (value1_3.key() == 261) {
                this.field11059.field1165.operation5061();
            } else if (value1_3.key() == 263) {
                this.field11059.field1165.operation5050(-1, (value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 262) {
                this.field11059.field1165.operation5050(1, (value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 268) {
                this.field11059.field1165.operation5054((value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 269) {
                this.field11059.field1165.operation5053((value1_3.modifiers() & 1) != 0);
            } else if (value1_3.key() == 65 && (value1_3.modifiers() & 2) != 0) {
                this.field11059.field1165.operation5060();
            } else if (value1_3.key() == 257) {
                this.field11059.field1165 = null;
            }
            return true;
        }
    }

    public void renderBackground(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        return RecoveredType334.getInstance().operation5089((float) doubleValue1 * operation1125(), (float) doubleValue3 * operation1125(), doubleValue7, this.field11059.field1149);
    }

    public static RecoveredType140 instance() {
        if (field11058 == null) {
            field11058 = new RecoveredType140();
        }
        return field11058;
    }

    public boolean mouseClicked(Click value1_4, boolean flag2) {
        if (value1_4.button() == 0) {
            this.field11059.field1165 = null;
        }
        for (int index3 = this.field11059.field1160.size() - 1; index3 >= this.field11059.field1161; index3--) {
            if (RecoveredType293.operation4920((float) value1_4.x() * operation1125(), (float) value1_4.y() * operation1125(), this.field11059.field1160.get(index3).field1239(), this.field11059.field1160.get(index3).field1240(), this.field11059.field1160.get(index3).field1241(), this.field11059.field1160.get(index3).field1242())) {
                if (value1_4.button() == 0) {
                    this.field11059.field1160.get(index3).action().run();
                    return true;
                }
                if (value1_4.button() == 1 && this.field11059.field1160.get(index3).rightAction() != null) {
                    this.field11059.field1160.get(index3).rightAction().run();
                    return true;
                }
            }
        }
        return true;
    }
}
