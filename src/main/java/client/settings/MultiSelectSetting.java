package client.settings;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class MultiSelectSetting extends Setting<MultiSelectSetting> {

    private final List<String> field11919 = new ArrayList<>();

    private final Set<String> field11920 = new LinkedHashSet<>();

    private int field11921;

    private static final String field11922 = new String("");

    private final ConcurrentHashMap<String, String> field11923 = new ConcurrentHashMap<>();

    private int field11924 = -1;

    public boolean field11925;

    public Set<String> operation3983() {
        return new LinkedHashSet<>(this.field11920);
    }

    public List<String> operation3984() {
        return new ArrayList<>(this.field11920);
    }

    public List<String> getField11919() {
        return this.field11919;
    }

    protected MultiSelectSetting(String text1, String text2, String[] text3, String... text4) {
        super(text1, text2);
        for (String text8 : text3) {
            this.field11919.add(text8);
        }
        for (String text13 : text4) {
            String text9 = this.operation3996(text13);
            if (text9 != null) {
                this.field11920.add(text9);
            }
        }
    }

    public String operation3986() {
        return this.operation3992() + "/" + this.field11919.size();
    }

    public MultiSelectSetting(String text1_2, String text2_2) {
        super(text1_2, text2_2);
    }

    public MultiSelectSetting operation3987(String... text1_3) {
        this.field11919.clear();
        this.field11923.clear();
        for (String text5 : text1_3) {
            this.field11919.add(text5);
        }
        return this;
    }

    public void operation3988(int intValue1) {
        if (intValue1 >= 0 && intValue1 < this.field11919.size()) {
            this.operation3997(this.field11919.get(intValue1));
        }
    }

    private String operation3989(String text1_4) {
        for (String text3_2 : this.field11919) {
            if (text3_2.equalsIgnoreCase(text1_4)) {
                return text3_2;
            }
        }
        return null;
    }

    public MultiSelectSetting operation3990(int intValue1_2) {
        this.field11921 = Math.max(0, intValue1_2);
        return this;
    }

    public boolean operation3991(int intValue1_3) {
        return intValue1_3 >= 0 && intValue1_3 < this.field11919.size() && this.field11920.contains(this.field11919.get(intValue1_3));
    }

    public int operation3992() {
        return this.field11920.size();
    }

    public boolean operation3993(String text1_5) {
        return this.operation3994(text1_5);
    }

    public boolean operation3994(String text1_6) {
        String text2_3 = this.operation3996(text1_6);
        return text2_3 != null && this.field11920.contains(text2_3);
    }

    public MultiSelectSetting operation3995(String... text1_7) {
        this.field11920.clear();
        for (String text5_2 : text1_7) {
            String text6 = this.operation3996(text5_2);
            if (text6 != null) {
                this.field11920.add(text6);
            }
        }
        return this;
    }

    private String operation3996(String text1_8) {
        if (text1_8 == null) {
            return null;
        } else {
            if (this.field11924 != this.field11919.size()) {
                this.field11923.clear();
                this.field11924 = this.field11919.size();
            }
            String text2_4 = this.field11923.get(text1_8);
            if (text2_4 != null) {
                return text2_4 == field11922 ? null : text2_4;
            } else {
                String text3_3 = this.operation3989(text1_8);
                this.field11923.put(text1_8, text3_3 == null ? field11922 : text3_3);
                return text3_3;
            }
        }
    }

    public void operation3997(String text1_9) {
        String text2_5 = this.operation3996(text1_9);
        if (text2_5 != null) {
            if (this.field11920.contains(text2_5)) {
                if (this.operation3992() > this.field11921) {
                    this.field11920.remove(text2_5);
                    this.operation3282();
                }
            } else {
                this.field11920.add(text2_5);
                this.operation3282();
            }
        }
    }
}
