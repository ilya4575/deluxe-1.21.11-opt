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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "AdminNewRecord", description = "Пишет движения мыши по цели вместе с шагом сенсы, рывками и паузами.", category = Category.MISC)
public final class AdminNewRecord extends Module {

    private static AdminNewRecord field8421;

    public BooleanSetting field8422;

    public BooleanSetting field8423;

    private final float[] field8424 = new float[4];

    private float field8425;

    private float field8426;

    private float field8427;

    private float field8428;

    private float field8429;

    private float field8430;

    private int field8431;

    private int field8432;

    private int field8433;

    private int field8434;

    private int field8435;

    private int field8436;

    private int field8437;

    private boolean field8438;

    private Path field8439;

    private BufferedWriter field8440;

    private final EventListener<RecoveredType290> field8441 = value1 -> {
        if (DELUXE_CLIENT.player != null && this.field8438) {
            if (DELUXE_CLIENT.player.age - this.field8431 == 2) {
                this.operation2906(DELUXE_CLIENT.player.age - 1, 0.0F, 0.0F);
            }
        }
    };

    private final EventListener<RecoveredType145> field8442 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && value1_2.operation1876()) {
            if (value1_2.getField4685() instanceof PlayerMoveC2SPacket packet2 && packet2.changesLook()) {
                this.operation2905(packet2.getYaw(0.0F), packet2.getPitch(0.0F));
            } else if (value1_2.getField4685() instanceof PlayerInteractEntityC2SPacket entity3) {
                entity3.handle(new Handler() {

                    public void interactAt(Hand value1_3, Vec3d position2) {
                    }

                    public void interact(Hand value1_4) {
                    }

                    public void attack() {
                        AdminNewRecord.this.field8433 = MinecraftAccess.DELUXE_CLIENT.player.age;
                    }
                });
            }
        }
    };

    private static final String field8443 = "Только вручную";

    private static final String field8444 = "Не писать тики, где прицел ведёт аура или другой модуль.";

    private static final String field8445 = "Только рядом с целью";

    private static final String field8446 = "Писать только когда рядом есть игрок в 6 блоках.";

    private static final String field8447 = "&7AdminNewRecord: ничего не записано";

    private static final String field8448 = "&7AdminNewRecord: записано &f%d &7тиков в &f%s";

    private static final float field8449 = 6.0F;

    private static final float field8450 = 2.5F;

    private static final double field8451 = -1.0;

    private static final double field8452 = -1.0;

    private static final double field8453 = 0.5;

    private static final double field8454 = 0.6;

    private static final float field8455 = 90.0F;

    private static final double field8456 = 0.6;

    private static final double field8457 = 0.001;

    private static final double field8458 = 0.001;

    private static final double field8459 = 8.0;

    private static final double field8460 = 0.25;

    private static final double field8461 = 0.25;

    private static final double field8462 = 0.25;

    private static final float field8463 = 0.02F;

    private static final String field8464 = "%d;%d;%.5f;%.5f;%.5f;%.5f;%d;%d;%.5f;%.4f;%.4f;%d;%d;%d;%d;%d;%d;%s;%.3f;%.3f;%.2f;%.3f;%.3f;%.3f;%.3f;%.3f;%.4f;%.4f;%.4f;%.4f;%.4f;%d;%d;%d;%d;%d;%d;%.3f;%.0f;%d;%d;%d;%s;%.2f%n";

    private static final String field8465 = "-";

    private static final long field8466 = -150L;

    private static final float field8467 = 0.9F;

    private static final float field8468 = 1000.0F;

    private static final float field8469 = 6.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_ADMINNEWRECORD = "adminnewrecord";

    private static final String TEXT_YYYYMMDD_HHMMSS = "yyyyMMdd-HHmmss";

    private static final String field8470 = "time;tick;yaw;pitch;dyaw;dpitch;stepsYaw;stepsPitch;gcd;accelYaw;accelPitch;snap;hold;holdOff;aimed;core;press;target;distance;flat;halfWidth;errYaw;errPitch;height;velYaw;velPitch;targetRadial;targetTangent;selfRadial;selfTangent;speed;targetGround;ground;sprint;sneak;attack;strike;cooldown;msToReady;sinceAttack;swing;hurt;item;attackSpeed\n";

    @Override
    protected void onEnable() {
        this.field8438 = false;
        this.field8437 = this.field8434 = this.field8435 = this.field8436 = 0;
        this.field8431 = this.field8432 = this.field8433 = -10;
        this.field8427 = this.field8428 = 0.0F;
    }

    public static AdminNewRecord getInstance() {
        if (field8421 == null) {
            field8421 = new AdminNewRecord();
        }
        return field8421;
    }

    private void operation2902(String text1) {
        try {
            if (this.field8440 == null) {
                Path path2 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_ADMINNEWRECORD);
                Files.createDirectories(path2);
                this.field8439 = path2.resolve("rec-" + new SimpleDateFormat(TEXT_YYYYMMDD_HHMMSS).format(new Date()) + ".csv");
                this.field8440 = Files.newBufferedWriter(this.field8439, StandardCharsets.UTF_8);
                this.field8440.write(field8470);
                ChatUtils.operation2021("&7AdminNewRecord пишет в &f" + this.field8439);
            }
            this.field8440.write(text1);
            if (++this.field8437 % 40 == 0) {
                this.field8440.flush();
            }
        } catch (IOException exception3) {
            this.operation2903();
            ChatUtils.operation2021("&cAdminNewRecord: запись не идёт — " + exception3.getMessage());
        }
    }

    @Override
    protected void onDisable() {
        ChatUtils.operation2021(this.field8440 == null ? field8447 : String.format(field8448, this.field8437, this.field8439));
        this.operation2903();
    }

    private void operation2903() {
        try {
            if (this.field8440 != null) {
                this.field8440.close();
            }
        } catch (IOException exception2) {
        }
        this.field8440 = null;
    }

    private LivingEntity operation2904() {
        if (AttackAura.getInstance().isEnabled() && AttackAura.getInstance().getField8685() != null) {
            return AttackAura.getInstance().getField8685();
        } else {
            PlayerEntity player1 = null;
            for (PlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
                if (player3 != DELUXE_CLIENT.player && player3.isAlive() && DELUXE_CLIENT.player.distanceTo(player3) < field8469 && (player1 == null || DELUXE_CLIENT.player.distanceTo(player3) < DELUXE_CLIENT.player.distanceTo(player1))) {
                    player1 = player3;
                }
            }
            return player1;
        }
    }

    private void operation2905(float floatValue1, float floatValue2) {
        if (!this.field8438) {
            this.field8425 = floatValue1;
            this.field8426 = floatValue2;
            this.field8438 = true;
            this.field8431 = DELUXE_CLIENT.player.age;
        } else {
            float floatValue3_2 = MathHelper.wrapDegrees(floatValue1 - this.field8425);
            float floatValue4 = floatValue2 - this.field8426;
            this.field8425 = floatValue1;
            this.field8426 = floatValue2;
            this.field8431 = DELUXE_CLIENT.player.age;
            this.operation2906(DELUXE_CLIENT.player.age, floatValue3_2, floatValue4);
        }
    }

    private void operation2906(int intValue1, float floatValue2_2, float floatValue3) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (!this.field8422.isValueRestored1601() || !RecoveredType330.getInstance().isField8863()) {
                LivingEntity entity4 = this.operation2904();
                if (entity4 != null || !this.field8423.isValueRestored1601()) {
                    float floatValue5 = RecoveredType66.operation3195();
                    float floatValue6 = floatValue2_2 - this.field8427;
                    float floatValue7 = floatValue3 - this.field8428;
                    float floatValue8 = Math.abs(floatValue2_2);
                    float floatValue9 = 0.0F;
                    for (float floatValue13 : this.field8424) {
                        floatValue9 += floatValue13;
                    }
                    floatValue9 /= this.field8424.length;
                    boolean flag41 = floatValue8 >= field8449 && floatValue8 >= floatValue9 * field8450;
                    this.field8424[this.field8436++ % this.field8424.length] = floatValue8;
                    this.field8427 = floatValue2_2;
                    this.field8428 = floatValue3;
                    Vec3d position42 = DELUXE_CLIENT.player.getEyePos();
                    Vec3d position43 = new Vec3d(DELUXE_CLIENT.player.getX() - DELUXE_CLIENT.player.lastRenderX, 0.0, DELUXE_CLIENT.player.getZ() - DELUXE_CLIENT.player.lastRenderZ);
                    float floatValue44 = 0.0F;
                    float floatValue14 = 0.0F;
                    float floatValue15 = 0.0F;
                    float floatValue16 = 0.0F;
                    float floatValue17 = 0.0F;
                    float floatValue18 = 0.0F;
                    float floatValue19 = 0.0F;
                    float floatValue20 = 0.0F;
                    float floatValue21 = 0.0F;
                    float floatValue22 = 0.0F;
                    double doubleValue23 = field8451;
                    double doubleValue25 = field8452;
                    boolean flag27 = false;
                    boolean flag28 = false;
                    boolean flag29 = false;
                    if (entity4 != null) {
                        Box value30 = entity4.getBoundingBox();
                        Vec3d position31 = value30.getCenter();
                        Vec3d position32 = new Vec3d(entity4.getX() - entity4.lastRenderX, 0.0, entity4.getZ() - entity4.lastRenderZ);
                        doubleValue25 = Math.hypot(position31.x - position42.x, position31.z - position42.z);
                        doubleValue23 = RecoveredType12.operation659(entity4);
                        floatValue17 = (float) (position31.y - position42.y);
                        floatValue18 = (float) Math.toDegrees(Math.atan2(value30.getLengthX() * field8453, Math.max(field8454, doubleValue25)));
                        float floatValue33 = (float) Math.toDegrees(Math.atan2(position31.z - position42.z, position31.x - position42.x)) - field8455;
                        float floatValue34 = (float) (-Math.toDegrees(Math.atan2(position31.y - position42.y, Math.max(field8456, doubleValue25))));
                        floatValue44 = MathHelper.wrapDegrees(floatValue33 - this.field8425);
                        floatValue14 = floatValue34 - this.field8426;
                        if (intValue1 - this.field8432 == 1) {
                            floatValue15 = MathHelper.wrapDegrees(floatValue33 - this.field8429);
                            floatValue16 = floatValue34 - this.field8430;
                        }
                        this.field8429 = floatValue33;
                        this.field8430 = floatValue34;
                        this.field8432 = intValue1;
                        double doubleValue35 = (position31.x - position42.x) / Math.max(field8457, doubleValue25);
                        double doubleValue37 = (position31.z - position42.z) / Math.max(field8458, doubleValue25);
                        floatValue19 = (float) (position32.x * doubleValue35 + position32.z * doubleValue37);
                        floatValue20 = (float) (position32.z * doubleValue35 - position32.x * doubleValue37);
                        floatValue21 = (float) (position43.x * doubleValue35 + position43.z * doubleValue37);
                        floatValue22 = (float) (position43.z * doubleValue35 - position43.x * doubleValue37);
                        Vec3d position39 = position42.add(RecoveredType12.operation671(this.field8425, this.field8426).multiply(field8459));
                        flag27 = value30.expand(entity4.getTargetingMargin()).raycast(position42, position39).isPresent();
                        flag28 = value30.contract(value30.getLengthX() * field8460, value30.getLengthY() * field8461, value30.getLengthZ() * field8462).raycast(position42, position39).isPresent();
                        flag29 = RecoveredType12.operation653(entity4);
                    }
                    boolean flag45 = Math.abs(floatValue2_2) < field8463;
                    this.field8434 = flag45 ? this.field8434 + 1 : 0;
                    this.field8435 = flag45 && !flag27 ? this.field8435 + 1 : 0;
                    this.operation2902(String.format(Locale.ROOT, field8464, System.currentTimeMillis(), intValue1, this.field8425, this.field8426, floatValue2_2, floatValue3, Math.round(floatValue2_2 / floatValue5), Math.round(floatValue3 / floatValue5), floatValue5, floatValue6, floatValue7, flag41 ? 1 : 0, this.field8434, this.field8435, flag27 ? 1 : 0, flag28 ? 1 : 0, flag29 ? 1 : 0, entity4 == null ? field8465 : entity4.getName().getString(), doubleValue23, doubleValue25, floatValue18, floatValue44, floatValue14, floatValue17, floatValue15, floatValue16, floatValue19, floatValue20, floatValue21, floatValue22, (float) Math.hypot(position43.x, position43.z), entity4 != null && entity4.isOnGround() ? 1 : 0, DELUXE_CLIENT.player.isOnGround() ? 1 : 0, DELUXE_CLIENT.player.isSprinting() ? 1 : 0, DELUXE_CLIENT.player.isSneaking() ? 1 : 0, this.field8433 == intValue1 ? 1 : 0, RecoveredType338.operation3101(field8466) ? 1 : 0, DELUXE_CLIENT.player.getAttackCooldownProgress(0.0F), Math.max(0.0F, (field8467 - DELUXE_CLIENT.player.getAttackCooldownProgress(0.0F)) * field8468 / (float) DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED)), Math.min(100, intValue1 - this.field8433), DELUXE_CLIENT.player.handSwingTicks, entity4 == null ? -1 : entity4.hurtTime, Registries.ITEM.getId(DELUXE_CLIENT.player.getMainHandStack().getItem()).getPath(), DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED)));
                }
            }
        }
    }

    private AdminNewRecord() {
        this.field8422 = this.addSetting(new BooleanSetting(field8443, field8444, true));
        this.field8423 = this.addSetting(new BooleanSetting(field8445, field8446, true));
    }
}
