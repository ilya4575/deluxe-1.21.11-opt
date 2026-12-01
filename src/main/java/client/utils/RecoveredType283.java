package client.utils;

import client.DeluxeClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;

public final class RecoveredType283 {

    private static final List<RecoveredType271> field7633 = new ArrayList<>();

    private static final Map<Integer, RecoveredType271> field7634 = new HashMap<>();

    private static final Map<RecoveredType34, List<RecoveredType271>> field7635 = new EnumMap<>(RecoveredType34.class);

    private static int field7636;

    private static final String TEXT_CATALOG_JSON = "catalog.json";

    private static final String TEXT_TRANSFORM = "transform";

    private static final String TEXT_ALIGN = "align";

    private static final String TEXT_ALIGN_2 = "align";

    private static final String TEXT_KIND = "kind";

    private static final String TEXT_ANCHOR = "anchor";

    private static final String TEXT_FLYING = "flying";

    private static final String TEXT_FLYING_2 = "flying";

    private static final String TEXT_TARGETS = "targets";

    private static final String TEXT_TARGETS_2 = "targets";

    private static final String field7637 = "id";

    private static final String TEXT_CATEGORY = "category";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_BETA = "beta";

    private static final String TEXT_BETA_2 = "beta";

    private static final String TEXT_MODEL = "model";

    private static final String TEXT_PREVIEW = "preview";

    private static final String field7638 = "[Cosmetics] catalog.json not loaded: {}";

    private static final String TEXT_LOUIS_VUITTON = "Louis Vuitton";

    private static final String TEXT_GUCCI = "Gucci";

    private static final String TEXT_ADIDAS = "Adidas";

    private static final String TEXT_NIKE = "Nike";

    private static final String TEXT_SUPREME = "Supreme";

    private static final String TEXT_VLONE = "Vlone";

    private static final String TEXT_BAPE = "Bape";

    private static final String TEXT_BALENCIAGA = "Balenciaga";

    private static final String TEXT_CHROME_HEARTS = "Chrome Hearts";

    private static final String TEXT_PEPE = "PePe";

    private static final String field7639 = "Катана - ila_studio";

    private static final String TEXT_AURUM = "Aurum";

    private static final String TEXT_ANGEL = "Angel";

    private static final String TEXT_DRAGON = "Dragon";

    private static final String TEXT_DIAMOND = "Diamond";

    private static final String TEXT_SPIDER = "Spider";

    private static final String TEXT_EASTER = "Easter";

    private static final String TEXT_FLUGER = "Fluger";

    private static final String field7640 = "Трезубец - Броя";

    private static final String field7641 = "Аквыч";

    private static final String TEXT_DARK = "Dark";

    private static final String TEXT_PULSE = "Pulse";

    private static final String TEXT_GHOUL = "Ghoul";

    private static final String field7642 = "Ягуар";

    private static final String TEXT_ARMOUR = "Armour";

    private static final String TEXT_CAPYBARA = "Capybara";

    private static final String TEXT_CHICKEN = "Chicken";

    private static final String TEXT_PEPE_2 = "Pepe";

    private static final String TEXT_SHEEP = "Sheep";

    private static final String TEXT_FLUGER_2 = "Fluger";

    private static final String field7643 = "Аквыч";

    private static final String TEXT_BEAR = "Bear";

    private static final String field7644 = "ПеПе";

    private static final String TEXT_HAPPY = "Happy";

    private static final String field7645 = "Нимб";

    private static final String TEXT_ANGEL_2 = "Angel";

    private static final String TEXT_DEMON = "Demon";

    private static final String TEXT_BUDDY = "Buddy";

    private static final String TEXT_FLUGER_DOOR = "Fluger Door";

    private static final String TEXT_DIAMOND_2 = "Diamond";

    private static final String field7646 = "Аквыч";

    private static final String TEXT_BEE = "Bee";

    private static final String field7647 = "1 Год";

    private static final String field7648 = "Ягуар";

    private static final String TEXT_CERGIFFF = "Cergifff";

