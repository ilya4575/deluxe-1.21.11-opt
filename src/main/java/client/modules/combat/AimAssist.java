package client.modules.combat;

import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.utils.RecoveredType12;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType338;
import client.utils.RecoveredType51;
import client.utils.RecoveredType66;
import java.util.ArrayList;
import java.util.Comparator;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "AimAssist", description = "Ведёт прицел к цели в пределах FOV, на входе в снап-FOV кидает его в цель резким рывком и бьёт.", category = Category.COMBAT)
public final class AimAssist extends Module {

    private static AimAssist field6085;

    public RecoveredType311 field6086;

    public RecoveredType2 field6087;

    public RecoveredType2 field6088;

    public RecoveredType2 field6089;

    public RecoveredType2 field6090;

    public RecoveredType2 field6091;

    public RecoveredType2 field6092;

    public RecoveredType2 field6093;

    public BooleanSetting field6094;

    public BooleanSetting field6095;

    public RecoveredType197 field6096;

    public RecoveredType311 field6097;

    public RecoveredType311 field6098;

    private LivingEntity field6099;

    private float field6100;

    private float field6101;

    private float field6102;

    private float field6103;

    private boolean field6104 = true;

    private long field6105;

    private final EventListener<RecoveredType162> field6106 = value1 -> {
        if (this.field6099 != null && this.operation2218()) {
            if (!(RecoveredType12.operation659(this.field6099) >= this.field6088.getValueRestored2128()) && RecoveredType338.operation3112(this.field6099, new float[] { this.field6088.getValueRestored2128(), 0.0F, this.field6088.getValueRestored2128() }, field6209)) {
                value1.setField4977(0.0F);
                value1.setField4978(0.0F);
            }
        }
    };

