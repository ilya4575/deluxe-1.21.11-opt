package client.modules.player;

import client.events.RecoveredType145;
import client.events.RecoveredType252;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AttackAura;
import client.settings.BooleanSetting;
import client.settings.SeparatorSetting;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType282;
import client.utils.RecoveredType293;
import client.utils.RecoveredType323;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

@ModuleInfo(name = "UseTracker", description = "Уведомляет о сломанных тотемах, использованных предметах, кулдаунах и специальных зельях.", category = Category.PLAYER)
public final class UseTracker extends Module {

    private static UseTracker field11162;

    private static final int field11163 = 4;

    private static final Pattern field11164 = Pattern.compile(UseTracker.field11270);

    public BooleanSetting field11165;

    public BooleanSetting field11166;

    public BooleanSetting field11167;

    public BooleanSetting field11168;

    public BooleanSetting field11169;

    public BooleanSetting field11170;

    public BooleanSetting field11171;

    public BooleanSetting field11172;

    private final HashSet<Integer> field11173 = new HashSet<>();

    private final HashMap<String, ItemStack> field11174 = new HashMap<>();

    private final HashMap<String, Long> field11175 = new HashMap<>();

    private final HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> field11176 = new HashMap<>();

    private final String field11177;

    private final LinkedHashMap<String, int[]> field11178;

    private final LinkedHashMap<String, List<Entry<RegistryEntry<StatusEffect>, int[]>>> field11179;

    private final HashSet<Integer> field11180;

    private UUID field11181;

    private LivingEntity field11182;

    private World field11183;

    private int field11184;

    private ItemStack field11185;

    private final String[] field11186;

    private final EventListener<RecoveredType290> field11187;

    private final EventListener<RecoveredType145> field11188;

    private final EventListener<RecoveredType252> field11189;

    private static final String field11190 = "${rgba(65,67,69,0)}[${rgba(68,63,64,0)}★${rgba(72,59,60,0)}]${rgba(76,55,56,0)} ${rgba(79,51,52,0)}З${rgba(83,47,48,0)}е${rgba(87,43,44,0)}л${rgba(90,39,40,0)}ь${rgba(94,35,36,0)}е${rgba(98,31,32,0)} ${rgba(102,27,28,0)}А${rgba(105,23,24,0)}с${rgba(109,19,20,0)}с${rgba(113,15,16,0)}а${rgba(116,11,12,0)}с${rgba(120,7,8,0)}и${rgba(124,3,4,0)}н${rgba(128,0,0,0)}а";

    private static final String field11191 = "I";

    private static final String field11192 = "II";

    private static final String TEXT_III = "III";

    private static final String field11193 = "IV";

    private static final String field11194 = "V";

    private static final String field11195 = "VI";

    private static final String TEXT_VII = "VII";

    private static final String TEXT_VIII = "VIII";

    private static final String field11196 = "IX";

    private static final String field11197 = "X";

    private static final String field11198 = "${rgba(255,20,147,0)}[${rgba(231,41,152,0)}★${rgba(208,62,157,0)}]${rgba(185,84,162,0)} ${rgba(162,105,167,0)}Х${rgba(139,126,172,0)}л${rgba(115,148,178,0)}о${rgba(92,169,183,0)}п${rgba(69,190,188,0)}у${rgba(46,212,193,0)}ш${rgba(23,233,198,0)}к${rgba(0,255,204,0)}а";

    private static final int field11199 = 16738740;

    private static final String field11200 = "${rgba(255,247,58,0)}[${rgba(248,247,58,0)}★${rgba(242,247,58,0)}]${rgba(235,248,58,0)} ${rgba(229,248,58,0)}З${rgba(223,249,59,0)}е${rgba(216,249,59,0)}л${rgba(210,250,59,0)}ь${rgba(204,250,59,0)}е${rgba(197,251,60,0)} ${rgba(191,251,60,0)}Р${rgba(185,252,60,0)}а${rgba(178,252,60,0)}д${rgba(172,253,61,0)}и${rgba(166,253,61,0)}а${rgba(159,254,61,0)}ц${rgba(153,254,61,0)}и${rgba(147,255,62,0)}и";

    private static final int field11201 = 3329330;

