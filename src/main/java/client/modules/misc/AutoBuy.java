package client.modules.misc;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.NumberSetting;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import client.utils.RecoveredType140;
import client.utils.RecoveredType17;
import client.utils.ChatUtils;
import client.utils.RecoveredType237;
import client.utils.RecoveredType334;
import client.utils.RecoveredType351;
import client.utils.RecoveredType98;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

@ModuleInfo(name = "AutoBuy", description = "Скупает лоты с аукциона по своим ценам, меню открывается биндом.", category = Category.MISC)
public final class AutoBuy extends Module {

    private static AutoBuy field12438;

    private static final Pattern field12439 = Pattern.compile(AutoBuy.field12626);

    private static final Pattern field12440 = Pattern.compile(AutoBuy.field12627);

    private static final Pattern field12441 = Pattern.compile(AutoBuy.field12628);

    private static final Pattern field12442 = Pattern.compile(AutoBuy.field12629);

    private static final Pattern field12443 = Pattern.compile(AutoBuy.field12630);

    private static final Pattern field12444 = Pattern.compile(AutoBuy.field12631);

    private static final Pattern field12445 = Pattern.compile(AutoBuy.field12632);

    private static final Pattern field12446 = Pattern.compile(AutoBuy.field12633);

    private static final long field12447 = 500L;

    public static final String[] field12448 = new String[] { AutoBuy.field12634, AutoBuy.field12635, AutoBuy.field12636, AutoBuy.field12637, AutoBuy.field12638, AutoBuy.field12639, AutoBuy.field12640, AutoBuy.field12641, AutoBuy.field12642, AutoBuy.field12643, AutoBuy.field12644, AutoBuy.field12645 };

    public static final int[] field12449 = new int[] { 3, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 21 };

    public KeybindSetting field12450;

    public BooleanSetting field12451;

    public BooleanSetting field12452;

    public NumberSetting field12453;

    public NumberSetting field12454;

    public NumberSetting field12455;

    public NumberSetting field12456;

    private boolean field12457;

    private AutoBuy.NestedType551 field12458 = AutoBuy.NestedType551.IDLE;

    private final RecoveredType98 field12459 = new RecoveredType98();

    private final RecoveredType98 field12460 = new RecoveredType98();

    private final RecoveredType98 field12461 = new RecoveredType98();

    private final RecoveredType98 field12462 = new RecoveredType98();

    private final RecoveredType98 field12463 = new RecoveredType98();

    private final RecoveredType98 field12464 = new RecoveredType98();

    private final RecoveredType98 field12465 = new RecoveredType98();

    private final ArrayList<String> field12466 = new ArrayList<>();

    private final ArrayList<String> field12467 = new ArrayList<>();

    private final ArrayList<String> field12468 = new ArrayList<>();

    private final ArrayList<Integer> field12469 = new ArrayList<>();

    private final HashMap<String, Long> field12470 = new HashMap<>();

    private final HashMap<String, Long> field12471 = new HashMap<>();

    private ServerInfo field12472;

    private String field12473;

    private String field12474;

    private String field12475;

    private String field12476;

    private String field12477;

    private int field12478;

    private boolean field12479;

    private boolean field12480;

    private int field12481;

    private boolean field12482;

    private boolean field12483;

    private boolean field12484;

    private boolean field12485;

    private final HashSet<String> field12486;

    private int field12487;

    private int field12488;

    private int field12489;

    private int field12490;

    private final HashMap<String, Long> field12491;

    private final HashMap<String, Integer> field12492;

    private final RecoveredType98 field12493;

    private int field12494;

    private boolean field12495;

    private final HashSet<String> field12496;

    private final RecoveredType98 field12497;

    private final RecoveredType98 field12498;

    private final RecoveredType98 field12499;

    private int field12500;

    private int field12501;

    private final HashSet<String> field12502;

    private int field12503;

    private long field12504;

    private long field12505;

    private final EventListener<RecoveredType290> field12506;

    private final EventListener<ClientTickEvent> field12507;

    private final EventListener<RecoveredType145> field12508;

    private static final String field12509 = "ah";

    private static final String field12510 = "Скупка";

    private static final String field12511 = "Открыть меню";

    private static final String field12512 = "Клавиша, которая открывает окно AutoBuy.";

    private static final String field12513 = "Автобай";

    private static final String field12514 = "Скупать выбранные предметы на открытой странице аукциона.";

    private static final String field12515 = "Автопарсер";

    private static final String field12516 = "Проходить выбранные предметы и подставлять им цены.";

    private static final String field12517 = "Скидка перевыставления";

    private static final String field12518 = "На сколько процентов дешеветь помеченному лоту за каждый круг перевыставления, ниже цены покупки не опускается.";

    private static final String field12519 = "%";

    private static final float field12520 = 5.0F;

    private static final String field12521 = "Перепарс";

    private static final String field12522 = "Через сколько минут автопарсер заново проходит все предметы, 0 значит один проход.";

    private static final String field12523 = " мин";

    private static final float field12524 = 10.0F;

    private static final String field12525 = "Процент покупки";

    private static final String field12526 = "Какой процент от самого дешёвого лота автопарсер ставит в лимит покупки.";

    private static final String field12527 = "%";

    private static final float field12528 = 95.0F;

    private static final String field12529 = "Процент продажи";

    private static final String field12530 = "Какой процент от самого дешёвого лота автопарсер ставит в цену продажи.";

    private static final String field12531 = "%";

    private static final float field12532 = 115.0F;

    private static final String field12533 = "Автобай остановлен.";

    private static final String field12534 = "Автопарсер остановлен.";

    private static final String field12535 = "В меню AutoBuy не выбрано ни одного предмета.";

    private static final String field12536 = "монеты";

    private static final String field12537 = "$";

    private static final String TEXT_TAB_SIDEBAR_ = "TAB-Sidebar-";

    private static final String field12538 = "ah";

    private static final String TEXT_AH_ = "ah ";

    private static final String TEXT_AH_SELL = "ah sell";

    private static final String field12539 = "(?i)§[0-9a-fk-or]";

    private static final String field12540 = "(?i)§[0-9a-fk-or]";

    private static final String field12541 = "(?i)§[0-9a-fk-or]";

    private static final String field12542 = "(?i)§[0-9a-fk-or]";

    private static final String field12543 = "(?i)§[0-9a-fk-or]";

