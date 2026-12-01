package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;

public class RecoveredType294 implements RecoveredType143 {

    private static final String TEXT_IRC = "irc";

    private static final String field7649 = "Чат клиента (.irc on/off, писать через @сообщение)";

    private static final String field7650 = "on";

    private static final String TEXT_OFF = "off";

    private static final String TEXT_ONLINE = "online";

    private static final String field7651 = "on";

    private static final String TEXT_OFF_2 = "off";

    private static final String TEXT_ONLINE_2 = "online";

    private static final String field7652 = "IRC включён, пиши в чат через &7@сообщение";

    private static final String field7653 = "IRC выключен.";

    private static final String field7654 = "&cКоманда доступна только администраторам.";

    private static final String field7655 = "IRC выключен, включи через &7.irc on";

    private static final String field7656 = "&aвключён";

    private static final String field7657 = "&cвыключен";

    @Override
    public String getField4071() {
        return field7649;
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_IRC;
    }

    @Override
    public ArrayList<String> operation615(String[] text1) {
        if (text1.length > 1) {
            return new ArrayList<>();
        } else {
            ArrayList list2 = new ArrayList<>(Arrays.asList(field7650, TEXT_OFF));
            if (this.operation2706()) {
                list2.add(TEXT_ONLINE);
            }
            return list2;
        }
    }

    @Override
    public void operation616(String[] text1_2) {
        String text2 = text1_2.length == 0 ? "" : text1_2[0].toLowerCase();
        switch(text2) {
            case field7651:
                RecoveredType340.getInstance().operation3143(true);
                ChatUtils.operation2021(field7652);
                break;
            case TEXT_OFF_2:
                RecoveredType340.getInstance().operation3143(false);
                ChatUtils.operation2021(field7653);
                break;
            case TEXT_ONLINE_2:
                if (!this.operation2706()) {
                    ChatUtils.operation2021(field7654);
                } else if (!RecoveredType340.getInstance().isField9359()) {
                    ChatUtils.operation2021(field7655);
                } else {
                    RecoveredType340.getInstance().operation3137();
                }
                break;
            default:
                ChatUtils.operation2021("IRC " + (RecoveredType340.getInstance().isField9359() ? field7656 : field7657) + "&r. Использование: &7.irc on/off&r, сообщение: &7@текст");
        }
    }

    private boolean operation2706() {
        return ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.ADMIN);
    }
}
