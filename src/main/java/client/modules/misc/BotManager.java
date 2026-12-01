package client.modules.misc;

import client.events.ClientTickEvent;
import client.mixins.MinecraftClientAccessor;
import client.mixins.ClientConnectionAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.ButtonSetting;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType236;
import client.utils.RecoveredType314;
import client.utils.RecoveredType317;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ResourcePackPolicy;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.resource.server.ServerResourcePackManager.AcceptanceStatus;
import net.minecraft.client.session.Session;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.common.ClearDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackRemoveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerTransferS2CPacket;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ChatSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.ClearTitleS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.CraftFailedResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenMountScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenWrittenBookS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookAddS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookSettingsS2CPacket;
import net.minecraft.network.packet.s2c.play.RemoveMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
import net.minecraft.network.packet.s2c.play.SetCameraEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleFadeS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Uuids;

@ModuleInfo(name = "BotManager", description = "Подключает дополнительные аккаунты, держит их в фоне и переключает управление между ними.", category = Category.MISC)
public final class BotManager extends Module {

    private static BotManager field16060;

    private static boolean field16061;

    private final ArrayList<BotManager.NestedType589> field16062 = new ArrayList<>();

    private BotManager.NestedType589 field16063;

    private BotManager.NestedType589 field16064;

    private final EventListener<ClientTickEvent> field16065 = value1 -> {
        if (value1.operation1701()) {
            for (BotManager.NestedType589 value3 : new ArrayList<>(this.field16062)) {
                if (value3 != this.field16063 && value3.field16077 != null) {
                    if (!value3.field16077.isOpen()) {
                        this.field16062.remove(value3);
                        ChatUtils.operation2021("&8[&dBotManager&8] &fСессия &d" + value3.field16073 + " &fотключена" + (value3.field16082 != null ? ": " + value3.field16082.getString() : field16071));
                    } else {
                        this.operation4746(value3);
                    }
                }
            }
            for (BotManager.NestedType589 value6 : this.field16062) {
                while (!value6.field16084.isEmpty() && (this.operation4744(value6) == null || this.operation4744(value6).getInventory().getStack(value6.field16084.peek()).isEmpty())) {
                    value6.field16084.poll();
                }
                if (!value6.field16084.isEmpty()) {
                    this.operation4736(value6, value6.field16084.poll(), 1, SlotActionType.THROW);
                }
            }
            if (this.field16064 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null) {
                this.field16064.field16077 = DELUXE_CLIENT.getNetworkHandler().getConnection();
                this.field16063 = this.field16064;
                this.field16064 = null;
            }
            if (this.field16064 != null && DELUXE_CLIENT.player == null && (DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen || DELUXE_CLIENT.currentScreen instanceof MultiplayerScreen || DELUXE_CLIENT.currentScreen instanceof TitleScreen || DELUXE_CLIENT.currentScreen instanceof RecoveredType236)) {
                this.field16062.remove(this.field16064);
                ChatUtils.operation2021("&8[&dBotManager&8] &fНе удалось подключить &d" + this.field16064.field16073 + "&f.");
                this.field16064 = null;
                if (this.operation4729() != null) {
                    this.operation4732(this.operation4729());
                }
            }
            if (this.field16063 != null && this.field16063.field16077 != null && !this.field16063.field16077.isOpen()) {
                this.field16062.remove(this.field16063);
                if (!(DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen) && this.field16063.field16075) {
                    this.field16063 = null;
                    for (BotManager.NestedType589 value7 : this.field16062) {
                        if (value7.field16077 != null) {
                            value7.field16077.disconnect(Text.literal(TEXT_DISCONNECTED_2));
                        }
                    }
                    this.field16062.clear();
                } else {
                    this.field16063 = null;
                    if (this.operation4729() != null) {
                        this.operation4732(this.operation4729());
                    }
                }
            }
            if (this.field16063 == null && this.field16064 == null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null) {
                this.field16063 = new BotManager.NestedType589(DELUXE_CLIENT.getSession().getUsername(), DELUXE_CLIENT.getCurrentServerEntry() != null ? DELUXE_CLIENT.getCurrentServerEntry().address : "", this.field16062.stream().noneMatch(value0 -> value0.field16075), DELUXE_CLIENT.getSession());
                this.field16063.field16077 = DELUXE_CLIENT.getNetworkHandler().getConnection();
                this.field16062.add(this.field16063);
            }
        }
    };

