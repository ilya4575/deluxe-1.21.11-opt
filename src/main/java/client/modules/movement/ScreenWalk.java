package client.modules.movement;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.mixins.ClientCommonNetworkHandlerAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.ui.ClickGuiScreen;
import client.utils.EventListener;
import client.utils.RecoveredType56;
import java.util.ArrayList;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.BlockItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.screen.slot.SlotActionType;

@ModuleInfo(name = "ScreenWalk", description = "Позволяет двигаться с открытым контейнером, задерживая пакеты инвентаря.", category = Category.MOVEMENT)
public final class ScreenWalk extends Module {

    private static ScreenWalk field12954;

    private final ArrayList<ScreenWalk.NestedType554> field12955 = new ArrayList<>();

    private boolean field12956;

    private boolean field12957;

    private final EventListener<RecoveredType145> field12958 = value1 -> {
        if (value1.operation1876()) {
            if (DELUXE_CLIENT.currentScreen instanceof InventoryScreen && value1.getField4685() instanceof ClickSlotC2SPacket packet2 && (this.operation4303() ? this.operation4307() || !this.field12955.isEmpty() : this.operation4302())) {
                boolean flag7 = packet2.button() == 1 && DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().getItem() instanceof BlockItem value4 && value4.getBlock() instanceof ShulkerBoxBlock;
                if (flag7) {
                    RecoveredType56.getInstance().setField2900(2);
                }
                this.field12955.add(new ScreenWalk.NestedType554(value1.getField4685(), this.operation4303() ? this.field12955.size() + 1 : 2, flag7));
                value1.operation3820();
            } else if (this.operation4303() && DELUXE_CLIENT.currentScreen instanceof InventoryScreen && value1.getField4685() instanceof ClickSlotC2SPacket) {
                this.field12957 = true;
            }
            if (value1.getField4685() instanceof CloseHandledScreenC2SPacket) {
                if (DELUXE_CLIENT.currentScreen instanceof InventoryScreen && (this.operation4303() ? !this.field12955.isEmpty() : this.operation4302())) {
                    value1.operation3820();
                    for (ScreenWalk.NestedType554 value8 : this.field12955) {
                        RecoveredType56.getInstance().setField2900(value8.field12961);
                    }
                } else {
                    this.field12957 = false;
                }
                this.field12956 = false;
            }
        }
        if (value1.operation1880() && this.operation4303()) {
            if (value1.getField4685() instanceof OpenScreenS2CPacket) {
                this.field12956 = true;
            }
            if (value1.getField4685() instanceof CloseScreenS2CPacket) {
                this.field12956 = false;
            }
        }
    };

