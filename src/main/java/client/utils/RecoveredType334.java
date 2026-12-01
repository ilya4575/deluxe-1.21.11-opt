package client.utils;

public final class RecoveredType334 {

    static final String field17609 = "ε";

    private static RecoveredType334 field17610;

    private RecoveredType220 field17611;

    private boolean field17612;

    private long field17613;

    private RecoveredType22 field17614;

    private static final long field17615 = 300L;

    private static final float field17616 = 24.0F;

    private static final float field17617 = 24.0F;

    private static final float field17618 = 1000.0F;

    private static final float field17619 = 3.0F;

    private static final int field17620 = -16777216;

    private static final float field17621 = 255.0F;

    private static final float field17622 = 0.005F;

    private static final float field17623 = 0.6F;

    private static final float field17624 = 0.6F;

    private static final float field17625 = 12.0F;

    private static final float field17626 = 512.0F;

    private static final float field17627 = 300.0F;

    private static final float field17628 = 7.0F;

    private static final String field17629 = "9";

    private static final float field17630 = 13.0F;

    private static final float field17631 = 12.0F;

    private static final float field17632 = 6.6F;

    private static final String TEXT_AUTOBUY = "AutoBuy";

    private static final float field17633 = 21.0F;

    private static final float field17634 = 9.0F;

    private static final float field17635 = 6.0F;

    private static final float field17636 = 21.0F;

    private static final String TEXT_AUTOBUY_2 = "AutoBuy";

    private static final float field17637 = 6.0F;

    private static final float field17638 = 5.0F;

    private static final float field17639 = 9.5F;

    private static final float field17640 = 5.0F;

    private static final String field17641 = "ab:close";

    private static final float field17642 = 19.0F;

    private static final float field17643 = 6.0F;

    private static final float field17644 = 12.0F;

    private static final float field17645 = 12.0F;

    private static final float field17646 = 0.005F;

    private static final float field17647 = 13.0F;

    private static final float field17648 = 12.0F;

    private static final float field17649 = 6.0F;

    private static final String field17650 = "ε";

    private static final float field17651 = 13.0F;

    private static final float field17652 = 12.0F;

    private static final float field17653 = 6.6F;

    private static final float field17654 = 19.0F;

    private static final float field17655 = 6.0F;

    private static final float field17656 = 12.0F;

    private static final float field17657 = 12.0F;

    private static final float field17658 = 8.0F;

    private static final float field17659 = 23.5F;

    private static final float field17660 = 16.0F;

    private static final float field17661 = 0.5F;

    private static final float field17662 = 30.0F;

    private static final float field17663 = 8.0F;

    private static final float field17664 = 8.0F;

    private static final float field17665 = 300.0F;

    private static final float field17666 = 17.0F;

    private static final float field17667 = 8.0F;

    private static final float field17668 = 21.0F;

    private static final float field17669 = 300.0F;

    private static final float field17670 = 14.0F;

    private static final float field17671 = 21.0F;

    private static final String field17672 = "ЛКМ";

    private static final String field17673 = "добавить или убрать";

    private static final float field17674 = 8.0F;

    private static final float field17675 = 9.0F;

    private static final String field17676 = "ПКМ";

    private static final String field17677 = "свои цены предмета";

    private static final float field17678 = 100.0F;

    private static final float field17679 = 9.0F;

    private static final float field17680 = 316.0F;

    private static final float field17681 = 324.0F;

    private static final float field17682 = 0.06F;

    private static final float field17683 = 0.3F;

    private static final float field17684 = 80.0F;

    private static final float field17685 = 0.12F;

    private static final float field17686 = 0.3F;

    private static final float field17687 = 86.0F;

    private static final float field17688 = 52.0F;

    private static final float field17689 = 0.18F;

    private static final float field17690 = 0.3F;

    private static final float field17691 = 144.0F;

    private static final float field17692 = 144.0F;

    private static final float field17693 = 4.5F;

    private static final float field17694 = 6.0F;

    private static final float field17695 = 9.0F;

