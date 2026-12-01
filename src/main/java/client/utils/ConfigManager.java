package client.utils;

import client.managers.ModuleManager;
import client.modules.Module;
import client.modules.misc.AutoBuy;
import client.modules.misc.AutoDeliver;
import client.modules.misc.AutoRegister;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.MultiSelectSetting;
import client.settings.NumberSetting;
import client.settings.ColorSetting;
import client.settings.TextSetting;
import client.settings.ModeSetting;
import client.settings.Setting;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.fabricmc.loader.api.FabricLoader;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class ConfigManager {

    private static final DateTimeFormatter field1465 = DateTimeFormatter.ofPattern(ConfigManager.TEXT_DD_MM_YY);

    private static volatile int field1466;

    private static volatile String field1467 = ConfigManager.TEXT_DEFAULT_2;

    private static final Gson field1468 = new GsonBuilder().setPrettyPrinting().create();

    private static final Map<String, String> field1469 = new ConcurrentHashMap<>();

    private static final Map<Path, String> field1470 = new ConcurrentHashMap<>();

    private static final ExecutorService field1471 = Executors.newSingleThreadExecutor(value0 -> {
        Thread value1 = new Thread(value0, ConfigManager.TEXT_DELUXE_CONFIG_WRITER);
        value1.setDaemon(true);
        return value1;
    });

    private static final String field1472 = ".last";

    private static final String TEXT_DEFAULT = "default";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_CONFIGS = "configs";

    private static final String field1473 = "*.json";

    private static final String field1474 = ".json";

    private static final long field1475 = 5L;

    private static final String TEXT_ENABLED = "enabled";

    private static final String TEXT_BIND = "bind";

    private static final String TEXT_SETTINGS = "settings";

    private static final String TEXT_AUTOBUY = "autobuy";

    private static final String TEXT_DRAGGABLES = "draggables";

    private static final String TEXT_BIND_2 = "bind";

    private static final String TEXT_BIND_3 = "bind";

    private static final String TEXT_SETTINGS_2 = "settings";

    private static final String TEXT_SETTINGS_3 = "settings";

    private static final String TEXT_SETTINGS_4 = "settings";

    private static final String TEXT_ENABLED_2 = "enabled";

    private static final String TEXT_ENABLED_3 = "enabled";

    private static final String TEXT_ENABLED_4 = "enabled";

    private static final String TEXT_AUTOBUY_2 = "autobuy";

    private static final String TEXT_AUTOBUY_3 = "autobuy";

    private static final String TEXT_AUTOBUY_4 = "autobuy";

    private static final String TEXT_DRAGGABLES_2 = "draggables";

    private static final String TEXT_DRAGGABLES_3 = "draggables";

    private static final String TEXT_DRAGGABLES_4 = "draggables";

    private static final String TEXT_SPEED = "speed";

    private static final String TEXT_BUYPERCENT = "buyPercent";

    private static final String TEXT_SELLPERCENT = "sellPercent";

    private static final String TEXT_BUYMAX = "buyMax";

    private static final String TEXT_SELLMIN = "sellMin";

    private static final String TEXT_DURABILITY = "durability";

    private static final String TEXT_TGTOKEN = "tgToken";

    private static final String TEXT_TGCHAT = "tgChat";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_BUY = "buy";

    private static final String TEXT_SELL = "sell";

    private static final String TEXT_ITEMS = "items";

    private static final String TEXT_SPEED_2 = "speed";

    private static final String TEXT_SPEED_3 = "speed";

    private static final String TEXT_BUYPERCENT_2 = "buyPercent";

    private static final String TEXT_BUYPERCENT_3 = "buyPercent";

    private static final String TEXT_SELLPERCENT_2 = "sellPercent";

    private static final String TEXT_SELLPERCENT_3 = "sellPercent";

    private static final String TEXT_BUYMAX_2 = "buyMax";

    private static final String TEXT_BUYMAX_3 = "buyMax";

    private static final String TEXT_SELLMIN_2 = "sellMin";

    private static final String TEXT_SELLMIN_3 = "sellMin";

    private static final String TEXT_DURABILITY_2 = "durability";

    private static final String TEXT_DURABILITY_3 = "durability";

    private static final String TEXT_TGTOKEN_2 = "tgToken";

    private static final String TEXT_TGTOKEN_3 = "tgToken";

    private static final String TEXT_TGCHAT_2 = "tgChat";

    private static final String TEXT_TGCHAT_3 = "tgChat";

    private static final String TEXT_ITEMS_2 = "items";

    private static final String TEXT_ITEMS_3 = "items";

    private static final String TEXT_ITEMS_4 = "items";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_NAME_3 = "name";

    private static final String TEXT_NAME_4 = "name";

    private static final String TEXT_BUY_2 = "buy";

    private static final String TEXT_NAME_5 = "name";

    private static final String TEXT_SELL_2 = "sell";

    private static final String field1476 = ":";

    private static final String field1477 = "MOUSE:";

    private static final String field1478 = "MOUSE:";

    private static final String field1479 = "KEYBOARD:";

    private static final String field1480 = "KEYBOARD:";

    private static final String field1481 = "[^a-zA-Z0-9_ -]";

    private static final String TEXT_DELUXE_CONFIG_WRITER = "deluxe-config-writer";

    private static final String TEXT_DD_MM_YY = "dd.MM.yy";

    private static final String TEXT_DEFAULT_2 = "default";

    public static void operation914() {
        operation917(field1467);
    }

    private static void operation915() {
        try {
            field1471.submit(() -> {
            }).get(field1475, TimeUnit.SECONDS);
        } catch (Exception exception1) {
        }
    }

    public static boolean operation916(String text0) {
        return !operation942(text0).isEmpty() && Files.exists(operation945(text0));
    }

    private ConfigManager() {
    }

    public static boolean operation917(String text0_2) {
        if (operation942(text0_2).isEmpty()) {
            return false;
        } else {
            operation915();
            try {
                Files.createDirectories(operation920());
                String text1_5 = operation927();
                Files.writeString(operation945(text0_2), text1_5, StandardCharsets.UTF_8);
                field1469.put(operation942(text0_2), text1_5);
                operation923(text0_2);
                field1466++;
                return true;
            } catch (Exception exception2) {
                return false;
            }
        }
    }

    public static void operation918() {
        String text0_13 = operation942(field1467);
        if (!text0_13.isEmpty()) {
            String text1_6;
            try {
                text1_6 = operation927();
            } catch (Exception exception3) {
                return;
            }
            if (!text1_6.equals(field1469.get(text0_13))) {
                field1469.put(text0_13, text1_6);
                operation938(operation945(text0_13), text1_6, () -> {
                    operation922(text0_13);
                    field1466++;
                }, () -> field1469.remove(text0_13, text1_6));
            }
        }
    }

    private static void operation919(JsonObject value0_2) {
        if (value0_2.has(TEXT_SPEED_2)) {
            RecoveredType351.getInstance().field9489.operation2114(value0_2.get(TEXT_SPEED_3).getAsFloat());
        }
        if (value0_2.has(TEXT_BUYPERCENT_2)) {
            AutoBuy.getInstance().field12453.operation2114(value0_2.get(TEXT_BUYPERCENT_3).getAsFloat());
        }
        if (value0_2.has(TEXT_SELLPERCENT_2)) {
            AutoBuy.getInstance().field12454.operation2114(value0_2.get(TEXT_SELLPERCENT_3).getAsFloat());
        }
        if (value0_2.has(TEXT_BUYMAX_2)) {
            RecoveredType351.getInstance().field9490.operation5055(value0_2.get(TEXT_BUYMAX_3).getAsString());
        }
        if (value0_2.has(TEXT_SELLMIN_2)) {
            RecoveredType351.getInstance().field9491.operation5055(value0_2.get(TEXT_SELLMIN_3).getAsString());
        }
        if (value0_2.has(TEXT_DURABILITY_2)) {
            RecoveredType351.getInstance().field9492.operation5055(value0_2.get(TEXT_DURABILITY_3).getAsString());
        }
        if (value0_2.has(TEXT_TGTOKEN_2)) {
            RecoveredType351.getInstance().field9493.operation5055(value0_2.get(TEXT_TGTOKEN_3).getAsString());
        }
        if (value0_2.has(TEXT_TGCHAT_2)) {
            RecoveredType351.getInstance().field9494.operation5055(value0_2.get(TEXT_TGCHAT_3).getAsString());
        }
        if (value0_2.has(TEXT_ITEMS_2) && value0_2.get(TEXT_ITEMS_3).isJsonArray()) {
            RecoveredType351.getInstance().field9495.clear();
            for (JsonElement value2_2 : value0_2.getAsJsonArray(TEXT_ITEMS_4)) {
                RecoveredType351.getInstance().operation3177(value2_2.getAsJsonObject().get(TEXT_NAME_2).getAsString());
                if (RecoveredType351.getInstance().field9495.get(value2_2.getAsJsonObject().get(TEXT_NAME_3).getAsString()) != null) {
                    RecoveredType351.getInstance().field9495.get(value2_2.getAsJsonObject().get(TEXT_NAME_4).getAsString()).field9587.operation5055(value2_2.getAsJsonObject().get(TEXT_BUY_2).getAsString());
                    RecoveredType351.getInstance().field9495.get(value2_2.getAsJsonObject().get(TEXT_NAME_5).getAsString()).field9588.operation5055(value2_2.getAsJsonObject().get(TEXT_SELL_2).getAsString());
                }
            }
        }
    }

    public static Path operation920() {
        return FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_CONFIGS);
    }

    public static ArrayList<String> operation921() {
        ArrayList list0 = new ArrayList();
        if (!Files.isDirectory(operation920())) {
            return list0;
        } else {
            try (DirectoryStream value1_2 = Files.newDirectoryStream(operation920(), field1473)) {
                for (Path path3 : (Iterable<Path>) (Iterable<?>) (value1_2)) {
                    list0.add(path3.getFileName().toString().substring(0, path3.getFileName().toString().length() - field1474.length()));
                }
            } catch (Exception exception6) {
            }
            list0.sort(String.CASE_INSENSITIVE_ORDER);
            return list0;
        }
    }

    private static void operation922(String text0_3) {
        try {
            Files.writeString(operation939(), text0_3, StandardCharsets.UTF_8);
        } catch (Exception exception2_2) {
        }
    }

    private static void operation923(String text0_4) {
        field1467 = operation942(text0_4);
        try {
            Files.writeString(operation939(), field1467, StandardCharsets.UTF_8);
        } catch (Exception exception2_3) {
        }
    }

    public static boolean operation924(String text0_5) {
        try {
            if (Files.deleteIfExists(operation945(text0_5))) {
                field1466++;
                return true;
            }
        } catch (Exception exception2_4) {
        }
        return false;
    }

    public static String operation925(String text0_6) {
        return operation942(text0_6);
    }

    public static void operation926(Path path0, String text1) {
        operation938(path0, text1, null, null);
    }

    private static String operation927() {
        JsonObject value0_5 = new JsonObject();
        for (Module module2 : ModuleManager.getModules()) {
            if (module2 != AutoDeliver.getInstance()) {
                JsonObject value3_2 = new JsonObject();
                value3_2.addProperty(TEXT_ENABLED, module2.isEnabled());
                value3_2.addProperty(TEXT_BIND, module2.getKeyCode());
                JsonObject value4 = new JsonObject();
                HashMap map5 = new HashMap();
                for (Setting set7 : module2.getSettings()) {
                    String text8 = operation935(map5, set7);
                    if (set7 != AutoRegister.getInstance().field4273) {
                        operation934(value4, text8, set7);
                    }
                }
                value3_2.add(TEXT_SETTINGS, value4);
                value0_5.add(module2.name, value3_2);
            }
        }
        value0_5.add(TEXT_AUTOBUY, operation944());
        value0_5.add(TEXT_DRAGGABLES, RecoveredType57.operation1276());
        return field1468.toJson(value0_5);
    }

    public static long operation928(String text0_7) {
        try {
            return Files.size(operation945(text0_7));
        } catch (Exception exception2_5) {
            return 0L;
        }
    }

    public static String operation930(String text0_8) {
        try {
            return field1465.format(Instant.ofEpochMilli(Files.getLastModifiedTime(operation945(text0_8)).toMillis()).atZone(ZoneId.systemDefault()).toLocalDate());
        } catch (Exception exception2_6) {
            return "";
        }
    }

    public static Keybind operation931(String text0_9) {
        if (!text0_9.contains(field1476)) {
            return Keybind.field11927;
        } else if (text0_9.startsWith(field1477)) {
            return Keybind.operation4003(Integer.parseInt(text0_9.substring(field1478.length())));
        } else {
            return text0_9.startsWith(field1479) ? Keybind.operation4001(Integer.parseInt(text0_9.substring(field1480.length()))) : Keybind.field11927;
        }
    }

    public static void operation933() {
        try {
            if (Files.exists(operation939())) {
                field1467 = operation942(Files.readString(operation939(), StandardCharsets.UTF_8).trim());
            }
        } catch (Exception exception6_2) {
        }
        if (field1467.isEmpty()) {
            field1467 = TEXT_DEFAULT;
        }
        if (!operation916(field1467)) {
            long longValue0 = 0L;
            for (String text3 : operation921()) {
                try {
                    if (Files.getLastModifiedTime(operation945(text3)).toMillis() > longValue0) {
                        longValue0 = Files.getLastModifiedTime(operation945(text3)).toMillis();
                        field1467 = text3;
                    }
                } catch (Exception exception5) {
                }
            }
        }
        operation937(field1467);
    }

    private static void operation934(JsonObject value0_3, String text1_2, Setting<?> set2) {
        if (set2 instanceof BooleanSetting value3_4) {
            value0_3.addProperty(text1_2, value3_4.isValueRestored1601());
        } else if (set2 instanceof ColorSetting value4_3) {
            value0_3.addProperty(text1_2, value4_3.getArgbRestored5027());
        } else if (set2 instanceof NumberSetting value5_2) {
            value0_3.addProperty(text1_2, value5_2.getValueRestored2131());
        } else if (set2 instanceof ModeSetting value6) {
            value0_3.addProperty(text1_2, value6.operation5073());
        } else if (set2 instanceof MultiSelectSetting value7) {
            JsonArray value10 = new JsonArray();
            for (String text12 : value7.operation3984()) {
                value10.add(text12);
            }
            value0_3.add(text1_2, value10);
        } else if (set2 instanceof KeybindSetting value8) {
            value0_3.addProperty(text1_2, value8.getField4981().getField11928().name() + ":" + value8.getField4981().getField11929());
        } else if (set2 instanceof TextSetting value9) {
            value0_3.addProperty(text1_2, value9.getValueRestored5059());
        }
    }

    private static String operation935(HashMap<String, Integer> map0, Setting<?> set1) {
        return map0.merge(set1.name, 1, Integer::sum) == 1 ? set1.name : set1.name + "#" + map0.get(set1.name);
    }

    public static boolean operation937(String text0_10) {
        if (!operation916(text0_10)) {
            return false;
        } else {
            try {
                JsonObject value1_3 = JsonParser.parseString(Files.readString(operation945(text0_10), StandardCharsets.UTF_8)).getAsJsonObject();
                for (String text3_2 : value1_3.keySet()) {
                    Module module4 = ModuleManager.findByName(text3_2);
                    if (module4 != null && module4 != AutoDeliver.getInstance() && value1_3.get(text3_2).isJsonObject()) {
                        JsonObject value5 = value1_3.getAsJsonObject(text3_2);
                        if (value5.has(TEXT_BIND_2)) {
                            module4.withKeyCode(value5.get(TEXT_BIND_3).getAsInt());
                        }
                        if (value5.has(TEXT_SETTINGS_2) && value5.get(TEXT_SETTINGS_3).isJsonObject()) {
                            HashMap map6 = new HashMap();
                            for (Setting set8 : module4.getSettings()) {
                                String text9 = operation935(map6, set8);
                                if (set8 != AutoRegister.getInstance().field4273) {
                                    operation941(value5.getAsJsonObject(TEXT_SETTINGS_4), text9, set8);
                                }
                            }
                        }
                        if (value5.has(TEXT_ENABLED_2) && value5.get(TEXT_ENABLED_3).getAsBoolean() != module4.isEnabled()) {
                            module4.setEnabledWithCallbacks(value5.get(TEXT_ENABLED_4).getAsBoolean());
                        }
                    }
                }
                if (value1_3.has(TEXT_AUTOBUY_2) && value1_3.get(TEXT_AUTOBUY_3).isJsonObject()) {
                    operation919(value1_3.getAsJsonObject(TEXT_AUTOBUY_4));
                }
                if (value1_3.has(TEXT_DRAGGABLES_2) && value1_3.get(TEXT_DRAGGABLES_3).isJsonObject()) {
                    RecoveredType57.operation1292(value1_3.getAsJsonObject(TEXT_DRAGGABLES_4));
                }
                operation923(text0_10);
                return true;
            } catch (Exception exception10) {
                return false;
            }
        }
    }

    private static void operation938(Path path0_2, String text1_3, Runnable value2, Runnable value3) {
        field1470.put(path0_2, text1_3);
        field1471.execute(() -> {
            String text3x = field1470.remove(path0_2);
            if (text3x != null) {
                try {
                    Files.createDirectories(path0_2.getParent());
                    Files.writeString(path0_2, text3x, StandardCharsets.UTF_8);
                    if (value2 != null) {
                        value2.run();
                    }
                } catch (Exception exception5_2) {
                    if (value3 != null) {
                        value3.run();
                    }
                }
            }
        });
    }

    public static Path operation939() {
        return operation920().resolve(field1472);
    }

    private static void operation941(JsonObject value0_4, String text1_4, Setting<?> set2_2) {
        if (value0_4.has(text1_4)) {
            JsonElement value3_3 = value0_4.get(text1_4);
            if (set2_2 instanceof BooleanSetting value4_4) {
                value4_4.operation1602(value3_3.getAsBoolean());
            } else if (set2_2 instanceof ColorSetting value5_3) {
                value5_3.operation5030(value3_3.getAsInt());
            } else if (set2_2 instanceof NumberSetting value6_2) {
                value6_2.operation2114(value3_3.getAsFloat());
            } else if (set2_2 instanceof ModeSetting value7_2) {
                value7_2.operation5069(value3_3.getAsString());
            } else if (set2_2 instanceof MultiSelectSetting value8_2) {
                ArrayList list11 = new ArrayList();
                for (JsonElement value13 : value3_3.getAsJsonArray()) {
                    list11.add(value13.getAsString());
                }
                value8_2.operation3995((String[]) list11.toArray(new String[0]));
            } else if (set2_2 instanceof KeybindSetting value9_2) {
                value9_2.operation1979(operation931(value3_3.getAsString()));
            } else if (set2_2 instanceof TextSetting value10_2) {
                value10_2.operation5055(value3_3.getAsString());
            }
        }
    }

    private static String operation942(String text0_11) {
        return text0_11 == null ? "" : text0_11.replaceAll(field1481, "").trim();
    }

    public static int getField1466() {
        return field1466;
    }

    private static JsonObject operation944() {
        JsonObject value0_6 = new JsonObject();
        value0_6.addProperty(TEXT_SPEED, RecoveredType351.getInstance().field9489.getValueRestored2131());
        value0_6.addProperty(TEXT_BUYPERCENT, AutoBuy.getInstance().field12453.getValueRestored2131());
        value0_6.addProperty(TEXT_SELLPERCENT, AutoBuy.getInstance().field12454.getValueRestored2131());
        value0_6.addProperty(TEXT_BUYMAX, RecoveredType351.getInstance().field9490.getValueRestored5059());
        value0_6.addProperty(TEXT_SELLMIN, RecoveredType351.getInstance().field9491.getValueRestored5059());
        value0_6.addProperty(TEXT_DURABILITY, RecoveredType351.getInstance().field9492.getValueRestored5059());
        value0_6.addProperty(TEXT_TGTOKEN, RecoveredType351.getInstance().field9493.getValueRestored5059());
        value0_6.addProperty(TEXT_TGCHAT, RecoveredType351.getInstance().field9494.getValueRestored5059());
        JsonArray value1_4 = new JsonArray();
        for (String text3_3 : RecoveredType351.getInstance().field9495.keySet()) {
            JsonObject value4_2 = new JsonObject();
            value4_2.addProperty(TEXT_NAME, text3_3);
            value4_2.addProperty(TEXT_BUY, RecoveredType351.getInstance().field9495.get(text3_3).field9587.getValueRestored5059());
            value4_2.addProperty(TEXT_SELL, RecoveredType351.getInstance().field9495.get(text3_3).field9588.getValueRestored5059());
            value1_4.add(value4_2);
        }
        value0_6.add(TEXT_ITEMS, value1_4);
        return value0_6;
    }

    public static Path operation945(String text0_12) {
        return operation920().resolve(operation942(text0_12) + ".json");
    }
}