    private static final String field12544 = "$1";

    private static final String field12545 = "\\s+[xх]\\d+$";

    private static final String field12546 = "$1";

    private static final String field12547 = "\\s+[xх]\\d+$";

    private static final String field12548 = "(?i)§[0-9a-fk-or]";

    private static final String field12549 = "(?i)§[0-9a-fk-or]";

    private static final String field12550 = "не так быстро";

    private static final String field12551 = "(?i)§[0-9a-fk-or]";

    private static final String field12552 = "этот товар уже купили";

    private static final String field12553 = "(?i)§[0-9a-fk-or]";

    private static final String field12554 = "(?i)§[0-9a-fk-or]";

    private static final String field12555 = "Данная команда недоступна в режиме AFK";

    private static final String field12556 = "(?i)§[0-9a-fk-or]";

    private static final String field12557 = "Недопустимо нажимать в режиме AFK";

    private static final String field12558 = "(?i)§[0-9a-fk-or]";

    private static final String field12559 = "освободите хранилище или арендуйте больше слотов";

    private static final String field12560 = "(?i)§[0-9a-fk-or]";

    private static final String field12561 = "освободите хранилище или арендуйте больше слотов";

    private static final String field12562 = "$1";

    private static final String field12563 = "$2";

    private static final String field12564 = ",";

    private static final long field12565 = 5000L;

    private static final long field12566 = 500L;

    private static final String field12567 = "-";

    private static final String field12568 = "ранг";

    private static final long field12569 = 8000L;

    private static final long field12570 = 60000L;

    private static final long field12571 = 5000L;

    private static final long field12572 = 2000L;

    private static final long field12573 = 5000L;

    private static final long field12574 = 3000L;

    private static final long field12575 = 15000L;

    private static final long field12576 = 60000L;

    private static final long field12577 = 60000L;

    private static final long field12578 = 300L;

    private static final long field12579 = 200L;

    private static final long field12580 = 400L;

    private static final long field12581 = 2500L;

    private static final long field12582 = 450L;

    private static final long field12583 = 350L;

    private static final long field12584 = 600L;

    private static final float field12585 = 100.0F;

    private static final float field12586 = 100.0F;

    private static final float field12587 = 100.0F;

    private static final long field12588 = 250L;

    private static final long field12589 = 1500L;

    private static final long field12590 = 8000L;

    private static final long field12591 = 200L;

    private static final long field12592 = 10000000L;

    private static final long field12593 = 450L;

    private static final long field12594 = 1500L;

    private static final long field12595 = 250L;

    private static final long field12596 = 2500L;

    private static final long field12597 = 600L;

    private static final long field12598 = 450L;

    private static final long field12599 = 700L;

    private static final String field12600 = "(?i)§[0-9a-fk-or]";

    private static final String field12601 = "не актуален";

    private static final long field12602 = 250L;

    private static final String TEXT_AH_RESELL = "ah resell";

    private static final long field12603 = 120L;

    private static final long field12604 = 8000L;

    private static final long field12605 = 250L;

    private static final long field12606 = 2500L;

    private static final long field12607 = 1500L;

    private static final long field12608 = 600L;

    private static final long field12609 = 450L;

    private static final long field12610 = 350L;

    private static final long field12611 = 90L;

    private static final double field12612 = 100.0;

    private static final long field12613 = 400L;

    private static final String TEXT_HUB = "hub";

    private static final long field12614 = 1500L;

    private static final long field12615 = 800L;

    private static final String field12616 = "подтверждение";

    private static final String field12617 = "подозрительная цена";

    private static final long field12618 = 300L;

    private static final long field12619 = 400L;

    private static final long field12620 = Long.MAX_VALUE;

    private static final String field12621 = "не актуален";

    private static final long field12622 = 90L;

    private static final long field12623 = 400L;

    private static final String field12624 = "(?i)§[0-9a-fk-or]";

    private static final String field12625 = "не актуален";

    private static final String field12626 = ".*выставлен на продажу за.*";

    private static final String field12627 = ".*у вас купили.*";

    private static final String field12628 = "^\\[☃] У Вас купили (.+) за \\$([\\d,]+) на /ah$";

    private static final String field12629 = ".*вы успешно купили.*";

    private static final String field12630 = ".*максимальная цена на этот товар.*";

    private static final String field12631 = ".*вы убрали предмет с продажи.*";

    private static final String field12632 = "\\D";

    private static final String field12633 = "(?i)§[0-9a-fk-or]";

    private static final String field12634 = "Игрок";

    private static final String field12635 = "Барон";

    private static final String field12636 = "Страж";

    private static final String field12637 = "Герой";

    private static final String field12638 = "Аспид";

    private static final String field12639 = "Сквид";

    private static final String field12640 = "Глава";

    private static final String field12641 = "Элита";

    private static final String field12642 = "Титан";

    private static final String field12643 = "Принц";

    private static final String field12644 = "Князь";

    private static final String field12645 = "Герцог";

    public boolean operation4157() {
        return this.field12452.isValueRestored1601();
    }

    private int operation4162() {
        int intValue1_2 = 0;
        for (int index2 = 0; index2 <= 35; index2++) {
            if (!DELUXE_CLIENT.player.getInventory().getStack(index2).isEmpty()) {
                intValue1_2++;
            }
        }
        return intValue1_2;
    }

    public void operation4164() {
        this.field12452.operation1602(!this.field12452.isValueRestored1601());
        this.field12466.clear();
        this.field12458 = AutoBuy.NestedType551.IDLE;
        if (!this.field12452.isValueRestored1601()) {
            ChatUtils.operation2021(field12534);
        } else if (RecoveredType351.getInstance().field9495.isEmpty()) {
            ChatUtils.operation2021(field12535);
        } else {
            this.field12466.addAll(RecoveredType351.getInstance().field9495.keySet());
            this.field12459.operation3616();
            this.field12458 = AutoBuy.NestedType551.SEND;
        }
    }

    public static AutoBuy getInstance() {
        if (field12438 == null) {
            field12438 = new AutoBuy();
        }
        return field12438;
    }

    private long operation4167(String text1) {
        if (this.field12491.getOrDefault(text1, 0L) > 0L) {
            return this.field12491.get(text1);
        } else {
            return RecoveredType351.getInstance().field9495.get(text1) != null ? RecoveredType351.operation3183(RecoveredType351.getInstance().field9495.get(text1).field9588.getValueRestored5059()) : this.field12470.getOrDefault(text1, 0L);
        }
    }

