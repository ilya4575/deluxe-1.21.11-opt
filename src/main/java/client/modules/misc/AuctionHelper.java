package client.modules.misc;

import client.events.RecoveredType145;
import client.events.RecoveredType154;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.MultiSelectSetting;
import client.settings.RecoveredType213;
import client.settings.NumberSetting;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.FlintAndSteelItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.nbt.NbtList;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

@ModuleInfo(name = "AuctionHelper", description = "Подсвечивает самые выгодные лоты на аукционе, фильтрует их по зачарованиям и ищет предмет из руки по бинду.", category = Category.MISC)
public final class AuctionHelper extends Module {

    private static AuctionHelper field10085;

    public BooleanSetting field10086;

    public NumberSetting field10087;

    public BooleanSetting field10088;

    public BooleanSetting field10089;

    public BooleanSetting field10090;

    public RecoveredType311 field10091;

    public NumberSetting field10092;

    public BooleanSetting field10093;

    public MultiSelectSetting field10094;

    public MultiSelectSetting field10095;

    public MultiSelectSetting field10096;

    public MultiSelectSetting field10097;

    public MultiSelectSetting field10098;

    public MultiSelectSetting field10099;

    public MultiSelectSetting field10100;

    public RecoveredType213 field10101;

    public KeybindSetting field10102;

    private final Pattern field10103;

    private static final Pattern field10104 = Pattern.compile(AuctionHelper.field10330);

    private static final Map<String, Identifier> field10105 = new HashMap<>();

    private static final int field10106 = 128;

    private static final long field10107 = 250L;

    private final LoreComponent[] field10108;

    private final int[] field10109;

    private ScreenHandler field10110;

    private ItemStack[] field10111;

    private int[] field10112;

    private long field10113;

    private List<AuctionHelper.NestedType490> field10114;

    private World field10115;

    private long field10116;

    private Optional<Integer> field10117;

    private boolean field10118;

    private final EventListener<RecoveredType145> field10119;

    private final EventListener<RecoveredType290> field10120;

    private final EventListener<RecoveredType154> field10121;

    private static final String field10122 = "(\\d+)\\*(\\d+)";

    private static final long field10123 = -1L;

    private static final String field10124 = "Калькулятор";

    private static final String field10125 = "Считает выражения вида 2*64 в отправляемых командах (/ah sell 12*12).";

    private static final String field10126 = "Прочность";

    private static final String field10127 = "Минимальная оставшаяся прочность лота.";

    private static final float field10128 = 100.0F;

    private static final String field10129 = "%";

    private static final float field10130 = 95.0F;

    private static final String field10131 = "Учитывать баланс";

    private static final String field10132 = "Не подсвечивает лоты дороже баланса.";

    private static final String field10133 = "Только зачарованные";

    private static final String field10134 = "Пропускает лоты без зачарований.";

    private static final String field10135 = "Фильтр количества";

    private static final String field10136 = "Отбирает лоты по размеру стака.";

    private static final String field10137 = "Режим количества";

    private static final String field10138 = "Точно ровно столько, Минимум не меньше.";

    private static final String field10139 = "Точно";

    private static final String field10140 = "Точно";

    private static final String field10141 = "Минимум";

    private static final String field10142 = "Размер стака";

    private static final String field10143 = "Сколько предметов должно быть в лоте.";

    private static final String field10144 = "Фильтры предметов";

    private static final String field10145 = "Требования к зачарованиям по типам предметов.";

    private static final String field10146 = "Броня";

    private static final String field10147 = "Каким требованиям должна отвечать броня.";

    private static final String field10148 = "Без шипов";

    private static final String field10149 = "Защита V";

    private static final String field10150 = "Прочность V";

    private static final String field10151 = "Починка";

    private static final String field10152 = "Починка II";

    private static final String field10153 = "Элитры";

    private static final String field10154 = "Каким требованиям должны отвечать элитры.";

    private static final String field10155 = "Прочность V";

    private static final String field10156 = "Починка";

    private static final String field10157 = "Мечи";

    private static final String field10158 = "Каким требованиям должны отвечать мечи.";

    private static final String field10159 = "С отдачей";

    private static final String field10160 = "Без отдачи";

    private static final String field10161 = "Острота";

    private static final String field10162 = "Прочность";

    private static final String field10163 = "Яд";

    private static final String field10164 = "Обнаружение";

    private static final String field10165 = "Окисление";

    private static final String field10166 = "Вампиризм";

    private static final String field10167 = "Кирки";