    private static final String TEXT_ILA_STUDIO = "Ila_Studio";

    private static final String TEXT_CREEPER = "Creeper";

    private static void operation2697(int intValue0, RecoveredType34 value1, String text2, boolean flag3) {
        String text4 = "models/" + value1.getField1514() + "/" + intValue0 + "/";
        RecoveredType271 value5 = new RecoveredType271(intValue0, value1, text2, flag3, text4 + "model.json", text4 + "texture.png", text4 + "preview.png", null);
        field7633.add(value5);
        field7634.put(intValue0, value5);
        field7635.computeIfAbsent(value1, value0x -> new ArrayList<>()).add(value5);
    }

    public static int getField7636() {
        return field7636;
    }

    public static boolean operation2701() {
        try {
            ArrayList list0 = new ArrayList();
            for (JsonElement value2 : JsonParser.parseString(new String(RecoveredType288.operation4854(TEXT_CATALOG_JSON), StandardCharsets.UTF_8)).getAsJsonArray()) {
                JsonObject value3 = value2.getAsJsonObject();
                JsonArray value4 = value3.getAsJsonArray(TEXT_TRANSFORM);
                JsonArray value5_2 = value3.has(TEXT_ALIGN) ? value3.getAsJsonArray(TEXT_ALIGN_2) : null;
                RecoveredType229 value6 = new RecoveredType229(value3.get(TEXT_KIND).getAsString(), value3.get(TEXT_ANCHOR).getAsString(), value4.get(0).getAsFloat(), value4.get(1).getAsFloat(), value4.get(2).getAsFloat(), value4.get(3).getAsFloat(), value4.get(4).getAsFloat(), value4.get(5).getAsFloat(), value4.get(6).getAsFloat(), value5_2 == null ? 0.0F : value5_2.get(0).getAsFloat(), value5_2 == null ? 0.0F : value5_2.get(1).getAsFloat(), value5_2 == null ? 1.0F : value5_2.get(2).getAsFloat(), value3.has(TEXT_FLYING) && value3.get(TEXT_FLYING_2).getAsBoolean(), new ArrayList<>());
                if (value3.has(TEXT_TARGETS)) {
                    for (JsonElement value8 : value3.getAsJsonArray(TEXT_TARGETS_2)) {
                        value6.targets().add(value8.getAsString());
                    }
                }
                list0.add(new RecoveredType271(value3.get(field7637).getAsInt(), RecoveredType34.valueOf(value3.get(TEXT_CATEGORY).getAsString().toUpperCase(Locale.ROOT)), value3.get(TEXT_NAME).getAsString(), value3.has(TEXT_BETA) && value3.get(TEXT_BETA_2).getAsBoolean(), value3.get(TEXT_MODEL).getAsString(), null, value3.get(TEXT_PREVIEW).getAsString(), value6));
            }
            MinecraftClient.getInstance().execute(() -> {
                for (RecoveredType271 value2x : (Iterable<RecoveredType271>) (Iterable<?>) (list0)) {
                    if (!field7634.containsKey(value2x.field16361())) {
                        field7633.add(value2x);
                        field7634.put(value2x.field16361(), value2x);
                        field7635.computeIfAbsent(value2x.category(), value0xx -> new ArrayList<>()).add(value2x);
                    }
                }
                field7636++;
                RecoveredType134.operation1794();
            });
            return true;
        } catch (Exception exception9) {
            DeluxeClient.logger().warn(field7638, exception9.toString());
            return false;
        }
    }

    public static List<RecoveredType271> operation2703(RecoveredType34 value0) {
        return Collections.unmodifiableList(field7635.getOrDefault(value0, List.of()));
    }

