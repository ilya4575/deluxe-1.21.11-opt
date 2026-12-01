package client.modules.misc;

import client.events.RecoveredType145;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType213;
import client.utils.EventListener;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

@ModuleInfo(name = "AutoRegister", description = "Автоматически вводит пароль при запросе регистрации или входа.", category = Category.MISC)
public final class AutoRegister extends Module {

    private static AutoRegister field4272;

    public RecoveredType213 field4273;

    public RecoveredType213 field4274;

    public RecoveredType213 field4275;

    private long field4276;

    private final EventListener<RecoveredType145> field4277 = value1 -> {
        if (DELUXE_CLIENT.player != null && value1.operation1880() && !this.field4273.getValue().isEmpty() && System.currentTimeMillis() - this.field4276 >= field4288 && value1.getField4685() instanceof GameMessageS2CPacket packet2) {
            String text4 = packet2.content().getString().toLowerCase();
            if (text4.contains(field4289) || text4.contains(field4290) || text4.contains(TEXT_LOGIN) || text4.contains(field4291)) {
                this.field4276 = System.currentTimeMillis();
                this.operation1730(this.field4275.getValue());
            } else if (text4.contains(field4292) || text4.contains(TEXT_REGISTER)) {
                this.field4276 = System.currentTimeMillis();
                this.operation1730(this.field4274.getValue());
            }
        }
    };

    private static final String field4278 = "Пароль";

    private static final String field4279 = "Твой пароль сервера для регистрации и входа.";

    private static final String field4280 = "Команда регистрации";

    private static final String field4281 = "%pass% заменяется на пароль.";

    private static final String field4282 = "reg %pass% %pass%";

    private static final String field4283 = "Команда входа";

    private static final String field4284 = "%pass% заменяется на пароль.";

    private static final String field4285 = "l %pass%";

    private static final String field4286 = "/";

    private static final String field4287 = "%pass%";

    private static final long field4288 = 2000L;

    private static final String field4289 = "войд";

    private static final String field4290 = "логин";

    private static final String TEXT_LOGIN = "login";

    private static final String field4291 = "авториз";

    private static final String field4292 = "регист";

    private static final String TEXT_REGISTER = "register";

    private void operation1730(String text1) {
        DELUXE_CLIENT.player.networkHandler.sendChatCommand((text1.startsWith(field4286) ? text1.substring(1) : text1).replace(field4287, this.field4273.getValue()));
    }

    private AutoRegister() {
        this.field4273 = this.addSetting(new RecoveredType213(field4278, field4279, "", 64));
        this.field4274 = new RecoveredType213(field4280, field4281, field4282, 128);
        this.field4275 = new RecoveredType213(field4283, field4284, field4285, 128);
    }

    public static AutoRegister getInstance() {
        if (field4272 == null) {
            field4272 = new AutoRegister();
        }
        return field4272;
    }
}
