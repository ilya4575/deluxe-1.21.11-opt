package client.utils;

public enum RecoveredType297 {

    MAIN("main", 62, 8, 8, 30.0F), TOGGLE("toggle", 22, 5, 5, 25.0F);

    public final String field16664;

    public final int field16665;

    public final int field16666;

    public final int field16667;

    public final float field16668;

    private RecoveredType297(String text3, int intValue4, int intValue5, int intValue6, float floatValue7) {
        this.field16664 = "assets/deluxe/textures/gui/hud/" + text3 + ".png";
        this.field16665 = intValue4;
        this.field16666 = intValue5;
        this.field16667 = intValue6;
        this.field16668 = floatValue7;
    }

    public int operation4925(float floatValue1) {
        int intValue2 = this.field16665 - 1;
        int intValue3 = Math.round(floatValue1 * intValue2);
        return Math.max(0, Math.min(intValue2, intValue3));
    }

    public void operation4926(float floatValue1_2, float floatValue2, float floatValue3, float floatValue4, int intValue5_2, float floatValue6) {
        int intValue7 = this.operation4925(floatValue6);
        int intValue8 = intValue7 % this.field16666;
        int intValue9 = intValue7 / this.field16666;
        float floatValue10 = 1.0F / this.field16666;
        float floatValue11 = 1.0F / this.field16667;
        RecoveredType94.operation3303(this.field16664, floatValue1_2, floatValue2, floatValue3, floatValue4, 0.0F, intValue8 * floatValue10, intValue9 * floatValue11, intValue8 * floatValue10 + floatValue10, intValue9 * floatValue11 + floatValue11, intValue5_2);
    }
}