    private final EventListener<RecoveredType290> field6107 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.player.isAlive()) {
            if (this.field6094.isValueRestored1601() && this.field6099 != null && this.operation2212(this.field6099) <= this.field6092.getValueRestored2128() && RecoveredType338.operation3114(this.field6099, true, true, this.operation2218(), 0L, new float[] { this.field6088.getValueRestored2128(), 0.0F, this.field6088.getValueRestored2128() })) {
                RecoveredType338.operation3113(this.field6099, null, null, Hand.MAIN_HAND, false);
            }
            if (this.field6099 == null || !this.operation2227(this.field6099)) {
                ArrayList list2 = new ArrayList();
                for (Entity entity4 : DELUXE_CLIENT.world.getEntities()) {
                    if (entity4 instanceof LivingEntity entity5 && this.operation2227(entity5)) {
                        list2.add(entity5);
                    }
                }
                if (!list2.isEmpty()) {
                    list2.sort(this.field6097.operation5067(field6206) ? Comparator.<LivingEntity>comparingDouble(value0 -> -value0.getArmor()).thenComparingDouble(value1x -> this.operation2212(value1x)).thenComparingDouble(value0_2 -> RecoveredType12.operation659(value0_2)).thenComparingDouble(value0_3 -> RecoveredType12.operation673(value0_3)) : (this.field6097.operation5067(field6207) ? Comparator.<LivingEntity>comparingDouble(value0_4 -> RecoveredType12.operation659(value0_4)).thenComparingDouble(value0_5 -> RecoveredType12.operation673(value0_5)) : (this.field6097.operation5067(field6208) ? Comparator.<LivingEntity>comparingDouble(value0_6 -> RecoveredType12.operation673(value0_6)).thenComparingDouble(value0_7 -> RecoveredType12.operation659(value0_7)) : Comparator.<LivingEntity>comparingDouble(value1x_2 -> this.operation2212(value1x_2)).thenComparingDouble(value0_8 -> RecoveredType12.operation659(value0_8)).thenComparingDouble(value0_9 -> RecoveredType12.operation673(value0_9)).thenComparingDouble(value0_10 -> -value0_10.getArmor()))));
                    this.field6099 = (LivingEntity) list2.get(0);
                } else {
                    this.field6099 = null;
                }
                this.field6100 = this.field6101 = 0.0F;
                this.field6102 = this.field6103 = 0.0F;
                this.field6104 = true;
            }
        } else {
            this.field6099 = null;
        }
    };

    private static final String field6108 = "Тип доводки";

    private static final String field6109 = "Скорость ведёт прицел сама, Мышь доворачивает только пока ты крутишь мышкой.";

    private static final String field6110 = "Скорость";

    private static final String field6111 = "Скорость";

    private static final String field6112 = "Мышь";

    private static final String TEXT_FOV = "FOV";

    private static final String field6113 = "Максимальный угол от прицела до цели, за которым доводки нет.";

    private static final double field6114 = 45.0;

    private static final double field6115 = 5.0;

    private static final double field6116 = 180.0;

    private static final String field6117 = "Радиус";

    private static final String field6118 = "На какой дистанции держать цель.";

    private static final double field6119 = 4.0;

    private static final double field6120 = 8.0;

    private static final double field6121 = 0.1;

    private static final String field6122 = "Скорость по горизонтали";

    private static final String field6123 = "Сколько градусов за тик выбирать по яву.";

    private static final double field6124 = 9.0;

    private static final double field6125 = 0.5;

    private static final double field6126 = 40.0;

    private static final double field6127 = 0.5;

    private static final String field6128 = "Скорость по вертикали";

    private static final String field6129 = "Сколько градусов за тик выбирать по питчу.";

    private static final double field6130 = 6.0;

    private static final double field6131 = 40.0;

    private static final double field6132 = 0.5;

    private static final String field6133 = "Сила доводки";

    private static final String field6134 = "Какую долю нужного доворота отрабатывать: в Скорость тянет прицел мягче или резче, в Мышь масштабирует твоё движение мышкой.";

    private static final double field6135 = 100.0;

    private static final double field6136 = 10.0;

    private static final double field6137 = 300.0;

    private static final double field6138 = 5.0;

    private static final String field6139 = "Радиус удара";

    private static final String field6140 = "Внутри этого угла от прицела цель считается взятой и по ней идёт удар.";

    private static final double field6141 = 15.0;

    private static final double field6142 = 90.0;

    private static final String field6143 = "Плавность снапа";

    private static final String field6144 = "За сколько миллисекунд рывок дотягивает прицел до хитбокса. 0 — мгновенный бросок.";

    private static final double field6145 = 60.0;

    private static final double field6146 = 300.0;

    private static final double field6147 = 5.0;

    private static final String field6148 = "Бить по цели";

    private static final String field6149 = "Бить цель по готовности кулдауна, когда она внутри радиуса удара.";

    private static final String field6150 = "Умные криты";

    private static final String field6151 = "Ждать момент крита и гасить спринт перед ударом, а не бить по готовности кулдауна.";

    private static final String field6152 = "Кого доводить";

    private static final String field6153 = "Каких существ считать целью.";

    private static final String field6154 = "Игроки";

    private static final String field6155 = "Голые";

    private static final String field6156 = "Мобы";

    private static final String field6157 = "Игроки";

    private static final String field6158 = "Голые";

    private static final String field6159 = "Сортировка целей";

    private static final String field6160 = "По какому признаку выбирать цель из подходящих.";

    private static final String field6161 = "Наводка";

    private static final String field6162 = "Наводка";

    private static final String field6163 = "Адаптивный";

    private static final String field6164 = "Дистанция";

    private static final String field6165 = "Здоровье";

    private static final String field6166 = "Доводить через блоки";

    private static final String field6167 = "Разрешить наведение сквозь блоки.";

    private static final String field6168 = "Нет";

    private static final String field6169 = "Нет";

    private static final String field6170 = "Обычные";

    private static final String field6171 = "Неполноценные";

    private static final float field6172 = 100.0F;

    private static final float field6173 = 50.0F;

    private static final double field6174 = 0.25;

    private static final double field6175 = 0.2;

    private static final double field6176 = 0.25;

    private static final float field6177 = 0.25F;

    private static final String field6178 = "Мышь";

    private static final double field6179 = 0.15;

    private static final double field6180 = 0.15;

    private static final float field6181 = 100.0F;

    private static final float field6182 = 0.6F;

    private static final float field6183 = 0.6F;

    private static final float field6184 = 100.0F;

    private static final float field6185 = 0.4F;

    private static final float field6186 = 0.4F;

    private static final float field6187 = -90.0F;

    private static final float field6188 = 90.0F;

    private static final float field6189 = -90.0F;

    private static final float field6190 = 90.0F;

    private static final double field6191 = 1.6;

    private static final double field6192 = 1.6;

    private static final double field6193 = 2.0;

    private static final float field6194 = 2.70158F;

    private static final float field6195 = 1.70158F;

    private static final float field6196 = 0.5F;

    private static final float field6197 = 8.0F;

    private static final float field6198 = 8.0F;

    private static final float field6199 = 29.0F;

    private static final float field6200 = 50.0F;

    private static final String field6201 = "Нет";

    private static final String field6202 = "Неполноценные";

    private static final String field6203 = "Игроки";

    private static final String field6204 = "Голые";

    private static final String field6205 = "Мобы";

    private static final String field6206 = "Адаптивный";

    private static final String field6207 = "Дистанция";

    private static final String field6208 = "Здоровье";

    private static final String field6209 = "Легитный";

    private static final String field6210 = "Скорость";

    private static final String field6211 = "Скорость";

    private double operation2212(LivingEntity entity1) {
        return Math.hypot(MathHelper.wrapDegrees(RecoveredType12.operation670(entity1.getEyePos(), DELUXE_CLIENT.player.getEyePos())[0] - DELUXE_CLIENT.player.getYaw()), RecoveredType12.operation670(entity1.getEyePos(), DELUXE_CLIENT.player.getEyePos())[1] - DELUXE_CLIENT.player.getPitch());
    }

    private float operation2217() {
        float floatValue1 = DELUXE_CLIENT.player.getAttackCooldownProgress(1.0F);
        double doubleValue2 = DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
        if (doubleValue2 > field6191) {
            floatValue1 *= (float) (field6192 / doubleValue2);
        }
        float floatValue4;
        if (doubleValue2 < field6193) {
            floatValue4 = field6194 * floatValue1 * floatValue1 * floatValue1 - field6195 * floatValue1 * floatValue1;
        } else if (floatValue1 < field6196) {
            floatValue4 = field6197 * floatValue1 * floatValue1 * floatValue1 * floatValue1;
        } else {
            floatValue4 = 1.0F - field6198 * (floatValue1 - 1.0F) * (floatValue1 - 1.0F) * (floatValue1 - 1.0F) * (floatValue1 - 1.0F);
        }
        return (1.0F + field6199 * floatValue4) / field6200;
    }

    public boolean operation2218() {
        return this.field6094.isValueRestored1601() && this.field6095.isValueRestored1601();
    }

    public static AimAssist getInstance() {
        if (field6085 == null) {
            field6085 = new AimAssist();
        }
        return field6085;
    }

    private AimAssist() {
        this.field6086 = this.addSetting(new RecoveredType311(field6108, field6109, field6110, field6111, field6112));
        this.field6087 = this.addSetting(new RecoveredType2(TEXT_FOV, field6113, field6114, field6115, field6116, 1.0));
        this.field6088 = this.addSetting(new RecoveredType2(field6117, field6118, field6119, 1.0, field6120, field6121));
        this.field6089 = this.addSetting(new RecoveredType2(field6122, field6123, field6124, field6125, field6126, field6127));
        this.field6090 = this.addSetting(new RecoveredType2(field6128, field6129, field6130, 0.0, field6131, field6132));
        this.field6091 = this.addSetting(new RecoveredType2(field6133, field6134, field6135, field6136, field6137, field6138));
        this.field6092 = this.addSetting(new RecoveredType2(field6139, field6140, field6141, 0.0, field6142, 1.0));
        this.field6093 = this.addSetting(new RecoveredType2(field6143, field6144, field6145, 0.0, field6146, field6147));
        this.field6093.operation3277(() -> false);
        this.field6094 = this.addSetting(new BooleanSetting(field6148, field6149, true));
        this.field6095 = this.addSetting(new BooleanSetting(field6150, field6151, true));
        this.field6095.operation3277(() -> this.field6094.isValueRestored1601());
        this.field6096 = this.addSetting(new RecoveredType197(field6152, field6153, new String[] { field6154, field6155, field6156 }, field6157, field6158));
        this.field6097 = this.addSetting(new RecoveredType311(field6159, field6160, field6161, field6162, field6163, field6164, field6165));
        this.field6098 = this.addSetting(new RecoveredType311(field6166, field6167, field6168, field6169, field6170, field6171));
        this.field6089.operation3277(() -> this.field6086.operation5067(field6211));
        this.field6090.operation3277(() -> this.field6086.operation5067(field6210));
    }

    public void operation2223(double doubleValue1, double doubleValue3) {
        if (this.isEnabled() && this.field6099 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            float floatValue5 = Math.max(1.0F, Math.min((float) (System.currentTimeMillis() - this.field6105), field6172)) / field6173;
            this.field6105 = System.currentTimeMillis();
            Vec3d position6 = DELUXE_CLIENT.player.getEyePos();
            Box value7 = this.field6099.getBoundingBox().contract(this.field6099.getWidth() * field6174, this.field6099.getHeight() * field6175, this.field6099.getWidth() * field6176);
            Vec3d position8 = position6.add(RecoveredType12.operation671(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).multiply(position6.distanceTo(value7.getCenter())));
            float[] floatValue9 = RecoveredType12.operation670(new Vec3d(MathHelper.clamp(position8.x, value7.minX, value7.maxX), MathHelper.clamp(position8.y, value7.minY, value7.maxY), MathHelper.clamp(position8.z, value7.minZ, value7.maxZ)), position6);
            float floatValue10 = MathHelper.wrapDegrees(floatValue9[0] - DELUXE_CLIENT.player.getYaw());
            float floatValue11 = floatValue9[1] - DELUXE_CLIENT.player.getPitch();
            if (Math.hypot(floatValue10, floatValue11) > this.field6092.getValueRestored2128()) {
                this.field6104 = true;
            }
            if (RecoveredType12.operation660(this.field6099, this.field6088.getValueRestored2128(), DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch())) {
                this.field6104 = false;
            }
            float floatValue12 = RecoveredType51.operation1090((this.field6087.getValueRestored2128() - (float) Math.hypot(floatValue10, floatValue11)) / Math.max(1.0F, this.field6087.getValueRestored2128() * field6177));
            if (!(floatValue12 <= 0.0F)) {
                if (this.field6086.operation5067(field6178)) {
                    float floatValue13 = (float) Math.hypot(doubleValue1 * field6179, doubleValue3 * field6180);
                    float floatValue14 = floatValue13 * this.operation2217() * (this.field6091.getValueRestored2128() / field6181) * floatValue12;
                    this.field6102 = this.field6102 + MathHelper.clamp(floatValue10, -floatValue14, floatValue14);
                    this.field6103 = this.field6103 + MathHelper.clamp(floatValue11, -floatValue14 * field6182, floatValue14 * field6183);
                } else {
                    float floatValue16 = this.field6091.getValueRestored2128() / field6184;
                    float floatValue18 = MathHelper.clamp(floatValue10 * floatValue16, -this.field6089.getValueRestored2128(), this.field6089.getValueRestored2128()) * floatValue12;
                    float floatValue15 = MathHelper.clamp(floatValue11 * floatValue16, -this.field6090.getValueRestored2128(), this.field6090.getValueRestored2128()) * floatValue12;
                    this.field6100 = this.field6100 + (floatValue18 - this.field6100) * RecoveredType51.operation1090(field6185 * floatValue5);
                    this.field6101 = this.field6101 + (floatValue15 - this.field6101) * RecoveredType51.operation1090(field6186 * floatValue5);
                    this.field6102 = this.field6102 + MathHelper.clamp(this.field6100 * floatValue5, -Math.abs(floatValue10), Math.abs(floatValue10));
                    this.field6103 = this.field6103 + MathHelper.clamp(this.field6101 * floatValue5, -Math.abs(floatValue11), Math.abs(floatValue11));
                }
                float floatValue17 = RecoveredType66.operation3189(this.field6102);
                float floatValue19 = RecoveredType66.operation3189(this.field6103);
                this.field6102 -= floatValue17;
                this.field6103 -= floatValue19;
                DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.getYaw() + floatValue17);
                DELUXE_CLIENT.player.setPitch(MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + floatValue19, field6187, field6188));
                DELUXE_CLIENT.player.lastYaw += floatValue17;
                DELUXE_CLIENT.player.lastPitch = MathHelper.clamp(DELUXE_CLIENT.player.lastPitch + floatValue19, field6189, field6190);
            }
        }
    }

    @Override
    protected void onDisable() {
        this.field6099 = null;
        this.field6100 = this.field6101 = 0.0F;
        this.field6102 = this.field6103 = 0.0F;
        this.field6104 = true;
    }

    private boolean operation2227(LivingEntity entity1_2) {
        if (entity1_2 != DELUXE_CLIENT.player && entity1_2.age >= 1 && !(entity1_2 instanceof ArmorStandEntity)) {
            if (RecoveredType12.operation659(entity1_2) > this.field6088.getValueRestored2128()) {
                return false;
            } else if (this.operation2212(entity1_2) > this.field6087.getValueRestored2128()) {
                return false;
            } else if (this.field6098.operation5067(field6201) && !RecoveredType12.operation655(DELUXE_CLIENT.player.getEyePos(), entity1_2.getEyePos())) {
                return false;
            } else if (this.field6098.operation5067(field6202) && !RecoveredType12.operation667(DELUXE_CLIENT.player.getEyePos(), entity1_2.getEyePos())) {
                return false;
            } else {
                if (entity1_2 instanceof PlayerEntity) {
                    if (RecoveredType191.operation2041(((PlayerEntity) entity1_2).getGameProfile().name())) {
                        return false;
                    }
                    if (!this.field6096.operation3993(field6203)) {
                        return false;
                    }
                    if (entity1_2.getArmor() == 0 && !this.field6096.operation3993(field6204)) {
                        return false;
                    }
                } else if (!this.field6096.operation3993(field6205)) {
                    return false;
                }
                return !entity1_2.isInvulnerable() && entity1_2.isAlive();
            }
        } else {
            return false;
        }
    }

    @Generated
    public LivingEntity getField6099() {
        return this.field6099;
    }
}
