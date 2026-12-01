package client.utils;

import client.modules.misc.AutoWarden;
import java.util.ArrayList;
import java.util.Arrays;

public class RecoveredType285 implements RecoveredType143 {

    private static final String TEXT_AUTOWARDEN = "autowarden";

    private static final String field7594 = "Анархии для AutoWarden (.autowarden 302 / del 302 / list / clear)";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_DEL_2 = "del";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_LIST_2 = "list";

    private static final String field7595 = "Список анархий пуст, лут только на основной. Пример: &7.autowarden 302";

    private static final String field7596 = "[\\[\\]]";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field7597 = "Список анархий очищен, бот останется на основной.";

    private static final String TEXT_DEL_3 = "del";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String field7598 = "\\d+";

    private static final String field7599 = "Использование: &7.autowarden del <номер анархии>";

    private static final String field7600 = "\\d+";

    private static final String field7601 = "Использование: &7.autowarden <номер>&r, &7.autowarden del <номер>&r, &7.autowarden list&r, &7.autowarden clear";

    @Override
    public String getField4071() {
        return field7594;
    }

    @Override
    public void operation616(String[] text1) {
        if (text1.length != 0 && !text1[0].equalsIgnoreCase(TEXT_LIST_2)) {
            if (text1[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
                AutoWarden.getInstance().field3300.clear();
                ChatUtils.operation2021(field7597);
            } else if (!text1[0].equalsIgnoreCase(TEXT_DEL_3) && !text1[0].equalsIgnoreCase(TEXT_REMOVE_2)) {
                if (!text1[0].matches(field7600)) {
                    ChatUtils.operation2021(field7601);
                } else if (AutoWarden.getInstance().field3300.contains(Integer.valueOf(text1[0]))) {
                    ChatUtils.operation2021("Анархия &7" + text1[0] + "&r уже в списке.");
                } else {
                    AutoWarden.getInstance().field3300.add(Integer.valueOf(text1[0]));
                    ChatUtils.operation2021("Анархия &7" + text1[0] + "&r добавлена, бот уйдёт туда после двух кругов на основной.");
                }
            } else if (text1.length >= 2 && text1[1].matches(field7598)) {
                ChatUtils.operation2021(AutoWarden.getInstance().field3300.remove(Integer.valueOf(text1[1])) ? "Анархия &7" + text1[1] + "&r убрана из списка." : "Анархии &7" + text1[1] + "&r в списке нет.");
            } else {
                ChatUtils.operation2021(field7599);
            }
        } else {
            ChatUtils.operation2021(AutoWarden.getInstance().field3300.isEmpty() ? field7595 : "Анархии для лута по очереди: &7" + AutoWarden.getInstance().field3300.toString().replaceAll(field7596, ""));
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_AUTOWARDEN;
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        if (text1_2.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_DEL, TEXT_LIST, TEXT_CLEAR));
        } else if (text1_2.length == 2 && (text1_2[0].equalsIgnoreCase(TEXT_DEL_2) || text1_2[0].equalsIgnoreCase(TEXT_REMOVE))) {
            ArrayList list2 = new ArrayList();
            for (Integer value4 : AutoWarden.getInstance().field3300) {
                list2.add(String.valueOf(value4));
            }
            return list2;
        } else {
            return new ArrayList<>();
        }
    }
}
