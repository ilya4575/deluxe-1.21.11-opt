package client.utils;

import java.util.ArrayList;
import java.util.Arrays;

public class RecoveredType124 implements MinecraftAccess, RecoveredType143 {

    private static final String TEXT_WAY = "way";

    private static final String field4347 = "Метки (.way add [название] <x y z> / del <название> / clear)";

    private static final String TEXT_ADD = "add";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_DEL_2 = "del";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_ADD_2 = "add";

    private static final String field4348 = "Использование: &7.way add [название] <x y z>&r, &7.way del <название>&r, &7.way clear";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field4349 = "Меток нет.";

    private static final String TEXT_DEL_3 = "del";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String field4350 = "Использование: &7.way del <название>";

    private static final String TEXT_ADD_3 = "add";

    private static final String field4351 = "Использование: &7.way add [название] <x y z>&r, &7.way del <название>&r, &7.way clear";

    private static final String field4352 = "Метка";

    private static final String field4353 = "Использование: &7.way add [название] <x y z>";

    private static final String field4354 = "Метка";

    private static final String field4355 = "Метка";

    private static final String field4356 = "Координаты должны быть целыми числами.";

    @Override
    public void operation616(String[] text1) {
        if (text1.length == 0) {
            ChatUtils.operation2021(field4348);
        } else if (text1[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
            ChatUtils.operation2021(RecoveredType239.getInstance().operation4662() == 0 ? field4349 : "Удалено меток: &7" + RecoveredType239.getInstance().operation4662());
            RecoveredType239.getInstance().operation4669();
        } else if (!text1[0].equalsIgnoreCase(TEXT_DEL_3) && !text1[0].equalsIgnoreCase(TEXT_REMOVE_2)) {
            if (!text1[0].equalsIgnoreCase(TEXT_ADD_3)) {
                ChatUtils.operation2021(field4351);
            } else if (text1.length == 1 && DELUXE_CLIENT.player != null) {
                RecoveredType239.getInstance().operation4664(field4352, DELUXE_CLIENT.player.getBlockX(), DELUXE_CLIENT.player.getBlockY(), DELUXE_CLIENT.player.getBlockZ());
                ChatUtils.operation2021("Метка &7Метка&r поставлена на &7" + DELUXE_CLIENT.player.getBlockX() + " " + DELUXE_CLIENT.player.getBlockY() + " " + DELUXE_CLIENT.player.getBlockZ());
            } else if (text1.length != 4 && text1.length != 5) {
                ChatUtils.operation2021(field4353);
            } else {
                try {
                    RecoveredType239.getInstance().operation4664(text1.length == 5 ? text1[1] : field4354, Integer.parseInt(text1[text1.length - 3]), Integer.parseInt(text1[text1.length - 2]), Integer.parseInt(text1[text1.length - 1]));
                    ChatUtils.operation2021("Метка &7" + (text1.length == 5 ? text1[1] : field4355) + "&r поставлена на &7" + text1[text1.length - 3] + " " + text1[text1.length - 2] + " " + text1[text1.length - 1]);
                } catch (NumberFormatException exception3) {
                    ChatUtils.operation2021(field4356);
                }
            }
        } else if (text1.length < 2) {
            ChatUtils.operation2021(field4350);
        } else {
            ChatUtils.operation2021(RecoveredType239.getInstance().operation4668(text1[1]) ? "Метка &7" + text1[1] + "&r удалена." : "Метка &7" + text1[1] + "&r не найдена.");
        }
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        if (text1_2.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_ADD, TEXT_DEL, TEXT_CLEAR));
        } else if (text1_2.length != 2 || !text1_2[0].equalsIgnoreCase(TEXT_DEL_2) && !text1_2[0].equalsIgnoreCase(TEXT_REMOVE)) {
            return text1_2.length == 2 && text1_2[0].equalsIgnoreCase(TEXT_ADD_2) && DELUXE_CLIENT.player != null ? new ArrayList<>(Arrays.asList(DELUXE_CLIENT.player.getBlockX() + " " + DELUXE_CLIENT.player.getBlockY() + " " + DELUXE_CLIENT.player.getBlockZ())) : new ArrayList<>();
        } else {
            return RecoveredType239.getInstance().operation4667();
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_WAY;
    }

    @Override
    public String getField4071() {
        return field4347;
    }
}
