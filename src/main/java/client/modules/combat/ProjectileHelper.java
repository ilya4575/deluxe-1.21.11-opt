package client.modules.combat;

import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.events.RecoveredType88;
import client.mixins.MinecraftClientMixin7;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.modules.render.ProjectilePrediction;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType311;
import client.utils.RecoveredType129;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.RecoveredType191;
import client.utils.RecoveredType230;
import client.utils.RecoveredType330;
import java.util.HashMap;
import java.util.LinkedList;
import lombok.Generated;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "ProjectileHelper", description = "Доводит прицел по цели при стрельбе из лука и трезубца.", category = Category.COMBAT)
public final class ProjectileHelper extends Module {

    private static ProjectileHelper field9007;

    public BooleanSetting field9008;

    public RecoveredType197 field9009;

    public RecoveredType311 field9010;

    public BooleanSetting field9011;

    public BooleanSetting field9012;

    private final HashMap<LivingEntity, LinkedList<Vec3d>> field9013 = new HashMap<>();

    private LivingEntity field9014;

    private int field9015;

    private boolean field9016 = true;

    private boolean field9017;

    private float field9018;

    private float field9019;

    private boolean field9020;

    private int field9021;

    private float field9022;

    private float field9023;

    private RecoveredType230 field9024;

    private boolean field9025;

    private boolean field9026;

    private int field9027;

    private boolean field9028;