    private static final String field11202 = "${rgba(255,255,203,0)}[${rgba(255,254,192,0)}★${rgba(255,254,181,0)}]${rgba(255,254,170,0)} ${rgba(255,254,159,0)}С${rgba(255,254,148,0)}в${rgba(255,254,137,0)}я${rgba(255,254,126,0)}т${rgba(255,254,115,0)}а${rgba(255,254,104,0)}я${rgba(255,254,93,0)} ${rgba(255,254,82,0)}в${rgba(255,254,71,0)}о${rgba(255,254,60,0)}д${rgba(255,254,50,0)}а";

    private static final int field11203 = 16777215;

    private static final String field11204 = "${rgba(139,0,0,0)}[${rgba(147,10,0,0)}★${rgba(155,20,0,0)}]${rgba(163,30,0,0)} ${rgba(172,40,0,0)}З${rgba(180,50,0,0)}е${rgba(188,60,0,0)}л${rgba(197,70,0,0)}ь${rgba(205,80,0,0)}е${rgba(213,89,0,0)} ${rgba(221,100,0,0)}Г${rgba(230,109,0,0)}н${rgba(238,120,0,0)}е${rgba(246,129,0,0)}в${rgba(255,140,0,0)}а";

    private static final int field11205 = 10040115;

    private static final String field11206 = "${rgba(209,255,91,0)}[${rgba(209,255,91,0)}★${rgba(209,255,91,0)}]${rgba(209,255,91,0)} ${rgba(209,255,91,0)}З${rgba(209,255,91,0)}е${rgba(209,255,91,0)}л${rgba(209,255,91,0)}ь${rgba(209,255,91,0)}е${rgba(209,255,91,0)} ${rgba(209,255,91,0)}П${rgba(209,255,91,0)}а${rgba(209,255,91,0)}л${rgba(209,255,91,0)}л${rgba(209,255,91,0)}а${rgba(209,255,91,0)}д${rgba(209,255,91,0)}и${rgba(209,255,91,0)}н${rgba(209,255,91,0)}а";

    private static final int field11207 = 65535;

    private static final String field11208 = "${rgba(65,67,69,0)}[${rgba(68,63,64,0)}★${rgba(72,59,60,0)}]${rgba(76,55,56,0)} ${rgba(79,51,52,0)}З${rgba(83,47,48,0)}е${rgba(87,43,44,0)}л${rgba(90,39,40,0)}ь${rgba(94,35,36,0)}е${rgba(98,31,32,0)} ${rgba(102,27,28,0)}А${rgba(105,23,24,0)}с${rgba(109,19,20,0)}с${rgba(113,15,16,0)}а${rgba(116,11,12,0)}с${rgba(120,7,8,0)}и${rgba(124,3,4,0)}н${rgba(128,0,0,0)}а";

    private static final int field11209 = 3355443;

    private static final String field11210 = "${rgba(63,13,154,0)}[${rgba(66,23,160,0)}★${rgba(69,33,166,0)}]${rgba(72,43,172,0)} ${rgba(75,53,178,0)}С${rgba(79,64,184,0)}н${rgba(82,74,190,0)}о${rgba(85,84,196,0)}т${rgba(88,94,202,0)}в${rgba(92,105,208,0)}о${rgba(95,115,214,0)}р${rgba(98,125,220,0)}н${rgba(101,135,226,0)}о${rgba(105,146,233,0)}е";

    private static final String field11211 = "[★] Хлопушка";

    private static final String field11212 = "[★] Зелье Радиации";

    private static final String field11213 = "[★] Святая вода";

    private static final String field11214 = "[★] Зелье Гнева";

    private static final String field11215 = "[★] Зелье Палладина";

    private static final String field11216 = "[★] Зелье Ассасина";

    private static final String field11217 = "[★] Снотворное";

    private static final String field11218 = "Сломанные тотемы";

    private static final String field11219 = "Пишет, когда игрок лишается тотема.";

    private static final String field11220 = "Использованные предметы";

    private static final String field11221 = "Пишет, когда игрок использует предмет.";

    private static final String field11222 = "Предмет вышел из кд";

