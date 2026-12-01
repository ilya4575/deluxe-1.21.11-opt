package client.utils;

public class RecoveredType53 {

    private long field2409;

    private boolean field2410;

    private double field2411;

    private double field2412;

    private double field2413;

    private double field2414;

    private double field2415;

    private RecoveredType201 field2416 = RecoveredType189.field12299;

    private static final double field2417 = 1000.0;

    private static final double field2418 = 1.0E-6;

    public RecoveredType53 operation1165(double doubleValue1, double doubleValue3) {
        return this.operation1173(doubleValue1, doubleValue3, RecoveredType189.field12299);
    }

    public void operation1166(double doubleValue1_2) {
        this.field2410 = false;
        this.field2409 = 0L;
        this.field2414 = doubleValue1_2;
        this.field2413 = doubleValue1_2;
    }

    public double operation1167() {
        return this.field2410 && !(this.field2411 <= 0.0) ? (System.currentTimeMillis() - this.field2409) / this.field2411 : 1.0;
    }

    private boolean operation1168(double doubleValue1_3) {
        return this.field2410 ? this.operation1170(doubleValue1_3, this.field2413) : this.operation1170(doubleValue1_3, this.field2414);
    }

    public float operation1169() {
        return (float) this.field2415;
    }

    private boolean operation1170(double doubleValue1_4, double doubleValue3_2) {
        return Math.abs(doubleValue1_4 - doubleValue3_2) <= field2418;
    }

    public boolean operation1171() {
        this.field2415 = this.field2414;
        if (!this.field2410) {
            return false;
        } else {
            boolean flag1 = this.operation1172();
            if (flag1) {
                this.field2414 = this.operation1176(this.field2412, this.field2413, this.field2416.operation4309(this.operation1167()));
            } else {
                this.field2409 = 0L;
                this.field2410 = false;
                this.field2414 = this.field2413;
            }
            return flag1;
        }
    }

    public boolean operation1172() {
        return !this.operation1175();
    }

    public RecoveredType53 operation1173(double doubleValue1_5, double doubleValue3_3, RecoveredType201 value5) {
        if (this.operation1168(doubleValue1_5)) {
            return this;
        } else {
            this.field2416 = value5;
            this.field2411 = doubleValue3_3 * field2417;
            this.field2409 = System.currentTimeMillis();
            this.field2412 = this.field2414;
            this.field2413 = doubleValue1_5;
            this.field2410 = true;
            return this;
        }
    }

    public float operation1174() {
        return (float) this.field2414;
    }

    public boolean operation1175() {
        return !this.field2410 || this.operation1167() >= 1.0;
    }

    public double operation1176(double doubleValue1_6, double doubleValue3_4, double doubleValue5) {
        return doubleValue1_6 + (doubleValue3_4 - doubleValue1_6) * doubleValue5;
    }
}