    private static final String field10168 = "Каким требованиям должны отвечать кирки.";

    private static final String field10169 = "Эффективность";

    private static final String field10170 = "Починка";

    private static final String field10171 = "Удача";

    private static final String field10172 = "Прочность";

    private static final String field10173 = "Шёлковое касание";

    private static final String field10174 = "Переплавка";

    private static final String field10175 = "Магнит";

    private static final String field10176 = "Бульдозер";

    private static final String field10177 = "Без тяжести";

    private static final String field10178 = "Топоры";

    private static final String field10179 = "Каким требованиям должны отвечать топоры.";

    private static final String field10180 = "Эффективность";

    private static final String field10181 = "Починка";

    private static final String field10182 = "Удача";

    private static final String field10183 = "Прочность";

    private static final String field10184 = "Магнит";

    private static final String field10185 = "Лесоруб";

    private static final String field10186 = "Пингер";

    private static final String field10187 = "Бульдозер";

    private static final String field10188 = "Лопаты";

    private static final String field10189 = "Каким требованиям должны отвечать лопаты.";

    private static final String field10190 = "Эффективность";

    private static final String field10191 = "Починка";

    private static final String field10192 = "Удача";

    private static final String field10193 = "Прочность";

    private static final String field10194 = "Магнит";

    private static final String field10195 = "Бульдозер";

    private static final String field10196 = "Исключения";

    private static final String field10197 = "Какие лоты не подсвечивать вовсе.";

    private static final String field10198 = "Стрелы";

    private static final String field10199 = "Пузырьки";

    private static final String field10200 = "Дыхание дракона";

    private static final String field10201 = "Броня";

    private static final String field10202 = "Элитры";

    private static final String field10203 = "Тотемы";

    private static final String field10204 = "Головы";

    private static final String field10205 = "Трезубцы";

    private static final String field10206 = "Луки";

    private static final String field10207 = "Арбалеты";

    private static final String field10208 = "Огниво";

    private static final String field10209 = "Конская броня";

    private static final String field10210 = "Мечи";

    private static final String field10211 = "Кирки";

    private static final String field10212 = "Топоры";

    private static final String field10213 = "Лопаты";

    private static final String field10214 = "Мотыги";

    private static final String field10215 = "Команда поиска";

    private static final String field10216 = "Команда, к которой допишется имя предмета из руки.";

    private static final String TEXT_AH_SEARCH = "ah search";

    private static final String field10217 = "Поиск с руки";

    private static final String field10218 = "Ищет предмет из главной руки на аукционе.";

    private static final String field10219 = "\"";

    private static final String field10220 = "\\\"";

    private static final String field10221 = "[★]";

    private static final String TEXT_FFF = "fff";

    private static final String TEXT_GGG = "ggg";

    private static final String TEXT_XXX = "xxx";

    private static final String field10222 = "123";

    private static final String TEXT_AH_SEARCH_2 = "ah search";

    private static final String field10223 = "/";

    private static final String field10224 = "1A0ꀄ";

    private static final String field10225 = "ꈁꀀꈂꌲꈂꀁ§0ꈃꄙ";

    private static final String field10226 = "漢:";

    private static final String field10227 = "аукцион";

    private static final String field10228 = "поиск:";

    private static final String field10229 = "п:";

    private static final String field10230 = "категория:";

    private static final String field10231 = "ранг";

    private static final String field10232 = "-";

    private static final String field10233 = "-";

    private static final String field10234 = "-";

    private static final String field10235 = "цена";

    private static final String field10236 = "монет";

    private static final String field10237 = "%,d";

    private static final String field10238 = "%,.2f";

    private static final String field10239 = "  ↳ ";

    private static final String field10240 = "за 1 шт: ";

    private static final String field10241 = "Товар не актуален";

    private static final float field10242 = 100.0F;

    private static final String field10243 = "Точно";

    private static final String field10244 = "Минимум";

    private static final String field10245 = "Стрелы";

    private static final String field10246 = "Пузырьки";

    private static final String field10247 = "Дыхание дракона";

    private static final String field10248 = "Броня";

    private static final String field10249 = "Без шипов";

    private static final String field10250 = "minecraft:thorns";

    private static final String field10251 = "Защита V";

    private static final String field10252 = "minecraft:protection";

    private static final String field10253 = "Прочность V";

    private static final String field10254 = "minecraft:unbreaking";

    private static final String field10255 = "Починка";

    private static final String field10256 = "minecraft:mending";

    private static final String field10257 = "Починка II";

