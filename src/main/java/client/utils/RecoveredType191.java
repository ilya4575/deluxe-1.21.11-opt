package client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;

public final class RecoveredType191 {

    private static final Map<String, String> field5073 = new LinkedHashMap<>();

    private static final ConcurrentHashMap<String, Boolean> field5074 = new ConcurrentHashMap<>();

    private static boolean field5075;

    private static Path field5076;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_FRIENDS_JSON = "friends.json";

    private static void operation2035() {
        if (!field5075) {
            field5075 = true;
            field5076 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_FRIENDS_JSON);
            try {
                if (!Files.exists(field5076)) {
                    return;
                }
                for (JsonElement value1 : JsonParser.parseString(Files.readString(field5076, StandardCharsets.UTF_8)).getAsJsonArray()) {
                    field5073.put(value1.getAsString().toLowerCase(Locale.ROOT), value1.getAsString());
                }
            } catch (Exception exception2) {
            }
        }
    }

    public static boolean operation2036(String text0) {
        operation2035();
        if (text0 != null && field5073.remove(text0.toLowerCase(Locale.ROOT)) != null) {
            field5074.clear();
            operation2038();
            return true;
        } else {
            return false;
        }
    }

    public static ArrayList<String> operation2037() {
        operation2035();
        return new ArrayList<>(field5073.values());
    }

    private static void operation2038() {
        operation2035();
        try {
            Files.createDirectories(field5076.getParent());
            JsonArray value0 = new JsonArray();
            for (String text2 : field5073.values()) {
                value0.add(text2);
            }
            Files.writeString(field5076, value0.toString(), StandardCharsets.UTF_8);
        } catch (Exception exception3) {
        }
    }

    public static void operation2039() {
        operation2035();
        field5073.clear();
        field5074.clear();
        operation2038();
    }

    public static boolean operation2040(String text0_2) {
        operation2035();
        if (text0_2 != null && !text0_2.trim().isEmpty() && !field5073.containsKey(text0_2.toLowerCase(Locale.ROOT))) {
            field5073.put(text0_2.toLowerCase(Locale.ROOT), text0_2);
            field5074.clear();
            operation2038();
            return true;
        } else {
            return false;
        }
    }

    public static boolean operation2041(String text0_3) {
        operation2035();
        if (text0_3 == null) {
            return false;
        } else {
            Boolean value1_2 = field5074.get(text0_3);
            if (value1_2 != null) {
                return value1_2;
            } else {
                boolean flag2 = field5073.containsKey(text0_3.toLowerCase(Locale.ROOT));
                if (field5074.size() > 4096) {
                    field5074.clear();
                }
                field5074.put(text0_3, flag2);
                return flag2;
            }
        }
    }

    private RecoveredType191() {
    }
}