    private static final String field11223 = "Пишет, когда твой предмет из инвентаря, хотбара или мешка выходит из кулдауна длиннее 7 секунд.";

    private static final String field11224 = "Специальные зелья";

    private static final String field11225 = "Пишет, кто и на сколько процентов получил специальное зелье.";

    private static final String field11226 = "Пропадающие эффекты";

    private static final String field11227 = "Пишет, когда у тебя пропадает сила, скорость, сопротивление или слабость.";

    private static final String field11228 = "Счётчик стрел";

    private static final String field11229 = "Показывает на экране, сколько стрел выпустила цель ауры.";

    private static final String field11230 = "Уведомления";

    private static final String field11231 = "Показывать в чате";

    private static final String field11232 = "Дублирует уведомления в чат.";

    private static final String field11233 = "Показывать в уведомлении";

    private static final String field11234 = "Показывает всплывающее уведомление.";

    private static final int field11235 = 16777215;

    private static final int field11236 = 16777215;

    private static final String field11237 = "${rgba(65,67,69,0)}[${rgba(68,63,64,0)}★${rgba(72,59,60,0)}]${rgba(76,55,56,0)} ${rgba(79,51,52,0)}З${rgba(83,47,48,0)}е${rgba(87,43,44,0)}л${rgba(90,39,40,0)}ь${rgba(94,35,36,0)}е${rgba(98,31,32,0)} ${rgba(102,27,28,0)}А${rgba(105,23,24,0)}с${rgba(109,19,20,0)}с${rgba(113,15,16,0)}а${rgba(116,11,12,0)}с${rgba(120,7,8,0)}и${rgba(124,3,4,0)}н${rgba(128,0,0,0)}а";

    private static final String field11238 = " [";

    private static final String field11239 = "]";

    private static final String TEXT_USETRACKER = "UseTracker";

    private static final double field11240 = 64.0;

    private static final double field11241 = 2.0;

    private static final double field11242 = 2.0;

    private static final double field11243 = 2.0;

    private static final double field11244 = 4.0;

    private static final double field11245 = 100.0;

    private static final String field11246 = " ";

    private static final int field11247 = 16729156;

    private static final int field11248 = 16768324;

    private static final float field11249 = 50.0F;

    private static final int field11250 = 16768324;

    private static final int field11251 = 4521813;

    private static final float field11252 = 50.0F;

    private static final int field11253 = 16777215;

    private static final double field11254 = 0.5;

    private static final String field11255 = "\n  • ";

    private static final int field11256 = 16777215;

    private static final String field11257 = " — сразу";

    private static final String field11258 = "%02d";

    private static final String field11259 = "Зелье";

    private static final String field11260 = "Тотем";

    private static final String field11261 = " ";

    private static final String field11262 = "Предмет";

    private static final String field11263 = " ";

    private static final long field11264 = 7000L;

    private static final String field11265 = "Кулдаун";

    private static final String field11266 = " вышел из кд";

    private static final String field11267 = "Эффект";

    private static final int field11268 = 16777215;

    private static final String field11269 = " пропал";

    private static final String field11270 = "\\$\\{rgba\\((\\d+),(\\d+),(\\d+),(\\d+)\\)\\}([^$]*)";

