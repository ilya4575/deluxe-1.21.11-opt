package client.utils;

public final class RecoveredType175 implements MinecraftAccess {

    private float field11926;

    public float operation3998(float floatValue1) {
        float floatValue2 = RecoveredType66.operation3195();
        float floatValue3 = floatValue1 + this.field11926;
        float floatValue4 = Math.round(floatValue3 / floatValue2) * floatValue2;
        this.field11926 = floatValue3 - floatValue4;
        return floatValue4;
    }

    public void operation3999() {
        this.field11926 = 0.0F;
    }
}
