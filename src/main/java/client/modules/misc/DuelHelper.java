package client.modules.misc;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType293;
import java.util.ArrayDeque;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "DuelHelper", description = "Сам ищет дуэли: встаёт в очередь, перезапускает поиск и выходит после боя.", category = Category.MISC)
public final class DuelHelper extends Module {

    private static DuelHelper field9431;

    public RecoveredType311 field9432;

    private final ArrayDeque<DuelHelper.NestedType633> field9433 = new ArrayDeque<>();

    private DuelHelper.NestedType632 field9434 = DuelHelper.NestedType632.IDLE;

    private long field9435;

    private long field9436;

    private long field9437;

    private String field9438;

    private final EventListener<RecoveredType290> field9439 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null) {
            long timestamp2 = System.currentTimeMillis();
            if (!this.field9432.operation5073().equals(this.field9438)) {
                this.field9438 = this.field9432.operation5073();
                this.operation3172("Режим: " + this.field9432.operation5073().toLowerCase());
                this.operation3171(0L);
            }
            while (!this.field9433.isEmpty() && this.field9433.peek().runAt() <= timestamp2) {
                String text4 = this.field9433.poll().command();
                if (text4 == null) {
                    this.operation3166();
                } else {
                    DELUXE_CLIENT.getNetworkHandler().sendChatCommand(text4);
                }
            }
            if (this.field9434 == DuelHelper.NestedType632.WAITING_SEARCH_CONFIRM && timestamp2 - this.field9435 >= field9473) {
                this.operation3166();
            } else if (this.field9434 == DuelHelper.NestedType632.IN_DUEL && this.field9433.isEmpty() && timestamp2 - this.field9437 >= field9474) {
                this.operation3172(field9475);
                this.setEnabledWithCallbacks(false);
            } else if (this.field9434 == DuelHelper.NestedType632.IN_QUEUE && this.field9433.isEmpty() && timestamp2 - this.field9436 >= field9476) {
                this.operation3172(field9477);
                this.operation3166();
            }
        }
    };

    private final EventListener<RecoveredType145> field9440 = value1_2 -> {
        if (value1_2.operation1880() && value1_2.getField4685() instanceof GameMessageS2CPacket packet2 && !packet2.overlay()) {
            String text4_2 = packet2.content().getString();
            DELUXE_CLIENT.execute(() -> this.operation3168(text4_2));
        }
    };

    private static final String field9441 = "Режим";

    private static final String field9442 = "Одиночный /duel search, Командный /duel team search.";

    private static final String field9443 = "Одиночный";

    private static final String field9444 = "Одиночный";

    private static final String field9445 = "Командный";

    private static final String field9446 = "Вы начали поиск";

    private static final String field9447 = "уже был начат";

    private static final String field9448 = "В очереди, ищем соперника";

    private static final String field9449 = "был отменен";

    private static final String field9450 = "был отменён";

    private static final String field9451 = "не было найдено противников";

    private static final String field9452 = "Поиск отменён, перезапускаем";

    private static final long field9453 = 300L;

    private static final String field9454 = "Дуэль начнётся";

    private static final String field9455 = "Дуэль начнется";

    private static final String field9456 = "Соперник найден, дуэль начинается";

    private static final String field9457 = "покинул дуэль";

    private static final String field9458 = "Соперник ливнул, ищем заново";

    private static final long field9459 = 300L;

    private static final String field9460 = "одержала Победу";

    private static final String field9461 = "одержал Победу";

    private static final String field9462 = "Победа, ищем следующую дуэль";

    private static final long field9463 = 300L;

    private static final String field9464 = "одержала Поражение";

    private static final String field9465 = "одержал Поражение";

    private static final String field9466 = "потерпела Поражение";

    private static final String field9467 = "Поражение, ищем снова";

    private static final long field9468 = 300L;

    private static final String field9469 = "Дуэль завершена";

    private static final long field9470 = 300L;

    private static final String field9471 = "Командный";

    private static final String TEXT_DUEL_TEAM_SEARCH = "duel team search";

    private static final String TEXT_DUEL_SEARCH = "duel search";

    private static final String TEXT_DUEL_LEAVE = "duel leave";

    private static final long field9472 = 300L;

    private static final String TEXT_DUELHELPER = "DuelHelper";

    private static final long field9473 = 2000L;

    private static final long field9474 = 2500L;

    private static final String field9475 = "Дуэль началась, модуль выключен";

    private static final long field9476 = 65000L;

    private static final String field9477 = "Прошло 1:05 без соперника, ищем заново";

    private void operation3166() {
        this.field9434 = DuelHelper.NestedType632.WAITING_SEARCH_CONFIRM;
        this.field9435 = System.currentTimeMillis();
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null) {
            DELUXE_CLIENT.getNetworkHandler().sendChatCommand(this.field9432.operation5067(field9471) ? TEXT_DUEL_TEAM_SEARCH : TEXT_DUEL_SEARCH);
        }
    }

    @Override
    protected void onEnable() {
        this.field9433.clear();
        this.field9438 = this.field9432.operation5073();
        this.operation3172("Включён, " + this.field9432.operation5073().toLowerCase() + " режим");
        this.operation3166();
    }

    @Override
    protected void onDisable() {
        this.field9433.clear();
        this.field9434 = DuelHelper.NestedType632.IDLE;
    }

    private void operation3168(String text1) {
        if (this.isEnabled()) {
            if (text1.contains(field9446) || text1.contains(field9447)) {
                this.field9434 = DuelHelper.NestedType632.IN_QUEUE;
                this.field9436 = System.currentTimeMillis();
                this.operation3172(field9448);
            }
            if (text1.contains(field9449) || text1.contains(field9450) || text1.contains(field9451)) {
                this.operation3172(field9452);
                this.field9434 = DuelHelper.NestedType632.IDLE;
                this.field9433.clear();
                this.field9433.add(new DuelHelper.NestedType633(null, System.currentTimeMillis() + field9453));
            }
            if (text1.contains(field9454) || text1.contains(field9455)) {
                this.field9437 = System.currentTimeMillis();
                if (this.field9434 != DuelHelper.NestedType632.IN_DUEL) {
                    this.operation3172(field9456);
                }
                this.field9434 = DuelHelper.NestedType632.IN_DUEL;
            }
            if (text1.contains(field9457) && this.field9434 == DuelHelper.NestedType632.IN_DUEL && (DELUXE_CLIENT.player == null || !text1.contains(DELUXE_CLIENT.player.getName().getString()))) {
                this.operation3172(field9458);
                this.operation3171(field9459);
            }
            if (text1.contains(field9460) || text1.contains(field9461)) {
                this.operation3172(field9462);
                this.operation3171(field9463);
            }
            if (text1.contains(field9464) || text1.contains(field9465) || text1.contains(field9466)) {
                this.operation3172(field9467);
                this.operation3171(field9468);
            }
            if (text1.contains(field9469) && this.field9434 == DuelHelper.NestedType632.IN_DUEL) {
                this.operation3171(field9470);
            }
        }
    }

    private DuelHelper() {
        this.field9432 = this.addSetting(new RecoveredType311(field9441, field9442, field9443, field9444, field9445));
    }

    private void operation3171(long longValue1) {
        this.field9434 = DuelHelper.NestedType632.IDLE;
        this.field9433.clear();
        long timestamp3 = System.currentTimeMillis();
        this.field9433.add(new DuelHelper.NestedType633(TEXT_DUEL_LEAVE, timestamp3 + longValue1));
        this.field9433.add(new DuelHelper.NestedType633(null, timestamp3 + longValue1 + field9472));
    }

    private void operation3172(String text1_2) {
        ChatUtils.operation2028(ChatUtils.operation2027(TEXT_DUELHELPER, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET)).append(Text.literal(text1_2)));
    }

    public static DuelHelper getInstance() {
        if (field9431 == null) {
            field9431 = new DuelHelper();
        }
        return field9431;
    }

    private static enum NestedType632 {

        IDLE, WAITING_SEARCH_CONFIRM, IN_QUEUE, IN_DUEL
    }

    private record NestedType633(String command, long runAt) {
    }
}
