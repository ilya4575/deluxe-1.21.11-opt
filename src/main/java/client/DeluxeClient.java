package client;

import client.events.ClientTickEvent;
import client.events.Event;
import client.events.EventBus;
import client.managers.ModuleManager;
import client.render.FrameLibrary;
import client.ui.ClickGuiScreen;
import client.utils.RecoveredType114;
import client.utils.RecoveredType123;
import client.utils.RecoveredType124;
import client.utils.RecoveredType133;
import client.utils.RecoveredType134;
import client.utils.RecoveredType146;
import client.utils.RecoveredType149;
import client.utils.RecoveredType183;
import client.utils.RecoveredType196;
import client.utils.RecoveredType199;
import client.utils.RecoveredType222;
import client.utils.RecoveredType226;
import client.utils.RecoveredType236;
import client.utils.RecoveredType238;
import client.utils.RecoveredType239;
import client.utils.RecoveredType257;
import client.utils.RecoveredType260;
import client.utils.RecoveredType261;
import client.utils.RecoveredType265;
import client.utils.RecoveredType28;
import client.utils.RecoveredType285;
import client.utils.RecoveredType294;
import client.utils.ConfigManager;
import client.utils.RecoveredType313;
import client.utils.RecoveredType321;
import client.utils.RecoveredType340;
import client.utils.AccountManager;
import client.utils.RecoveredType83;
import client.utils.RecoveredType86;
import client.utils.RecoveredType9;
import client.utils.RecoveredType94;
import java.util.ArrayList;
import lombok.Generated;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;

public class DeluxeClient implements ClientModInitializer, ModInitializer {

    public static final String TEXT_DELUXE = "deluxe";

    private static final DeluxeClient instance = new DeluxeClient();

    private static final Logger logger = LoggerFactory.getLogger(DeluxeClient.TEXT_DELUXE_3);

    private long loadTimeMillis;

    private boolean loaded;

    private RecoveredType313 commandDispatcher;

    private KeyBinding openGuiKey;

    private final FrameLibrary frameLibrary = new FrameLibrary();

    private static final String TEXT_DELUXE_INITIALIZED = "cracked by t.me/readysrs initialized";

    private static final String TEXT_SMDXYXZ = "smdxyxz";

    private static final String TEXT_SUN_FONT_LAYOUT_FFM = "sun.font.layout.ffm";

    private static final String TEXT_FALSE = "false";

    private static final String TEXT_RENDER_WARMUP = "render_warmup";

    private static final String TEXT_SHUTDOWN = "shutdown";

    private static final String field1536 = ".";

    private static final String TEXT_KEY_DELUXE_CLICKGUI = "key.deluxe.clickgui";

    private static final String TEXT_DELUXE_OPENGUI = "deluxe.openGui";

    private static final String TEXT_DELUXE_OPEN_GUI = "DELUXE_OPEN_GUI";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_DELUXE_3 = "deluxe";

    @Generated
    protected boolean canEqual(Object value1) {
        return value1 instanceof DeluxeClient;
    }

    @Generated
    public FrameLibrary framelibrary() {
        return this.frameLibrary;
    }

    @Generated
    public DeluxeClient openGuiKey(KeyBinding value1_2) {
        this.openGuiKey = value1_2;
        return this;
    }

