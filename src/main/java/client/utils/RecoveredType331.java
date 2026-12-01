package client.utils;

import client.modules.misc.Globals;
import client.modules.render.Interface;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class RecoveredType331 extends Screen {

    private static final RecoveredType34[] field17494 = new RecoveredType34[] { RecoveredType34.HAT, RecoveredType34.ACCESSORY, RecoveredType34.WINGS, RecoveredType34.SHIELD, RecoveredType34.SWORD, RecoveredType34.MACE, RecoveredType34.PET, RecoveredType34.BODYWEAR };

    private static final int field17495 = 7;

    private final RecoveredType53 field17496 = new RecoveredType53();

    private final RecoveredType53 field17497 = new RecoveredType53();

    private final RecoveredType53[] field17498 = new RecoveredType53[field17494.length];

    private final RecoveredType53[] field17499 = new RecoveredType53[7];

    private final int[] field17500 = new int[field17494.length];

    private int field17501 = 0;

    private int field17502 = -1;

    private boolean field17503;

    private float field17504;

    private float field17505;

    private float field17506;

    private static final String TEXT_DELUXE_COSMETICS = "cracked by t.me/readysrs";

    private static final double field17507 = 0.22;

    private static final double field17508 = 0.28;

    private static final double field17509 = -90.0;

    private static final double field17510 = 45.0;

    private static final double field17511 = 2.0;

    private static final double field17512 = 12.5;

    private static final float field17513 = 185.0F;

    private static final float field17514 = 0.94F;

    private static final float field17515 = 0.06F;

    private static final float field17516 = 960.0F;

    private static final float field17517 = 540.0F;

    private static final float field17518 = 0.01F;

    private static final float field17519 = 0.92F;

    private static final float field17520 = 0.08F;

    private static final float field17521 = 107.0F;

    private static final float field17522 = 144.0F;

    private static final double field17523 = 0.16;

    private static final float field17524 = -90.0F;

    private static final float field17525 = 45.0F;

    private static final float field17526 = 22.5F;

    private static final float field17527 = 45.0F;

    private static final float field17528 = 3.5F;

    private static final float field17529 = 5.0F;

    private static final float field17530 = 0.16F;

    private static final float field17531 = 0.8F;

    private static final float field17532 = 0.28F;

    private static final double field17533 = -90.0;

    private static final double field17534 = 45.0;

    private static final float field17535 = 16.0F;

    private static final float field17536 = 0.5F;

    private static final float field17537 = 0.5F;

    private static final float field17538 = 0.99F;

    private static final float field17539 = 8.0F;

    private static final float field17540 = 8.0F;

    private static final float field17541 = 1.8F;

    private static final float field17542 = 0.01F;

    private static final float field17543 = 60.0F;

    private static final float field17544 = 95.0F;

    private static final float field17545 = 82.0F;

    private static final float field17546 = 0.0625F;

    private static final float field17547 = 60.0F;

    private static final float field17548 = 162.0F;

    private static final double field17549 = 90.0;

    private static final double field17550 = 22.5;

    private static final double field17551 = 360.0;

    private static final double field17552 = 360.0;

    private static final double field17553 = 45.0;

    private static final double field17554 = 0.28;

    private static final float field17555 = 19.0F;

    private static final double field17556 = 0.14;

    private static final float field17557 = 1.6F;

    private static final float field17558 = 0.08F;

    private static final float field17559 = 0.28F;

    private static final float field17560 = 0.55F;

    private static final float field17561 = 0.45F;

    private static final float field17562 = 35.0F;

    private static final float field17563 = 0.14F;

    private static final float field17564 = 0.04F;

    private static final float field17565 = 7.0F;

    private static final float field17566 = 1.2F;

    private static final float field17567 = 0.62F;

    private static final float field17568 = 0.62F;

    private static final float field17569 = 0.62F;

    private static final float field17570 = 0.62F;

    private static final float field17571 = 1.2F;

    private static final float field17572 = 8.0F;

    private static final float field17573 = 0.6F;

    private static final float field17574 = 185.0F;

    private static final float field17575 = 23.0F;

    private static final float field17576 = 1.8F;

    private static final float field17577 = 185.0F;

    private static final double field17578 = 8.0;

    private static final double field17579 = 8.0;

    private static final float field17580 = 1.3F;

    private static final float field17581 = 0.4F;

    private static final float field17582 = 1.3F;

    private static final float field17583 = 0.4F;

    private static final String field17584 = "Ничего не надето";

    private static final String field17585 = " · только бета";

    private static final String field17586 = " · надето";

    private static final String field17587 = "Здесь пока пусто";

    private static final String field17588 = "Ничего не надето";

    private static final float field17589 = 220.0F;

    private static final float field17590 = 13.0F;

    private static final float field17591 = 17.0F;

    private static final float field17592 = 8.5F;

    private static final float field17593 = 0.62F;

    private static final String field17594 = "ЛКМ — надеть     ПКМ — снять     Колёсико — листать     Esc — закрыть";

    private static final float field17595 = 32.0F;

    private static final float field17596 = 7.5F;

    private static final float field17597 = 0.4F;

    private static final double field17598 = 0.16;

    private static float space() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    private List<RecoveredType271> options(RecoveredType34 value1) {
        ArrayList list2 = new ArrayList();
        list2.add(null);
        list2.addAll(RecoveredType283.operation2703(value1));
        return list2;
    }

    public boolean shouldPause() {
        return false;
    }

    public void render(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
        MinecraftClient client5 = MinecraftClient.getInstance();
        if (client5.player != null) {
            Interface.getInstance().operation3767();
            float floatValue6 = space();
            float floatValue7 = this.width * floatValue6;
            float floatValue8 = this.height * floatValue6;
            this.field17506 = Math.min(floatValue7 / field17516, floatValue8 / field17517);
            this.field17504 = floatValue7 / 2.0F;
            this.field17505 = floatValue8 / 2.0F;
            float floatValue9 = intValue2 * floatValue6;
            float floatValue10 = intValue3 * floatValue6;
            this.field17496.operation1171();
            this.field17497.operation1171();
            float floatValue11 = this.field17496.operation1174();
            if (this.field17503 && floatValue11 <= field17518) {
                client5.execute(() -> {
                    if (client5.currentScreen == this) {
                        client5.setScreen(null);
                    }
                });
            } else {
                this.updateHover(floatValue9, floatValue10);
                RecoveredType94.operation3352(drawContext1);
                RecoveredType44.setField2083(drawContext1);
                float floatValue12 = field17519 + field17520 * floatValue11;
                float floatValue13 = field17521 * this.field17506 * floatValue12;
                float floatValue14 = field17522 * this.field17506 * floatValue12;
                for (int index15 = 0; index15 < field17494.length; index15++) {
                    RecoveredType53 value16 = this.field17498[index15];
                    value16.operation1171();
                    value16.operation1173(index15 == this.field17501 ? 1.0 : 0.0, field17523, RecoveredType189.field12307);
                    float floatValue17 = value16.operation1174();
                    float floatValue18 = field17524 + index15 * field17525 - field17526;
                    RecoveredType292.operation4906(RecoveredType292.NestedType603.MIDDLE, this.field17504, this.field17505, floatValue13, floatValue14, floatValue18, field17527, field17528 * this.field17506, field17529 * this.field17506, RecoveredType293.operation4911(RecoveredType243.operation2433(), RecoveredType293.field16518, field17530 * floatValue17), field17531 * (1.0F - field17532 * floatValue17), floatValue11);
                    double doubleValue19 = Math.toRadians(field17533 + index15 * field17534);
                    float floatValue21 = this.field17504 + (float) Math.cos(doubleValue19) * (floatValue13 + floatValue14) / 2.0F;
                    float floatValue22 = this.field17505 + (float) Math.sin(doubleValue19) * (floatValue13 + floatValue14) / 2.0F;
                    float floatValue23 = field17535 * this.field17506;
                    RecoveredType94.operation3324(field17494[index15].getField1515(), floatValue21 - floatValue23 / 2.0F, floatValue22 - floatValue23 / 2.0F, floatValue23, floatValue23, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue11 * (field17536 + field17537 * floatValue17)));
                    if (RecoveredType32.operation953(field17494[index15]) != null && floatValue17 < field17538) {
                        RecoveredType94.operation3422(this.field17504 + (float) Math.cos(doubleValue19) * (floatValue14 + field17539 * this.field17506), this.field17505 + (float) Math.sin(doubleValue19) * (floatValue14 + field17540 * this.field17506), field17541 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16524, floatValue11 * (1.0F - floatValue17)));
                    }
                }
                this.drawOptions(floatValue11);
                this.drawCaption(floatValue7, floatValue8, floatValue11);
                RecoveredType94.operation3413();
                if (floatValue11 > field17542) {
                    int intValue24 = (int) (field17543 * this.field17506 / floatValue6);
                    int intValue25 = (int) (field17544 * this.field17506 / floatValue6);
                    int intValue26 = (int) (this.field17504 / floatValue6);
                    int intValue27 = (int) (this.field17505 / floatValue6);
                    InventoryScreen.drawEntity(drawContext1, intValue26 - intValue24, intValue27 - intValue25, intValue26 + intValue24, intValue27 + intValue25, (int) (field17545 * this.field17506 / floatValue6), field17546, intValue2, intValue3, client5.player);
                }
            }
        }
    }

    public void renderBackground(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
    }

    public RecoveredType331() {
        super(Text.literal(TEXT_DELUXE_COSMETICS));
        for (int index1 = 0; index1 < field17494.length; index1++) {
            this.field17498[index1] = new RecoveredType53();
        }
        for (int index2 = 0; index2 < 7; index2++) {
            this.field17499[index2] = new RecoveredType53();
        }
    }

    private int optionCount(int intValue1) {
        return Math.min(7, this.options(field17494[intValue1]).size() - this.field17500[intValue1]);
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        int intValue9 = this.options(field17494[this.field17501]).size();
        if (intValue9 <= 7) {
            return true;
        } else {
            this.field17500[this.field17501] = Math.max(0, Math.min(intValue9 - 7, this.field17500[this.field17501] - (int) Math.signum(doubleValue7)));
            return true;
        }
    }

    protected void init() {
        this.field17503 = false;
        this.field17496.operation1173(1.0, field17507, RecoveredType189.field12307);
        this.field17497.operation1166(0.0);
        this.field17497.operation1173(1.0, field17508, RecoveredType189.field12307);
    }

    public boolean mouseClicked(Click value1_2, boolean flag2) {
        if (this.field17503) {
            return true;
        } else {
            RecoveredType34 value3 = field17494[this.field17501];
            if (value1_2.button() == 1) {
                RecoveredType32.operation954(value3);
                return true;
            } else if (value1_2.button() == 0 && this.field17502 >= 0) {
                RecoveredType271 value4 = this.options(value3).get(this.field17500[this.field17501] + this.field17502);
                if (value4 == null) {
                    RecoveredType32.operation954(value3);
                } else {
                    RecoveredType32.operation952(value4);
                }
                return true;
            } else {
                return super.mouseClicked(value1_2, flag2);
            }
        }
    }

    public static float modelAlpha() {
        return MinecraftClient.getInstance().currentScreen instanceof RecoveredType331 value0 ? value0.field17496.operation1174() : 1.0F;
    }

    private void closeInternal() {
        if (!this.field17503) {
            this.field17503 = true;
            this.field17496.operation1173(0.0, field17598, RecoveredType189.field12307);
        }
    }

    private void updateHover(float floatValue1, float floatValue2) {
        this.field17502 = -1;
        if (!this.field17503) {
            float floatValue3_2 = floatValue1 - this.field17504;
            float floatValue4_3 = floatValue2 - this.field17505;
            float floatValue5 = (float) Math.hypot(floatValue3_2, floatValue4_3);
            if (floatValue5 > field17547 * this.field17506 && floatValue5 < field17548 * this.field17506) {
                double doubleValue6 = Math.toDegrees(Math.atan2(floatValue4_3, floatValue3_2)) + field17549 + field17550;
                while (doubleValue6 < 0.0) {
                    doubleValue6 += field17551;
                }
                int intValue8 = (int) (doubleValue6 % field17552 / field17553);
                if (intValue8 != this.field17501) {
                    this.field17501 = intValue8;
                    this.field17497.operation1166(0.0);
                    this.field17497.operation1173(1.0, field17554, RecoveredType189.field12307);
                }
            }
            int intValue9_2 = this.optionCount(this.field17501);
            for (int index7 = 0; index7 < intValue9_2; index7++) {
                float[] floatValue10_2 = this.optionCenter(index7, intValue9_2);
                if (Math.hypot(floatValue1 - floatValue10_2[0], floatValue2 - floatValue10_2[1]) < field17555 * this.field17506) {
                    this.field17502 = index7;
                }
            }
        }
    }

    public void close() {
        this.closeInternal();
    }

    public boolean keyPressed(KeyInput value1_3) {
        if (value1_3.key() != 256 && (!Globals.getInstance().field12874.operation1984() || value1_3.key() != Globals.getInstance().field12874.operation1985())) {
            return super.keyPressed(value1_3);
        } else {
            this.closeInternal();
            return true;
        }
    }

    private void drawOptions(float floatValue1_2) {
        List list2_2 = this.options(field17494[this.field17501]);
        int intValue3_3 = this.field17500[this.field17501];
        int intValue4 = this.optionCount(this.field17501);
        float floatValue5_2 = this.field17497.operation1174();
        RecoveredType271 value6 = RecoveredType32.operation953(field17494[this.field17501]);
        for (int index7_2 = 0; index7_2 < 7; index7_2++) {
            RecoveredType53 value8 = this.field17499[index7_2];
            value8.operation1171();
            value8.operation1173(index7_2 == this.field17502 ? 1.0 : 0.0, field17556, RecoveredType189.field12307);
            if (index7_2 < intValue4) {
                RecoveredType271 value9 = (RecoveredType271) list2_2.get(intValue3_3 + index7_2);
                float[] floatValue10_3 = this.optionCenter(index7_2, intValue4);
                float floatValue11_2 = Math.max(0.0F, Math.min(1.0F, floatValue5_2 * field17557 - index7_2 * field17558));
                float floatValue12_2 = value8.operation1174();
                boolean flag13 = value9 == null ? value6 == null : RecoveredType32.operation950(value9);
                boolean flag14 = value9 != null && !RecoveredType350.operation5118(value9);
                float floatValue15 = floatValue1_2 * floatValue11_2 * (flag14 ? field17559 : field17560 + field17561 * Math.max(floatValue12_2, flag13 ? 1.0F : 0.0F));
                float floatValue16 = field17562 * this.field17506 * (1.0F + field17563 * floatValue12_2 + (flag13 ? field17564 : 0.0F));
                if (value9 == null) {
                    float floatValue17_2 = field17565 * this.field17506;
                    RecoveredType94.operation3316(floatValue10_3[0], floatValue10_3[1], floatValue17_2, field17566 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue15));
                    RecoveredType94.operation3297(floatValue10_3[0] - floatValue17_2 * field17567, floatValue10_3[1] + floatValue17_2 * field17568, floatValue10_3[0] + floatValue17_2 * field17569, floatValue10_3[1] - floatValue17_2 * field17570, field17571 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue15));
                } else {
                    RecoveredType288.NestedType602 value21 = RecoveredType288.operation4851(value9);
                    if (value21 != null) {
                        RecoveredType94.operation3303(value21.atlasTexture(), floatValue10_3[0] - floatValue16 / 2.0F, floatValue10_3[1] - floatValue16 / 2.0F, floatValue16, floatValue16, 0.0F, value21.field16400(), value21.field16401(), value21.field16402(), value21.field16403(), RecoveredType293.operation4922(RecoveredType293.field16518, floatValue15));
                    } else {
                        RecoveredType94.operation3316(floatValue10_3[0], floatValue10_3[1], field17572 * this.field17506, 1.0F * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue15 * field17573));
                    }
                }
                if (flag13) {
                    float floatValue22_2 = field17574 * this.field17506 + field17575 * this.field17506;
                    RecoveredType94.operation3422(this.field17504 + (float) Math.cos(floatValue10_3[2]) * floatValue22_2, this.field17505 + (float) Math.sin(floatValue10_3[2]) * floatValue22_2, field17576 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16524, floatValue1_2 * floatValue11_2));
                }
            }
        }
        if (list2_2.size() > 7) {
            float floatValue18_2 = field17577 * this.field17506;
            double doubleValue19_2 = this.optionCenter(0, intValue4)[2] - Math.toRadians(field17578);
            double doubleValue20 = this.optionCenter(intValue4 - 1, intValue4)[2] + Math.toRadians(field17579);
            if (intValue3_3 > 0) {
                RecoveredType94.operation3422(this.field17504 + (float) Math.cos(doubleValue19_2) * floatValue18_2, this.field17505 + (float) Math.sin(doubleValue19_2) * floatValue18_2, field17580 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue1_2 * field17581));
            }
            if (intValue3_3 + intValue4 < list2_2.size()) {
                RecoveredType94.operation3422(this.field17504 + (float) Math.cos(doubleValue20) * floatValue18_2, this.field17505 + (float) Math.sin(doubleValue20) * floatValue18_2, field17582 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue1_2 * field17583));
            }
        }
    }

    private void drawCaption(float floatValue1_3, float floatValue2_2, float floatValue3) {
        RecoveredType34 value4_2 = field17494[this.field17501];
        List list5 = this.options(value4_2);
        RecoveredType271 value6_2 = RecoveredType32.operation953(value4_2);
        String text7;
        if (this.field17502 >= 0) {
            RecoveredType271 value8_2 = (RecoveredType271) list5.get(this.field17500[this.field17501] + this.field17502);
            if (value8_2 == null) {
                text7 = value6_2 == null ? field17584 : "Снять " + value6_2.name();
            } else {
                text7 = value8_2.name() + (!RecoveredType350.operation5118(value8_2) ? field17585 : (RecoveredType32.operation950(value8_2) ? field17586 : ""));
            }
        } else if (list5.size() <= 1) {
            text7 = field17587;
        } else {
            text7 = value6_2 == null ? field17588 : "Надето: " + value6_2.name();
        }
        float floatValue9_2 = this.field17505 + field17589 * this.field17506;
        RecoveredType267.operation4841(RecoveredType95.SEMI_BOLD, value4_2.getField1512(), this.field17504, floatValue9_2, field17590 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue3));
        RecoveredType267.operation4841(RecoveredType95.SEMI, text7, this.field17504, floatValue9_2 + field17591 * this.field17506, field17592 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue3 * field17593));
        RecoveredType267.operation4841(RecoveredType95.SEMI, field17594, this.field17504, floatValue9_2 + field17595 * this.field17506, field17596 * this.field17506, RecoveredType293.operation4922(RecoveredType293.field16518, floatValue3 * field17597));
    }

    private float[] optionCenter(int intValue1_2, int intValue2_3) {
        double doubleValue3_2 = Math.toRadians(field17509 + this.field17501 * field17510 + (intValue1_2 - (intValue2_3 - 1) / field17511) * field17512);
        float floatValue5_3 = field17513 * this.field17506 * (field17514 + field17515 * this.field17497.operation1174());
        return new float[] { this.field17504 + (float) Math.cos(doubleValue3_2) * floatValue5_3, this.field17505 + (float) Math.sin(doubleValue3_2) * floatValue5_3, (float) doubleValue3_2 };
    }
}
