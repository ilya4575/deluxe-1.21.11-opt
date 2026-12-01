package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;

public class RecoveredType257 implements RecoveredType143 {

    private static final String TEXT_STAFF = "staff";

    private static final String field16105 = "Свои стаффы (.staff name <ник> / prefix <префикс> / del <ник или префикс> / list / clear)";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_PREFIX = "prefix";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_DEL_2 = "del";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_DELETE = "delete";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_PREFIX_2 = "prefix";

    private static final String TEXT_LIST_2 = "list";

    private static final String field16106 = "Своих стаффов пока нет. Пример: &7.staff name Spa1k1&r, &7.staff prefix ГМ";

    private static final String field16107 = "&fСвои стаффы:";

    private static final String field16108 = "нет";

    private static final String field16109 = ", ";

    private static final String field16110 = "нет";

    private static final String field16111 = ", ";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field16112 = "Список своих стаффов очищен.";

    private static final String field16113 = "Использование: &7.staff name <ник>&r, &7.staff prefix <префикс>&r, &7.staff del <ник или префикс>&r, &7.staff list&r, &7.staff clear";

    private static final String TEXT_NAME_3 = "name";

    private static final String TEXT_NICK = "nick";

    private static final String TEXT_PREFIX_3 = "prefix";

    private static final String TEXT_TAG = "tag";

    private static final String TEXT_DEL_3 = "del";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String TEXT_DELETE_2 = "delete";

    private static final String field16114 = " ";

    private static final String field16115 = " ";

    private static final String field16116 = " ";

    private static final String field16117 = " ";

    private static final String field16118 = " ";

    private static final String field16119 = " ";

    private static final String field16120 = " ";

    private static final String field16121 = " ";

    private static final String field16122 = " ";

    private static final String field16123 = "Использование: &7.staff name <ник>&r, &7.staff prefix <префикс>&r, &7.staff del <ник или префикс>&r, &7.staff list&r, &7.staff clear";

    @Override
    public String getField4071() {
        return field16105;
    }

    @Override
    public void operation616(String[] text1) {
        if (text1.length != 0 && !text1[0].equalsIgnoreCase(TEXT_LIST_2)) {
            if (text1[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
                RecoveredType225.operation2202();
                ChatUtils.operation2021(field16112);
            } else if (text1.length < 2) {
                ChatUtils.operation2021(field16113);
            } else {
                String text2 = text1[0].toLowerCase();
                switch(text2) {
                    case TEXT_NAME_3:
                    case TEXT_NICK:
                        ChatUtils.operation2021(RecoveredType225.operation2196(String.join(field16114, Arrays.copyOfRange(text1, 1, text1.length))) ? "Ник &7" + String.join(field16115, Arrays.copyOfRange(text1, 1, text1.length)) + "&r теперь всегда в стафф-листе." : "Ник &7" + String.join(field16116, Arrays.copyOfRange(text1, 1, text1.length)) + "&r уже добавлен.");
                        break;
                    case TEXT_PREFIX_3:
                    case TEXT_TAG:
                        ChatUtils.operation2021(RecoveredType225.operation2200(String.join(field16117, Arrays.copyOfRange(text1, 1, text1.length))) ? "Префикс &7" + String.join(field16118, Arrays.copyOfRange(text1, 1, text1.length)) + "&r теперь считается стаффским." : "Префикс &7" + String.join(field16119, Arrays.copyOfRange(text1, 1, text1.length)) + "&r уже добавлен.");
                        break;
                    case TEXT_DEL_3:
                    case TEXT_REMOVE_2:
                    case TEXT_DELETE_2:
                        ChatUtils.operation2021(RecoveredType225.operation2197(String.join(field16120, Arrays.copyOfRange(text1, 1, text1.length))) ? "&7" + String.join(field16121, Arrays.copyOfRange(text1, 1, text1.length)) + "&r убран из своих стаффов." : "&7" + String.join(field16122, Arrays.copyOfRange(text1, 1, text1.length)) + "&r не найден.");
                        break;
                    default:
                        ChatUtils.operation2021(field16123);
                }
            }
        } else if (RecoveredType225.operation2199().isEmpty() && RecoveredType225.operation2203().isEmpty()) {
            ChatUtils.operation2021(field16106);
        } else {
            ChatUtils.operation2033(field16107, "Ники: &7" + (RecoveredType225.operation2199().isEmpty() ? field16108 : String.join(field16109, RecoveredType225.operation2199())), "Префиксы: &7" + (RecoveredType225.operation2203().isEmpty() ? field16110 : String.join(field16111, RecoveredType225.operation2203())));
        }
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        if (text1_2.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_NAME, TEXT_PREFIX, TEXT_DEL, TEXT_LIST, TEXT_CLEAR));
        } else if (text1_2.length != 2) {
            return new ArrayList<>();
        } else if (!text1_2[0].equalsIgnoreCase(TEXT_DEL_2) && !text1_2[0].equalsIgnoreCase(TEXT_REMOVE) && !text1_2[0].equalsIgnoreCase(TEXT_DELETE)) {
            ArrayList list6 = new ArrayList();
            if (MinecraftClient.getInstance().getNetworkHandler() != null && MinecraftClient.getInstance().world != null) {
                for (PlayerListEntry list4 : MinecraftClient.getInstance().getNetworkHandler().getPlayerList()) {
                    if (text1_2[0].equalsIgnoreCase(TEXT_NAME_2) && !RecoveredType225.operation2201(list4.getProfile().name())) {
                        list6.add(list4.getProfile().name());
                    }
                    if (text1_2[0].equalsIgnoreCase(TEXT_PREFIX_2)) {
                        Team value5 = MinecraftClient.getInstance().world.getScoreboard().getScoreHolderTeam(list4.getProfile().name());
                        if (value5 != null && !value5.getPrefix().getString().trim().isEmpty() && !list6.contains(value5.getPrefix().getString().trim())) {
                            list6.add(value5.getPrefix().getString().trim());
                        }
                    }
                }
                return list6;
            } else {
                return list6;
            }
        } else {
            ArrayList list2 = RecoveredType225.operation2199();
            list2.addAll(RecoveredType225.operation2203());
            return list2;
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_STAFF;
    }
}
