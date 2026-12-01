package client.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;

public final class RecoveredType32 {

    private static final Gson field1488 = new GsonBuilder().setPrettyPrinting().create();

    private static final Path field1489 = FabricLoader.getInstance().getConfigDir().resolve(RecoveredType32.TEXT_DELUXE).resolve(RecoveredType32.TEXT_COSMETICS_JSON);

    private static final Map<RecoveredType34, Integer> field1490 = new EnumMap<>(RecoveredType34.class);

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_COSMETICS_JSON = "cosmetics.json";

    private static void operation946() {
        field1490.clear();
        if (Files.isRegularFile(field1489)) {
            try {
                JsonObject value0_6 = JsonParser.parseString(Files.readString(field1489, StandardCharsets.UTF_8)).getAsJsonObject();
                for (RecoveredType34 value4 : RecoveredType34.values()) {
                    String text5 = value4.name().toLowerCase();
                    if (value0_6.has(text5) && value0_6.get(text5).isJsonPrimitive()) {
                        RecoveredType271 value6 = RecoveredType283.operation2704(value0_6.get(text5).getAsInt());
                        if (value6 == null || value6.category() == value4) {
                            field1490.put(value4, value0_6.get(text5).getAsInt());
                        }
                    }
                }
            } catch (Exception exception7) {
            }
        }
    }

    private static void operation947() {
        try {
            Files.createDirectories(field1489.getParent());
            JsonObject value0_7 = new JsonObject();
            for (Entry entry2 : field1490.entrySet()) {
                value0_7.addProperty(((RecoveredType34) entry2.getKey()).name().toLowerCase(), (Number) entry2.getValue());
            }
            Files.writeString(field1489, field1488.toJson(value0_7), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (Exception exception3) {
        }
    }

    public static int operation948(RecoveredType34 value0) {
        return field1490.getOrDefault(value0, -1);
    }

    private RecoveredType32() {
    }

    public static void operation949() {
        field1490.clear();
        operation947();
    }

    public static boolean operation950(RecoveredType271 value0_2) {
        return value0_2 != null && operation948(value0_2.category()) == value0_2.field16361();
    }

    public static int operation951() {
        int intValue0 = 0;
        for (RecoveredType34 value4_2 : RecoveredType34.values()) {
            if (operation953(value4_2) != null) {
                intValue0++;
            }
        }
        return intValue0;
    }

    public static void operation952(RecoveredType271 value0_3) {
        if (value0_3 != null && RecoveredType350.operation5118(value0_3)) {
            if (operation950(value0_3)) {
                field1490.remove(value0_3.category());
            } else {
                field1490.put(value0_3.category(), value0_3.field16361());
                RecoveredType134.operation1795(value0_3);
            }
            operation947();
        }
    }

    static {
        operation946();
    }

    public static RecoveredType271 operation953(RecoveredType34 value0_4) {
        RecoveredType271 value1 = RecoveredType283.operation2704(operation948(value0_4));
        return value1 != null && value1.category() == value0_4 && RecoveredType350.operation5118(value1) ? value1 : null;
    }

    public static void operation954(RecoveredType34 value0_5) {
        field1490.remove(value0_5);
        operation947();
    }
}