    private int operation4172() {
        return 36 - this.operation4162();
    }

    public void operation4175() {
        this.field12451.operation1602(!this.field12451.isValueRestored1601());
        this.field12469.clear();
        ChatUtils.operation2021(this.field12451.isValueRestored1601() ? "Автобай запущен, предметов в списке: &7" + RecoveredType351.getInstance().field9495.size() + "&r, лотов по донату: &7" + this.field12490 : field12533);
    }

    private boolean operation4176() {
        return DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler && AuctionHelper.getInstance().operation3475(this.field12475);
    }

    private boolean operation4177(String text1_2) {
        return this.field12468.contains(text1_2) || RecoveredType237.operation4615(text1_2) != null && RecoveredType237.operation4604(RecoveredType237.operation4615(text1_2));
    }

    public boolean operation4178() {
        return this.field12451.isValueRestored1601();
    }

    @Override
    protected void onDisable() {
        this.field12451.operation1602(false);
        this.field12452.operation1602(false);
        this.field12466.clear();
        this.field12468.clear();
        this.field12469.clear();
        this.field12479 = false;
        this.field12481 = 0;
        this.field12487 = 0;
        this.field12488 = 0;
        this.field12489 = 0;
        this.field12482 = false;
        this.field12503 = 0;
        this.field12484 = false;
        this.field12485 = false;
        this.field12486.clear();
        this.field12491.clear();
        this.field12492.clear();
        this.field12494 = 0;
        this.field12495 = false;
        this.field12496.clear();
        this.field12501 = 0;
        this.field12500 = 0;
        this.field12502.clear();
        this.field12490 = field12449[0];
        this.field12458 = AutoBuy.NestedType551.IDLE;
    }