    private MutableText operation3792(String text1) {
        MutableText value2_3 = Text.empty();
        Matcher value3_2 = field11164.matcher(text1);
        while (value3_2.find()) {
            value2_3.append(Text.literal(value3_2.group(5)).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(Integer.parseInt(value3_2.group(1)) << 16 | Integer.parseInt(value3_2.group(2)) << 8 | Integer.parseInt(value3_2.group(3))))));
        }
        return value2_3;
    }

    private MutableText operation3793(ItemStack itemStack1) {
        MutableText value2_4 = Text.empty();
        value2_4.append(itemStack1.getName().copy().styled(value1x -> value1x.getColor() == null ? value1x.withColor(itemStack1.getRarity().getFormatting()) : value1x));
        if (itemStack1.getCount() > 1) {
            value2_4.append(Text.literal(field11238).setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
            value2_4.append(Text.literal("x" + itemStack1.getCount()).setStyle(Style.EMPTY.withColor(Formatting.WHITE)));
            value2_4.append(Text.literal(field11239).setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
        }
        return value2_4;
    }

    public ItemStack getField11185() {
        return this.field11185;
    }

    public int getField11184() {
        return this.field11184;
    }

    private String operation3797(int intValue1) {
        int intValue2 = intValue1 & field11235;
        for (Entry entry4 : this.field11178.entrySet()) {
            for (int index8 : (int[]) entry4.getValue()) {
                if ((index8 & field11236) == intValue2) {
                    return (String) entry4.getKey();
                }
            }
        }
        int intValue9 = intValue2 >> 16 & 0xFF;
        int intValue10 = intValue2 >> 8 & 0xFF;
        int intValue11 = intValue2 & 0xFF;
        if (Math.abs(intValue9 - intValue10) <= 10 && Math.abs(intValue10 - intValue11) <= 10 && Math.abs(intValue9 - intValue11) <= 10 && intValue9 >= 14 && intValue9 <= 88) {
            Objects.requireNonNull(this);
            return field11237;
        } else {
            return null;
        }
    }

    private boolean operation3798(PlayerEntity player1) {
        return player1.getMainHandStack().getItem() instanceof BowItem || player1.getMainHandStack().getItem() instanceof CrossbowItem || player1.getOffHandStack().getItem() instanceof BowItem || player1.getOffHandStack().getItem() instanceof CrossbowItem;
    }

    private UseTracker() {
        this.field11177 = field11190;
        this.field11178 = new LinkedHashMap<>();
        this.field11179 = new LinkedHashMap<>();
        this.field11180 = new HashSet<>();
        this.field11185 = Items.ARROW.getDefaultStack();
        this.field11186 = new String[] { field11191, field11192, TEXT_III, field11193, field11194, field11195, TEXT_VII, TEXT_VIII, field11196, field11197 };
        this.field11187 = value1 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                this.operation3802();
                if (this.field11166.isValueRestored1601()) {
                    for (AbstractClientPlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
                        if (!player3.getUuid().equals(DELUXE_CLIENT.player.getUuid())) {
                            if (player3.isUsingItem() && !player3.getActiveItem().isEmpty()) {
                                if (player3.getItemUseTimeLeft() <= 1 && this.field11173.add(player3.getId())) {
                                    this.operation3805(field11262, player3.getDisplayName().copy().append(Text.literal((Formatting.strip(player3.getDisplayName().getString()).stripTrailing().length() == Formatting.strip(player3.getDisplayName().getString()).length() ? field11263 : "") + "использовал ").setStyle(Style.EMPTY.withColor(Formatting.GRAY))).append(this.operation3793(player3.getActiveItem().copyWithCount(1))));
                                }
                            } else {
                                this.field11173.remove(player3.getId());
                            }
                        }
                    }
                }
                if (this.field11167.isValueRestored1601() && DELUXE_CLIENT.player.age % 4 == 0) {
                    HashMap map6 = new HashMap();
                    for (int index9 = 0; index9 < 36; index9++) {
                        if (!DELUXE_CLIENT.player.getInventory().getStack(index9).isEmpty()) {
                            map6.putIfAbsent(Formatting.strip(DELUXE_CLIENT.player.getInventory().getStack(index9).getName().getString()), DELUXE_CLIENT.player.getInventory().getStack(index9));
                        }
                        if (DELUXE_CLIENT.player.getInventory().getStack(index9).get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
                            for (ItemStack itemStack5 : ((BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack(index9).get(DataComponentTypes.BUNDLE_CONTENTS)).iterate()) {
                                if (!itemStack5.isEmpty()) {
                                    map6.putIfAbsent(Formatting.strip(itemStack5.getName().getString()), itemStack5);
                                }
                            }
                        }
                    }
                    for (Entry entry15 : this.field11174.entrySet()) {
                        if (map6.containsKey(entry15.getKey()) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown((ItemStack) entry15.getValue()) && System.currentTimeMillis() - this.field11175.getOrDefault(entry15.getKey(), System.currentTimeMillis()) > field11264) {
                            this.operation3805(field11265, this.operation3793(((ItemStack) map6.get(entry15.getKey())).copyWithCount(1)).append(Text.literal(field11266).setStyle(Style.EMPTY.withColor(Formatting.GREEN))));
                        }
                    }
                    this.field11174.clear();
                    for (Entry entry16 : (Iterable<Entry>) (Iterable<?>) (map6.entrySet())) {
                        if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown((ItemStack) entry16.getValue())) {
                            this.field11174.put((String) entry16.getKey(), (ItemStack) entry16.getValue());
                        }
                    }
                    this.field11175.keySet().retainAll(this.field11174.keySet());
                    for (String text17 : this.field11174.keySet()) {
                        this.field11175.putIfAbsent(text17, System.currentTimeMillis());
                    }
                }
                if (this.field11169.isValueRestored1601()) {
                    for (Entry entry13 : this.field11176.entrySet()) {
                        if (DELUXE_CLIENT.player.getStatusEffect((RegistryEntry) entry13.getKey()) == null) {
                            this.operation3805(field11267, Text.literal(((StatusEffect) ((StatusEffectInstance) entry13.getValue()).getEffectType().value()).getName().getString()).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(((StatusEffect) ((StatusEffectInstance) entry13.getValue()).getEffectType().value()).getColor() & field11268))).append(Text.literal(field11269).setStyle(Style.EMPTY.withColor(Formatting.RED))));
                        }
                    }
                    this.field11176.clear();
                    for (StatusEffectInstance value14 : DELUXE_CLIENT.player.getStatusEffects()) {
                        if (value14.getEffectType() == StatusEffects.STRENGTH || value14.getEffectType() == StatusEffects.SPEED || value14.getEffectType() == StatusEffects.RESISTANCE || value14.getEffectType() == StatusEffects.WEAKNESS) {
                            this.field11176.put(value14.getEffectType(), value14);
                        }
                    }
                }
            }
        };
        this.field11188 = value1_2 -> {
            if (value1_2.operation1880() && this.field11165.isValueRestored1601() && value1_2.getField4685() instanceof EntityStatusS2CPacket entity2 && entity2.getStatus() == 35) {
                DELUXE_CLIENT.execute(() -> {
                    if (DELUXE_CLIENT.world != null && entity2.getEntity(DELUXE_CLIENT.world) instanceof PlayerEntity player2x) {
                        this.operation3805(field11260, player2x.getDisplayName().copy().append(Text.literal((Formatting.strip(player2x.getDisplayName().getString()).stripTrailing().length() == Formatting.strip(player2x.getDisplayName().getString()).length() ? field11261 : "") + "лишился ").setStyle(Style.EMPTY.withColor(Formatting.RED))).append(this.operation3793((player2x.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING ? player2x.getOffHandStack() : (player2x.getMainHandStack().getItem() == Items.TOTEM_OF_UNDYING ? player2x.getMainHandStack() : Items.TOTEM_OF_UNDYING.getDefaultStack())).copyWithCount(1))));
                    }
                });
            }
        };
        this.field11189 = value1_3 -> {
            String text2 = this.operation3797(value1_3.getField16040());
            if (this.field11168.isValueRestored1601() && DELUXE_CLIENT.world != null && text2 != null) {
                for (AbstractClientPlayerEntity player4 : DELUXE_CLIENT.world.getPlayers()) {
                    if (player4.isAlive() && !(player4.squaredDistanceTo(value1_3.getField16041().toCenterPos()) > field11240)) {
                        double doubleValue5 = 1.0 - Math.sqrt(Math.pow(value1_3.getField16041().toCenterPos().x - MathHelper.clamp(value1_3.getField16041().toCenterPos().x, player4.getBoundingBox().minX, player4.getBoundingBox().maxX), field11241) + Math.pow(value1_3.getField16041().toCenterPos().y - MathHelper.clamp(value1_3.getField16041().toCenterPos().y, player4.getBoundingBox().minY, player4.getBoundingBox().maxY), field11242) + Math.pow(value1_3.getField16041().toCenterPos().z - MathHelper.clamp(value1_3.getField16041().toCenterPos().z, player4.getBoundingBox().minZ, player4.getBoundingBox().maxZ), field11243)) / field11244;
                        if (!(doubleValue5 <= 0.0)) {
                            int index7 = MathHelper.clamp((int) Math.round(doubleValue5 * field11245), 0, 100);
                            MutableText value8 = player4.getDisplayName().copy().append(Text.literal((Formatting.strip(player4.getDisplayName().getString()).stripTrailing().length() == Formatting.strip(player4.getDisplayName().getString()).length() ? field11246 : "") + "получил ").setStyle(Style.EMPTY.withColor(Formatting.GRAY))).append(this.operation3792(text2)).append(Text.literal(" (" + index7 + "%)").setStyle(Style.EMPTY.withColor(TextColor.fromRgb((index7 <= 50 ? RecoveredType323.operation2924(field11247, field11248, index7 / field11249) : RecoveredType323.operation2924(field11250, field11251, (index7 - 50) / field11252)) & field11253))));
                            MutableText value9 = Text.empty().append(value8);
                            for (Entry entry11 : this.field11179.getOrDefault(this.operation3792(text2).getString(), List.of())) {
                                int index12 = ((int[]) entry11.getValue())[0] == 0 ? 0 : Math.max(0, MathHelper.floor(((int[]) entry11.getValue())[0] * doubleValue5 + field11254));
                                if (((int[]) entry11.getValue())[0] <= 0 || index12 > 20) {
                                    value9.append(Text.literal(field11255).setStyle(Style.EMPTY.withColor(Formatting.DARK_GRAY))).append(Text.literal(((StatusEffect) ((RegistryEntry) entry11.getKey()).value()).getName().getString() + (((int[]) entry11.getValue())[1] > 0 ? " " + this.field11186[Math.min(((int[]) entry11.getValue())[1], 9)] : "")).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(((StatusEffect) ((RegistryEntry) entry11.getKey()).value()).getColor() & field11256)))).append(Text.literal(((int[]) entry11.getValue())[0] == 0 ? field11257 : " — " + index12 / 1200 + ":" + String.format(field11258, index12 / 20 % 60)).setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
                                }
                            }
                            this.operation3803(field11259, value8, value9);
                        }
                    }
                }
            }
        };
        this.field11178.put(field11198, new int[] { field11199 });
        this.field11178.put(field11200, new int[] { field11201 });
        this.field11178.put(field11202, new int[] { field11203 });
        this.field11178.put(field11204, new int[] { field11205 });
        this.field11178.put(field11206, new int[] { field11207 });
        LinkedHashMap map10000 = this.field11178;
        Objects.requireNonNull(this);
        map10000.put(field11208, new int[] { field11209 });
        this.field11178.put(field11210, new int[] { 254 });
        this.field11179.put(field11211, List.of(Map.entry(StatusEffects.SLOWNESS, new int[] { 200, 9 }), Map.entry(StatusEffects.SPEED, new int[] { 300, 4 }), Map.entry(StatusEffects.BLINDNESS, new int[] { 100, 9 }), Map.entry(StatusEffects.GLOWING, new int[] { 3600, 0 })));
        this.field11179.put(field11212, List.of(Map.entry(StatusEffects.POISON, new int[] { 1200, 1 }), Map.entry(StatusEffects.WITHER, new int[] { 1200, 1 }), Map.entry(StatusEffects.SLOWNESS, new int[] { 1800, 2 }), Map.entry(StatusEffects.HUNGER, new int[] { 1200, 4 }), Map.entry(StatusEffects.GLOWING, new int[] { 2400, 0 })));
        this.field11179.put(field11213, List.of(Map.entry(StatusEffects.REGENERATION, new int[] { 900, 1 }), Map.entry(StatusEffects.INVISIBILITY, new int[] { 12000, 1 }), Map.entry(StatusEffects.INSTANT_HEALTH, new int[] { 0, 2 })));
        this.field11179.put(field11214, List.of(Map.entry(StatusEffects.STRENGTH, new int[] { 600, 4 }), Map.entry(StatusEffects.SLOWNESS, new int[] { 600, 3 })));
        this.field11179.put(field11215, List.of(Map.entry(StatusEffects.RESISTANCE, new int[] { 12000, 0 }), Map.entry(StatusEffects.FIRE_RESISTANCE, new int[] { 12000, 0 }), Map.entry(StatusEffects.HEALTH_BOOST, new int[] { 1200, 2 }), Map.entry(StatusEffects.INVISIBILITY, new int[] { 18000, 2 })));
        this.field11179.put(field11216, List.of(Map.entry(StatusEffects.STRENGTH, new int[] { 1200, 3 }), Map.entry(StatusEffects.SPEED, new int[] { 6000, 2 }), Map.entry(StatusEffects.HASTE, new int[] { 1200, 0 }), Map.entry(StatusEffects.INSTANT_DAMAGE, new int[] { 0, 1 })));
        this.field11179.put(field11217, List.of(Map.entry(StatusEffects.WEAKNESS, new int[] { 1800, 1 }), Map.entry(StatusEffects.MINING_FATIGUE, new int[] { 200, 1 }), Map.entry(StatusEffects.WITHER, new int[] { 1800, 2 }), Map.entry(StatusEffects.BLINDNESS, new int[] { 200, 0 })));
        this.field11165 = this.addSetting(new BooleanSetting(field11218, field11219, true));
        this.field11166 = this.addSetting(new BooleanSetting(field11220, field11221, true));
        this.field11167 = this.addSetting(new BooleanSetting(field11222, field11223, true));
        this.field11168 = this.addSetting(new BooleanSetting(field11224, field11225, true));
        this.field11169 = this.addSetting(new BooleanSetting(field11226, field11227, true));
        this.field11170 = this.addSetting(new BooleanSetting(field11228, field11229, true));
        this.addSetting(new SeparatorSetting(field11230));
        this.field11171 = this.addSetting(new BooleanSetting(field11231, field11232, true));
        this.field11172 = this.addSetting(new BooleanSetting(field11233, field11234, true));
    }

    private void operation3802() {
        LivingEntity entity1 = AttackAura.getInstance().isEnabled() ? AttackAura.getInstance().getField8685() : null;
        if (DELUXE_CLIENT.world != this.field11183 || entity1 != null && entity1 != this.field11182) {
            this.field11183 = DELUXE_CLIENT.world;
            if (entity1 != null) {
                this.field11182 = entity1;
            }
            this.field11181 = entity1 instanceof PlayerEntity player2 ? player2.getUuid() : null;
            this.field11184 = 0;
            this.field11185 = Items.ARROW.getDefaultStack();
            this.field11180.clear();
        }
        if (this.field11181 != null) {
            PlayerEntity player8 = DELUXE_CLIENT.world.getPlayerByUuid(this.field11181);
            if (player8 != null && !player8.isAlive()) {
                this.field11181 = null;
                this.field11184 = 0;
            } else {
                for (Entity entity4 : DELUXE_CLIENT.world.getEntities()) {
                    if (entity4 instanceof PersistentProjectileEntity entity5 && !(entity4 instanceof TridentEntity) && !this.field11180.contains(entity4.getId())) {
                        if (entity5.getOwner() == null) {
                            if (entity5.age > 5) {
                                this.field11180.add(entity4.getId());
                            }
                        } else {
                            this.field11180.add(entity4.getId());
                            if (entity5.getOwner() instanceof PlayerEntity player6 && player6.getUuid().equals(this.field11181) && this.operation3798(player6)) {
                                this.field11184++;
                                ItemStack itemStack9 = entity5.getItemStack();
                                this.field11185 = itemStack9.isEmpty() ? Items.ARROW.getDefaultStack() : itemStack9.copyWithCount(1);
                            }
                        }
                    }
                }
                if (this.field11180.size() > 512) {
                    this.field11180.clear();
                }
            }
        }
    }

    private void operation3803(String text1_2, MutableText value2, MutableText value3) {
        if (this.field11172.isValueRestored1601()) {
            RecoveredType282.operation4874(this.category.getIcon(), text1_2, value2, true);
        }
        if (this.field11171.isValueRestored1601()) {
            ChatUtils.operation2028(ChatUtils.operation2027(TEXT_USETRACKER, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET)).append(value3));
        }
    }

    public static UseTracker getInstance() {
        if (field11162 == null) {
            field11162 = new UseTracker();
        }
        return field11162;
    }

    private void operation3805(String text1_3, MutableText value2_2) {
        this.operation3803(text1_3, value2_2, value2_2);
    }
}
