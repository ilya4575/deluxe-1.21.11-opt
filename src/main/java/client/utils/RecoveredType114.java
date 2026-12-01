package client.utils;

import java.util.ArrayList;
import lombok.Generated;

public class RecoveredType114 implements RecoveredType143 {

    private final ArrayList<RecoveredType143> field4070;

    private static final String TEXT_HELP = "help";

    private static final String field4071 = "Показывает список всех команд";

    private static final String field4072 = "&fКоманды клиента:";

    @Override
    public String getField4071() {
        return field4071;
    }

    @Override
    public void operation616(String[] text1) {
        for (RecoveredType143 value3 : this.field4070) {
            if (text1.length > 0 && value3.getTEXT_HELP().equalsIgnoreCase(text1[0])) {
                ChatUtils.operation2033("&f." + value3.getTEXT_HELP() + ":", "&f" + value3.getField4071());
                return;
            }
        }
        String[] text4 = new String[this.field4070.size()];
        for (int index5 = 0; index5 < this.field4070.size(); index5++) {
            text4[index5] = "&7." + this.field4070.get(index5).getTEXT_HELP() + " &8— &f" + this.field4070.get(index5).getField4071();
        }
        ChatUtils.operation2033(field4072, text4);
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_HELP;
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        ArrayList list2 = new ArrayList();
        if (text1_2.length <= 1) {
            for (RecoveredType143 value4 : this.field4070) {
                list2.add(value4.getTEXT_HELP());
            }
        }
        return list2;
    }

    @Generated
    public RecoveredType114(ArrayList<RecoveredType143> list1) {
        this.field4070 = list1;
    }
}
