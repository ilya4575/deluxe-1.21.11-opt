package client.modules.misc;

import client.events.RecoveredType290;
import client.mixins.ClientCommonNetworkHandlerAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType282;
import client.utils.RecoveredType349;
import java.util.Locale;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;

@ModuleInfo(name = "AutoLeave", description = "Сам уходит с сервера: мало ХП, модератор в табе или чужой игрок рядом.", category = Category.MISC)
public final class AutoLeave extends Module {

    private static AutoLeave field5131;

    public RecoveredType197 field5132;

    public BooleanSetting field5133;

    public RecoveredType213 field5134;

    public RecoveredType2 field5135;

    public RecoveredType2 field5136;

    private boolean field5137;

    private final EventListener<RecoveredType290> field5138 = value1 -> {
        if (!this.field5137 && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.getNetworkHandler() != null && !DELUXE_CLIENT.isConnectedToLocalServer()) {
            if (this.field5132.operation3993(field5159) && DELUXE_CLIENT.player.getHealth() <= this.field5135.getValueRestored2128()) {
                this.operation2061("Здоровье " + String.format(Locale.US, field5160, DELUXE_CLIENT.player.getHealth()) + " хп");
            } else {
                if (this.field5132.operation3993(field5161)) {
                    for (PlayerListEntry list3 : DELUXE_CLIENT.getNetworkHandler().getPlayerList()) {
                        if (RecoveredType349.field9214.matcher(list3.getProfile().name()).matches()) {
                            Team value4 = DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(list3.getProfile().name());
                            String text5 = value4 != null && !value4.getPrefix().getString().trim().isEmpty() ? value4.getPrefix().getString().trim() : (list3.getDisplayName() == null ? "" : list3.getDisplayName().getString().replace(list3.getProfile().name(), "").trim());
                            if (!text5.isEmpty() && RecoveredType349.field9215.matcher(text5.toLowerCase(Locale.ROOT)).matches()) {
                                this.operation2061("Модератор " + list3.getProfile().name() + " в табе");
                                return;
                            }
                        }
                    }
                }
                if (this.field5132.operation3993(field5162)) {
                    for (AbstractClientPlayerEntity player7 : DELUXE_CLIENT.world.getPlayers()) {
                        if (player7 != DELUXE_CLIENT.player && !RecoveredType191.operation2041(player7.getGameProfile().name()) && !(player7.distanceTo(DELUXE_CLIENT.player) > this.field5136.getValueRestored2128())) {
                            this.operation2061("Игрок " + player7.getGameProfile().name() + " в " + String.format(Locale.US, field5163, player7.distanceTo(DELUXE_CLIENT.player)) + " бл");
                            return;
                        }
                    }
                }
            }
        }
    };

    private static final String field5139 = "Условия";

    private static final String field5140 = "Когда уходить: мало ХП, модератор появился в табе, не-друг подошёл близко.";

    private static final String field5141 = "Мало ХП";

    private static final String field5142 = "Модератор";

    private static final String field5143 = "Игрок рядом";

    private static final String field5144 = "Разрыв соединения";

    private static final String field5145 = "Полностью выйти с сервера вместо команды.";

    private static final String field5146 = "Команда";

    private static final String field5147 = "Команда ухода, когда разрыв выключен.";

    private static final String field5148 = "/hub";

    private static final String field5149 = "Мин. ХП";

    private static final String field5150 = "Уходить, когда здоровье не выше этого.";

    private static final double field5151 = 5.0;

    private static final double field5152 = 20.0;

    private static final double field5153 = 0.5;

    private static final String field5154 = "Дистанция";

    private static final String field5155 = "Уходить, когда не-друг ближе этого расстояния.";

    private static final double field5156 = 10.0;

    private static final double field5157 = 100.0;

    private static final String field5158 = "/";

    private static final String TEXT_AUTOLEAVE = "AutoLeave";

    private static final String field5159 = "Мало ХП";

    private static final String field5160 = "%.1f";

    private static final String field5161 = "Модератор";

    private static final String field5162 = "Игрок рядом";

    private static final String field5163 = "%.1f";

    private static final String field5164 = "Игрок рядом";

    private static final String field5165 = "Мало ХП";

    private AutoLeave() {
        this.field5132 = this.addSetting(new RecoveredType197(field5139, field5140, new String[] { field5141, field5142, field5143 }));
        this.field5133 = this.addSetting(new BooleanSetting(field5144, field5145, false));
        this.field5134 = this.addSetting(new RecoveredType213(field5146, field5147, field5148, 32));
        this.field5134.operation3277(() -> !this.field5133.isValueRestored1601());
        this.field5135 = this.addSetting(new RecoveredType2(field5149, field5150, field5151, 1.0, field5152, field5153));
        this.field5135.operation3277(() -> this.field5132.operation3993(field5165));
        this.field5136 = this.addSetting(new RecoveredType2(field5154, field5155, field5156, 1.0, field5157, 1.0));
        this.field5136.operation3277(() -> this.field5132.operation3993(field5164));
    }

    private void operation2061(String text1) {
        this.field5137 = true;
        if (this.field5133.isValueRestored1601()) {
            ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.player.networkHandler).connection().disconnect(Text.literal("[AutoLeave] " + text1));
        } else if (!this.field5134.getValue().isBlank()) {
            DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field5134.getValue().startsWith(field5158) ? this.field5134.getValue().substring(1) : this.field5134.getValue());
            RecoveredType282.operation4872(this.category.getIcon(), TEXT_AUTOLEAVE, text1, true);
        }
        this.setEnabledWithCallbacks(false);
    }

    @Override
    protected void onEnable() {
        this.field5137 = false;
    }

    public static AutoLeave getInstance() {
        if (field5131 == null) {
            field5131 = new AutoLeave();
        }
        return field5131;
    }
}
