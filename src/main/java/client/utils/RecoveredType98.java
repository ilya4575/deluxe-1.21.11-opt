package client.utils;

import lombok.Generated;

public class RecoveredType98 {

    private long field10489;

    private static final long field10490 = 3600000L;

    private static final long field10491 = 3600000L;

    private static final long field10492 = 60000L;

    private static final long field10493 = 60000L;

    private static final long field10494 = 1000L;

    private static final String field10495 = "ч, ";

    private static final String field10496 = "м, ";

    private static final String field10497 = "с";

    public boolean operation3610(long longValue1) {
        return System.currentTimeMillis() - this.field10489 > longValue1;
    }

    public void operation3611(long longValue1_2) {
        this.field10489 = System.currentTimeMillis() + longValue1_2;
    }

    public long operation3612() {
        return System.currentTimeMillis() - this.field10489;
    }

    @Generated
    public long getField10489() {
        return this.field10489;
    }

    public RecoveredType98() {
        this.operation3616();
    }

    public boolean operation3614(double doubleValue1) {
        return System.currentTimeMillis() - doubleValue1 >= this.field10489;
    }

    public String operation3615() {
        long longValue1_3 = this.operation3612();
        long longValue3 = longValue1_3 / field10490;
        long longValue5 = longValue1_3 % field10491 / field10492;
        long longValue7 = longValue1_3 % field10493 / field10494;
        StringBuilder text9 = new StringBuilder();
        if (longValue3 > 0L) {
            text9.append(longValue3).append(field10495);
        }
        if (longValue5 > 0L || longValue3 > 0L) {
            text9.append(longValue5).append(field10496);
        }
        text9.append(longValue7).append(field10497);
        return text9.toString();
    }

    public void operation3616() {
        this.field10489 = System.currentTimeMillis();
    }
}
