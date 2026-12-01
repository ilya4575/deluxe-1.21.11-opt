package client.utils;

import java.util.function.IntConsumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class RecoveredType74 extends Screen implements RecoveredType174.NestedType536 {

    private static final float field9673 = 92.0F;

    private static final float field9674 = 6.0F;

    private static final float field9675 = 10.0F;

    private static final float field9676 = 0.62F;

    private static final float field9677 = 20.0F;

    private static final float field9678 = 0.8F;

    private final ItemStack[] field9679;

    private final IntConsumer field9680;

    private final RecoveredType53[] field9681;

    private final RecoveredType53 field9682 = new RecoveredType53();

    private int field9683 = -1;

    private float field9684;

    private boolean field9685;

    private static final String TEXT_SWAPWHEEL = "SwapWheel";

    private static final float field9686 = 92.0F;

    private static final double field9687 = 0.22;

    private static final double field9688 = 0.22;

    private static final float field9689 = 0.01F;

    private static final double field9690 = 2.0;

    private static final double field9691 = 2.0;

    private static final float field9692 = 140.0F;

    private static final float field9693 = 56.0F;

    private static final float field9694 = 0.17F;

    private static final float field9695 = 0.004F;

    private static final float field9696 = 0.88F;

    private static final float field9697 = 0.12F;

    private static final float field9698 = 92.0F;

    private static final float field9699 = 360.0F;

    private static final double field9700 = 0.18;

    private static final float field9701 = -90.0F;

    private static final float field9702 = 0.03F;

    private static final float field9703 = 6.0F;

    private static final float field9704 = 10.0F;

    private static final float field9705 = 0.8F;

    private static final float field9706 = 0.28F;

    private static final float field9707 = 0.62F;

    private static final float field9708 = 0.62F;

    private static final float field9709 = 6.0F;

    private static final float field9710 = 6.0F;

    private static final float field9711 = 0.004F;

    private static final float field9712 = 0.16F;

    private static final float field9713 = 20.0F;

    private static final String field9714 = "+";

    private static final float field9715 = 0.4F;

    private static final float field9716 = 0.3F;

    private static final float field9717 = 20.0F;

    private static final float field9718 = 1.25F;

    private static final double field9719 = 360.0;

    private static final double field9720 = 90.0;

    private static final double field9721 = 2.0;

    private static final double field9722 = 360.0;

    private static final double field9723 = 360.0;

    public boolean closing() {
        return this.field9685;
    }

    public boolean pickerOpen() {
        return false;
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    private void clampCursor(MinecraftClient client1, float floatValue2, float floatValue3) {
        if (client1.isWindowFocused()) {
            Window value4 = client1.getWindow();
            double doubleValue5 = (double) value4.getFramebufferWidth() / floatValue2;
            double doubleValue7 = (double) value4.getFramebufferHeight() / floatValue3;
            double doubleValue9 = floatValue2 / field9690 * doubleValue5;
            double doubleValue11 = floatValue3 / field9691 * doubleValue7;
            double doubleValue13 = client1.mouse.getX() - doubleValue9;
            double doubleValue15 = client1.mouse.getY() - doubleValue11;
            double doubleValue17 = (this.field9684 - 1.0) * doubleValue5;
            double doubleValue19 = Math.hypot(doubleValue13, doubleValue15);
            if (doubleValue19 > doubleValue17) {
                double doubleValue21 = doubleValue17 / doubleValue19;
                GLFW.glfwSetCursorPos(value4.getHandle(), doubleValue9 + doubleValue13 * doubleValue21, doubleValue11 + doubleValue15 * doubleValue21);
            }
        }
    }

    private static float space() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean shouldPause() {
        return false;
    }

    public void startClosing() {
        if (!this.field9685) {
            this.field9685 = true;
            this.field9683 = -1;
            this.field9682.operation1173(0.0, field9688, RecoveredType189.field12301);
            RecoveredType174.operation4030(this);
            if (this.client != null && this.client.currentScreen == this) {
                this.client.setScreen(null);
            }
        }
    }

    public void close() {
        this.startClosing();
    }

    private int hoveredAt(float floatValue1, float floatValue2_2, float floatValue3_2, float floatValue4_2) {
        float floatValue5_2 = floatValue1 - floatValue3_2;
        float floatValue6_2 = floatValue2_2 - floatValue4_2;
        if (Math.hypot(floatValue5_2, floatValue6_2) > this.field9684 * field9718) {
            return -1;
        } else {
            double doubleValue7_2 = field9719 / this.field9679.length;
            double doubleValue9_2 = Math.toDegrees(Math.atan2(floatValue6_2, floatValue5_2)) + field9720 + doubleValue7_2 / field9721;
            while (doubleValue9_2 < 0.0) {
                doubleValue9_2 += field9722;
            }
            doubleValue9_2 %= field9723;
            return Math.min(this.field9679.length - 1, (int) (doubleValue9_2 / doubleValue7_2));
        }
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_3) {
        if (!this.field9685) {
            this.drawWheel(drawContext1_2, true);
        }
    }

    private void drawSlot(int intValue1, float floatValue2_3, float floatValue3_3, float floatValue4_4, float floatValue5, float floatValue6) {
        ItemStack itemStack7 = this.field9679[intValue1];
        if (itemStack7.isEmpty()) {
            float floatValue11 = field9713 * floatValue4_4;
            RecoveredType267.operation4841(RecoveredType95.BOLD, field9714, floatValue2_3, floatValue3_3 - floatValue11 / 2.0F, floatValue11, RecoveredType293.operation4922(RecoveredType243.operation2429(field9715 + field9716 * floatValue6), floatValue5));
        } else {
            float floatValue8 = field9717 * floatValue4_4;
            float floatValue9 = Math.round((floatValue2_3 - floatValue8 / 2.0F) * 2.0F) / 2.0F;
            float floatValue10 = Math.round((floatValue3_3 - floatValue8 / 2.0F) * 2.0F) / 2.0F;
            RecoveredType86.operation1554(itemStack7, floatValue9, floatValue10, floatValue8, RecoveredType63.noDecorations(floatValue5));
        }
    }

    private String trimmedName(int intValue1_2) {
        String text2 = RecoveredType337.operation3056(this.field9679[intValue1_2].getName().getString());
        return text2.length() <= 16 ? text2 : text2.substring(0, 15) + "…";
    }

    public int hoveredSlot() {
        return this.field9683;
    }

    private void drawWheel(DrawContext drawContext1_3, boolean flag2) {
        MinecraftClient client3 = MinecraftClient.getInstance();
        if (client3.player != null) {
            RecoveredType94.operation3352(drawContext1_3);
            RecoveredType44.setField2083(drawContext1_3);
            float floatValue4_5 = this.width * space();
            float floatValue5_3 = this.height * space();
            float floatValue6_3 = floatValue4_5 / 2.0F;
            float floatValue7 = floatValue5_3 / 2.0F;
            this.field9684 = Math.min(field9692, Math.max(field9693, Math.min(floatValue4_5, floatValue5_3) * field9694));
            if (flag2) {
                this.clampCursor(client3, floatValue4_5, floatValue5_3);
            }
            this.field9682.operation1171();
            float floatValue8_2 = (float) client3.mouse.getScaledX(client3.getWindow()) * space();
            float floatValue9_2 = (float) client3.mouse.getScaledY(client3.getWindow()) * space();
            this.field9683 = flag2 && !this.field9685 ? this.hoveredAt(floatValue8_2, floatValue9_2, floatValue6_3, floatValue7) : -1;
            float floatValue10_2 = this.field9682.operation1174();
            if (!(floatValue10_2 <= field9695)) {
                float floatValue11_2 = this.field9684 * (field9696 + field9697 * floatValue10_2);
                float floatValue12 = floatValue11_2 / field9698;
                float floatValue13 = field9699 / this.field9679.length;
                for (int index14 = 0; index14 < this.field9679.length; index14++) {
                    this.field9681[index14].operation1171();
                    this.field9681[index14].operation1173(index14 == this.field9683 ? 1.0 : 0.0, field9700, RecoveredType189.field12301);
                    float floatValue15 = this.field9681[index14].operation1174();
                    float floatValue16 = field9701 - floatValue13 / 2.0F + floatValue13 * index14;
                    double doubleValue17_2 = Math.toRadians(floatValue16 + floatValue13 / 2.0F);
                    float floatValue19 = 1.0F + field9702 * floatValue15;
                    RecoveredType44.operation1129(floatValue6_3, floatValue7, floatValue19);
                    RecoveredType292.operation4897(RecoveredType292.NestedType603.MIDDLE, floatValue6_3, floatValue7, floatValue11_2, floatValue16, floatValue13, field9703 * floatValue12 / floatValue19, field9704 * floatValue12, this.sliceColor(floatValue15), field9705 * (1.0F - field9706 * floatValue15), floatValue10_2);
                    float floatValue20 = floatValue6_3 + (float) Math.cos(doubleValue17_2) * floatValue11_2 * field9707;
                    float floatValue21 = floatValue7 + (float) Math.sin(doubleValue17_2) * floatValue11_2 * field9708;
                    this.drawSlot(index14, floatValue20, floatValue21, floatValue12, floatValue10_2, floatValue15);
                    RecoveredType44.operation1134();
                }
                if (this.field9683 != -1 && !this.field9679[this.field9683].isEmpty()) {
                    String text22 = this.trimmedName(this.field9683);
                    RecoveredType267.operation4841(RecoveredType95.SEMI_BOLD, text22, floatValue6_3, floatValue7 + floatValue11_2 + field9709, field9710, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue10_2));
                }
                RecoveredType94.operation3413();
            }
        }
    }

    protected void init() {
        RecoveredType174.operation4033(RecoveredType74.class);
        if (!this.field9685) {
            this.field9682.operation1173(1.0, field9687, RecoveredType189.field12301);
        }
    }

    public RecoveredType74(ItemStack[] itemStack1, IntConsumer value2) {
        super(Text.literal(TEXT_SWAPWHEEL));
        this.field9684 = field9686;
        this.field9679 = itemStack1;
        this.field9680 = value2;
        this.field9681 = new RecoveredType53[itemStack1.length];
        for (int index3 = 0; index3 < itemStack1.length; index3++) {
            this.field9681[index3] = new RecoveredType53();
        }
    }

    public boolean mouseClicked(Click value1, boolean flag2_2) {
        if (this.field9683 == -1 || value1.button() != 1 && (value1.button() != 0 || !this.field9679[this.field9683].isEmpty())) {
            return super.mouseClicked(value1, flag2_2);
        } else {
            this.field9680.accept(this.field9683);
            return true;
        }
    }

    @Override
    public boolean renderClosing(DrawContext drawContext1_4) {
        this.drawWheel(drawContext1_4, false);
        return this.field9682.operation1174() > field9689;
    }

    private int sliceColor(float floatValue1_2) {
        int intValue2_3 = RecoveredType243.operation2433();
        return floatValue1_2 > field9711 ? RecoveredType293.operation4911(intValue2_3, RecoveredType293.field16518, field9712 * floatValue1_2) : intValue2_3;
    }
}
