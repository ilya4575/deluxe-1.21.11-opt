package client.modules.misc;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.KeybindSetting;
import client.settings.ButtonSetting;
import client.ui.ClickGuiScreen;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType17;
import client.utils.ChatUtils;
import client.utils.RecoveredType219;
import client.utils.RecoveredType280;
import client.utils.RecoveredType61;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

@ModuleInfo(name = "AutoCollector", description = "Автоматически собирает нужный инвентарь, скупая предметы пресета на аукционе.", category = Category.MISC)
public final class AutoCollector extends Module {

    private static AutoCollector field2903;

    private static final Pattern field2904 = Pattern.compile(AutoCollector.field3083);

    private static final Pattern field2905 = Pattern.compile(AutoCollector.field3084);

    public KeybindSetting field2906;

    private final ArrayDeque<RecoveredType280.NestedType599> field2907 = new ArrayDeque<>();

    private AutoCollector.NestedType478 field2908 = AutoCollector.NestedType478.IDLE;

    private RecoveredType280.NestedType599 field2909;

    private long field2910;

    private boolean field2911;

    private final ArrayList<AutoCollector.NestedType476> field2912 = new ArrayList<>();

    private final HashSet<Integer> field2913 = new HashSet<>();

    private AutoCollector.NestedType476 field2914;

    private volatile long field2915;

    private long field2916;

    private int field2917;

    private int field2918;

    private int field2919 = -1;

    private int field2920;

    private int field2921 = -1;

    private int field2922 = -1;

    private int field2923;

    private int field2924;

    private boolean field2925;

    private final ArrayList<AutoCollector.NestedType477> field2926 = new ArrayList<>();

    private int field2927;

    private int field2928;

    private int field2929;

    private ItemStack field2930 = ItemStack.EMPTY;

    private int field2931;

    private int field2932;

    private int field2933;

    private SlotActionType field2934;

    private long field2935;

    private final HashSet<String> field2936 = new HashSet<>();

    private int field2937;

    private int field2938 = AutoBuy.field12449[0];

    private boolean field2939;

    private long field2940;

    private AutoCollector.NestedType478 field2941 = AutoCollector.NestedType478.SEARCH;

    private ServerInfo field2942;

    private String field2943;