    private static final float field17696 = 3.0F;

    private static final float field17697 = 2.25F;

    private static final float field17698 = 4.5F;

    private static final float field17699 = 4.5F;

    private static final float field17700 = 10.0F;

    private static final float field17701 = 5.0F;

    public void operation5081() {
        this.field17612 = false;
        this.operation5083();
    }

    private RecoveredType334() {
        this.field17611 = new RecoveredType220(field17615).operation4386(0.0);
    }

    public static RecoveredType334 getInstance() {
        if (field17610 == null) {
            field17610 = new RecoveredType334();
        }
        return field17610;
    }

    void operation5083() {
        if (RecoveredType351.getInstance().field9506 != null) {
            if (this.field17614 != null && RecoveredType351.getInstance().field9495.get(RecoveredType351.getInstance().field9506) != null && (this.field17614.field1165 == RecoveredType351.getInstance().field9495.get(RecoveredType351.getInstance().field9506).field9587 || this.field17614.field1165 == RecoveredType351.getInstance().field9495.get(RecoveredType351.getInstance().field9506).field9588)) {
                this.field17614.field1165 = null;
            }
            RecoveredType351.getInstance().field9506 = null;
            RecoveredType351.getInstance().field9507 = System.currentTimeMillis();
        }
    }

    public boolean operation5084() {
        if (RecoveredType351.getInstance().field9506 != null) {
            this.operation5083();
            return true;
        } else if (!this.field17612) {
            return false;
        } else {
            this.field17612 = false;
            return true;
        }
    }

    public void operation5085() {
        if (!this.field17612) {
            RecoveredType237.operation4602();
            this.field17612 = true;
            this.field17613 = System.currentTimeMillis();
            RecoveredType351.getInstance().field9508 = this.field17613;
            this.operation5083();
        }
    }

    private void operation5086(RecoveredType22 value1, String text2, String text3, float floatValue4, float floatValue5) {
        RecoveredType94.operation3371(floatValue4, floatValue5, RecoveredType267.operation4834(RecoveredType95.SEMI, text2, field17693 * value1.field1149) + field17694 * value1.field1149, field17695 * value1.field1149, 2.0F * value1.field1149, RecoveredType24.field1291);
        RecoveredType267.operation4839(RecoveredType95.SEMI, text2, floatValue4 + field17696 * value1.field1149, floatValue5 + field17697 * value1.field1149, field17698 * value1.field1149, RecoveredType293.field16524);
        RecoveredType267.operation4839(RecoveredType95.SEMI, text3, floatValue4 + RecoveredType267.operation4834(RecoveredType95.SEMI, text2, field17699 * value1.field1149) + field17700 * value1.field1149, floatValue5 + 2.0F * value1.field1149, field17701 * value1.field1149, RecoveredType293.field16520);
    }

    static float operation5087() {
        return (RecoveredType94.operation3396(field17620) >>> 24 & 0xFF) / field17621;
    }

