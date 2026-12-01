package client.modules.misc;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.KeybindSetting;
import client.settings.RecoveredType213;
import client.settings.NumberSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType33;
import client.utils.RecoveredType98;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "AutoSell", description = "Выставляет предмет из руки на аукцион по минимальной цене с процентом, по второму бинду продаёт весь инвентарь и содержимое шалкеров.", category = Category.MISC)
public final class AutoSell extends Module {

    private static AutoSell field6861;

    private static final Pattern field6862 = Pattern.compile(AutoSell.field7043);

    private static final Pattern field6863 = Pattern.compile(AutoSell.field7044);

    private static final Pattern field6864 = Pattern.compile(AutoSell.field7045);

    private static final Pattern field6865 = Pattern.compile(AutoSell.field7046);

    private static final HashMap<String, String> field6866 = new HashMap<>();

    public NumberSetting field6867;

    public RecoveredType213 field6868;

    public RecoveredType213 field6869;

    public KeybindSetting field6870;

    public KeybindSetting field6871;

    private AutoSell.NestedType585 field6872 = AutoSell.NestedType585.IDLE;

    private final RecoveredType98 field6873 = new RecoveredType98();

    private final HashSet<String> field6874 = new HashSet<>();

    private final HashSet<Integer> field6875 = new HashSet<>();

    private boolean field6876;

    private boolean field6877;

    private boolean field6878;

    private int field6879 = -1;

    private int field6880 = -1;

    private boolean field6881;

    private String field6882 = "";

    private boolean field6883;

    private boolean field6884;

    private int field6885 = -1;

    private int field6886;

    private int field6887;

    private int field6888 = AutoBuy.field12449[0];

    private boolean field6889;

    private boolean field6890;

    private final RecoveredType98 field6891 = new RecoveredType98();

    private ServerInfo field6892;

    private String field6893;

