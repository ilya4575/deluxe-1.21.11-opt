package client.utils;

import client.managers.ModuleManager;
import client.modules.Module;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class RecoveredType28 implements RecoveredType143 {

    private static final String TEXT_BIND = "bind";

    private static final String field1418 = "Бинды модулей (.bind list / add <модуль> <клавиша> / remove <модуль> [клавиша] / remove all)";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_ADD = "add";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_ADD_2 = "add";

    private static final String TEXT_ALL = "all";

    private static final String TEXT_ADD_3 = "add";

    private static final String TEXT_KEY = "KEY";

    private static final String TEXT_LIST_2 = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String field1419 = "Использование: &7.bind remove <модуль> [клавиша]&r или &7.bind remove all";

    private static final String TEXT_ALL_2 = "all";

    private static final String TEXT_ADD_4 = "add";

    private static final String field1420 = "Использование: &7.bind add <модуль> <клавиша>&r, например &7.bind add AttackAura R";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_DELETE = "delete";

    private static final String field1421 = "Биндов пока нет. Пример: &7.bind add AttackAura R";

    private static final String field1422 = " &aвкл";

    private static final String field1423 = "Бинд модуля работает только на клавиатуре, кнопки мыши не подходят.";

    private static final String field1424 = "Биндов нет.";

    private void operation903() {
        ArrayList<Module> list1 = new ArrayList();
        for (Module module3 : ModuleManager.getModules()) {
            if (module3.hasKeybind()) {
                list1.add(module3);
            }
        }
        if (list1.isEmpty()) {
            ChatUtils.operation2021(field1421);
        } else {
            list1.sort(Comparator.comparing(value0 -> value0.name.toLowerCase()));
            ArrayList list5 = new ArrayList();
            for (Module module4 : (Iterable<Module>) (Iterable<?>) (list1)) {
                list5.add("&7" + module4.name + " &8[" + module4.getKeybindName() + "]" + (module4.isEnabled() ? field1422 : ""));
            }
            ChatUtils.operation2033("&fБинды модулей (" + list1.size() + "):", (String[]) list5.toArray(new String[0]));
        }
    }

    @Override
    public ArrayList<String> operation615(String[] text1) {
        ArrayList list2 = new ArrayList();
        boolean flag3 = text1.length >= 1 && this.operation905(text1[0]);
        if (text1.length <= 1) {
            list2.addAll(Arrays.asList(TEXT_LIST, TEXT_ADD, TEXT_REMOVE));
            for (Module module5 : ModuleManager.getModules()) {
                list2.add(module5.name);
            }
        } else if (text1.length == 2 && (text1[0].equalsIgnoreCase(TEXT_ADD_2) || flag3)) {
            if (flag3) {
                list2.add(TEXT_ALL);
            }
            for (Module module9 : ModuleManager.getModules()) {
                if (!flag3 || module9.hasKeybind()) {
                    list2.add(module9.name);
                }
            }
        } else if (text1.length == 3 && flag3 && ModuleManager.findByName(text1[1]) != null && ModuleManager.findByName(text1[1]).hasKeybind()) {
            list2.add(ModuleManager.findByName(text1[1]).getKeybindName());
        } else if (text1.length == 2 && ModuleManager.findByName(text1[0]) != null || text1.length == 3 && text1[0].equalsIgnoreCase(TEXT_ADD_3)) {
            for (int index6 = 32; index6 <= 348; index6++) {
                String text8 = Keybind.operation4001(index6).operation4008();
                if (!text8.startsWith(TEXT_KEY) && !list2.contains(text8)) {
                    list2.add(text8);
                }
            }
        }
        return list2;
    }

    private void operation904() {
        int intValue1 = 0;
        for (Module module3_2 : ModuleManager.getModules()) {
            if (module3_2.hasKeybind()) {
                module3_2.withKeyCode(-1);
                intValue1++;
            }
        }
        if (intValue1 > 0) {
            ConfigManager.operation918();
        }
        ChatUtils.operation2021(intValue1 == 0 ? field1424 : "Убрано биндов: &7" + intValue1);
    }

    @Override
    public String getField4071() {
        return field1418;
    }

    private boolean operation905(String text1_2) {
        return text1_2.equalsIgnoreCase(TEXT_REMOVE_2) || text1_2.equalsIgnoreCase(TEXT_DEL) || text1_2.equalsIgnoreCase(TEXT_DELETE);
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_BIND;
    }

    @Override
    public void operation616(String[] text1_3) {
        if (text1_3.length == 0 || text1_3[0].equalsIgnoreCase(TEXT_LIST_2)) {
            this.operation903();
        } else if (text1_3[0].equalsIgnoreCase(TEXT_CLEAR)) {
            this.operation904();
        } else if (this.operation905(text1_3[0])) {
            if (text1_3.length < 2) {
                ChatUtils.operation2021(field1419);
            } else if (text1_3[1].equalsIgnoreCase(TEXT_ALL_2)) {
                this.operation904();
            } else {
                this.operation908(text1_3[1], text1_3.length > 2 ? text1_3[2] : null);
            }
        } else if (text1_3[0].equalsIgnoreCase(TEXT_ADD_4)) {
            if (text1_3.length < 3) {
                ChatUtils.operation2021(field1420);
            } else {
                this.operation906(text1_3[1], text1_3[2]);
            }
        } else {
            Module module2 = ModuleManager.findByName(text1_3[0]);
            if (module2 == null) {
                ChatUtils.operation2021("Модуль &7" + text1_3[0] + "&r не найден. Список биндов: &7.bind list");
            } else if (text1_3.length == 1) {
                ChatUtils.operation2021(module2.hasKeybind() ? "Модуль &7" + module2.name + "&r на &7" + module2.getKeybindName() : "У модуля &7" + module2.name + "&r нет бинда.");
            } else {
                this.operation906(text1_3[0], text1_3[1]);
            }
        }
    }

    private void operation906(String text1_4, String text2) {
        Module module3_3 = ModuleManager.findByName(text1_4);
        if (module3_3 == null) {
            ChatUtils.operation2021("Модуль &7" + text1_4 + "&r не найден.");
        } else {
            Keybind value4 = RecoveredType149.getInstance().operation3843(text2);
            if (!value4.operation4007()) {
                ChatUtils.operation2021("Клавиша &7" + text2 + "&r не найдена. Пиши так: &7R&r, &7F5&r, &7NUM1&r, &7SPACE");
            } else if (value4.getField11928() != Keybind.NestedType537.KEYBOARD) {
                ChatUtils.operation2021(field1423);
            } else if (value4.getField11929() != 256 && value4.getField11929() != 261 && value4.getField11929() != 344) {
                module3_3.withKeyCode(value4.getField11929());
                ConfigManager.operation918();
                ChatUtils.operation2021("Модуль &7" + module3_3.name + "&r теперь на &7" + module3_3.getKeybindName());
            } else {
                ChatUtils.operation2021("Клавиша &7" + value4.operation4008() + "&r зарезервирована (снятие бинда и открытие меню).");
            }
        }
    }

    private void operation908(String text1_5, String text2_2) {
        Module module3_4 = ModuleManager.findByName(text1_5);
        if (module3_4 == null) {
            ChatUtils.operation2021("Модуль &7" + text1_5 + "&r не найден.");
        } else if (!module3_4.hasKeybind()) {
            ChatUtils.operation2021("У модуля &7" + module3_4.name + "&r и так нет бинда.");
        } else if (text2_2 != null && !module3_4.getKeybindName().equalsIgnoreCase(text2_2)) {
            ChatUtils.operation2021("Модуль &7" + module3_4.name + "&r стоит на &7" + module3_4.getKeybindName() + "&r, а не на &7" + text2_2);
        } else {
            module3_4.withKeyCode(-1);
            ConfigManager.operation918();
            ChatUtils.operation2021("Бинд модуля &7" + module3_4.name + "&r убран.");
        }
    }
}
