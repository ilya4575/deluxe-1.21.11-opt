package client.utils;

import client.modules.misc.Party;
import java.util.ArrayList;
import java.util.Arrays;

public class RecoveredType265 implements RecoveredType143 {

    private static final String TEXT_PARTY = "party";

    private static final String field16238 = "Пати (.party create/join <код>/leave/lock/unlock/kick <ник>/list)";

    private static final String TEXT_CREATE = "create";

    private static final String TEXT_JOIN = "join";

    private static final String TEXT_LEAVE = "leave";

    private static final String TEXT_LOCK = "lock";

    private static final String TEXT_UNLOCK = "unlock";

    private static final String TEXT_KICK = "kick";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CREATE_2 = "create";

    private static final String TEXT_JOIN_2 = "join";

    private static final String TEXT_LEAVE_2 = "leave";

    private static final String TEXT_LOCK_2 = "lock";

    private static final String TEXT_UNLOCK_2 = "unlock";

    private static final String TEXT_KICK_2 = "kick";

    private static final String field16239 = "Использование: &7.party join <код>";

    private static final String field16240 = "Использование: &7.party kick <ник>";

    @Override
    public String getField4071() {
        return field16238;
    }

    @Override
    public ArrayList<String> operation615(String[] text1) {
        return text1.length <= 1 ? new ArrayList<>(Arrays.asList(TEXT_CREATE, TEXT_JOIN, TEXT_LEAVE, TEXT_LOCK, TEXT_UNLOCK, TEXT_KICK, TEXT_LIST)) : new ArrayList<>();
    }

    @Override
    public void operation616(String[] text1_2) {
        Party value2 = Party.getInstance();
        String text3 = text1_2.length == 0 ? "" : text1_2[0].toLowerCase();
        switch(text3) {
            case TEXT_CREATE_2:
                value2.operation4652();
                break;
            case TEXT_JOIN_2:
                if (text1_2.length < 2) {
                    ChatUtils.operation2021(field16239);
                } else {
                    value2.operation4618(text1_2[1]);
                }
                break;
            case TEXT_LEAVE_2:
                value2.operation4651();
                break;
            case TEXT_LOCK_2:
                value2.operation4635(true);
                break;
            case TEXT_UNLOCK_2:
                value2.operation4635(false);
                break;
            case TEXT_KICK_2:
                if (text1_2.length < 2) {
                    ChatUtils.operation2021(field16240);
                } else {
                    value2.operation4647(text1_2[1]);
                }
                break;
            default:
                value2.operation4642();
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_PARTY;
    }
}