    static {
        operation2697(36, RecoveredType34.BODYWEAR, TEXT_LOUIS_VUITTON, true);
        operation2697(37, RecoveredType34.BODYWEAR, TEXT_GUCCI, false);
        operation2697(38, RecoveredType34.BODYWEAR, TEXT_ADIDAS, false);
        operation2697(39, RecoveredType34.BODYWEAR, TEXT_NIKE, false);
        operation2697(40, RecoveredType34.BODYWEAR, TEXT_SUPREME, false);
        operation2697(41, RecoveredType34.BODYWEAR, TEXT_VLONE, false);
        operation2697(42, RecoveredType34.BODYWEAR, TEXT_BAPE, false);
        operation2697(43, RecoveredType34.BODYWEAR, TEXT_BALENCIAGA, true);
        operation2697(44, RecoveredType34.BODYWEAR, TEXT_CHROME_HEARTS, false);
        operation2697(95, RecoveredType34.BODYWEAR, TEXT_PEPE, false);
        operation2697(137, RecoveredType34.BODYWEAR, field7639, true);
        operation2697(25, RecoveredType34.WINGS, TEXT_AURUM, false);
        operation2697(61, RecoveredType34.WINGS, TEXT_ANGEL, false);
        operation2697(62, RecoveredType34.WINGS, TEXT_DRAGON, false);
        operation2697(63, RecoveredType34.WINGS, TEXT_DIAMOND, false);
        operation2697(64, RecoveredType34.WINGS, TEXT_SPIDER, false);
        operation2697(65, RecoveredType34.WINGS, TEXT_EASTER, true);
        operation2697(82, RecoveredType34.WINGS, TEXT_FLUGER, true);
        operation2697(86, RecoveredType34.WINGS, field7640, true);
        operation2697(91, RecoveredType34.WINGS, field7641, false);
        operation2697(99, RecoveredType34.WINGS, TEXT_DARK, false);
        operation2697(123, RecoveredType34.WINGS, TEXT_PULSE, false);
        operation2697(124, RecoveredType34.WINGS, TEXT_GHOUL, false);
        operation2697(136, RecoveredType34.WINGS, field7642, false);
        operation2697(48, RecoveredType34.HAT, TEXT_ARMOUR, false);
        operation2697(49, RecoveredType34.HAT, TEXT_CAPYBARA, false);
        operation2697(50, RecoveredType34.HAT, TEXT_CHICKEN, false);
        operation2697(53, RecoveredType34.HAT, TEXT_PEPE_2, false);
        operation2697(57, RecoveredType34.HAT, TEXT_SHEEP, false);
        operation2697(80, RecoveredType34.HAT, TEXT_FLUGER_2, true);
        operation2697(88, RecoveredType34.HAT, field7643, false);
        operation2697(92, RecoveredType34.HAT, TEXT_BEAR, false);
        operation2697(96, RecoveredType34.HAT, field7644, false);
        operation2697(97, RecoveredType34.HAT, TEXT_HAPPY, false);
        operation2697(98, RecoveredType34.HAT, field7645, true);
        operation2697(45, RecoveredType34.PET, TEXT_ANGEL_2, false);
        operation2697(46, RecoveredType34.PET, TEXT_DEMON, false);
        operation2697(47, RecoveredType34.PET, TEXT_BUDDY, false);
        operation2697(81, RecoveredType34.PET, TEXT_FLUGER_DOOR, true);
        operation2697(84, RecoveredType34.PET, TEXT_DIAMOND_2, true);
        operation2697(90, RecoveredType34.PET, field7646, true);
        operation2697(93, RecoveredType34.PET, TEXT_BEE, false);
        operation2697(126, RecoveredType34.PET, field7647, false);
        operation2697(132, RecoveredType34.PET, field7648, false);
        operation2697(133, RecoveredType34.PET, TEXT_CERGIFFF, false);
        operation2697(134, RecoveredType34.PET, TEXT_ILA_STUDIO, false);
        operation2697(135, RecoveredType34.PET, TEXT_CREEPER, false);
        for (RecoveredType34 value3_2 : RecoveredType34.values()) {
            field7635.computeIfAbsent(value3_2, value0_2 -> new ArrayList<>());
        }
    }

    private RecoveredType283() {
    }

    public static RecoveredType271 operation2704(int intValue0_2) {
        return field7634.get(intValue0_2);
    }

    public static List<RecoveredType271> operation2705() {
        return Collections.unmodifiableList(field7633);
    }
}