    private static final String field10258 = "minecraft:mending";

    private static final String field10259 = "Элитры";

    private static final String field10260 = "Прочность V";

    private static final String field10261 = "minecraft:unbreaking";

    private static final String field10262 = "Починка";

    private static final String field10263 = "minecraft:mending";

    private static final String field10264 = "Тотемы";

    private static final String field10265 = "Головы";

    private static final String field10266 = "Трезубцы";

    private static final String field10267 = "Луки";

    private static final String field10268 = "Арбалеты";

    private static final String field10269 = "Огниво";

    private static final String field10270 = "Конская броня";

    private static final String TEXT_MINECRAFT = "minecraft";

    private static final String field10271 = "_horse_armor";

    private static final String field10272 = "Мечи";

    private static final String field10273 = "С отдачей";

    private static final String field10274 = "minecraft:knockback";

    private static final String field10275 = "Без отдачи";

    private static final String field10276 = "minecraft:knockback";

    private static final String field10277 = "Острота";

    private static final String field10278 = "minecraft:sharpness";

    private static final String field10279 = "Прочность";

    private static final String field10280 = "minecraft:unbreaking";

    private static final String field10281 = "Яд";

    private static final String TEXT_POISON = "poison";

    private static final String field10282 = "Обнаружение";

    private static final String TEXT_DETECTION = "detection";

    private static final String field10283 = "Окисление";

    private static final String TEXT_OXIDATION = "oxidation";

    private static final String field10284 = "Вампиризм";

    private static final String TEXT_VAMPIRISM = "vampirism";

    private static final String field10285 = "Кирки";

    private static final String field10286 = "Эффективность";

    private static final String field10287 = "minecraft:efficiency";

    private static final String field10288 = "Починка";

    private static final String field10289 = "minecraft:mending";

    private static final String field10290 = "Удача";

    private static final String field10291 = "minecraft:fortune";

    private static final String field10292 = "Прочность";

    private static final String field10293 = "minecraft:unbreaking";

    private static final String field10294 = "Шёлковое касание";

    private static final String field10295 = "minecraft:silk_touch";

    private static final String field10296 = "Переплавка";

    private static final String TEXT_SMELTING = "smelting";

    private static final String field10297 = "Магнит";

    private static final String TEXT_MAGNET = "magnet";

    private static final String field10298 = "Бульдозер";

    private static final String TEXT_BULDOZING = "buldozing";

    private static final String TEXT_MEGABULDOZING = "megabuldozing";

    private static final String field10299 = "Без тяжести";

    private static final String TEXT_HEAVY = "heavy";

    private static final String field10300 = "Топоры";

    private static final String field10301 = "Эффективность";

    private static final String field10302 = "minecraft:efficiency";

    private static final String field10303 = "Починка";

    private static final String field10304 = "minecraft:mending";

    private static final String field10305 = "Удача";

    private static final String field10306 = "minecraft:fortune";

    private static final String field10307 = "Прочность";

    private static final String field10308 = "minecraft:unbreaking";

    private static final String field10309 = "Магнит";

    private static final String TEXT_MAGNET_2 = "magnet";

    private static final String field10310 = "Лесоруб";

    private static final String TEXT_LUMBERJACK = "lumberjack";

    private static final String field10311 = "Пингер";

    private static final String TEXT_PINGER = "pinger";

    private static final String field10312 = "Бульдозер";

    private static final String TEXT_BULDOZING_2 = "buldozing";

    private static final String TEXT_MEGABULDOZING_2 = "megabuldozing";

    private static final String field10313 = "Лопаты";

    private static final String field10314 = "Эффективность";

    private static final String field10315 = "minecraft:efficiency";

    private static final String field10316 = "Починка";

    private static final String field10317 = "minecraft:mending";

    private static final String field10318 = "Удача";

    private static final String field10319 = "minecraft:fortune";

    private static final String field10320 = "Прочность";

    private static final String field10321 = "minecraft:unbreaking";

    private static final String field10322 = "Магнит";

    private static final String TEXT_MAGNET_3 = "magnet";

    private static final String field10323 = "Бульдозер";

    private static final String TEXT_BULDOZING_3 = "buldozing";

    private static final String TEXT_MEGABULDOZING_3 = "megabuldozing";

    private static final String field10324 = "Мотыги";

    private static final String TEXT_CUSTOM_ENCHANTMENTS = "custom-enchantments";

    private static final String TEXT_TYPE = "type";

    private static final String TEXT_LEVEL = "level";

    private static final String field10325 = "монет";

