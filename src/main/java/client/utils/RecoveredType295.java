package client.utils;

public class RecoveredType295 {

    public final RecoveredType295.NestedType606 field16502 = new RecoveredType295.NestedType606();

    private long field16503;

    private double field16504;

    private RecoveredType173 field16505;

    private static final long field16506 = 200L;

    public void setField16504(double doubleValue1) {
        this.field16504 = doubleValue1;
    }

    public void setField16505(RecoveredType173 value1) {
        this.field16505 = value1;
    }

    public boolean operation4885() {
        return this.field16502.operation4891() >= this.field16503;
    }

    public void setField16503(long longValue1) {
        this.field16503 = longValue1;
    }

    public RecoveredType173 getField16505() {
        return this.field16505;
    }

    public RecoveredType295() {
        this.field16503 = field16506;
        this.field16504 = 1.0;
        this.field16505 = RecoveredType173.field4983;
    }

    public double operation4888() {
        double doubleValue1_2 = this.field16502.operation4891();
        double doubleValue3 = this.field16503 > 0L ? Math.min(doubleValue1_2 / this.field16503, 1.0) : 1.0;
        double doubleValue5 = 1.0 - (1.0 - doubleValue3) * (1.0 - doubleValue3);
        return this.field16505 == RecoveredType173.OUT ? this.field16504 * (1.0 - doubleValue5) : this.field16504 * doubleValue5;
    }

    public static class NestedType606 {

        private long field16507 = System.nanoTime();

        private static final long field16508 = 1000000L;

        public void operation4889() {
            this.field16507 = System.nanoTime();
        }

        public void setField16507(long longValue1_2) {
            this.field16507 = longValue1_2;
        }

        public long operation4891() {
            return (System.nanoTime() - this.field16507) / field16508;
        }
    }
}
