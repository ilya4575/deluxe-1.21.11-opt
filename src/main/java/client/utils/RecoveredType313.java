package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import lombok.Generated;
import net.minecraft.util.Formatting;

public class RecoveredType313 {

    private final ArrayList<RecoveredType143> field16996;

    private final String field16997;

    private static final String field16998 = " +";

    private static final String field16999 = " ";

    @Generated
    public ArrayList<RecoveredType143> getField16996() {
        return this.field16996;
    }

    public ArrayList<RecoveredType143> operation4982(String text1) {
        ArrayList list2 = new ArrayList();
        for (RecoveredType143 value4 : this.field16996) {
            if ((this.field16997 + value4.getTEXT_HELP()).startsWith(text1) || text1.startsWith(this.field16997 + value4.getTEXT_HELP() + " ")) {
                list2.add(value4);
            }
        }
        return list2;
    }

    public ArrayList<String> operation4983(String text1_2) {
        ArrayList list2_2 = new ArrayList();
        if (!text1_2.startsWith(this.field16997)) {
            return list2_2;
        } else {
            String[] text3 = text1_2.substring(this.field16997.length()).split(field16999, -1);
            if (text3.length == 1) {
                for (RecoveredType143 value9 : this.field16996) {
                    if (value9.getTEXT_HELP().startsWith(text3[0].toLowerCase())) {
                        list2_2.add(this.field16997 + value9.getTEXT_HELP());
                    }
                }
                return list2_2;
            } else {
                for (RecoveredType143 value5 : this.field16996) {
                    if (value5.getTEXT_HELP().equalsIgnoreCase(text3[0])) {
                        for (String text7 : value5.operation615(Arrays.copyOfRange(text3, 1, text3.length))) {
                            if (text7.toLowerCase().startsWith(text3[text3.length - 1].toLowerCase())) {
                                list2_2.add(text7);
                            }
                        }
                    }
                }
                return list2_2;
            }
        }
    }

    @Generated
    public RecoveredType313(ArrayList<RecoveredType143> list1, String text2) {
        this.field16996 = list1;
        this.field16997 = text2;
    }

    @Generated
    public String getField16997() {
        return this.field16997;
    }

    public boolean operation4985(String text1_3) {
        if (!text1_3.startsWith(this.field16997)) {
            return false;
        } else {
            String[] text2_2 = text1_3.substring(this.field16997.length()).trim().split(field16998);
            for (RecoveredType143 value4_2 : this.field16996) {
                if (value4_2.getTEXT_HELP().equalsIgnoreCase(text2_2[0])) {
                    value4_2.operation616(Arrays.copyOfRange(text2_2, 1, text2_2.length));
                    return true;
                }
            }
            ChatUtils.operation2021("Неизвестная команда, введи " + Formatting.GRAY + this.field16997 + "help");
            return true;
        }
    }

    public String operation4986(String text1_4) {
        return this.operation4983(text1_4).isEmpty() ? text1_4 : text1_4.substring(0, text1_4.length() - text1_4.substring(text1_4.lastIndexOf(32) + 1).length()) + this.operation4983(text1_4).get(0) + " ";
    }
}
