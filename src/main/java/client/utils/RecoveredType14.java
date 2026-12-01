package client.utils;

public final class RecoveredType14 {

    public float field709;

    public float field710;

    public float field711;

    private static final float field712 = 22.0F;

    private static final float field713 = 0.1F;

    private static final float field714 = 1.0E-4F;

    public void operation688(float floatValue1) {
        float floatValue3 = this.field709;
        float floatValue4 = this.field711;
        this.field709 = Math.max(0.0F, Math.min(floatValue3, floatValue4));
        this.field710 = this.field710 + (this.field709 - this.field710) * (1.0F - (float) Math.exp(-floatValue1 * field712));
        if (Math.abs(this.field709 - this.field710) < field713) {
            this.field710 = this.field709;
        }
    }

    public float operation689() {
        float floatValue1_2 = RecoveredType70.operation3203() / RecoveredType70.operation3202();
        return floatValue1_2 > field714 ? Math.round(this.field710 * floatValue1_2) / floatValue1_2 : this.field710;
    }
}
