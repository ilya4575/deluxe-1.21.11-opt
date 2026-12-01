package client.modules.combat;

import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType207;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType33;
import client.utils.RecoveredType338;
import client.utils.RecoveredType82;
import lombok.Generated;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "TriggerBot", description = "Бьёт того, на кого уже наведён прицел, таймингами ауры и без своего наведения.", category = Category.COMBAT)
public final class TriggerBot extends Module {

    private static TriggerBot field7412;

    public RecoveredType2 field7413;

    public RecoveredType197 field7414;

    public RecoveredType311 field7415;

    public RecoveredType197 field7416;

    public RecoveredType197 field7417;

    public BooleanSetting field7418;

    private LivingEntity field7419;

    private boolean field7420;

    private boolean field7421;

    private int field7422 = -1;

    private int field7423 = -1;

    private long field7424;

    private final EventListener<RecoveredType207> field7425 = value1 -> {
        if (DELUXE_CLIENT.player != null && this.field7417.operation3993(field7476)) {
            DELUXE_CLIENT.player.setSprinting(true);
        }
    };

    private final EventListener<RecoveredType145> field7426 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && value1_2.operation1876() && System.currentTimeMillis() < this.field7424) {
            if (value1_2.getField4685() instanceof PositionAndOnGround || value1_2.getField4685() instanceof Full) {
                value1_2.operation3820();
            }
        }
    };

    private final EventListener<RecoveredType162> field7427 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && System.currentTimeMillis() < this.field7424) {
            value1_3.setField4977(0.0F);
            value1_3.setField4978(0.0F);
            value1_3.setField4979(false);
            value1_3.setField4980(false);
        } else if (this.field7419 != null && this.operation2642()) {
            if (!(RecoveredType12.operation659(this.field7419) >= this.operation2648()) && RecoveredType338.operation3112(this.field7419, this.operation2641(), field7475)) {
                value1_3.setField4977(0.0F);
                value1_3.setField4978(0.0F);
            }
        }
    };

    private final EventListener<RecoveredType290> field7428 = value1_4 -> {
        this.field7419 = null;
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.player.isAlive()) {
            if (System.currentTimeMillis() < this.field7424) {
                DELUXE_CLIENT.player.setVelocity(Vec3d.ZERO);
            }
            this.operation2650();
            if (!this.field7416.operation3993(field7473) || DELUXE_CLIENT.currentScreen == null) {
                if (this.field7416.operation3993(field7474) && DELUXE_CLIENT.player.isUsingItem()) {
                    ItemStack itemStack2 = DELUXE_CLIENT.player.getActiveItem();
                    if (!itemStack2.isEmpty() && (itemStack2.get(DataComponentTypes.FOOD) != null || itemStack2.get(DataComponentTypes.POTION_CONTENTS) != null)) {
                        return;
                    }
                }
                this.field7419 = this.operation2653();
                if (this.field7419 != null) {
                    RecoveredType338.operation3116(this.field7419, true, true, true);
                    if (RecoveredType338.operation3114(this.field7419, true, true, this.operation2642(), 0L, this.operation2641())) {
                        RecoveredType338.operation3113(this.field7419, null, null, Hand.MAIN_HAND, false);
                    }
                }
            }
        }
    };

    private static final String field7429 = "Радиус удара";

    private static final String field7430 = "На какой дистанции наносить удар.";

    private static final double field7431 = 3.0;

    private static final double field7432 = 3.0;

    private static final double field7433 = 6.0;

    private static final double field7434 = 0.1;

    private static final String field7435 = "Кого атаковать";

    private static final String field7436 = "Каких существ считать целью.";

    private static final String field7437 = "Игроки";

    private static final String field7438 = "Голые";

    private static final String field7439 = "Мобы";

    private static final String field7440 = "Игроки";

    private static final String field7441 = "Голые";

    private static final String field7442 = "Бить через блоки";

    private static final String field7443 = "Разрешить удар сквозь блоки.";

    private static final String field7444 = "Нет";

    private static final String field7445 = "Нет";

    private static final String field7446 = "Обычные";

    private static final String field7447 = "Неполноценные";

    private static final String field7448 = "Не бить если";

    private static final String field7449 = "Условия паузы удара.";

    private static final String field7450 = "Ешь";

    private static final String field7451 = "Открыт инвентарь";

    private static final String field7452 = "Ешь";

    private static final String field7453 = "Открыт инвентарь";

    private static final String field7454 = "Настройки";

    private static final String field7455 = "Дополнительные опции удара.";

    private static final String field7456 = "Умные криты";

    private static final String field7457 = "Кип спринт";

    private static final String field7458 = "Умные криты";

    private static final String field7459 = "Авто-булава";

    private static final String field7460 = "Сама берёт булаву, бьёт смэшем при падении на цель и возвращает прежний предмет.";

    private static final String field7461 = "Умные криты";

    private static final double field7462 = 3.0;

    private static final double field7463 = 3.0;

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final double field7464 = -3.0;

    private static final long field7465 = 200L;

    private static final double field7466 = -3.5;

    private static final double field7467 = 3.5;

    private static final String field7468 = "Нет";

    private static final String field7469 = "Неполноценные";

    private static final String field7470 = "Игроки";

    private static final String field7471 = "Голые";

    private static final String field7472 = "Мобы";

    private static final String field7473 = "Открыт инвентарь";

    private static final String field7474 = "Ешь";

    private static final String field7475 = "Легитный";

    private static final String field7476 = "Кип спринт";

    private static final String TEXT_SPOOKYTIME_2 = "SpookyTime";

    private static final float field7477 = 3.65F;

    private void operation2638() {
        if (this.field7420 && DELUXE_CLIENT.player != null) {
            this.field7420 = false;
            this.field7421 = true;
            if (this.field7422 > 8) {
                RecoveredType121.getInstance().operation1746(this.field7423, this.field7422, 1);
            } else if (this.field7423 != -1) {
                RecoveredType118.operation1676(this.field7423);
            }
            this.field7422 = -1;
            this.field7423 = -1;
        }
    }

    public static TriggerBot getInstance() {
        if (field7412 == null) {
            field7412 = new TriggerBot();
        }
        return field7412;
    }

    private float[] operation2641() {
        return new float[] { (float) this.operation2648(), 0.0F, (float) this.operation2648() };
    }

    public boolean operation2642() {
        return this.field7417.operation3993(field7461);
    }

    private boolean operation2644(LivingEntity entity1, float floatValue2) {
        if (entity1 != DELUXE_CLIENT.player && entity1.age >= 1 && !(entity1 instanceof ArmorStandEntity)) {
            if (DELUXE_CLIENT.player.squaredDistanceTo(entity1) > floatValue2 * floatValue2) {
                return false;
            } else if (this.field7415.operation5067(field7468) && !RecoveredType12.operation655(DELUXE_CLIENT.player.getEyePos(), entity1.getEyePos())) {
                return false;
            } else if (this.field7415.operation5067(field7469) && !RecoveredType12.operation667(DELUXE_CLIENT.player.getEyePos(), entity1.getEyePos())) {
                return false;
            } else {
                if (entity1 instanceof PlayerEntity) {
                    if (RecoveredType191.operation2041(((PlayerEntity) entity1).getGameProfile().name())) {
                        return false;
                    }
                    if (!this.field7414.operation3993(field7470)) {
                        return false;
                    }
                    if (entity1.getArmor() == 0 && !this.field7414.operation3993(field7471)) {
                        return false;
                    }
                } else if (!this.field7414.operation3993(field7472)) {
                    return false;
                }
                return !entity1.isInvulnerable() && entity1.isAlive();
            }
        } else {
            return false;
        }
    }

    private boolean operation2645() {
        if (this.field7420 && !DELUXE_CLIENT.player.isOnGround()) {
            return true;
        } else if (DELUXE_CLIENT.player.isOnGround()) {
            return false;
        } else {
            Vec3d position1 = RecoveredType82.operation3253();
            return position1 == null ? DELUXE_CLIENT.world.isSpaceEmpty(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().stretch(0.0, field7466, 0.0)) : DELUXE_CLIENT.player.getY() + DELUXE_CLIENT.player.getVelocity().y > position1.y && DELUXE_CLIENT.player.getY() - position1.y > field7467;
        }
    }

    public boolean operation2646() {
        return this.operation2654() && DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.isOnGround();
    }

    private double operation2648() {
        return DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) ? field7462 : Math.max(field7463, (double) this.field7413.getValueRestored2128());
    }

    @Generated
    public LivingEntity getField7419() {
        return this.field7419;
    }

    private void operation2650() {
        if (!RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
            if (!this.field7418.isValueRestored1601()) {
                this.operation2638();
            } else {
                if (DELUXE_CLIENT.player.isOnGround() || DELUXE_CLIENT.player.getVelocity().y >= 0.0) {
                    this.field7421 = false;
                }
                if (!this.operation2645()) {
                    this.operation2638();
                } else {
                    int intValue1 = RecoveredType118.operation1688(Items.MACE);
                    int intValue2 = intValue1 != -1 ? intValue1 : RecoveredType118.operation1680(Items.MACE);
                    if (intValue2 != -1 && !this.field7420 && !this.field7421 && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue2))) {
                        this.field7420 = true;
                        if (!DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE)) {
                            if (ServerHelper.getInstance().field12049.operation5074(TEXT_SPOOKYTIME) && !this.operation2646() && !MaceHelper.getInstance().isField16829() && !MaceHelper.getInstance().isField16832() && DELUXE_CLIENT.world.isSpaceEmpty(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().stretch(0.0, field7464, 0.0))) {
                                this.field7424 = System.currentTimeMillis() + field7465;
                            }
                            this.field7423 = RecoveredType118.operation1682();
                            this.field7422 = intValue2;
                            if (intValue2 > 8) {
                                RecoveredType121.getInstance().operation1746(intValue2, RecoveredType118.operation1682(), 1);
                            } else {
                                RecoveredType118.operation1676(intValue2);
                            }
                        }
                    }
                }
            }
        }
    }

    private TriggerBot() {
        this.field7413 = this.addSetting(new RecoveredType2(field7429, field7430, field7431, field7432, field7433, field7434));
        this.field7414 = this.addSetting(new RecoveredType197(field7435, field7436, new String[] { field7437, field7438, field7439 }, field7440, field7441));
        this.field7415 = this.addSetting(new RecoveredType311(field7442, field7443, field7444, field7445, field7446, field7447));
        this.field7416 = this.addSetting(new RecoveredType197(field7448, field7449, new String[] { field7450, field7451 }, field7452, field7453));
        this.field7417 = this.addSetting(new RecoveredType197(field7454, field7455, new String[] { field7456, field7457 }, field7458));
        this.field7418 = this.addSetting(new BooleanSetting(field7459, field7460, false));
        this.field7413.operation2116(() -> ServerHelper.getInstance().isEnabled() && ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME_2) && this.field7413.getValueRestored2128() > field7477);
    }

    public boolean operation2651() {
        return this.operation2646() && MaceItem.shouldDealAdditionalDamage(DELUXE_CLIENT.player);
    }

    private LivingEntity operation2653() {
        LivingEntity entity1_2 = null;
        for (Entity entity3 : DELUXE_CLIENT.world.getEntities()) {
            if (entity3 instanceof LivingEntity entity4 && this.operation2644(entity4, this.field7413.getValueRestored2128()) && RecoveredType338.operation3111(entity4, this.field7413.getValueRestored2128()) && (entity1_2 == null || RecoveredType12.operation659(entity4) < RecoveredType12.operation659(entity1_2))) {
                entity1_2 = entity4;
            }
        }
        return entity1_2;
    }

    @Override
    protected void onDisable() {
        this.field7419 = null;
        this.field7424 = 0L;
        this.operation2638();
    }

    public boolean operation2654() {
        return this.field7418.isValueRestored1601() && this.field7420 || DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE);
    }
}
