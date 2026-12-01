package client.modules;

import client.events.EventBus;
import client.managers.ModuleManager;
import client.settings.Setting;
import client.utils.MinecraftAccess;
import client.utils.Keybind;
import client.utils.ChatUtils;
import client.utils.RecoveredType60;
import java.net.URI;
import java.util.ArrayList;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.OpenUrl;
import net.minecraft.text.HoverEvent.ShowText;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;

/**
 * Deluxe-Opt: полная версия файла с ЕДИНСТВЕННЫМ изменением —
 * в setEnabledSilently() добавлены вызовы onEnable()/onDisable().
 *
 * Причина: setEnabledSilently используется из ProjectileHelper (2 раза),
 * AutoWarden (2), SmoothFeature, TotemGhost. В оригинале он менял флаг и
 * подписку, но не вызывал хуки жизненного цикла, из-за чего внутреннее
 * состояние модулей не инициализировалось и не очищалось.
 *
 * Всё остальное в файле — байт-в-байт как в оригинале.
 */
public abstract class Module implements MinecraftAccess {

    public String name;

    public String description;

    public Category category;

    private boolean enabled;

    private int keyCode = -1;

    public boolean expanded;

    public boolean requiresBeta;

    public static boolean betaAccessBlocked = false;

    private final ArrayList<Setting<?>> settings = new ArrayList<>();

    private static final String field16099 = "§fУ вас нету ";

    private static final String TEXT_BETA = "BETA";

    private static final int field16100 = 16763210;

    private static final String field16101 = "§f - приобрести ее можно в Telegram ";

    private static final String TEXT_DELUXELOL_RU = "t.me/readysrs";

    private static final int field16102 = 4684799;

    private static final String field16103 = "https://t.me/readysrs";

    private static final String field16104 = "Открыть t.me/readysrs";

    private static final String TEXT_NOTIFY_TYPE1_ENABLED = "notify_type1_enabled";

    private static final String TEXT_NOTIFY_TYPE1_DISABLED = "notify_type1_disabled";

    public boolean isEnabled() {
        return this.enabled;
    }

    protected void addSettings(Setting<?>... set1) {
        for (Setting set5 : set1) {
            this.settings.add(set5);
        }
    }

    public Module requireBeta() {
        this.requiresBeta = true;
        return this;
    }

    protected Module() {
        ModuleInfo module1 = this.getClass().getAnnotation(ModuleInfo.class);
        this.name = module1.name();
        this.description = module1.description();
        this.category = module1.category();
        ModuleManager.register(this);
    }

    protected void onDisable() {
    }

    public ArrayList<Setting<?>> getSettings() {
        return this.settings;
    }

    public String getKeybindName() {
        return !this.hasKeybind() ? "" : Keybind.operation4001(this.keyCode).operation4008();
    }

    public boolean hasSettings() {
        return !this.settings.isEmpty();
    }

    public int getKeyCode() {
        return this.keyCode;
    }

    protected void onEnable() {
    }

    protected Module(String text1, String text2, Category value3) {
        this.name = text1;
        this.description = text2 == null ? "" : text2;
        this.category = value3;
        ModuleManager.register(this);
    }

    public Module withKeyCode(int intValue1) {
        this.keyCode = intValue1;
        return this;
    }

    public void toggle() {
        this.setEnabledWithCallbacks(!this.enabled);
    }

    /**
     * Deluxe-Opt: добавлены onEnable()/onDisable() — раньше их здесь не было,
     * хотя в setEnabledWithCallbacks они есть. Поведение унифицировано.
     */
    public void setEnabledSilently(boolean flag1) {
        if (flag1 != this.enabled) {
            this.enabled = flag1;
            if (flag1) {
                EventBus.getInstance().subscribe(this);
                this.onEnable();
            } else {
                EventBus.getInstance().unsubscribe(this);
                this.onDisable();
            }
        }
    }

    public void setEnabled(boolean flag1_2) {
        this.enabled = flag1_2;
    }

    protected <S extends Setting<?>> S addSetting(S value1) {
        this.settings.add(value1);
        return (S) value1;
    }

    public boolean hasKeybind() {
        return this.keyCode != -1;
    }

    public void setEnabledWithCallbacks(boolean flag1_3) {
        if (flag1_3 != this.enabled) {
            if (!flag1_3 || !this.requiresBeta || !betaAccessBlocked && ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.BETA)) {
                this.enabled = flag1_3;
                if (flag1_3) {
                    EventBus.getInstance().subscribe(this);
                    this.onEnable();
                } else {
                    EventBus.getInstance().unsubscribe(this);
                    this.onDisable();
                }
                RecoveredType60.operation1334(flag1_3 ? TEXT_NOTIFY_TYPE1_ENABLED : TEXT_NOTIFY_TYPE1_DISABLED);
            } else {
                ChatUtils.operation2024(Text.literal(field16099).append(Text.literal(TEXT_BETA).setStyle(Style.EMPTY.withColor(field16100).withBold(true))).append(Text.literal(field16101)).append(Text.literal(TEXT_DELUXELOL_RU).setStyle(Style.EMPTY.withColor(field16102).withUnderline(true).withClickEvent(new OpenUrl(URI.create(field16103))).withHoverEvent(new ShowText(Text.literal(field16104))))));
            }
        }
    }
}
