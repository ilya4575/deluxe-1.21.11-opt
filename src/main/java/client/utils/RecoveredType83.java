package client.utils;

import client.events.EventBus;
import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.mixins.BossBarHudAccessor;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class RecoveredType83 implements RecoveredType143, MinecraftAccess {

    private static final Pattern field9826 = Pattern.compile(RecoveredType83.field9850);

    private final RecoveredType98 field9827 = new RecoveredType98();

    private boolean field9828;

    private boolean field9829;

    private boolean field9830;

    private int field9831;

    private long field9832;

    private final EventListener<RecoveredType145> field9833 = value1 -> {
        if (this.field9831 != 0 && value1.getField4685() instanceof GameMessageS2CPacket packet2 && value1.operation1880()) {
            String text4 = packet2.content().getString().toLowerCase();
            if (!text4.contains(field9847) && text4.contains(field9848)) {
                ChatUtils.operation2021(field9849);
                this.operation3269();
                EventBus.getInstance().unsubscribe(this);
            }
        }
    };

    private final EventListener<RecoveredType290> field9834 = value1_2 -> {
        if (this.field9832 == 0L) {
            if (this.field9831 != 0) {
                if (!this.operation3270().equals(TEXT_HOLYWORLD_6)) {
                    this.operation3269();
                    EventBus.getInstance().unsubscribe(this);
                } else if (!this.field9828 && this.operation3273(TEXT_HOLYWORLD_7) == this.field9831) {
                    this.operation3269();
                    EventBus.getInstance().unsubscribe(this);
                } else if (this.field9828) {
                    if (this.operation3273(TEXT_HOLYWORLD_8) == -1) {
                        this.field9828 = false;
                    } else {
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB_2);
                    }
                } else if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value4_2 && value4_2.getTitle().getString().equals(field9845)) {
                    if (((GenericContainerScreenHandler) value4_2.getScreenHandler()).getInventory().size() < 10) {
                        if (!this.field9829) {
                            RecoveredType118.operation1675(operation3268(this.field9831), 0, SlotActionType.PICKUP, false);
                            this.field9829 = true;
                        }
                    } else {
                        if (!this.field9830) {
                            int intValue5 = operation3266(value4_2, this.field9831);
                            if (intValue5 < 0) {
                                intValue5 = operation3272(this.field9831);
                            }
                            RecoveredType118.operation1675(intValue5, 0, SlotActionType.PICKUP, false);
                            this.field9830 = true;
                        }
                    }
                } else {
                    if (this.field9827.operation3610(field9846)) {
                        this.field9827.operation3616();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_LITE);
                    }
                }
            }
        } else if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && System.currentTimeMillis() >= this.field9832) {
            int intValue2 = this.operation3273(this.operation3270());
            if (intValue2 < 1 || intValue2 > 63) {
                intValue2 = Math.abs(this.field9831);
            }
            DELUXE_CLIENT.player.networkHandler.sendChatCommand("an" + intValue2);
            this.operation3269();
            EventBus.getInstance().unsubscribe(this);
        }
    };

    private static final String TEXT_RCT = "rct";

    private static final String field9835 = "Переподключение к текущей анархии (HolyWorld / CopyTime)";

    private static final String TEXT_HOLYWORLD = "HolyWorld";

    private static final String field9836 = "&7Не работает на этом сервере";

    private static final String TEXT_HOLYWORLD_2 = "HolyWorld";

    private static final String field9837 = "&7Вы в режиме PvP";

    private static final String field9838 = "&7Не верный лайт";

    private static final long field9839 = 900L;

    private static final String TEXT_HUB = "hub";

    private static final String TEXT_VANILLA = "Vanilla";

    private static final String TEXT_BOTFILTER = "botfilter";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_FUNTIME_2 = "funtime";

    private static final String TEXT_SKYTIME = "skytime";

    private static final String TEXT_SPACE_TIMES = "space-times";

    private static final String TEXT_FUNSKY = "funsky";

    private static final String TEXT_SPOOKYTIME = "spookytime";

    private static final String TEXT_COPYTIME = "CopyTime";

    private static final String TEXT_HOLYWORLD_3 = "holyworld";

    private static final String TEXT_LEAF = "leaf";

    private static final String field9840 = "vk.com/idwok";

    private static final String field9841 = "(proxy ";

    private static final String TEXT_HOLYWORLD_4 = "HolyWorld";

    private static final String TEXT_REALLYWORLD = "reallyworld";

    private static final String TEXT_REALLYWORLD_2 = "ReallyWorld";

    private static final String TEXT_VANILLA_2 = "Vanilla";

    private static final String TEXT_COPYTIME_2 = "CopyTime";

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final String TEXT_COPYTIME_3 = "CopyTime";

    private static final String TEXT_HOLYWORLD_5 = "HolyWorld";

    private static final String field9842 = "-";

    private static final String field9843 = " -◆-";

    private static final String TEXT_PVP = "pvp";

    private static final String field9844 = "пвп";

    private static final String TEXT_HOLYWORLD_6 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_7 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_8 = "HolyWorld";

    private static final String TEXT_HUB_2 = "hub";

    private static final String field9845 = "Выбор Лайт анархии:";

    private static final long field9846 = 500L;

    private static final String TEXT_LITE = "lite";

    private static final String field9847 = "хаб";

    private static final String field9848 = "не удалось";

    private static final String field9849 = "&7На эту анархию нельзя зайти";

    private static final String field9850 = "(?:#|№)\\s*(\\d+)(?!\\d)";

    private static boolean operation3263(String text0) {
        return text0.equals(TEXT_COPYTIME_2) || text0.equals(TEXT_FUNTIME_3);
    }

    private static int operation3264(ItemStack itemStack0) {
        int intValue1_2 = operation3267(itemStack0.getName().getString());
        if (intValue1_2 > 0) {
            return intValue1_2;
        } else {
            LoreComponent value2 = (LoreComponent) itemStack0.get(DataComponentTypes.LORE);
            if (value2 == null) {
                return -1;
            } else {
                for (Text value4 : value2.lines()) {
                    intValue1_2 = operation3267(value4.getString());
                    if (intValue1_2 > 0) {
                        return intValue1_2;
                    }
                }
                return -1;
            }
        }
    }

    private static int operation3266(GenericContainerScreen value0, int intValue1) {
        for (Slot value3 : ((GenericContainerScreenHandler) value0.getScreenHandler()).slots) {
            if (value3.id >= 18 && !value3.getStack().isEmpty() && operation3264(value3.getStack()) == intValue1) {
                return value3.id;
            }
        }
        return -1;
    }

    private static int operation3267(String text0_2) {
        if (text0_2 != null && !text0_2.isEmpty()) {
            Matcher value1_3 = field9826.matcher(text0_2);
            return value1_3.find() ? Integer.parseInt(value1_3.group(1)) : -1;
        } else {
            return -1;
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_RCT;
    }

    private static int operation3268(int intValue0) {
        return intValue0 < 15 ? 0 : (intValue0 < 33 ? 1 : (intValue0 < 48 ? 2 : 3));
    }

    private void operation3269() {
        this.field9831 = 0;
        this.field9828 = false;
        this.field9832 = 0L;
        this.field9829 = false;
        this.field9830 = false;
    }

    private String operation3270() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.getNetworkHandler() != null && DELUXE_CLIENT.getNetworkHandler().getServerInfo() != null && DELUXE_CLIENT.getNetworkHandler().getBrand() != null) {
            String text1_3 = DELUXE_CLIENT.getNetworkHandler().getServerInfo().address.toLowerCase(Locale.ROOT);
            String text2 = DELUXE_CLIENT.getNetworkHandler().getBrand().toLowerCase(Locale.ROOT);
            if (text2.contains(TEXT_BOTFILTER)) {
                return TEXT_FUNTIME;
            } else if (text1_3.contains(TEXT_FUNTIME_2) || text1_3.contains(TEXT_SKYTIME) || text1_3.contains(TEXT_SPACE_TIMES) || text1_3.contains(TEXT_FUNSKY) || text1_3.contains(TEXT_SPOOKYTIME)) {
                return TEXT_COPYTIME;
            } else if (text2.contains(TEXT_HOLYWORLD_3) || text2.contains(TEXT_LEAF) || text2.contains(field9840) || text2.contains(field9841)) {
                return TEXT_HOLYWORLD_4;
            } else {
                return text1_3.contains(TEXT_REALLYWORLD) ? TEXT_REALLYWORLD_2 : TEXT_VANILLA_2;
            }
        } else {
            return TEXT_VANILLA;
        }
    }

    @Override
    public String getField4071() {
        return field9835;
    }

    private static int operation3272(int intValue0_2) {
        int intValue1_3 = intValue0_2 < 15 ? 1 : (intValue0_2 < 33 ? 15 : (intValue0_2 < 48 ? 33 : 48));
        return 18 + intValue0_2 - intValue1_3;
    }

    @Override
    public void operation616(String[] text1) {
        String text2_2 = this.operation3270();
        if (!text2_2.equals(TEXT_HOLYWORLD) && !operation3263(text2_2)) {
            ChatUtils.operation2021(field9836);
        } else if (text2_2.equals(TEXT_HOLYWORLD_2) && ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().values().stream().map(value0_2 -> value0_2.getName().getString().toLowerCase()).anyMatch(value0_3 -> value0_3.contains(TEXT_PVP) || value0_3.contains(field9844))) {
            ChatUtils.operation2021(field9837);
        } else {
            int intValue3 = this.operation3273(text2_2);
            if (intValue3 > 0 && (intValue3 < 64 || operation3263(text2_2))) {
                EventBus.getInstance().subscribe(this);
                this.field9829 = false;
                this.field9830 = false;
                this.field9831 = intValue3;
                if (operation3263(text2_2)) {
                    this.field9828 = false;
                    this.field9832 = System.currentTimeMillis() + field9839;
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                } else {
                    this.field9828 = true;
                    this.field9832 = 0L;
                }
            } else {
                ChatUtils.operation2021(field9838);
            }
        }
    }

    private int operation3273(String text1_2) {
        Scoreboard value2_2 = DELUXE_CLIENT.world.getScoreboard();
        ScoreboardObjective value3_2 = value2_2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        switch(text1_2) {
            case TEXT_FUNTIME_4:
            case TEXT_COPYTIME_3:
                if (value3_2 != null) {
                    String[] text11 = value3_2.getDisplayName().getString().split(field9842);
                    if (text11.length > 1) {
                        return Integer.parseInt(text11[1]);
                    }
                }
                break;
            case TEXT_HOLYWORLD_5:
                if (value3_2 == null) {
                    return -1;
                }
                for (ScoreboardEntry entry7 : value2_2.getScoreboardEntries(value3_2)) {
                    String text8 = Team.decorateName(value2_2.getScoreHolderTeam(entry7.owner()), entry7.name()).getString();
                    int index9 = text8.indexOf(35);
                    int index10 = text8.indexOf(field9843, index9 + 1);
                    if (index9 != -1 && index10 > index9 + 1) {
                        return Integer.parseInt(text8.substring(index9 + 1, index10));
                    }
                }
        }
        return -1;
    }
}
