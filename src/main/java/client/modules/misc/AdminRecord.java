package client.modules.misc;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AttackAura;
import client.settings.BooleanSetting;
import client.utils.MinecraftAccess;
import client.utils.RecoveredType12;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType330;
import client.utils.RecoveredType338;
import client.utils.RecoveredType66;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "AdminRecord", description = "", category = Category.MISC)
public final class AdminRecord extends Module {

    private static AdminRecord field4745;

    public BooleanSetting field4746;

    public BooleanSetting field4747;

    private float field4748;

    private float field4749;

    private float field4750;

    private float field4751;

    private int field4752;

    private int field4753;

    private int field4754;

    private int field4755;

    private boolean field4756;

    private Path field4757;

    private BufferedWriter field4758;

    private final EventListener<RecoveredType290> field4759 = value1 -> {
        if (DELUXE_CLIENT.player != null && this.field4756) {
            if (DELUXE_CLIENT.player.age - this.field4752 == 2) {
                this.operation1892(DELUXE_CLIENT.player.age - 1, 0.0F, 0.0F);
            }
        }
    };

    private final EventListener<RecoveredType145> field4760 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && value1_2.operation1876()) {
            if (value1_2.getField4685() instanceof PlayerMoveC2SPacket packet2 && packet2.changesLook()) {
                this.operation1894(packet2.getYaw(0.0F), packet2.getPitch(0.0F));
            } else if (value1_2.getField4685() instanceof PlayerInteractEntityC2SPacket entity3) {
                entity3.handle(new Handler() {

                    public void interact(Hand value1_3) {
                    }

                    public void interactAt(Hand value1_4, Vec3d position2) {
                    }

                    public void attack() {
                        AdminRecord.this.field4754 = MinecraftAccess.DELUXE_CLIENT.player.age;
                    }
                });
            }
        }
    };

    private static final String field4761 = "Только вручную";

    private static final String field4762 = "Не писать тики, где прицел ведёт аура или другой модуль.";

    private static final String field4763 = "Только рядом с целью";

    private static final String field4764 = "Писать только когда рядом есть игрок в 6 блоках.";

    private static final String field4765 = "&7AdminRecord: ничего не записано";

    private static final String field4766 = "&7AdminRecord: записано &f%d &7тиков в &f%s";

    private static final double field4767 = -1.0;

    private static final double field4768 = -1.0;

    private static final float field4769 = 90.0F;

    private static final double field4770 = 0.6;

    private static final String field4771 = "%d;%d;%.3f;%.3f;%.3f;%.3f;%d;%d;%s;%.2f;%.2f;%.2f;%.2f;%.2f;%.2f;%.2f;%d;%d;%d;%d;%d;%.3f;%.0f;%d;%d;%d;%s;%.2f%n";

    private static final String field4772 = "-";

    private static final long field4773 = -150L;

    private static final float field4774 = 0.9F;

    private static final float field4775 = 1000.0F;

    private static final float field4776 = 6.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_ADMINRECORD = "adminrecord";

    private static final String TEXT_YYYYMMDD_HHMMSS = "yyyyMMdd-HHmmss";

    private static final String field4777 = "time;tick;yaw;pitch;dyaw;dpitch;stepsYaw;stepsPitch;target;distance;flat;errYaw;errPitch;height;velYaw;velPitch;targetGround;ground;sprint;attack;strike;cooldown;msToReady;sinceAttack;swing;hurt;item;attackSpeed\n";

    @Override
    protected void onDisable() {
        ChatUtils.operation2021(this.field4758 == null ? field4765 : String.format(field4766, this.field4755, this.field4757));
        this.operation1893();
    }

    public static AdminRecord getInstance() {
        if (field4745 == null) {
            field4745 = new AdminRecord();
        }
        return field4745;
    }

    @Override
    protected void onEnable() {
        this.field4756 = false;
        this.field4755 = 0;
        this.field4752 = this.field4753 = this.field4754 = -10;
    }

    private LivingEntity operation1891() {
        if (AttackAura.getInstance().isEnabled() && AttackAura.getInstance().getField8685() != null) {
            return AttackAura.getInstance().getField8685();
        } else {
            PlayerEntity player1 = null;
            for (PlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
                if (player3 != DELUXE_CLIENT.player && player3.isAlive() && DELUXE_CLIENT.player.distanceTo(player3) < field4776 && (player1 == null || DELUXE_CLIENT.player.distanceTo(player3) < DELUXE_CLIENT.player.distanceTo(player1))) {
                    player1 = player3;
                }
            }
            return player1;
        }
    }

    private void operation1892(int intValue1, float floatValue2, float floatValue3) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (!this.field4746.isValueRestored1601() || !RecoveredType330.getInstance().isField8863()) {
                LivingEntity entity4 = this.operation1891();
                if (entity4 != null || !this.field4747.isValueRestored1601()) {
                    float floatValue5 = RecoveredType66.operation3195();
                    float floatValue6 = 0.0F;
                    float floatValue7 = 0.0F;
                    float floatValue8 = 0.0F;
                    float floatValue9 = 0.0F;
                    float floatValue10 = 0.0F;
                    double doubleValue11 = field4767;
                    double doubleValue13 = field4768;
                    if (entity4 != null) {
                        Vec3d position15 = DELUXE_CLIENT.player.getEyePos();
                        Vec3d position16 = entity4.getBoundingBox().getCenter();
                        doubleValue13 = Math.hypot(position16.x - position15.x, position16.z - position15.z);
                        doubleValue11 = RecoveredType12.operation659(entity4);
                        floatValue10 = (float) (position16.y - position15.y);
                        float floatValue17 = (float) Math.toDegrees(Math.atan2(position16.z - position15.z, position16.x - position15.x)) - field4769;
                        float floatValue18 = (float) (-Math.toDegrees(Math.atan2(position16.y - position15.y, Math.max(field4770, doubleValue13))));
                        floatValue6 = MathHelper.wrapDegrees(floatValue17 - this.field4748);
                        floatValue7 = floatValue18 - this.field4749;
                        if (intValue1 - this.field4753 == 1) {
                            floatValue8 = MathHelper.wrapDegrees(floatValue17 - this.field4750);
                            floatValue9 = floatValue18 - this.field4751;
                        }
                        this.field4750 = floatValue17;
                        this.field4751 = floatValue18;
                        this.field4753 = intValue1;
                    }
                    this.operation1895(String.format(Locale.ROOT, field4771, System.currentTimeMillis(), intValue1, this.field4748, this.field4749, floatValue2, floatValue3, Math.round(floatValue2 / floatValue5), Math.round(floatValue3 / floatValue5), entity4 == null ? field4772 : entity4.getName().getString(), doubleValue11, doubleValue13, floatValue6, floatValue7, floatValue10, floatValue8, floatValue9, entity4 != null && entity4.isOnGround() ? 1 : 0, DELUXE_CLIENT.player.isOnGround() ? 1 : 0, DELUXE_CLIENT.player.isSprinting() ? 1 : 0, this.field4754 == intValue1 ? 1 : 0, RecoveredType338.operation3101(field4773) ? 1 : 0, DELUXE_CLIENT.player.getAttackCooldownProgress(0.0F), Math.max(0.0F, (field4774 - DELUXE_CLIENT.player.getAttackCooldownProgress(0.0F)) * field4775 / (float) DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED)), Math.min(100, intValue1 - this.field4754), DELUXE_CLIENT.player.handSwingTicks, entity4 == null ? -1 : entity4.hurtTime, Registries.ITEM.getId(DELUXE_CLIENT.player.getMainHandStack().getItem()).getPath(), DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED)));
                }
            }
        }
    }

    private void operation1893() {
        try {
            if (this.field4758 != null) {
                this.field4758.close();
            }
        } catch (IOException exception2) {
        }
        this.field4758 = null;
    }

    private void operation1894(float floatValue1, float floatValue2_2) {
        if (!this.field4756) {
            this.field4748 = floatValue1;
            this.field4749 = floatValue2_2;
            this.field4756 = true;
            this.field4752 = DELUXE_CLIENT.player.age;
        } else {
            float floatValue3_2 = MathHelper.wrapDegrees(floatValue1 - this.field4748);
            float floatValue4 = floatValue2_2 - this.field4749;
            this.field4748 = floatValue1;
            this.field4749 = floatValue2_2;
            this.field4752 = DELUXE_CLIENT.player.age;
            this.operation1892(DELUXE_CLIENT.player.age, floatValue3_2, floatValue4);
        }
    }

    private void operation1895(String text1) {
        try {
            if (this.field4758 == null) {
                Path path2 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_ADMINRECORD);
                Files.createDirectories(path2);
                this.field4757 = path2.resolve("rec-" + new SimpleDateFormat(TEXT_YYYYMMDD_HHMMSS).format(new Date()) + ".csv");
                this.field4758 = Files.newBufferedWriter(this.field4757, StandardCharsets.UTF_8);
                this.field4758.write(field4777);
                ChatUtils.operation2021("&7AdminRecord пишет в &f" + this.field4757);
            }
            this.field4758.write(text1);
            if (++this.field4755 % 40 == 0) {
                this.field4758.flush();
            }
        } catch (IOException exception3) {
            this.operation1893();
            ChatUtils.operation2021("&cAdminRecord: запись не идёт — " + exception3.getMessage());
        }
    }

    private AdminRecord() {
        this.field4746 = this.addSetting(new BooleanSetting(field4761, field4762, true));
        this.field4747 = this.addSetting(new BooleanSetting(field4763, field4764, true));
    }
}