    public void load() {
        ProfileAPI.create(TEXT_SMDXYXZ, 1, RoleObject.ADMIN);
        this.loadTimeMillis = System.currentTimeMillis();
        System.setProperty(TEXT_SUN_FONT_LAYOUT_FFM, TEXT_FALSE);
        RecoveredType94.operation3411();
        RecoveredType86.operation1567();
        RecoveredType133.operation1823();
        RecoveredType238.operation2410();
        RecoveredType261.operation4783();
        ModuleManager.initialize();
        EventBus.getInstance().subscribe(AccountManager.getField3585());
        EventBus.getInstance().subscribe(RecoveredType239.getInstance());
        EventBus.getInstance().subscribe(RecoveredType149.getInstance());
        EventBus.getInstance().subscribe(RecoveredType199.getInstance());
        EventBus.getInstance().subscribe(RecoveredType340.getInstance());
        EventBus.getInstance().subscribe(RecoveredType226.getInstance());
        this.registerCosmetics();
        this.initCommands();
        this.registerOpenKey();
        this.registerTicks();
        ConfigManager.operation933();
        ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping) value1_3 -> this.unload());
        ClientPlayConnectionEvents.JOIN.register((Join) (value1_4, value2, value3) -> {
            if (this.loaded) {
                ConfigManager.operation918();
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((Disconnect) (value1_5, value2_2) -> {
            if (this.loaded) {
                ConfigManager.operation918();
            }
        });
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (this.loaded) {
                ConfigManager.operation914();
            }
        }));
        ResourceLoader.get(ResourceType.CLIENT_RESOURCES).registerReloader(operation994(TEXT_RENDER_WARMUP), (SynchronousResourceReloader) value0 -> {
            MinecraftClient client1 = MinecraftClient.getInstance();
            if (client1 != null) {
                client1.execute(() -> {
                    RecoveredType94.operation3378();
                    RecoveredType222.operation2193();
                    RecoveredType238.operation2411();
                });
            }
        });
        this.loaded = true;
    }

    @Generated
    public boolean loaded() {
        return this.loaded;
    }

    @Generated
    public static DeluxeClient inst() {
        return instance;
    }

    @Generated
    @Override
    public int hashCode() {
        byte byteValue1 = 59;
        int intValue2 = 1;
        long longValue3 = this.loadTimeMs();
        intValue2 = intValue2 * 59 + (int) (longValue3 >>> 32 ^ longValue3);
        intValue2 = intValue2 * 59 + (this.loaded() ? 79 : 97);
        RecoveredType313 value5 = this.commandDispatcher();
        intValue2 = intValue2 * 59 + (value5 == null ? 43 : value5.hashCode());
        KeyBinding value6 = this.openGuiKey();
        intValue2 = intValue2 * 59 + (value6 == null ? 43 : value6.hashCode());
        FrameLibrary value7 = this.framelibrary();
        return intValue2 * 59 + (value7 == null ? 43 : value7.hashCode());
    }

    public void unload() {
        ConfigManager.operation914();
        RecoveredType86.operation1550();
        RecoveredType94.operation3368();
        this.loaded = false;
        logger.info(TEXT_SHUTDOWN);
    }

    @Generated
    public DeluxeClient commandDispatcher(RecoveredType313 value1_6) {
        this.commandDispatcher = value1_6;
        return this;
    }

    public static Identifier operation994(String text0) {
        return Identifier.of(TEXT_DELUXE_2, text0);
    }

    @Generated
    @Override
    public boolean equals(Object value1_7) {
        if (value1_7 == this) {
            return true;
        } else if (!(value1_7 instanceof DeluxeClient value2_4)) {
            return false;
        } else if (!value2_4.canEqual(this)) {
            return false;
        } else if (this.loadTimeMs() != value2_4.loadTimeMs()) {
            return false;
        } else if (this.loaded() != value2_4.loaded()) {
            return false;
        } else {
            RecoveredType313 value3_3 = this.commandDispatcher();
            RecoveredType313 value4 = value2_4.commandDispatcher();
            if (value3_3 == null ? value4 == null : value3_3.equals(value4)) {
                KeyBinding value5_2 = this.openGuiKey();
                KeyBinding value6_2 = value2_4.openGuiKey();
                if (value5_2 == null ? value6_2 == null : value5_2.equals(value6_2)) {
                    FrameLibrary value7_2 = this.framelibrary();
                    FrameLibrary value8 = value2_4.framelibrary();
                    return value7_2 == null ? value8 == null : value7_2.equals(value8);
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }

    private void registerOpenKey() {
        this.openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(TEXT_KEY_DELUXE_CLICKGUI, Type.KEYSYM, 344, Category.GAMEPLAY));
        ClientTickEvents.END_CLIENT_TICK.register((EndTick) value1_8 -> {
            while (this.openGuiKey.wasPressed()) {
                if (value1_8.currentScreen == null) {
                    value1_8.setScreen(ClickGuiScreen.instance());
                }
            }
        });
        if (Boolean.getBoolean(TEXT_DELUXE_OPENGUI) || System.getenv(TEXT_DELUXE_OPEN_GUI) != null) {
            ClientTickEvents.END_CLIENT_TICK.register((EndTick) value0_2 -> {
                if (value0_2.currentScreen instanceof RecoveredType236) {
                    value0_2.setScreen(ClickGuiScreen.instance());
                }
            });
        }
    }

    public void onInitialize() {
        logger.info(TEXT_DELUXE_INITIALIZED);
    }

    @Generated
    public DeluxeClient loaded(boolean flag1) {
        this.loaded = flag1;
        return this;
    }

    @Generated
    public RecoveredType313 commandDispatcher() {
        return this.commandDispatcher;
    }

    private void initCommands() {
        ArrayList list1 = new ArrayList();
        list1.add(new RecoveredType321());
        list1.add(new RecoveredType9());
        list1.add(new RecoveredType146());
        list1.add(new RecoveredType124());
        list1.add(new RecoveredType183());
        list1.add(new RecoveredType28());
        list1.add(new RecoveredType257());
        list1.add(new RecoveredType123());
        list1.add(new RecoveredType285());
        list1.add(new RecoveredType83());
        list1.add(new RecoveredType294());
        list1.add(new RecoveredType265());
        list1.add(new RecoveredType114(list1));
        this.commandDispatcher = new RecoveredType313(list1, field1536);
    }

    @Generated
    public long loadTimeMs() {
        return this.loadTimeMillis;
    }

    @Generated
    @Override
    public String toString() {
        return "cracked by t.me/readysrs(loadTimeMs=" + this.loadTimeMs() + ", loaded=" + this.loaded() + ", commandDispatcher=" + this.commandDispatcher() + ", openGuiKey=" + this.openGuiKey() + ", framelibrary=" + this.framelibrary() + ")";
    }

    public void onInitializeClient() {
        instance.load();
    }

    private void registerCosmetics() {
        RecoveredType134.operation1802();
        RecoveredType134.operation1794();
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((LivingEntityFeatureRendererRegistrationCallback) (value0_3, value1_9, value2_3, value3_2) -> {
            if (value1_9 instanceof PlayerEntityRenderer player4) {
                value2_3.register(new RecoveredType260(player4));
            }
        });
        RecoveredType196.operation2054();
    }

    @Generated
    public static Logger logger() {
        return logger;
    }

    @Generated
    public KeyBinding openGuiKey() {
        return this.openGuiKey;
    }

    private void registerTicks() {
        ClientTickEvents.START_CLIENT_TICK.register((StartTick) value0_4 -> {
            if (EventBus.getInstance().hasListeners(ClientTickEvent.class)) {
                EventBus.getInstance().post(new ClientTickEvent(Event.Phase.PRE));
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register((EndTick) value0_5 -> {
            if (EventBus.getInstance().hasListeners(ClientTickEvent.class)) {
                EventBus.getInstance().post(new ClientTickEvent(Event.Phase.POST));
            }
        });
    }

    @Generated
    public DeluxeClient loadTimeMs(long longValue1) {
        this.loadTimeMillis = longValue1;
        return this;
    }
}
