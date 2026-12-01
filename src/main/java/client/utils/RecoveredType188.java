package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import lombok.Generated;

public class RecoveredType188 {

    private String field5059;

    private String field5060;

    private ArrayList<String> field5061;

    @Generated
    public String getField5060() {
        return this.field5060;
    }

    public RecoveredType188(String text1, String text2, String... text3) {
        this.field5059 = text1;
        this.field5060 = text2;
        this.field5061 = new ArrayList<>(Arrays.asList(text3));
    }

    public String operation2012(String text1_2) {
        return this.field5060.formatted(text1_2);
    }

    @Generated
    public String getField5059() {
        return this.field5059;
    }

    @Generated
    public ArrayList<String> getField5061() {
        return this.field5061;
    }
}
