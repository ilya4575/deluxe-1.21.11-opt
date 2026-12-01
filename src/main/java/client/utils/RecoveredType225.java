package client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

public final class RecoveredType225 {

    private static final Map<String, String> field6043 = new LinkedHashMap<>();

    private static final Map<String, String> field6044 = new LinkedHashMap<>();

    private static boolean field6045;

    private static Path field6046;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_STAFFS_JSON = "staffs.json";

    private static final String TEXT_NAMES = "names";

    private static final String TEXT_PREFIXES = "prefixes";

    private static final String TEXT_NAMES_2 = "names";

    private static final String TEXT_PREFIXES_2 = "prefixes";

    public static boolean operation2196(String text0) {
        operation2205();
        if (text0 != null && !text0.trim().isEmpty() && !field6043.containsKey(text0.toLowerCase(Locale.ROOT))) {
            field6043.put(text0.toLowerCase(Locale.ROOT), text0);
            operation2204();
            return true;
        } else {
            return false;
        }
    }

    public static boolean operation2197(String text0_2) {
        operation2205();
        if (text0_2 != null && (field6043.remove(text0_2.toLowerCase(Locale.ROOT)) != null || field6044.remove(text0_2.toLowerCase(Locale.ROOT)) != null)) {
            operation2204();
            return true;
        } else {
            return false;
        }
    }

    public static boolean operation2198(String text0_3) {
        operation2205();
        if (text0_3 != null && !text0_3.isEmpty()) {
            for (String text2 : field6044.keySet()) {
                if (text0_3.toLowerCase(Locale.ROOT).contains(text2)) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    public static ArrayList<String> operation2199() {
        operation2205();
        return new ArrayList<>(field6043.values());
    }

    public static boolean operation2200(String text0_4) {
        operation2205();
        if (text0_4 != null && !text0_4.trim().isEmpty() && !field6044.containsKey(text0_4.toLowerCase(Locale.ROOT))) {
            field6044.put(text0_4.toLowerCase(Locale.ROOT), text0_4);
            operation2204();
            return true;
        } else {
            return false;
        }
    }

    private RecoveredType225() {
    }

    public static boolean operation2201(String text0_5) {
        operation2205();
        return text0_5 != null && field6043.containsKey(text0_5.toLowerCase(Locale.ROOT));
    }

    public static void operation2202() {
        operation2205();
        field6043.clear();
        field6044.clear();
        operation2204();
    }

    public static ArrayList<String> operation2203() {
        operation2205();
        return new ArrayList<>(field6044.values());
    }

    private static void operation2204() {
        operation2205();
        try {
            Files.createDirectories(field6046.getParent());
            JsonObject value0 = new JsonObject();
            JsonArray value1 = new JsonArray();
            for (String text3 : field6043.values()) {
                value1.add(text3);
            }
            JsonArray value6 = new JsonArray();
            for (String text4 : field6044.values()) {
                value6.add(text4);
            }
            value0.add(TEXT_NAMES_2, value1);
            value0.add(TEXT_PREFIXES_2, value6);
            Files.writeString(field6046, value0.toString(), StandardCharsets.UTF_8);
        } catch (Exception exception5) {
        }
    }

    private static void operation2205() {
        if (!field6045) {
            field6045 = true;
            field6046 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_STAFFS_JSON);
            try {
                if (!Files.exists(field6046)) {
                    return;
                }
                JsonObject value0_2 = JsonParser.parseString(Files.readString(field6046, StandardCharsets.UTF_8)).getAsJsonObject();
                for (JsonElement value2 : value0_2.getAsJsonArray(TEXT_NAMES)) {
                    field6043.put(value2.getAsString().toLowerCase(Locale.ROOT), value2.getAsString());
                }
                for (JsonElement value5 : value0_2.getAsJsonArray(TEXT_PREFIXES)) {
                    field6044.put(value5.getAsString().toLowerCase(Locale.ROOT), value5.getAsString());
                }
            } catch (Exception exception3) {
            }
        }
    }
}
