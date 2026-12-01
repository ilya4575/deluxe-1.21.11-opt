package client.modules.misc;

import client.utils.WindowTitleManager;

import client.DeluxeClient;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.DiscordNative;
import com.deluxe.lib.discord.DiscordHandlers;
import com.deluxe.lib.discord.DiscordPresence;
import java.util.Locale;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;

@ModuleInfo(name = "DiscordRPC", description = "Показывает клиент в статусе Discord.", category = Category.MISC)
public final class DiscordRPC extends Module {

    private static DiscordRPC field7154;

    private final DiscordHandlers field7155 = new DiscordHandlers();

    private volatile Thread field7156;

    private volatile String field7157 = "";

    private long field7158;

    private static final String TEXT_OS_NAME = "os.name";

    private static final String TEXT_LINUX = "linux";

    private static final long field7159 = 1000L;

    private static final String TEXT_DELUXE_DISCORD_RPC = "deluxe-discord-rpc";

    private static final String field7160 = "1527791397556588664";

    private static final long field7161 = 2000L;

    private static final String field7162 = "Discord RPC недоступен: {}";

    private static final String TEXT_FEEL_DELUXE = "cracked by t.me/readysrs";

    private static final String field7163 = "https://i.ibb.co/hxsyxR5h/ASD1-ASD0000-0200-2.gif";

    private static final String field7164 = WindowTitleManager.BRAND_NAME;

    private static final String TEXT_FEEL_DELUXE_2 = "cracked by t.me/readysrs";

    private static final String field7165 = "Телеграм";

    private static final String field7166 = WindowTitleManager.TELEGRAM_URL;

    private static final String field7167 = "Дискорд";

    private static final String field7168 = "https://discord.gg/wWsxQkF2tP";

    private void operation2528() {
        try {
            DiscordNative.field279.Discord_Initialize(field7160, this.field7155, true, "");
            this.operation2529();
            while (this.field7156 == Thread.currentThread()) {
                DiscordNative.field279.Discord_RunCallbacks();
                Thread.sleep(field7161);
            }
        } catch (InterruptedException exception12) {
        } catch (Throwable exception13) {
            DeluxeClient.logger().warn(field7162, exception13.toString());
        } finally {
            try {
                DiscordNative.field279.Discord_ClearPresence();
                DiscordNative.field279.Discord_Shutdown();
            } catch (Throwable exception11) {
            }
        }
    }

    private void operation2529() {
        DiscordPresence value1_2 = new DiscordPresence();
        value1_2.details = "Никнейм: " + ProfileAPI.get().getModel().getName();
        value1_2.state = TEXT_FEEL_DELUXE;
        value1_2.startTimestamp = this.field7158;
        value1_2.largeImageKey = field7163;
        value1_2.largeImageText = field7164;
        if (!this.field7157.isEmpty()) {
            value1_2.smallImageKey = this.field7157;
            value1_2.smallImageText = TEXT_FEEL_DELUXE_2;
        }
        value1_2.button_label_1 = field7165;
        value1_2.button_url_1 = field7166;
        value1_2.button_label_2 = field7167;
        value1_2.button_url_2 = field7168;
        DiscordNative.field279.Discord_UpdatePresence(value1_2);
    }

    public static DiscordRPC getInstance() {
        if (field7154 == null) {
            field7154 = new DiscordRPC();
        }
        return field7154;
    }

    @Override
    protected void onDisable() {
        Thread value1_3 = this.field7156;
        this.field7156 = null;
        if (value1_3 != null) {
            value1_3.interrupt();
        }
    }

    private DiscordRPC() {
        this.field7155.ready = value1 -> {
            if (value1.avatar != null && !value1.avatar.isEmpty()) {
                this.field7157 = "https://cdn.discordapp.com/avatars/" + value1.userId + "/" + value1.avatar + ".png";
            }
            this.operation2529();
        };
    }

    @Override
    protected void onEnable() {
        if (!System.getProperty(TEXT_OS_NAME).toLowerCase(Locale.ROOT).contains(TEXT_LINUX) && this.field7156 == null) {
            this.field7158 = System.currentTimeMillis() / field7159;
            Thread value1_4 = new Thread(this::operation2528, TEXT_DELUXE_DISCORD_RPC);
            value1_4.setDaemon(true);
            this.field7156 = value1_4;
            value1_4.start();
        }
    }
}
