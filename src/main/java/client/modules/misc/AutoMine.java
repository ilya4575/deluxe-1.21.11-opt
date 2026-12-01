package client.modules.misc;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType277;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.ChatUtils;
import client.utils.RecoveredType230;
import client.utils.RecoveredType323;
import client.utils.RecoveredType330;
import client.utils.RecoveredType98;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.chunk.ChunkSection;
import org.joml.Matrix4f;

@ModuleInfo(name = "AutoMine", description = "Перебирает анархии, находит автошахту с таймером меньше минуты, релогается на точке и копает алмазы.", category = Category.MISC)
public final class AutoMine extends Module {

    private static AutoMine field918;

    private static final Pattern field919 = Pattern.compile(AutoMine.field1120);

    private static final Pattern field920 = Pattern.compile(AutoMine.field1121);

    private static final Pattern field921 = Pattern.compile(AutoMine.field1122);

    private static final Pattern field922 = Pattern.compile(AutoMine.field1123);

    private static final Predicate<BlockState> field923 = value0 -> value0.isOf(Blocks.DIAMOND_ORE) || value0.isOf(Blocks.DEEPSLATE_DIAMOND_ORE);

    private static final long field924 = 250L;

    private static final String[] field925 = new String[] { AutoMine.TEXT_AN101, AutoMine.TEXT_AN102, AutoMine.TEXT_AN103, AutoMine.TEXT_AN104, AutoMine.TEXT_AN105, AutoMine.TEXT_AN106, AutoMine.TEXT_AN107, AutoMine.TEXT_AN108, AutoMine.TEXT_AN201, AutoMine.TEXT_AN202, AutoMine.TEXT_AN203, AutoMine.TEXT_AN204, AutoMine.TEXT_AN205, AutoMine.TEXT_AN206, AutoMine.TEXT_AN207, AutoMine.TEXT_AN208, AutoMine.TEXT_AN209, AutoMine.TEXT_AN210, AutoMine.TEXT_AN301, AutoMine.TEXT_AN302, AutoMine.TEXT_AN303, AutoMine.TEXT_AN304, AutoMine.TEXT_AN305, AutoMine.TEXT_AN501, AutoMine.TEXT_AN502, AutoMine.TEXT_AN503, AutoMine.TEXT_AN601, AutoMine.TEXT_AN602, AutoMine.TEXT_AN603 };

    private static final ArrayList<String> field926 = new ArrayList<>();

    private static final int[][] field927;

    private static final BlockPos field928;

    private static final BlockPos field929;

    private static final BlockPos field930;

    private static final BlockPos field931;

    private static final String[] field932;

    public RecoveredType311 field933;

    public RecoveredType213 field934;

    public RecoveredType2 field935;

    private AutoMine.NestedType455 field936;

    private final RecoveredType98 field937 = new RecoveredType98();

    private final RecoveredType98 field938 = new RecoveredType98();

    private final RecoveredType98 field939 = new RecoveredType98();

    private final RecoveredType98 field940 = new RecoveredType98();

    private ServerInfo field941;

    private boolean field942;

    private boolean field943;

    private String field944;

    private boolean field945;

    private boolean field946;

    private int[] field947;

    private BlockPos field948;

    private boolean field949;

    private int field950;

    private long field951;

    private final ArrayList<BlockPos> field952 = new ArrayList<>();

    private final HashMap<BlockPos, Boolean> field953 = new HashMap<>();

    private BlockPos field954;

    private long field955;

    private long field956;

    private long field957;

    private long field958;

    private final ArrayDeque<BlockPos> field959 = new ArrayDeque<>();

    private Runnable field960;

    private long field961;

    private ItemStack field962 = ItemStack.EMPTY;

    private boolean field963;

    private boolean field964;

