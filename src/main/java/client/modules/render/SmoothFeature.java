package client.modules.render;

import client.events.RecoveredType145;
import client.events.RecoveredType154;
import client.managers.ModuleManager;
import client.mixins.ChatHudAccessor;
import client.mixins.HandledScreenAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.utils.EventListener;
import client.utils.RecoveredType51;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "SmoothFeature", description = "Плавные мелочи клиента: предметы под курсором, чат, камера при флагах.", category = Category.RENDER)
public final class SmoothFeature extends Module {

    private static SmoothFeature field7306;

    public BooleanSetting field7307;

    public BooleanSetting field7308;

    public BooleanSetting field7309;

    public BooleanSetting field7310;

    private final HashMap<Slot, Float> field7311 = new HashMap<>();

    private long field7312;

    private boolean field7313;

    private String field7314 = "";

    private int field7315 = 1;

    private long field7316;

    private boolean field7317;

    private Vec3d field7318;

    private long field7319;

    private long field7320;

    private final EventListener<RecoveredType154> field7321 = value1 -> {
        long timestamp2 = System.currentTimeMillis();
        float floatValue4 = 1.0F - (float) Math.exp(-Math.min(field7343, timestamp2 - this.field7312) / field7344);
        this.field7312 = timestamp2;
        Slot value5 = ((HandledScreenAccessor) value1.getField11346()).hoveredSlot();
        if (value5 != null && this.field7311.size() < 256) {
            this.field7311.putIfAbsent(value5, 0.0F);
        }
        this.field7311.entrySet().removeIf(value1x -> value1x.getValue() < field7345 && value1x.getKey() != value5);
        for (Entry entry7 : this.field7311.entrySet()) {
            entry7.setValue((Float) entry7.getValue() + ((entry7.getKey() == value5 ? 1.0F : 0.0F) - (Float) entry7.getValue()) * floatValue4);
        }
    };

