package client.utils;

public final class RecoveredType220 {

    private final RecoveredType295 field13578 = new RecoveredType295();

    private double field13579;

    private double field13580;

    private static final double field13581 = 1.0E-6;

    public void operation4384(double doubleValue1) {
        if (!(Math.abs(doubleValue1 - this.field13580) < field13581)) {
            this.field13579 = this.operation4387();
            this.field13580 = doubleValue1;
            this.field13578.field16502.operation4889();
        }
    }

    public double getField13580() {
        return this.field13580;
    }

    public RecoveredType220 operation4386(double doubleValue1_2) {
        this.field13579 = doubleValue1_2;
        this.field13580 = doubleValue1_2;
        this.field13578.field16502.operation4889();
        return this;
    }

    public double operation4387() {
        return this.field13579 + (this.field13580 - this.field13579) * this.field13578.operation4888();
    }

    public RecoveredType220(long longValue1) {
        this.field13578.setField16503(longValue1);
        this.field13578.setField16504(1.0);
        this.field13578.setField16505(RecoveredType173.field4983);
    }
}
