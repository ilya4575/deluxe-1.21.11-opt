package client.modules.player;

import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.movement.ScreenWalk;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType311;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.RecoveredType127;
import client.utils.EventListener;
import client.utils.RecoveredType166;
import client.utils.RecoveredType171;
import client.utils.RecoveredType230;
import client.utils.RecoveredType239;
import client.utils.RecoveredType267;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import client.utils.RecoveredType330;
import client.utils.RecoveredType70;
import client.utils.RecoveredType79;
import client.utils.RecoveredType95;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;

@ModuleInfo(name = "ServerHelper", description = "Бинды предметов для SpookyTime, FunTime и HolyWorld.", category = Category.PLAYER)
public final class ServerHelper extends Module {

    private static ServerHelper field12048;

    public RecoveredType311 field12049;

    public BooleanSetting field12050;

    public RecoveredType197 field12051;

    public BooleanSetting field12052;

    public BooleanSetting field12053;

    public BooleanSetting field12054;

    private static final Pattern field12055 = Pattern.compile(ServerHelper.field12190);

    private static final Pattern field12056 = Pattern.compile(ServerHelper.field12191);

    private static final Pattern field12057 = Pattern.compile(ServerHelper.field12192);

    private static final Pattern field12058 = Pattern.compile(ServerHelper.field12193);

    private final ArrayList<ServerHelper.NestedType539> field12059 = new ArrayList<>();

    private long field12060;

    private long field12061;

    private final EventListener<RecoveredType290> field12062 = value1 -> this.operation4064();

    private final EventListener<RecoveredType202> field12063 = value1_2 -> this.operation4064();

    private final EventListener<RecoveredType145> field12064 = value1_3 -> {
        if (value1_3.operation1876() && DELUXE_CLIENT.player != null && this.field12052.isValueRestored1601() && this.operation4056() && value1_3.getField4685() instanceof PlayerInteractItemC2SPacket packet2 && (System.currentTimeMillis() < this.field12061 || (DELUXE_CLIENT.player.getStackInHand(packet2.getHand()).getItem() == Items.SPLASH_POTION || DELUXE_CLIENT.player.getStackInHand(packet2.getHand()).getItem() == Items.LINGERING_POTION) && !Formatting.strip(DELUXE_CLIENT.player.getStackInHand(packet2.getHand()).getName().getString()).toLowerCase().matches(field12182))) {
            value1_3.setField4685(new PlayerInteractItemC2SPacket(packet2.getHand(), packet2.getSequence(), packet2.getYaw(), field12183));
            this.field12061 = 0L;
        } else if (value1_3.operation1876() && DELUXE_CLIENT.player != null && ScreenWalk.getInstance().operation4308() && System.currentTimeMillis() < this.field12061 && value1_3.getField4685() instanceof PlayerInteractItemC2SPacket packet9) {
            value1_3.setField4685(new PlayerInteractItemC2SPacket(packet9.getHand(), packet9.getSequence(), packet9.getYaw(), field12184));
            this.field12061 = 0L;
        } else {
            if (value1_3.operation1880() && this.field12054.isValueRestored1601() && value1_3.getField4685() instanceof GameMessageS2CPacket packet7) {
                Matcher value12 = field12055.matcher(Formatting.strip(packet7.content().getString()));
                Matcher value4 = field12056.matcher(Formatting.strip(packet7.content().getString() + packet7.content().toString()));
                Matcher value5 = field12057.matcher(Formatting.strip(packet7.content().getString()));
                Matcher value6 = field12058.matcher(Formatting.strip(packet7.content().getString()));
                if (value12.find()) {
                    DELUXE_CLIENT.execute(() -> this.operation4049((value12.group(1) == null ? value12.group(2) : value12.group(1)).trim(), value4.find() ? new BlockPos(Integer.parseInt(value4.group(1)), Integer.parseInt(value4.group(2)), Integer.parseInt(value4.group(3))) : null, value5.find() ? "Призван: " + value5.group(1).trim() : null, value6.find() ? "Лут: " + value6.group(1).trim() : null));
                }
            }
            if (value1_3.operation1880() && value1_3.getField4685() instanceof OverlayMessageS2CPacket packet8 && packet8.text().getString().contains(field12185)) {
                Matcher value14 = Pattern.compile(field12186).matcher(Formatting.strip(packet8.text().getString()));
                if (value14.matches() && System.currentTimeMillis() - this.field12060 >= field12187) {
                    this.field12060 = System.currentTimeMillis();
                    DELUXE_CLIENT.execute(() -> {
                        RecoveredType282.operation4874(this.category.getIcon(), field12188, Text.literal(value14.group(1)).setStyle(Style.EMPTY.withColor(Formatting.WHITE)).append(Text.literal(value14.group(2) + value14.group(3)).setStyle(Style.EMPTY.withColor(Formatting.RED))), true);
                        RecoveredType127.operation3665(field12189, Items.SPLASH_POTION, Float.parseFloat(value14.group(2).replace(',', '.')));
                    });
                }
            }
        }
    };

