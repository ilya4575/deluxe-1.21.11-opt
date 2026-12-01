package client.settings;

import java.util.ArrayList;
import java.util.List;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class ModeSetting extends Setting<ModeSetting> {

    private final List<String> field17491 = new ArrayList<>();

    private int field17492;

    public boolean field17493;

    public ModeSetting operation5065(int intValue1) {
        this.field17492 = this.operation5066(intValue1);
        return this;
    }

    private int operation5066(int intValue1_2) {
        return this.field17491.isEmpty() ? 0 : Math.max(0, Math.min(this.field17491.size() - 1, intValue1_2));
    }

    public boolean operation5067(String text1) {
        return this.operation5073().equalsIgnoreCase(text1);
    }

    public boolean is(String text) {
        return this.operation5067(text);
    }

    public ModeSetting operation5068(String text1_2) {
        for (int index2 = 0; index2 < this.field17491.size(); index2++) {
            if (this.field17491.get(index2).equalsIgnoreCase(text1_2)) {
                this.field17492 = index2;
                break;
            }
        }
        return this;
    }

    public void operation5069(String text1_3) {
        for (int index2_2 = 0; index2_2 < this.field17491.size(); index2_2++) {
            if (this.field17491.get(index2_2).equalsIgnoreCase(text1_3)) {
                this.operation5071(index2_2);
                return;
            }
        }
    }

    public List<String> getField17491() {
        return this.field17491;
    }

    public void operation5071(int intValue1_3) {
        int intValue2 = this.operation5066(intValue1_3);
        if (intValue2 != this.field17492) {
            this.field17492 = intValue2;
            this.operation3282();
        }
    }

    public ModeSetting operation5072(String... text1_4) {
        this.field17491.clear();
        for (String text5 : text1_4) {
            this.field17491.add(text5);
        }
        this.field17492 = this.operation5066(this.field17492);
        return this;
    }

    protected ModeSetting(String text1_5, String text2, String text3, String... text4) {
        super(text1_5, text2);
        for (String text8 : text4) {
            this.field17491.add(text8);
        }
        this.operation5068(text3);
    }

    public String operation5073() {
        return this.field17491.isEmpty() ? "" : this.field17491.get(this.field17492);
    }

    public boolean operation5074(String text1_6) {
        return this.operation5067(text1_6);
    }

    public String operation5075() {
        return this.operation5073();
    }

    public int getField17492() {
        return this.field17492;
    }

    public void operation5077() {
        if (!this.field17491.isEmpty()) {
            this.operation5071((this.field17492 + 1) % this.field17491.size());
        }
    }

    public ModeSetting(String text1_7, String text2_2) {
        super(text1_7, text2_2);
    }
}
