package client.utils;

import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.util.Util;

public class RecoveredType9 implements RecoveredType143 {

    private static final String TEXT_CFG = "cfg";

    private static final String field427 = "Управление конфигами (.cfg create/save/load/delete/list/dir)";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CREATE = "create";

    private static final String TEXT_SAVE = "save";

    private static final String TEXT_LOAD = "load";

    private static final String TEXT_DELETE = "delete";

    private static final String TEXT_DIR = "dir";

    private static final String TEXT_LOAD_2 = "load";

    private static final String TEXT_DELETE_2 = "delete";

    private static final String TEXT_SAVE_2 = "save";

    private static final String TEXT_LIST_2 = "list";

    private static final String field428 = "Конфигов пока нет.";

    private static final String field429 = ", ";

    private static final String TEXT_DIR_2 = "dir";

    private static final String field430 = "Папка конфигов открыта.";

    private static final String field431 = "Использование: &7.cfg create/save/load/delete <имя>";

    private static final String TEXT_CREATE_2 = "create";

    private static final String TEXT_SAVE_3 = "save";

    private static final String TEXT_LOAD_3 = "load";

    private static final String TEXT_DELETE_3 = "delete";

    private static final String field432 = " ";

    private static final String field433 = " ";

    private static final String field434 = "Не удалось сохранить конфиг.";

    private static final String field435 = " ";

    private static final String field436 = " ";

    private static final String field437 = " ";

    private static final String field438 = " ";

    private static final String field439 = " ";

    private static final String field440 = " ";

    private static final String field441 = "Использование: &7.cfg create/save/load/delete <имя>";

    @Override
    public String getTEXT_HELP() {
        return TEXT_CFG;
    }

    @Override
    public String getField4071() {
        return field427;
    }

    @Override
    public ArrayList<String> operation615(String[] text1) {
        if (text1.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_LIST, TEXT_CREATE, TEXT_SAVE, TEXT_LOAD, TEXT_DELETE, TEXT_DIR));
        } else {
            return text1.length != 2 || !text1[0].equalsIgnoreCase(TEXT_LOAD_2) && !text1[0].equalsIgnoreCase(TEXT_DELETE_2) && !text1[0].equalsIgnoreCase(TEXT_SAVE_2) ? new ArrayList<>() : ConfigManager.operation921();
        }
    }

    @Override
    public void operation616(String[] text1_2) {
        if (text1_2.length != 0 && !text1_2[0].equalsIgnoreCase(TEXT_LIST_2)) {
            if (text1_2[0].equalsIgnoreCase(TEXT_DIR_2)) {
                try {
                    Files.createDirectories(ConfigManager.operation920());
                } catch (Exception exception4) {
                }
                Util.getOperatingSystem().open(ConfigManager.operation920());
                ChatUtils.operation2021(field430);
            } else if (text1_2.length < 2) {
                ChatUtils.operation2021(field431);
            } else {
                String text2 = text1_2[0].toLowerCase();
                switch(text2) {
                    case TEXT_CREATE_2:
                    case TEXT_SAVE_3:
                        ChatUtils.operation2021(ConfigManager.operation917(String.join(field432, Arrays.copyOfRange(text1_2, 1, text1_2.length))) ? "Конфиг &7" + String.join(field433, Arrays.copyOfRange(text1_2, 1, text1_2.length)) + "&r сохранён." : field434);
                        break;
                    case TEXT_LOAD_3:
                        ChatUtils.operation2021(ConfigManager.operation937(String.join(field435, Arrays.copyOfRange(text1_2, 1, text1_2.length))) ? "Конфиг &7" + String.join(field436, Arrays.copyOfRange(text1_2, 1, text1_2.length)) + "&r загружен." : "Конфиг &7" + String.join(field437, Arrays.copyOfRange(text1_2, 1, text1_2.length)) + "&r не найден.");
                        break;
                    case TEXT_DELETE_3:
                        ChatUtils.operation2021(ConfigManager.operation924(String.join(field438, Arrays.copyOfRange(text1_2, 1, text1_2.length))) ? "Конфиг &7" + String.join(field439, Arrays.copyOfRange(text1_2, 1, text1_2.length)) + "&r удалён." : "Конфиг &7" + String.join(field440, Arrays.copyOfRange(text1_2, 1, text1_2.length)) + "&r не найден.");
                        break;
                    default:
                        ChatUtils.operation2021(field441);
                }
            }
        } else {
            ChatUtils.operation2021(ConfigManager.operation921().isEmpty() ? field428 : "Конфиги: &7" + String.join(field429, ConfigManager.operation921()));
        }
    }
}