    private final EventListener<ClientTickEvent> field965 = value1 -> {
        if (value1.operation1701()) {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
                if (DELUXE_CLIENT.getCurrentServerEntry() != null) {
                    this.field941 = DELUXE_CLIENT.getCurrentServerEntry();
                }
                this.field940.operation3616();
                if (this.field933.operation5067(TEXT_FUNTIME_3)) {
                    DELUXE_CLIENT.options.attackKey.setPressed(false);
                }
                if (!this.field946) {
                    for (String text5 : field932) {
                        ChatUtils.operation2017(text5);
                    }
                    this.field946 = true;
                }
                if (this.field948 == null) {
                    this.operation794();
                    this.field952.clear();
                }
                this.field948 = null;
                if (!this.field933.operation5067(TEXT_FUNTIME_4) || !this.operation807()) {
                    if (this.field960 != null) {
                        if (System.currentTimeMillis() >= this.field961) {
                            Runnable value14 = this.field960;
                            this.field960 = null;
                            value14.run();
                        }
                    } else if (this.field936 != AutoMine.NestedType455.SCAN_TITLE && this.field936 != AutoMine.NestedType455.STAND_READY && this.field936 != AutoMine.NestedType455.DIG_MINE || !DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.PICKAXES) || !DELUXE_CLIENT.player.getMainHandStack().isDamageable() || DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() - DELUXE_CLIENT.player.getMainHandStack().getDamage() > 1 && !((DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() - DELUXE_CLIENT.player.getMainHandStack().getDamage()) * field1056 / DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() < field1057)) {
                        switch(this.field936) {
                            case SCAN_TITLE:
                                ScoreboardObjective value13 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
                                if (value13 != null) {
                                    String[] text20 = value13.getDisplayName().getString().split(field1061);
                                    if (text20.length > 1 && !text20[1].replaceAll(field1062, "").isEmpty()) {
                                        this.field944 = "an" + text20[1].replaceAll(field1063, "");
                                    }
                                }
                                Matcher value21 = field919.matcher(this.operation787(field1064, field919, field1065).orElse(""));
                                if (!value21.matches()) {
                                    if (this.field951 != 0L) {
                                        if (!this.field938.operation3610(this.field951)) {
                                            this.operation820();
                                            return;
                                        }
                                        this.field951 = 0L;
                                    }
                                    this.field938.operation3616();
                                    if (!this.field937.operation3610(field1066)) {
                                        return;
                                    }
                                    if (this.field945) {
                                        this.operation785();
                                        return;
                                    }
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_WARP_MINE);
                                    this.field945 = true;
                                    this.field936 = AutoMine.NestedType455.WARP_TELEPORT;
                                    this.field937.operation3616();
                                    return;
                                }
                                int intValue25 = Integer.parseInt(value21.group(1)) * 60 + Integer.parseInt(value21.group(2));
                                if (this.field944 == null) {
                                    this.operation785();
                                    return;
                                }
                                if (this.field951 == 0L || !this.field938.operation3610(this.field951)) {
                                    if (this.operation820()) {
                                        if (this.field951 == 0L) {
                                            this.field951 = field1067;
                                            this.field938.operation3616();
                                        }
                                        return;
                                    }
                                    if (this.field951 == 0L && !this.field938.operation3610(field1068)) {
                                        return;
                                    }
                                }
                                if (intValue25 >= 60) {
                                    this.operation785();
                                    return;
                                }
                                this.field947 = field927[ThreadLocalRandom.current().nextInt(field927.length)];
                                DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                                RecoveredType330.getInstance().operation3026();
                                this.field949 = false;
                                ChatUtils.operation2017("#go " + this.field947[0] + " " + this.field947[1] + " " + this.field947[2]);
                                this.field936 = AutoMine.NestedType455.BARITONE_RIDE;
                                break;
                            case WARP_TELEPORT:
                                for (ClientBossBar value19 : ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().values()) {
                                    Matcher value24 = field920.matcher(value19.getName().getString().replaceAll(field1069, "").trim());
                                    if (value24.matches()) {
                                        this.operation799((long) (Double.parseDouble(value24.group(1).replace(',', '.')) * field1070) + field1071, () -> {
                                            this.field936 = AutoMine.NestedType455.SCAN_TITLE;
                                            this.field937.operation3616();
                                            this.field938.operation3616();
                                            this.field951 = 0L;
                                        });
                                        return;
                                    }
                                }
                                if (this.field937.operation3610(field1072)) {
                                    this.field936 = AutoMine.NestedType455.SCAN_TITLE;
                                    this.field937.operation3616();
                                    this.field938.operation3616();
                                    this.field951 = 0L;
                                }
                                break;
                            case BARITONE_RIDE:
                                if (DELUXE_CLIENT.interactionManager.isBreakingBlock()) {
                                    DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                                }
                                if (DELUXE_CLIENT.player.squaredDistanceTo(this.field947[0] + field1073, this.field947[1], this.field947[2] + field1074) > field1075) {
                                    return;
                                }
                                ChatUtils.operation2017(field1076);
                                this.field936 = AutoMine.NestedType455.STAND_READY;
                                break;
                            case STAND_READY:
                                Matcher value11 = field919.matcher(this.operation787(field1077, field919, field1078).orElse(""));
                                if (!value11.matches()) {
                                    return;
                                }
                                if (Integer.parseInt(value11.group(1)) * 60 + Integer.parseInt(value11.group(2)) <= (this.field933.operation5067(TEXT_FUNTIME_5) ? 3 : 2)) {
                                    DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                                    this.operation799(this.field933.operation5067(TEXT_FUNTIME_6) ? field1079 : field1080, () -> {
                                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field944);
                                        this.operation799(field1119, () -> {
                                            this.field936 = AutoMine.NestedType455.DIG_MINE;
                                            this.field937.operation3616();
                                            this.field938.operation3616();
                                        });
                                    });
                                    return;
                                }
                                if (Integer.parseInt(value11.group(1)) * 60 + Integer.parseInt(value11.group(2)) >= 20) {
                                    this.operation820();
                                    return;
                                }
                                if (DELUXE_CLIENT.player.squaredDistanceTo(this.field947[0] + field1081, this.field947[1], this.field947[2] + field1082) > field1083) {
                                    DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                                    RecoveredType330.getInstance().operation3026();
                                    this.field949 = false;
                                    ChatUtils.operation2017("#go " + this.field947[0] + " " + this.field947[1] + " " + this.field947[2]);
                                    this.field936 = AutoMine.NestedType455.BARITONE_RIDE;
                                }
                                break;
                            case DIG_MINE:
                                if (this.field938.operation3610(field1084)) {
                                    DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                                    this.operation785();
                                    return;
                                }
                                if (this.operation820()) {
                                    this.field937.operation3616();
                                    return;
                                }
                                if (this.field937.operation3610(field1085)) {
                                    this.operation785();
                                }
                                break;
                            case HOME_TELEPORT:
                                for (ClientBossBar value18 : ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().values()) {
                                    Matcher value23 = field920.matcher(value18.getName().getString().replaceAll(field1086, "").trim());
                                    if (value23.matches()) {
                                        this.operation799((long) (Double.parseDouble(value23.group(1).replace(',', '.')) * field1087) + field1088, () -> {
                                            this.field936 = AutoMine.NestedType455.DUMP_DIAMONDS;
                                            this.field937.operation3616();
                                        });
                                        return;
                                    }
                                }
                                if (this.field937.operation3610(field1089)) {
                                    this.field936 = AutoMine.NestedType455.DUMP_DIAMONDS;
                                    this.field937.operation3616();
                                }
                                break;
                            case DUMP_DIAMONDS:
                                if (!this.field937.operation3610(field1090)) {
                                    return;
                                }
                                int intValue9 = -1;
                                int intValue17 = 0;
                                for (; intValue17 <= 35; intValue17++) {
                                    if (DELUXE_CLIENT.player.getInventory().getStack(intValue17).isOf(Items.DIAMOND) && (intValue9 == -1 || DELUXE_CLIENT.player.getInventory().getStack(intValue17).getCount() > DELUXE_CLIENT.player.getInventory().getStack(intValue9).getCount())) {
                                        intValue9 = intValue17;
                                    }
                                }
                                if (intValue9 == -1 || RecoveredType118.operation1686(value0_2 -> value0_2.isOf(Items.DIAMOND), 0, intValue9 - 1) == -1 && RecoveredType118.operation1686(value0_3 -> value0_3.isOf(Items.DIAMOND), intValue9 + 1, 35) == -1) {
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(field1091);
                                    this.field936 = AutoMine.NestedType455.AH_BUY;
                                    this.field937.operation3616();
                                    return;
                                }
                                RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1686(value0_4 -> value0_4.isOf(Items.DIAMOND), 0, intValue9 - 1) != -1 ? RecoveredType118.operation1686(value0_5 -> value0_5.isOf(Items.DIAMOND), 0, intValue9 - 1) : RecoveredType118.operation1686(value0_6 -> value0_6.isOf(Items.DIAMOND), intValue9 + 1, 35)), 1, SlotActionType.THROW, false);
                                this.field937.operation3616();
                                break;
                            case AH_BUY:
                                if (DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.PICKAXES) && DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() - DELUXE_CLIENT.player.getMainHandStack().getDamage() >= DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() * field1092 && !DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE) && RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) == -1) {
                                    if (DELUXE_CLIENT.currentScreen != null) {
                                        DELUXE_CLIENT.player.closeHandledScreen();
                                    }
                                    this.field942 = false;
                                    this.field936 = AutoMine.NestedType455.SPREAD_DIAMONDS;
                                    this.field937.operation3616();
                                    return;
                                }
                                if (!this.field943 && RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) == -1) {
                                    if (!(DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value8)) {
                                        if (this.field937.operation3610(field1093)) {
                                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(field1094);
                                            this.field937.operation3616();
                                        }
                                        return;
                                    }
                                    if (!value8.getTitle().getString().contains(field1095) && !value8.getTitle().getString().contains(field1096)) {
                                        if (!AuctionHelper.getInstance().operation3475(value8.getTitle().getString())) {
                                            return;
                                        }
                                        if (this.field942) {
                                            if (!this.field939.operation3610(field1098)) {
                                                return;
                                            }
                                            this.field942 = false;
                                        }
                                        int intValue16 = -1;
                                        long longValue22 = field1099;
                                        for (int index6 = 0; index6 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index6++) {
                                            if (DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).hasStack() && DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack().isOf(Items.EXPERIENCE_BOTTLE)) {
                                                String text7 = DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack().getName().getString().replaceAll(field1100, "");
                                                if (!AuctionHelper.getInstance().operation3489(text7).contains(field1101) && !AuctionHelper.getInstance().operation3489(text7).matches(field1102) && !((LoreComponent) DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack().getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines().stream().anyMatch(value0_7 -> AuctionHelper.getInstance().operation3489(value0_7.getString().replaceAll(field1115, "")).matches(field1116)) && this.operation792(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack()) && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack()) >= 0 && !(AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack()) > this.field935.getValueRestored2128()) && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack()) < longValue22) {
                                                    intValue16 = index6;
                                                    longValue22 = AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index6).getStack());
                                                }
                                            }
                                        }
                                        if (intValue16 != -1) {
                                            RecoveredType118.operation1675(intValue16, 0, SlotActionType.PICKUP, false);
                                            this.field942 = true;
                                            this.field939.operation3616();
                                            this.field937.operation3616();
                                            return;
                                        }
                                        if (this.field937.operation3610(field1103)) {
                                            RecoveredType118.operation1675(DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 5, 0, SlotActionType.PICKUP, false);
                                            this.field937.operation3616();
                                        }
                                        break;
                                    }
                                    if (DELUXE_CLIENT.player.currentScreenHandler.slots.stream().anyMatch(value0_8 -> value0_8.hasStack() && AuctionHelper.getInstance().operation3489(value0_8.getStack().getName().getString().replaceAll(field1117, "")).contains(field1118))) {
                                        DELUXE_CLIENT.player.closeHandledScreen();
                                        DELUXE_CLIENT.player.networkHandler.sendChatCommand(field1097);
                                        this.field942 = false;
                                        this.field937.operation3616();
                                        return;
                                    }
                                    RecoveredType118.operation1675(0, 0, SlotActionType.QUICK_MOVE, false);
                                    this.field937.operation3616();
                                    return;
                                }
                                if (DELUXE_CLIENT.currentScreen != null) {
                                    DELUXE_CLIENT.player.closeHandledScreen();
                                }
                                this.field943 = false;
                                this.field942 = false;
                                this.field936 = AutoMine.NestedType455.XP_THROW;
                                this.field937.operation3616();
                                return;
                            case XP_THROW:
                                DELUXE_CLIENT.player.closeHandledScreen();
                                this.operation798();
                                if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                                    RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
                                    return;
                                }
                                if (DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.PICKAXES) && DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() - DELUXE_CLIENT.player.getMainHandStack().getDamage() >= DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() * field1104 && !DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE) && RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) == -1) {
                                    if (!this.field962.isEmpty() && DELUXE_CLIENT.player.getOffHandStack().isEmpty() && RecoveredType118.operation1690(value1x -> ItemStack.areItemsAndComponentsEqual(value1x, this.field962)) != -1) {
                                        RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1690(value1x_2 -> ItemStack.areItemsAndComponentsEqual(value1x_2, this.field962))), 0, SlotActionType.PICKUP, false);
                                        RecoveredType118.operation1675(RecoveredType118.operation1692(40), 0, SlotActionType.PICKUP, false);
                                        this.field962 = ItemStack.EMPTY;
                                        return;
                                    }
                                    this.field962 = ItemStack.EMPTY;
                                    this.field936 = AutoMine.NestedType455.SPREAD_DIAMONDS;
                                    this.field937.operation3616();
                                    return;
                                }
                                if (DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
                                    RecoveredType330.getInstance().operation3014(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), field1105), new RecoveredType171(0.0F, Math.abs(field1106 - DELUXE_CLIENT.player.getPitch()) * field1107, field1108, field1109), RecoveredType330.NestedType623.Empty);
                                    if (DELUXE_CLIENT.player.getPitch() < field1110) {
                                        return;
                                    }
                                    RecoveredType118.operation1673(Hand.OFF_HAND);
                                    return;
                                }
                                if (RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) != -1) {
                                    RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE)), 0, SlotActionType.PICKUP, false);
                                    RecoveredType118.operation1675(RecoveredType118.operation1692(40), 0, SlotActionType.PICKUP, false);
                                    if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                                        RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
                                    }
                                    return;
                                }
                                if (!this.field937.operation3610(field1111)) {
                                    return;
                                }
                                if (DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() - DELUXE_CLIENT.player.getMainHandStack().getDamage() < DELUXE_CLIENT.player.getMainHandStack().getMaxDamage() * field1112) {
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(field1113);
                                    this.field936 = AutoMine.NestedType455.AH_BUY;
                                    this.field937.operation3616();
                                    return;
                                }
                                this.field936 = AutoMine.NestedType455.SPREAD_DIAMONDS;
                                this.field937.operation3616();
                                break;
                            case SPREAD_DIAMONDS:
                                if (!this.field937.operation3610(field1114)) {
                                    return;
                                }
                                if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                                    if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isOf(Items.DIAMOND)) {
                                        RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
                                        this.field937.operation3616();
                                        return;
                                    }
                                    if (RecoveredType118.operation1695(0, 35) != -1) {
                                        RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 1, SlotActionType.PICKUP, false);
                                    } else {
                                        RecoveredType118.operation1675(-999, 0, SlotActionType.PICKUP, false);
                                    }
                                    this.field937.operation3616();
                                    return;
                                }
                                if (RecoveredType118.operation1690(value0_9 -> value0_9.isOf(Items.DIAMOND) && value0_9.getCount() > 1) != -1 && RecoveredType118.operation1695(0, 35) != -1) {
                                    RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1690(value0_10 -> value0_10.isOf(Items.DIAMOND) && value0_10.getCount() > 1)), 0, SlotActionType.PICKUP, false);
                                    this.field937.operation3616();
                                    return;
                                }
                                if (RecoveredType118.operation1690(value0_11 -> value0_11.isOf(Items.DIAMOND) && value0_11.getCount() > 1) != -1) {
                                    RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1690(value0_12 -> value0_12.isOf(Items.DIAMOND) && value0_12.getCount() > 1)), 1, SlotActionType.THROW, false);
                                    return;
                                }
                                this.operation785();
                        }
                    } else {
                        DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                        if (!DELUXE_CLIENT.player.getOffHandStack().isEmpty() && !DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE) && RecoveredType118.operation1695(0, 35) != -1) {
                            this.field962 = DELUXE_CLIENT.player.getOffHandStack().copy();
                            RecoveredType118.operation1675(RecoveredType118.operation1692(40), 0, SlotActionType.PICKUP, false);
                            RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
                        }
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("an" + this.field934.getValue().replaceAll(field1058, ""));
                        this.field944 = "an" + this.field934.getValue().replaceAll(field1059, "");
                        this.operation799(field1060, () -> {
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HOME);
                            this.field936 = AutoMine.NestedType455.HOME_TELEPORT;
                            this.field937.operation3616();
                        });
                    }
                }
            } else {
                this.operation802();
            }
        }
    };

    private final EventListener<RecoveredType145> field966 = value1_2 -> {
        if (value1_2.operation1880() && value1_2.getField4685() instanceof GameMessageS2CPacket packet2 && field921.matcher(AuctionHelper.getInstance().operation3489(packet2.content().getString().replaceAll(field1055, ""))).matches()) {
            this.field943 = true;
        }
    };

    private final EventListener<RecoveredType145> field967 = value0_13 -> {
        if (value0_13.operation1880() && value0_13.getField4685() instanceof GameMessageS2CPacket packet1) {
            if (Formatting.strip(packet1.content().getString()).toLowerCase().contains(TEXT_DELNMT)) {
                value0_13.setField11298(true);
            }
        }
    };

    private final EventListener<RecoveredType162> field968 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && this.field948 != null && this.field936 != AutoMine.NestedType455.BARITONE_RIDE) {
            value1_3.setField4977(1.0F);
            RecoveredType330.operation3025(value1_3, DELUXE_CLIENT.player.getYaw(), (float) (Math.atan2(this.field948.getZ() + field1050 - DELUXE_CLIENT.player.getZ(), this.field948.getX() + field1051 - DELUXE_CLIENT.player.getX()) * field1052 / field1053) - field1054);
            if (!DELUXE_CLIENT.player.horizontalCollision) {
                this.field957 = 0L;
            } else {
                if (this.field957 == 0L) {
                    this.field957 = System.currentTimeMillis();
                }
            }
        }
    };

    private final EventListener<RecoveredType277> field969 = value1_4 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !this.field952.isEmpty()) {
            for (BlockPos value3_2 : this.field952) {
                value1_4.getField16375().push();
                value1_4.getField16375().translate(value3_2.getX() - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value3_2.getY() - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, value3_2.getZ() - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                Matrix4f value4 = value1_4.getField16375().peek().getPositionMatrix();
                VertexConsumer value5 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                float[] floatValue6 = new float[] { 0.0F, 1.0F };
                float[] floatValue7 = new float[] { 0.0F, 1.0F };
                float[] floatValue8 = new float[] { 0.0F, 1.0F };
                int[][] index9 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                for (int[] index13 : index9) {
                    for (int index17 : index13) {
                        value5.vertex(value4, floatValue6[index17 >> 2], floatValue7[index17 >> 1 & 1], floatValue8[index17 & 1]).color(RecoveredType323.operation2922(value3_2.equals(this.field948) ? field1044 : field1045, field1046));
                    }
                }
                VertexRendering.drawOutline(value1_4.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)), 0.0, 0.0, 0.0, RecoveredType323.operation2922(value3_2.equals(this.field948) ? field1047 : field1048, field1049), 1.0F);
                DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                value1_4.getField16375().pop();
            }
        }
    };

    private static final String field970 = "Сервер";

    private static final String field971 = "Какой список анархий перебирать.";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String TEXT_SPOOKYTIME_2 = "SpookyTime";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String field972 = "Анархия дома";

    private static final String field973 = "Номер анархии, куда лететь чинить кирку: там должен стоять /home рядом с аукционом.";

    private static final String field974 = "101";

    private static final String field975 = "Цена стака опыта";

    private static final String field976 = "Дороже этого стак опыта на аукционе не покупать.";

    private static final double field977 = 200000.0;

    private static final double field978 = 10000.0;

    private static final double field979 = 1000000.0;

    private static final double field980 = 10000.0;

    private static final String field981 = "#stop";

    private static final long field982 = 5000L;

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final long field983 = 1500L;

    private static final long field984 = 200L;

    private static final double field985 = 6.0;

    private static final double field986 = 0.5;

    private static final double field987 = 0.5;

    private static final double field988 = 0.5;

    private static final double field989 = 1225.0;

    private static final double field990 = Double.MAX_VALUE;

    private static final double field991 = 0.5;

    private static final double field992 = 0.5;

    private static final double field993 = 0.5;

    private static final double field994 = 4096.0;

    private static final double field995 = 0.5;

    private static final double field996 = 0.5;

    private static final double field997 = 3.0;

    private static final double field998 = 0.5;

    private static final double field999 = 0.5;

    private static final double field1000 = 0.3;

    private static final double field1001 = 4096.0;

    private static final long field1002 = 1000L;

    private static final long field1003 = 34L;

    private static final double field1004 = 0.5;

    private static final double field1005 = 0.5;

    private static final double field1006 = 0.3;

    private static final double field1007 = 0.5;

    private static final double field1008 = 0.5;

    private static final double field1009 = 0.5;

    private static final double field1010 = 0.5;

    private static final double field1011 = 0.5;

    private static final double field1012 = 0.5;

    private static final double field1013 = 0.5;

    private static final double field1014 = 0.5;

    private static final double field1015 = 0.5;

    private static final double field1016 = 0.5;

    private static final double field1017 = 0.0925;

    private static final double field1018 = 0.5;

    private static final double field1019 = 0.5;

    private static final double field1020 = 90.0;

    private static final double field1021 = 0.5;

    private static final double field1022 = 0.5;

    private static final double field1023 = 0.5;

    private static final double field1024 = 0.5;

    private static final double field1025 = 0.5;

    private static final float field1026 = 3.0F;

    private static final float field1027 = 0.3F;

    private static final float field1028 = 0.3F;

    private static final float field1029 = 30.0F;

    private static final float field1030 = 30.0F;

    private static final long field1031 = 250L;

    private static final double field1032 = 0.5;

    private static final double field1033 = 0.5;

    private static final double field1034 = 0.01;

    private static final double field1035 = 0.35;

    private static final double field1036 = 48.0;

    private static final double field1037 = 0.25;

    private static final String field1038 = "(?i)§[0-9a-fk-or]";

    private static final String field1039 = "[Baritone]";

    private static final String field1040 = "(?i)§[0-9a-fk-or]";

    private static final String TEXT_BARITONE = "Baritone";

    private static final String field1041 = ".*(опыт|содержит|ур|шт).*";

    private static final String field1042 = "-";

    private static final String field1043 = " ";

    private static final int field1044 = -16711826;

    private static final int field1045 = -16718337;

    private static final float field1046 = 0.27450982F;

    private static final int field1047 = -16711826;

    private static final int field1048 = -16718337;

    private static final float field1049 = 0.8F;

    private static final double field1050 = 0.5;

    private static final double field1051 = 0.5;

    private static final double field1052 = 180.0;

    private static final double field1053 = Math.PI;

    private static final float field1054 = 90.0F;

    private static final String TEXT_DELNMT = "delnmt";

    private static final String field1055 = "(?i)§[0-9a-fk-or]";

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final double field1056 = 100.0;

    private static final double field1057 = 6.0;

    private static final String field1058 = "\\D";

    private static final String field1059 = "\\D";

    private static final long field1060 = 1500L;

    private static final String field1061 = "-";

    private static final String field1062 = "\\D";

    private static final String field1063 = "\\D";

    private static final String field1064 = "Автошахт";

    private static final double field1065 = 150.0;

    private static final long field1066 = 3000L;

    private static final String TEXT_WARP_MINE = "warp mine";

    private static final long field1067 = 17000L;

    private static final long field1068 = 600L;

    private static final String field1069 = "(?i)§[0-9a-fk-or]";

    private static final double field1070 = 1000.0;

    private static final long field1071 = 200L;

    private static final long field1072 = 3000L;

    private static final double field1073 = 0.5;

    private static final double field1074 = 0.5;

    private static final double field1075 = 2.25;

    private static final String field1076 = "#stop";

    private static final String field1077 = "Автошахт";

    private static final double field1078 = 150.0;

    private static final String TEXT_FUNTIME_5 = "FunTime";

    private static final String TEXT_HUB = "hub";

    private static final String TEXT_FUNTIME_6 = "FunTime";

    private static final long field1079 = 2500L;

    private static final long field1080 = 600L;

    private static final double field1081 = 0.5;

    private static final double field1082 = 0.5;

    private static final double field1083 = 2.25;

    private static final long field1084 = 17000L;

    private static final long field1085 = 5000L;

    private static final String field1086 = "(?i)§[0-9a-fk-or]";

    private static final double field1087 = 1000.0;

    private static final long field1088 = 500L;

    private static final long field1089 = 3000L;

    private static final long field1090 = 150L;

    private static final String field1091 = "ah search опыт";

    private static final float field1092 = 0.9F;

    private static final long field1093 = 3000L;

    private static final String field1094 = "ah search опыт";

    private static final String field1095 = "Подозрительная цена";

    private static final String field1096 = "Подтверждение покупки";

    private static final String field1097 = "ah search опыт";

    private static final long field1098 = 3000L;

    private static final long field1099 = Long.MAX_VALUE;

    private static final String field1100 = "(?i)§[0-9a-fk-or]";

    private static final String field1101 = "не актуален";

    private static final String field1102 = ".*\\[\\s*\\d+\\s*ур.*";

    private static final long field1103 = 400L;

    private static final float field1104 = 0.9F;

    private static final float field1105 = 90.0F;

    private static final float field1106 = 90.0F;

    private static final float field1107 = 0.3F;

    private static final float field1108 = 30.0F;

    private static final float field1109 = 30.0F;

    private static final float field1110 = 75.0F;

    private static final long field1111 = 1500L;

    private static final float field1112 = 0.93F;

    private static final String field1113 = "ah search опыт";

    private static final long field1114 = 150L;

    private static final String field1115 = "(?i)§[0-9a-fk-or]";

    private static final String field1116 = ".*содержит.*опыт.*";

    private static final String field1117 = "(?i)§[0-9a-fk-or]";

    private static final String field1118 = "не актуален";

    private static final long field1119 = 1500L;

    private static final String TEXT_HOME = "home";

    private static final String field1120 = "^(\\d{1,2}):(\\d{2})$";

    private static final String field1121 = ".*Телепортация через[:\\s]*(\\d+(?:[.,]\\d+)?)\\s*сек.*";

    private static final String field1122 = ".*успешно купили.*";

    private static final String field1123 = "(?i)§[0-9a-fk-or]";

    private static final String TEXT_AN101 = "an101";

    private static final String TEXT_AN102 = "an102";

    private static final String TEXT_AN103 = "an103";

    private static final String TEXT_AN104 = "an104";

    private static final String TEXT_AN105 = "an105";

    private static final String TEXT_AN106 = "an106";

    private static final String TEXT_AN107 = "an107";

    private static final String TEXT_AN108 = "an108";

    private static final String TEXT_AN201 = "an201";

    private static final String TEXT_AN202 = "an202";

    private static final String TEXT_AN203 = "an203";

    private static final String TEXT_AN204 = "an204";

    private static final String TEXT_AN205 = "an205";

    private static final String TEXT_AN206 = "an206";

    private static final String TEXT_AN207 = "an207";

    private static final String TEXT_AN208 = "an208";

    private static final String TEXT_AN209 = "an209";

    private static final String TEXT_AN210 = "an210";

    private static final String TEXT_AN301 = "an301";

    private static final String TEXT_AN302 = "an302";

    private static final String TEXT_AN303 = "an303";

    private static final String TEXT_AN304 = "an304";

    private static final String TEXT_AN305 = "an305";

    private static final String TEXT_AN501 = "an501";

    private static final String TEXT_AN502 = "an502";

    private static final String TEXT_AN503 = "an503";

    private static final String TEXT_AN601 = "an601";

    private static final String TEXT_AN602 = "an602";

    private static final String TEXT_AN603 = "an603";

    private static final String field1124 = "#set renderPath false";

    private static final String field1125 = "#set renderGoal false";

    private static final String field1126 = "#set allowPlace true";

    private static final String field1127 = "#set allowSprint true";

    private static final String field1128 = "#set costHeuristic 1.0";

    private static final String field1129 = "#set allowParkour true";

    private static final String field1130 = "#set allowDiagonalDescend true";

    private static final String field1131 = "#set allowDownward true";

    private static final String field1132 = "#set allowBreak true";

    private static final String field1133 = "#set allowDiagonalAscend true";

    private static final String field1134 = "#set allowParkourAscend true";

    private static final String field1135 = "#set allowParkourPlace true";

    private static final String field1136 = "#set maxFallHeightNoWater 255";

    private static final String field1137 = "#set maxFallHeightBucket 255";

    private static final String field1138 = "#set allowWaterBucketFall false";

    private static final String field1139 = "#set assumeWalkOnLava true";

    private static final String field1140 = "#set assumeWalkOnWater true";

    private static final String field1141 = "#set sprintInWater true";

    private static final String field1142 = "#set blockBreakAdditionalPenalty 0.0";

    private static final String field1143 = "#set chunkCaching false";

    private static final String field1144 = "#set pruneRegionsFromRAM true";

    private static final String field1145 = "#set renderCachedChunks false";

    private static final String field1146 = "#set blocksToDisallowBreaking minecraft:andesite,minecraft:infested_stone_bricks,minecraft:stone_bricks,minecraft:infested_chiseled_stone_bricks,minecraft:chiseled_stone_bricks,minecraft:andesite_wall,minecraft:stone_brick_stairs,minecraft:gray_concrete_powder,minecraft:light_gray_concrete,minecraft:ladder,minecraft:gray_wool,minecraft:red_wool,minecraft:stone_stairs,minecraft:red_terracotta,minecraft:red_sand,minecraft:red_concrete,minecraft:andesite_stairs,minecraft:brick_slab,minecraft:stone_slab,minecraft:stone_brick_slab,minecraft:red_glazed_terracotta,minecraft:red_concrete_powder,minecraft:crimson_stairs,minecraft:snow_block,minecraft:snow,minecraft:coarse_dirt,minecraft:dirt,minecraft:brown_wool,minecraft:oak_leaves,minecraft:brown_concrete,minecraft:white_concrete,minecraft:brown_concrete_powder,minecraft:white_concrete_powder,minecraft:oak_slab,minecraft:stripped_spruce_wood,minecraft:spruce_stairs,minecraft:spruce_fence,minecraft:prismarine,minecraft:clay,minecraft:light_gray_concrete_powder,minecraft:light_blue_stained_glass,minecraft:dark_oak_slab,minecraft:stripped_spruce_log,minecraft:short_grass,minecraft:podzol,minecraft:grass_block,minecraft:ice,minecraft:packed_ice,minecraft:blue_ice,minecraft:blue_terracotta,minecraft:brown_terracotta,minecraft:blue_concrete_powder,minecraft:glass_pane,minecraft:glass,minecraft:orange_terracotta,minecraft:gray_terracotta,minecraft:stripped_oak_log,minecraft:stripped_dark_oak_log,minecraft:spruce_leaves,minecraft:mud_bricks,minecraft:mud_brick_stairs,minecraft:packed_mud,minecraft:cobblestone,minecraft:cobblestone_wall,minecraft:cobblestone_stairs,minecraft:cobblestone_slab,minecraft:stone_brick_wall,minecraft:polished_andesite,minecraft:andesite_slab,minecraft:gravel,minecraft:tuff,minecraft:orange_glazed_terracotta,minecraft:brown_glazed_terracotta,minecraft:note_block,minecraft:jukebox,minecraft:barrel,minecraft:stripped_dark_oak_wood,minecraft:stripped_oak_wood";

    private boolean operation770(BlockPos value1_5) {
        return DELUXE_CLIENT.world.getBlockState(value1_5).getCollisionShape(DELUXE_CLIENT.world, value1_5).isEmpty();
    }

    public boolean operation777(String text1) {
        return text1.replaceAll(field1038, "").strip().startsWith(field1039) || text1.replaceAll(field1040, "").strip().startsWith(TEXT_BARITONE);
    }

    private void operation781(BlockPos value1_6) {
        BlockPos value2_2 = DELUXE_CLIENT.player.getBlockPos();
        BlockPos value3_3 = null;
        boolean flag4 = field928.getX() == field929.getX();
        HashMap map5 = new HashMap();
        ArrayDeque value6 = new ArrayDeque();
        map5.put(value2_2, value2_2);
        value6.add(value2_2);
        while (!value6.isEmpty() && value3_3 == null) {
            BlockPos value7 = (BlockPos) value6.pollFirst();
            if (flag4 ? value7.getX() == field928.getX() && value7.getZ() > Math.min(field928.getZ(), field929.getZ()) && value7.getZ() < Math.max(field928.getZ(), field929.getZ()) : value7.getZ() == field928.getZ() && value7.getX() > Math.min(field928.getX(), field929.getX()) && value7.getX() < Math.max(field928.getX(), field929.getX())) {
                value3_3 = value7;
            }
            for (Direction value9 : Type.HORIZONTAL) {
                BlockPos value10 = value7.offset(value9);
                if (!map5.containsKey(value10) && Math.abs(value10.getX() - value2_2.getX()) <= 40 && Math.abs(value10.getZ() - value2_2.getZ()) <= 40 && this.operation770(value10) && this.operation770(value10.up()) && (!this.operation770(value10.down()) || !this.operation770(value10.down(2)))) {
                    map5.put(value10, value7);
                    value6.add(value10);
                }
            }
        }
        this.field959.clear();
        if (value3_3 != null) {
            for (BlockPos value11_2 = value3_3; !value11_2.equals(value2_2); value11_2 = (BlockPos) map5.get(value11_2)) {
                this.field959.addFirst(value11_2);
            }
            int intValue12 = (flag4 ? value1_6.getX() < value3_3.getX() : value1_6.getZ() < value3_3.getZ()) ? -1 : 1;
            this.field959.addLast(flag4 ? value3_3.add(intValue12, 0, 0) : value3_3.add(0, 0, intValue12));
            this.field959.addLast(flag4 ? value3_3.add(intValue12 * 2, 0, 0) : value3_3.add(0, 0, intValue12 * 2));
            DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
        }
    }

    private AutoMine() {
        this.field933 = this.addSetting(new RecoveredType311(field970, field971, TEXT_SPOOKYTIME, TEXT_SPOOKYTIME_2, TEXT_FUNTIME));
        this.field934 = this.addSetting(new RecoveredType213(field972, field973, field974, 4).operation4382());
        this.field935 = this.addSetting(new RecoveredType2(field975, field976, field977, field978, field979, field980));
    }

    private boolean operation784(BlockPos value1_7) {
        long timestamp2 = System.currentTimeMillis();
        if (!DELUXE_CLIENT.player.getBlockPos().equals(this.field954) || timestamp2 - this.field955 > field1031) {
            this.field953.clear();
            this.field954 = DELUXE_CLIENT.player.getBlockPos();
            this.field955 = timestamp2;
        }
        Boolean value4_2 = this.field953.get(value1_7);
        if (value4_2 != null) {
            return value4_2;
        } else {
            boolean flag5 = this.operation786(value1_7);
            this.field953.put(value1_7, flag5);
            return flag5;
        }
    }

    private void operation785() {
        String text1_3;
        do {
            text1_3 = this.field933.operation5067(TEXT_FUNTIME_2) ? field926.get(ThreadLocalRandom.current().nextInt(field926.size())) : field925[ThreadLocalRandom.current().nextInt(field925.length)];
        } while (text1_3.equals(this.field944));
        DELUXE_CLIENT.player.networkHandler.sendChatCommand(text1_3);
        this.field944 = text1_3;
        this.field945 = false;
        this.operation799(field983, () -> {
            this.field936 = AutoMine.NestedType455.SCAN_TITLE;
            this.field937.operation3616();
            this.field938.operation3616();
            this.field951 = 0L;
        });
    }

    private boolean operation786(BlockPos value1_8) {
        Vec3d position2 = new Vec3d(value1_8.getX() + field1032 - DELUXE_CLIENT.player.getX(), 0.0, value1_8.getZ() + field1033 - DELUXE_CLIENT.player.getZ());
        if (position2.lengthSquared() < field1034) {
            return false;
        } else {
            Vec3d position3 = new Vec3d(-position2.z, 0.0, position2.x).normalize().multiply(field1035);
            Vec3d position4 = position2.normalize();
            Vec3d position5 = DELUXE_CLIENT.player.getEntityPos();
            for (double doubleValue6 = 0.0; doubleValue6 <= Math.min(position2.length(), field1036); doubleValue6 += field1037) {
                Vec3d position8 = position5.add(position4.multiply(doubleValue6));
                if (this.operation790(BlockPos.ofFloored(position8)) || this.operation790(BlockPos.ofFloored(position8.add(position3))) || this.operation790(BlockPos.ofFloored(position8.subtract(position3)))) {
                    return true;
                }
            }
            return false;
        }
    }

    private Optional<String> operation787(String text1_2, Pattern value2, double doubleValue3) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && text1_2 != null && value2 != null) {
            List list5 = DELUXE_CLIENT.world.getOtherEntities(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().expand(doubleValue3), value0_14 -> value0_14 instanceof ArmorStandEntity entity1x && entity1x.hasCustomName()).stream().map(ArmorStandEntity.class::cast).sorted(Comparator.comparingDouble(value0_15 -> value0_15.squaredDistanceTo(DELUXE_CLIENT.player))).toList();
            ArrayList list6 = new ArrayList(list5.size());
            for (ArmorStandEntity entity8 : (Iterable<ArmorStandEntity>) (Iterable<?>) (list5)) {
                list6.add(field922.matcher(entity8.getName().getString()).replaceAll("").trim());
            }
            String text16 = text1_2.toLowerCase();
            for (int index17_2 = 0; index17_2 < list5.size(); index17_2++) {
                ArmorStandEntity entity9 = (ArmorStandEntity) list5.get(index17_2);
                if (((String) list6.get(index17_2)).toLowerCase().replace(field1042, "").replace(field1043, "").contains(text16)) {
                    int index10 = -1;
                    double doubleValue11 = 0.0;
                    for (int index13_2 = 0; index13_2 < list5.size(); index13_2++) {
                        if (value2.matcher((CharSequence) list6.get(index13_2)).matches()) {
                            double doubleValue14 = Math.abs(((ArmorStandEntity) list5.get(index13_2)).getY() - entity9.getY());
                            if (index10 == -1 || Double.compare(doubleValue14, doubleValue11) < 0) {
                                index10 = index13_2;
                                doubleValue11 = doubleValue14;
                            }
                        }
                    }
                    if (index10 != -1) {
                        return Optional.of((String) list6.get(index10));
                    }
                }
            }
            return Optional.empty();
        } else {
            return Optional.empty();
        }
    }

    private boolean operation790(BlockPos value1_9) {
        return !this.operation791(value1_9) && (!this.operation770(value1_9) || !this.operation770(value1_9.up()));
    }

    private boolean operation791(BlockPos value1_10) {
        return value1_10.getX() >= field930.getX() && value1_10.getX() <= field931.getX() && value1_10.getY() >= field930.getY() && value1_10.getY() <= field931.getY() && value1_10.getZ() >= field930.getZ() && value1_10.getZ() <= field931.getZ();
    }

    public boolean operation792(ItemStack itemStack1) {
        for (Text value3_4 : ((LoreComponent) itemStack1.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines()) {
            if (!value3_4.getString().trim().isEmpty() && !AuctionHelper.getInstance().operation3489(value3_4.getString()).matches(field1041)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void onDisable() {
        if (this.field963) {
            DELUXE_CLIENT.options.useKey.setPressed(false);
        }
        this.field963 = false;
        this.field964 = false;
        DELUXE_CLIENT.options.sneakKey.setPressed(false);
        DELUXE_CLIENT.options.attackKey.setPressed(false);
        this.field962 = ItemStack.EMPTY;
        if (DELUXE_CLIENT.player != null) {
            if (this.field936 == AutoMine.NestedType455.BARITONE_RIDE) {
                ChatUtils.operation2017(field981);
            }
            if ((this.field936 == AutoMine.NestedType455.DIG_MINE || this.field936 == AutoMine.NestedType455.STAND_READY) && DELUXE_CLIENT.interactionManager != null) {
                DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
            }
        }
    }

    private void operation794() {
        this.field949 = false;
    }

    private void operation798() {
        if (!DELUXE_CLIENT.player.getMainHandStack().isIn(ItemTags.PICKAXES) && RecoveredType118.operation1690(value0_16 -> value0_16.isIn(ItemTags.PICKAXES)) != -1) {
            if (RecoveredType118.operation1690(value0_17 -> value0_17.isIn(ItemTags.PICKAXES)) <= 8) {
                RecoveredType118.operation1691(RecoveredType118.operation1690(value0_18 -> value0_18.isIn(ItemTags.PICKAXES)), false);
            } else if (!RecoveredType121.getInstance().operation1734()) {
                RecoveredType121.getInstance().operation1746(RecoveredType118.operation1690(value0_19 -> value0_19.isIn(ItemTags.PICKAXES)), RecoveredType118.operation1682(), 1);
            }
        }
    }

    private void operation799(long longValue1, Runnable value3) {
        this.field960 = value3;
        this.field961 = System.currentTimeMillis() + longValue1;
    }

    private void operation802() {
        if (this.field941 != null && (DELUXE_CLIENT.currentScreen instanceof DisconnectedScreen || DELUXE_CLIENT.currentScreen instanceof TitleScreen || DELUXE_CLIENT.currentScreen instanceof MultiplayerScreen) && this.field940.operation3610(field982)) {
            this.field940.operation3616();
            this.field936 = AutoMine.NestedType455.SCAN_TITLE;
            this.field944 = null;
            this.field945 = false;
            this.field960 = null;
            this.field942 = false;
            this.field943 = false;
            this.field951 = 0L;
            this.field937.operation3616();
            this.field938.operation3616();
            ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(this.field941.address), this.field941, false, null);
        }
    }

    static {
        for (int[] index3 : new int[][] { { 101, 114 }, { 201, 228 }, { 301, 325 }, { 501, 516 }, { 901, 904 } }) {
            for (int index4 = index3[0]; index4 <= index3[1]; index4++) {
                field926.add("an" + index4);
            }
        }
        field927 = new int[][] { { -53, 69, 33 }, { -55, 69, 39 }, { -55, 69, 30 }, { -50, 69, 33 }, { -67, 69, 25 }, { -55, 69, 25 }, { -51, 69, 30 }, { -52, 69, 43 }, { -62, 69, 40 }, { -67, 69, 40 }, { -67, 69, 26 }, { -63, 69, 27 }, { -61, 69, 30 }, { -56, 69, 32 } };
        field928 = new BlockPos(-47, 78, 31);
        field929 = new BlockPos(-47, 78, 37);
        field930 = new BlockPos(-69, 69, 24);
        field931 = new BlockPos(-49, 78, 44);
        field932 = new String[] { field1124, field1125, field1126, field1127, field1128, field1129, field1130, field1131, field1132, field1133, field1134, field1135, field1136, field1137, field1138, field1139, field1140, field1141, field1142, field1143, field1144, field1145, field1146 };
    }

    @Override
    protected void onEnable() {
        this.field936 = AutoMine.NestedType455.SCAN_TITLE;
        this.field944 = null;
        this.field945 = false;
        this.field946 = false;
        this.field960 = null;
        this.field948 = null;
        this.field949 = false;
        this.field942 = false;
        this.field943 = false;
        this.field951 = 0L;
        this.field957 = 0L;
        this.field959.clear();
        this.field964 = false;
        this.field937.operation3616();
        this.field938.operation3616();
    }

    private boolean operation807() {
        if (DELUXE_CLIENT.player.getHungerManager().getFoodLevel() <= 6 || this.field936 == AutoMine.NestedType455.STAND_READY && DELUXE_CLIENT.player.getHungerManager().getFoodLevel() < 20) {
            if (RecoveredType118.operation1690(value0_20 -> value0_20.contains(DataComponentTypes.FOOD)) == -1) {
                if (this.field963) {
                    DELUXE_CLIENT.options.useKey.setPressed(false);
                }
                this.field963 = false;
                return false;
            } else if (!DELUXE_CLIENT.player.getMainHandStack().contains(DataComponentTypes.FOOD)) {
                if (RecoveredType118.operation1690(value0_21 -> value0_21.contains(DataComponentTypes.FOOD)) <= 8) {
                    RecoveredType118.operation1691(RecoveredType118.operation1690(value0_22 -> value0_22.contains(DataComponentTypes.FOOD)), false);
                } else if (!RecoveredType121.getInstance().operation1734()) {
                    RecoveredType121.getInstance().operation1746(RecoveredType118.operation1690(value0_23 -> value0_23.contains(DataComponentTypes.FOOD)), RecoveredType118.operation1682(), 1);
                }
                return true;
            } else {
                DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
                DELUXE_CLIENT.options.useKey.setPressed(true);
                this.field963 = true;
                return true;
            }
        } else {
            if (this.field963) {
                DELUXE_CLIENT.options.useKey.setPressed(false);
            }
            this.field963 = false;
            return false;
        }
    }

    public static AutoMine getInstance() {
        if (field918 == null) {
            field918 = new AutoMine();
        }
        return field918;
    }

    private boolean operation820() {
        if (this.field936 == AutoMine.NestedType455.BARITONE_RIDE) {
            return false;
        } else {
            this.operation798();
            if (System.currentTimeMillis() >= this.field956) {
                this.field956 = System.currentTimeMillis() + field984;
                this.field952.clear();
                BlockPos value1_11 = DELUXE_CLIENT.player.getBlockPos();
                int intValue2 = value1_11.getX() - 35;
                int intValue3 = value1_11.getX() + 35;
                int intValue4 = value1_11.getY() - 35;
                int intValue5 = value1_11.getY() + 35;
                int intValue6 = value1_11.getZ() - 35;
                int intValue7 = value1_11.getZ() + 35;
                int intValue8 = intValue2 >> 4;
                int intValue9_2 = intValue6 >> 4;
                int intValue10 = (intValue3 >> 4) - intValue8 + 1;
                int intValue11 = (intValue7 >> 4) - intValue9_2 + 1;
                int intValue12_2 = DELUXE_CLIENT.world.countVerticalSections();
                ChunkSection[] value13_2 = new ChunkSection[intValue10 * intValue11 * intValue12_2];
                for (int index14 = 0; index14 < intValue10; index14++) {
                    for (int index15 = 0; index15 < intValue11; index15++) {
                        if (DELUXE_CLIENT.world.isChunkLoaded(intValue8 + index14, intValue9_2 + index15)) {
                            ChunkSection[] value16 = DELUXE_CLIENT.world.getChunk(intValue8 + index14, intValue9_2 + index15).getSectionArray();
                            for (int index17_3 = 0; index17_3 < value16.length && index17_3 < intValue12_2; index17_3++) {
                                if (!value16[index17_3].isEmpty() && value16[index17_3].hasAny(field923)) {
                                    value13_2[(index14 * intValue11 + index15) * intValue12_2 + index17_3] = value16[index17_3];
                                }
                            }
                        }
                    }
                }
                Vec3d position40 = DELUXE_CLIENT.player.getEyePos();
                for (int index41 = intValue6; index41 <= intValue7; index41++) {
                    for (int index42 = intValue4; index42 <= intValue5; index42++) {
                        int index43 = DELUXE_CLIENT.world.getSectionIndex(index42);
                        if (index43 >= 0 && index43 < intValue12_2) {
                            for (int index18 = intValue2; index18 <= intValue3; index18++) {
                                ChunkSection value19_2 = value13_2[(((index18 >> 4) - intValue8) * intValue11 + ((index41 >> 4) - intValue9_2)) * intValue12_2 + index43];
                                if (value19_2 == null) {
                                    index18 |= 15;
                                } else if (field923.test(value19_2.getBlockState(index18 & 15, index42 & 15, index41 & 15))) {
                                    BlockPos value20 = new BlockPos(index18, index42, index41);
                                    if (this.operation791(value20) && !(value20.getY() - DELUXE_CLIENT.player.getY() > field985) && !(position40.squaredDistanceTo(value20.getX() + field986, value20.getY() + field987, value20.getZ() + field988) > field989)) {
                                        this.field952.add(value20);
                                    }
                                }
                            }
                        }
                    }
                }
                this.field950 = this.field952.size();
            }
            this.field952.removeIf(value0_24 -> !DELUXE_CLIENT.world.getBlockState(value0_24).isOf(Blocks.DIAMOND_ORE) && !DELUXE_CLIENT.world.getBlockState(value0_24).isOf(Blocks.DEEPSLATE_DIAMOND_ORE));
            BlockPos value21_2 = null;
            double doubleValue22 = field990;
            boolean flag23 = DELUXE_CLIENT.player.getBlockPos().getY() == field928.getY();
            for (BlockPos value26 : this.field952) {
                double doubleValue29 = DELUXE_CLIENT.player.getEyePos().squaredDistanceTo(value26.getX() + field991, value26.getY() + field992, value26.getZ() + field993) + (flag23 && this.operation784(value26) ? field994 : 0.0);
                if (!(doubleValue29 >= doubleValue22)) {
                    doubleValue22 = doubleValue29;
                    value21_2 = value26;
                }
            }
            if (value21_2 == null) {
                return false;
            } else {
                if (!this.field959.isEmpty() && (this.field959.peekFirst().getY() != DELUXE_CLIENT.player.getBlockPos().getY() || !this.operation770(this.field959.peekFirst()) || !this.operation770(this.field959.peekFirst().up()) || Math.hypot(this.field959.peekFirst().getX() + field995 - DELUXE_CLIENT.player.getX(), this.field959.peekFirst().getZ() + field996 - DELUXE_CLIENT.player.getZ()) > field997)) {
                    this.field959.clear();
                }
                while (!this.field959.isEmpty() && Math.hypot(this.field959.peekFirst().getX() + field998 - DELUXE_CLIENT.player.getX(), this.field959.peekFirst().getZ() + field999 - DELUXE_CLIENT.player.getZ()) < field1000) {
                    this.field959.pollFirst();
                }
                if (this.field959.isEmpty() && flag23 && doubleValue22 >= field1001 && System.currentTimeMillis() >= this.field958) {
                    this.field958 = System.currentTimeMillis() + field1002;
                    this.operation781(value21_2);
                }
                boolean flag25 = !this.field959.isEmpty();
                if (!flag25 && this.field957 != 0L && System.currentTimeMillis() - this.field957 >= field1003) {
                    Box value27 = DELUXE_CLIENT.player.getBoundingBox().offset(new Vec3d(value21_2.getX() + field1004 - DELUXE_CLIENT.player.getX(), 0.0, value21_2.getZ() + field1005 - DELUXE_CLIENT.player.getZ()).normalize().multiply(field1006));
                    BlockPos value30 = null;
                    for (BlockPos value34 : BlockPos.iterate(BlockPos.ofFloored(value27.minX, value27.minY, value27.minZ), BlockPos.ofFloored(value27.maxX, value27.maxY, value27.maxZ))) {
                        if (!DELUXE_CLIENT.world.getBlockState(value34).getCollisionShape(DELUXE_CLIENT.world, value34).isEmpty() && this.operation791(value34) && (value30 == null || value34.getY() < value30.getY() || value34.getY() == value30.getY() && DELUXE_CLIENT.player.getEyePos().squaredDistanceTo(value34.getX() + field1007, value34.getY() + field1008, value34.getZ() + field1009) < DELUXE_CLIENT.player.getEyePos().squaredDistanceTo(value30.getX() + field1010, value30.getY() + field1011, value30.getZ() + field1012))) {
                            value30 = value34.toImmutable();
                        }
                    }
                    if (value30 != null) {
                        value21_2 = value30;
                    }
                }
                if (flag25) {
                    value21_2 = this.field959.peekFirst();
                }
                this.field948 = value21_2;
                this.field949 = true;
                boolean flag28 = (value21_2.getX() + field1013 - DELUXE_CLIENT.player.getEyePos().x) * (value21_2.getX() + field1014 - DELUXE_CLIENT.player.getEyePos().x) + (value21_2.getZ() + field1015 - DELUXE_CLIENT.player.getEyePos().z) * (value21_2.getZ() + field1016 - DELUXE_CLIENT.player.getEyePos().z) < field1017;
                float floatValue31 = flag28 ? DELUXE_CLIENT.player.getYaw() : (float) (Math.toDegrees(Math.atan2(value21_2.getZ() + field1018 - DELUXE_CLIENT.player.getEyePos().z, value21_2.getX() + field1019 - DELUXE_CLIENT.player.getEyePos().x)) - field1020);
                float floatValue33 = (float) (-Math.toDegrees(Math.atan2(value21_2.getY() + field1021 - DELUXE_CLIENT.player.getEyePos().y, Math.sqrt((value21_2.getX() + field1022 - DELUXE_CLIENT.player.getEyePos().x) * (value21_2.getX() + field1023 - DELUXE_CLIENT.player.getEyePos().x) + (value21_2.getZ() + field1024 - DELUXE_CLIENT.player.getEyePos().z) * (value21_2.getZ() + field1025 - DELUXE_CLIENT.player.getEyePos().z)))));
                if (flag25) {
                    floatValue33 = DELUXE_CLIENT.player.getPitch();
                }
                boolean flag35 = flag25 ? Math.abs(MathHelper.wrapDegrees(floatValue31 - DELUXE_CLIENT.player.getYaw())) < field1026 : DELUXE_CLIENT.player.raycast(DELUXE_CLIENT.player.getBlockInteractionRange(), 1.0F, false) instanceof BlockHitResult value36 && value36.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && value36.getBlockPos().equals(value21_2);
                if (!flag35) {
                    RecoveredType330.getInstance().operation3014(new RecoveredType230(floatValue31, floatValue33), new RecoveredType171(Math.abs(MathHelper.wrapDegrees(floatValue31 - DELUXE_CLIENT.player.getYaw())) * field1027, Math.abs(floatValue33 - DELUXE_CLIENT.player.getPitch()) * field1028, field1029, field1030), RecoveredType330.NestedType623.Empty);
                }
                if (flag25) {
                    return true;
                } else {
                    if (DELUXE_CLIENT.player.raycast(DELUXE_CLIENT.player.getBlockInteractionRange(), 1.0F, false) instanceof BlockHitResult value37 && value37.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
                        DELUXE_CLIENT.crosshairTarget = value37;
                        DELUXE_CLIENT.interactionManager.updateBlockBreakingProgress(value37.getBlockPos(), value37.getSide());
                        DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
                    }
                    return true;
                }
            }
        }
    }

    private static enum NestedType455 {

        SCAN_TITLE,
        WARP_TELEPORT,
        BARITONE_RIDE,
        STAND_READY,
        DIG_MINE,
        HOME_TELEPORT,
        DUMP_DIAMONDS,
        AH_BUY,
        XP_THROW,
        SPREAD_DIAMONDS
    }
}
