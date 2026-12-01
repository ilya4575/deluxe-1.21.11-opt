package client.utils;

import client.modules.player.ServerHelper;
import client.settings.KeybindSetting;
import client.settings.TextSetting;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class RecoveredType104 implements MinecraftAccess {

    private static RecoveredType104 field10669;

    public TextSetting field10670;

    public TextSetting field10671;

    public KeybindSetting field10672;

    public ItemStack[] field10673;

    public String[] field10674;

    public int field10675;

    public ArrayList<RecoveredType104.NestedType497> field10676;

    public RecoveredType14 field10677;

    public RecoveredType14 field10678;

    public float[] field10679;

    public float[] field10680;

    private static final String field10681 = "Имя пресета";

    private static final String field10682 = "Уникальное имя данного пресета";

    private static final String field10683 = "Введите текст...";

    private static final String field10684 = "Поиск";

    private static final String field10685 = "Поиск";

    private static final String field10686 = "Горячая клавиша";

    private static final String field10687 = "Зелье выбрасываются при нажатии бинда";

    private static final int field10688 = -16777216;

    private static final String field10689 = "прыгуч";

    private static final int field10690 = -131196;

    private static final String TEXT_SPLASH = "splash";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_ACTIVE = "active";

    private static final String TEXT_KEY = "key";

    private static final String TEXT_KIND = "kind";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_POTIONS = "potions";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_POTIONCOMBINER_JSON = "potioncombiner.json";

    private static final String TEXT_DELUXE_3 = "deluxe";

    private static final String TEXT_POTIONCOMBINER_JSON_2 = "potioncombiner.json";

    private static final String TEXT_DELUXE_4 = "deluxe";

    private static final String TEXT_POTIONCOMBINER_JSON_3 = "potioncombiner.json";

    private static final String TEXT_NAME_3 = "name";

    private static final String TEXT_ACTIVE_2 = "active";

    private static final String TEXT_KEY_2 = "key";

    private static final String TEXT_POTIONS_2 = "potions";

    private static final String TEXT_KIND_2 = "kind";

    private static final String TEXT_NAME_4 = "name";

    public void operation3631() {
        JsonArray value1 = new JsonArray();
        for (RecoveredType104.NestedType497 value3 : this.field10676) {
            JsonObject value4 = new JsonObject();
            value4.addProperty(TEXT_NAME, value3.field10691);
            value4.addProperty(TEXT_ACTIVE, value3.field10692);
            value4.addProperty(TEXT_KEY, value3.field10693.operation1985());
            JsonArray value5 = new JsonArray();
            for (RecoveredType104.NestedType498 value7 : value3.field10694) {
                JsonObject value8 = new JsonObject();
                value8.addProperty(TEXT_KIND, value7.field10698);
                value8.addProperty(TEXT_NAME_2, value7.field10699);
                value5.add(value8);
            }
            value4.add(TEXT_POTIONS, value5);
            value1.add(value4);
        }
        try {
            Files.createDirectories(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE));
            Files.writeString(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_2).resolve(TEXT_POTIONCOMBINER_JSON), new GsonBuilder().setPrettyPrinting().create().toJson(value1));
        } catch (Exception exception9) {
        }
    }

    public static RecoveredType104 getInstance() {
        if (field10669 == null) {
            field10669 = new RecoveredType104();
        }
        return field10669;
    }

    public void operation3633() {
        RecoveredType104.NestedType497 value1_2 = new RecoveredType104.NestedType497();
        value1_2.field10691 = this.field10670.getValueRestored5059().trim().isEmpty() ? "Прес " + (this.field10676.size() + 1) : this.field10670.getValueRestored5059().trim().substring(0, Math.min(7, this.field10670.getValueRestored5059().trim().length()));
        value1_2.field10693.operation1979(this.field10672.getField4981());
        for (String text5 : this.field10674) {
            if (text5 != null) {
                value1_2.field10694.add(new RecoveredType104.NestedType498(TEXT_SPLASH, text5));
            }
        }
        if (!value1_2.field10694.isEmpty()) {
            this.field10676.add(value1_2);
            this.field10670.operation5055("");
            this.field10672.operation1979(null);
            for (int index6 = 0; index6 < 6; index6++) {
                this.field10673[index6] = ItemStack.EMPTY;
            }
            for (int index7 = 0; index7 < 6; index7++) {
                this.field10674[index7] = null;
            }
            this.operation3631();
        }
    }

    public ArrayList<ServerHelper.NestedType539> operation3634() {
        ArrayList list1 = new ArrayList();
        for (ServerHelper.NestedType539 value3_2 : ServerHelper.getInstance().getField12059()) {
            if (value3_2.getField12194() == null && (this.field10671.getValueRestored5059().trim().isEmpty() || value3_2.getField12195().name.toLowerCase(Locale.ROOT).contains(this.field10671.getValueRestored5059().toLowerCase(Locale.ROOT).trim()))) {
                list1.add(value3_2);
            }
        }
        return list1;
    }

    private RecoveredType104() {
        this.field10670 = (new TextSetting(field10681, field10682, "", 7) {
        }).operation5051(field10683);
        this.field10671 = new TextSetting(field10684, "").operation5051(field10685);
        this.field10672 = new KeybindSetting(field10686, field10687);
        this.field10673 = new ItemStack[] { ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY };
        this.field10674 = new String[6];
        this.field10675 = -1;
        this.field10676 = new ArrayList<>();
        this.field10677 = new RecoveredType14();
        this.field10678 = new RecoveredType14();
        this.operation3635();
    }

    private void operation3635() {
        try {
            if (!Files.exists(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_3).resolve(TEXT_POTIONCOMBINER_JSON_2))) {
                return;
            }
            for (JsonElement value2 : JsonParser.parseString(Files.readString(FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_4).resolve(TEXT_POTIONCOMBINER_JSON_3))).getAsJsonArray()) {
                RecoveredType104.NestedType497 value3_3 = new RecoveredType104.NestedType497();
                value3_3.field10691 = value2.getAsJsonObject().get(TEXT_NAME_3).getAsString();
                value3_3.field10692 = value2.getAsJsonObject().get(TEXT_ACTIVE_2).getAsBoolean();
                value3_3.field10693.operation1980(value2.getAsJsonObject().get(TEXT_KEY_2).getAsInt());
                for (JsonElement value5_2 : value2.getAsJsonObject().getAsJsonArray(TEXT_POTIONS_2)) {
                    value3_3.field10694.add(new RecoveredType104.NestedType498(value5_2.getAsJsonObject().get(TEXT_KIND_2).getAsString(), value5_2.getAsJsonObject().get(TEXT_NAME_4).getAsString()));
                }
                this.field10676.add(value3_3);
            }
        } catch (Exception exception6) {
        }
    }

    public int operation3636() {
        for (int index1 = 0; index1 < 6; index1++) {
            if (this.field10673[index1].isEmpty()) {
                return index1;
            }
        }
        return -1;
    }

    public static ItemStack operation3637(String text0) {
        ItemStack itemStack1 = new ItemStack(Items.SPLASH_POTION);
        if (RecoveredType19.operation715(text0) != null) {
            itemStack1.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(RecoveredType19.operation715(text0).getField731() | field10688), List.of(), Optional.empty()));
        } else if (text0.toLowerCase(Locale.ROOT).contains(field10689)) {
            itemStack1.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(field10690), List.of(), Optional.empty()));
        }
        return itemStack1;
    }

    public void operation3638(int intValue1, String text2) {
        if (intValue1 >= 0 && intValue1 < 6) {
            this.field10673[intValue1] = operation3637(text2);
            this.field10674[intValue1] = text2;
            this.field10675 = -1;
            this.field10671.operation5055("");
        }
    }

    public static final class NestedType497 {

        public String field10691 = "";

        public boolean field10692 = true;

        public KeybindSetting field10693;

        public ArrayList<RecoveredType104.NestedType498> field10694;

        public boolean field10695;

        private static final String field10696 = "Горячая клавиша";

        private static final String field10697 = "Зелье выбрасываются при нажатии бинда";

        public NestedType497() {
            this.field10693 = new KeybindSetting(field10696, field10697);
            this.field10694 = new ArrayList<>();
        }
    }

    public static final class NestedType498 {

        public String field10698;

        public String field10699;

        private static final String TEXT_SPLASH = "splash";

        private static final String TEXT_LINGERING = "lingering";

        private static final String TEXT_POTION = "potion";

        NestedType498(String text1, String text2_2) {
            this.field10698 = text1;
            this.field10699 = text2_2;
        }

        public static String operation3639(ItemStack itemStack0) {
            return itemStack0.isOf(Items.SPLASH_POTION) ? TEXT_SPLASH : (itemStack0.isOf(Items.LINGERING_POTION) ? TEXT_LINGERING : TEXT_POTION);
        }

        public ItemStack operation3640() {
            return RecoveredType104.operation3637(this.field10699);
        }
    }
}
