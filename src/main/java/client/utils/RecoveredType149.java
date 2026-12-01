package client.utils;

import client.events.RecoveredType290;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

public final class RecoveredType149 implements MinecraftAccess {

    private static RecoveredType149 field11318;

    private final LinkedHashMap<String, RecoveredType149.NestedType510> field11319 = new LinkedHashMap<>();

    private final HashSet<String> field11320 = new HashSet<>();

    private Path field11321;

    private final EventListener<RecoveredType290> field11322 = value1 -> {
        if (DELUXE_CLIENT.player != null && !this.field11319.isEmpty()) {
            boolean flag2x = false;
            for (RecoveredType149.NestedType510 value4 : this.field11319.values()) {
                if (value4.key().operation4007()) {
                    flag2x = true;
                    break;
                }
            }
            if (!flag2x) {
                if (!this.field11320.isEmpty()) {
                    this.field11320.clear();
                }
            } else {
                for (RecoveredType149.NestedType510 value6 : this.field11319.values()) {
                    if (!value6.key().operation4009(DELUXE_CLIENT.getWindow().getHandle())) {
                        if (!this.field11320.isEmpty()) {
                            this.field11320.remove(value6.name());
                        }
                    } else if (this.field11320.add(value6.name())) {
                        if (value6.chatLine().startsWith(field11323)) {
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(value6.chatLine().substring(1));
                        } else {
                            DELUXE_CLIENT.player.networkHandler.sendChatMessage(value6.chatLine());
                        }
                    }
                }
            }
        }
    };

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_MACROS_JSON = "macros.json";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_KEY = "key";

    private static final String TEXT_TEXT = "text";

    private static final String TEXT_NAME_3 = "name";

    private static final String TEXT_KEY_2 = "key";

    private static final String TEXT_TEXT_2 = "text";

    private static final String field11323 = "/";

    public void operation3839(String text1, Keybind value2, String text3) {
        this.field11319.put(text1.toLowerCase(Locale.ROOT), new RecoveredType149.NestedType510(text1, value2, text3));
        this.operation3841();
    }

    private RecoveredType149() {
        this.field11321 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_MACROS_JSON);
        try {
            if (!Files.exists(this.field11321)) {
                return;
            }
            for (JsonElement value2_2 : JsonParser.parseString(Files.readString(this.field11321, StandardCharsets.UTF_8)).getAsJsonArray()) {
                this.field11319.put(value2_2.getAsJsonObject().get(TEXT_NAME).getAsString().toLowerCase(Locale.ROOT), new RecoveredType149.NestedType510(value2_2.getAsJsonObject().get(TEXT_NAME_2).getAsString(), ConfigManager.operation931(value2_2.getAsJsonObject().get(TEXT_KEY).getAsString()), value2_2.getAsJsonObject().get(TEXT_TEXT).getAsString()));
            }
        } catch (Exception exception3) {
        }
    }

    public ArrayList<RecoveredType149.NestedType510> operation3840() {
        return new ArrayList<>(this.field11319.values());
    }

    private void operation3841() {
        try {
            Files.createDirectories(this.field11321.getParent());
            JsonArray value1_2 = new JsonArray();
            for (RecoveredType149.NestedType510 value3 : this.field11319.values()) {
                JsonObject value4_2 = new JsonObject();
                value4_2.addProperty(TEXT_NAME_3, value3.name());
                value4_2.addProperty(TEXT_KEY_2, value3.key().getField11928().name() + ":" + value3.key().getField11929());
                value4_2.addProperty(TEXT_TEXT_2, value3.chatLine());
                value1_2.add(value4_2);
            }
            Files.writeString(this.field11321, value1_2.toString(), StandardCharsets.UTF_8);
        } catch (Exception exception5) {
        }
    }

    public void operation3842() {
        this.field11319.clear();
        this.field11320.clear();
        this.operation3841();
    }

    public Keybind operation3843(String text1_2) {
        if (text1_2.length() == 2 && (text1_2.charAt(0) == 'M' || text1_2.charAt(0) == 'm') && Character.isDigit(text1_2.charAt(1))) {
            return Keybind.operation4003(Character.getNumericValue(text1_2.charAt(1)) - 1);
        } else {
            for (int index2 = 32; index2 <= 348; index2++) {
                if (Keybind.operation4001(index2).operation4008().equalsIgnoreCase(text1_2)) {
                    return Keybind.operation4001(index2);
                }
            }
            return Keybind.field11927;
        }
    }

    public static RecoveredType149 getInstance() {
        if (field11318 == null) {
            field11318 = new RecoveredType149();
        }
        return field11318;
    }

    public boolean operation3845(String text1_3) {
        if (this.field11319.remove(text1_3.toLowerCase(Locale.ROOT)) == null) {
            return false;
        } else {
            this.operation3841();
            return true;
        }
    }

    public record NestedType510(String name, Keybind key, String chatLine) {
    }
}