    private final EventListener<RecoveredType290> field9029 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            boolean flag2 = DELUXE_CLIENT.options.attackKey.isPressed();
            if (this.operation3083() && flag2 && !this.field9017) {
                this.field9016 = !this.field9016;
            }
            this.field9017 = flag2;
            if (!this.operation3083()) {
                this.field9016 = true;
                this.field9014 = null;
                this.field9015 = 0;
                this.field9027 = 0;
                if (this.field9020) {
                    if (!this.field9025) {
                        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field9022);
                        DELUXE_CLIENT.player.setPitch(this.field9023);
                    }
                    this.field9020 = false;
                }
            } else if (!this.field9016) {
                this.field9014 = null;
                this.field9015 = 0;
                this.field9027 = 0;
            } else if (DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof CrossbowItem) {
                this.operation3070();
                if (this.field9014 == null) {
                    this.field9027 = 0;
                } else {
                    this.operation3084(this.field9014);
                    if (this.field9027 != 0) {
                        this.field9027++;
                        RecoveredType330.getInstance().operation3019(RecoveredType129.operation1760(this.operation3065()), new RecoveredType171(field9142, field9143, field9144, field9145), field9146);
                        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = RecoveredType129.operation1760(this.operation3065()).getField15265());
                        DELUXE_CLIENT.player.setPitch(MathHelper.clamp(RecoveredType129.operation1760(this.operation3065()).getField15266(), field9147, field9148));
                        if (DELUXE_CLIENT.interactionManager != null) {
                            this.field9028 = true;
                            ((MinecraftClientMixin7) DELUXE_CLIENT).invokeStartUseItem();
                            this.field9028 = false;
                            if (this.operation3073()) {
                                RecoveredType330.getInstance().operation3030();
                            }
                            this.field9027 = 0;
                        }
                    }
                }
            } else if (!this.field9010.operation5067(field9149)) {
                this.operation3070();
                if (this.field9014 != null) {
                    this.operation3068();
                }
            } else if (!this.field9020) {
                this.operation3070();
                if (this.field9014 != null) {
                    this.operation3084(this.field9014);
                }
            } else if (!this.field9025) {
                if (++this.field9021 >= 2 && DELUXE_CLIENT.interactionManager != null) {
                    this.field9026 = true;
                    DELUXE_CLIENT.interactionManager.stopUsingItem(DELUXE_CLIENT.player);
                    this.field9026 = false;
                    DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field9022);
                    DELUXE_CLIENT.player.setPitch(this.field9023);
                    this.field9020 = false;
                    this.field9014 = null;
                }
            } else {
                RecoveredType330.getInstance().operation3019(this.field9024, new RecoveredType171(field9150, field9151, field9152, field9153), field9154);
                this.field9021++;
                boolean flag3 = Math.abs(MathHelper.wrapDegrees(this.field9024.getField15265() - DELUXE_CLIENT.player.getYaw())) <= 1.0F && Math.abs(this.field9024.getField15266() - DELUXE_CLIENT.player.getPitch()) <= 1.0F;
                if ((flag3 && this.field9021 >= 2 || this.field9021 >= 10) && DELUXE_CLIENT.interactionManager != null) {
                    this.field9026 = true;
                    DELUXE_CLIENT.interactionManager.stopUsingItem(DELUXE_CLIENT.player);
                    this.field9026 = false;
                    if (this.operation3073()) {
                        RecoveredType330.getInstance().operation3030();
                    }
                    this.field9020 = false;
                    this.field9014 = null;
                }
            }
        }
    };

    private final EventListener<RecoveredType88> field9030 = value1_2 -> {
        if (this.isEnabled() && !this.field9026 && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field9008.isValueRestored1601() && this.operation3073() && this.operation3083() && this.field9016) {
            RecoveredType330.getInstance().operation3030();
        }
        if (this.isEnabled() && !this.field9026 && this.field9010.operation5067(field9136) && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (!(DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof CrossbowItem)) {
                if (this.operation3083() && this.field9016) {
                    if (!this.field9020) {
                        this.operation3070();
                        if (this.field9014 == null) {
                            return;
                        }
                        this.field9024 = RecoveredType129.operation1760(this.operation3065());
                        this.field9025 = this.field9011.isValueRestored1601();
                        if (this.field9025) {
                            RecoveredType330.getInstance().operation3019(this.field9024, new RecoveredType171(field9137, field9138, field9139, field9140), field9141);
                        } else {
                            this.field9022 = DELUXE_CLIENT.player.getYaw();
                            this.field9023 = DELUXE_CLIENT.player.getPitch();
                            DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field9024.getField15265());
                            DELUXE_CLIENT.player.setPitch(this.field9024.getField15266());
                        }
                        this.field9020 = true;
                        this.field9021 = 0;
                    }
                    value1_2.setField11298(true);
                }
            }
        }
    };

    private final EventListener<RecoveredType202> field9031 = value1_3 -> {
        if (this.field9012.isValueRestored1601()) {
            this.field9019 = this.field9019 + ((this.operation3083() && this.field9016 && this.field9014 != null ? 1.0F : 0.0F) - this.field9019) * field9134;
            if (!(this.field9019 < field9135)) {
                ;
            }
        }
    };

    private static final String field9032 = "Доводка прицела";

    private static final String field9033 = "Выключи, чтобы модуль только рисовал предикт и не трогал прицел.";

    private static final String field9034 = "Помогать с";

    private static final String field9035 = "Из какого оружия доводить прицел.";

    private static final String field9036 = "Трезубцем";

    private static final String field9037 = "Луком";

    private static final String field9038 = "Арбалетом";

    private static final String field9039 = "Трезубцем";

    private static final String field9040 = "Луком";

    private static final String field9041 = "Арбалетом";

    private static final String field9042 = "Стиль наводки";

    private static final String field9043 = "Снап доворачивает мгновенно в точку, плавная ведёт с разбросом.";

    private static final String field9044 = "Плавная";

    private static final String field9045 = "Плавная";

    private static final String field9046 = "Снап";

    private static final String field9047 = "Клиентская ротация";

    private static final String field9048 = "Снап ведёт камеру ротатором, выкл тихо разворачивает на один тик.";

    private static final String field9049 = "Отображение подсказки";

    private static final String field9050 = "Пишет по центру, как отключить доводку.";

    private static final double field9051 = Double.MAX_VALUE;

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final float field9052 = -90.0F;

    private static final float field9053 = 90.0F;

    private static final float field9054 = 160.0F;

    private static final float field9055 = 160.0F;

    private static final float field9056 = 30.0F;

    private static final float field9057 = 30.0F;

    private static final long field9058 = 2L;

    private static final float field9059 = 8.0F;

    private static final float field9060 = 8.0F;

    private static final float field9061 = 26.0F;

    private static final float field9062 = 0.2F;

    private static final float field9063 = 0.05F;

    private static final float field9064 = 22.0F;

    private static final float field9065 = 0.8F;

    private static final double field9066 = 15.0;

    private static final double field9067 = 0.04;

    private static final double field9068 = 17.2;

    private static final double field9069 = 1.5;

    private static final double field9070 = 0.11;

    private static final double field9071 = 5.8;

    private static final double field9072 = 3.0;

    private static final double field9073 = 0.07;

    private static final double field9074 = 12.3;

    private static final double field9075 = 0.4;

    private static final double field9076 = 15.0;

    private static final double field9077 = 0.03;

    private static final double field9078 = 54.1;

    private static final double field9079 = 0.5;

    private static final float field9080 = -90.0F;

    private static final float field9081 = 90.0F;

    private static final float field9082 = 160.0F;

    private static final float field9083 = 160.0F;

    private static final float field9084 = 30.0F;

    private static final float field9085 = 30.0F;

    private static final long field9086 = 2L;

    private static final double field9087 = 1.0E-4;

    private static final double field9088 = 1.0E-6;

    private static final double field9089 = -1.0;

    private static final double field9090 = 0.5;

    private static final double field9091 = 0.6;

    private static final double field9092 = 0.5;

    private static final double field9093 = 0.5;

    private static final double field9094 = 0.25;

    private static final double field9095 = -0.25;

    private static final double field9096 = 0.25;

    private static final double field9097 = -0.25;

    private static final double field9098 = 0.25;

    private static final double field9099 = -0.25;

    private static final double field9100 = 0.18;

    private static final double field9101 = 0.2;

    private static final double field9102 = 0.18;

    private static final double field9103 = -0.18;

    private static final double field9104 = 0.2;

    private static final double field9105 = 0.18;

    private static final double field9106 = 0.18;

    private static final double field9107 = 0.2;

    private static final double field9108 = -0.18;

    private static final double field9109 = -0.18;

    private static final double field9110 = 0.2;

    private static final double field9111 = -0.18;

    private static final double field9112 = 0.18;

    private static final double field9113 = -0.1;

    private static final double field9114 = 0.18;

    private static final double field9115 = -0.18;

    private static final double field9116 = -0.1;

    private static final double field9117 = 0.18;

    private static final double field9118 = 0.18;

    private static final double field9119 = -0.1;

    private static final double field9120 = -0.18;

    private static final double field9121 = -0.18;

    private static final double field9122 = -0.1;

    private static final double field9123 = -0.18;

    private static final float field9124 = 3.0F;

    private static final double field9125 = 3.15;

    private static final double field9126 = 2.5;

    private static final double field9127 = 0.05;

    private static final double field9128 = 0.05;

    private static final double field9129 = 0.05;

    private static final double field9130 = 2.0;

    private static final double field9131 = -Math.PI / 2;

    private static final double field9132 = Math.PI / 2;

    private static final double field9133 = 4096.0;

    private static final float field9134 = 0.2F;

    private static final float field9135 = 0.01F;

    private static final String field9136 = "Снап";

    private static final float field9137 = 360.0F;

    private static final float field9138 = 360.0F;

    private static final float field9139 = 30.0F;

    private static final float field9140 = 30.0F;

    private static final long field9141 = 2L;

    private static final float field9142 = 360.0F;

    private static final float field9143 = 360.0F;

    private static final float field9144 = 30.0F;

    private static final float field9145 = 30.0F;

    private static final long field9146 = 2L;

    private static final float field9147 = -90.0F;

    private static final float field9148 = 90.0F;

    private static final String field9149 = "Снап";

    private static final float field9150 = 360.0F;

    private static final float field9151 = 360.0F;

    private static final float field9152 = 30.0F;

    private static final float field9153 = 30.0F;

    private static final long field9154 = 2L;

    private static final String field9155 = "Снап";

    public static ProjectileHelper getInstance() {
        if (field9007 == null) {
            field9007 = new ProjectileHelper();
        }
        return field9007;
    }

    private Vec3d operation3065() {
        ItemStack itemStack1_3 = DELUXE_CLIENT.player.getMainHandStack();
        double doubleValue2_2 = this.operation3076(itemStack1_3);
        double doubleValue4_2 = this.operation3081(itemStack1_3);
        if (!(doubleValue2_2 <= 0.0) && !(doubleValue4_2 <= 0.0)) {
            int intValue6 = DELUXE_CLIENT.player.isUsingItem() ? 1 : 0;
            Vec3d position7 = DELUXE_CLIENT.player.getVelocity();
            Vec3d position8 = DELUXE_CLIENT.player.getCameraPosVec(1.0F).add(position7.multiply(intValue6));
            Vec3d position9 = itemStack1_3.getItem() instanceof CrossbowItem ? Vec3d.ZERO : this.operation3084(this.field9014);
            Box value10 = this.field9014.getBoundingBox().offset(position9.multiply(intValue6));
            Vec3d position11 = this.operation3072(position8, value10, this.field9014);
            ProjectileHelper.NestedType628 value12 = null;
            for (int index13 = 0; index13 < 4; index13++) {
                Vec3d position14 = position11.subtract(position8);
                if (value12 != null) {
                    position14 = position14.subtract(position7.multiply(value12.flightTicks()));
                }
                value12 = this.operation3080(position14, doubleValue2_2, doubleValue4_2);
                if (value12 == null) {
                    break;
                }
                Vec3d position15 = this.operation3072(position8, value10.offset(position9.multiply(value12.flightTicks())), this.field9014);
                if (position15.squaredDistanceTo(position11) <= field9087) {
                    position11 = position15;
                    break;
                }
                position11 = position15;
            }
            if (value12 != null) {
                ProjectileHelper.NestedType628 value16 = this.operation3080(position11.subtract(position8), doubleValue2_2, doubleValue4_2);
                if (value16 != null) {
                    value12 = value16;
                }
            }
            if (value12 == null) {
                Vec3d position17 = position11.subtract(position8);
                return position17.lengthSquared() > field9088 ? position17.normalize() : new Vec3d(0.0, field9089, 0.0);
            } else {
                return value12.launchDir();
            }
        } else {
            return this.field9014.getBoundingBox().getCenter().subtract(DELUXE_CLIENT.player.getCameraPosVec(1.0F)).normalize();
        }
    }

    @Generated
    public LivingEntity getField9014() {
        return this.field9014;
    }

    private boolean operation3067(Vec3d position1, Vec3d position2) {
        return DELUXE_CLIENT.world == null ? false : DELUXE_CLIENT.world.raycast(new RaycastContext(position1, position2, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player)).getType() == Type.BLOCK;
    }

    private void operation3068() {
        Vec3d position1_4 = this.operation3065();
        RecoveredType230 value2_2 = RecoveredType129.operation1760(position1_4);
        float floatValue3 = value2_2.getField15265();
        float floatValue4 = value2_2.getField15266();
        if (this.operation3073()) {
            RecoveredType330.getInstance().operation3019(new RecoveredType230(floatValue3, MathHelper.clamp(floatValue4, field9052, field9053)), new RecoveredType171(field9054, field9055, field9056, field9057), field9058);
        } else {
            float floatValue5 = DELUXE_CLIENT.player.age + DELUXE_CLIENT.getRenderTickCounter().getTickProgress(true);
            float floatValue6 = Math.abs(MathHelper.wrapDegrees(floatValue3 - DELUXE_CLIENT.player.getYaw()));
            float floatValue7 = Math.abs(MathHelper.wrapDegrees(floatValue4 - DELUXE_CLIENT.player.getPitch()));
            float floatValue8 = (float) Math.hypot(floatValue6, floatValue7);
            float floatValue9 = MathHelper.clamp(floatValue8 <= field9059 ? 0.0F : (floatValue8 - field9060) / field9061, 0.0F, 1.0F);
            this.field9018 = MathHelper.clamp(MathHelper.lerp(field9062, this.field9018, floatValue9), field9063, field9064);
            float floatValue10 = MathHelper.clamp(DELUXE_CLIENT.player.getItemUseTimeLeft(), 1, 6);
            float floatValue11 = (float) (Math.sin(floatValue5 * field9065) * field9066 + Math.sin(floatValue5 * field9067 + field9068) * field9069 + Math.sin(floatValue5 * field9070 + field9071) * field9072 + Math.sin(floatValue5 * field9073 + field9074) * 1.0) / floatValue10 * this.field9018;
            float floatValue12 = (float) (Math.sin(floatValue5 * field9075) * field9076 + Math.sin(floatValue5 * field9077 + field9078) * field9079) / MathHelper.clamp(DELUXE_CLIENT.player.getItemUseTimeLeft(), 1, 10) * this.field9018;
            RecoveredType330.getInstance().operation3019(new RecoveredType230(floatValue3 + floatValue11, MathHelper.clamp(floatValue4 + floatValue12, field9080, field9081)), new RecoveredType171(field9082, field9083, field9084, field9085), field9086);
        }
    }

    private void operation3070() {
        AbstractClientPlayerEntity player1 = null;
        double doubleValue2_3 = field9051;
        for (AbstractClientPlayerEntity player5 : DELUXE_CLIENT.world.getPlayers()) {
            if (player5 != DELUXE_CLIENT.player && !RecoveredType191.operation2041(player5.getNameForScoreboard())) {
                double doubleValue6 = this.operation3079(player5) * DELUXE_CLIENT.player.distanceTo(player5);
                if (doubleValue6 < doubleValue2_3) {
                    doubleValue2_3 = doubleValue6;
                    player1 = player5;
                }
            }
        }
        if (this.field9014 == null) {
            this.field9014 = player1;
            this.field9015 = 0;
        } else if (player1 != null && player1 != this.field9014 && ++this.field9015 >= 3) {
            this.field9014 = player1;
            this.field9015 = 0;
        } else if (player1 == this.field9014) {
            this.field9015 = 0;
        }
    }

    private Vec3d operation3072(Vec3d position1_2, Box value2, LivingEntity entity3) {
        Vec3d position4 = value2.getCenter();
        Vec3d position5 = entity3.getRotationVec(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(true));
        double doubleValue6_2 = Math.min(value2.getLengthX(), value2.getLengthZ()) * field9090;
        Vec3d position8_2 = new Vec3d(MathHelper.clamp(position4.x + position5.x * doubleValue6_2, value2.minX, value2.maxX), MathHelper.clamp(position4.y + position5.y * doubleValue6_2, value2.minY, value2.maxY), MathHelper.clamp(position4.z + position5.z * doubleValue6_2, value2.minZ, value2.maxZ));
        if (!this.operation3067(position1_2, position8_2)) {
            return position8_2;
        } else if (!this.operation3067(position1_2, position4)) {
            return position4;
        } else {
            double doubleValue9 = doubleValue6_2 * field9091;
            Vec3d[] position11_2 = new Vec3d[] { position5.multiply(doubleValue9), position5.multiply(doubleValue9 * field9092), position5.multiply(-doubleValue9 * field9093) };
            for (Vec3d position15_2 : position11_2) {
                Vec3d position16 = position4.add(position15_2.x, position15_2.y, position15_2.z);
                if (value2.contains(position16) && !this.operation3067(position1_2, position16)) {
                    return position16;
                }
            }
            Vec3d[] position18 = new Vec3d[] { new Vec3d(0.0, field9094, 0.0), new Vec3d(0.0, field9095, 0.0), new Vec3d(field9096, 0.0, 0.0), new Vec3d(field9097, 0.0, 0.0), new Vec3d(0.0, 0.0, field9098), new Vec3d(0.0, 0.0, field9099), new Vec3d(field9100, field9101, field9102), new Vec3d(field9103, field9104, field9105), new Vec3d(field9106, field9107, field9108), new Vec3d(field9109, field9110, field9111), new Vec3d(field9112, field9113, field9114), new Vec3d(field9115, field9116, field9117), new Vec3d(field9118, field9119, field9120), new Vec3d(field9121, field9122, field9123) };
            for (Vec3d position22 : position18) {
                Vec3d position17_2 = position4.add(value2.getLengthX() * position22.x, value2.getLengthY() * position22.y, value2.getLengthZ() * position22.z);
                if (value2.contains(position17_2) && !this.operation3067(position1_2, position17_2)) {
                    return position17_2;
                }
            }
            return position8_2;
        }
    }

    public boolean operation3073() {
        return ServerHelper.getInstance().isEnabled() && ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME);
    }

    @Override
    protected void onDisable() {
        ProjectilePrediction.getInstance().setEnabledSilently(false);
        if (this.field9020 && !this.field9025 && DELUXE_CLIENT.player != null) {
            DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field9022);
            DELUXE_CLIENT.player.setPitch(this.field9023);
        }
        this.field9014 = null;
        this.field9015 = 0;
        this.field9016 = true;
        this.field9027 = 0;
        this.field9020 = false;
        this.field9021 = 0;
        this.field9026 = false;
        this.field9018 = 0.0F;
        this.field9019 = 0.0F;
        this.field9013.clear();
    }

    public boolean operation3075() {
        return false;
    }

    private double operation3076(ItemStack itemStack1) {
        if (itemStack1.isEmpty()) {
            return 0.0;
        } else if (itemStack1.getItem() == Items.BOW && DELUXE_CLIENT.player.isUsingItem()) {
            return field9124 * BowItem.getPullProgress(DELUXE_CLIENT.player.getItemUseTime());
        } else if (itemStack1.getItem() instanceof CrossbowItem) {
            return CrossbowItem.isCharged(itemStack1) ? field9125 : 0.0;
        } else {
            return itemStack1.getItem() instanceof TridentItem && DELUXE_CLIENT.player.isUsingItem() ? field9126 : 0.0;
        }
    }

    private double operation3079(LivingEntity entity1) {
        Vec3d position2_2 = new Vec3d(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getY() + DELUXE_CLIENT.player.getStandingEyeHeight(), DELUXE_CLIENT.player.getZ());
        Box value3 = entity1.getBoundingBox();
        Vec3d position4_2 = new Vec3d(Math.max(value3.minX, Math.min(position2_2.x, value3.maxX)), Math.max(value3.minY, Math.min(position2_2.y, value3.maxY)), Math.max(value3.minZ, Math.min(position2_2.z, value3.maxZ)));
        Vec3d position5_2 = new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).operation4552();
        return Math.toDegrees(Math.acos(position5_2.dotProduct(position4_2.subtract(position2_2).normalize())));
    }

    private ProjectileHelper.NestedType628 operation3080(Vec3d position1_3, double doubleValue2, double doubleValue4) {
        double doubleValue6_3 = Math.hypot(position1_3.x, position1_3.z);
        double doubleValue8 = position1_3.y;
        double doubleValue10 = doubleValue2 * doubleValue2;
        double doubleValue12 = doubleValue10 * doubleValue10 - doubleValue4 * (doubleValue4 * doubleValue6_3 * doubleValue6_3 + field9130 * doubleValue8 * doubleValue10);
        if (doubleValue12 < 0.0) {
            return null;
        } else {
            double doubleValue14 = Math.sqrt(doubleValue12);
            double doubleValue16 = (doubleValue10 - doubleValue14) / (doubleValue4 * doubleValue6_3);
            double doubleValue18 = (doubleValue10 + doubleValue14) / (doubleValue4 * doubleValue6_3);
            double doubleValue20 = !Double.isNaN(doubleValue16) && !Double.isInfinite(doubleValue16) ? doubleValue16 : doubleValue18;
            if (!Double.isNaN(doubleValue20) && !Double.isInfinite(doubleValue20)) {
                double doubleValue22 = Math.atan(doubleValue20);
                if (doubleValue22 < field9131 || doubleValue22 > field9132) {
                    doubleValue22 = Math.atan(doubleValue18);
                }
                double doubleValue24 = doubleValue6_3 / (doubleValue2 * Math.cos(doubleValue22));
                return !Double.isNaN(doubleValue24) && !Double.isInfinite(doubleValue24) && !(doubleValue24 <= 0.0) ? new ProjectileHelper.NestedType628(new Vec3d(position1_3.x, doubleValue6_3 * Math.tan(doubleValue22), position1_3.z).normalize(), doubleValue24) : null;
            } else {
                return null;
            }
        }
    }

    private double operation3081(ItemStack itemStack1_2) {
        if (itemStack1_2.isEmpty()) {
            return 0.0;
        } else if (itemStack1_2.getItem() == Items.BOW) {
            return field9127;
        } else if (itemStack1_2.getItem() instanceof CrossbowItem) {
            return field9128;
        } else {
            return itemStack1_2.getItem() instanceof TridentItem ? field9129 : 0.0;
        }
    }

    @Override
    protected void onEnable() {
        ProjectilePrediction.getInstance().setEnabledSilently(true);
    }

    private boolean operation3083() {
        return false;
    }

    private Vec3d operation3084(LivingEntity entity1_2) {
        this.field9013.keySet().removeIf(value1x -> value1x.isRemoved() || value1x != entity1_2 && value1x.squaredDistanceTo(entity1_2) > field9133);
        LinkedList list2 = this.field9013.computeIfAbsent(entity1_2, value0 -> new LinkedList<>());
        if (list2.size() >= 5) {
            list2.pollFirst();
        }
        list2.add(entity1_2.getEntityPos());
        if (list2.size() < 2) {
            return Vec3d.ZERO;
        } else {
            Vec3d position3 = Vec3d.ZERO;
            for (int index4 = 1; index4 < list2.size(); index4++) {
                Vec3d position5_3 = ((Vec3d) list2.get(index4)).subtract((Vec3d) list2.get(index4 - 1));
                position3 = position3.add(position5_3.x, 0.0, position5_3.z);
            }
            return position3.multiply(1.0 / (list2.size() - 1));
        }
    }

    private ProjectileHelper() {
        this.field9008 = this.addSetting(new BooleanSetting(field9032, field9033, true));
        this.field9009 = this.addSetting(new RecoveredType197(field9034, field9035, new String[] { field9036, field9037, field9038 }, field9039, field9040, field9041));
        this.field9009.operation3277(() -> this.field9008.isValueRestored1601());
        this.field9010 = this.addSetting(new RecoveredType311(field9042, field9043, field9044, field9045, field9046));
        this.field9010.operation3277(() -> this.field9008.isValueRestored1601());
        this.field9011 = this.addSetting(new BooleanSetting(field9047, field9048, true).operation3277(() -> this.field9008.isValueRestored1601() && this.field9010.operation5067(field9155)));
        this.field9012 = this.addSetting(new BooleanSetting(field9049, field9050, false));
    }

    private record NestedType628(Vec3d launchDir, double flightTicks) {
    }
}