    private final EventListener<RecoveredType290> field12959 = value1_2 -> {
        if (DELUXE_CLIENT.player != null) {
            if (!this.field12956 && DELUXE_CLIENT.currentScreen != null && !(DELUXE_CLIENT.currentScreen instanceof ChatScreen) && !(DELUXE_CLIENT.currentScreen instanceof SignEditScreen) && !(DELUXE_CLIENT.currentScreen instanceof AnvilScreen) && !(DELUXE_CLIENT.currentScreen instanceof CreativeInventoryScreen)) {
                for (KeyBinding value5 : new KeyBinding[] { DELUXE_CLIENT.options.forwardKey, DELUXE_CLIENT.options.backKey, DELUXE_CLIENT.options.leftKey, DELUXE_CLIENT.options.rightKey, DELUXE_CLIENT.options.jumpKey }) {
                    value5.setPressed(!(DELUXE_CLIENT.currentScreen instanceof ClickGuiScreen value6 && (value6.getCtx().field1165 != null || value6.getCtx().field1168 != null)) && InputUtil.isKeyPressed(DELUXE_CLIENT.getWindow(), KeyBindingHelper.getBoundKeyOf(value5).getCode()));
                }
            }
            if (this.operation4303() && this.field12957 && this.field12955.isEmpty() && DELUXE_CLIENT.currentScreen instanceof InventoryScreen && (DELUXE_CLIENT.options.forwardKey.isPressed() || DELUXE_CLIENT.options.backKey.isPressed() || DELUXE_CLIENT.options.leftKey.isPressed() || DELUXE_CLIENT.options.rightKey.isPressed() || DELUXE_CLIENT.options.jumpKey.isPressed())) {
                if (DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty() && DELUXE_CLIENT.player.playerScreenHandler.getCraftingInput().isEmpty()) {
                    ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection().send(new CloseHandledScreenC2SPacket(DELUXE_CLIENT.player.playerScreenHandler.syncId), null);
                    this.field12957 = false;
                } else {
                    RecoveredType56.getInstance().setField2900(1);
                }
            }
            if (this.operation4303() && !this.field12955.isEmpty() && DELUXE_CLIENT.currentScreen == null) {
                RecoveredType56.getInstance().setField2900(1);
            }
            if ((this.operation4303() ? !this.operation4307() : !this.operation4302()) && !this.field12955.isEmpty()) {
                if (this.operation4303()) {
                    RecoveredType56.getInstance().setField2900(1);
                    ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection().send(this.field12955.remove(0).field12960, null);
                    this.field12957 = true;
                } else {
                    for (ScreenWalk.NestedType554 value9 : this.field12955) {
                        ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection().send(value9.field12960, null);
                    }
                    this.field12955.clear();
                }
                if (this.field12955.isEmpty() && DELUXE_CLIENT.currentScreen == null) {
                    ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.getNetworkHandler()).connection().send(new CloseHandledScreenC2SPacket(DELUXE_CLIENT.player.currentScreenHandler.syncId), null);
                    this.field12957 = false;
                }
            }
        }
    };

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String TEXT_FUNTIME_2 = "FunTime";

    public static ScreenWalk getInstance() {
        if (field12954 == null) {
            field12954 = new ScreenWalk();
        }
        return field12954;
    }

    public boolean operation4302() {
        return DELUXE_CLIENT.player != null && (DELUXE_CLIENT.player.input.getMovementInput().lengthSquared() > 0.0F || !ServerHelper.getInstance().field12049.operation5067(TEXT_FUNTIME_2) && DELUXE_CLIENT.player.input.playerInput.jump());
    }

    private boolean operation4303() {
        return ServerHelper.getInstance().field12049.operation5067(TEXT_FUNTIME);
    }

    public void operation4304() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            int intValue1 = DELUXE_CLIENT.player.playerScreenHandler.syncId;
            if (!DELUXE_CLIENT.player.playerScreenHandler.getCursorStack().isEmpty()) {
                DELUXE_CLIENT.interactionManager.clickSlot(intValue1, -999, 0, SlotActionType.PICKUP, DELUXE_CLIENT.player);
            }
            for (int index2 = 1; index2 < DELUXE_CLIENT.player.playerScreenHandler.slots.size(); index2++) {
                if (DELUXE_CLIENT.player.playerScreenHandler.getSlot(index2).hasStack()) {
                    DELUXE_CLIENT.interactionManager.clickSlot(intValue1, index2, 1, SlotActionType.THROW, DELUXE_CLIENT.player);
                }
            }
        }
    }

    @Override
    protected void onDisable() {
        this.field12955.clear();
        this.field12956 = false;
        this.field12957 = false;
    }

    private ScreenWalk() {
    }

    private boolean operation4307() {
        return this.operation4302() || DELUXE_CLIENT.player != null && this.operation4303() && (DELUXE_CLIENT.player.input.playerInput.jump() || DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().horizontalLengthSquared() > 0.0);
    }

    public boolean operation4308() {
        return ServerHelper.getInstance().field12049.operation5074(TEXT_SPOOKYTIME);
    }

    static final class NestedType554 {

        private final Packet<?> field12960;

        private final int field12961;

        private final boolean field12962;

        private NestedType554(Packet<?> packet1, int intValue2, boolean flag3) {
            this.field12960 = packet1;
            this.field12961 = intValue2;
            this.field12962 = flag3;
        }
    }
}
