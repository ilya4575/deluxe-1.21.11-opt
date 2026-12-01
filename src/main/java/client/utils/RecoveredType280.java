package client.utils;

import client.settings.TextSetting;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class RecoveredType280 implements MinecraftAccess {

    private static RecoveredType280 field7478;

    public ArrayList<RecoveredType280.NestedType599> field7479 = new ArrayList<>();

    public ArrayList<RecoveredType280.NestedType600> field7480 = new ArrayList<>();

    public TextSetting field7481;

    public RecoveredType14 field7482;

    public float[] field7483;

    public int field7484;

    public RecoveredType351.NestedType638 field7485;

    public RecoveredType14 field7486;

    public float[] field7487;

    public boolean field7488;

    public HashMap<Integer, ArrayList<String>> field7489;

    public int field7490;

    private static final String field7491 = "кровав";

    private static final int field7492 = 11534336;

    private static final String field7493 = "облед";

    private static final int field7494 = 8308963;

    private static final String field7495 = "мучител";

    private static final int field7496 = 9055202;

    private static final String field7497 = "регенерац";

    private static final int field7498 = 16019631;

    private static final String field7499 = "Исцел";

    private static final String field7500 = "Сила + Скорость";

    private static final String field7501 = "Имя пресета";

    private static final String field7502 = "Уникальное имя данного пресета";

    private static final String field7503 = "Введите текст...";

    private static final String field7504 = "Кол-во";

    private static final String field7505 = "1";

    private static final String field7506 = "Меч Крушителя";

    private static final String field7507 = "Булава Крушителя";

    private static final String field7508 = "Трезубец Крушителя";

    private static final String field7509 = "Шлем Крушителя";

    private static final String field7510 = "Нагрудник Крушителя";

    private static final String field7511 = "Поножи Крушителя";

    private static final String field7512 = "Ботинки Крушителя";

    private static final String field7513 = "Трапка";

    private static final String field7514 = "Явная пыль";

    private static final String field7515 = "Божья аура";

    private static final String field7516 = "Дезориентация";

    private static final String field7517 = "Заряд ветра";

    private static final String field7518 = "Пласт";

    private static final String field7519 = "Огненный шар";

    private static final String TEXT_EFFECT_ITEM_SMERCH = "effect-item-smerch";

    private static final String field7520 = "Снежок заморозка";

    private static final String field7521 = "Перка";

    private static final String field7522 = "Тотем бессмертия";

    private static final String field7523 = "Арбалет Крушителя";

    private static final String field7524 = "Золотое яблоко";

    private static final String field7525 = "Зачарованное золотое яблоко";

    private static final String field7526 = "Золотая морковь";

    private static final String field7527 = "Хорус";

    private static final String field7528 = "Элитры";

    private static final String field7529 = "Фейерверк";

    private static final String field7530 = "Хлопушка";

    private static final String field7531 = "Святая вода";

    private static final String field7532 = "Зелье Гнева";

    private static final String field7533 = "Зелье Палладина";

    private static final String field7534 = "Зелье Ассасина";

    private static final String field7535 = "Зелье Радиации";

    private static final String field7536 = "Снотворное";

    private static final String field7537 = "Исцел";

    private static final String field7538 = "Исцел";

    private static final String field7539 = "Исцел";

    private static final String field7540 = "Зелье регенерации";

    private static final String field7541 = "Сила + Скорость";

    private static final String field7542 = "Сила + Скорость";

    private static final String field7543 = "Сила + Скорость";

    private static final String field7544 = "Зелье силы";

    private static final String field7545 = "Кровавая стрела";

    private static final String field7546 = "Стрела обледенения";

    private static final String field7547 = "Мешок";

    private static final String field7548 = "Кирка Крушителя";

    private static final String field7549 = "Опыт";

    private static final String field7550 = "Сфера Афины";

    private static final String field7551 = "Сфера Хаоса";

    private static final String field7552 = "Сфера Сатира";

    private static final String field7553 = "Сфера Бестии";

    private static final String field7554 = "Сфера Ареса";

    private static final String field7555 = "Сфера Гидры";

    private static final String field7556 = "Сфера Икара";

    private static final String field7557 = "Сфера Титана";

    private static final String field7558 = "Сфера Эрида";

    private static final String field7559 = "Талисман Крушителя";

    private static final String field7560 = "Талисман Карателя";

    private static final String field7561 = "Талисман Раздора";

    private static final String field7562 = "Талисман Тирана";

    private static final String field7563 = "Талисман Ярости";

    private static final String field7564 = "Талисман Вихря";

    private static final String field7565 = "Талисман Мрака";

    private static final String field7566 = "Талисман Демона";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_ACTIVE = "active";

    private static final String TEXT_COUNT = "count";

    private static final String TEXT_PROT = "prot";

    private static final String TEXT_MENDING = "mending";

    private static final String TEXT_MENDING2 = "mending2";

    private static final String TEXT_STRIDER = "strider";

    private static final String TEXT_KNOCKBACK = "knockback";

    private static final String TEXT_SLOTS = "slots";

    private static final String TEXT_ROWS = "rows";

    private static final String TEXT_BUNDLES = "bundles";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_NAME_3 = "name";

    private static final String TEXT_COUNT_2 = "count";

    private static final String TEXT_SLOTS_2 = "slots";

    private static final String TEXT_ENTRIES = "entries";

    private static final String TEXT_BUNDLES_2 = "bundles";

    private static final String TEXT_PRESETS = "presets";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_COLLECTOR_JSON = "collector.json";

    private static final String TEXT_DELUXE_3 = "deluxe";

    private static final String TEXT_COLLECTOR_JSON_2 = "collector.json";

    private static final String TEXT_DELUXE_4 = "deluxe";

    private static final String TEXT_COLLECTOR_JSON_3 = "collector.json";

    private static final String TEXT_ROWS_2 = "rows";

    private static final String TEXT_NAME_4 = "name";

    private static final String TEXT_ACTIVE_2 = "active";

    private static final String TEXT_COUNT_3 = "count";

    private static final String TEXT_PROT_2 = "prot";

    private static final String TEXT_PROT_3 = "prot";

    private static final String field7567 = "Крушител";

    private static final String TEXT_MENDING_2 = "mending";

    private static final String TEXT_MENDING_3 = "mending";

    private static final String TEXT_MENDING2_2 = "mending2";

    private static final String TEXT_MENDING2_3 = "mending2";

    private static final String TEXT_STRIDER_2 = "strider";

    private static final String TEXT_STRIDER_3 = "strider";

    private static final String TEXT_KNOCKBACK_2 = "knockback";

    private static final String TEXT_KNOCKBACK_3 = "knockback";

    private static final String TEXT_SLOT = "slot";

    private static final String TEXT_SLOT_2 = "slot";

    private static final String TEXT_SLOT_3 = "slot";

    private static final String TEXT_SLOTS_3 = "slots";

    private static final String TEXT_SLOTS_4 = "slots";

    private static final String TEXT_BUNDLES_3 = "bundles";

    private static final String TEXT_BUNDLES_4 = "bundles";

    private static final String TEXT_PRESETS_2 = "presets";

    private static final String TEXT_NAME_5 = "name";

    private static final String TEXT_ENTRIES_2 = "entries";

    private static final String TEXT_NAME_6 = "name";

    private static final String TEXT_COUNT_4 = "count";

    private static final String TEXT_SLOT_4 = "slot";

    private static final String TEXT_SLOT_5 = "slot";

    private static final String TEXT_SLOT_6 = "slot";

    private static final String TEXT_SLOTS_5 = "slots";

    private static final String TEXT_SLOTS_6 = "slots";

    private static final String TEXT_BUNDLES_5 = "bundles";

    private static final String TEXT_BUNDLES_6 = "bundles";

    public static int operation2656(String text0) {
        if (RecoveredType19.operation715(text0) != null) {
            return RecoveredType19.operation715(text0).getField731();
        } else if (text0.toLowerCase(Locale.ROOT).contains(field7491)) {
            return field7492;
        } else if (text0.toLowerCase(Locale.ROOT).contains(field7493)) {
            return field7494;
        } else if (text0.toLowerCase(Locale.ROOT).contains(field7495)) {
            return field7496;
        } else {
            return text0.toLowerCase(Locale.ROOT).contains(field7497) ? field7498 : 0;
        }
    }

    public void operation2657(int intValue1) {
        for (RecoveredType280.NestedType599 value3 : this.field7479) {
            value3.field7581.remove(Integer.valueOf(intValue1));
        }
        this.field7489.remove(intValue1);
    }

    private RecoveredType280() {
        this.field7481 = new TextSetting(field7501, field7502).operation5051(field7503);
        this.field7482 = new RecoveredType14();
        this.field7484 = -1;
        this.field7485 = new RecoveredType351.NestedType638(field7504, field7505, 3);
        this.field7486 = new RecoveredType14();
        this.field7489 = new HashMap<>();
        this.field7490 = -1;
        RecoveredType237.operation4602();
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_SWORD, field7506, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.MACE, field7507, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.TRIDENT, field7508, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_HELMET, field7509, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_CHESTPLATE, field7510, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_LEGGINGS, field7511, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_BOOTS, field7512, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_SCRAP, field7513, 8, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SUGAR, field7514, 12, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.PHANTOM_MEMBRANE, field7515, 4, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.ENDER_EYE, field7516, 16, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.WIND_CHARGE, field7517, 32, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.DRIED_KELP, field7518, 16, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.FIRE_CHARGE, field7519, 1, true, false, TEXT_EFFECT_ITEM_SMERCH));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SNOWBALL, field7520, 4, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.ENDER_PEARL, field7521, 16, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.TOTEM_OF_UNDYING, field7522, 1, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.CROSSBOW, field7523, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.GOLDEN_APPLE, field7524, 16, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.ENCHANTED_GOLDEN_APPLE, field7525, 8, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.GOLDEN_CARROT, field7526, 64, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.CHORUS_FRUIT, field7527, 64, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.ELYTRA, field7528, 1, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.FIREWORK_ROCKET, field7529, 64, false, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7530, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7531, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7532, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7533, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7534, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7535, 1, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.SPLASH_POTION, field7536, 1, true, false));
        if (RecoveredType237.operation4615(field7537) != null) {
            this.field7479.add(new RecoveredType280.NestedType599(RecoveredType237.operation4615(field7538), 1, true, RecoveredType237.operation4615(field7539), field7540));
        }
        if (RecoveredType237.operation4615(field7541) != null) {
            this.field7479.add(new RecoveredType280.NestedType599(RecoveredType237.operation4615(field7542), 1, true, RecoveredType237.operation4615(field7543), field7544));
        }
        this.field7479.add(new RecoveredType280.NestedType599(Items.TIPPED_ARROW, field7545, 32, true, true));
        this.field7479.add(new RecoveredType280.NestedType599(Items.TIPPED_ARROW, field7546, 64, true, false));
        this.field7479.add(new RecoveredType280.NestedType599(Items.BUNDLE, field7547, 1, true, false));
        this.field7479.add(new RecoveredType280.NestedType599(Items.NETHERITE_PICKAXE, field7548, 1, true, false));
        this.field7479.add(new RecoveredType280.NestedType599(Items.EXPERIENCE_BOTTLE, field7549, 1, false, false));
        for (String text4 : new String[] { field7550, field7551, field7552, field7553, field7554, field7555, field7556, field7557, field7558, field7559, field7560, field7561, field7562, field7563, field7564, field7565, field7566 }) {
            if (RecoveredType237.operation4615(text4) != null) {
                this.field7479.add(new RecoveredType280.NestedType599(RecoveredType237.operation4615(text4), 1, false));
            }
        }
        this.operation2667();
    }

    public void operation2658() {
        JsonObject value1_10 = new JsonObject();
        JsonArray value2 = new JsonArray();
        for (RecoveredType280.NestedType599 value4_2 : this.field7479) {
            JsonObject value5 = new JsonObject();
            value5.addProperty(TEXT_NAME, value4_2.field7569);
            value5.addProperty(TEXT_ACTIVE, value4_2.field7572);
            value5.addProperty(TEXT_COUNT, value4_2.field7570);
            value5.addProperty(TEXT_PROT, value4_2.field7574);
            value5.addProperty(TEXT_MENDING, value4_2.field7575);
            value5.addProperty(TEXT_MENDING2, value4_2.field7576);
            value5.addProperty(TEXT_STRIDER, value4_2.field7577);
            value5.addProperty(TEXT_KNOCKBACK, value4_2.field7578);
            JsonArray value6 = new JsonArray();
            for (int index8 : value4_2.field7581) {
                value6.add(index8);
            }
            value5.add(TEXT_SLOTS, value6);
            value2.add(value5);
        }
        value1_10.add(TEXT_ROWS, value2);
        JsonObject value16 = new JsonObject();
        for (Entry entry19 : this.field7489.entrySet()) {
            JsonArray value21 = new JsonArray();
            for (String text25 : (Iterable<String>) (Iterable<?>) ((ArrayList) entry19.getValue())) {
                value21.add(text25);
            }
            value16.add(String.valueOf(entry19.getKey()), value21);
        }
        value1_10.add(TEXT_BUNDLES, value16);
        JsonArray value18 = new JsonArray();
        for (RecoveredType280.NestedType600 value22 : this.field7480) {
            JsonObject value24 = new JsonObject();
            value24.addProperty(TEXT_NAME_2, value22.field7586);
            JsonArray value26 = new JsonArray();
            for (int index9 = 0; index9 < value22.field7587.size(); index9++) {
                JsonObject value10 = new JsonObject();
                value10.addProperty(TEXT_NAME_3, value22.field7587.get(index9));
                value10.addProperty(TEXT_COUNT_2, value22.field7588.get(index9));
                JsonArray value11 = new JsonArray();
                if (value22.field7589.size() > index9) {
                    for (int index13 : value22.field7589.get(index9)) {
                        value11.add(index13);
                    }
                }
                value10.add(TEXT_SLOTS_2, value11);
                value26.add(value10);
            }
            value24.add(TEXT_ENTRIES, value26);
            JsonObject value27 = new JsonObject();
            for (Entry entry29 : value22.field7590.entrySet()) {
                JsonArray value30 = new JsonArray();
                for (String text14 : (Iterable<String>) (Iterable<?>) ((ArrayList) entry29.getValue())) {
                    value30.add(text14);
                }
                value27.add(String.valueOf(entry29.getKey()), value30);
            }
            value24.add(TEXT_BUNDLES_2, value27);
            value18.add(value24);
        }
        value1_10.add(TEXT_PRESETS, value18);
        try {
            Files.createDirectories(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE));
            Files.writeString(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_2).resolve(TEXT_COLLECTOR_JSON), new GsonBuilder().setPrettyPrinting().create().toJson(value1_10));
        } catch (Exception exception15) {
        }
    }

    public void operation2659(RecoveredType280.NestedType599 value1) {
        for (int index3 : value1.field7581) {
            this.field7489.remove(index3);
        }
        value1.field7581.clear();
        for (ArrayList list6 : this.field7489.values()) {
            for (int index4 = 0; index4 < list6.size(); index4++) {
                if (((String) list6.get(index4)).equals(value1.field7569)) {
                    list6.set(index4, "");
                }
            }
        }
    }

    public int operation2660(RecoveredType280.NestedType599 value1_2) {
        return value1_2.field7570 * value1_2.field7582 / this.operation2668(value1_2);
    }

    public void operation2661() {
        RecoveredType280.NestedType600 value1_11 = new RecoveredType280.NestedType600();
        value1_11.field7586 = this.field7481.getValueRestored5059().trim().isEmpty() ? "Config " + (this.field7480.size() + 1) : this.field7481.getValueRestored5059().trim();
        for (RecoveredType280.NestedType599 value3_2 : this.field7479) {
            if (value3_2.field7572) {
                value1_11.field7587.add(value3_2.field7569);
                value1_11.field7588.add(value3_2.field7570);
                value1_11.field7589.add(new ArrayList<>(value3_2.field7581));
            }
        }
        for (Entry entry5 : this.field7489.entrySet()) {
            if (this.operation2664((Integer) entry5.getKey()) != null && this.operation2664((Integer) entry5.getKey()).field7568 == Items.BUNDLE) {
                value1_11.field7590.put((Integer) entry5.getKey(), new ArrayList<>((Collection<? extends String>) entry5.getValue()));
            }
        }
        if (!value1_11.field7587.isEmpty()) {
            this.field7480.add(value1_11);
            this.field7481.operation5055("");
            this.operation2658();
        }
    }

    public int operation2662(RecoveredType280.NestedType599 value1_3) {
        int intValue2_3 = value1_3.field7581.size();
        for (Entry entry4 : this.field7489.entrySet()) {
            if (this.operation2664((Integer) entry4.getKey()) != null && this.operation2664((Integer) entry4.getKey()).field7568 == Items.BUNDLE) {
                for (String text6_2 : (Iterable<String>) (Iterable<?>) ((ArrayList) entry4.getValue())) {
                    if (text6_2.equals(value1_3.field7569)) {
                        intValue2_3++;
                    }
                }
            }
        }
        return intValue2_3;
    }

    public void operation2663(RecoveredType280.NestedType600 value1_4) {
        for (RecoveredType280.NestedType599 value3_3 : this.field7479) {
            value3_3.field7572 = value1_4.field7587.contains(value3_3.field7569);
            if (value3_3.field7572) {
                value3_3.field7570 = value1_4.field7588.get(value1_4.field7587.indexOf(value3_3.field7569));
            }
            value3_3.field7581 = value3_3.field7572 && value1_4.field7589.size() > value1_4.field7587.indexOf(value3_3.field7569) ? new ArrayList<>(value1_4.field7589.get(value1_4.field7587.indexOf(value3_3.field7569))) : new ArrayList<>();
        }
        this.field7489.clear();
        for (Entry entry5_2 : value1_4.field7590.entrySet()) {
            this.field7489.put((Integer) entry5_2.getKey(), new ArrayList<>((Collection<? extends String>) entry5_2.getValue()));
        }
        this.operation2658();
    }

    public RecoveredType280.NestedType599 operation2664(int intValue1_2) {
        for (RecoveredType280.NestedType599 value3_4 : this.field7479) {
            if (value3_4.field7572 && value3_4.field7581.contains(intValue1_2)) {
                return value3_4;
            }
        }
        return null;
    }

    public RecoveredType280.NestedType599 operation2665(String text1) {
        for (RecoveredType280.NestedType599 value3_5 : this.field7479) {
            if (value3_5.field7569.equals(text1)) {
                return value3_5;
            }
        }
        return null;
    }

    public static RecoveredType280 getInstance() {
        if (field7478 == null) {
            field7478 = new RecoveredType280();
        }
        return field7478;
    }

    private void operation2667() {
        try {
            if (!Files.exists(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_3).resolve(TEXT_COLLECTOR_JSON_2))) {
                return;
            }
            JsonObject value1_12 = JsonParser.parseString(Files.readString(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_4).resolve(TEXT_COLLECTOR_JSON_3))).getAsJsonObject();
            for (JsonElement value3_6 : value1_12.getAsJsonArray(TEXT_ROWS_2)) {
                for (RecoveredType280.NestedType599 value5_2 : this.field7479) {
                    if (value5_2.field7569.equals(value3_6.getAsJsonObject().get(TEXT_NAME_4).getAsString())) {
                        value5_2.field7572 = value3_6.getAsJsonObject().get(TEXT_ACTIVE_2).getAsBoolean();
                        value5_2.field7570 = value3_6.getAsJsonObject().get(TEXT_COUNT_3).getAsInt();
                        if (value3_6.getAsJsonObject().has(TEXT_PROT_2)) {
                            value5_2.field7574 = value3_6.getAsJsonObject().get(TEXT_PROT_3).getAsBoolean() && !value5_2.field7569.contains(field7567);
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_MENDING_2)) {
                            value5_2.field7575 = value3_6.getAsJsonObject().get(TEXT_MENDING_3).getAsBoolean();
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_MENDING2_2)) {
                            value5_2.field7576 = value3_6.getAsJsonObject().get(TEXT_MENDING2_3).getAsBoolean();
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_STRIDER_2)) {
                            value5_2.field7577 = value3_6.getAsJsonObject().get(TEXT_STRIDER_3).getAsInt();
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_KNOCKBACK_2)) {
                            value5_2.field7578 = value3_6.getAsJsonObject().get(TEXT_KNOCKBACK_3).getAsInt();
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_SLOT) && value3_6.getAsJsonObject().get(TEXT_SLOT_2).getAsInt() != -1) {
                            value5_2.field7581.add(value3_6.getAsJsonObject().get(TEXT_SLOT_3).getAsInt());
                        }
                        if (value3_6.getAsJsonObject().has(TEXT_SLOTS_3)) {
                            for (JsonElement value7 : value3_6.getAsJsonObject().getAsJsonArray(TEXT_SLOTS_4)) {
                                value5_2.field7581.add(value7.getAsInt());
                            }
                        }
                    }
                }
            }
            if (value1_12.has(TEXT_BUNDLES_3)) {
                for (Entry entry13 : value1_12.getAsJsonObject(TEXT_BUNDLES_4).entrySet()) {
                    ArrayList list15 = new ArrayList();
                    for (JsonElement value20 : ((JsonElement) entry13.getValue()).getAsJsonArray()) {
                        list15.add(value20.getAsString());
                    }
                    this.field7489.put(Integer.parseInt((String) entry13.getKey()), list15);
                }
            }
            for (JsonElement value14 : value1_12.getAsJsonArray(TEXT_PRESETS_2)) {
                RecoveredType280.NestedType600 value16_2 = new RecoveredType280.NestedType600();
                value16_2.field7586 = value14.getAsJsonObject().get(TEXT_NAME_5).getAsString();
                for (JsonElement value21_2 : value14.getAsJsonObject().getAsJsonArray(TEXT_ENTRIES_2)) {
                    value16_2.field7587.add(value21_2.getAsJsonObject().get(TEXT_NAME_6).getAsString());
                    value16_2.field7588.add(value21_2.getAsJsonObject().get(TEXT_COUNT_4).getAsInt());
                    ArrayList list23 = new ArrayList();
                    if (value21_2.getAsJsonObject().has(TEXT_SLOT_4) && value21_2.getAsJsonObject().get(TEXT_SLOT_5).getAsInt() != -1) {
                        list23.add(value21_2.getAsJsonObject().get(TEXT_SLOT_6).getAsInt());
                    }
                    if (value21_2.getAsJsonObject().has(TEXT_SLOTS_5)) {
                        for (JsonElement value9 : value21_2.getAsJsonObject().getAsJsonArray(TEXT_SLOTS_6)) {
                            list23.add(value9.getAsInt());
                        }
                    }
                    value16_2.field7589.add(list23);
                }
                if (value14.getAsJsonObject().has(TEXT_BUNDLES_5)) {
                    for (Entry entry22 : value14.getAsJsonObject().getAsJsonObject(TEXT_BUNDLES_6).entrySet()) {
                        ArrayList list24 = new ArrayList();
                        for (JsonElement value26_2 : ((JsonElement) entry22.getValue()).getAsJsonArray()) {
                            list24.add(value26_2.getAsString());
                        }
                        value16_2.field7590.put(Integer.parseInt((String) entry22.getKey()), list24);
                    }
                }
                this.field7480.add(value16_2);
            }
        } catch (Exception exception10) {
        }
    }

    public int operation2668(RecoveredType280.NestedType599 value1_5) {
        return Math.max(1, (int) Math.ceil((double) (value1_5.field7570 * value1_5.field7582) / (!value1_5.field7569.equals(field7499) && !value1_5.field7569.equals(field7500) ? Math.max(1, value1_5.field7573.getMaxCount()) : 64)));
    }

    public static final class NestedType599 {

        public Item field7568;

        public String field7569;

        public int field7570;

        public boolean field7571;

        public boolean field7572;

        public ItemStack field7573;

        public boolean field7574;

        public boolean field7575;

        public boolean field7576;

        public int field7577;

        public int field7578;

        public RecoveredType17 field7579;

        public String field7580;

        public ArrayList<Integer> field7581 = new ArrayList<>();

        public int field7582 = 1;

        public String field7583;

        private static final int field7584 = -16777216;

        private static final String TEXT_DELUXE = "deluxe";

        private static final String TEXT_DELUXE_2 = "deluxe";

        private static final String field7585 = "vanilla/potion";

        NestedType599(RecoveredType17 value1_6, int intValue2, boolean flag3, RecoveredType17 value4, String text5) {
            this(value1_6, intValue2, flag3);
            this.field7579 = value4;
            this.field7580 = text5;
            this.field7571 = false;
        }

        NestedType599(RecoveredType17 value1_7, int intValue2_2, boolean flag3_2) {
            this.field7568 = value1_7.displayStack().getItem();
            this.field7569 = value1_7.name();
            this.field7580 = value1_7.name();
            this.field7570 = intValue2_2;
            this.field7571 = true;
            this.field7572 = flag3_2;
            this.field7573 = value1_7.displayStack().copy();
            if (this.field7568 == Items.POTION) {
                this.field7573.set(DataComponentTypes.ITEM_MODEL, Identifier.of(TEXT_DELUXE_2, field7585));
            }
        }

        NestedType599(Item value1_8, String text2, int intValue3, boolean flag4, boolean flag5) {
            this.field7568 = value1_8;
            this.field7569 = text2;
            this.field7580 = text2;
            this.field7570 = intValue3;
            this.field7571 = flag4;
            this.field7572 = flag5;
            this.field7573 = new ItemStack(value1_8);
            if (RecoveredType280.operation2656(text2) != 0) {
                this.field7573.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(RecoveredType280.operation2656(text2) | field7584), List.of(), Optional.empty()));
            }
            if (value1_8 == Items.EXPERIENCE_BOTTLE) {
                this.field7582 = 64;
            }
            this.field7573.set(DataComponentTypes.ITEM_MODEL, Identifier.of(TEXT_DELUXE, "vanilla/" + Registries.ITEM.getId(value1_8).getPath()));
        }

        NestedType599(Item value1_9, String text2_2, int intValue3_2, boolean flag4_2, boolean flag5_2, String text6) {
            this(value1_9, text2_2, intValue3_2, flag4_2, flag5_2);
            this.field7583 = text6;
        }
    }

    public static final class NestedType600 {

        public String field7586 = "";

        public ArrayList<String> field7587 = new ArrayList<>();

        public ArrayList<Integer> field7588 = new ArrayList<>();

        public ArrayList<ArrayList<Integer>> field7589 = new ArrayList<>();

        public HashMap<Integer, ArrayList<String>> field7590 = new HashMap<>();
    }
}