    private static final String field16066 = "Окно ботов";

    private static final String field16067 = "Открывает окно управления аккаунтами и просмотра инвентарей.";

    private static final String field16068 = "Открыть";

    private static final String field16069 = "BotManager выключен";

    private static final String field16070 = "&8[&dBotManager&8] &fБоты работают только на сервере, не в одиночной игре.";

    private static final String TEXT_DISCONNECTED = "Disconnected";

    private static final String TEXT_DELUXE_BOT_TAP = "deluxe_bot_tap";

    private static final String TEXT_DELUXE_BOT_TAP_2 = "deluxe_bot_tap";

    private static final String TEXT_PACKET_HANDLER = "packet_handler";

    private static final String TEXT_DELUXE_BOT_TAP_3 = "deluxe_bot_tap";

    private static final String field16071 = ".";

    private static final String TEXT_DISCONNECTED_2 = "Disconnected";

    private void operation4721(BotManager.NestedType589 value1_2) {
        ClientPlayerEntity player2 = DELUXE_CLIENT.player;
        ClientWorld value3_2 = DELUXE_CLIENT.world;
        ClientPlayerInteractionManager value4_3 = DELUXE_CLIENT.interactionManager;
        DELUXE_CLIENT.player = value1_2.field16078;
        DELUXE_CLIENT.world = value1_2.field16079;
        DELUXE_CLIENT.interactionManager = value1_2.field16080;
        value1_2.field16078 = player2;
        value1_2.field16079 = value3_2;
        value1_2.field16080 = value4_3;
    }

    public static BotManager getInstance() {
        if (field16060 == null) {
            field16060 = new BotManager();
        }
        return field16060;
    }