    private final EventListener<RecoveredType290> field6894 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            boolean flag2 = this.field6870.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag2 && !this.field6877) {
                this.operation2485(false);
            }
            this.field6877 = flag2;
            boolean flag3 = this.field6871.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag3 && !this.field6878) {
                this.operation2485(true);
            }
            this.field6878 = flag3;
            this.field6891.operation3616();
            if (DELUXE_CLIENT.getCurrentServerEntry() != null) {
                this.field6892 = DELUXE_CLIENT.getCurrentServerEntry();
            }
            if (DELUXE_CLIENT.player.age % 10 == 0 && AuctionHelper.getInstance().operation3484() != null) {
                this.field6893 = AuctionHelper.getInstance().operation3484();
            }
            if (DELUXE_CLIENT.player.age % 10 == 0 && AuctionHelper.getInstance().operation3481() != -1) {
                this.field6888 = AuctionHelper.getInstance().operation3481();
            }
            switch(this.field6872) {
                case IDLE:
                default:
                    break;
                case PICK:
                    if (RecoveredType121.getInstance().operation1734() || RecoveredType33.getInstance().operation960() || !this.field6873.operation3610(field7031)) {
                        return;
                    }
                    if (DELUXE_CLIENT.currentScreen != null) {
                        DELUXE_CLIENT.player.closeHandledScreen();
                        return;
                    }
                    if (this.field6887 >= this.field6888) {
                        if (!this.field6890) {
                            ChatUtils.operation2021("Заняты все " + this.field6888 + " лотов аукциона, продолжу, когда что-нибудь купят.");
                        }
                        this.field6890 = true;
                        return;
                    }
                    this.field6890 = false;
                    this.field6879 = -1;
                    this.field6880 = -1;
                    for (int index10 = 0; index10 <= 35; index10++) {
                        if (!DELUXE_CLIENT.player.getInventory().getStack(index10).isEmpty()) {
                            if (Block.getBlockFromItem(DELUXE_CLIENT.player.getInventory().getStack(index10).getItem()) instanceof ShulkerBoxBlock) {
                                if (this.field6880 == -1 && !this.field6875.contains(index10)) {
                                    this.field6880 = index10;
                                }
                            } else if (this.field6879 == -1 && !this.field6874.contains(DELUXE_CLIENT.player.getInventory().getStack(index10).getName().getString())) {
                                this.field6879 = index10;
                            }
                        }
                    }
                    if (this.field6879 == -1 && this.field6880 == -1) {
                        this.field6872 = AutoSell.NestedType585.IDLE;
                        return;
                    }
                    if (this.field6879 == -1) {
                        this.field6875.add(this.field6880);
                        RecoveredType118.operation1675(RecoveredType118.operation1692(this.field6880), 1, SlotActionType.PICKUP, false);
                        this.field6873.operation3616();
                        this.field6872 = AutoSell.NestedType585.SHULKER;
                        return;
                    }
                    if (this.field6879 != RecoveredType118.operation1682()) {
                        RecoveredType121.getInstance().operation1746(this.field6879, RecoveredType118.operation1682(), 1);
                    }
                    this.field6873.operation3616();
                    this.field6872 = AutoSell.NestedType585.SEARCH;
                    break;
                case SEARCH:
                    if (RecoveredType121.getInstance().operation1734() || RecoveredType33.getInstance().operation960() || !this.field6873.operation3610(field7032)) {
                        return;
                    }
                    if (DELUXE_CLIENT.player.getMainHandStack().isEmpty()) {
                        this.field6873.operation3616();
                        this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                        return;
                    }
                    this.field6882 = DELUXE_CLIENT.player.getMainHandStack().getName().getString();
                    this.field6881 = false;
                    this.operation2488();
                    this.field6873.operation3616();
                    this.field6872 = AutoSell.NestedType585.WAIT_LOTS;
                    break;
                case WAIT_LOTS:
                    if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value9 && AuctionHelper.getInstance().operation3475(value9.getTitle().getString())) {
                        if (!this.field6873.operation3610(field7035)) {
                            return;
                        }
                        int intValue13 = -1;
                        for (int index6 = 0; index6 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36; index6++) {
                            ItemStack itemStack7 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack();
                            if (!itemStack7.isEmpty() && ItemStack.areItemsEqual(itemStack7, DELUXE_CLIENT.player.getMainHandStack()) && this.operation2479(itemStack7, DELUXE_CLIENT.player.getMainHandStack()) && AuctionHelper.getInstance().operation3474(itemStack7) > 0 && !AuctionHelper.getInstance().operation3489(itemStack7.getName().getString()).contains(field7036) && !this.operation2505(itemStack7) && (intValue13 == -1 || AuctionHelper.getInstance().operation3474(itemStack7) / Math.max(1, itemStack7.getCount()) < intValue13)) {
                                intValue13 = AuctionHelper.getInstance().operation3474(itemStack7) / Math.max(1, itemStack7.getCount());
                            }
                        }
                        if (intValue13 == -1) {
                            if (!this.field6873.operation3610(field7037)) {
                                return;
                            }
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field6874.add(this.field6882);
                            this.field6873.operation3616();
                            this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                            return;
                        }
                        DELUXE_CLIENT.player.closeHandledScreen();
                        this.field6886 = intValue13;
                        this.field6883 = false;
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.operation2486() + " " + this.operation2493(intValue13));
                        this.field6873.operation3616();
                        this.field6872 = AutoSell.NestedType585.AFTER_SELL;
                        break;
                    }
                    if (!this.field6881 && this.field6873.operation3610(field7033) && DELUXE_CLIENT.currentScreen == null) {
                        this.field6881 = true;
                        this.operation2488();
                        return;
                    }
                    if (!this.field6873.operation3610(field7034)) {
                        return;
                    }
                    this.field6874.add(this.field6882);
                    this.field6873.operation3616();
                    this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                    return;
                case AFTER_SELL:
                    if (!this.field6873.operation3610(field7038)) {
                        return;
                    }
                    if (this.field6889) {
                        this.field6889 = false;
                        this.field6884 = false;
                        if (!this.field6876) {
                            ChatUtils.operation2021("Заняты все " + this.field6888 + " лотов аукциона, &7" + this.field6882 + "&r не выставлен.");
                        }
                        this.field6873.operation3616();
                        this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                        return;
                    }
                    if (this.field6883) {
                        this.field6883 = false;
                        if (DELUXE_CLIENT.player.getMainHandStack().getCount() > 1 && RecoveredType118.operation1695(0, 35) != -1) {
                            this.field6885 = RecoveredType118.operation1695(0, 35);
                            RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1682()), 1, SlotActionType.PICKUP, false);
                            RecoveredType118.operation1675(RecoveredType118.operation1692(this.field6885), 0, SlotActionType.PICKUP, false);
                            this.field6884 = true;
                            this.field6873.operation3616();
                            return;
                        }
                        this.field6874.add(this.field6882);
                        this.field6873.operation3616();
                        this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                        return;
                    }
                    if (this.field6884) {
                        if (!this.field6873.operation3610(field7039)) {
                            return;
                        }
                        this.field6884 = false;
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.operation2486() + " " + this.operation2493(this.field6886));
                        this.field6873.operation3616();
                        return;
                    }
                    if (!DELUXE_CLIENT.player.getMainHandStack().isEmpty() && DELUXE_CLIENT.player.getMainHandStack().getName().getString().equals(this.field6882)) {
                        if (!this.field6873.operation3610(field7040)) {
                            return;
                        }
                        this.field6874.add(this.field6882);
                    }
                    this.field6873.operation3616();
                    if (!this.field6876 && this.field6885 != -1 && !this.field6874.contains(this.field6882) && !DELUXE_CLIENT.player.getInventory().getStack(this.field6885).isEmpty()) {
                        int intValue8 = this.field6885;
                        RecoveredType121.getInstance().operation1746(intValue8, RecoveredType118.operation1682(), 1);
                        this.field6885 = -1;
                        this.field6872 = AutoSell.NestedType585.SEARCH;
                        return;
                    }
                    this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.IDLE;
                    break;
                case SHULKER:
                    if (RecoveredType121.getInstance().operation1734() || RecoveredType33.getInstance().operation960()) {
                        return;
                    }
                    if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value4_3 && !AuctionHelper.getInstance().operation3475(value4_3.getTitle().getString())) {
                        if (!this.field6873.operation3610(field7042)) {
                            return;
                        }
                        if (RecoveredType118.operation1695(0, 35) == -1) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field6873.operation3616();
                            this.field6872 = AutoSell.NestedType585.PICK;
                            return;
                        }
                        for (int index11 = 0; index11 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36; index11++) {
                            if (DELUXE_CLIENT.player.currentScreenHandler.getSlot(index11).hasStack()) {
                                RecoveredType118.operation1675(index11, 0, SlotActionType.QUICK_MOVE, false);
                                this.field6873.operation3616();
                                return;
                            }
                        }
                        DELUXE_CLIENT.player.closeHandledScreen();
                        this.field6873.operation3616();
                        this.field6872 = AutoSell.NestedType585.PICK;
                        break;
                    }
                    if (!this.field6873.operation3610(field7041)) {
                        return;
                    }
                    if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                        RecoveredType118.operation1675(RecoveredType118.operation1692(this.field6880), 0, SlotActionType.PICKUP, false);
                    }
                    this.field6873.operation3616();
                    this.field6872 = AutoSell.NestedType585.PICK;
                    return;
                case REJOIN_HUB:
                    if (!this.field6873.operation3610(field7028)) {
                        return;
                    }
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                    this.field6873.operation3616();
                    this.field6872 = AutoSell.NestedType585.REJOIN_ANARCHY;
                    break;
                case REJOIN_ANARCHY:
                    if (!this.field6873.operation3610(field7029)) {
                        return;
                    }
                    if (this.field6893 != null) {
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field6893);
                    }
                    this.field6873.operation3616();
                    this.field6872 = AutoSell.NestedType585.REJOIN_RESUME;
                    break;
                case REJOIN_RESUME:
                    if (!this.field6873.operation3610(field7030)) {
                        return;
                    }
                    this.field6873.operation3616();
                    this.field6872 = this.field6876 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.SEARCH;
            }
        }
    };

    private final EventListener<RecoveredType145> field6895 = value1_2 -> {
        if (value1_2.operation1880() && value1_2.getField4685() instanceof GameMessageS2CPacket packet2) {
            if (field6864.matcher(AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field7016, ""))).matches()) {
                this.field6887 = Math.max(0, this.field6887 - 1);
            }
            if (this.field6872 != AutoSell.NestedType585.IDLE) {
                Matcher value4 = field6865.matcher(AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field7017, "")));
                if ((this.field6872 == AutoSell.NestedType585.SEARCH || this.field6872 == AutoSell.NestedType585.WAIT_LOTS || this.field6872 == AutoSell.NestedType585.AFTER_SELL) && value4.find()) {
                    this.field6884 = false;
                    this.field6883 = false;
                    this.field6873.operation3611(Long.parseLong(value4.group(1)) * field7018 + field7019);
                    this.field6872 = AutoSell.NestedType585.SEARCH;
                } else {
                    if (this.field6872 == AutoSell.NestedType585.AFTER_SELL && field6862.matcher(AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field7020, ""))).matches()) {
                        this.field6883 = true;
                    }
                    if (this.field6872 == AutoSell.NestedType585.AFTER_SELL && field6863.matcher(AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field7021, ""))).matches()) {
                        this.field6887 = Math.min(this.field6888, this.field6887 + 1);
                    }
                    if (AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field7022, "")).contains(field7023)) {
                        this.field6887 = this.field6888;
                        this.field6889 = this.field6872 == AutoSell.NestedType585.AFTER_SELL;
                    }
                    if (this.field6872 != AutoSell.NestedType585.REJOIN_HUB && this.field6872 != AutoSell.NestedType585.REJOIN_ANARCHY && this.field6872 != AutoSell.NestedType585.REJOIN_RESUME && (packet2.content().getString().replaceAll(field7024, "").trim().equalsIgnoreCase(field7025) || packet2.content().getString().replaceAll(field7026, "").trim().equalsIgnoreCase(field7027))) {
                        this.field6884 = false;
                        this.field6873.operation3616();
                        this.field6872 = AutoSell.NestedType585.REJOIN_HUB;
                    }
                }
            }
        }
    };

    private final EventListener<ClientTickEvent> field6896 = value1_3 -> {
        if (value1_3.operation1701() && (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null) && this.field6872 != AutoSell.NestedType585.IDLE) {
            this.field6873.operation3616();
            if (this.field6892 != null && (DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen || DELUXE_CLIENT.currentScreen instanceof TitleScreen || DELUXE_CLIENT.currentScreen instanceof MultiplayerScreen) && this.field6891.operation3610(field7015)) {
                this.field6891.operation3616();
                this.field6872 = AutoSell.NestedType585.REJOIN_ANARCHY;
                ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(this.field6892.address), this.field6892, false, null);
            }
        }
    };

    private static final HashMap<String, String> field6897 = new HashMap<>();

    private static final HashMap<String, String> field6898 = new HashMap<>();

    private static final String field6899 = "Процент к цене";

    private static final String field6900 = "Сколько процентов накинуть на минимальную цену лота, минус выставлять дешевле.";

    private static final String field6901 = "%";

    private static final String field6902 = "Команда поиска";

    private static final String field6903 = "Команда, к которой допишется имя предмета из руки.";

    private static final String TEXT_AH_SEARCH = "ah search";

    private static final String field6904 = "Команда продажи";

    private static final String field6905 = "Команда, к которой допишется посчитанная цена.";

    private static final String TEXT_AH_SELL = "ah sell";

    private static final String field6906 = "Продать с руки";

    private static final String field6907 = "Выставляет предмет из главной руки.";

    private static final String field6908 = "Продать инвентарь";

    private static final String field6909 = "Выставляет весь инвентарь и содержимое шалкеров, сами шалкеры не продаёт.";

    private static final String TEXT_AH_SEARCH_2 = "ah search";

    private static final String field6910 = "/";

    private static final String field6911 = "Зелье силы";

    private static final String field6912 = "Зелье исцеления";

    private static final String TEXT_AH_SEARCH_3 = "ah search";

    private static final String field6913 = "/";

    private static final String field6914 = " II";

    private static final String field6915 = " III";

    private static final String field6916 = " IV";

    private static final String field6917 = " V";

    private static final String field6918 = " VI";

    private static final String field6919 = " VII";

    private static final String field6920 = " VIII";

    private static final String field6921 = " IX";

    private static final String field6922 = " X";

    private static final String field6923 = "Мгновенное исцеление";

    private static final String field6924 = "Исцеление";

    private static final String field6925 = "\\s*\\(.*";

    private static final String field6926 = "\n";

    private static final String field6927 = "(?i)(Сфера|Талисман) (Хаоса|Сатира|Бестии|Ареса|Гидры|Икара|Титана|Эрида|Крушителя|Раздора|Тирана|Ярости|Вихря|Мрака|Карателя|Демона)";

    private static final String field6928 = "minecraft:mending";

    private static final String field6929 = "minecraft:unbreaking";

    private static final String field6930 = "minecraft:protection";

    private static final String field6931 = "minecraft:thorns";

    private static final String field6932 = "Шлем Крушителя";

    private static final String field6933 = "Нагрудник Крушителя";

    private static final String field6934 = "Поножи Крушителя";

    private static final String field6935 = "Ботинки Крушителя";

    private static final String field6936 = "[★]";

    private static final String field6937 = "оригинальный предмет";

    private static final String field6938 = "детекция";

    private static final String field6939 = "окисление";

    private static final String field6940 = "вампиризм";

    private static final String field6941 = "опытный";

    private static final String field6942 = "яд";

    private static final long field6943 = 3L;

    private static final String field6944 = "Меч Крушителя";

    private static final String field6945 = "[★]";

    private static final String field6946 = "оригинальный предмет";

    private static final String field6947 = "паутина";

    private static final String field6948 = "магнит";

    private static final String field6949 = "пингер";

    private static final String field6950 = "опытный";

    private static final String field6951 = "авто-плавка";

    private static final String field6952 = "бульдозер";

    private static final String field6953 = "Кирка Крушителя";

    private static final String field6954 = "нерушимая клетка";

    private static final String field6955 = "Трапка";

    private static final String field6956 = "ледяная сфера";

    private static final String field6957 = "Снежок заморозка";

    private static final String field6958 = "божественная аура";

    private static final String field6959 = "Божья аура";

    private static final String field6960 = "нерушимая стена";

    private static final String field6961 = "Пласт";

    private static final String field6962 = "световая вспышка";

    private static final String field6963 = "Явная пыль";

    private static final String field6964 = "звуковая волна";

    private static final String field6965 = "Дезориентация";

    private static final String TEXT_EFFECT_ITEM_SMERCH = "effect-item-smerch";

    private static final String field6966 = "Огненный смерч";

    private static final String TEXT_MACE_KRYSHITEL = "mace-kryshitel";

    private static final String field6967 = "Булава Крушителя";

    private static final String TEXT_TNT_ITEM_WHITE = "tnt-item-white";

    private static final String TEXT_TNT___TIER_WHITE = "TNT - TIER WHITE";

    private static final String TEXT_TNT_ITEM_BLACK = "tnt-item-black";

    private static final String TEXT_TNT___TIER_BLACK = "TNT - TIER BLACK";

    private static final String TEXT_TRAP_SKIN_ITEM_DRAGON = "trap-skin-item-dragon";

    private static final String field6968 = "Драконий скин";

    private static final String TEXT_TRAP_SKIN_ITEM_INEVITABLE = "trap-skin-item-inevitable";

    private static final String field6969 = "Неизбежный скин";

    private static final int field6970 = 4132250;

    private static final String field6971 = "снотворное";

    private static final String field6972 = "Снотворное";

    private static final int field6973 = 8388608;

    private static final String field6974 = "ассасин";

    private static final String field6975 = "Зелье Ассасина";

    private static final int field6976 = 9109504;

    private static final int field6977 = 16747520;

    private static final String field6978 = "гнева";

    private static final String field6979 = "Зелье Гнева";

    private static final String field6980 = "палладин";

    private static final String field6981 = "Зелье Палладина";

    private static final String field6982 = "святая вода";

    private static final String field6983 = "Святая вода";

    private static final String field6984 = "радиации";

    private static final String field6985 = "Зелье Радиации";

    private static final String TEXT_PUBLICBUKKITVALUES = "PublicBukkitValues";

    private static final String field6986 = "spookystash:stash_id";

    private static final String TEXT_ARMORS = "armors";

    private static final String TEXT_WEAPONS = "weapons";

    private static final String TEXT_SPHERES = "spheres";

    private static final String TEXT_RESOURCES = "resources";

    private static final String TEXT_TOOLS = "tools";

    private static final String field6987 = "Отмычка к Броне";

    private static final String field6988 = "Отмычка к Оружию";

    private static final String field6989 = "Отмычка к Сферам";

    private static final String field6990 = "Отмычка к Ресурсам";

    private static final String field6991 = "Отмычка к Инструментам";

    private static final String field6992 = "\n";

    private static final String TEXT_SPOOKY_ITEM = "spooky-item";

    private static final String TEXT_PUBLICBUKKITVALUES_2 = "PublicBukkitValues";

    private static final String field6993 = "spookyitems:spooky-item";

    private static final String field6994 = "\n";

    private static final String field6995 = "[^\\p{L} ]";

    private static final String field6996 = " ";

    private static final String field6997 = " +";

    private static final String field6998 = " ";

    private static final String field6999 = " ";

    private static final String field7000 = "\\d+$";

    private static final String field7001 = "^.*?(\\d+)$";

    private static final String field7002 = "$1";

    private static final String field7003 = "оригинальный предмет";

    private static final String field7004 = "забрать";

    private static final String field7005 = "продавец";

    private static final String field7006 = "владелец";

    private static final String TEXT_PUBLICBUKKITVALUES_3 = "PublicBukkitValues";

    private static final String field7007 = "spookyenchantments:";

    private static final String TEXT_LVL = "lvl";

    private static final float field7008 = 100.0F;

    private static final String field7009 = "minecraft:knockback";

    private static final String field7010 = "minecraft:knockback";

    private static final String field7011 = "minecraft:mending";

    private static final float field7012 = 1.1F;

    private static final String TEXT_AH_SELL_2 = "ah sell";

    private static final String field7013 = "/";

    private static final int field7014 = 16777215;

    private static final long field7015 = 5000L;

    private static final String field7016 = "(?i)§[0-9a-fk-or]";

    private static final String field7017 = "(?i)§[0-9a-fk-or]";

    private static final long field7018 = 1000L;

    private static final long field7019 = 500L;

    private static final String field7020 = "(?i)§[0-9a-fk-or]";

    private static final String field7021 = "(?i)§[0-9a-fk-or]";

    private static final String field7022 = "(?i)§[0-9a-fk-or]";

    private static final String field7023 = "освободите хранилище или арендуйте больше слотов";

    private static final String field7024 = "(?i)§[0-9a-fk-or]";

    private static final String field7025 = "Данная команда недоступна в режиме AFK";

    private static final String field7026 = "(?i)§[0-9a-fk-or]";

    private static final String field7027 = "Недопустимо нажимать в режиме AFK";

    private static final long field7028 = 400L;

    private static final String TEXT_HUB = "hub";

    private static final long field7029 = 1500L;

    private static final long field7030 = 800L;

    private static final long field7031 = 1500L;

    private static final long field7032 = 200L;

    private static final long field7033 = 600L;

    private static final long field7034 = 1800L;

    private static final long field7035 = 250L;

    private static final String field7036 = "не актуален";

    private static final long field7037 = 600L;

    private static final long field7038 = 100L;

    private static final long field7039 = 300L;

    private static final long field7040 = 700L;

    private static final long field7041 = 800L;

    private static final long field7042 = 200L;

    private static final String field7043 = ".*максимальная цена на этот товар.*";

    private static final String field7044 = ".*выставлен на продажу за.*";

    private static final String field7045 = ".*(у вас купили|вы убрали предмет с продажи).*";

    private static final String field7046 = "попробуйте\\s+через\\s+(\\d+)\\s*сек";

    private static final String field7047 = "minecraft:trident minecraft:channeling1 minecraft:fire_aspect2 minecraft:impaling5 minecraft:loyalty3 minecraft:mending1 minecraft:sharpness7 minecraft:unbreaking5";

    private static final String field7048 = "Трезубец Крушителя";

    private static final String field7049 = "minecraft:crossbow minecraft:mending1 minecraft:multishot1 minecraft:piercing5 minecraft:quick_charge3 minecraft:unbreaking3";

    private static final String field7050 = "Арбалет Крушителя";

    private static final String field7051 = "minecraft:bow minecraft:flame1 minecraft:infinity1 minecraft:mending1 minecraft:power5 minecraft:unbreaking5";

    private static final String field7052 = "Лук Крушителя";

    private static final String field7053 = "minecraft:elytra minecraft:mending1 minecraft:unbreaking5";

    private static final String field7054 = "Элитры Крушителя";

    private static final String field7055 = "Хаос искажает реальность";

    private static final String field7056 = "сфера Хаоса";

    private static final String field7057 = "Шёпот Сатира звучит";

    private static final String field7058 = "сфера Сатира";

    private static final String field7059 = "Звериная дикая мощь";

    private static final String field7060 = "сфера Бестии";

    private static final String field7061 = "Дух Ареса пылает внутри";

    private static final String field7062 = "сфера Ареса";

    private static final String field7063 = "Живучесть темных глубин";

    private static final String field7064 = "сфера Гидры";

    private static final String field7065 = "Хранит волю Икара";

    private static final String field7066 = "сфера Икара";

    private static final String field7067 = "Мощь Титанов крепка";

    private static final String field7068 = "сфера Титана";

    private static final String field7069 = "Холод Эриды вечен";

    private static final String field7070 = "сфера Эрида";

    private static final String field7071 = "Несокрушимая мощь";

    private static final String field7072 = "талисман Крушителя";

    private static final String field7073 = "Раздор жаждает хаоса";

    private static final String field7074 = "талисман Раздора";

    private static final String field7075 = "Тиран подавляет слабых";

    private static final String field7076 = "талисман Тирана";

    private static final String field7077 = "Чистая, дикая агрессия";

    private static final String field7078 = "талисман Ярости";

    private static final String field7079 = "Вихрь не знает покоя";

    private static final String field7080 = "талисман Вихря";

    private static final String field7081 = "Мрак сгущается рядом";

    private static final String field7082 = "талисман Мрака";

    private static final String field7083 = "Несёт строгий приговор";

    private static final String field7084 = "талисман Карателя";

    private static final String field7085 = "Печать разжигает ярость";

    private static final String field7086 = "талисман Демона";

    private static final String field7087 = "Легендарный символ";

    private static final String field7088 = "талисман Крушителя";

    private static final String field7089 = "Мрак сгущ";

    private static final String field7090 = "талисман Мрака";

    private static final String field7091 = "Раздор жажд";

    private static final String field7092 = "талисман Раздора";

    private static final String field7093 = "Иссушение III (0:05)";

    private static final String field7094 = "Мучительная стрела";

    private static final String field7095 = "Мучительная стрела";

    private static final String field7096 = "Мучительная стрела";

    private static final String field7097 = "Замедление III (0:03)";

    private static final String field7098 = "Стрела Зевса";

    private static final String field7099 = "Стрела Зевса";

    private static final String field7100 = "Стрела Зевса";

    private static final String field7101 = "Тошнота (0:05)";

    private static final String field7102 = "Кровавая стрела";

    private static final String field7103 = "Кровавая стрела";

    private static final String field7104 = "Кровавая стрела";

    private static final String field7105 = "Стрела обледенения";

    private static final String field7106 = "Стрела обледенения";

    private static final String field7107 = "Спешка III (0:05)";

    private static final String field7108 = "Световая стрела";

    private static final String field7109 = "Световая стрела";

    private static final String field7110 = "Световая стрела";

    private static final String field7111 = "Замедление V (0:07)";

    private static final String field7112 = "Стрела терапии";

    private static final String field7113 = "Стрела терапии";

    private static final String field7114 = "Стрела терапии";

    private static final String field7115 = "Замедление III\nИссушение III\nОтравление III";

    private static final String field7116 = "Мучительная стрела";

    private static final String field7117 = "Замедление III\nМоментальный урон II";

    private static final String field7118 = "стрела Зевса";

    private static final String field7119 = "Слабость III\nСлепота\nТошнота\nУтомление";

    private static final String field7120 = "Кровавая стрела";

    private static final String field7121 = "Скорость V\nСлепота\nСпешка III";

    private static final String field7122 = "Световая стрела";

    private static final String field7123 = "Замедление V\nИсцеление\nСлабость";

    private static final String field7124 = "стрела терапии";

    private static final String field7125 = "Замедление IX\nУтомление III";

    private static final String field7126 = "стрела обледенения";

    private static final String field7127 = "Замедление potion.potency.8\nУтомление III";

    private static final String field7128 = "стрела обледенения";

    private boolean operation2476(ItemStack itemStack1, int intValue2) {
        return itemStack1.get(DataComponentTypes.CUSTOM_NAME) != null && ((Text) itemStack1.get(DataComponentTypes.CUSTOM_NAME)).visit((value1x, value2x) -> value1x.getColor() != null && (value1x.getColor().getRgb() & field7014) == intValue2 ? Optional.of(true) : Optional.empty(), Style.EMPTY).isPresent();
    }

    private String operation2477(ItemStack itemStack1_2) {
        return itemStack1_2.get(DataComponentTypes.CUSTOM_NAME) == null ? "" : AuctionHelper.getInstance().operation3489(Formatting.strip(((Text) itemStack1_2.get(DataComponentTypes.CUSTOM_NAME)).getString())).replace('ё', 'е');
    }

    private boolean operation2479(ItemStack itemStack1_3, ItemStack itemStack2) {
        if (this.operation2483(itemStack1_3) != this.operation2483(itemStack2)) {
            return false;
        } else if (!this.operation2490(itemStack2).isEmpty()) {
            return this.operation2490(itemStack2).equals(this.operation2490(itemStack1_3));
        } else if (!this.operation2487(itemStack2).isEmpty()) {
            return this.operation2487(itemStack2).equals(this.operation2487(itemStack1_3));
        } else if (!this.operation2489(itemStack2).isEmpty()) {
            return this.operation2489(itemStack2).equals(this.operation2489(itemStack1_3));
        } else {
            return !this.operation2481(itemStack2).isEmpty() ? this.operation2481(itemStack2).equals(this.operation2481(itemStack1_3)) : itemStack1_3.getEnchantments().equals(itemStack2.getEnchantments()) && ((ItemEnchantmentsComponent) itemStack1_3.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).equals(itemStack2.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)) && this.operation2501(itemStack1_3).equals(this.operation2501(itemStack2)) && this.operation2499(itemStack1_3).equals(this.operation2499(itemStack2));
        }
    }

    private String operation2480(ItemStack itemStack1_4) {
        return AuctionHelper.getInstance().operation3489(((LoreComponent) itemStack1_4.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines().stream().map(value0 -> Formatting.strip(value0.getString())).collect(Collectors.joining(field6992))).replace('ё', 'е');
    }

    private String operation2481(ItemStack itemStack1_5) {
        for (Entry entry3 : field6866.entrySet()) {
            if (this.operation2492(itemStack1_5, (String) entry3.getKey())) {
                return (String) entry3.getValue();
            }
        }
        return "";
    }

    public static AutoSell getInstance() {
        if (field6861 == null) {
            field6861 = new AutoSell();
        }
        return field6861;
    }

    private boolean operation2483(ItemStack itemStack1_6) {
        for (Text value3 : ((LoreComponent) itemStack1_6.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
            if (AuctionHelper.getInstance().operation3489(Formatting.strip(value3.getString())).contains(field7003)) {
                return true;
            }
        }
        return false;
    }

    private void operation2485(boolean flag1) {
        if (this.field6872 != AutoSell.NestedType585.IDLE) {
            this.field6872 = AutoSell.NestedType585.IDLE;
        } else {
            this.field6876 = flag1;
            this.field6874.clear();
            this.field6875.clear();
            this.field6887 = 0;
            this.field6889 = false;
            this.field6890 = false;
            this.field6883 = false;
            this.field6884 = false;
            this.field6885 = -1;
            this.field6873.operation3616();
            this.field6872 = flag1 ? AutoSell.NestedType585.PICK : AutoSell.NestedType585.SEARCH;
        }
    }

    public String operation2486() {
        return this.field6869.getValueRestored5059().isBlank() ? TEXT_AH_SELL_2 : (this.field6869.getValueRestored5059().trim().startsWith(field7013) ? this.field6869.getValueRestored5059().trim().substring(1) : this.field6869.getValueRestored5059().trim());
    }

    private String operation2487(ItemStack itemStack1_7) {
        if (!itemStack1_7.isOf(Items.TIPPED_ARROW)) {
            return "";
        } else {
            String[] text2_3 = new String[] { "", field6914, field6915, field6916, field6917, field6918, field6919, field6920, field6921, field6922 };
            ArrayList list3 = new ArrayList();
            if (itemStack1_7.get(DataComponentTypes.POTION_CONTENTS) != null) {
                for (StatusEffectInstance value5 : ((PotionContentsComponent) itemStack1_7.get(DataComponentTypes.POTION_CONTENTS)).getEffects()) {
                    list3.add(((StatusEffect) value5.getEffectType().value()).getName().getString().replace(field6923, field6924) + text2_3[Math.max(0, Math.min(9, value5.getAmplifier()))]);
                }
            }
            if (list3.isEmpty() && itemStack1_7.get(DataComponentTypes.LORE) != null) {
                for (Text value7 : ((LoreComponent) itemStack1_7.get(DataComponentTypes.LORE)).lines()) {
                    if (Formatting.strip(value7.getString()).trim().isEmpty()) {
                        break;
                    }
                    list3.add(Formatting.strip(value7.getString()).trim().replaceAll(field6925, ""));
                }
            }
            Collections.sort(list3);
            return String.join(field6926, list3);
        }
    }

    private void operation2488() {
        if (DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.getMainHandStack().isEmpty()) {
            PotionContentsComponent value1_4 = (PotionContentsComponent) DELUXE_CLIENT.player.getMainHandStack().get(DataComponentTypes.POTION_CONTENTS);
            if (value1_4 != null && this.operation2490(DELUXE_CLIENT.player.getMainHandStack()).isEmpty()) {
                for (StatusEffectInstance value3_2 : value1_4.getEffects()) {
                    if (value3_2.getEffectType().value() == StatusEffects.INSTANT_HEALTH.value() || value3_2.getEffectType().value() == StatusEffects.STRENGTH.value()) {
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand((this.field6868.getValueRestored5059().isBlank() ? TEXT_AH_SEARCH_2 : (this.field6868.getValueRestored5059().trim().startsWith(field6910) ? this.field6868.getValueRestored5059().trim().substring(1) : this.field6868.getValueRestored5059().trim())) + " " + (value3_2.getEffectType().value() == StatusEffects.STRENGTH.value() ? field6911 : field6912));
                        return;
                    }
                }
            }
            if (!this.operation2495(DELUXE_CLIENT.player.getMainHandStack()).isEmpty()) {
                DELUXE_CLIENT.player.networkHandler.sendChatCommand((this.field6868.getValueRestored5059().isBlank() ? TEXT_AH_SEARCH_3 : (this.field6868.getValueRestored5059().trim().startsWith(field6913) ? this.field6868.getValueRestored5059().trim().substring(1) : this.field6868.getValueRestored5059().trim())) + " " + this.operation2495(DELUXE_CLIENT.player.getMainHandStack()));
            }
        }
    }

    private String operation2489(ItemStack itemStack1_8) {
        Matcher value2 = Pattern.compile(field6927).matcher(Formatting.strip(itemStack1_8.getName().getString()));
        if (value2.find()) {
            return value2.group(1).toLowerCase() + " " + value2.group(2);
        } else {
            for (Entry entry4 : field6897.entrySet()) {
                if (Formatting.strip(itemStack1_8.getName().getString()).contains((CharSequence) entry4.getKey())) {
                    return (String) entry4.getValue();
                }
            }
            if (itemStack1_8.get(DataComponentTypes.LORE) == null) {
                return "";
            } else {
                for (Entry entry6 : field6897.entrySet()) {
                    if (this.operation2480(itemStack1_8).contains(AuctionHelper.getInstance().operation3489((String) entry6.getKey()).replace('ё', 'е'))) {
                        return (String) entry6.getValue();
                    }
                }
                return "";
            }
        }
    }

    private String operation2490(ItemStack itemStack1_9) {
        if ((itemStack1_9.isOf(Items.NETHERITE_HELMET) || itemStack1_9.isOf(Items.NETHERITE_CHESTPLATE) || itemStack1_9.isOf(Items.NETHERITE_LEGGINGS) || itemStack1_9.isOf(Items.NETHERITE_BOOTS)) && this.operation2498(itemStack1_9, field6928) > 0 && this.operation2498(itemStack1_9, field6929) >= 5 && this.operation2498(itemStack1_9, field6930) >= 5 && this.operation2498(itemStack1_9, field6931) == 0) {
            return itemStack1_9.isOf(Items.NETHERITE_HELMET) ? field6932 : (itemStack1_9.isOf(Items.NETHERITE_CHESTPLATE) ? field6933 : (itemStack1_9.isOf(Items.NETHERITE_LEGGINGS) ? field6934 : field6935));
        } else if (itemStack1_9.isOf(Items.NETHERITE_SWORD) && this.operation2480(itemStack1_9).contains(field6936) && this.operation2480(itemStack1_9).contains(field6937) && Arrays.stream(new String[] { field6938, field6939, field6940, field6941, field6942 }).filter(value2x_2 -> this.operation2480(itemStack1_9).contains(value2x_2)).count() >= field6943) {
            return field6944;
        } else if (itemStack1_9.isOf(Items.NETHERITE_PICKAXE) && this.operation2480(itemStack1_9).contains(field6945) && this.operation2480(itemStack1_9).contains(field6946) && Arrays.stream(new String[] { field6947, field6948, field6949, field6950, field6951, field6952 }).allMatch(value2x_3 -> this.operation2480(itemStack1_9).contains(value2x_3))) {
            return field6953;
        } else if (itemStack1_9.isOf(Items.NETHERITE_SCRAP) && this.operation2480(itemStack1_9).contains(field6954)) {
            return field6955;
        } else if (itemStack1_9.isOf(Items.SNOWBALL) && this.operation2480(itemStack1_9).contains(field6956)) {
            return field6957;
        } else if (itemStack1_9.isOf(Items.PHANTOM_MEMBRANE) && this.operation2480(itemStack1_9).contains(field6958)) {
            return field6959;
        } else if (itemStack1_9.isOf(Items.DRIED_KELP) && this.operation2480(itemStack1_9).contains(field6960)) {
            return field6961;
        } else if (itemStack1_9.isOf(Items.SUGAR) && this.operation2480(itemStack1_9).contains(field6962)) {
            return field6963;
        } else if (itemStack1_9.isOf(Items.ENDER_EYE) && this.operation2480(itemStack1_9).contains(field6964)) {
            return field6965;
        } else if (itemStack1_9.isOf(Items.FIRE_CHARGE) && this.operation2500(itemStack1_9).equals(TEXT_EFFECT_ITEM_SMERCH)) {
            return field6966;
        } else if (itemStack1_9.isOf(Items.MACE) && this.operation2500(itemStack1_9).equals(TEXT_MACE_KRYSHITEL)) {
            return field6967;
        } else if (itemStack1_9.isOf(Items.TNT) && this.operation2500(itemStack1_9).equals(TEXT_TNT_ITEM_WHITE)) {
            return TEXT_TNT___TIER_WHITE;
        } else if (itemStack1_9.isOf(Items.TNT) && this.operation2500(itemStack1_9).equals(TEXT_TNT_ITEM_BLACK)) {
            return TEXT_TNT___TIER_BLACK;
        } else if (itemStack1_9.isOf(Items.PAPER) && this.operation2500(itemStack1_9).contains(TEXT_TRAP_SKIN_ITEM_DRAGON)) {
            return field6968;
        } else if (itemStack1_9.isOf(Items.PAPER) && this.operation2500(itemStack1_9).contains(TEXT_TRAP_SKIN_ITEM_INEVITABLE)) {
            return field6969;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2476(itemStack1_9, field6970) && this.operation2477(itemStack1_9).contains(field6971)) {
            return field6972;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2476(itemStack1_9, field6973) && this.operation2477(itemStack1_9).contains(field6974)) {
            return field6975;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2476(itemStack1_9, field6976) && this.operation2476(itemStack1_9, field6977) && this.operation2477(itemStack1_9).contains(field6978)) {
            return field6979;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2477(itemStack1_9).contains(field6980)) {
            return field6981;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2477(itemStack1_9).contains(field6982)) {
            return field6983;
        } else if (itemStack1_9.isOf(Items.SPLASH_POTION) && this.operation2477(itemStack1_9).contains(field6984)) {
            return field6985;
        } else if (itemStack1_9.isOf(Items.TRIPWIRE_HOOK)) {
            String text2_4 = ((NbtComponent) itemStack1_9.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES).getString(field6986, "");
            return switch(text2_4) {
                case TEXT_ARMORS ->
                    field6987;
                case TEXT_WEAPONS ->
                    field6988;
                case TEXT_SPHERES ->
                    field6989;
                case TEXT_RESOURCES ->
                    field6990;
                case TEXT_TOOLS ->
                    field6991;
                default ->
                    "";
            };
        } else {
            return "";
        }
    }

    private boolean operation2492(ItemStack itemStack1_10, String text2) {
        for (String text6 : text2.split(field6999)) {
            if (!Character.isDigit(text6.charAt(text6.length() - 1))) {
                if (!Registries.ITEM.getId(itemStack1_10.getItem()).toString().equals(text6)) {
                    return false;
                }
            } else if (this.operation2498(itemStack1_10, text6.replaceAll(field7000, "")) < Integer.parseInt(text6.replaceAll(field7001, field7002))) {
                return false;
            }
        }
        return true;
    }

    public int operation2493(int intValue1) {
        return Math.max(1, (int) Math.ceil(intValue1 * (1.0F + this.field6867.getValueRestored2128() / field7008) * ((!DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.SWORDS) || this.operation2498(DELUXE_CLIENT.player.getMainHandStack(), field7009) <= 0 || this.operation2498(DELUXE_CLIENT.player.getMainHandStack(), field7010) > 2) && (!DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.HEAD_ARMOR) && !DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.CHEST_ARMOR) && !DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.LEG_ARMOR) && !DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.FOOT_ARMOR) || this.operation2498(DELUXE_CLIENT.player.getMainHandStack(), field7011) != 2) ? 1.0F : field7012))) * Math.max(1, DELUXE_CLIENT.player.getMainHandStack().getCount());
    }

    private String operation2495(ItemStack itemStack1_11) {
        if (!this.operation2490(itemStack1_11).isEmpty()) {
            return this.operation2490(itemStack1_11);
        } else if (!this.operation2487(itemStack1_11).isEmpty()) {
            return field6898.getOrDefault(this.operation2487(itemStack1_11), this.operation2487(itemStack1_11).split(field6994)[0]);
        } else if (!this.operation2489(itemStack1_11).isEmpty()) {
            return this.operation2489(itemStack1_11);
        } else {
            return this.operation2481(itemStack1_11).isEmpty() ? Formatting.strip(itemStack1_11.getName().getString()).replaceAll(field6995, field6996).replaceAll(field6997, field6998).trim() : this.operation2481(itemStack1_11);
        }
    }

    private int operation2498(ItemStack itemStack1_12, String text2_2) {
        for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry map4 : itemStack1_12.getEnchantments().getEnchantmentEntries()) {
            if (((RegistryEntry) map4.getKey()).getIdAsString().equals(text2_2)) {
                return map4.getIntValue();
            }
        }
        return 0;
    }

    private HashSet<String> operation2499(ItemStack itemStack1_13) {
        HashSet set2 = new HashSet();
        for (StatusEffectInstance value4_2 : ((PotionContentsComponent) itemStack1_13.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).getEffects()) {
            set2.add(value4_2.getEffectType().getIdAsString() + value4_2.getAmplifier() + "/" + value4_2.getDuration());
        }
        return set2;
    }

    @Override
    protected void onDisable() {
        this.field6872 = AutoSell.NestedType585.IDLE;
    }

    private String operation2500(ItemStack itemStack1_14) {
        return ((NbtComponent) itemStack1_14.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getString(TEXT_SPOOKY_ITEM, ((NbtComponent) itemStack1_14.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES_2).getString(field6993, ""));
    }

    private HashSet<String> operation2501(ItemStack itemStack1_15) {
        NbtCompound value2_2 = ((NbtComponent) itemStack1_15.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES_3);
        HashSet set3 = new HashSet();
        for (String text5 : value2_2.getKeys()) {
            if (text5.startsWith(field7007) && text5.endsWith(TEXT_LVL)) {
                set3.add(text5 + value2_2.getInt(text5, 0));
            }
        }
        return set3;
    }

    private AutoSell() {
        this.field6867 = this.addSetting(new NumberSetting(field6899, field6900).operation2124(-90, 300).operation2118(field6901).operation2114(0.0F));
        this.field6868 = this.addSetting(new RecoveredType213(field6902, field6903, TEXT_AH_SEARCH, 50));
        this.field6869 = this.addSetting(new RecoveredType213(field6904, field6905, TEXT_AH_SELL, 50));
        this.field6870 = this.addSetting(new KeybindSetting(field6906, field6907));
        this.field6871 = this.addSetting(new KeybindSetting(field6908, field6909));
        this.field6868.operation3277(() -> false);
        this.field6869.operation3277(() -> false);
    }

    private boolean operation2505(ItemStack itemStack1_16) {
        for (Text value3_3 : ((LoreComponent) itemStack1_16.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
            if (AuctionHelper.getInstance().operation3489(Formatting.strip(value3_3.getString())).contains(field7004)) {
                return true;
            }
            if ((AuctionHelper.getInstance().operation3489(Formatting.strip(value3_3.getString())).contains(field7005) || AuctionHelper.getInstance().operation3489(Formatting.strip(value3_3.getString())).contains(field7006)) && Formatting.strip(value3_3.getString()).substring(Formatting.strip(value3_3.getString()).lastIndexOf(58) + 1).trim().equalsIgnoreCase(DELUXE_CLIENT.player.getGameProfile().name())) {
                return true;
            }
        }
        return false;
    }

    static {
        field6866.put(field7047, field7048);
        field6866.put(field7049, field7050);
        field6866.put(field7051, field7052);
        field6866.put(field7053, field7054);
        field6897.put(field7055, field7056);
        field6897.put(field7057, field7058);
        field6897.put(field7059, field7060);
        field6897.put(field7061, field7062);
        field6897.put(field7063, field7064);
        field6897.put(field7065, field7066);
        field6897.put(field7067, field7068);
        field6897.put(field7069, field7070);
        field6897.put(field7071, field7072);
        field6897.put(field7073, field7074);
        field6897.put(field7075, field7076);
        field6897.put(field7077, field7078);
        field6897.put(field7079, field7080);
        field6897.put(field7081, field7082);
        field6897.put(field7083, field7084);
        field6897.put(field7085, field7086);
        field6897.put(field7087, field7088);
        field6897.put(field7089, field7090);
        field6897.put(field7091, field7092);
        field6897.put(field7093, field7094);
        field6897.put(field7095, field7096);
        field6897.put(field7097, field7098);
        field6897.put(field7099, field7100);
        field6897.put(field7101, field7102);
        field6897.put(field7103, field7104);
        field6897.put(field7105, field7106);
        field6897.put(field7107, field7108);
        field6897.put(field7109, field7110);
        field6897.put(field7111, field7112);
        field6897.put(field7113, field7114);
        field6898.put(field7115, field7116);
        field6898.put(field7117, field7118);
        field6898.put(field7119, field7120);
        field6898.put(field7121, field7122);
        field6898.put(field7123, field7124);
        field6898.put(field7125, field7126);
        field6898.put(field7127, field7128);
    }

    private static enum NestedType585 {

        IDLE,
        PICK,
        SEARCH,
        WAIT_LOTS,
        AFTER_SELL,
        SHULKER,
        REJOIN_HUB,
        REJOIN_ANARCHY,
        REJOIN_RESUME
    }
}