    private void operation5088(RecoveredType22 value1_2, float floatValue2, float floatValue3, boolean flag4, float floatValue5_2, float floatValue6) {
        float floatValue7 = field17626 * value1_2.field1149;
        float floatValue8 = field17627 * value1_2.field1149;
        float floatValue9 = (floatValue2 - floatValue7) / 2.0F;
        float floatValue10 = (floatValue3 - floatValue8) / 2.0F + floatValue6;
        long timestamp11 = System.currentTimeMillis();
        RecoveredType243.operation2437(floatValue9, floatValue10, floatValue7, floatValue8, operation5087(), field17628 * value1_2.field1149, RecoveredType292.NestedType603.LOW);
        if (flag4) {
            value1_2.operation838(floatValue9, floatValue10, floatValue7, floatValue8, null, () -> {
            });
        }
        value1_2.operation822(field17629, floatValue9 + field17630 * value1_2.field1149, floatValue10 + field17631 * value1_2.field1149, field17632 * value1_2.field1149, RecoveredType293.field16524);
        RecoveredType267.operation4839(RecoveredType95.SEMI, TEXT_AUTOBUY, floatValue9 + field17633 * value1_2.field1149, floatValue10 + field17634 * value1_2.field1149, field17635 * value1_2.field1149, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, "в списке " + RecoveredType351.getInstance().field9495.size(), floatValue9 + field17636 * value1_2.field1149 + RecoveredType267.operation4834(RecoveredType95.SEMI, TEXT_AUTOBUY_2, field17637 * value1_2.field1149) + field17638 * value1_2.field1149, floatValue10 + field17639 * value1_2.field1149, field17640 * value1_2.field1149, RecoveredType293.field16520);
        float floatValue13 = value1_2.operation860(field17641, flag4 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue9 + floatValue7 - field17642 * value1_2.field1149, floatValue10 + field17643 * value1_2.field1149, field17644 * value1_2.field1149, field17645 * value1_2.field1149));
        if (floatValue13 > field17646) {
            RecoveredType94.operation3422(floatValue9 + floatValue7 - field17647 * value1_2.field1149, floatValue10 + field17648 * value1_2.field1149, field17649 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16522, floatValue13));
        }
        value1_2.operation822(field17650, floatValue9 + floatValue7 - field17651 * value1_2.field1149, floatValue10 + field17652 * value1_2.field1149, field17653 * value1_2.field1149, RecoveredType293.operation4911(RecoveredType293.field16521, RecoveredType293.field16518, floatValue13));
        if (flag4) {
            value1_2.operation838(floatValue9 + floatValue7 - field17654 * value1_2.field1149, floatValue10 + field17655 * value1_2.field1149, field17656 * value1_2.field1149, field17657 * value1_2.field1149, null, () -> this.operation5081());
        }
        RecoveredType94.operation3371(floatValue9 + field17658 * value1_2.field1149, floatValue10 + field17659 * value1_2.field1149, floatValue7 - field17660 * value1_2.field1149, field17661 * value1_2.field1149, 0.0F, RecoveredType293.field16534);
        float floatValue14 = floatValue10 + field17662 * value1_2.field1149;
        float floatValue15 = floatValue10 + floatValue8 - field17663 * value1_2.field1149;
        RecoveredType55.operation1195(value1_2, RecoveredType351.getInstance(), floatValue9 + field17664 * value1_2.field1149, floatValue14, field17665 * value1_2.field1149, field17666 * value1_2.field1149, flag4);
        RecoveredType55.operation1192(value1_2, RecoveredType351.getInstance(), this, floatValue9 + field17667 * value1_2.field1149, floatValue14 + field17668 * value1_2.field1149, field17669 * value1_2.field1149, floatValue15 - field17670 * value1_2.field1149 - floatValue14 - field17671 * value1_2.field1149, flag4, floatValue5_2, timestamp11);
        this.operation5086(value1_2, field17672, field17673, floatValue9 + field17674 * value1_2.field1149, floatValue15 - field17675 * value1_2.field1149);
        this.operation5086(value1_2, field17676, field17677, floatValue9 + field17678 * value1_2.field1149, floatValue15 - field17679 * value1_2.field1149);
        float floatValue16 = floatValue9 + field17680 * value1_2.field1149;
        float floatValue17 = floatValue7 - field17681 * value1_2.field1149;
        RecoveredType94.operation3339(operation5094(timestamp11 - this.field17613, field17682, field17683));
        RecoveredType55.operation1202(value1_2, RecoveredType351.getInstance(), this, floatValue16, floatValue14, floatValue17, field17684 * value1_2.field1149, flag4, timestamp11);
        RecoveredType94.operation3415();
        RecoveredType94.operation3339(operation5094(timestamp11 - this.field17613, field17685, field17686));
        RecoveredType55.operation1193(value1_2, RecoveredType351.getInstance(), floatValue16, floatValue14 + field17687 * value1_2.field1149, floatValue17, field17688 * value1_2.field1149, flag4, timestamp11);
        RecoveredType94.operation3415();
        RecoveredType94.operation3339(operation5094(timestamp11 - this.field17613, field17689, field17690));
        RecoveredType55.operation1188(value1_2, RecoveredType351.getInstance(), floatValue16, floatValue14 + field17691 * value1_2.field1149, floatValue17, floatValue15 - floatValue14 - field17692 * value1_2.field1149, floatValue5_2, timestamp11, this.field17613);
        RecoveredType94.operation3415();
    }

    public boolean operation5089(float floatValue1, float floatValue2_2, double doubleValue3, float floatValue5_3) {
        if (RecoveredType351.getInstance().field9502 != null && RecoveredType293.operation4920(floatValue1, floatValue2_2, RecoveredType351.getInstance().field9502[0], RecoveredType351.getInstance().field9502[1], RecoveredType351.getInstance().field9502[2], RecoveredType351.getInstance().field9502[3])) {
            float floatValue6_2 = (float) doubleValue3 * field17616;
            RecoveredType351.getInstance().field9500.field709 = RecoveredType22.operation855(RecoveredType351.getInstance().field9500.field709 - floatValue6_2 * floatValue5_3, 0.0F, RecoveredType351.getInstance().field9500.field711);
        } else if (RecoveredType351.getInstance().field9503 != null && RecoveredType293.operation4920(floatValue1, floatValue2_2, RecoveredType351.getInstance().field9503[0], RecoveredType351.getInstance().field9503[1], RecoveredType351.getInstance().field9503[2], RecoveredType351.getInstance().field9503[3])) {
            float floatValue10002 = (float) doubleValue3 * field17617;
            RecoveredType351.getInstance().field9501.field709 = RecoveredType22.operation855(RecoveredType351.getInstance().field9501.field709 - floatValue10002 * floatValue5_3, 0.0F, RecoveredType351.getInstance().field9501.field711);
        }
        return true;
    }

    public boolean isField17612() {
        return this.field17612;
    }

    public float operation5091() {
        this.field17611.operation4384(this.field17612 ? 1.0 : 0.0);
        return (float) this.field17611.operation4387();
    }

    static float operation5094(long longValue0, float floatValue2_3, float floatValue3_2) {
        float floatValue4_3 = ((float) longValue0 / field17618 - floatValue2_3) / floatValue3_2;
        if (floatValue4_3 <= 0.0F) {
            return 0.0F;
        } else {
            return floatValue4_3 >= 1.0F ? 1.0F : floatValue4_3 * floatValue4_3 * (field17619 - 2.0F * floatValue4_3);
        }
    }

    void operation5096(String text1) {
        if (this.field17614 != null) {
            this.field17614.field1165 = null;
        }
        if (!RecoveredType351.getInstance().operation3182(text1)) {
            RecoveredType351.getInstance().operation3177(text1);
        }
        if (!text1.equals(RecoveredType351.getInstance().field9506)) {
            RecoveredType351.getInstance().field9506 = text1;
            RecoveredType351.getInstance().field9507 = System.currentTimeMillis();
        }
    }

    public void operation5097(RecoveredType22 value1_3, float floatValue2_4, float floatValue3_3, float floatValue4_2, float floatValue5_4) {
        if (!(floatValue4_2 < field17622)) {
            this.field17614 = value1_3;
            value1_3.field1161 = value1_3.field1160.size();
            RecoveredType351.getInstance().operation3181(System.currentTimeMillis());
            RecoveredType94.operation3371(0.0F, 0.0F, floatValue2_4, floatValue3_3, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1283, floatValue4_2));
            if (this.field17612 && floatValue4_2 > field17623) {
                value1_3.operation838(0.0F, 0.0F, floatValue2_4, floatValue3_3, null, () -> this.operation5081());
            }
            RecoveredType94.operation3339(floatValue4_2);
            this.operation5088(value1_3, floatValue2_4, floatValue3_3, this.field17612 && floatValue4_2 > field17624, floatValue5_4, (1.0F - floatValue4_2) * field17625 * value1_3.field1149);
            RecoveredType94.operation3415();
        }
    }
}