    public void operation4724(String text1, String text2) {
        if (!text1.isBlank() && !text2.isBlank() && this.field16064 == null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field16063 != null) {
            if (DELUXE_CLIENT.isIntegratedServerRunning()) {
                ChatUtils.operation2021(field16070);
            } else {
                this.operation4740();
                DELUXE_CLIENT.player = null;
                DELUXE_CLIENT.world = null;
                DELUXE_CLIENT.interactionManager = null;
                this.field16064 = new BotManager.NestedType589(text1.trim(), text2.trim(), false, new Session(text1.trim(), Uuids.getOfflinePlayerUuid(text1.trim()), "", Optional.empty(), Optional.empty()));
                this.field16062.add(this.field16064);
                ((MinecraftClientAccessor) DELUXE_CLIENT).setUser(this.field16064.field16076);
                ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(text2.trim()), new ServerInfo(text2.trim(), text2.trim(), ServerType.OTHER), false, null);
            }
        }
    }

    @Generated
    public BotManager.NestedType589 getField16063() {
        return this.field16063;
    }

    @Generated
    public BotManager.NestedType589 getField16064() {
        return this.field16064;
    }

    private BotManager.NestedType589 operation4729() {
        return this.field16062.stream().filter(value0_2 -> value0_2.field16075).findFirst().orElse(this.field16062.isEmpty() ? null : this.field16062.getLast());
    }

    public void operation4732(BotManager.NestedType589 value1_3) {
        if (value1_3 != this.field16063 && value1_3.field16077 != null && value1_3.field16077.isOpen() && value1_3.field16078 != null && value1_3.field16079 != null && value1_3.field16080 != null && (this.field16063 == null || DELUXE_CLIENT.player != null) && !DELUXE_CLIENT.isIntegratedServerRunning()) {
            if (this.field16063 != null) {
                this.operation4740();
            }
            synchronized (value1_3) {
                value1_3.field16081 = true;
            }
            if (((ClientConnectionAccessor) value1_3.field16077).getChannel().pipeline().get(TEXT_DELUXE_BOT_TAP) != null) {
                ((ClientConnectionAccessor) value1_3.field16077).getChannel().pipeline().remove(TEXT_DELUXE_BOT_TAP_2);
            }
            this.operation4746(value1_3);
            DELUXE_CLIENT.joinWorld(value1_3.field16079);
            DELUXE_CLIENT.player = value1_3.field16078;
            DELUXE_CLIENT.interactionManager = value1_3.field16080;
            DELUXE_CLIENT.setCameraEntity(value1_3.field16078);
            ((MinecraftClientAccessor) DELUXE_CLIENT).setUser(value1_3.field16076);
            DELUXE_CLIENT.inGameHud.getBossBarHud().clear();
            DELUXE_CLIENT.inGameHud.clearTitle();
            DELUXE_CLIENT.setScreen(null);
            DELUXE_CLIENT.getServerResourcePackProvider().init(value1_3.field16077, value1_3.field16078.networkHandler.getServerInfo() != null && value1_3.field16078.networkHandler.getServerInfo().getResourcePackPolicy() != ResourcePackPolicy.ENABLED ? (value1_3.field16078.networkHandler.getServerInfo().getResourcePackPolicy() == ResourcePackPolicy.DISABLED ? AcceptanceStatus.DECLINED : AcceptanceStatus.PENDING) : AcceptanceStatus.ALLOWED);
            value1_3.field16077.send(new Full(value1_3.field16078.getX(), value1_3.field16078.getY(), value1_3.field16078.getZ(), value1_3.field16078.getYaw(), value1_3.field16078.getPitch(), value1_3.field16078.isOnGround(), value1_3.field16078.horizontalCollision), null);
            this.field16063 = value1_3;
            ChatUtils.operation2021("&8[&dBotManager&8] &fУправление переключено на &d" + value1_3.field16073 + "&f.");
        }
    }

    @Generated
    public ArrayList<BotManager.NestedType589> getField16062() {
        return this.field16062;
    }

    public void operation4734(BotManager.NestedType589 value1_4) {
        if (value1_4 != this.field16063 && value1_4 != this.field16064) {
            if (value1_4.field16077 != null) {
                value1_4.field16077.disconnect(Text.literal(TEXT_DISCONNECTED));
            }
            this.field16062.remove(value1_4);
        }
    }

    public void operation4735(BotManager.NestedType589 value1_5) {
        value1_5.field16084.clear();
        if (this.operation4744(value1_5) != null) {
            for (int index2 = 0; index2 <= 40; index2++) {
                if (!this.operation4744(value1_5).getInventory().getStack(index2).isEmpty()) {
                    value1_5.field16084.add(index2);
                }
            }
        }
    }

    @Override
    protected void onDisable() {
        if (this.field16063 != null && !this.field16063.field16075 && DELUXE_CLIENT.player != null) {
            this.operation4737();
        }
        for (BotManager.NestedType589 value2_2 : this.field16062) {
            if (value2_2 != this.field16063 && value2_2.field16077 != null) {
                value2_2.field16077.disconnect(Text.literal(field16069));
            }
        }
        this.field16062.clear();
        this.field16063 = null;
        this.field16064 = null;
    }

    public void operation4736(BotManager.NestedType589 value1_6, int intValue2, int intValue3, SlotActionType value4) {
        if ((value1_6 != this.field16063 || DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) && (value1_6 == this.field16063 || value1_6.field16078 != null && value1_6.field16080 != null)) {
            (value1_6 == this.field16063 ? DELUXE_CLIENT.interactionManager : value1_6.field16080).clickSlot(this.operation4744(value1_6).playerScreenHandler.syncId, intValue2 < 9 ? 36 + intValue2 : (intValue2 < 36 ? intValue2 : (intValue2 == 40 ? 45 : 44 - intValue2)), intValue3, value4, this.operation4744(value1_6));
        }
    }

    public void operation4737() {
        this.field16062.stream().filter(value0_3 -> value0_3.field16075).findFirst().ifPresent(value1_7 -> this.operation4732(value1_7));
    }

    @Generated
    public static boolean isField16061() {
        return field16061;
    }

    private void operation4740() {
        if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler) {
            DELUXE_CLIENT.player.closeHandledScreen();
        }
        this.field16063.field16078 = DELUXE_CLIENT.player;
        this.field16063.field16079 = DELUXE_CLIENT.world;
        this.field16063.field16080 = DELUXE_CLIENT.interactionManager;
        this.field16063.field16076 = DELUXE_CLIENT.getSession();
        this.field16063.field16081 = false;
        this.field16063.field16083.clear();
        BotManager.NestedType589 value1_12 = this.field16063;
        ((ClientConnectionAccessor) value1_12.field16077).getChannel().eventLoop().submit(() -> ((ClientConnectionAccessor) value1_12.field16077).getChannel().pipeline().addBefore(TEXT_PACKET_HANDLER, TEXT_DELUXE_BOT_TAP_3, new ChannelInboundHandlerAdapter() {

            public void channelRead(ChannelHandlerContext value1x, Object value2) {
                synchronized (value1_12) {
                    if (!value1_12.field16081 && value2 instanceof Packet packet4) {
                        if (packet4 instanceof KeepAliveS2CPacket packet8) {
                            value1_12.field16077.send(new KeepAliveC2SPacket(packet8.getId()), null);
                        } else if (packet4 instanceof CommonPingS2CPacket packet5_2) {
                            value1_12.field16077.send(new CommonPongC2SPacket(packet5_2.getParameter()), null);
                        } else {
                            value1_12.field16083.add(packet4);
                        }
                    } else {
                        value1x.fireChannelRead(value2);
                    }
                }
            }
        })).syncUninterruptibly();
        DELUXE_CLIENT.getPacketApplyBatcher().apply();
        this.field16063 = null;
    }

    public void operation4741(BotManager.NestedType589 value1_8, int intValue2_2, int intValue3_2) {
        if (this.operation4744(value1_8) != null) {
            this.operation4736(value1_8, intValue2_2, 0, SlotActionType.PICKUP);
            this.operation4736(value1_8, intValue3_2, 0, SlotActionType.PICKUP);
            if (!this.operation4744(value1_8).playerScreenHandler.getCursorStack().isEmpty()) {
                this.operation4736(value1_8, intValue2_2, 0, SlotActionType.PICKUP);
            }
        }
    }

    private BotManager() {
        this.addSetting(new ButtonSetting(field16066, field16067).operation1478(field16068).withField3624(() -> {
            RecoveredType314.getInstance().operation4998();
            DELUXE_CLIENT.setScreen(RecoveredType317.instance());
        }).operation3277(() -> this.isEnabled()));
    }

    private void operation4743(BotManager.NestedType589 value1_9, Packet<?> packet2) {
        if (!(packet2 instanceof BundleS2CPacket packet3)) {
            if (!(packet2 instanceof GameMessageS2CPacket) && !(packet2 instanceof ChatMessageS2CPacket) && !(packet2 instanceof ProfilelessChatMessageS2CPacket) && !(packet2 instanceof RemoveMessageS2CPacket) && !(packet2 instanceof TitleS2CPacket) && !(packet2 instanceof SubtitleS2CPacket) && !(packet2 instanceof OverlayMessageS2CPacket) && !(packet2 instanceof TitleFadeS2CPacket) && !(packet2 instanceof ClearTitleS2CPacket) && !(packet2 instanceof BossBarS2CPacket) && !(packet2 instanceof PlayerListHeaderS2CPacket) && !(packet2 instanceof PlaySoundS2CPacket) && !(packet2 instanceof PlaySoundFromEntityS2CPacket) && !(packet2 instanceof StopSoundS2CPacket) && !(packet2 instanceof ParticleS2CPacket) && !(packet2 instanceof ExplosionS2CPacket) && !(packet2 instanceof WorldEventS2CPacket) && !(packet2 instanceof BlockBreakingProgressS2CPacket) && !(packet2 instanceof EntityStatusS2CPacket) && !(packet2 instanceof DamageTiltS2CPacket) && !(packet2 instanceof EntityDamageS2CPacket) && !(packet2 instanceof EntityAnimationS2CPacket) && !(packet2 instanceof ItemPickupAnimationS2CPacket) && !(packet2 instanceof OpenWrittenBookS2CPacket) && !(packet2 instanceof SignEditorOpenS2CPacket) && !(packet2 instanceof OpenMountScreenS2CPacket) && !(packet2 instanceof SetCameraEntityS2CPacket) && !(packet2 instanceof AdvancementUpdateS2CPacket) && !(packet2 instanceof SelectAdvancementTabS2CPacket) && !(packet2 instanceof RecipeBookAddS2CPacket) && !(packet2 instanceof RecipeBookRemoveS2CPacket) && !(packet2 instanceof RecipeBookSettingsS2CPacket) && !(packet2 instanceof CraftFailedResponseS2CPacket) && !(packet2 instanceof CommandSuggestionsS2CPacket) && !(packet2 instanceof ChatSuggestionsS2CPacket) && !(packet2 instanceof MapUpdateS2CPacket) && !(packet2 instanceof CustomPayloadS2CPacket) && !(packet2 instanceof ShowDialogS2CPacket) && !(packet2 instanceof ClearDialogS2CPacket) && !(packet2 instanceof ServerTransferS2CPacket) && !(packet2 instanceof ResourcePackRemoveS2CPacket)) {
                if (packet2 instanceof OpenScreenS2CPacket packet9) {
                    value1_9.field16077.send(new CloseHandledScreenC2SPacket(packet9.getSyncId()), null);
                } else if (packet2 instanceof DeathMessageS2CPacket) {
                    value1_9.field16077.send(new ClientStatusC2SPacket(Mode.PERFORM_RESPAWN), null);
                } else if (packet2 instanceof ResourcePackSendS2CPacket packet8_2) {
                    value1_9.field16077.send(new ResourcePackStatusC2SPacket(packet8_2.id(), Status.ACCEPTED), null);
                    value1_9.field16077.send(new ResourcePackStatusC2SPacket(packet8_2.id(), Status.SUCCESSFULLY_LOADED), null);
                } else {
                    if (packet2 instanceof DisconnectS2CPacket packet7) {
                        value1_9.field16082 = packet7.reason();
                    }
                    try {
                        if (value1_9.field16077.getPacketListener() != null && value1_9.field16077.getPacketListener().accepts(packet2)) {
                            ((net.minecraft.network.packet.Packet) packet2).apply(value1_9.field16077.getPacketListener());
                        }
                    } catch (Exception exception6) {
                    }
                }
            }
        } else {
            for (Packet packet5 : packet3.getPackets()) {
                this.operation4743(value1_9, packet5);
            }
        }
    }

    public PlayerEntity operation4744(BotManager.NestedType589 value1_10) {
        return value1_10 == this.field16063 ? DELUXE_CLIENT.player : value1_10.field16078;
    }

    private void operation4746(BotManager.NestedType589 value1_11) {
        this.operation4721(value1_11);
        field16061 = true;
        try {
            while (!value1_11.field16083.isEmpty()) {
                this.operation4743(value1_11, value1_11.field16083.poll());
            }
        } finally {
            field16061 = false;
            this.operation4721(value1_11);
        }
    }

    public static final class NestedType589 {

        public String field16073;

        public String field16074;

        public boolean field16075;

        public Session field16076;

        public ClientConnection field16077;

        public ClientPlayerEntity field16078;

        public ClientWorld field16079;

        public ClientPlayerInteractionManager field16080;

        public boolean field16081;

        public Text field16082;

        public ConcurrentLinkedQueue<Packet<?>> field16083 = new ConcurrentLinkedQueue<>();

        public ArrayDeque<Integer> field16084 = new ArrayDeque<>();

        NestedType589(String text1_2, String text2_2, boolean flag3, Session value4_2) {
            this.field16073 = text1_2;
            this.field16074 = text2_2;
            this.field16075 = flag3;
            this.field16076 = value4_2;
        }
    }
}
