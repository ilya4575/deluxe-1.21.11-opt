package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public class RecoveredType146 implements RecoveredType143 {

    private static final String TEXT_FRIEND = "friend";

    private static final String field11279 = "Друзья (.friend add/remove/list/clear <ник>)";

    private static final String TEXT_ADD = "add";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String TEXT_DELETE = "delete";

    private static final String TEXT_ADD_2 = "add";

    private static final String TEXT_LIST_2 = "list";

    private static final String field11280 = "Друзей пока нет.";

    private static final String field11281 = ", ";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field11282 = "Список друзей очищен.";

    private static final String field11283 = "Использование: &7.friend add/remove/list/clear <ник>";

    private static final String TEXT_ADD_3 = "add";

    private static final String TEXT_REMOVE_3 = "remove";

    private static final String TEXT_DELETE_2 = "delete";

    private static final String field11284 = " ";

    private static final String field11285 = " ";

    private static final String field11286 = " ";

    private static final String field11287 = " ";

    private static final String field11288 = " ";

    private static final String field11289 = " ";

    private static final String field11290 = "Использование: &7.friend add/remove/list/clear <ник>";

    @Override
    public ArrayList<String> operation615(String[] text1) {
        if (text1.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_ADD, TEXT_REMOVE, TEXT_LIST, TEXT_CLEAR));
        } else if (text1.length != 2) {
            return new ArrayList<>();
        } else if (!text1[0].equalsIgnoreCase(TEXT_REMOVE_2) && !text1[0].equalsIgnoreCase(TEXT_DELETE)) {
            ArrayList list2 = new ArrayList();
            if (text1[0].equalsIgnoreCase(TEXT_ADD_2) && MinecraftClient.getInstance().getNetworkHandler() != null) {
                for (PlayerListEntry list4 : MinecraftClient.getInstance().getNetworkHandler().getPlayerList()) {
                    if (!RecoveredType191.operation2041(list4.getProfile().name())) {
                        list2.add(list4.getProfile().name());
                    }
                }
            }
            return list2;
        } else {
            return RecoveredType191.operation2037();
        }
    }

    @Override
    public String getField4071() {
        return field11279;
    }

    @Override
    public void operation616(String[] text1_2) {
        if (text1_2.length != 0 && !text1_2[0].equalsIgnoreCase(TEXT_LIST_2)) {
            if (text1_2[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
                RecoveredType191.operation2039();
                ChatUtils.operation2021(field11282);
            } else if (text1_2.length < 2) {
                ChatUtils.operation2021(field11283);
            } else {
                String text2 = text1_2[0].toLowerCase();
                switch(text2) {
                    case TEXT_ADD_3:
                        ChatUtils.operation2021(RecoveredType191.operation2040(operation3813(String.join(field11284, Arrays.copyOfRange(text1_2, 1, text1_2.length)))) ? "&7" + operation3813(String.join(field11285, Arrays.copyOfRange(text1_2, 1, text1_2.length))) + "&r добавлен в друзья." : "&7" + operation3813(String.join(field11286, Arrays.copyOfRange(text1_2, 1, text1_2.length))) + "&r уже в друзьях.");
                        break;
                    case TEXT_REMOVE_3:
                    case TEXT_DELETE_2:
                        ChatUtils.operation2021(RecoveredType191.operation2036(operation3813(String.join(field11287, Arrays.copyOfRange(text1_2, 1, text1_2.length)))) ? "&7" + operation3813(String.join(field11288, Arrays.copyOfRange(text1_2, 1, text1_2.length))) + "&r удалён из друзей." : "&7" + operation3813(String.join(field11289, Arrays.copyOfRange(text1_2, 1, text1_2.length))) + "&r не в друзьях.");
                        break;
                    default:
                        ChatUtils.operation2021(field11290);
                }
            }
        } else {
            ChatUtils.operation2021(RecoveredType191.operation2037().isEmpty() ? field11280 : "Друзья: &7" + String.join(field11281, RecoveredType191.operation2037()));
        }
    }

    private static String operation3813(String text0) {
        if (MinecraftClient.getInstance().getNetworkHandler() == null) {
            return text0;
        } else {
            for (PlayerListEntry list2_2 : MinecraftClient.getInstance().getNetworkHandler().getPlayerList()) {
                if (list2_2.getProfile().name().equalsIgnoreCase(text0)) {
                    return list2_2.getProfile().name();
                }
            }
            return text0;
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_FRIEND;
    }
}
