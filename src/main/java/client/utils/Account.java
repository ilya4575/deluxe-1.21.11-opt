package client.utils;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class Account {

    private static final DateTimeFormatter field12933 = DateTimeFormatter.ofPattern(Account.field12952, Locale.ENGLISH);

    private static final DateTimeFormatter field12934 = DateTimeFormatter.ofPattern(Account.field12953);

    private String field12935;

    private UUID field12936;

    private Account.NestedType557 field12937;

    private String field12938;

    private String field12939;

    private long field12940;

    private long field12941;

    private boolean field12942;

    private ArrayList<String[]> field12943 = new ArrayList<>();

    private static final String field12944 = "—";

    private static final String TEXT_PLAYER = "Player";

    private static final long field12945 = 60000L;

    private static final long field12946 = 1440L;

    private static final long field12947 = 60L;

    private static final long field12948 = 24L;

    private static final long field12949 = 60L;

    private static final String field12950 = "d ";

    private static final String field12951 = "h ";

    private static final String field12952 = "MMMM d, yyyy";

    private static final String field12953 = "HH:mm:ss";

    public String getField12935() {
        return this.field12935;
    }

    public Account(String text1, UUID value2, Account.NestedType557 value3, String text4, String text5, long longValue6, long longValue8, boolean flag10) {
        this.field12935 = text1;
        this.field12936 = value2;
        this.field12937 = value3;
        this.field12938 = text4;
        this.field12939 = text5;
        this.field12940 = longValue6;
        this.field12941 = longValue8;
        this.field12942 = flag10;
    }

    public static Account operation4282(String text0) {
        return new Account(text0, operation4295(text0), Account.NestedType557.CRACKED, field12944, TEXT_PLAYER, System.currentTimeMillis(), 0L, false);
    }

    public String operation4283() {
        return field12933.format(Instant.ofEpochMilli(this.field12940).atZone(ZoneId.systemDefault()));
    }

    public Account.NestedType557 getField12937() {
        return this.field12937;
    }

    public void setField12936(UUID value1) {
        this.field12936 = value1;
    }

    public void setField12938(String text1_2) {
        this.field12938 = text1_2;
    }

    public void operation4287(String text1_3) {
        if (text1_3 != null && !text1_3.isBlank()) {
            this.field12943.add(0, new String[] { text1_3.trim(), field12934.format(Instant.now().atZone(ZoneId.systemDefault())) });
            while (this.field12943.size() > 50) {
                this.field12943.remove(this.field12943.size() - 1);
            }
        }
    }

    public void setField12939(String text1_4) {
        this.field12939 = text1_4;
    }

    public UUID getField12936() {
        return this.field12936;
    }

    public boolean isField12942() {
        return this.field12942;
    }

    public void operation4291(long longValue1) {
        this.field12941 = this.field12941 + Math.max(0L, longValue1);
    }

    public long getField12941() {
        return this.field12941;
    }

    public long getField12940() {
        return this.field12940;
    }

    public static String operation4294(long longValue0) {
        long longValue2 = longValue0 / field12945;
        long longValue4 = longValue2 / field12946;
        long longValue6_2 = longValue2 / field12947 % field12948;
        long longValue8_2 = longValue2 % field12949;
        StringBuilder text10 = new StringBuilder();
        if (longValue4 > 0L) {
            text10.append(longValue4).append(field12950);
        }
        if (longValue4 > 0L || longValue6_2 > 0L) {
            text10.append(longValue6_2).append(field12951);
        }
        text10.append(longValue8_2).append('m');
        return text10.toString();
    }

    public static UUID operation4295(String text0_2) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + text0_2).getBytes(StandardCharsets.UTF_8));
    }

    public String getField12939() {
        return this.field12939;
    }

    public void setField12942(boolean flag1) {
        this.field12942 = flag1;
    }

    public void setField12935(String text1_5) {
        this.field12935 = text1_5;
    }

    public ArrayList<String[]> getField12943() {
        return this.field12943;
    }

    public String getField12938() {
        return this.field12938;
    }

    public static enum NestedType557 {

        CRACKED, MICROSOFT
    }
}