    private final EventListener<RecoveredType202> field12065 = value1_4 -> {
            if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && this.field12053.isValueRestored1601()) {
            boolean flag2 = false;
            for (int index3 = 0; index3 < 9 && !flag2; index3++) {
                flag2 = DELUXE_CLIENT.player.getInventory().getStack(index3).isOf(Items.BOW) || DELUXE_CLIENT.player.getInventory().getStack(index3).isOf(Items.CROSSBOW);
            }
            if (flag2) {
                int intValue11 = 0;
                for (int index4 = 0; index4 < DELUXE_CLIENT.player.getInventory().size(); index4++) {
                    ItemStack itemStack5 = DELUXE_CLIENT.player.getInventory().getStack(index4);
                    if (itemStack5.isIn(ItemTags.ARROWS)) {
                        intValue11 += itemStack5.getCount();
                    }
                }
                String text12 = String.valueOf(intValue11);
                float floatValue13 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
                float floatValue6 = field12171 * floatValue13;
                float floatValue7 = field12172 * floatValue13;
                for (int index8 = 0; index8 < 9; index8++) {
                    if (DELUXE_CLIENT.player.getInventory().getStack(index8).isOf(Items.BOW) || DELUXE_CLIENT.player.getInventory().getStack(index8).isOf(Items.CROSSBOW)) {
                        float floatValue9 = (value1_4.getField5233() / 2.0F - field12173 + index8 * field12174 + field12175) * floatValue13 - RecoveredType267.operation4834(RecoveredType95.BOLD, text12, floatValue6);
                        float floatValue10 = (value1_4.getField5234() - field12176 + field12177) * floatValue13 - floatValue6;
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text12, floatValue9 - floatValue7, floatValue10, floatValue6, field12178);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text12, floatValue9 + floatValue7, floatValue10, floatValue6, field12179);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text12, floatValue9, floatValue10 - floatValue7, floatValue6, field12180);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text12, floatValue9, floatValue10 + floatValue7, floatValue6, field12181);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text12, floatValue9, floatValue10, floatValue6, -1);
                    }
                }
            }
        }
    };

    private static final String field12066 = "Сервер";

    private static final String field12067 = "Для какого сервера предметы.";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String TEXT_SPOOKYTIME_2 = "SpookyTime";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_HOLYWORLD = "HolyWorld";

    private static final String field12068 = "Умный скролл";

    private static final String field12069 = "Скролл колёсиком пропускает выбранные слоты, выбор цифрами работает как обычно.";

    private static final String field12070 = "Слоты без скролла";

    private static final String field12071 = "Какие слоты хотбара пропускать при скролле.";

    private static final String field12072 = "1";

    private static final String field12073 = "2";

    private static final String field12074 = "3";

    private static final String field12075 = "4";

    private static final String field12076 = "5";

    private static final String field12077 = "6";

    private static final String field12078 = "7";

    private static final String field12079 = "8";

    private static final String field12080 = "9";

    private static final String field12081 = "Авто питч";

    private static final String field12082 = "Кидает зелья по бинду себе под ноги, глядя вниз. Радиацию и Снотворное не трогает.";

    private static final String field12083 = "Показывать стрелы";

    private static final String field12084 = "У лука и арбалета в хотбаре рисует общее число стрел в инвентаре.";

    private static final String field12085 = "Точка на ивент";

    private static final String field12086 = "Ставит метку по координатам ивента из чата.";

    private static final String field12087 = "Предметы";

    private static final String field12088 = "Снежок";

    private static final String TEXT_SNOWBALL = "snowball";

    private static final String field12089 = "Божья аура";

    private static final String TEXT_PHANTOM_MEMBRANE = "phantom membrane";

    private static final String field12090 = "Трапка";

    private static final String TEXT_NETHERITE_SCRAP = "netherite scrap";

    private static final String field12091 = "Пласт";

    private static final String TEXT_DRIED_KELP = "dried kelp";

    private static final String field12092 = "Явная пыль";

    private static final String TEXT_SUGAR = "sugar";

    private static final String field12093 = "Огненный смерч";

    private static final String TEXT_FIRE_CHARGE = "fire charge";

    private static final String field12094 = "Дезориентация";

    private static final String TEXT_ENDER_EYE = "ender eye";

    private static final String field12095 = "Взрывная трапка";

    private static final String field12096 = "взрывная трапка";

    private static final String field12097 = "Обычная трапка";

    private static final String field12098 = "трапка";

    private static final String field12099 = "Стан";

    private static final String field12100 = "стан";

    private static final String field12101 = "Взрывная штучка";

    private static final String field12102 = "взрывная штучка";

    private static final String field12103 = "Ком снега";

    private static final String field12104 = "ком снега";

    private static final String field12105 = "Зелья";

    private static final String field12106 = "Зелье Палладина";

    private static final String field12107 = "minecraft:resistance";

    private static final String field12108 = "minecraft:fire_resistance";

    private static final String field12109 = "minecraft:health_boost";

    private static final String field12110 = "minecraft:invisibility";

    private static final String field12111 = "Зелье Гнева";

    private static final String field12112 = "minecraft:strength";

    private static final String field12113 = "minecraft:slowness";

    private static final String field12114 = "Хлопушка";

    private static final String field12115 = "minecraft:slowness";

    private static final String field12116 = "minecraft:speed";

    private static final String field12117 = "minecraft:blindness";

    private static final String field12118 = "minecraft:glowing";

    private static final String field12119 = "Святая вода";

    private static final String field12120 = "minecraft:regeneration";

    private static final String field12121 = "minecraft:invisibility";

    private static final String field12122 = "minecraft:instant_health";

    private static final String field12123 = "Зелье Ассасина";

    private static final String field12124 = "minecraft:strength";

    private static final String field12125 = "minecraft:speed";

    private static final String field12126 = "minecraft:haste";

    private static final String field12127 = "minecraft:instant_damage";

    private static final String field12128 = "Зелье Радиации";

    private static final String field12129 = "minecraft:poison";

    private static final String field12130 = "minecraft:wither";

    private static final String field12131 = "minecraft:slowness";

    private static final String field12132 = "minecraft:hunger";

    private static final String field12133 = "minecraft:glowing";

    private static final String field12134 = "Снотворное";

    private static final String field12135 = "minecraft:weakness";

    private static final String field12136 = "minecraft:mining_fatigue";

    private static final String field12137 = "minecraft:wither";

    private static final String field12138 = "minecraft:blindness";

    private static final String field12139 = "Зелье Прыгучести";

    private static final String field12140 = "Использует предмет по нажатию кнопки.";

    private static final String field12141 = "Использует предмет по нажатию кнопки.";

    private static final String field12142 = "Использует предмет по нажатию кнопки.";

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String field12143 = "нет в инвентаре";

    private static final String field12144 = "Мешок";

    private static final String field12145 = "Нет свободного слота под предмет из мешка";

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final String field12146 = "сундук смерти";

    private static final String field12147 = "адская резня";

    private static final String field12148 = "мистический сундук";

    private static final String field12149 = "вулкан";

    private static final String field12150 = "метеоритный дождь";

    private static final String field12151 = "маяк убийца";

    private static final String field12152 = "мистический алтарь";

    private static final String field12153 = "загадочный маяк";

    private static final String TEXT_SPOOKYTIME_3 = "SpookyTime";

    private static final String field12154 = ".*(радиац|снотворн).*";

    private static final float field12155 = 90.0F;

    private static final float field12156 = 355.0F;

    private static final float field12157 = 355.0F;

    private static final float field12158 = 28.0F;

    private static final float field12159 = 28.0F;

    private static final long field12160 = 300L;

    private static final float field12161 = 90.0F;

    private static final float field12162 = 355.0F;

    private static final float field12163 = 355.0F;

    private static final float field12164 = 28.0F;

    private static final float field12165 = 28.0F;

    private static final long field12166 = 300L;

    private static final String field12167 = "в кд ещё ";

    private static final String field12168 = "%.1fс";

    private static final float field12169 = 20.0F;

    private static final String field12170 = "использовано";

    private static final float field12171 = 6.0F;

    private static final float field12172 = 0.7F;

    private static final float field12173 = 96.0F;

    private static final float field12174 = 20.0F;

    private static final float field12175 = 16.0F;

    private static final float field12176 = 19.0F;

    private static final float field12177 = 6.0F;

    private static final int field12178 = -16777216;

    private static final int field12179 = -16777216;

    private static final int field12180 = -16777216;

    private static final int field12181 = -16777216;

    private static final String field12182 = ".*(радиац|снотворн).*";

    private static final float field12183 = 90.0F;

    private static final float field12184 = 90.0F;

    private static final String field12185 = "будет доступн";

    private static final String field12186 = "(.*через )(\\d[\\d.,]*)( ?сек.*)";

    private static final long field12187 = 2000L;

    private static final String field12188 = "Кулдаун";

    private static final String field12189 = "Исцел/Святая вода";

    private static final String TEXT_HOLYWORLD_2 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_3 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_4 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_5 = "HolyWorld";

    private static final String field12190 = "(?m)\\|\\|\\|\\s+\\[([^\\]]+)]|^\\s*\\[\\d+]([^:\\n]+):";

    private static final String field12191 = "(?:Координаты: \\[|/gps )(-?\\d{1,7})[ ,]+(-?\\d{1,7})[ ,]+(-?\\d{1,7})";

    private static final String field12192 = "Призван игроком: ([^\\n|]+)";

    private static final String field12193 = "Уровень лута: ([^\\n|]+)";

    private void operation4041(ServerHelper.NestedType539 value1_5) {
        if (value1_5.field12196 != null && value1_5.field12194 == null) {
            this.operation4060(value1_5.field12196);
        }
    }

    private ServerHelper() {
        this.field12049 = this.addSetting(new RecoveredType311(field12066, field12067, TEXT_SPOOKYTIME, TEXT_SPOOKYTIME_2, TEXT_FUNTIME, TEXT_HOLYWORLD));
        this.field12050 = this.addSetting(new BooleanSetting(field12068, field12069, false));
        this.field12051 = this.addSetting(new RecoveredType197(field12070, field12071, new String[] { field12072, field12073, field12074, field12075, field12076, field12077, field12078, field12079, field12080 }));
        this.field12051.operation3277(() -> this.field12050.isValueRestored1601());
        this.field12052 = this.addSetting(new BooleanSetting(field12081, field12082, false));
        this.field12053 = this.addSetting(new BooleanSetting(field12083, field12084, false));
        this.field12054 = this.addSetting(new BooleanSetting(field12085, field12086, false));
        this.addSetting(new SeparatorSetting(field12087));
        this.operation4059(field12088, Items.SNOWBALL, TEXT_SNOWBALL);
        this.operation4059(field12089, Items.PHANTOM_MEMBRANE, TEXT_PHANTOM_MEMBRANE);
        this.operation4059(field12090, Items.NETHERITE_SCRAP, TEXT_NETHERITE_SCRAP);
        this.operation4059(field12091, Items.DRIED_KELP, TEXT_DRIED_KELP);
        this.operation4059(field12092, Items.SUGAR, TEXT_SUGAR);
        this.operation4059(field12093, Items.FIRE_CHARGE, TEXT_FIRE_CHARGE);
        this.operation4059(field12094, Items.ENDER_EYE, TEXT_ENDER_EYE);
        this.operation4052(field12095, Items.PRISMARINE_SHARD, field12096);
        this.operation4052(field12097, Items.POPPED_CHORUS_FRUIT, field12098);
        this.operation4052(field12099, Items.NETHER_STAR, field12100);
        this.operation4052(field12101, Items.FIRE_CHARGE, field12102);
        this.operation4052(field12103, Items.SNOWBALL, field12104);
        this.addSetting(new SeparatorSetting(field12105)).operation3277(() -> !this.field12049.operation5067(TEXT_HOLYWORLD_5));
        this.operation4050(field12106, field12107, field12108, field12109, field12110);
        this.operation4050(field12111, field12112, field12113);
        this.operation4050(field12114, field12115, field12116, field12117, field12118);
        this.operation4050(field12119, field12120, field12121, field12122);
        this.operation4050(field12123, field12124, field12125, field12126, field12127);
        this.operation4050(field12128, field12129, field12130, field12131, field12132, field12133);
        this.operation4050(field12134, field12135, field12136, field12137, field12138);
        this.operation4050(field12139);
    }

    public void operation4043(ServerHelper.NestedType539 value1_6) {
        if (this.field12049.operation5067(TEXT_FUNTIME_2) || !RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
            int intValue2_2 = RecoveredType118.operation1690(value1x -> value1_6.operation4072(value1x));
            if (intValue2_2 == -1) {
                int intValue3 = RecoveredType118.operation1690(value2x -> this.operation4062(value2x, value1_6) != -1);
                if (intValue3 == -1) {
                    RecoveredType282.operation4874(this.category.getIcon(), value1_6.getField12195().name, Text.literal(field12143).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
                } else {
                    ItemStack itemStack4 = ((BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack(intValue3).get(DataComponentTypes.BUNDLE_CONTENTS)).get(this.operation4062(DELUXE_CLIENT.player.getInventory().getStack(intValue3), value1_6));
                    if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(itemStack4)) {
                        this.operation4044(itemStack4);
                    } else if (RecoveredType118.operation1695(0, 35) == -1) {
                        RecoveredType282.operation4874(this.category.getIcon(), field12144, Text.literal(field12145).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
                    } else {
                        this.operation4041(value1_6);
                        RecoveredType166.operation1908(itemStack4.getItem());
                        this.operation4069(itemStack4);
                        RecoveredType33.getInstance().operation967(itemStack4.copy(), !this.field12049.operation5067(TEXT_FUNTIME_4));
                    }
                }
            } else if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue2_2))) {
                this.operation4044(DELUXE_CLIENT.player.getInventory().getStack(intValue2_2));
            } else {
                this.operation4041(value1_6);
                RecoveredType166.operation1908(DELUXE_CLIENT.player.getInventory().getStack(intValue2_2).getItem());
                this.operation4069(DELUXE_CLIENT.player.getInventory().getStack(intValue2_2));
                RecoveredType33.getInstance().operation967(DELUXE_CLIENT.player.getInventory().getStack(intValue2_2).copy(), !this.field12049.operation5067(TEXT_FUNTIME_3));
            }
        }
    }

    private void operation4044(ItemStack itemStack1) {
        RecoveredType282.operation4874(this.category.getIcon(), Formatting.strip(itemStack1.getName().getString()), Text.literal(field12167).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(Text.literal(String.format(Locale.US, field12168, ((RecoveredType79) DELUXE_CLIENT.player.getItemCooldownManager()).remainingCooldownTicks(itemStack1) / field12169)).setStyle(Style.EMPTY.withColor(Formatting.RED))), true);
    }

    public void operation4045() {
        if (DELUXE_CLIENT.player != null) {
            this.field12061 = System.currentTimeMillis() + (ScreenWalk.getInstance().operation4308() ? 500 : 200);
            if (!ScreenWalk.getInstance().operation4308()) {
                RecoveredType330.getInstance().operation3019(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), field12161), new RecoveredType171(field12162, field12163, field12164, field12165), field12166);
            }
        }
    }

    private void operation4049(String text1, BlockPos value2, String text3, String text4) {
        if (value2 == null) {
            String text7 = text1.toLowerCase();
            switch(text7) {
                case field12146:
                    RecoveredType239.getInstance().operation4665(text1, new BlockPos(-155, 64, 205), 300, 0, text3, text4);
                    break;
                case field12147:
                    RecoveredType239.getInstance().operation4665(text1, new BlockPos(48, 87, 73), 180, 120, text3, text4);
            }
        } else {
            String text5 = text1.toLowerCase();
            switch(text5) {
                case field12148:
                    RecoveredType239.getInstance().operation4665(text1, value2, 300, 0, text3, text4);
                    break;
                case field12149:
                    RecoveredType239.getInstance().operation4665(text1, value2, 300, 120, text3, text4);
                    break;
                case field12150:
                    RecoveredType239.getInstance().operation4665(text1, value2, 360, 0, text3, text4);
                    break;
                case field12151:
                    RecoveredType239.getInstance().operation4665(text1, value2, 360, 0, text3, text4);
                    break;
                case field12152:
                    RecoveredType239.getInstance().operation4665(text1, value2, 360, 0, text3, text4);
                    break;
                case field12153:
                    RecoveredType239.getInstance().operation4665(text1, value2, 60, 180, text3, text4);
            }
        }
    }

    private void operation4050(String text1_2, String... text2) {
        KeybindSetting value3_2 = this.addSetting(new KeybindSetting(text1_2, field12141));
        value3_2.operation3277(() -> !this.field12049.operation5067(TEXT_HOLYWORLD_3));
        this.field12059.add(new ServerHelper.NestedType539(text1_2, value3_2, text2));
    }

    private void operation4052(String text1_3, Item value2_2, String text3_2) {
        KeybindSetting value4_2 = this.addSetting(new KeybindSetting(text1_3, field12142));
        value4_2.operation3277(() -> this.field12049.operation5067(TEXT_HOLYWORLD_2));
        this.field12059.add(new ServerHelper.NestedType539(text3_2, value2_2, value4_2));
    }

    public boolean operation4056() {
        return this.isEnabled() && this.field12049.operation5067(TEXT_SPOOKYTIME_3);
    }

    public int operation4058(int intValue1, int intValue2) {
        if (this.isEnabled() && this.field12050.isValueRestored1601()) {
            int intValue3_2 = Math.floorMod(intValue2 - intValue1, 9) <= 4 ? 1 : -1;
            int intValue4 = intValue2;
            for (int index5 = 0; index5 < 9; index5++) {
                if (!this.field12051.operation3991(intValue4)) {
                    return intValue4;
                }
                intValue4 = Math.floorMod(intValue4 + intValue3_2, 9);
            }
            return intValue1;
        } else {
            return intValue2;
        }
    }

    private void operation4059(String text1_4, Item value2_3, String text3_3) {
        KeybindSetting value4_3 = this.addSetting(new KeybindSetting(text1_4, field12140));
        value4_3.operation3277(() -> !this.field12049.operation5067(TEXT_HOLYWORLD_4));
        this.field12059.add(new ServerHelper.NestedType539(value2_3, value4_3));
    }

    public void operation4060(String text1_5) {
        if (this.isEnabled() && this.field12052.isValueRestored1601() && DELUXE_CLIENT.player != null && !text1_5.toLowerCase().matches(field12154)) {
            this.field12061 = System.currentTimeMillis() + (ScreenWalk.getInstance().operation4308() ? 500 : 200);
            if (!ScreenWalk.getInstance().operation4308()) {
                RecoveredType330.getInstance().operation3019(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), field12155), new RecoveredType171(field12156, field12157, field12158, field12159), field12160);
            }
        }
    }

    private int operation4062(ItemStack itemStack1_2, ServerHelper.NestedType539 value2_4) {
        if (itemStack1_2.get(DataComponentTypes.BUNDLE_CONTENTS) == null) {
            return -1;
        } else {
            for (int index3_2 = 0; index3_2 < ((BundleContentsComponent) itemStack1_2.get(DataComponentTypes.BUNDLE_CONTENTS)).size(); index3_2++) {
                if (value2_4.operation4072(((BundleContentsComponent) itemStack1_2.get(DataComponentTypes.BUNDLE_CONTENTS)).get(index3_2))) {
                    return index3_2;
                }
            }
            return -1;
        }
    }

    public ArrayList<ServerHelper.NestedType539> getField12059() {
        return this.field12059;
    }

    private void operation4064() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.currentScreen == null) {
            for (ServerHelper.NestedType539 value5_2 : this.field12059) {
                boolean flag3 = value5_2.field12195.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (value5_2.field12195.operation3280() && flag3 && !value5_2.field12198) {
                    this.operation4043(value5_2);
                }
                value5_2.field12198 = flag3;
            }
        } else {
            for (ServerHelper.NestedType539 value2_8 : this.field12059) {
                value2_8.field12198 = value2_8.field12195.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            }
        }
    }

    public static ServerHelper getInstance() {
        if (field12048 == null) {
            field12048 = new ServerHelper();
        }
        return field12048;
    }

    private void operation4069(ItemStack itemStack1_3) {
        RecoveredType282.operation4874(this.category.getIcon(), Formatting.strip(itemStack1_3.getName().getString()), Text.literal(field12170).setStyle(Style.EMPTY.withColor(Formatting.GREEN)), true);
    }

    public static final class NestedType539 {

        private final Item field12194;

        private final KeybindSetting field12195;

        private final String field12196;

        private String[] field12197;

        private boolean field12198;

        private NestedType539(String text1_6, Item value2_5, KeybindSetting value3) {
            this.field12194 = value2_5;
            this.field12195 = value3;
            this.field12196 = text1_6.toLowerCase();
        }

        @Generated
        public KeybindSetting getField12195() {
            return this.field12195;
        }

        private NestedType539(String text1_7, KeybindSetting value2_6, String... text3_4) {
            this.field12194 = null;
            this.field12195 = value2_6;
            this.field12196 = text1_7.toLowerCase();
            this.field12197 = text3_4;
        }

        private boolean operation4071(ItemStack itemStack1_4) {
            for (String text5_2 : this.field12197) {
                boolean flag6 = false;
                for (StatusEffectInstance value8 : ((PotionContentsComponent) itemStack1_4.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).getEffects()) {
                    if (value8.getEffectType().getIdAsString().equals(text5_2)) {
                        flag6 = true;
                    }
                }
                if (!flag6) {
                    return false;
                }
            }
            return true;
        }

        public boolean operation4072(ItemStack itemStack1_5) {
            if (itemStack1_5.isEmpty()) {
                return false;
            } else if (this.field12194 != null && itemStack1_5.getItem() != this.field12194) {
                return false;
            } else {
                return this.field12197 != null && this.field12197.length > 0 ? this.operation4071(itemStack1_5) : this.field12196 == null || Formatting.strip(itemStack1_5.getName().getString()).toLowerCase().contains(this.field12196);
            }
        }

        @Generated
        public Item getField12194() {
            return this.field12194;
        }

        private NestedType539(Item value1_7, KeybindSetting value2_7) {
            this.field12194 = value1_7;
            this.field12195 = value2_7;
            this.field12196 = null;
        }
    }
}