    private final EventListener<RecoveredType145> field7322 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && this.field7310.isValueRestored1601() && value1_2.operation1880() && value1_2.getField4685() instanceof PlayerPositionLookS2CPacket packet2) {
            Vec3d position6 = EntityPosition.apply(EntityPosition.fromEntity(DELUXE_CLIENT.player), packet2.change(), packet2.relatives()).position();
            double doubleValue4 = DELUXE_CLIENT.player.getEntityPos().distanceTo(position6);
            if (!(doubleValue4 < field7337) && !(doubleValue4 > field7338)) {
                this.field7318 = DELUXE_CLIENT.player.getEntityPos().subtract(position6);
                this.field7319 = System.currentTimeMillis();
                this.field7320 = (long) RecoveredType51.operation1091(field7339, field7340, field7341 + (float) doubleValue4 * field7342);
            }
        }
    };

    private static final String field7323 = "Увеличение предмета под курсором";

    private static final String field7324 = "Плавно подращивает предмет при наводке во всех экранах и шалкерах.";

    private static final String field7325 = "Плавный чат";

    private static final String field7326 = "Новые сообщения мягко выезжают снизу, а не появляются рывком.";

    private static final String field7327 = "Антиспам чата";

    private static final String field7328 = "Повторы одного сообщения не плодятся, а помечаются счётчиком (x2).";

    private static final String field7329 = "Плавная камера при флагах";

    private static final String field7330 = "Откат позиции сервером не дёргает камеру, а плавно доводит её.";

    private static final float field7331 = 0.004F;

    private static final float field7332 = 0.13F;

    private static final float field7333 = 8.0F;

    private static final float field7334 = 8.0F;

    private static final float field7335 = 240.0F;

    private static final float field7336 = 9.0F;

    private static final double field7337 = 0.05;

    private static final double field7338 = 24.0;

    private static final float field7339 = 160.0F;

    private static final float field7340 = 420.0F;

    private static final float field7341 = 140.0F;

    private static final float field7342 = 40.0F;

    private static final long field7343 = 100L;

    private static final double field7344 = 60.0;

    private static final float field7345 = 0.004F;

    public void operation2605(DrawContext drawContext1) {
        if (this.field7313) {
            this.field7313 = false;
            drawContext1.getMatrices().popMatrix();
        }
    }

    public boolean operation2606() {
        return this.isEnabled() && this.field7310.isValueRestored1601() && this.field7318 != null && System.currentTimeMillis() - this.field7319 < this.field7320 && !FreeCamera.getInstance().operation2846();
    }

    public void operation2607(DrawContext drawContext1_2, Slot value2) {
        this.field7313 = false;
        if (this.isEnabled() && this.field7307.isValueRestored1601()) {
            Float value3 = this.field7311.get(value2);
            if (value3 != null && !(value3 < field7331)) {
                this.field7313 = true;
                float floatValue4_2 = 1.0F + field7332 * value3;
                float floatValue5 = value2.x + field7333;
                float floatValue6 = value2.y + field7334;
                drawContext1_2.getMatrices().pushMatrix();
                drawContext1_2.getMatrices().translate(floatValue5, floatValue6);
                drawContext1_2.getMatrices().scale(floatValue4_2, floatValue4_2);
                drawContext1_2.getMatrices().translate(-floatValue5, -floatValue6);
            }
        }
    }

    @Override
    protected void onDisable() {
        this.field7311.clear();
        this.field7313 = this.field7317 = false;
        this.field7314 = "";
        this.field7315 = 1;
        this.field7318 = null;
    }

    public void operation2608(DrawContext drawContext1_3) {
        if (this.field7317) {
            this.field7317 = false;
            drawContext1_3.getMatrices().popMatrix();
        }
    }

    public boolean operation2609(ChatHud value1_3, Text value2_2) {
        if (this.isEnabled() && this.field7309.isValueRestored1601()) {
            String text3 = value2_2.getString();
            List list4 = ((ChatHudAccessor) value1_3).allMessages();
            if (!text3.isBlank() && !list4.isEmpty() && text3.equals(this.field7314)) {
                this.field7315++;
                ChatHudLine value5_2 = (ChatHudLine) list4.get(0);
                list4.set(0, new ChatHudLine(value5_2.creationTick(), value2_2.copy().append(Text.literal(" (x" + this.field7315 + ")").formatted(Formatting.GRAY)), value5_2.signature(), value5_2.indicator()));
                ((ChatHudAccessor) value1_3).invokeRefreshTrimmedMessages();
                this.operation2613();
                return true;
            } else {
                this.field7314 = text3;
                this.field7315 = 1;
                return false;
            }
        } else {
            return false;
        }
    }

    public Vec3d operation2610() {
        float floatValue1 = RecoveredType51.operation1090((float) (System.currentTimeMillis() - this.field7319) / (float) this.field7320);
        return this.field7318.multiply((1.0F - floatValue1) * (1.0F - floatValue1) * (1.0F - floatValue1));
    }

    public void operation2611(ChatHud value1_4, DrawContext drawContext2) {
        this.field7317 = false;
        if (this.isEnabled() && this.field7308.isValueRestored1601() && ((ChatHudAccessor) value1_4).chatScrollbarPos() == 0) {
            float floatValue3 = RecoveredType51.operation1090((float) (System.currentTimeMillis() - this.field7316) / field7335);
            if (!(floatValue3 >= 1.0F)) {
                float floatValue4_3 = 1.0F - (1.0F - floatValue3) * (1.0F - floatValue3) * (1.0F - floatValue3);
                this.field7317 = true;
                drawContext2.getMatrices().pushMatrix();
                drawContext2.getMatrices().translate(0.0F, field7336 * ((Double) DELUXE_CLIENT.options.getChatScale().getValue()).floatValue() * (1.0F - floatValue4_3));
            }
        }
    }

    public void operation2613() {
        this.field7316 = System.currentTimeMillis();
    }

    private SmoothFeature() {
        this.field7307 = this.addSetting(new BooleanSetting(field7323, field7324, true));
        this.field7308 = this.addSetting(new BooleanSetting(field7325, field7326, true));
        this.field7309 = this.addSetting(new BooleanSetting(field7327, field7328, true));
        this.field7310 = this.addSetting(new BooleanSetting(field7329, field7330, false));
        ModuleManager.unregister(this);
        this.setEnabledSilently(true);
    }

    public static SmoothFeature getInstance() {
        if (field7306 == null) {
            field7306 = new SmoothFeature();
        }
        return field7306;
    }
}
