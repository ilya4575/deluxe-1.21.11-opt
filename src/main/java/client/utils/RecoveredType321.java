package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.util.Util;

public class RecoveredType321 implements RecoveredType143, MinecraftAccess {

    private static final String field8472 = "rp";

    private static final String field8473 = "Открывает папку с ресурспаками (.rp dir)";

    private static final String TEXT_DIR = "dir";

    private static final String TEXT_DIR_2 = "dir";

    private static final String field8474 = "Папка ресурспаков открыта.";

    private static final String field8475 = "Использование: &7.rp dir";

    @Override
    public String getTEXT_HELP() {
        return field8472;
    }

    @Override
    public void operation616(String[] text1) {
        if (text1.length > 0 && text1[0].equalsIgnoreCase(TEXT_DIR_2)) {
            Util.getOperatingSystem().open(DELUXE_CLIENT.getResourcePackDir());
            ChatUtils.operation2021(field8474);
        } else {
            ChatUtils.operation2021(field8475);
        }
    }

    @Override
    public ArrayList<String> operation615(String[] text1_2) {
        return text1_2.length <= 1 ? new ArrayList<>(Arrays.asList(TEXT_DIR)) : new ArrayList<>();
    }

    @Override
    public String getField4071() {
        return field8473;
    }
}
