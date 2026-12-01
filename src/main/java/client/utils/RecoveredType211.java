package client.utils;

import client.modules.player.PotionThrower;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class RecoveredType211 extends Screen implements RecoveredType174.NestedType536 {

    private static final float field13387 = 92.0F;

    private static final float field13388 = 6.0F;

    private static final float field13389 = 10.0F;

    private static final float field13390 = 0.62F;

    private static final float field13391 = 20.0F;

    private static final float field13392 = 0.8F;

    private static final float field13393 = 13.0F;

    private static final float field13394 = 12.0F;

    private final ArrayList<RecoveredType53> field13395 = new ArrayList<>();

    private final RecoveredType53 field13396 = new RecoveredType53();

    private final RecoveredType53 field13397 = new RecoveredType53();

    private final ArrayList<RecoveredType53> field13398 = new ArrayList<>();

    private final HashMap<String, ItemStack> field13399 = new HashMap<>();

    private int field13400 = -1;

    private int field13401 = -1;

    private int field13402 = -1;

    private int field13403 = -1;

    private float field13404;

    private float field13405;

    private float field13406;

    private float field13407;

    private float field13408;

    private float field13409;

    private float field13410;

    private boolean field13411;

    private static final String TEXT_POTIONWHEEL = "PotionWheel";

    private static final float field13412 = 92.0F;

    private static final double field13413 = 0.22;

    private static final double field13414 = 0.22;

    private static final float field13415 = 0.01F;

    private static final double field13416 = 2.0;

    private static final double field13417 = 2.0;

    private static final float field13418 = 140.0F;

    private static final float field13419 = 56.0F;

    private static final float field13420 = 0.17F;

    private static final double field13421 = 0.32;

    private static final double field13422 = 0.16;

    private static final float field13423 = 0.004F;

    private static final float field13424 = 0.88F;

    private static final float field13425 = 0.12F;

    private static final float field13426 = 92.0F;

    private static final float field13427 = 360.0F;

    private static final double field13428 = 0.18;

    private static final float field13429 = -90.0F;

    private static final float field13430 = 0.03F;

    private static final float field13431 = 6.0F;

    private static final float field13432 = 10.0F;

    private static final float field13433 = 0.35F;

    private static final float field13434 = 0.8F;

    private static final float field13435 = 0.62F;

    private static final float field13436 = 0.62F;

    private static final float field13437 = 20.0F;

    private static final float field13438 = 6.0F;

    private static final float field13439 = 6.0F;

    private static final float field13440 = 6.0F;

    private static final float field13441 = 0.004F;

    private static final float field13442 = 12.0F;

    private static final float field13443 = 20.0F;

    private static final String field13444 = "+";

    private static final float field13445 = 0.4F;

    private static final float field13446 = 0.3F;

    private static final float field13447 = 20.0F;

    private static final String field13448 = "Очистить";

    private static final float field13449 = 6.0F;

    private static final float field13450 = 16.0F;

    private static final float field13451 = 6.0F;

    private static final float field13452 = 13.0F;

    private static final float field13453 = 4.0F;

    private static final float field13454 = 4.0F;

    private static final float field13455 = 4.0F;

    private static final float field13456 = 6.0F;

    private static final float field13457 = 6.0F;

    private static final float field13458 = 13.0F;

    private static final float field13459 = 13.0F;

    private static final double field13460 = 0.16;

    private static final float field13461 = 0.12F;

    private static final float field13462 = 0.12F;

    private static final float field13463 = 0.72F;

    private static final float field13464 = 0.28F;

    private static final float field13465 = 4.0F;

    private static final float field13466 = 6.0F;

    private static final float field13467 = 2.5F;

    private static final float field13468 = 8.0F;

    private static final float field13469 = 8.0F;

    private static final float field13470 = 4.0F;

    private static final float field13471 = 6.5F;

    private static final float field13472 = 3.0F;

    private static final float field13473 = 6.0F;

    private static final int field13474 = -42386;

    private static final float field13475 = 8.0F;

    private static final float field13476 = 4.0F;

    private static final float field13477 = 6.5F;

    private static final float field13478 = 3.0F;

    private static final float field13479 = 6.0F;

    private static final float field13480 = 1.25F;

    private static final double field13481 = 360.0;

    private static final double field13482 = 90.0;

    private static final double field13483 = 2.0;

    private static final double field13484 = 360.0;

    private static final double field13485 = 360.0;

    private static final String field13486 = "Очистить";

    private static final int field13487 = -16777216;

    private ItemStack potionStack(RecoveredType17 value1) {
        return this.field13399.computeIfAbsent(value1.name(), value1x -> {
            RecoveredType19 value2 = RecoveredType19.operation715(value1x);
            ItemStack itemStack3 = value1.displayStack().copy();
            if (value2 != null) {
                itemStack3.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(value2.getField731() | field13487), List.of(), Optional.empty()));
            }
            return itemStack3;
        });
    }

    private static float space() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    private void clampCursor(MinecraftClient client1, float floatValue2, float floatValue3) {
        if (client1.isWindowFocused()) {
            Window value4 = client1.getWindow();
            double doubleValue5 = (double) value4.getFramebufferWidth() / floatValue2;
            double doubleValue7 = (double) value4.getFramebufferHeight() / floatValue3;
            double doubleValue9 = floatValue2 / field13416 * doubleValue5;
            double doubleValue11 = floatValue3 / field13417 * doubleValue7;
            double doubleValue13 = client1.mouse.getX() - doubleValue9;
            double doubleValue15 = client1.mouse.getY() - doubleValue11;
            double doubleValue17 = (this.field13404 - 1.0) * doubleValue5;
            double doubleValue19 = Math.hypot(doubleValue13, doubleValue15);
            if (doubleValue19 > doubleValue17) {
                double doubleValue21 = doubleValue17 / doubleValue19;
                GLFW.glfwSetCursorPos(value4.getHandle(), doubleValue9 + doubleValue13 * doubleValue21, doubleValue11 + doubleValue15 * doubleValue21);
            }
        }
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public RecoveredType211() {
        super(Text.literal(TEXT_POTIONWHEEL));
        this.field13404 = field13412;
    }

    public int hoveredSlot() {
        return this.field13400;
    }

    public void close() {
        if (this.pickerOpen()) {
            this.closePicker();
        } else {
            this.startClosing();
        }
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
        if (!this.field13411) {
            this.drawWheel(drawContext1_2, true);
        }
    }

    private void drawPicker(float floatValue1, float floatValue2_2, float floatValue3_2, float floatValue4_3) {
        ArrayList list5 = thrower().operation4569();
        ArrayList list6 = this.pickerRows(list5);
        float floatValue7 = 0.0F;
        for (String text9 : (Iterable<String>) (Iterable<?>) (list6)) {
            floatValue7 = Math.max(floatValue7, RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text9, field13449));
        }
        this.field13409 = field13450 + floatValue7 + field13451;
        this.field13410 = list6.size() * field13452 + field13453;
        this.field13407 = floatValue1;
        this.field13408 = Math.max(field13454, Math.min(floatValue3_2 - this.field13410 - field13455, floatValue2_2 - this.field13410 / 2.0F));
        float floatValue20 = field13456 * (1.0F - floatValue4_3);
        float floatValue21 = this.field13407 + floatValue20;
        RecoveredType243.operation2434(floatValue21, this.field13408, this.field13409, this.field13410, floatValue4_3, field13457);
        this.field13403 = -1;
        while (this.field13398.size() < list6.size()) {
            this.field13398.add(new RecoveredType53());
        }
        float floatValue10 = this.field13397.operation1174();
        for (int index11 = 0; index11 < list6.size(); index11++) {
            float floatValue12 = this.field13408 + 2.0F + index11 * field13458;
            boolean flag13 = this.pickerOpen() && this.field13405 >= floatValue21 && this.field13405 <= floatValue21 + this.field13409 && this.field13406 >= floatValue12 && this.field13406 < floatValue12 + field13459;
            if (flag13) {
                this.field13403 = index11;
            }
            RecoveredType53 value14 = this.field13398.get(index11);
            value14.operation1171();
            value14.operation1173(flag13 ? 1.0 : 0.0, field13460, RecoveredType189.field12301);
            float floatValue15 = value14.operation1174();
            float floatValue16 = (float) RecoveredType189.field12307.operation4309(Math.max(0.0F, Math.min(1.0F, floatValue10 * (1.0F + list6.size() * field13461) - index11 * field13462)));
            float floatValue17 = floatValue4_3 * floatValue16 * (field13463 + field13464 * floatValue15);
            float floatValue18 = floatValue21 + field13465 + field13466 * (1.0F - floatValue16) + 2.0F * floatValue15;
            boolean flag19 = index11 >= list5.size();
            if (!flag19) {
                RecoveredType86.operation1554(this.potionStack((RecoveredType17) list5.get(index11)), floatValue18, floatValue12 + field13467, field13468, RecoveredType63.noDecorations(floatValue4_3 * floatValue16));
            }
            if (flag19) {
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, (String) list6.get(index11), floatValue18 + field13469 + field13470, floatValue12 + field13471 - field13472, field13473, RecoveredType293.operation4922(RecoveredType293.operation4911(RecoveredType243.operation2429(1.0F), field13474, floatValue15), floatValue17));
            } else {
                RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, this.potionName((RecoveredType17) list5.get(index11)), floatValue18 + field13475 + field13476, floatValue12 + field13477 - field13478, field13479, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue17));
            }
        }
    }

    public void releaseHeldSlot(int intValue1) {
        if (this.field13401 != -1) {
            if (intValue1 != -1 && intValue1 != this.field13401 && intValue1 < slots().size() && this.field13401 < slots().size()) {
                Collections.swap(slots(), this.field13401, intValue1);
                thrower().operation4557();
            }
            this.field13401 = -1;
        }
    }

    public boolean mouseReleased(Click value1_2) {
        if (value1_2.button() == 0 && this.field13401 != -1) {
            this.releaseHeldSlot(this.field13400);
            return true;
        } else {
            return super.mouseReleased(value1_2);
        }
    }

    protected void init() {
        RecoveredType174.operation4031(this);
        this.field13411 = false;
        this.field13400 = -1;
        this.field13401 = -1;
        this.field13402 = -1;
        this.field13396.operation1173(1.0, field13413, RecoveredType189.field12301);
    }

    private void closePicker() {
        this.field13402 = -1;
        this.field13403 = -1;
        if (!thrower().operation4559()) {
            this.startClosing();
        }
    }

    private static ArrayList<String> slots() {
        return thrower().operation4560();
    }

    public int draggedSlot() {
        return this.field13401;
    }

    public boolean shouldPause() {
        return false;
    }

    public void startClosing() {
        if (!this.field13411) {
            this.field13411 = true;
            this.field13400 = -1;
            this.field13401 = -1;
            this.field13402 = -1;
            this.field13396.operation1173(0.0, field13414, RecoveredType189.field12301);
            RecoveredType174.operation4030(this);
            if (this.client != null && this.client.currentScreen == this) {
                this.client.setScreen(null);
            }
        }
    }

    private void openPicker(int intValue1_2) {
        this.field13402 = intValue1_2;
        this.field13401 = -1;
    }

    private void drawWheel(DrawContext drawContext1_3, boolean flag2) {
        MinecraftClient client3 = MinecraftClient.getInstance();
        if (client3.player != null) {
            RecoveredType94.operation3352(drawContext1_3);
            RecoveredType44.setField2083(drawContext1_3);
            float floatValue4_6 = this.width * space();
            float floatValue5_2 = this.height * space();
            float floatValue6_2 = floatValue4_6 / 2.0F;
            float floatValue7_2 = floatValue5_2 / 2.0F;
            this.field13404 = Math.min(field13418, Math.max(field13419, Math.min(floatValue4_6, floatValue5_2) * field13420));
            if (flag2 && !this.pickerOpen()) {
                this.clampCursor(client3, floatValue4_6, floatValue5_2);
            }
            this.field13396.operation1171();
            this.field13397.operation1171();
            this.field13397.operation1173(this.pickerOpen() ? 1.0 : 0.0, this.pickerOpen() ? field13421 : field13422, RecoveredType189.field12301);
            this.field13405 = (float) client3.mouse.getScaledX(client3.getWindow()) * space();
            this.field13406 = (float) client3.mouse.getScaledY(client3.getWindow()) * space();
            int intValue8 = slots().size();
            while (this.field13395.size() < intValue8) {
                this.field13395.add(new RecoveredType53());
            }
            this.field13400 = flag2 && !this.field13411 && !this.pickerOpen() ? this.hoveredAt(this.field13405, this.field13406, floatValue6_2, floatValue7_2, intValue8) : -1;
            float floatValue9 = this.field13396.operation1174();
            if (!(floatValue9 <= field13423)) {
                float floatValue10_2 = this.field13404 * (field13424 + field13425 * floatValue9);
                float floatValue11 = floatValue10_2 / field13426;
                float floatValue12_2 = field13427 / intValue8;
                for (int index13 = 0; index13 < intValue8; index13++) {
                    RecoveredType53 value14_2 = this.field13395.get(index13);
                    value14_2.operation1171();
                    value14_2.operation1173(index13 != this.field13400 && index13 != this.field13401 && index13 != this.field13402 ? 0.0 : 1.0, field13428, RecoveredType189.field12301);
                    float floatValue15_2 = value14_2.operation1174();
                    float floatValue16_2 = field13429 - floatValue12_2 / 2.0F + floatValue12_2 * index13;
                    double doubleValue17_2 = Math.toRadians(floatValue16_2 + floatValue12_2 / 2.0F);
                    float floatValue19 = 1.0F + field13430 * floatValue15_2;
                    RecoveredType44.operation1129(floatValue6_2, floatValue7_2, floatValue19);
                    RecoveredType292.operation4897(RecoveredType292.NestedType603.MIDDLE, floatValue6_2, floatValue7_2, floatValue10_2, floatValue16_2, floatValue12_2, field13431 * floatValue11 / floatValue19, field13432 * floatValue11, index13 == this.field13401 ? RecoveredType293.operation4911(RecoveredType243.operation2433(), RecoveredType243.operation2431(1.0F), field13433) : RecoveredType243.operation2433(), field13434, floatValue9);
                    float floatValue20_2 = floatValue6_2 + (float) Math.cos(doubleValue17_2) * floatValue10_2 * field13435;
                    float floatValue21_2 = floatValue7_2 + (float) Math.sin(doubleValue17_2) * floatValue10_2 * field13436;
                    if (index13 != this.field13401) {
                        this.drawSlot(index13, floatValue20_2, floatValue21_2, floatValue11, floatValue9, floatValue15_2);
                    }
                    RecoveredType44.operation1134();
                }
                if (this.field13401 != -1) {
                    RecoveredType17 value22 = thrower().operation4570(this.field13401);
                    if (value22 != null) {
                        float floatValue24 = field13437 * floatValue11;
                        RecoveredType86.operation1554(this.potionStack(value22), this.field13405 - floatValue24 / 2.0F, this.field13406 - floatValue24 / 2.0F, floatValue24, RecoveredType63.noDecorations(floatValue9));
                    }
                }
                int intValue23 = this.field13401 != -1 ? this.field13401 : this.field13400;
                RecoveredType17 value25 = thrower().operation4570(intValue23);
                if (value25 != null) {
                    Text value26 = this.potionName(value25);
                    RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value26, floatValue6_2 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value26.getString(), field13438) / 2.0F, floatValue7_2 + floatValue10_2 + field13439, field13440, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue9));
                }
                float floatValue27 = this.field13397.operation1174();
                if (floatValue27 > field13441) {
                    this.drawPicker(floatValue6_2 + floatValue10_2 + field13442, floatValue7_2, floatValue5_2, floatValue9 * floatValue27);
                } else {
                    this.field13403 = -1;
                }
                RecoveredType94.operation3413();
            }
        }
    }

    public boolean closing() {
        return this.field13411;
    }

    private ArrayList<String> pickerRows(ArrayList<RecoveredType17> list1) {
        ArrayList list2 = new ArrayList();
        for (RecoveredType17 value4_2 : list1) {
            list2.add(value4_2.name());
        }
        if (this.field13402 != -1 && this.field13402 < slots().size() && !slots().get(this.field13402).isEmpty()) {
            list2.add(field13448);
        }
        return list2;
    }

    public boolean pickerOpen() {
        return this.field13402 != -1;
    }

    private static PotionThrower thrower() {
        return PotionThrower.getInstance();
    }

    private Text potionName(RecoveredType17 value1_3) {
        RecoveredType19 value2_2 = RecoveredType19.operation715(value1_3.name());
        return (Text) (value2_2 != null ? value2_2.getField734() : Text.literal(value1_3.name()));
    }

    @Override
    public boolean renderClosing(DrawContext drawContext1_4) {
        this.drawWheel(drawContext1_4, false);
        return this.field13396.operation1174() > field13415;
    }

    public boolean mouseClicked(Click value1_4, boolean flag2_2) {
        if (this.field13411) {
            return true;
        } else if (this.pickerOpen()) {
            if (value1_4.button() == 0 && this.field13403 != -1) {
                ArrayList list3 = thrower().operation4569();
                ArrayList list4 = this.pickerRows(list3);
                if (this.field13403 < list3.size()) {
                    slots().set(this.field13402, ((RecoveredType17) list3.get(this.field13403)).name());
                } else if (((String) list4.get(this.field13403)).equals(field13486)) {
                    slots().set(this.field13402, "");
                }
                thrower().operation4557();
            }
            this.closePicker();
            return true;
        } else {
            if (this.field13400 != -1) {
                if (value1_4.button() == 1) {
                    this.openPicker(this.field13400);
                    return true;
                }
                if (value1_4.button() == 0) {
                    if (thrower().operation4570(this.field13400) != null) {
                        this.field13401 = this.field13400;
                    } else {
                        this.openPicker(this.field13400);
                    }
                    return true;
                }
            }
            return super.mouseClicked(value1_4, flag2_2);
        }
    }

    private void drawSlot(int intValue1_3, float floatValue2_3, float floatValue3_3, float floatValue4_4, float floatValue5, float floatValue6) {
        RecoveredType17 value7 = thrower().operation4570(intValue1_3);
        if (value7 == null) {
            float floatValue11_2 = field13443 * floatValue4_4;
            RecoveredType267.operation4841(RecoveredType95.BOLD, field13444, floatValue2_3, floatValue3_3 - floatValue11_2 / 2.0F, floatValue11_2, RecoveredType293.operation4922(RecoveredType243.operation2429(field13445 + field13446 * floatValue6), floatValue5));
        } else {
            float floatValue8 = field13447 * floatValue4_4;
            float floatValue9_2 = Math.round((floatValue2_3 - floatValue8 / 2.0F) * 2.0F) / 2.0F;
            float floatValue10_3 = Math.round((floatValue3_3 - floatValue8 / 2.0F) * 2.0F) / 2.0F;
            RecoveredType86.operation1554(this.potionStack(value7), floatValue9_2, floatValue10_3, floatValue8, RecoveredType63.noDecorations(floatValue5));
        }
    }

    private int hoveredAt(float floatValue1_2, float floatValue2_4, float floatValue3_4, float floatValue4_5, int intValue5) {
        float floatValue6_3 = floatValue1_2 - floatValue3_4;
        float floatValue7_3 = floatValue2_4 - floatValue4_5;
        if (Math.hypot(floatValue6_3, floatValue7_3) > this.field13404 * field13480) {
            return -1;
        } else {
            double doubleValue8 = field13481 / intValue5;
            double doubleValue10 = Math.toDegrees(Math.atan2(floatValue7_3, floatValue6_3)) + field13482 + doubleValue8 / field13483;
            while (doubleValue10 < 0.0) {
                doubleValue10 += field13484;
            }
            doubleValue10 %= field13485;
            return Math.min(intValue5 - 1, (int) (doubleValue10 / doubleValue8));
        }
    }
}