    private int operation4181() {
        return DELUXE_CLIENT.world != null && DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) != null ? DELUXE_CLIENT.world.getScoreboard().getTeams().stream().filter(value0 -> value0.getName().startsWith(TEXT_TAB_SIDEBAR_)).map(value0_2 -> value0_2.getPrefix().getString().toLowerCase(Locale.ROOT)).filter(value0_3 -> value0_3.contains(field12536) || value0_3.contains(field12537)).map(value0_4 -> field12445.matcher(value0_4).replaceAll("")).filter(value0_5 -> !value0_5.isEmpty() && value0_5.length() <= 9).map(Integer::parseInt).findFirst().orElse(-1) : -1;
    }

    private int operation4182(String text1_3, int intValue2) {
        return RecoveredType237.operation4615(text1_3) != null && RecoveredType237.operation4604(RecoveredType237.operation4615(text1_3)) ? 1 : intValue2;
    }

    private long operation4184(long longValue1, long longValue3, long longValue5) {
        return longValue5;
    }

    private boolean operation4187() {
        return DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler && !AuctionHelper.getInstance().operation3475(this.field12475);
    }

    private boolean operation4188() {
        Slot value1_4 = null;
        Slot value2 = null;
        for (Slot value4 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
            if (value4.inventory == DELUXE_CLIENT.player.getInventory() && value4.getIndex() <= 35) {
                if (value4.getIndex() == RecoveredType118.operation1682()) {
                    value1_4 = value4;
                } else if (value2 == null && !value4.hasStack()) {
                    value2 = value4;
                }
            }
        }
        if (value1_4 != null && value2 != null) {
            RecoveredType118.operation1675(value1_4.id, 1, SlotActionType.PICKUP, false);
            RecoveredType118.operation1675(value2.id, 0, SlotActionType.PICKUP, false);
            return true;
        } else {
            return false;
        }
    }

    private AutoBuy() {
        this.field12474 = field12509;
        this.field12475 = "";
        this.field12476 = "";
        this.field12477 = "";
        this.field12478 = 1;
        this.field12486 = new HashSet<>();
        this.field12490 = field12449[0];
        this.field12491 = new HashMap<>();
        this.field12492 = new HashMap<>();
        this.field12493 = new RecoveredType98();
        this.field12496 = new HashSet<>();
        this.field12497 = new RecoveredType98();
        this.field12498 = new RecoveredType98();
        this.field12499 = new RecoveredType98();
        this.field12502 = new HashSet<>();
        this.field12506 = value1 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getWindow() != null) {
                if (this.field12450.operation1984() && this.field12450.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle()) && !this.field12457 && !(DELUXE_CLIENT.currentScreen instanceof ChatScreen) && !(DELUXE_CLIENT.currentScreen instanceof RecoveredType140)) {
                    RecoveredType334.getInstance().operation5085();
                    DELUXE_CLIENT.setScreen(RecoveredType140.instance());
                }
                this.field12457 = this.field12450.operation1984() && this.field12450.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                this.field12465.operation3616();
                if (DELUXE_CLIENT.getCurrentServerEntry() != null) {
                    this.field12472 = DELUXE_CLIENT.getCurrentServerEntry();
                }
                boolean flag2 = System.currentTimeMillis() - this.field12505 >= field12566;
                if (flag2) {
                    this.field12505 = System.currentTimeMillis();
                }
                ScoreboardObjective value3 = DELUXE_CLIENT.world != null && flag2 ? DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) : null;
                String[] text4_2 = value3 == null ? null : value3.getDisplayName().getString().split(field12567);
                String text5 = text4_2 != null && text4_2.length > 1 ? field12445.matcher(text4_2[1]).replaceAll("") : "";
                if (!text5.isEmpty()) {
                    this.field12473 = "an" + text5;
                }
                label852: for (ScoreboardEntry entry7 : (Iterable<ScoreboardEntry>) (Iterable<?>) (value3 == null ? List.<ScoreboardEntry>of() : DELUXE_CLIENT.world.getScoreboard().getScoreboardEntries(value3))) {
                    String text8 = AuctionHelper.getInstance().operation3489(field12446.matcher(Team.decorateName(DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(entry7.owner()), entry7.name()).getString()).replaceAll(""));
                    if (text8.contains(field12568)) {
                        for (int index9 = 0; index9 < field12448.length; index9++) {
                            if (text8.contains(AuctionHelper.getInstance().operation3489(field12448[index9]))) {
                                this.field12490 = field12449[index9];
                                break label852;
                            }
                        }
                        break;
                    }
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && RecoveredType118.operation1690(value0_6 -> RecoveredType237.operation4592(value0_6.getItem())) != -1 && (RecoveredType118.operation1695(0, 35) == -1 && this.field12498.operation3610(field12569 << this.field12501) || !this.field12467.isEmpty() && this.operation4162() > 20 && this.field12498.operation3610(field12570))) {
                    this.field12498.operation3616();
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.STASH;
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && !this.field12467.isEmpty() && RecoveredType118.operation1695(0, 35) == -1 && this.field12499.operation3610(field12571 << this.field12501)) {
                    this.field12487 = this.field12467.size();
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE) {
                    for (int index18 = 0; index18 <= 35; index18++) {
                        RecoveredType17 value29 = DELUXE_CLIENT.player.getInventory().getStack(index18).isEmpty() ? null : RecoveredType237.operation4588(DELUXE_CLIENT.player.getInventory().getStack(index18));
                        if (value29 != null && RecoveredType351.getInstance().field9495.containsKey(value29.name()) && !this.field12486.contains(value29.name()) && !this.field12467.contains(value29.name())) {
                            this.field12467.add(value29.name());
                        }
                    }
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && this.field12489 < this.field12490 && this.field12467.size() >= this.field12490 - this.field12489 && this.field12497.operation3610(field12572) && this.field12499.operation3610(field12573 << this.field12501)) {
                    this.field12487 = this.field12490 - this.field12489;
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && this.field12451.isValueRestored1601() && !this.field12467.isEmpty() && this.field12489 >= this.field12490 && this.operation4172() >= this.field12489 && this.field12497.operation3610(field12574) && this.field12493.operation3610(field12575)) {
                    this.field12493.operation3616();
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.RELIST_SEARCH;
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && this.field12463.operation3610(field12576)) {
                    this.field12463.operation3616();
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.RESELL;
                }
                if (this.field12452.isValueRestored1601() && this.field12458 == AutoBuy.NestedType551.IDLE && this.field12456.operation2119() > 0 && this.field12462.operation3610(this.field12456.operation2119() * field12577)) {
                    this.field12466.addAll(RecoveredType351.getInstance().field9495.keySet());
                    this.field12459.operation3616();
                    this.field12458 = AutoBuy.NestedType551.SEND;
                }
                switch(this.field12458) {
                    case IDLE:
                    default:
                        break;
                    case SEND:
                        if (!this.field12459.operation3610(this.operation4184(field12578, field12579, field12580))) {
                            return;
                        }
                        if (this.field12466.isEmpty()) {
                            this.field12462.operation3616();
                            if (this.field12451.isValueRestored1601() && (!this.field12479 || this.field12467.isEmpty())) {
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                            }
                            if (this.field12479 && !this.field12467.isEmpty()) {
                                this.field12487 = this.field12467.size();
                            }
                            this.field12459.operation3616();
                            this.field12458 = this.field12479 && !this.field12467.isEmpty() ? AutoBuy.NestedType551.SELL_PICK : AutoBuy.NestedType551.IDLE;
                            return;
                        }
                        this.field12476 = this.field12466.remove(0);
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah search " + this.field12476);
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.WAIT_LOTS;
                        break;
                    case WAIT_LOTS:
                        if (!this.operation4176()) {
                            if (!this.field12459.operation3610(field12581)) {
                                return;
                            }
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SEND;
                            return;
                        }
                        if (!this.field12459.operation3610(this.operation4184(field12582, field12583, field12584))) {
                            return;
                        }
                        int intValue27 = -1;
                        for (int index38 = 0; index38 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index38++) {
                            ItemStack itemStack45 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index38).getStack();
                            if (!itemStack45.isEmpty() && RecoveredType237.operation4615(this.field12476) != null && RecoveredType237.operation4608(itemStack45, RecoveredType237.operation4615(this.field12476)) && AuctionHelper.getInstance().operation3474(itemStack45) > 0 && (intValue27 == -1 || AuctionHelper.getInstance().operation3474(itemStack45) / Math.max(1, itemStack45.getCount()) < intValue27)) {
                                intValue27 = AuctionHelper.getInstance().operation3474(itemStack45) / Math.max(1, itemStack45.getCount());
                            }
                        }
                        if (intValue27 != -1) {
                            this.field12470.put(this.field12476, Math.max(1L, (long) Math.round(intValue27 * this.field12454.getValueRestored2131() / field12585)));
                        }
                        if (intValue27 != -1) {
                            this.field12491.remove(this.field12476);
                            this.field12492.remove(this.field12476);
                        }
                        if (RecoveredType351.getInstance().field9495.get(this.field12476) != null) {
                            RecoveredType351.getInstance().field9495.get(this.field12476).field9587.operation5055(Long.toString(Math.max(1L, (long) Math.round(intValue27 * this.field12453.getValueRestored2131() / field12586))));
                            RecoveredType351.getInstance().field9495.get(this.field12476).field9588.operation5055(Long.toString(Math.max(1L, (long) Math.round(intValue27 * this.field12454.getValueRestored2131() / field12587))));
                        }
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.SEND;
                        break;
                    case SELL_PICK:
                        if (this.field12467.isEmpty() || this.field12487 <= 0) {
                            this.field12479 = false;
                            this.field12469.clear();
                            if (this.field12451.isValueRestored1601()) {
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                            }
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.IDLE;
                            return;
                        }
                        if (!this.field12459.operation3610(field12588)) {
                            return;
                        }
                        if (this.field12500 > 3) {
                            this.field12500 = 0;
                            this.field12487 = 0;
                            this.field12479 = false;
                            this.field12469.clear();
                            this.field12499.operation3616();
                            if (this.field12451.isValueRestored1601()) {
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                            }
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.IDLE;
                            return;
                        }
                        if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field12459.operation3616();
                            return;
                        }
                        if (RecoveredType237.operation4615(this.field12467.get(0)) != null && RecoveredType237.operation4608(DELUXE_CLIENT.player.getMainHandStack(), RecoveredType237.operation4615(this.field12467.get(0))) && DELUXE_CLIENT.player.getMainHandStack().getCount() == this.operation4182(this.field12467.get(0), DELUXE_CLIENT.player.getMainHandStack().getCount())) {
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SELL_SEND;
                            return;
                        }
                        for (int index25 = 0; index25 < this.field12467.size(); index25++) {
                            for (Slot value43 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                                if (value43.inventory == DELUXE_CLIENT.player.getInventory() && RecoveredType237.operation4615(this.field12467.get(index25)) != null && RecoveredType237.operation4608(value43.getStack(), RecoveredType237.operation4615(this.field12467.get(index25))) && value43.getStack().getCount() == this.operation4182(this.field12467.get(index25), value43.getStack().getCount())) {
                                    this.field12467.add(0, this.field12467.remove(index25));
                                    if (value43.getIndex() <= 8) {
                                        RecoveredType118.operation1691(value43.getIndex(), false);
                                    } else {
                                        RecoveredType118.operation1675(value43.id, RecoveredType118.operation1682(), SlotActionType.SWAP, false);
                                    }
                                    this.field12459.operation3616();
                                    this.field12458 = AutoBuy.NestedType551.SELL_SEND;
                                    return;
                                }
                            }
                        }
                        for (int index26 = 0; index26 < this.field12467.size(); index26++) {
                            for (Slot value44 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                                if (value44.inventory == DELUXE_CLIENT.player.getInventory() && RecoveredType237.operation4615(this.field12467.get(index26)) != null && RecoveredType237.operation4608(value44.getStack(), RecoveredType237.operation4615(this.field12467.get(index26))) && value44.getStack().getCount() > this.operation4182(this.field12467.get(index26), value44.getStack().getCount())) {
                                    for (Slot value10 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                                        if (value10.inventory == DELUXE_CLIENT.player.getInventory() && !value10.hasStack()) {
                                            RecoveredType118.operation1675(value44.id, 0, SlotActionType.PICKUP, false);
                                            for (int index51 = 0; index51 < this.operation4182(this.field12467.get(index26), value44.getStack().getCount()); index51++) {
                                                RecoveredType118.operation1675(value10.id, 1, SlotActionType.PICKUP, false);
                                            }
                                            RecoveredType118.operation1675(value44.id, 0, SlotActionType.PICKUP, false);
                                            this.field12459.operation3616();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        if (!this.field12459.operation3610(field12589)) {
                            return;
                        }
                        if (RecoveredType118.operation1690(value0_7 -> RecoveredType237.operation4592(value0_7.getItem())) != -1 && this.field12498.operation3610(field12590)) {
                            this.field12498.operation3616();
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.STASH;
                            return;
                        }
                        this.field12500++;
                        this.field12467.removeIf(value1x -> (RecoveredType237.operation4615(value1x) == null || RecoveredType118.operation1690(value1xx -> RecoveredType237.operation4608(value1xx, RecoveredType237.operation4615(value1x))) == -1) && (RecoveredType118.operation1690(value0_8 -> RecoveredType237.operation4592(value0_8.getItem())) == -1 || this.field12502.contains(value1x)));
                        this.field12501 = Math.min(6, this.field12501 + 1);
                        this.field12487 = 0;
                        this.field12479 = false;
                        this.field12469.clear();
                        this.field12499.operation3616();
                        if (this.field12451.isValueRestored1601()) {
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                        }
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.IDLE;
                        break;
                    case SELL_SEND:
                        if (!this.field12459.operation3610(field12591)) {
                            return;
                        }
                        if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field12459.operation3616();
                            return;
                        }
                        if (this.field12467.isEmpty() || RecoveredType237.operation4588(DELUXE_CLIENT.player.getMainHandStack()) == null) {
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                            return;
                        }
                        this.field12477 = RecoveredType237.operation4588(DELUXE_CLIENT.player.getMainHandStack()).name();
                        if ((RecoveredType351.getInstance().field9495.get(this.field12477) != null ? RecoveredType351.operation3183(RecoveredType351.getInstance().field9495.get(this.field12477).field9588.getValueRestored5059()) : this.field12470.getOrDefault(this.field12477, 0L)) <= 0L) {
                            if (!this.field12466.contains(this.field12477)) {
                                this.field12466.add(this.field12477);
                            }
                            this.field12479 = true;
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SEND;
                            return;
                        }
                        this.field12483 = false;
                        this.field12484 = false;
                        this.field12485 = false;
                        this.field12478 = DELUXE_CLIENT.player.getMainHandStack().getCount();
                        if (this.operation4167(this.field12477) * this.field12478 > field12592 && this.field12478 > 1 && this.operation4188()) {
                            this.field12467.add(this.field12477);
                            this.field12459.operation3616();
                            return;
                        }
                        long longValue24 = Math.max(1L, this.operation4167(this.field12477) * DELUXE_CLIENT.player.getMainHandStack().getCount());
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah sell " + longValue24);
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.SELL_WAIT;
                        break;
                    case SELL_WAIT:
                        if (this.field12483) {
                            this.field12483 = false;
                            this.field12500 = 0;
                            this.field12487--;
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                            return;
                        }
                        if (this.field12484) {
                            this.field12484 = false;
                            if (DELUXE_CLIENT.player.getMainHandStack().getCount() > 1 && this.operation4188()) {
                                this.field12467.add(this.field12477);
                                this.field12485 = true;
                                this.field12459.operation3616();
                                return;
                            }
                            this.field12486.add(this.field12477);
                            this.field12467.remove(this.field12477);
                            this.field12500++;
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                            return;
                        }
                        if (this.field12485) {
                            if (!this.field12459.operation3610(field12593)) {
                                return;
                            }
                            this.field12485 = false;
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah sell " + Math.max(1L, this.operation4167(this.field12477) * DELUXE_CLIENT.player.getMainHandStack().getCount()));
                            this.field12459.operation3616();
                            return;
                        }
                        if (!this.field12459.operation3610(field12594)) {
                            return;
                        }
                        this.field12500++;
                        if (!this.field12467.isEmpty()) {
                            this.field12467.add(this.field12467.remove(0));
                        }
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                        break;
                    case FLIP_SEARCH:
                        if (!this.field12459.operation3610(field12595)) {
                            return;
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah " + DELUXE_CLIENT.player.getName().getString());
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.FLIP_BUY;
                        break;
                    case FLIP_BUY:
                        if (!this.operation4176()) {
                            if (!this.field12459.operation3610(field12596)) {
                                return;
                            }
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.IDLE;
                            return;
                        }
                        if (!this.field12459.operation3610(this.operation4184(field12597, field12598, field12599))) {
                            return;
                        }
                        ArrayList<Integer> list23 = new ArrayList<>();
                        for (int index34 = 0; index34 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index34++) {
                            ItemStack itemStack41 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index34).getStack();
                            if (!itemStack41.isEmpty() && RecoveredType237.operation4588(itemStack41) != null && AuctionHelper.getInstance().operation3474(itemStack41) > 0 && !AuctionHelper.getInstance().operation3489(itemStack41.getName().getString().replaceAll(field12600, "")).contains(field12601)) {
                                list23.add(index34);
                            }
                        }
                        list23.sort(Comparator.comparingInt(value0_9 -> AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(value0_9).getStack())));
                        for (int index42 : list23) {
                            if (this.field12503 <= 0) {
                                break;
                            }
                            ItemStack itemStack47 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index42).getStack();
                            if (!this.field12469.contains(index42) && (this.operation4181() < 0 || AuctionHelper.getInstance().operation3474(itemStack47) <= this.operation4181())) {
                                this.field12469.add(index42);
                                this.field12503--;
                                this.field12466.add(RecoveredType237.operation4588(itemStack47).name());
                                this.field12467.add(RecoveredType237.operation4588(itemStack47).name());
                                RecoveredType118.operation1675(index42, 0, SlotActionType.QUICK_MOVE, true);
                                this.field12459.operation3616();
                                if (this.field12503 > 0) {
                                    return;
                                }
                                break;
                            }
                        }
                        this.field12479 = true;
                        this.field12459.operation3616();
                        this.field12458 = this.field12466.isEmpty() ? AutoBuy.NestedType551.IDLE : AutoBuy.NestedType551.SEND;
                        break;
                    case RESELL:
                        if (!this.field12459.operation3610(field12602)) {
                            return;
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_AH_RESELL);
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.RESUME_PAGE;
                        break;
                    case REJOIN_HUB:
                        if (!this.field12459.operation3610(field12613)) {
                            return;
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.REJOIN_ANARCHY;
                        break;
                    case REJOIN_ANARCHY:
                        if (!this.field12459.operation3610(field12614)) {
                            return;
                        }
                        if (this.field12473 != null) {
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12473);
                        }
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.RESUME_PAGE;
                        break;
                    case RESUME_PAGE:
                        if (!this.field12459.operation3610(field12615)) {
                            return;
                        }
                        if (this.field12451.isValueRestored1601()) {
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                        }
                        this.field12469.clear();
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.IDLE;
                        break;
                    case STASH:
                        if (!this.field12459.operation3610(field12603)) {
                            return;
                        }
                        if (!this.operation4187()) {
                            if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
                                DELUXE_CLIENT.player.closeHandledScreen();
                                return;
                            }
                            for (Slot value33 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                                if (value33.inventory == DELUXE_CLIENT.player.getInventory() && RecoveredType237.operation4592(value33.getStack().getItem())) {
                                    RecoveredType118.operation1675(value33.id, 1, SlotActionType.PICKUP, false);
                                    this.field12459.operation3616();
                                    return;
                                }
                            }
                            this.field12459.operation3616();
                            this.field12458 = AutoBuy.NestedType551.IDLE;
                            return;
                        }
                        for (Slot value31 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                            if (value31.inventory != DELUXE_CLIENT.player.getInventory() && !this.field12467.isEmpty() && RecoveredType237.operation4615(this.field12467.get(0)) != null && RecoveredType237.operation4608(value31.getStack(), RecoveredType237.operation4615(this.field12467.get(0)))) {
                                RecoveredType118.operation1675(value31.id, 0, SlotActionType.QUICK_MOVE, false);
                                DELUXE_CLIENT.player.closeHandledScreen();
                                this.field12459.operation3616();
                                this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                                return;
                            }
                        }
                        for (Slot value32 : DELUXE_CLIENT.player.currentScreenHandler.slots) {
                            if (value32.inventory == DELUXE_CLIENT.player.getInventory() && value32.hasStack() && this.operation4162() > 20 && !this.field12498.operation3610(field12604) && RecoveredType237.operation4588(value32.getStack()) != null) {
                                RecoveredType118.operation1675(value32.id, 0, SlotActionType.QUICK_MOVE, false);
                                this.field12459.operation3616();
                                return;
                            }
                        }
                        if (!this.field12467.isEmpty()) {
                            this.field12502.add(this.field12467.get(0));
                        }
                        DELUXE_CLIENT.player.closeHandledScreen();
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.SELL_PICK;
                        break;
                    case RELIST_SEARCH:
                        if (!this.field12459.operation3610(field12605)) {
                            return;
                        }
                        if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                            this.field12459.operation3616();
                            return;
                        }
                        this.field12494 = 0;
                        this.field12495 = true;
                        this.field12496.clear();
                        this.field12469.clear();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("ah " + DELUXE_CLIENT.player.getName().getString());
                        this.field12459.operation3616();
                        this.field12458 = AutoBuy.NestedType551.RELIST_PULL;
                        break;
                    case RELIST_PULL:
                        if (!this.operation4176()) {
                            if (!this.field12459.operation3610(field12606)) {
                                return;
                            }
                            this.field12459.operation3616();
                            this.field12458 = this.field12494 > 0 ? AutoBuy.NestedType551.SELL_PICK : AutoBuy.NestedType551.RESUME_PAGE;
                            this.field12487 = this.field12494;
                            return;
                        }
                        if (!this.field12495 && !this.field12459.operation3610(field12607)) {
                            return;
                        }
                        if (!this.field12459.operation3610(this.operation4184(field12608, field12609, field12610)) || System.currentTimeMillis() - this.field12504 < field12611) {
                            return;
                        }
                        for (int index19 = 0; index19 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index19++) {
                            ItemStack itemStack30 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index19).getStack();
                            if (!itemStack30.isEmpty() && RecoveredType237.operation4588(itemStack30) != null && this.field12494 < this.field12490 && RecoveredType118.operation1695(0, 35) != -1) {
                                String text40 = RecoveredType237.operation4588(itemStack30).name();
                                if (this.field12496.add(text40)) {
                                    long longValue46 = AuctionHelper.getInstance().operation3474(itemStack30) <= 0 ? this.operation4167(text40) : AuctionHelper.getInstance().operation3474(itemStack30) / Math.max(1, itemStack30.getCount());
                                    long longValue11 = RecoveredType351.getInstance().field9495.get(text40) == null ? 1L : Math.max(1L, RecoveredType351.operation3183(RecoveredType351.getInstance().field9495.get(text40).field9587.getValueRestored5059()));
                                    this.field12491.put(text40, this.field12492.getOrDefault(text40, 0) == 0 ? longValue46 : Math.max(longValue11, Math.round(longValue46 * (1.0 - this.field12455.getValueRestored2131() / field12612))));
                                    this.field12492.put(text40, this.field12492.getOrDefault(text40, 0) + 1);
                                }
                                this.field12467.add(Math.min(this.field12494, this.field12467.size()), text40);
                                this.field12494++;
                                this.field12495 = false;
                                RecoveredType118.operation1675(index19, 0, SlotActionType.QUICK_MOVE, false);
                                this.field12459.operation3616();
                                return;
                            }
                        }
                        this.field12493.operation3616();
                        this.field12487 = this.field12494;
                        this.field12469.clear();
                        this.field12459.operation3616();
                        this.field12458 = this.field12494 > 0 ? AutoBuy.NestedType551.SELL_PICK : AutoBuy.NestedType551.RESUME_PAGE;
                }
                if (this.field12458 == AutoBuy.NestedType551.IDLE && this.field12451.isValueRestored1601()) {
                    if (this.field12480) {
                        this.field12480 = false;
                        if (DELUXE_CLIENT.currentScreen != null) {
                            DELUXE_CLIENT.player.closeHandledScreen();
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                        this.field12482 = false;
                        this.field12469.clear();
                        this.field12461.operation3616();
                    } else if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler || !AuctionHelper.getInstance().operation3489(this.field12475).contains(field12616) && !AuctionHelper.getInstance().operation3489(this.field12475).contains(field12617)) {
                        if (!this.operation4176()) {
                            if (!(DELUXE_CLIENT.currentScreen instanceof ChatScreen) && !(DELUXE_CLIENT.currentScreen instanceof RecoveredType140) && this.field12461.operation3610(field12618)) {
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                                this.field12469.clear();
                                this.field12461.operation3616();
                            }
                        } else {
                            if (this.field12482) {
                                if (!this.field12460.operation3610(field12619)) {
                                    return;
                                }
                                this.field12482 = false;
                            }
                            int intValue28 = -1;
                            long longValue39 = field12620;
                            int intValue49 = DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9;
                            int intValue50 = 0;
                            boolean flag52 = false;
                            for (int index12 = 0; index12 < intValue49; index12++) {
                                ItemStack itemStack13 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index12).getStack();
                                RecoveredType17 value14 = !itemStack13.isEmpty() && !this.field12469.contains(index12) ? RecoveredType237.operation4588(itemStack13) : null;
                                if (value14 != null && RecoveredType351.getInstance().operation3182(value14.name()) && !AuctionHelper.getInstance().operation3489(field12446.matcher(itemStack13.getName().getString()).replaceAll("")).contains(field12621)) {
                                    int index15 = AuctionHelper.getInstance().operation3474(itemStack13);
                                    long longValue16 = RecoveredType351.operation3183(RecoveredType351.getInstance().field9495.get(value14.name()).field9587.getValueRestored5059());
                                    if ((longValue16 <= 0L || index15 / Math.max(1, itemStack13.getCount()) <= longValue16) && index15 >= 0) {
                                        if (!flag52) {
                                            intValue50 = this.operation4181();
                                            flag52 = true;
                                        }
                                        if ((intValue50 < 0 || index15 <= intValue50) && index15 < longValue39) {
                                            intValue28 = index12;
                                            longValue39 = index15;
                                        }
                                    }
                                }
                            }
                            if (intValue28 != -1 && this.operation4172() > this.field12489) {
                                if (System.currentTimeMillis() - this.field12504 >= field12622) {
                                    this.field12469.add(intValue28);
                                    RecoveredType118.operation1675(intValue28, 0, SlotActionType.QUICK_MOVE, true);
                                    this.field12482 = true;
                                    this.field12460.operation3616();
                                    this.field12461.operation3616();
                                }
                            } else if (this.field12461.operation3610(field12623)) {
                                RecoveredType118.operation1675(DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 5, 0, SlotActionType.QUICK_MOVE, false);
                                this.field12469.clear();
                                this.field12461.operation3616();
                            }
                        }
                    } else if (DELUXE_CLIENT.player.currentScreenHandler.slots.stream().anyMatch(value0_10 -> value0_10.hasStack() && AuctionHelper.getInstance().operation3489(value0_10.getStack().getName().getString().replaceAll(field12624, "")).contains(field12625))) {
                        DELUXE_CLIENT.player.closeHandledScreen();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field12474);
                        this.field12482 = false;
                        this.field12461.operation3616();
                    } else {
                        RecoveredType118.operation1675(0, 0, SlotActionType.QUICK_MOVE, false);
                        this.field12461.operation3616();
                    }
                }
            }
        };
        this.field12507 = value1_2 -> {
            if (value1_2.operation1701() && (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null)) {
                this.field12459.operation3616();
                if (this.field12472 != null && (DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen || DELUXE_CLIENT.currentScreen instanceof TitleScreen || DELUXE_CLIENT.currentScreen instanceof MultiplayerScreen) && this.field12465.operation3610(field12565)) {
                    this.field12465.operation3616();
                    this.field12458 = AutoBuy.NestedType551.REJOIN_ANARCHY;
                    ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(this.field12472.address), this.field12472, false, null);
                }
            }
        };
        this.field12508 = value1_3 -> {
            if (value1_3.operation1876() && this.field12458 == AutoBuy.NestedType551.IDLE && value1_3.getField4685() instanceof CommandExecutionC2SPacket packet2 && (packet2.command().equals(field12538) || packet2.command().startsWith(TEXT_AH_)) && !packet2.command().startsWith(TEXT_AH_SELL)) {
                this.field12474 = packet2.command();
            }
            if (value1_3.operation1880() && (value1_3.getField4685() instanceof InventoryS2CPacket || value1_3.getField4685() instanceof ScreenHandlerSlotUpdateS2CPacket)) {
                this.field12504 = System.currentTimeMillis();
            }
            if (value1_3.operation1880() && value1_3.getField4685() instanceof OpenScreenS2CPacket packet5) {
                this.field12475 = packet5.getName().getString();
            }
            if (value1_3.operation1880() && value1_3.getField4685() instanceof CloseScreenS2CPacket) {
                this.field12475 = "";
            }
            if (value1_3.operation1880() && value1_3.getField4685() instanceof GameMessageS2CPacket packet6) {
                if (field12442.matcher(AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12539, ""))).matches()) {
                    this.field12482 = false;
                    if (this.field12458 == AutoBuy.NestedType551.FLIP_BUY) {
                        this.field12489 = Math.max(0, this.field12489 - 1);
                    }
                    for (RecoveredType17 value4_2 : RecoveredType237.getField15515()) {
                        if (AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12540, "")).contains(AuctionHelper.getInstance().operation3489(value4_2.name()))) {
                            this.field12467.add(value4_2.name());
                            this.field12502.remove(value4_2.name());
                            break;
                        }
                    }
                    this.field12481++;
                } else if (field12444.matcher(AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12541, ""))).matches()) {
                    this.field12489 = Math.max(0, this.field12489 - 1);
                    this.field12495 = true;
                } else if (field12440.matcher(AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12542, ""))).matches()) {
                    this.field12488++;
                    this.field12489 = Math.max(0, this.field12489 - 1);
                    this.field12501 = 0;
                    this.field12497.operation3616();
                    this.field12493.operation3616();
                    String text10 = packet6.content().getString().replaceAll(field12543, "").trim();
                    if (field12441.matcher(text10).matches()) {
                        this.field12491.remove(field12441.matcher(text10).replaceAll(field12544).replaceAll(field12545, "").trim());
                        this.field12492.remove(field12441.matcher(text10).replaceAll(field12546).replaceAll(field12547, "").trim());
                        DELUXE_CLIENT.execute(() -> RecoveredType351.getInstance().operation3175(field12441.matcher(text10).replaceAll(field12562), RecoveredType351.operation3183(field12441.matcher(text10).replaceAll(field12563).replace(field12564, ""))));
                    }
                } else if (field12443.matcher(AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12548, ""))).matches()) {
                    if (this.field12458 == AutoBuy.NestedType551.SELL_WAIT) {
                        this.field12484 = true;
                    }
                } else if (!AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12549, "")).contains(field12550)) {
                    if (AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12551, "")).contains(field12552)) {
                        this.field12480 = true;
                    } else if (field12439.matcher(AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12553, ""))).matches()) {
                        this.field12483 = true;
                        this.field12501 = 0;
                        if (this.field12458 == AutoBuy.NestedType551.SELL_WAIT) {
                            this.field12489 = Math.min(this.field12490, this.field12489 + 1);
                        }
                        if (!this.field12467.remove(this.field12477) && !this.field12467.isEmpty()) {
                            this.field12467.remove(0);
                        }
                        if (RecoveredType237.operation4615(this.field12477) != null && RecoveredType118.operation1690(value1x_2 -> RecoveredType237.operation4608(value1x_2, RecoveredType237.operation4615(this.field12477))) == -1 && RecoveredType118.operation1690(value0_11 -> RecoveredType237.operation4592(value0_11.getItem())) == -1) {
                            this.field12467.removeIf(value1x_3 -> value1x_3.equals(this.field12477));
                        }
                    } else if (!packet6.content().getString().replaceAll(field12554, "").trim().equalsIgnoreCase(field12555) && !packet6.content().getString().replaceAll(field12556, "").trim().equalsIgnoreCase(field12557)) {
                        if (AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12558, "")).contains(field12559)) {
                            this.field12489 = this.field12490;
                        }
                        if (AuctionHelper.getInstance().operation3489(packet6.content().getString().replaceAll(field12560, "")).contains(field12561) && RecoveredType118.operation1695(0, 35) != -1) {
                            if (this.field12458 == AutoBuy.NestedType551.IDLE || this.field12458 == AutoBuy.NestedType551.SELL_PICK || this.field12458 == AutoBuy.NestedType551.SELL_SEND || this.field12458 == AutoBuy.NestedType551.SELL_WAIT) {
                                this.field12503 = 3;
                                this.field12469.clear();
                                this.field12459.operation3616();
                                this.field12458 = AutoBuy.NestedType551.FLIP_SEARCH;
                            }
                        }
                    } else {
                        this.field12458 = AutoBuy.NestedType551.REJOIN_HUB;
                        this.field12459.operation3616();
                    }
                }
            }
        };
        this.addSetting(new SeparatorSetting(field12510));
        this.field12450 = this.addSetting(new KeybindSetting(field12511, field12512));
        this.field12451 = this.addSetting(new BooleanSetting(field12513, field12514, false));
        this.field12452 = this.addSetting(new BooleanSetting(field12515, field12516, false));
        this.field12455 = this.addSetting(new NumberSetting(field12517, field12518).operation2124(1, 50).operation2118(field12519).operation2114(field12520));
        this.field12456 = this.addSetting(new NumberSetting(field12521, field12522).operation2124(0, 60).operation2118(field12523).operation2114(field12524));
        this.field12453 = new NumberSetting(field12525, field12526).operation2124(10, 200).operation2118(field12527).operation2114(field12528);
        this.field12454 = new NumberSetting(field12529, field12530).operation2124(10, 400).operation2118(field12531).operation2114(field12532);
    }

    private static enum NestedType551 {

        IDLE,
        SEND,
        WAIT_LOTS,
        SELL_PICK,
        SELL_SEND,
        SELL_WAIT,
        FLIP_SEARCH,
        FLIP_BUY,
        RESELL,
        REJOIN_HUB,
        REJOIN_ANARCHY,
        RESUME_PAGE,
        STASH,
        RELIST_SEARCH,
        RELIST_PULL
    }

    public static final class NestedType552 extends SliderWidget {

        private final String field12646;

        private final NumberSetting field12647;

        public NestedType552(int intValue1, int intValue2_2, int intValue3, String text4, NumberSetting value5) {
            super(intValue1, intValue2_2, intValue3, 20, Text.literal(text4 + ": " + value5.operation2119() + "%"), value5.operation2106());
            this.field12646 = text4;
            this.field12647 = value5;
        }

        protected void updateMessage() {
            this.setMessage(Text.literal(this.field12646 + ": " + this.field12647.operation2119() + "%"));
        }

        protected void applyValue() {
            this.field12647.operation2126((float) this.value);
        }
    }
}