    private static final String field10326 = "баланс";

    private static final long field10327 = 250L;

    private static final int field10328 = -16711936;

    private static final int field10329 = -16711681;

    private static final String field10330 = "\\D";

    private void operation3472(DrawContext drawContext1, AuctionHelper.NestedType490 value2, int intValue3) {
        if (value2 != null) {
            drawContext1.fill(value2.slot().x, value2.slot().y, value2.slot().x + 16, value2.slot().y + 16, intValue3);
        }
    }

    public int operation3474(ItemStack itemStack1) {
        LoreComponent value2_2 = (LoreComponent) itemStack1.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT);
        int intValue3_2 = System.identityHashCode(value2_2) & 127;
        if (this.field10108[intValue3_2] == value2_2) {
            return this.field10109[intValue3_2];
        } else {
            Text value4 = this.operation3496(itemStack1);
            int intValue5 = value4 == null ? -1 : this.operation3501(value4.getString()).orElse(-1);
            this.field10108[intValue3_2] = value2_2;
            this.field10109[intValue3_2] = intValue5;
            return intValue5;
        }
    }

    private AuctionHelper() {
        this.field10103 = Pattern.compile(field10122);
        this.field10108 = new LoreComponent[128];
        this.field10109 = new int[128];
        this.field10111 = new ItemStack[0];
        this.field10112 = new int[0];
        this.field10114 = List.of();
        this.field10116 = field10123;
        this.field10117 = Optional.empty();
        this.field10119 = value1 -> {
            if (value1.operation1876() && this.field10086.isValueRestored1601() && value1.getField4685() instanceof CommandExecutionC2SPacket packet2) {
                String text4 = this.operation3488(packet2.command());
                if (!text4.equals(packet2.command())) {
                    value1.setField4685(new CommandExecutionC2SPacket(text4));
                }
            }
        };
        this.field10120 = value1_2 -> {
            boolean flag2 = this.field10102.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag2 && !this.field10118 && DELUXE_CLIENT.currentScreen == null) {
                this.operation3502();
            }
            this.field10118 = flag2;
        };
        this.field10121 = value1_3 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && value1_3.getField11346() instanceof GenericContainerScreen value2_5 && this.operation3475(value2_5.getTitle().getString())) {
                ScreenHandler value10 = value2_5.getScreenHandler();
                DefaultedList<Slot> list4 = value10.slots;
                long timestamp5 = System.currentTimeMillis();
                boolean flag7 = value10 != this.field10110 || list4.size() != this.field10111.length || timestamp5 - this.field10113 > field10327;
                for (int index8 = 0; index8 < list4.size() && !flag7; index8++) {
                    ItemStack itemStack9 = ((Slot) list4.get(index8)).getStack();
                    if (itemStack9 != this.field10111[index8] || itemStack9.getCount() != this.field10112[index8]) {
                        flag7 = true;
                    }
                }
                if (flag7) {
                    this.field10110 = value10;
                    this.field10111 = new ItemStack[list4.size()];
                    this.field10112 = new int[list4.size()];
                    for (int index11 = 0; index11 < list4.size(); index11++) {
                        this.field10111[index11] = ((Slot) list4.get(index11)).getStack();
                        this.field10112[index11] = this.field10111[index11].getCount();
                    }
                    this.field10113 = timestamp5;
                    Optional value12 = this.operation3483();
                    this.field10114 = list4.stream().filter(value1x -> value1x.hasStack() && this.operation3485(value1x.getStack())).map(value1x_2 -> new AuctionHelper.NestedType490(this.operation3474(value1x_2.getStack()), value1x_2)).filter(value2x -> value2x.price() >= 0 && (!this.field10088.isValueRestored1601() || value12.isEmpty() || value2x.price() <= (Integer) value12.get())).toList();
                }
                List<AuctionHelper.NestedType490> list13 = this.field10114;
                this.operation3472(value1_3.getField11347(), list13.stream().min(Comparator.comparingInt(AuctionHelper.NestedType490::price)).orElse(null), field10328);
                this.operation3472(value1_3.getField11347(), list13.stream().filter(value0 -> value0.slot().getStack().getCount() > 1).min(Comparator.comparingDouble(value0_2 -> (double) value0_2.price() / value0_2.slot().getStack().getCount())).orElse(null), field10329);
            }
        };
        this.field10086 = this.addSetting(new BooleanSetting(field10124, field10125, true));
        this.field10087 = this.addSetting(new NumberSetting(field10126, field10127).operation2122(0.0F, field10128).operation2121(1.0F).operation2118(field10129).operation2114(field10130));
        this.field10088 = this.addSetting(new BooleanSetting(field10131, field10132, true));
        this.field10089 = this.addSetting(new BooleanSetting(field10133, field10134, false));
        this.field10090 = this.addSetting(new BooleanSetting(field10135, field10136, false));
        this.field10091 = this.addSetting(new RecoveredType311(field10137, field10138, field10139, field10140, field10141));
        this.field10092 = this.addSetting(new NumberSetting(field10142, field10143).operation2124(1, 64).operation2114(1.0F));
        this.field10091.operation3277(() -> this.field10090.isValueRestored1601());
        this.field10092.operation3277(() -> this.field10090.isValueRestored1601());
        this.field10093 = this.addSetting(new BooleanSetting(field10144, field10145, false));
        this.field10094 = this.addSetting(new MultiSelectSetting(field10146, field10147).operation3987(field10148, field10149, field10150, field10151, field10152));
        this.field10095 = this.addSetting(new MultiSelectSetting(field10153, field10154).operation3987(field10155, field10156));
        this.field10096 = this.addSetting(new MultiSelectSetting(field10157, field10158).operation3987(field10159, field10160, field10161, field10162, field10163, field10164, field10165, field10166));
        this.field10097 = this.addSetting(new MultiSelectSetting(field10167, field10168).operation3987(field10169, field10170, field10171, field10172, field10173, field10174, field10175, field10176, field10177));
        this.field10098 = this.addSetting(new MultiSelectSetting(field10178, field10179).operation3987(field10180, field10181, field10182, field10183, field10184, field10185, field10186, field10187));
        this.field10099 = this.addSetting(new MultiSelectSetting(field10188, field10189).operation3987(field10190, field10191, field10192, field10193, field10194, field10195));
        this.field10100 = this.addSetting(new MultiSelectSetting(field10196, field10197).operation3987(field10198, field10199, field10200, field10201, field10202, field10203, field10204, field10205, field10206, field10207, field10208, field10209, field10210, field10211, field10212, field10213, field10214));
        this.field10094.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10095.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10096.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10097.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10098.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10099.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10100.operation3277(() -> this.field10093.isValueRestored1601());
        this.field10101 = this.addSetting(new RecoveredType213(field10215, field10216, TEXT_AH_SEARCH, 50));
        this.field10102 = this.addSetting(new KeybindSetting(field10217, field10218));
    }

    public boolean operation3475(String text1) {
        return text1.contains(field10224) || text1.contains(field10225) || text1.toLowerCase().contains(field10226) || text1.toLowerCase().contains(field10227) || text1.toLowerCase().contains(field10228) || text1.toLowerCase().contains(field10229) || text1.toLowerCase().contains(field10230);
    }

    private boolean operation3477(ItemStack itemStack1_2) {
        return itemStack1_2.isIn(ItemTags.HEAD_ARMOR) || itemStack1_2.isIn(ItemTags.CHEST_ARMOR) || itemStack1_2.isIn(ItemTags.LEG_ARMOR) || itemStack1_2.isIn(ItemTags.FOOT_ARMOR);
    }

    private int operation3478(ItemStack itemStack1_3, String text2) {
        NbtList list3 = ((NbtComponent) itemStack1_3.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getListOrEmpty(TEXT_CUSTOM_ENCHANTMENTS);
        for (int index4 = 0; index4 < list3.size(); index4++) {
            if (list3.getCompoundOrEmpty(index4).getString(TEXT_TYPE, "").equals(text2)) {
                return list3.getCompoundOrEmpty(index4).getInt(TEXT_LEVEL, -1);
            }
        }
        return -1;
    }

    public int operation3481() {
        if (DELUXE_CLIENT.world != null && DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) != null) {
            for (ScoreboardEntry entry2 : DELUXE_CLIENT.world.getScoreboard().getScoreboardEntries(DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR))) {
                if (this.operation3489(Formatting.strip(Team.decorateName(DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(entry2.owner()), entry2.name()).getString())).contains(field10231)) {
                    for (int index3 = 0; index3 < AutoBuy.field12448.length; index3++) {
                        if (this.operation3489(Formatting.strip(Team.decorateName(DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(entry2.owner()), entry2.name()).getString())).contains(this.operation3489(AutoBuy.field12448[index3]))) {
                            return AutoBuy.field12449[index3];
                        }
                    }
                    return -1;
                }
            }
            return -1;
        } else {
            return -1;
        }
    }

    public Optional<Integer> operation3483() {
        if (DELUXE_CLIENT.world == this.field10115 && DELUXE_CLIENT.world.getTime() == this.field10116) {
            return this.field10117;
        } else {
            this.field10115 = DELUXE_CLIENT.world;
            this.field10116 = DELUXE_CLIENT.world.getTime();
            this.field10117 = this.operation3499();
            return this.field10117;
        }
    }

    public String operation3484() {
        return DELUXE_CLIENT.world != null && DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) != null && DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR).getDisplayName().getString().split(field10232).length >= 2 && !field10104.matcher(DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR).getDisplayName().getString().split(field10233)[1]).replaceAll("").isEmpty() ? "an" + field10104.matcher(DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR).getDisplayName().getString().split(field10234)[1]).replaceAll("") : null;
    }

    private boolean operation3485(ItemStack itemStack1_4) {
        if (itemStack1_4.isOf(Items.GRAY_DYE) && itemStack1_4.getName().getString().contains(field10241)) {
            return false;
        } else if (itemStack1_4.isDamageable() && (float) (itemStack1_4.getMaxDamage() - itemStack1_4.getDamage()) / itemStack1_4.getMaxDamage() < this.field10087.getValueRestored2131() / field10242) {
            return false;
        } else if (this.field10089.isValueRestored1601() && ((ItemEnchantmentsComponent) itemStack1_4.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).isEmpty()) {
            return false;
        } else {
            if (this.field10090.isValueRestored1601()) {
                if (this.field10091.operation5067(field10243) && itemStack1_4.getCount() != this.field10092.operation2119()) {
                    return false;
                }
                if (this.field10091.operation5067(field10244) && itemStack1_4.getCount() < this.field10092.operation2119()) {
                    return false;
                }
            }
            if (!this.field10093.isValueRestored1601()) {
                return true;
            } else {
                Item value2_3 = itemStack1_4.getItem();
                if (this.field10100.operation3993(field10245) && value2_3 instanceof ArrowItem) {
                    return false;
                } else if (this.field10100.operation3993(field10246) && itemStack1_4.isOf(Items.GLASS_BOTTLE)) {
                    return false;
                } else if (this.field10100.operation3993(field10247) && itemStack1_4.isOf(Items.DRAGON_BREATH)) {
                    return false;
                } else {
                    if (this.operation3477(itemStack1_4)) {
                        if (this.field10100.operation3993(field10248)) {
                            return false;
                        }
                        if (this.field10094.operation3993(field10249) && this.operation3497(itemStack1_4, field10250) != -1) {
                            return false;
                        }
                        if (this.field10094.operation3993(field10251) && this.operation3497(itemStack1_4, field10252) < 5) {
                            return false;
                        }
                        if (this.field10094.operation3993(field10253) && this.operation3497(itemStack1_4, field10254) < 5) {
                            return false;
                        }
                        if (this.field10094.operation3993(field10255) && this.operation3497(itemStack1_4, field10256) == -1) {
                            return false;
                        }
                        if (this.field10094.operation3993(field10257) && this.operation3497(itemStack1_4, field10258) < 2) {
                            return false;
                        }
                    }
                    if (itemStack1_4.isOf(Items.ELYTRA)) {
                        if (this.field10100.operation3993(field10259)) {
                            return false;
                        }
                        if (this.field10095.operation3993(field10260) && this.operation3497(itemStack1_4, field10261) < 5) {
                            return false;
                        }
                        if (this.field10095.operation3993(field10262) && this.operation3497(itemStack1_4, field10263) == -1) {
                            return false;
                        }
                    }
                    if (this.field10100.operation3993(field10264) && itemStack1_4.isOf(Items.TOTEM_OF_UNDYING)) {
                        return false;
                    } else if (this.field10100.operation3993(field10265) && itemStack1_4.isOf(Items.PLAYER_HEAD)) {
                        return false;
                    } else if (this.field10100.operation3993(field10266) && value2_3 instanceof TridentItem) {
                        return false;
                    } else if (this.field10100.operation3993(field10267) && value2_3 instanceof BowItem) {
                        return false;
                    } else if (this.field10100.operation3993(field10268) && value2_3 instanceof CrossbowItem) {
                        return false;
                    } else if (this.field10100.operation3993(field10269) && value2_3 instanceof FlintAndSteelItem) {
                        return false;
                    } else if (this.field10100.operation3993(field10270) && TEXT_MINECRAFT.equals(Registries.ITEM.getId(value2_3).getNamespace()) && Registries.ITEM.getId(value2_3).getPath().endsWith(field10271)) {
                        return false;
                    } else {
                        if (itemStack1_4.isIn(ItemTags.SWORDS)) {
                            if (this.field10100.operation3993(field10272)) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10273) && this.operation3497(itemStack1_4, field10274) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10275) && this.operation3497(itemStack1_4, field10276) != -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10277) && this.operation3497(itemStack1_4, field10278) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10279) && this.operation3497(itemStack1_4, field10280) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10281) && this.operation3478(itemStack1_4, TEXT_POISON) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10282) && this.operation3478(itemStack1_4, TEXT_DETECTION) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10283) && this.operation3478(itemStack1_4, TEXT_OXIDATION) == -1) {
                                return false;
                            }
                            if (this.field10096.operation3993(field10284) && this.operation3478(itemStack1_4, TEXT_VAMPIRISM) == -1) {
                                return false;
                            }
                        }
                        if (itemStack1_4.isIn(ItemTags.PICKAXES)) {
                            if (this.field10100.operation3993(field10285)) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10286) && this.operation3497(itemStack1_4, field10287) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10288) && this.operation3497(itemStack1_4, field10289) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10290) && this.operation3497(itemStack1_4, field10291) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10292) && this.operation3497(itemStack1_4, field10293) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10294) && this.operation3497(itemStack1_4, field10295) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10296) && this.operation3478(itemStack1_4, TEXT_SMELTING) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10297) && this.operation3478(itemStack1_4, TEXT_MAGNET) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10298) && this.operation3478(itemStack1_4, TEXT_BULDOZING) == -1 && this.operation3478(itemStack1_4, TEXT_MEGABULDOZING) == -1) {
                                return false;
                            }
                            if (this.field10097.operation3993(field10299) && this.operation3478(itemStack1_4, TEXT_HEAVY) != -1) {
                                return false;
                            }
                        }
                        if (itemStack1_4.isIn(ItemTags.AXES)) {
                            if (this.field10100.operation3993(field10300)) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10301) && this.operation3497(itemStack1_4, field10302) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10303) && this.operation3497(itemStack1_4, field10304) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10305) && this.operation3497(itemStack1_4, field10306) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10307) && this.operation3497(itemStack1_4, field10308) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10309) && this.operation3478(itemStack1_4, TEXT_MAGNET_2) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10310) && this.operation3478(itemStack1_4, TEXT_LUMBERJACK) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10311) && this.operation3478(itemStack1_4, TEXT_PINGER) == -1) {
                                return false;
                            }
                            if (this.field10098.operation3993(field10312) && this.operation3478(itemStack1_4, TEXT_BULDOZING_2) == -1 && this.operation3478(itemStack1_4, TEXT_MEGABULDOZING_2) == -1) {
                                return false;
                            }
                        }
                        if (itemStack1_4.isIn(ItemTags.SHOVELS)) {
                            if (this.field10100.operation3993(field10313)) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10314) && this.operation3497(itemStack1_4, field10315) == -1) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10316) && this.operation3497(itemStack1_4, field10317) == -1) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10318) && this.operation3497(itemStack1_4, field10319) == -1) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10320) && this.operation3497(itemStack1_4, field10321) == -1) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10322) && this.operation3478(itemStack1_4, TEXT_MAGNET_3) == -1) {
                                return false;
                            }
                            if (this.field10099.operation3993(field10323) && this.operation3478(itemStack1_4, TEXT_BULDOZING_3) == -1 && this.operation3478(itemStack1_4, TEXT_MEGABULDOZING_3) == -1) {
                                return false;
                            }
                        }
                        return !itemStack1_4.isIn(ItemTags.HOES) || !this.field10100.operation3993(field10324);
                    }
                }
            }
        }
    }

    private String operation3488(String text1_2) {
        Matcher value2_4 = this.field10103.matcher(text1_2);
        StringBuilder text3 = new StringBuilder();
        while (value2_4.find()) {
            try {
                value2_4.appendReplacement(text3, String.valueOf(Long.parseLong(value2_4.group(1)) * Long.parseLong(value2_4.group(2))));
            } catch (NumberFormatException exception5) {
                value2_4.appendReplacement(text3, value2_4.group(0));
            }
        }
        value2_4.appendTail(text3);
        return text3.toString();
    }

    public String operation3489(String text1_3) {
        return text1_3.toLowerCase(Locale.ROOT).replace('o', 'о').replace('e', 'е').replace('a', 'а').replace('c', 'с');
    }

    private TextColor operation3495(Text value1_4) {
        TextColor color2 = null;
        for (Text value4_2 : value1_4.withoutStyle()) {
            if (value4_2.getStyle().getColor() != null && !value4_2.getString().isBlank()) {
                color2 = value4_2.getStyle().getColor();
            }
        }
        return color2 == null ? TextColor.fromFormatting(Formatting.GREEN) : color2;
    }

    private Text operation3496(ItemStack itemStack1_5) {
        for (Text value3 : ((LoreComponent) itemStack1_5.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
            String text4_2 = this.operation3489(value3.getString());
            if (text4_2.contains(field10235) || text4_2.contains(field10236)) {
                return value3;
            }
        }
        return null;
    }

    private int operation3497(ItemStack itemStack1_6, String text2_2) {
        for (Entry entry4 : ((ItemEnchantmentsComponent) itemStack1_6.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).getEnchantmentEntries()) {
            if (((RegistryEntry) entry4.getKey()).matchesId(field10105.computeIfAbsent(text2_2, Identifier::of))) {
                return entry4.getIntValue();
            }
        }
        return -1;
    }

    private Optional<Integer> operation3499() {
        return this.operation3511(DELUXE_CLIENT.world.getScoreboard());
    }

    private Optional<Integer> operation3501(String text1_4) {
        String text2_3 = field10104.matcher(text1_4).replaceAll("");
        return !text2_3.isEmpty() && text2_3.length() <= 9 ? Optional.of(Integer.parseInt(text2_3)) : Optional.empty();
    }

    public void operation3502() {
        if (DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.getMainHandStack().isEmpty()) {
            String text1_5 = Formatting.strip(DELUXE_CLIENT.player.getMainHandStack().getName().getString().trim().replace(field10219, field10220)).replace(field10221, "").replace(TEXT_FFF, "").replace(TEXT_GGG, "").replace(TEXT_XXX, "").replace(field10222, "").trim();
            if (!text1_5.isEmpty()) {
                String text2_4 = this.field10101.getValueRestored5059().isBlank() ? TEXT_AH_SEARCH_2 : this.field10101.getValueRestored5059().stripLeading();
                DELUXE_CLIENT.player.networkHandler.sendChatCommand((text2_4.startsWith(field10223) ? text2_4.substring(1) : text2_4) + " " + text1_5);
            }
        }
    }

    public static AuctionHelper getInstance() {
        if (field10085 == null) {
            field10085 = new AuctionHelper();
        }
        return field10085;
    }

    public List<Text> operation3509(List<Text> list1, ItemStack itemStack2) {
        Text value3_2 = this.operation3496(itemStack2);
        int intValue4 = this.operation3474(itemStack2);
        if (this.isEnabled() && value3_2 != null && intValue4 >= 0) {
            int intValue5_2 = -1;
            for (int index6 = 0; index6 < list1.size() && intValue5_2 < 0; index6++) {
                if (((Text) list1.get(index6)).getString().equals(value3_2.getString())) {
                    intValue5_2 = index6;
                }
            }
            if (intValue5_2 < 0) {
                return list1;
            } else {
                double doubleValue11 = (double) intValue4 / Math.max(1, itemStack2.getCount());
                String text8 = doubleValue11 == Math.floor(doubleValue11) ? String.format(Locale.US, field10237, (long) doubleValue11) : String.format(Locale.US, field10238, doubleValue11);
                ArrayList list9 = new ArrayList(list1);
                Style value10_2 = Style.EMPTY.withColor(this.operation3495(value3_2));
                list9.add(intValue5_2 + 1, Text.literal(field10239).fillStyle(value10_2).append(Text.literal(field10240).formatted(Formatting.GRAY)).append(Text.literal("$" + text8).fillStyle(value10_2)));
                return list9;
            }
        } else {
            return list1;
        }
    }

    public Optional<Integer> operation3511(Scoreboard value1_5) {
        return value1_5.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) == null ? Optional.empty() : value1_5.getScoreboardEntries(value1_5.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR)).stream().filter(value0_3 -> !value0_3.hidden()).map(value1x_3 -> Team.decorateName(value1_5.getScoreHolderTeam(value1x_3.owner()), value1x_3.name()).getString()).map(this::operation3489).filter(value0_4 -> value0_4.contains(field10325) || value0_4.contains(field10326)).map(this::operation3501).flatMap(Optional::stream).findFirst();
    }

    private record NestedType490(int price, Slot slot) {
    }
}
