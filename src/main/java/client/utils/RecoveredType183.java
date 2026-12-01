package client.utils;

import java.util.ArrayList;
import java.util.Arrays;

public class RecoveredType183 implements RecoveredType143 {

    private static final String TEXT_MACRO = "macro";

    private static final String field5048 = "Макросы (.macro add <название> <клавиша> <текст> / del <название> / list / clear)";

    private static final String TEXT_ADD = "add";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_ADD_2 = "add";

    private static final String TEXT_KEY = "KEY";

    private static final String TEXT_DEL_2 = "del";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_DELETE = "delete";

    private static final String TEXT_LIST_2 = "list";

    private static final String field5049 = "Макросов пока нет. Пример: &7.macro add дом H /home";

    private static final String field5050 = "&fМакросы:";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field5051 = "Макросов нет.";

    private static final String TEXT_DEL_3 = "del";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String TEXT_DELETE_2 = "delete";

    private static final String field5052 = "Использование: &7.macro del <название>";

    private static final String TEXT_ADD_3 = "add";

    private static final String field5053 = "Использование: &7.macro add <название> <клавиша> <текст>&r, &7.macro del <название>&r, &7.macro list&r, &7.macro clear";

    private static final String field5054 = "Использование: &7.macro add <название> <клавиша> <текст>&r, например &7.macro add дом H /home";

    private static final String field5055 = " ";

    private static final String field5056 = " ";

    @Override
    public String getField4071() {
        return field5048;
    }

    @Override
    public void operation616(String[] text1) {
        if (text1.length != 0 && !text1[0].equalsIgnoreCase(TEXT_LIST_2)) {
            if (text1[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
                ChatUtils.operation2021(RecoveredType149.getInstance().operation3840().isEmpty() ? field5051 : "Удалено макросов: &7" + RecoveredType149.getInstance().operation3840().size());
                RecoveredType149.getInstance().operation3842();
            } else if (!text1[0].equalsIgnoreCase(TEXT_DEL_3) && !text1[0].equalsIgnoreCase(TEXT_REMOVE_2) && !text1[0].equalsIgnoreCase(TEXT_DELETE_2)) {
                if (!text1[0].equalsIgnoreCase(TEXT_ADD_3)) {
                    ChatUtils.operation2021(field5053);
                } else if (text1.length < 4) {
                    ChatUtils.operation2021(field5054);
                } else if (!RecoveredType149.getInstance().operation3843(text1[2]).operation4007()) {
                    ChatUtils.operation2021("Клавиша &7" + text1[2] + "&r не найдена. Пиши так: &7H&r, &7F5&r, &7NUM1&r, &7SPACE&r, &7M4");
                } else {
                    RecoveredType149.getInstance().operation3839(text1[1], RecoveredType149.getInstance().operation3843(text1[2]), String.join(field5055, Arrays.copyOfRange(text1, 3, text1.length)));
                    ChatUtils.operation2021("Макрос &7" + text1[1] + "&r на &7" + RecoveredType149.getInstance().operation3843(text1[2]).operation4008() + "&r пишет &7" + String.join(field5056, Arrays.copyOfRange(text1, 3, text1.length)));
                }
            } else if (text1.length < 2) {
                ChatUtils.operation2021(field5052);
            } else {
                ChatUtils.operation2021(RecoveredType149.getInstance().operation3845(text1[1]) ? "Макрос &7" + text1[1] + "&r удалён." : "Макрос &7" + text1[1] + "&r не найден.");
            }
        } else if (RecoveredType149.getInstance().operation3840().isEmpty()) {
            ChatUtils.operation2021(field5049);
        } else {
            ArrayList list2 = new ArrayList();
            for (RecoveredType149.NestedType510 value4 : RecoveredType149.getInstance().operation3840()) {
                list2.add("&7" + value4.name() + " &8[" + value4.key().operation4008() + "] &8— &f" + value4.chatLine());
            }
            ChatUtils.operation2033(field5050, (String[]) list2.toArray(new String[0]));
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_MACRO;
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        if (text1_2.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_ADD, TEXT_DEL, TEXT_LIST, TEXT_CLEAR));
        } else if (text1_2.length == 3 && text1_2[0].equalsIgnoreCase(TEXT_ADD_2)) {
            ArrayList list5 = new ArrayList();
            for (int index6 = 32; index6 <= 348; index6++) {
                if (!Keybind.operation4001(index6).operation4008().startsWith(TEXT_KEY) && !list5.contains(Keybind.operation4001(index6).operation4008())) {
                    list5.add(Keybind.operation4001(index6).operation4008());
                }
            }
            for (int index7 = 1; index7 <= 5; index7++) {
                list5.add("M" + index7);
            }
            return list5;
        } else {
            ArrayList list2_2 = new ArrayList();
            if (text1_2.length == 2 && (text1_2[0].equalsIgnoreCase(TEXT_DEL_2) || text1_2[0].equalsIgnoreCase(TEXT_REMOVE) || text1_2[0].equalsIgnoreCase(TEXT_DELETE))) {
                for (RecoveredType149.NestedType510 value4_2 : RecoveredType149.getInstance().operation3840()) {
                    list2_2.add(value4_2.name());
                }
            }
            return list2_2;
        }
    }
}