    private final EventListener<RecoveredType290> field2944 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getWindow() != null) {
            if (this.field2906.operation1984() && this.field2906.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field2911 && !(DELUXE_CLIENT.currentScreen instanceof ChatScreen) && !(DELUXE_CLIENT.currentScreen instanceof RecoveredType61)) {
                RecoveredType219.getInstance().operation2151();
                DELUXE_CLIENT.setScreen(RecoveredType61.instance());
            }
            this.field2911 = this.field2906.operation1984() && this.field2906.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            this.field2940 = System.currentTimeMillis() + field3071;
            if (DELUXE_CLIENT.getCurrentServerEntry() != null) {
                this.field2942 = DELUXE_CLIENT.getCurrentServerEntry();
            }
            if (DELUXE_CLIENT.player.age % 10 == 0 && AuctionHelper.getInstance().operation3484() != null) {
                this.field2943 = AuctionHelper.getInstance().operation3484();
            }
            if (DELUXE_CLIENT.player.age % 10 == 0 && AuctionHelper.getInstance().operation3481() != -1) {
                this.field2938 = AuctionHelper.getInstance().operation3481();
            }
            if (this.field2908 != AutoCollector.NestedType478.IDLE && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
                if (this.field2935 != 0L && System.currentTimeMillis() >= this.field2935) {
                    this.field2935 = 0L;
                    if (this.field2934 != null && DELUXE_CLIENT.player.currentScreenHandler.syncId == this.field2931) {
                        this.field2916 = System.currentTimeMillis();
                        DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.currentScreenHandler.syncId, this.field2932, this.field2933, this.field2934, DELUXE_CLIENT.player);
                    }
                } else if (this.field2908 == AutoCollector.NestedType478.ARRANGE || this.field2908 == AutoCollector.NestedType478.REJOIN_HUB || this.field2908 == AutoCollector.NestedType478.REJOIN_ANARCHY || this.operation1233() || DELUXE_CLIENT.player.getInventory().getEmptySlot() != -1 || (this.field2915 < this.field2916 || System.currentTimeMillis() - this.field2915 < field3072) && System.currentTimeMillis() - this.field2916 < field3073) {
                    if (System.currentTimeMillis() >= this.field2910) {
                        switch(this.field2908) {
                            case SEARCH:
                                if (DELUXE_CLIENT.currentScreen != null) {
                                    this.operation1229();
                                    this.field2910 = System.currentTimeMillis() + field3076;
                                    return;
                                }
                                this.operation1226();
                                this.field2917 = 0;
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah search " + this.field2909.field7580);
                                this.field2908 = AutoCollector.NestedType478.WAIT_LOTS;
                                this.field2910 = System.currentTimeMillis() + field3077;
                                break;
                            case WAIT_LOTS:
                                if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value2_3 && AuctionHelper.getInstance().operation3475(value2_3.getTitle().getString())) {
                                    this.field2908 = AutoCollector.NestedType478.BUY;
                                    this.field2910 = System.currentTimeMillis() + field3080;
                                    break;
                                }
                                if (System.currentTimeMillis() >= this.field2910 + field3078) {
                                    this.field2908 = AutoCollector.NestedType478.SEARCH;
                                    this.field2910 = System.currentTimeMillis() + field3079;
                                }
                                return;
                            case BUY:
                                this.operation1260();
                                break;
                            case ARRANGE:
                                this.operation1236();
                                break;
                            case SELL_PICK:
                            case SELL_SPLIT:
                            case SELL_SEARCH:
                            case SELL_WAIT_LOTS:
                            case SELL_LISTED:
                                this.operation1240();
                                break;
                            case PEEK:
                                this.operation1246();
                                break;
                            case REJOIN_HUB:
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                                this.field2908 = AutoCollector.NestedType478.REJOIN_ANARCHY;
                                this.field2910 = System.currentTimeMillis() + field3081;
                                break;
                            case REJOIN_ANARCHY:
                                if (this.field2943 != null) {
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field2943);
                                }
                                this.field2908 = this.field2941;
                                this.field2910 = System.currentTimeMillis() + field3082;
                        }
                    }
                } else {
                    ChatUtils.operation2021(field3074);
                    this.operation1229();
                    this.field2920 = 80;
                    this.field2908 = AutoCollector.NestedType478.ARRANGE;
                    this.field2910 = System.currentTimeMillis() + field3075;
                }
            }
        }
    };

    private final EventListener<ClientTickEvent> field2945 = value1_2 -> {
        if (value1_2.operation1701() && (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null) && this.field2908 != AutoCollector.NestedType478.IDLE) {
            this.field2910 = System.currentTimeMillis() + field3069;
            if (this.field2942 != null && (DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen || DELUXE_CLIENT.currentScreen instanceof TitleScreen || DELUXE_CLIENT.currentScreen instanceof MultiplayerScreen) && System.currentTimeMillis() >= this.field2940) {
                this.field2940 = System.currentTimeMillis() + field3070;
                if (this.field2908 != AutoCollector.NestedType478.REJOIN_HUB && this.field2908 != AutoCollector.NestedType478.REJOIN_ANARCHY) {
                    this.field2941 = this.operation1256();
                }
                this.field2908 = AutoCollector.NestedType478.REJOIN_ANARCHY;
                ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(this.field2942.address), this.field2942, false, null);
            }
        }
    };

    private final EventListener<RecoveredType145> field2946 = value1_3 -> {
        if (value1_3.operation1880()) {
            if (value1_3.getField4685() instanceof InventoryS2CPacket || value1_3.getField4685() instanceof ScreenHandlerSlotUpdateS2CPacket) {
                this.field2915 = System.currentTimeMillis();
            }
            if (value1_3.getField4685() instanceof GameMessageS2CPacket packet2) {
                if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3041, "")).contains(field3042) || AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3043, "")).contains(field3044)) {
                    DELUXE_CLIENT.execute(() -> this.field2937 = Math.max(0, this.field2937 - 1));
                }
                if (this.field2908 != AutoCollector.NestedType478.IDLE) {
                    if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3045, "")).contains(field3046)) {
                        DELUXE_CLIENT.execute(() -> {
                            if (this.field2908 == AutoCollector.NestedType478.SELL_LISTED) {
                                this.field2937 = Math.min(this.field2938, this.field2937 + 1);
                            }
                        });
                    }
                    if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3047, "")).contains(field3048)) {
                        DELUXE_CLIENT.execute(() -> {
                            this.field2937 = this.field2938;
                            this.field2939 = this.field2908 == AutoCollector.NestedType478.SELL_LISTED;
                        });
                    }
                    if (packet2.content().getString().replaceAll(field3049, "").trim().equalsIgnoreCase(field3050) || packet2.content().getString().replaceAll(field3051, "").trim().equalsIgnoreCase(field3052)) {
                        DELUXE_CLIENT.execute(() -> {
                            if (this.field2908 != AutoCollector.NestedType478.IDLE && this.field2908 != AutoCollector.NestedType478.REJOIN_HUB && this.field2908 != AutoCollector.NestedType478.REJOIN_ANARCHY) {
                                this.field2941 = this.operation1256();
                                this.field2935 = 0L;
                                this.operation1229();
                                this.field2908 = AutoCollector.NestedType478.REJOIN_HUB;
                                this.field2910 = System.currentTimeMillis() + field3066;
                            }
                        });
                    }
                    Matcher value4 = field2905.matcher(packet2.content().getString());
                    if (value4.find()) {
                        DELUXE_CLIENT.execute(() -> {
                            if (this.field2908 != AutoCollector.NestedType478.IDLE && this.field2908 != AutoCollector.NestedType478.ARRANGE && this.field2908 != AutoCollector.NestedType478.SELL_PICK && this.field2908 != AutoCollector.NestedType478.SELL_SPLIT) {
                                this.field2908 = this.operation1233() ? AutoCollector.NestedType478.SELL_SEARCH : AutoCollector.NestedType478.SEARCH;
                                this.field2910 = System.currentTimeMillis() + Long.parseLong(value4.group(1)) * field3064 + field3065;
                            }
                        });
                    } else if (packet2.content().getString().contains(field3053)) {
                        ChatUtils.operation2021(field3054);
                        DELUXE_CLIENT.execute(() -> this.operation1241(false));
                    } else {
                        if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3055, "")).contains(field3056)) {
                            DELUXE_CLIENT.execute(() -> {
                                if (this.field2908 != AutoCollector.NestedType478.IDLE && this.field2908 != AutoCollector.NestedType478.ARRANGE && this.field2908 != AutoCollector.NestedType478.SELL_PICK && this.field2908 != AutoCollector.NestedType478.SELL_SPLIT) {
                                    this.operation1226();
                                    this.operation1229();
                                    this.field2908 = this.operation1233() ? AutoCollector.NestedType478.SELL_SEARCH : AutoCollector.NestedType478.SEARCH;
                                    this.field2910 = System.currentTimeMillis() + field3063;
                                }
                            });
                        }
                        if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3057, "")).contains(field3058)) {
                            DELUXE_CLIENT.execute(() -> this.field2925 = this.field2908 == AutoCollector.NestedType478.SELL_LISTED);
                        }
                        if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field3059, "")).contains(field3060)) {
                            DELUXE_CLIENT.execute(() -> {
                                this.field2910 = Math.max(this.field2910, System.currentTimeMillis() + field3061);
                                this.field2935 = System.currentTimeMillis() + field3062;
                            });
                        }
                    }
                }
            }
        }
    };

    private static final String field2947 = "Открыть меню";

    private static final String field2948 = "Клавиша, которая открывает окно Auto Collector.";

    private static final String field2949 = "Запустить работу";

    private static final String field2950 = "Начать или остановить сбор предметов активного пресета.";

    private static final String field2951 = "Старт/Стоп";

    private static final String field2952 = "&8[&dAutoCollector&8] &fВсе предметы пресета уже собраны.";

    private static final String field2953 = "&8[&dAutoCollector&8] &fМодуль ищет самые дешевые лоты среди тех которые есть, имейте это ввиду, и будьте осторожны!";

    private static final String field2954 = "&8[&dAutoCollector&8] &fРабота модуля была принудительно завершена.";

    private static final long field2955 = 400L;

    private static final String field2956 = "&8[&dAutoCollector&8] &fВсе предметы собраны, раскладываю по слотам.";

    private static final String field2957 = "&8[&dAutoCollector&8] &fВсе предметы собраны, работа завершена.";

    private static final long field2958 = 400L;

    private static final String field2959 = "&8[&dAutoCollector&8] &cВключи модуль AutoCollector, иначе раскладке некому тикать.";

    private static final long field2960 = 300L;

    private static final String field2961 = "&8[&dAutoCollector&8] &fРаскладываю инвентарь по раскладке.";

    private static final long field2962 = 250L;

    private static final String field2963 = "&8[&dAutoCollector&8] &cРаскладка не сошлась, часть предметов осталась на месте.";

    private static final long field2964 = 150L;

    private static final String field2965 = "&8[&dAutoCollector&8] &cРаскладка не сошлась, часть предметов осталась на месте.";

    private static final long field2966 = 150L;

    private static final String field2967 = "&8[&dAutoCollector&8] &fИнвентарь разложен по раскладке.";

    private static final String field2968 = "&8[&dAutoCollector&8] &cНет свободных слотов в инвентаре, освободите место.";

    private static final long field2969 = 400L;

    private static final String TEXT_PUBLICBUKKITVALUES = "PublicBukkitValues";

    private static final String field2970 = "spookyitems:spooky-item";

    private static final long field2971 = 400L;

    private static final String field2972 = "Подтверждение покупки";

    private static final String field2973 = "Подозрительная цена";

    private static final long field2974 = 400L;

    private static final long field2975 = 350L;

    private static final long field2976 = 3000L;

    private static final long field2977 = 400L;

    private static final long field2978 = 90L;

    private static final long field2979 = 3000L;

    private static final long field2980 = 500L;

    private static final int field2981 = Integer.MAX_VALUE;

    private static final int field2982 = Integer.MAX_VALUE;

    private static final String field2983 = "%,d";

    private static final String field2984 = "%,d";

    private static final long field2985 = 450L;

    private static final String field2986 = "следующая страница";

    private static final String field2987 = "предыдущая страница";

    private static final long field2988 = 550L;

    private static final long field2989 = 250L;

    private static final long field2990 = 200L;

    private static final long field2991 = 60L;

    private static final long field2992 = 200L;

    private static final long field2993 = 500L;

    private static final long field2994 = 3000L;

    private static final long field2995 = 400L;

    private static final long field2996 = 90L;

    private static final String field2997 = "%,d";

    private static final String field2998 = "%,d";

    private static final long field2999 = 100L;

    private static final long field3000 = 300L;

    private static final long field3001 = 300L;

    private static final long field3002 = 1500L;

    private static final long field3003 = 90L;

    private static final String field3004 = ".";

    private static final long field3005 = 300L;

    private static final long field3006 = 3000L;

    private static final long field3007 = 400L;

    private static final String field3008 = "(?i)§[0-9a-fk-or]";

    private static final String field3009 = "не актуален";

    private static final String field3010 = "продавец";

    private static final String field3011 = "владелец";

    private static final String field3012 = "(?i)§[0-9a-fk-or]";

    private static final String field3013 = "(?i)§[0-9a-fk-or]";

    private static final String field3014 = "minecraft:sharpness7";

    private static final String field3015 = "minecraft:smite7";

    private static final String field3016 = "minecraft:bane_of_arthropods7";

    private static final String field3017 = "minecraft:density5";

    private static final String field3018 = "minecraft:breach3";

    private static final String field3019 = "minecraft:sweeping_edge3";

    private static final String field3020 = "minecraft:fire_aspect2";

    private static final String field3021 = "minecraft:looting5";

    private static final String field3022 = "minecraft:unbreaking5";

    private static final String field3023 = "minecraft:mending1";

    private static final String field3024 = "spookyenchantments:experienced-enchantment-13";

    private static final String field3025 = "spookyenchantments:detect-enchantment-13";

    private static final String field3026 = "spookyenchantments:poison-enchantment-13";

    private static final String field3027 = "spookyenchantments:oxid-enchantment-12";

    private static final String field3028 = "spookyenchantments:vampir-enchantment-12";

    private static final String field3029 = "(?i)§[0-9a-fk-or]";

    private static final String field3030 = "не актуален";

    private static final String field3031 = "(?i)§[0-9a-fk-or]";

    private static final String TEXT_PUBLICBUKKITVALUES_2 = "PublicBukkitValues";

    private static final String field3032 = "spookyitems:spooky-item";

    private static final String field3033 = "забрать";

    private static final String TEXT_PUBLICBUKKITVALUES_3 = "PublicBukkitValues";

    private static final String field3034 = "spookyitems:spooky-item";

    private static final float field3035 = 0.5F;

    private static final String field3036 = "minecraft:protection5";

    private static final String field3037 = "minecraft:mending1";

    private static final String field3038 = "minecraft:mending2";

    private static final String field3039 = "minecraft:knockback1";

    private static final String field3040 = "minecraft:knockback2";

    private static final String field3041 = "(?i)§[0-9a-fk-or]";

    private static final String field3042 = "у вас купили";

    private static final String field3043 = "(?i)§[0-9a-fk-or]";

    private static final String field3044 = "вы убрали предмет с продажи";

    private static final String field3045 = "(?i)§[0-9a-fk-or]";

    private static final String field3046 = "выставлен на продажу за";

    private static final String field3047 = "(?i)§[0-9a-fk-or]";

    private static final String field3048 = "освободите хранилище или арендуйте больше слотов";

    private static final String field3049 = "(?i)§[0-9a-fk-or]";

    private static final String field3050 = "Данная команда недоступна в режиме AFK";

    private static final String field3051 = "(?i)§[0-9a-fk-or]";

    private static final String field3052 = "Недопустимо нажимать в режиме AFK";

    private static final String field3053 = "У Вас не хватает Монет";

    private static final String field3054 = "&8[&dAutoCollector&8] &cАвтоматическое отключение из-за нехватки баланса на аккаунте.";

    private static final String field3055 = "(?i)§[0-9a-fk-or]";

    private static final String field3056 = "этот товар уже купили";

    private static final String field3057 = "(?i)§[0-9a-fk-or]";

    private static final String field3058 = "максимальная цена на этот товар";

    private static final String field3059 = "(?i)§[0-9a-fk-or]";

    private static final String field3060 = "не так быстро";

    private static final long field3061 = 700L;

    private static final long field3062 = 400L;

    private static final long field3063 = 400L;

    private static final long field3064 = 1000L;

    private static final long field3065 = 700L;

    private static final long field3066 = 400L;

    private static final String field3067 = "(?i)§[0-9a-fk-or]";

    private static final String field3068 = "не актуален";

    private static final long field3069 = 1500L;

    private static final long field3070 = 5000L;

    private static final long field3071 = 5000L;

    private static final long field3072 = 90L;

    private static final long field3073 = 3000L;

    private static final String field3074 = "&8[&dAutoCollector&8] &fНет свободных слотов, раскладываю купленное и продолжаю.";

    private static final long field3075 = 300L;

    private static final long field3076 = 250L;

    private static final long field3077 = 500L;

    private static final long field3078 = 3000L;

    private static final long field3079 = 400L;

    private static final long field3080 = 400L;

    private static final String TEXT_HUB = "hub";

    private static final long field3081 = 1500L;

    private static final long field3082 = 2000L;

    private static final String field3083 = "(\\d+)/(\\d+)";

    private static final String field3084 = "Попробуйте через (\\d+) сек";

    private void operation1226() {
        this.field2912.clear();
        this.field2913.clear();
        this.field2914 = null;
        this.field2919 = -1;
    }

    public void operation1227() {
        if (DELUXE_CLIENT.player != null && this.field2908 == AutoCollector.NestedType478.IDLE) {
            if (!this.isEnabled()) {
                ChatUtils.operation2021(field2959);
            } else {
                this.field2920 = 80;
                this.field2910 = System.currentTimeMillis() + field2960;
                this.field2908 = AutoCollector.NestedType478.ARRANGE;
                ChatUtils.operation2021(field2961);
            }
        }
    }

    public static AutoCollector getInstance() {
        if (field2903 == null) {
            field2903 = new AutoCollector();
        }
        return field2903;
    }

    private void operation1229() {
        if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen) {
            DELUXE_CLIENT.player.closeHandledScreen();
        }
    }

    private boolean operation1232(RecoveredType280.NestedType599 value1_4, ItemStack itemStack2) {
        if (!itemStack2.isOf(value1_4.field7568)) {
            return false;
        } else if (value1_4.field7571 && !AuctionHelper.getInstance().operation3489(itemStack2.getName().getString()).contains(AuctionHelper.getInstance().operation3489(value1_4.field7569))) {
            return false;
        } else if (value1_4.field7568 == Items.TOTEM_OF_UNDYING && !value1_4.field7571 && itemStack2.hasGlint()) {
            return false;
        } else {
            return value1_4.field7583 != null && !((NbtComponent) itemStack2.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES).getString(field2970, "").equals(value1_4.field7583) ? false : value1_4.field7579 == null || RecoveredType17.CHECKER.test(itemStack2, value1_4.field7579);
        }
    }

    private boolean operation1233() {
        return this.field2908 == AutoCollector.NestedType478.SELL_PICK || this.field2908 == AutoCollector.NestedType478.SELL_SPLIT || this.field2908 == AutoCollector.NestedType478.SELL_SEARCH || this.field2908 == AutoCollector.NestedType478.SELL_WAIT_LOTS || this.field2908 == AutoCollector.NestedType478.SELL_LISTED;
    }

    private int operation1234(int intValue1) {
        for (int index2 = 0; index2 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index2++) {
            if (DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2).getStack().isIn(ItemTags.SHULKER_BOXES) && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2).getStack()) > 0 && !AuctionHelper.getInstance().operation3489(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2).getStack().getName().getString().replaceAll(field3008, "")).contains(field3009) && !this.field2936.contains(this.operation1242(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2).getStack())) && !this.operation1261(intValue1, index2, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2).getStack(), false)) {
                return index2;
            }
        }
        return -1;
    }

    private void operation1235(int intValue1_2, int intValue2, SlotActionType value3) {
        this.field2931 = DELUXE_CLIENT.player.currentScreenHandler.syncId;
        this.field2932 = intValue1_2;
        this.field2933 = intValue2;
        this.field2934 = value3;
        DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.currentScreenHandler.syncId, intValue1_2, intValue2, value3, DELUXE_CLIENT.player);
    }

    private void operation1236() {
        if (!RecoveredType121.getInstance().operation1734()) {
            if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen) {
                DELUXE_CLIENT.player.closeHandledScreen();
                this.field2910 = System.currentTimeMillis() + field2962;
            } else if (DELUXE_CLIENT.currentScreen == null) {
                for (RecoveredType280.NestedType599 value2 : RecoveredType280.getInstance().field7479) {
                    if (value2.field7572) {
                        for (int index4 : value2.field7581) {
                            if (!this.operation1232(value2, DELUXE_CLIENT.player.getInventory().getStack(index4))) {
                                int index5 = -1;
                                for (int index6 = 0; index6 < 36; index6++) {
                                    if (!value2.field7581.contains(index6) && this.operation1232(value2, DELUXE_CLIENT.player.getInventory().getStack(index6)) && (index5 == -1 || DELUXE_CLIENT.player.getInventory().getStack(index6).getCount() > DELUXE_CLIENT.player.getInventory().getStack(index5).getCount())) {
                                        index5 = index6;
                                    }
                                }
                                if (index5 != -1) {
                                    if (--this.field2920 < 0) {
                                        ChatUtils.operation2021(field2963);
                                        this.operation1244();
                                        return;
                                    }
                                    if (value2.field7568 == Items.BUNDLE) {
                                        RecoveredType121.getInstance().operation1739(index5, index4, 1);
                                    } else if (index4 >= 36 && index4 <= 39) {
                                        RecoveredType121.getInstance().operation1743(index5, 44 - index4, 1);
                                    } else {
                                        RecoveredType121.getInstance().operation1746(index5, index4, 1);
                                    }
                                    this.field2910 = System.currentTimeMillis() + field2964;
                                    return;
                                }
                            }
                        }
                    }
                }
                for (Entry entry9 : RecoveredType280.getInstance().field7489.entrySet()) {
                    if (RecoveredType280.getInstance().operation2664((Integer) entry9.getKey()) != null && RecoveredType280.getInstance().operation2664((Integer) entry9.getKey()).field7568 == Items.BUNDLE && DELUXE_CLIENT.player.getInventory().getStack((Integer) entry9.getKey()).isOf(Items.BUNDLE)) {
                        ArrayList list10 = new ArrayList();
                        for (int index11 = 0; index11 < ((ArrayList) entry9.getValue()).size(); index11++) {
                            if (!((String) ((ArrayList) entry9.getValue()).get(index11)).isEmpty() && ((ArrayList) entry9.getValue()).indexOf(((ArrayList) entry9.getValue()).get(index11)) == index11 && RecoveredType280.getInstance().operation2665((String) ((ArrayList) entry9.getValue()).get(index11)) != null) {
                                int index12 = 0;
                                for (ItemStack itemStack7 : ((BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack((Integer) entry9.getKey()).getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)).iterate()) {
                                    if (this.operation1232(RecoveredType280.getInstance().operation2665((String) ((ArrayList) entry9.getValue()).get(index11)), itemStack7)) {
                                        index12 += itemStack7.getCount();
                                    }
                                }
                                int index14 = Collections.frequency((Collection<?>) entry9.getValue(), ((ArrayList) entry9.getValue()).get(index11)) - index12 / RecoveredType280.getInstance().operation2660(RecoveredType280.getInstance().operation2665((String) ((ArrayList) entry9.getValue()).get(index11)));
                                for (int index15 = 0; index15 < 36 && index14 > 0; index15++) {
                                    if (index15 != (Integer) entry9.getKey() && !list10.contains(index15) && !RecoveredType280.getInstance().operation2665((String) ((ArrayList) entry9.getValue()).get(index11)).field7581.contains(index15) && this.operation1232(RecoveredType280.getInstance().operation2665((String) ((ArrayList) entry9.getValue()).get(index11)), DELUXE_CLIENT.player.getInventory().getStack(index15))) {
                                        list10.add(index15);
                                        index14--;
                                    }
                                }
                            }
                        }
                        if (!list10.isEmpty()) {
                            if ((this.field2920 = this.field2920 - list10.size()) < 0) {
                                ChatUtils.operation2021(field2965);
                                this.operation1244();
                                return;
                            }
                            RecoveredType121.getInstance().operation1749(list10, (Integer) entry9.getKey(), 1);
                            this.field2910 = System.currentTimeMillis() + field2966;
                            return;
                        }
                    }
                }
                ChatUtils.operation2021(field2967);
                this.operation1244();
            }
        }
    }

    private boolean operation1238(int intValue1_3, boolean flag2) {
        if (this.field2917 >= 12) {
            return false;
        } else {
            for (int index3 = 0; index3 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36; index3++) {
                if (DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3).getStack().getName().getString().toLowerCase(Locale.ROOT).contains(flag2 ? field2986 : field2987)) {
                    this.operation1235(index3, 0, SlotActionType.QUICK_MOVE);
                    this.field2917++;
                    this.field2919 = flag2 ? intValue1_3 + 1 : intValue1_3 - 1;
                    this.field2916 = System.currentTimeMillis();
                    this.field2910 = System.currentTimeMillis() + field2988;
                    return true;
                }
            }
            return false;
        }
    }

    private void operation1240() {
        if (!RecoveredType121.getInstance().operation1734()) {
            if (DELUXE_CLIENT.currentScreen != null && this.field2908 != AutoCollector.NestedType478.SELL_WAIT_LOTS) {
                if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen) {
                    DELUXE_CLIENT.player.closeHandledScreen();
                }
                this.field2910 = System.currentTimeMillis() + field2989;
            } else {
                switch(this.field2908) {
                    case SELL_PICK:
                        if (this.operation1243(this.field2909) <= this.field2909.field7570) {
                            this.operation1248();
                            return;
                        }
                        if (this.field2937 >= this.field2938) {
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cЗаняты все " + this.field2938 + " лотов аукциона, излишек " + this.field2909.field7569 + " оставляю.");
                            this.operation1248();
                            return;
                        }
                        int intValue4 = -1;
                        int intValue6 = -1;
                        for (int index7 = 0; index7 < 36; index7++) {
                            if (this.operation1232(this.field2909, DELUXE_CLIENT.player.getInventory().getStack(index7))) {
                                if (DELUXE_CLIENT.player.getInventory().getStack(index7).getCount() > (this.operation1243(this.field2909) - this.field2909.field7570) * this.field2909.field7582) {
                                    intValue6 = index7;
                                } else if (intValue4 == -1 || DELUXE_CLIENT.player.getInventory().getStack(index7).getCount() > DELUXE_CLIENT.player.getInventory().getStack(intValue4).getCount()) {
                                    intValue4 = index7;
                                }
                            }
                        }
                        if (intValue4 == -1 && intValue6 == -1) {
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cИзлишек " + this.field2909.field7569 + " лежит в броне, второй руке или мешке, оставляю его.");
                            this.operation1248();
                            return;
                        }
                        if (intValue4 == -1 && RecoveredType118.operation1695(0, 35) == -1) {
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cНет места отделить излишек " + this.field2909.field7569 + ", оставляю его.");
                            this.operation1248();
                            return;
                        }
                        if (intValue4 == -1) {
                            this.field2921 = intValue6;
                            this.field2922 = RecoveredType118.operation1695(0, 35);
                            this.field2923 = (this.operation1243(this.field2909) - this.field2909.field7570) * this.field2909.field7582;
                            this.field2924 = this.field2923 + 8;
                            this.field2908 = AutoCollector.NestedType478.SELL_SPLIT;
                            return;
                        }
                        if (intValue4 != RecoveredType118.operation1682()) {
                            RecoveredType121.getInstance().operation1746(intValue4, RecoveredType118.operation1682(), 1);
                        }
                        this.field2908 = AutoCollector.NestedType478.SELL_SEARCH;
                        this.field2910 = System.currentTimeMillis() + field2990;
                        break;
                    case SELL_SPLIT:
                        this.field2910 = System.currentTimeMillis() + field2991;
                        if (--this.field2924 < 0) {
                            if (!DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
                                DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(this.field2922), 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                            }
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cНе смог отделить излишек " + this.field2909.field7569 + ", оставляю его.");
                            this.operation1248();
                            return;
                        }
                        if (DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty() && this.field2923 > 0) {
                            if (this.operation1232(this.field2909, DELUXE_CLIENT.player.getInventory().getStack(this.field2921)) && (DELUXE_CLIENT.player.getInventory().getStack(this.field2922).isEmpty() || this.operation1232(this.field2909, DELUXE_CLIENT.player.getInventory().getStack(this.field2922)))) {
                                DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(this.field2921), 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                                return;
                            }
                            this.field2908 = AutoCollector.NestedType478.SELL_PICK;
                            return;
                        }
                        if (this.field2923 > 0) {
                            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(this.field2922), 1, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                            this.field2923--;
                            return;
                        }
                        if (!DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
                            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(this.field2921), 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                            return;
                        }
                        if (this.field2922 != RecoveredType118.operation1682()) {
                            RecoveredType121.getInstance().operation1746(this.field2922, RecoveredType118.operation1682(), 1);
                        }
                        this.field2908 = AutoCollector.NestedType478.SELL_SEARCH;
                        this.field2910 = System.currentTimeMillis() + field2992;
                        break;
                    case SELL_SEARCH:
                        if (!this.operation1232(this.field2909, DELUXE_CLIENT.player.getMainHandStack())) {
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cИзлишек " + this.field2909.field7569 + " не попал в руку, оставляю его.");
                            this.operation1248();
                            return;
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah search " + this.field2909.field7580);
                        this.field2908 = AutoCollector.NestedType478.SELL_WAIT_LOTS;
                        this.field2910 = System.currentTimeMillis() + field2993;
                        break;
                    case SELL_WAIT_LOTS:
                        if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value1_8 && AuctionHelper.getInstance().operation3475(value1_8.getTitle().getString())) {
                            if (System.currentTimeMillis() - this.field2915 < field2996) {
                                return;
                            }
                            int intValue5 = -1;
                            for (int index3_2 = 0; index3_2 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index3_2++) {
                                if (this.operation1255(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3_2).getStack()) && (intValue5 == -1 || AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3_2).getStack()) / Math.max(1, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3_2).getStack().getCount()) < intValue5)) {
                                    intValue5 = AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3_2).getStack()) / Math.max(1, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index3_2).getStack().getCount());
                                }
                            }
                            DELUXE_CLIENT.player.closeHandledScreen();
                            if (intValue5 == -1) {
                                ChatUtils.operation2021("&8[&dAutoCollector&8] &cНе нашёл лотов для оценки " + this.field2909.field7569 + ", излишек оставляю.");
                                this.operation1248();
                                return;
                            }
                            this.field2925 = false;
                            this.field2939 = false;
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(AutoSell.getInstance().operation2486() + " " + AutoSell.getInstance().operation2493(intValue5));
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &fВыставляю излишек " + DELUXE_CLIENT.player.getMainHandStack().getCount() + " шт. " + this.field2909.field7569 + " за " + String.format(Locale.US, field2997, AutoSell.getInstance().operation2493(intValue5)) + " (" + String.format(Locale.US, field2998, intValue5) + " за шт. на ауке).");
                            this.field2908 = AutoCollector.NestedType478.SELL_LISTED;
                            this.field2910 = System.currentTimeMillis() + field2999;
                            break;
                        }
                        if (System.currentTimeMillis() >= this.field2910 + field2994) {
                            this.field2908 = AutoCollector.NestedType478.SELL_SEARCH;
                            this.field2910 = System.currentTimeMillis() + field2995;
                        }
                        return;
                    case SELL_LISTED:
                        if (this.field2939) {
                            this.field2939 = false;
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cЗаняты все " + this.field2938 + " лотов аукциона, излишек " + this.field2909.field7569 + " оставляю.");
                            this.operation1248();
                            return;
                        }
                        if (this.field2925) {
                            this.field2925 = false;
                            if (DELUXE_CLIENT.player.getMainHandStack().getCount() > 1 && RecoveredType118.operation1695(0, 35) != -1) {
                                DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(RecoveredType118.operation1682()), 1, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                                DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
                                this.field2908 = AutoCollector.NestedType478.SELL_SEARCH;
                                this.field2910 = System.currentTimeMillis() + field3000;
                                return;
                            }
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &cКап цены на " + this.field2909.field7569 + ", делить нечем, излишек оставляю.");
                            this.operation1248();
                            return;
                        }
                        if (!this.operation1232(this.field2909, DELUXE_CLIENT.player.getMainHandStack())) {
                            this.field2908 = AutoCollector.NestedType478.SELL_PICK;
                            this.field2910 = System.currentTimeMillis() + field3001;
                            return;
                        }
                        if (System.currentTimeMillis() < this.field2910 + field3002) {
                            return;
                        }
                        ChatUtils.operation2021("&8[&dAutoCollector&8] &cНе удалось выставить излишек " + this.field2909.field7569 + ", оставляю его.");
                        this.operation1248();
                }
            }
        }
    }

    private void operation1241(boolean flag1) {
        if (this.field2908 == AutoCollector.NestedType478.SELL_SPLIT && DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && !DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
            DELUXE_CLIENT.interactionManager.clickSlot(DELUXE_CLIENT.player.playerScreenHandler.syncId, RecoveredType118.operation1692(this.field2922), 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
        }
        this.field2908 = AutoCollector.NestedType478.IDLE;
        this.field2909 = null;
        this.field2926.clear();
        this.field2936.clear();
        this.field2935 = 0L;
        this.field2907.clear();
        this.operation1226();
        if (flag1) {
            ChatUtils.operation2021(field2954);
        }
    }

    private String operation1242(ItemStack itemStack1) {
        for (Text value3_2 : ((LoreComponent) itemStack1.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
            if (AuctionHelper.getInstance().operation3489(value3_2.getString()).contains(field3010) || AuctionHelper.getInstance().operation3489(value3_2.getString()).contains(field3011)) {
                return AuctionHelper.getInstance().operation3489(value3_2.getString().replaceAll(field3012, "").substring(value3_2.getString().replaceAll(field3013, "").lastIndexOf(58) + 1).trim());
            }
        }
        return "";
    }

    private int operation1243(RecoveredType280.NestedType599 value1_5) {
        int intValue2_4 = 0;
        for (int index3_3 = 0; index3_3 < 41; index3_3++) {
            if (this.operation1232(value1_5, DELUXE_CLIENT.player.getInventory().getStack(index3_3))) {
                intValue2_4 += DELUXE_CLIENT.player.getInventory().getStack(index3_3).getCount();
            }
            for (ItemStack itemStack5 : ((BundleContentsComponent) DELUXE_CLIENT.player.getInventory().getStack(index3_3).getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)).iterate()) {
                if (this.operation1232(value1_5, itemStack5)) {
                    intValue2_4 += itemStack5.getCount();
                }
            }
            if (value1_5.field7568 == Items.MACE) {
                for (ItemStack itemStack7_2 : ((ContainerComponent) DELUXE_CLIENT.player.getInventory().getStack(index3_3).getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)).iterateNonEmpty()) {
                    if (this.operation1232(value1_5, itemStack7_2)) {
                        intValue2_4 += itemStack7_2.getCount();
                    }
                }
            }
        }
        return intValue2_4 / value1_5.field7582;
    }

    private void operation1244() {
        if (this.field2909 == null) {
            this.field2908 = AutoCollector.NestedType478.IDLE;
        } else if (DELUXE_CLIENT.player.getInventory().getEmptySlot() == -1) {
            ChatUtils.operation2021(field2968);
            this.operation1241(false);
        } else {
            this.field2908 = AutoCollector.NestedType478.SEARCH;
            this.field2910 = System.currentTimeMillis() + field2969;
        }
    }

    private void operation1246() {
        if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen && DELUXE_CLIENT.player.currentScreenHandler.syncId != this.field2929 && this.field2915 >= this.field2916 && System.currentTimeMillis() - this.field2915 >= field3003) {
            boolean flag1_2 = false;
            for (int index2_2 = 0; index2_2 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36; index2_2++) {
                if (this.operation1232(this.field2909, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2_2).getStack()) && this.operation1254(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index2_2).getStack())) {
                    flag1_2 = true;
                }
            }
            this.field2926.add(new AutoCollector.NestedType477(this.field2927, this.field2928, this.field2930, flag1_2));
            if (!flag1_2 && !this.operation1242(this.field2930).isEmpty()) {
                this.field2936.add(this.operation1242(this.field2930));
            }
            ChatUtils.operation2021(flag1_2 ? "&8[&dAutoCollector&8] &fВ шалкере лежит " + this.field2909.field7569 + " с нужными чарами, беру лот в расчёт." : "&8[&dAutoCollector&8] &fВ шалкере нужной булавы нет" + (this.operation1242(this.field2930).isEmpty() ? field3004 : ", шалкеры продавца " + this.operation1242(this.field2930) + " больше не открываю."));
            DELUXE_CLIENT.player.closeHandledScreen();
            this.field2908 = AutoCollector.NestedType478.SEARCH;
            this.field2910 = System.currentTimeMillis() + field3005;
        } else {
            if (System.currentTimeMillis() >= this.field2910 + field3006) {
                this.field2926.add(new AutoCollector.NestedType477(this.field2927, this.field2928, this.field2930, false));
                this.operation1229();
                this.field2908 = AutoCollector.NestedType478.SEARCH;
                this.field2910 = System.currentTimeMillis() + field3007;
            }
        }
    }

    private void operation1248() {
        this.field2909 = null;
        this.field2926.clear();
        this.field2936.clear();
        while (!this.field2907.isEmpty()) {
            RecoveredType280.NestedType599 value1_7 = this.field2907.poll();
            if (this.operation1243(value1_7) < value1_7.field7570) {
                this.field2909 = value1_7;
                break;
            }
        }
        if (this.field2909 == null) {
            this.field2908 = RecoveredType280.getInstance().field7479.stream().anyMatch(value0 -> value0.field7572 && !value0.field7581.isEmpty()) ? AutoCollector.NestedType478.ARRANGE : AutoCollector.NestedType478.IDLE;
            this.field2920 = 80;
            this.field2910 = System.currentTimeMillis() + field2955;
            ChatUtils.operation2021(this.field2908 == AutoCollector.NestedType478.ARRANGE ? field2956 : field2957);
        } else {
            this.field2908 = AutoCollector.NestedType478.SEARCH;
            this.field2910 = System.currentTimeMillis() + field2958;
            ChatUtils.operation2021("&8[&dAutoCollector&8] &fПереходим к сбору предмета: " + this.field2909.field7569);
        }
    }

    @Override
    protected void onDisable() {
        this.operation1241(false);
    }

    private void operation1249() {
        if (this.field2908 != AutoCollector.NestedType478.IDLE) {
            this.operation1241(true);
        } else if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            this.field2907.clear();
            this.field2937 = 0;
            for (RecoveredType280.NestedType599 value2_2 : RecoveredType280.getInstance().field7479) {
                if (value2_2.field7572 && value2_2.field7568 == Items.BUNDLE && this.operation1243(value2_2) < value2_2.field7570) {
                    this.field2907.add(value2_2);
                }
            }
            for (RecoveredType280.NestedType599 value4_2 : RecoveredType280.getInstance().field7479) {
                if (value4_2.field7572 && value4_2.field7568 != Items.BUNDLE && this.operation1243(value4_2) < value4_2.field7570) {
                    this.field2907.add(value4_2);
                }
            }
            if (this.field2907.isEmpty()) {
                ChatUtils.operation2021(field2952);
            } else {
                ChatUtils.operation2021(field2953);
                this.operation1248();
            }
        }
    }

    private int operation1250(String text1, int intValue2_2) {
        Matcher value3_3 = field2904.matcher(text1);
        return value3_3.find() ? Integer.parseInt(value3_3.group(intValue2_2)) : 1;
    }

    private boolean operation1254(ItemStack itemStack1_2) {
        HashSet set2 = new HashSet();
        for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry map4 : itemStack1_2.getEnchantments().getEnchantmentEntries()) {
            set2.add(((RegistryEntry) map4.getKey()).getIdAsString() + map4.getIntValue());
        }
        return set2.containsAll(List.of(field3014, field3015, field3016, field3017, field3018, field3019, field3020, field3021, field3022, field3023, field3024, field3025, field3026, field3027, field3028));
    }

    private boolean operation1255(ItemStack itemStack1_3) {
        if (!itemStack1_3.isEmpty() && itemStack1_3.isOf(this.field2909.field7568) && AuctionHelper.getInstance().operation3474(itemStack1_3) > 0) {
            if (AuctionHelper.getInstance().operation3489(itemStack1_3.getName().getString().replaceAll(field3029, "")).contains(field3030)) {
                return false;
            } else if (this.field2909.field7571 && !AuctionHelper.getInstance().operation3489(itemStack1_3.getName().getString().replaceAll(field3031, "")).contains(AuctionHelper.getInstance().operation3489(this.field2909.field7569))) {
                return false;
            } else if (this.field2909.field7568 == Items.MACE && !this.operation1254(itemStack1_3)) {
                return false;
            } else if (this.field2909.field7579 != null && !RecoveredType17.CHECKER.test(itemStack1_3, this.field2909.field7579)) {
                return false;
            } else if (this.field2909.field7583 != null && !((NbtComponent) itemStack1_3.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES_2).getString(field3032, "").equals(this.field2909.field7583)) {
                return false;
            } else if (this.field2909.field7582 > 1 && itemStack1_3.getCount() % this.field2909.field7582 != 0) {
                return false;
            } else if (this.field2909.field7579 != null && itemStack1_3.getMaxCount() > 1 && itemStack1_3.getCount() < this.field2909.field7570 - this.operation1243(this.field2909)) {
                return false;
            } else {
                for (Text value3_4 : ((LoreComponent) itemStack1_3.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
                    if (AuctionHelper.getInstance().operation3489(value3_4.getString()).contains(field3033)) {
                        return false;
                    }
                }
                if (!this.field2909.field7571 && this.field2909.field7579 == null && !((NbtComponent) itemStack1_3.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES_3).getString(field3034, "").isEmpty()) {
                    return false;
                } else if (this.field2909.field7568 == Items.TOTEM_OF_UNDYING && !this.field2909.field7571 && itemStack1_3.hasGlint()) {
                    return false;
                } else if (this.field2909.field7568 == Items.ELYTRA && itemStack1_3.isDamageable() && (float) (itemStack1_3.getMaxDamage() - itemStack1_3.getDamage()) / itemStack1_3.getMaxDamage() < field3035) {
                    return false;
                } else {
                    if (this.field2909.field7574 || this.field2909.field7575 || this.field2909.field7576 || this.field2909.field7577 > 0 || this.field2909.field7578 != 0) {
                        HashSet set5 = new HashSet();
                        for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry map4_2 : itemStack1_3.getEnchantments().getEnchantmentEntries()) {
                            set5.add(((RegistryEntry) map4_2.getKey()).getIdAsString() + map4_2.getIntValue());
                        }
                        if (this.field2909.field7574 && !set5.contains(field3036)) {
                            return false;
                        }
                        if (this.field2909.field7575 && !set5.contains(field3037)) {
                            return false;
                        }
                        if (this.field2909.field7576 && !set5.contains(field3038)) {
                            return false;
                        }
                        if (this.field2909.field7577 > 0 && !set5.contains("minecraft:depth_strider" + this.field2909.field7577)) {
                            return false;
                        }
                        if (this.field2909.field7578 == -1 && !set5.contains(field3039) && !set5.contains(field3040)) {
                            return false;
                        }
                        if (this.field2909.field7578 > 0 && !set5.contains("minecraft:knockback" + this.field2909.field7578)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        } else {
            return false;
        }
    }

    private AutoCollector.NestedType478 operation1256() {
        return this.operation1233() ? AutoCollector.NestedType478.SELL_PICK : (this.field2908 == AutoCollector.NestedType478.ARRANGE ? AutoCollector.NestedType478.ARRANGE : AutoCollector.NestedType478.SEARCH);
    }

    private AutoCollector() {
        this.field2906 = this.addSetting(new KeybindSetting(field2947, field2948));
        this.addSetting(new ButtonSetting(field2949, field2950).operation1478(field2951).withField3624(() -> {
            this.operation1249();
            if (DELUXE_CLIENT.currentScreen instanceof ClickGuiScreen) {
                DELUXE_CLIENT.currentScreen.close();
            }
        }));
    }

    private void operation1260() {
        if (this.operation1243(this.field2909) >= this.field2909.field7570) {
            ChatUtils.operation2021(this.operation1243(this.field2909) > this.field2909.field7570 ? "&8[&dAutoCollector&8] &fПредмет " + this.field2909.field7569 + " приобретен с излишком " + (this.operation1243(this.field2909) - this.field2909.field7570) * this.field2909.field7582 + " шт., выставляю излишек на аукцион." : "&8[&dAutoCollector&8] &fПредмет " + this.field2909.field7569 + " приобретен, перехожу к следующему.");
            this.operation1229();
            if (this.operation1243(this.field2909) <= this.field2909.field7570) {
                this.operation1248();
            } else {
                this.field2908 = AutoCollector.NestedType478.SELL_PICK;
                this.field2910 = System.currentTimeMillis() + field2971;
            }
        } else if (!(DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value1_9 && (value1_9.getTitle().getString().contains(field2972) || value1_9.getTitle().getString().contains(field2973)))) {
            if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value4_3 && AuctionHelper.getInstance().operation3475(value4_3.getTitle().getString())) {
                if (System.currentTimeMillis() - this.field2915 >= field2978 && (this.field2915 >= this.field2916 && (this.field2919 == -1 || this.operation1250(value4_3.getTitle().getString(), 1) == this.field2919) || System.currentTimeMillis() - this.field2916 >= field2979)) {
                    this.field2919 = -1;
                    if (this.field2909.field7568 == Items.MACE && this.operation1234(this.operation1250(value4_3.getTitle().getString(), 1)) != -1) {
                        this.field2927 = this.operation1250(value4_3.getTitle().getString(), 1);
                        this.field2928 = this.operation1234(this.field2927);
                        this.field2930 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(this.field2928).getStack().copy();
                        this.field2929 = DELUXE_CLIENT.player.currentScreenHandler.syncId;
                        this.operation1235(this.field2928, 0, SlotActionType.PICKUP);
                        this.field2916 = System.currentTimeMillis();
                        this.field2908 = AutoCollector.NestedType478.PEEK;
                        this.field2910 = System.currentTimeMillis() + field2980;
                    } else {
                        if (this.field2913.add(this.operation1250(value4_3.getTitle().getString(), 1))) {
                            for (int index6_2 = 0; index6_2 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index6_2++) {
                                if (this.operation1255(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6_2).getStack()) || this.operation1261(this.operation1250(value4_3.getTitle().getString(), 1), index6_2, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6_2).getStack(), true)) {
                                    this.field2912.add(new AutoCollector.NestedType476(this.operation1250(value4_3.getTitle().getString(), 1), DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6_2).getStack().getCount(), AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6_2).getStack())));
                                }
                            }
                        }
                        if (this.field2914 == null) {
                            for (int index7_2 = 1; index7_2 <= Math.min(4, this.operation1250(value4_3.getTitle().getString(), 2)); index7_2++) {
                                if (!this.field2913.contains(index7_2)) {
                                    if (this.operation1238(this.operation1250(value4_3.getTitle().getString(), 1), index7_2 > this.operation1250(value4_3.getTitle().getString(), 1))) {
                                        return;
                                    }
                                    break;
                                }
                            }
                            this.field2918 = AuctionHelper.getInstance().operation3483().orElse(field2981);
                            if (this.field2912.stream().noneMatch(value1x -> value1x.price() <= this.field2918)) {
                                this.field2918 = field2982;
                            }
                            for (AutoCollector.NestedType476 value3_5 : this.field2912) {
                                if (value3_5.price() <= this.field2918 && (this.field2914 == null || this.operation1262(value3_5) < this.operation1262(this.field2914) || this.operation1262(value3_5) == this.operation1262(this.field2914) && value3_5.price() < this.field2914.price())) {
                                    this.field2914 = value3_5;
                                }
                            }
                            if (this.field2914 == null) {
                                ChatUtils.operation2021("&8[&dAutoCollector&8] &fПропускаем предмет " + this.field2909.field7569 + ", ибо нету подходящего.");
                                this.operation1229();
                                this.operation1248();
                                return;
                            }
                            ChatUtils.operation2021("&8[&dAutoCollector&8] &fВыбран лот: " + this.field2914.count() + " шт. за " + String.format(Locale.US, field2983, this.field2914.price()) + " (" + String.format(Locale.US, field2984, this.field2914.price() / this.field2914.count()) + " за шт.), страница " + this.field2914.page() + ".");
                        }
                        if (this.field2914.page() == this.operation1250(value4_3.getTitle().getString(), 1)) {
                            for (int index9 = 0; index9 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index9++) {
                                if ((this.operation1255(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index9).getStack()) || this.operation1261(this.operation1250(value4_3.getTitle().getString(), 1), index9, DELUXE_CLIENT.player.currentScreenHandler.getSlot(index9).getStack(), true)) && DELUXE_CLIENT.player.currentScreenHandler.getSlot(index9).getStack().getCount() == this.field2914.count() && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index9).getStack()) == this.field2914.price()) {
                                    this.operation1235(index9, 0, SlotActionType.QUICK_MOVE);
                                    this.operation1226();
                                    this.field2917 = 0;
                                    this.field2916 = System.currentTimeMillis();
                                    this.field2910 = System.currentTimeMillis() + field2985;
                                    return;
                                }
                            }
                            this.operation1226();
                        } else if (!this.operation1238(this.operation1250(value4_3.getTitle().getString(), 1), this.field2914.page() > this.operation1250(value4_3.getTitle().getString(), 1))) {
                            this.operation1226();
                        }
                    }
                }
            } else {
                if (System.currentTimeMillis() >= this.field2910 + field2976) {
                    this.field2908 = AutoCollector.NestedType478.SEARCH;
                    this.field2910 = System.currentTimeMillis() + field2977;
                }
            }
        } else if (DELUXE_CLIENT.player.currentScreenHandler.slots.stream().anyMatch(value0_2 -> value0_2.hasStack() && AuctionHelper.getInstance().operation3489(value0_2.getStack().getName().getString().replaceAll(field3067, "")).contains(field3068))) {
            DELUXE_CLIENT.player.closeHandledScreen();
            this.field2908 = AutoCollector.NestedType478.SEARCH;
            this.field2910 = System.currentTimeMillis() + field2974;
        } else {
            this.operation1235(0, 0, SlotActionType.QUICK_MOVE);
            this.field2916 = System.currentTimeMillis();
            this.field2910 = System.currentTimeMillis() + field2975;
        }
    }

    private boolean operation1261(int intValue1_4, int intValue2_3, ItemStack itemStack3, boolean flag4) {
        for (AutoCollector.NestedType477 value6 : this.field2926) {
            if (value6.page() == intValue1_4 && value6.slot() == intValue2_3 && (!flag4 || value6.maceInside())) {
                return true;
            }
        }
        return false;
    }

    private double operation1262(AutoCollector.NestedType476 value1_6) {
        return (double) value1_6.price() / Math.min(value1_6.count(), Math.max(1, (this.field2909.field7570 - this.operation1243(this.field2909)) * this.field2909.field7582));
    }

    private record NestedType476(int page, int count, int price) {
    }

    private record NestedType477(int page, int slot, ItemStack lot, boolean maceInside) {
    }

    private static enum NestedType478 {

        IDLE,
        SEARCH,
        WAIT_LOTS,
        BUY,
        ARRANGE,
        SELL_PICK,
        SELL_SPLIT,
        SELL_SEARCH,
        SELL_WAIT_LOTS,
        SELL_LISTED,
        PEEK,
        REJOIN_HUB,
        REJOIN_ANARCHY
    }
}
