package client.modules.combat;

import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.events.RecoveredType339;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.settings.RecoveredType311;
import client.utils.RecoveredType106;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType121;
import client.utils.RecoveredType122;
import client.utils.EventListener;
import client.utils.RecoveredType132;
import client.utils.RecoveredType171;
import client.utils.RecoveredType191;
import client.utils.RecoveredType217;
import client.utils.RecoveredType226;
import client.utils.RecoveredType230;
import client.utils.RecoveredType309;
import client.utils.RecoveredType312;
import client.utils.RecoveredType33;
import client.utils.RecoveredType330;
import client.utils.RecoveredType338;
import client.utils.RecoveredType42;
import client.utils.RecoveredType80;
import client.utils.RecoveredType82;
import client.utils.RecoveredType89;
import client.utils.RecoveredType92;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.network.PlayerListEntry;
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
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "AttackAura", description = "Автоатака по ближайшей цели с человечными ротациями.", category = Category.COMBAT)
public final class AttackAura extends Module {

    private static AttackAura field8658;

    public RecoveredType311 field8659;

    public RecoveredType2 field8660;

    public RecoveredType2 field8661;

    public RecoveredType197 field8662;

    public RecoveredType311 field8663;

    public RecoveredType311 field8664;

    public RecoveredType311 field8665;

    public RecoveredType311 field8666;

    public RecoveredType197 field8667;

    public RecoveredType197 field8668;

    public BooleanSetting field8669;

    public BooleanSetting field8670;

    public RecoveredType213 field8671;

    private final RecoveredType106 field8672 = new RecoveredType106();

    private final RecoveredType309 field8673 = new RecoveredType309();

    private final RecoveredType132 field8674 = new RecoveredType132();

    private final RecoveredType312 field8675 = new RecoveredType312();

    private final RecoveredType217 field8676 = new RecoveredType217();

    private final RecoveredType42 field8677 = new RecoveredType42();

    private final RecoveredType89 field8678 = new RecoveredType89();

    private final RecoveredType92 field8679 = new RecoveredType92();

    private static final Pattern field8680 = Pattern.compile(AttackAura.field8835);

    private static final Pattern field8681 = Pattern.compile(AttackAura.field8836);

    private static final Pattern field8682 = Pattern.compile(AttackAura.field8837);

    private static final Pattern field8683 = Pattern.compile(AttackAura.field8838);

    private static final Pattern field8684 = Pattern.compile(AttackAura.field8839);

    private LivingEntity field8685;

    public int field8686;

    private boolean field8687;

    private boolean field8688;

    private LivingEntity field8689;

    private LivingEntity field8690;

    private int field8691 = -1;

    private int field8692 = -1;

    private int field8693;

    private boolean field8694;

    private long field8695;

    private final EventListener<RecoveredType290> field8696 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (!DELUXE_CLIENT.player.isAlive()) {
                this.toggle();
            } else {
                if (System.currentTimeMillis() < this.field8695) {
                    DELUXE_CLIENT.player.setVelocity(Vec3d.ZERO);
                }
                RecoveredType82.operation3242();
                this.operation2987();
                if (MaceHelper.getInstance().isField16832() && MaceHelper.getInstance().field16819.isValueRestored1601() && this.field8690 != null && this.field8690.isAlive() && !this.field8690.isRemoved()) {
                    this.field8685 = this.field8690;
                } else if (this.field8685 == null || !this.operation2989(this.field8685)) {
                    this.operation2961();
                }
                if (!MaceHelper.getInstance().isField16832() && this.field8685 != null) {
                    this.field8690 = this.field8685;
                }
                if (this.field8659.operation5067(TEXT_FUNTIME_4)) {
                    this.field8672.operation1615();
                }
                this.operation2984();
                if (this.operation2964() == null || !this.operation2964().operation1504(this.field8685, (float) this.operation2965())) {
                    this.operation2994();
                }
            }
        }
    };

    private final EventListener<RecoveredType339> field8697 = value1_2 -> {
        if (this.operation2964() != null && !RecoveredType33.getInstance().operation977()) {
            this.operation2964().operation1508(this.field8685, value1_2.getField9006());
        }
    };

    private Vec3d field8698;

    private final EventListener<RecoveredType162> field8699 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && System.currentTimeMillis() < this.field8695) {
            value1_3.setField4977(0.0F);
            value1_3.setField4978(0.0F);
            value1_3.setField4979(false);
            value1_3.setField4980(false);
        } else {
            if (DELUXE_CLIENT.player != null && this.field8665.operation5067(field8831) && RecoveredType330.getInstance().isField8863()) {
                RecoveredType330.operation3021(value1_3, RecoveredType230.operation4555());
            }
            if (this.field8685 != null) {
                if (RecoveredType12.operation659(this.field8685) < this.operation2965() && RecoveredType338.operation3112(this.field8685, this.operation2998(), this.field8664.operation5073())) {
                    value1_3.setField4979(false);
                    value1_3.setField4977(0.0F);
                    value1_3.setField4978(0.0F);
                } else {
                    if (this.field8665.operation5067(field8832) && RecoveredType330.getInstance().isField8863()) {
                        RecoveredType330.operation3025(value1_3, DELUXE_CLIENT.player.getYaw(), MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(this.field8685.getZ() - DELUXE_CLIENT.player.getZ(), this.field8685.getX() - DELUXE_CLIENT.player.getX())) - field8833));
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType145> field8700 = value1_4 -> {
        if (DELUXE_CLIENT.player != null && value1_4.operation1876()) {
            if (System.currentTimeMillis() < this.field8695) {
                if (value1_4.getField4685() instanceof PositionAndOnGround || value1_4.getField4685() instanceof Full) {
                    value1_4.operation3820();
                }
            }
        }
    };

    private static final String field8701 = "Тип наведения";

    private static final String field8702 = "Стиль движения прицела к цели.";

    private static final String TEXT_FUNTIME = "FunTime";

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String TEXT_LEGIT = "Legit";

    private static final String field8703 = "Радиус удара";

    private static final String field8704 = "На какой дистанции наносить удар.";

    private static final double field8705 = 3.0;

    private static final double field8706 = 3.0;

    private static final double field8707 = 6.0;

    private static final double field8708 = 0.1;

    private static final String field8709 = "Радиус прицеливания";

    private static final String field8710 = "На сколько блоков дальше радиуса удара вести цель.";

    private static final double field8711 = 5.0;

    private static final double field8712 = 10.0;

    private static final double field8713 = 0.1;

    private static final String field8714 = "Кого атаковать";

    private static final String field8715 = "Каких существ считать целью.";

    private static final String field8716 = "Игроки";

    private static final String field8717 = "Голые";

    private static final String field8718 = "Мобы";

    private static final String field8719 = "Боты";

    private static final String field8720 = "Игроки";

    private static final String field8721 = "Голые";

    private static final String field8722 = "Сортировка целей";

    private static final String field8723 = "По какому признаку выбирать цель из подходящих.";

    private static final String field8724 = "Наводка";

    private static final String field8725 = "Наводка";

    private static final String field8726 = "Адаптивный";

    private static final String field8727 = "Дистанция";

    private static final String field8728 = "Здоровье";

    private static final String field8729 = "Тип спринта";

    private static final String field8730 = "Как гасить спринт перед ударом для крита.";

    private static final String field8731 = "Легитный";

    private static final String field8732 = "Легитный";

    private static final String field8733 = "Быстрый";

    private static final String field8734 = "Коррекция движения";

    private static final String field8735 = "Свободная — WASD ведёт туда, куда смотришь ты. Таргетная — движение считается относительно цели.";

    private static final String field8736 = "Свободная";

    private static final String field8737 = "Свободная";

    private static final String field8738 = "Таргетная";

    private static final String field8739 = "Бить через блоки";

    private static final String field8740 = "Разрешить наведение сквозь блоки.";

    private static final String field8741 = "Нет";

    private static final String field8742 = "Нет";

    private static final String field8743 = "Обычные";

    private static final String field8744 = "Неполноценные";

    private static final String field8745 = "Не бить если";

    private static final String field8746 = "Условия паузы автоатаки.";

    private static final String field8747 = "Ешь";

    private static final String field8748 = "Открыт инвентарь";

    private static final String field8749 = "Настройки";

    private static final String field8750 = "Дополнительные опции удара.";

    private static final String field8751 = "Умные криты";

    private static final String field8752 = "Авто-булава";

    private static final String field8753 = "Сама берёт булаву, бьёт смэшем при падении на цель и возвращает прежний предмет.";

    private static final String field8754 = "Максимальный урон";

    private static final String field8755 = "На момент удара уводит выбранный предмет в левую руку и сразу возвращает обратно.";

    private static final String field8756 = "Предмет для свапа";

    private static final String field8757 = "Часть названия предмета, который уходит в левую руку на удар.";

    private static final String field8758 = "карател";

    private static final String field8759 = "Умные криты";

    private static final float field8760 = 3.0F;

    private static final float field8761 = 11.0F;

    private static final float field8762 = 14.0F;

    private static final double field8763 = 2.0;

    private static final float field8764 = 3.0F;

    private static final float field8765 = 21.0F;

    private static final float field8766 = 24.0F;

    private static final float field8767 = 3.0F;

    private static final float field8768 = 3.0F;

    private static final double field8769 = 2.0;

    private static final float field8770 = 3.0F;

    private static final float field8771 = 25.0F;

    private static final float field8772 = 28.0F;

    private static final float field8773 = 3.0F;

    private static final float field8774 = 3.0F;

    private static final double field8775 = 2.0;

    private static final float field8776 = 10.0F;

    private static final float field8777 = 10.0F;

    private static final double field8778 = 3.0;

    private static final double field8779 = 3.0;

    private static final float field8780 = 8.0F;

    private static final float field8781 = 12.0F;

    private static final String TEXT_FUNTIME_3 = "FunTime";

    private static final String TEXT_TEST2 = "Test2";

    private static final String TEXT_LEGIT_2 = "Legit";

    private static final double field8782 = 0.8;

    private static final double field8783 = 11.0;

    private static final double field8784 = 0.04;

    private static final double field8785 = 17.2;

    private static final double field8786 = 1.5;

    private static final double field8787 = 0.11;

    private static final double field8788 = 5.8;

    private static final double field8789 = 3.0;

    private static final double field8790 = 0.07;

    private static final double field8791 = 12.3;

    private static final double field8792 = 6.0;

    private static final float field8793 = -0.15F;

    private static final float field8794 = 0.15F;

    private static final double field8795 = 0.1;

    private static final double field8796 = 0.03;

    private static final double field8797 = 54.1;

    private static final double field8798 = 0.5;

    private static final double field8799 = 4.0;

    private static final float field8800 = -0.15F;

    private static final float field8801 = 0.15F;

    private static final float field8802 = -90.0F;

    private static final float field8803 = 90.0F;

    private static final float field8804 = 220.0F;

    private static final float field8805 = 0.001F;

    private static final float field8806 = 220.0F;

    private static final float field8807 = 0.001F;

    private static final float field8808 = 220.0F;

    private static final float field8809 = 220.0F;

    private static final String TEXT_SPOOKYTIME_2 = "SpookyTime";

    private static final String TEXT_LEGIT_3 = "Legit";

    private static final String field8810 = "-";

    private static final String TEXT_ARENAS = "arenas";

    private static final float field8811 = 0.05F;

    private static final float field8812 = 60.0F;

    private static final String field8813 = "Ешь";

    private static final String field8814 = "Открыт инвентарь";

    private static final String field8815 = "Неполноценные";

    private static final String TEXT_SPOOKYTIME_3 = "SpookyTime";

    private static final double field8816 = -3.0;

    private static final double field8817 = -8.0;

    private static final long field8818 = 200L;

    private static final double field8819 = Double.MAX_VALUE;

    private static final double field8820 = 6.0;

    private static final float field8821 = 64.0F;

    private static final double field8822 = 3.5;

    private static final String field8823 = "Адаптивный";

    private static final String field8824 = "Дистанция";

    private static final String field8825 = "Здоровье";

    private static final String field8826 = "Нет";

    private static final String field8827 = "Боты";

    private static final String field8828 = "Игроки";

    private static final String field8829 = "Голые";

    private static final String field8830 = "Мобы";

    private static final String field8831 = "Свободная";

    private static final String field8832 = "Таргетная";

    private static final float field8833 = 90.0F;

    private static final String TEXT_FUNTIME_4 = "FunTime";

    private static final String TEXT_SPOOKYTIME_4 = "SpookyTime";

    private static final float field8834 = 3.65F;

    private static final String field8835 = "(\\d+)\\s*сек";

    private static final String field8836 = "\\D";

    private static final String field8837 = "70[24]";

    private static final String field8838 = "(?i)§[0-9a-fk-or]";

    private static final String field8839 = "\\w{3,16}";

    @Override
    protected void onDisable() {
        this.field8685 = null;
        this.field8690 = null;
        this.field8686 = 0;
        this.field8694 = false;
        this.field8695 = 0L;
        RecoveredType82.operation3248();
        this.operation3000();
        this.field8673.operation2788();
        this.field8677.operation1045();
        this.field8674.operation1806();
        this.operation3002();
        this.field8678.operation1573();
        this.field8679.operation1576();
    }

    private void operation2961() {
        this.field8685 = null;
        ArrayList list1 = new ArrayList();
        for (Entity entity3 : DELUXE_CLIENT.world.getEntities()) {
            if (entity3 instanceof LivingEntity entity4_2 && this.operation2989(entity4_2)) {
                list1.add(entity4_2);
            }
        }
        if (!list1.isEmpty()) {
            list1.sort(this.field8663.operation5067(field8823) ? Comparator.<LivingEntity>comparingDouble(value0 -> -value0.getArmor()).thenComparingDouble(value1x -> this.operation2988(value1x)).thenComparingDouble(value0_2 -> RecoveredType12.operation659(value0_2)).thenComparingDouble(value0_3 -> RecoveredType12.operation673(value0_3)) : (this.field8663.operation5067(field8824) ? Comparator.<LivingEntity>comparingDouble(value0_4 -> RecoveredType12.operation659(value0_4)).thenComparingDouble(value0_5 -> RecoveredType12.operation673(value0_5)) : (this.field8663.operation5067(field8825) ? Comparator.<LivingEntity>comparingDouble(value0_6 -> RecoveredType12.operation673(value0_6)).thenComparingDouble(value0_7 -> RecoveredType12.operation659(value0_7)) : Comparator.<LivingEntity>comparingDouble(value1x_2 -> this.operation2988(value1x_2)).thenComparingDouble(value0_8 -> RecoveredType12.operation659(value0_8)).thenComparingDouble(value0_9 -> RecoveredType12.operation673(value0_9)).thenComparingDouble(value0_10 -> -value0_10.getArmor()))));
            this.field8685 = (LivingEntity) list1.get(0);
        }
        this.field8673.operation2788();
        this.field8677.operation1045();
        this.field8674.operation1806();
        this.operation3002();
        this.field8678.operation1573();
        this.field8679.operation1576();
    }

    private void operation2962() {
        this.field8689 = null;
        double doubleValue1 = field8819;
        for (Entity entity4 : DELUXE_CLIENT.world.getEntities()) {
            if (entity4 instanceof LivingEntity entity5 && !(Math.hypot(entity5.getX() - DELUXE_CLIENT.player.getX(), entity5.getZ() - DELUXE_CLIENT.player.getZ()) > field8820)) {
                double doubleValue6 = DELUXE_CLIENT.player.squaredDistanceTo(entity5);
                if (doubleValue6 < doubleValue1 && this.operation2995(entity5, field8821) && !entity5.isBlocking()) {
                    doubleValue1 = doubleValue6;
                    this.field8689 = entity5;
                }
            }
        }
    }

    public boolean operation2963() {
        return this.field8669.isValueRestored1601() && this.field8687 || MaceHelper.getInstance().isField16829() || DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE);
    }

    private RecoveredType80 operation2964() {
        String text1 = this.field8659.operation5073();
        return (RecoveredType80) (switch(text1) {
            case TEXT_FUNTIME_3 ->
                this.field8672;
            case TEXT_TEST2 ->
                this.field8675;
            default ->
                null;
        });
    }

    public double operation2965() {
        return DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) ? field8778 : Math.max(field8779, (double) this.field8660.getValueRestored2128());
    }

    public boolean operation2966() {
        return this.field8668.operation3993(field8759);
    }

    public float operation2968() {
        return MathHelper.clamp(DELUXE_CLIENT.player.handSwingTicks / this.operation3004(field8780, field8781), 0.0F, 1.0F);
    }

    private boolean operation2970() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            ScoreboardObjective value1_5 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            if (value1_5 != null) {
                String[] text2 = value1_5.getDisplayName().getString().split(field8810);
                if (text2.length > 1 && field8682.matcher(field8681.matcher(text2[1]).replaceAll("")).matches()) {
                    return true;
                }
            }
            if (!DELUXE_CLIENT.world.getRegistryKey().getValue().getPath().equals(TEXT_ARENAS)) {
                return false;
            } else {
                for (ClientBossBar value3 : ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().values()) {
                    Matcher value4 = field8680.matcher(field8683.matcher(value3.getName().getString()).replaceAll(""));
                    if (value3.getPercent() > field8811 && value4.find() && Integer.parseInt(value4.group(1)) / value3.getPercent() < field8812) {
                        return true;
                    }
                }
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean operation2974() {
        return this.operation2963() && DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.isOnGround();
    }

    @Generated
    public LivingEntity getField8685() {
        return this.field8685;
    }

    private AttackAura() {
        this.field8659 = this.addSetting(new RecoveredType311(field8701, field8702, TEXT_FUNTIME, TEXT_FUNTIME_2, TEXT_SPOOKYTIME, TEXT_LEGIT));
        this.field8660 = this.addSetting(new RecoveredType2(field8703, field8704, field8705, field8706, field8707, field8708));
        this.field8661 = this.addSetting(new RecoveredType2(field8709, field8710, field8711, 0.0, field8712, field8713));
        this.field8662 = this.addSetting(new RecoveredType197(field8714, field8715, new String[] { field8716, field8717, field8718, field8719 }, field8720, field8721));
        this.field8663 = this.addSetting(new RecoveredType311(field8722, field8723, field8724, field8725, field8726, field8727, field8728));
        this.field8664 = this.addSetting(new RecoveredType311(field8729, field8730, field8731, field8732, field8733));
        this.addSettings(RecoveredType226.getInstance().field14657, RecoveredType226.getInstance().field14658, RecoveredType226.getInstance().field14659);
        this.field8665 = this.addSetting(new RecoveredType311(field8734, field8735, field8736, field8737, field8738));
        this.field8666 = this.addSetting(new RecoveredType311(field8739, field8740, field8741, field8742, field8743, field8744));
        this.field8667 = this.addSetting(new RecoveredType197(field8745, field8746, new String[] { field8747, field8748 }));
        this.field8668 = this.addSetting(new RecoveredType197(field8749, field8750, new String[] { field8751 }));
        this.field8669 = this.addSetting(new BooleanSetting(field8752, field8753, false));
        this.field8670 = this.addSetting(new BooleanSetting(field8754, field8755, false));
        this.field8671 = this.addSetting(new RecoveredType213(field8756, field8757, field8758, 32));
        this.field8671.operation3277(() -> this.field8670.isValueRestored1601());
        this.field8660.operation2116(() -> ServerHelper.getInstance().isEnabled() && ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME_4) && this.field8660.getValueRestored2128() > field8834);
    }

    public void operation2983() {
        if (this.isEnabled() && this.field8659.operation5067(TEXT_LEGIT_3) && this.field8685 != null) {
            this.field8679.operation1575(this.field8685);
        }
    }

    @Override
    protected void onEnable() {
        this.field8673.operation2788();
        this.field8677.operation1045();
        this.field8674.operation1806();
        this.operation3002();
        this.field8672.operation1505();
        this.field8678.operation1573();
        this.field8679.operation1576();
    }

    private void operation2984() {
        if (this.field8685 != null) {
            if (!MaceHelper.getInstance().operation4958()) {
                if (!this.field8659.operation5067(TEXT_LEGIT_2) && RecoveredType33.getInstance().operation977()) {
                    RecoveredType330.getInstance().operation3014(new RecoveredType230(RecoveredType230.operation4555() + MathHelper.clamp((float) ((Math.sin(DELUXE_CLIENT.player.age * field8782) * field8783 + Math.sin(DELUXE_CLIENT.player.age * field8784 + field8785) * field8786 + Math.sin(DELUXE_CLIENT.player.age * field8787 + field8788) * field8789 + Math.sin(DELUXE_CLIENT.player.age * field8790 + field8791)) / field8792), field8793, field8794), MathHelper.clamp(RecoveredType230.operation4553() + MathHelper.clamp((float) ((Math.sin(DELUXE_CLIENT.player.age * field8795) + Math.sin(DELUXE_CLIENT.player.age * field8796 + field8797) * field8798) / field8799), field8800, field8801), field8802, field8803)), new RecoveredType171(field8804 * Math.abs(MathHelper.wrapDegrees(RecoveredType230.operation4555() - DELUXE_CLIENT.player.getYaw())) / Math.max(field8805, Math.abs(MathHelper.wrapDegrees(RecoveredType230.operation4555() - DELUXE_CLIENT.player.getYaw())) + Math.abs(RecoveredType230.operation4553() - DELUXE_CLIENT.player.getPitch())), field8806 * Math.abs(RecoveredType230.operation4553() - DELUXE_CLIENT.player.getPitch()) / Math.max(field8807, Math.abs(MathHelper.wrapDegrees(RecoveredType230.operation4555() - DELUXE_CLIENT.player.getYaw())) + Math.abs(RecoveredType230.operation4553() - DELUXE_CLIENT.player.getPitch())), field8808, field8809), RecoveredType330.NestedType623.Empty);
                } else {
                    boolean flag1 = RecoveredType338.operation3114(this.field8685, false, true, true, 0L, this.operation2998());
                    if (this.operation2964() != null) {
                        this.operation2964().operation1506(this.field8685, flag1, (float) this.operation2965());
                    } else if (this.field8659.operation5067(TEXT_SPOOKYTIME_2)) {
                        if (this.operation2970()) {
                            this.field8674.operation1807(this.field8685, flag1, (float) this.operation2965());
                        } else {
                            this.field8673.operation2789(this.field8685, flag1, (float) this.operation2965());
                        }
                    }
                }
            }
        }
    }

    private void operation2987() {
        if (!RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
            if (this.field8669.isValueRestored1601() && DELUXE_CLIENT.player != null) {
                if (DELUXE_CLIENT.player.isOnGround() || DELUXE_CLIENT.player.getVelocity().y >= 0.0) {
                    this.field8688 = false;
                }
                this.operation2962();
                if (this.operation2993()) {
                    int intValue1 = RecoveredType118.operation1688(Items.MACE);
                    int intValue2 = intValue1 != -1 ? intValue1 : RecoveredType118.operation1680(Items.MACE);
                    if (intValue2 != -1 && !this.field8687 && !this.field8688 && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue2))) {
                        this.field8687 = true;
                        if (DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE)) {
                            return;
                        }
                        if (ServerHelper.getInstance().field12049.operation5074(TEXT_SPOOKYTIME_3) && !MaceHelper.getInstance().isField16832() && DELUXE_CLIENT.world.isSpaceEmpty(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().stretch(0.0, field8816, 0.0)) && !DELUXE_CLIENT.world.isSpaceEmpty(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().stretch(0.0, field8817, 0.0))) {
                            this.field8695 = System.currentTimeMillis() + field8818;
                        }
                        this.field8692 = RecoveredType118.operation1682();
                        this.field8691 = intValue2;
                        if (intValue2 > 8) {
                            RecoveredType121.getInstance().operation1746(intValue2, RecoveredType118.operation1682(), 1);
                        } else {
                            RecoveredType118.operation1676(intValue2);
                        }
                    }
                } else {
                    this.operation3000();
                }
            } else {
                this.field8689 = null;
                this.operation3000();
            }
        }
    }

    private double operation2988(LivingEntity entity1) {
        return Math.hypot(MathHelper.wrapDegrees(RecoveredType12.operation670(entity1.getEyePos(), DELUXE_CLIENT.player.getEyePos())[0] - DELUXE_CLIENT.player.getYaw()), RecoveredType12.operation670(entity1.getEyePos(), DELUXE_CLIENT.player.getEyePos())[1] - DELUXE_CLIENT.player.getPitch());
    }

    private boolean operation2989(LivingEntity entity1_2) {
        return this.operation2995(entity1_2, this.operation2998()[2]);
    }

    public static AttackAura getInstance() {
        if (field8658 == null) {
            field8658 = new AttackAura();
        }
        return field8658;
    }

    private boolean operation2993() {
        if (DELUXE_CLIENT.player.isTouchingWater() || DELUXE_CLIENT.player.isInLava()) {
            return false;
        } else if (this.field8687 && !DELUXE_CLIENT.player.isOnGround()) {
            return true;
        } else {
            return DELUXE_CLIENT.player.isOnGround() ? false : RecoveredType82.operation3243() >= field8822;
        }
    }

    private void operation2994() {
        if (this.field8685 != null) {
            if (!DELUXE_CLIENT.player.getMainHandStack().isOf(Items.CROSSBOW)) {
                if (!(RecoveredType12.operation659(this.field8685) >= this.operation2965())) {
                    if (this.field8667.operation3993(field8813) && DELUXE_CLIENT.player.isUsingItem()) {
                        ItemStack itemStack1 = DELUXE_CLIENT.player.getActiveItem();
                        if (!itemStack1.isEmpty() && (itemStack1.get(DataComponentTypes.FOOD) != null || itemStack1.get(DataComponentTypes.POTION_CONTENTS) != null)) {
                            return;
                        }
                    }
                    if (!this.field8667.operation3993(field8814) || DELUXE_CLIENT.currentScreen == null) {
                        RecoveredType338.operation3116(this.field8685, false, true, false);
                        if (System.currentTimeMillis() >= this.field8695) {
                            if (RecoveredType338.operation3114(this.field8685, true, true, true, 0L, this.operation2998())) {
                                if (!this.field8666.operation5067(field8815) || RecoveredType12.operation657(this.field8685, this.operation2965())) {
                                    int intValue2_2 = this.field8670.isValueRestored1601() && !this.field8671.getValue().isBlank() ? RecoveredType118.operation1690(value1x_3 -> !value1x_3.isEmpty() && value1x_3.getName().getString().toLowerCase().contains(this.field8671.getValue().toLowerCase().trim())) : -1;
                                    if (RecoveredType338.operation3113(this.field8685, intValue2_2 == -1 ? null : () -> RecoveredType118.operation1696(intValue2_2, Hand.OFF_HAND), intValue2_2 == -1 ? null : () -> {
                                        DELUXE_CLIENT.player.currentScreenHandler.nextRevision();
                                        RecoveredType118.operation1696(intValue2_2, Hand.OFF_HAND);
                                    }, Hand.MAIN_HAND, false)) {
                                        this.field8686++;
                                        RecoveredType82.operation3237();
                                        if (this.operation2964() != null) {
                                            this.operation2964().operation1507();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean operation2995(LivingEntity entity1_3, float floatValue2) {
        if (entity1_3 != DELUXE_CLIENT.player && entity1_3.age >= 1 && !(entity1_3 instanceof ArmorStandEntity)) {
            if (DELUXE_CLIENT.player.squaredDistanceTo(entity1_3) > floatValue2 * floatValue2) {
                return false;
            } else if (this.field8666.operation5067(field8826) && !RecoveredType12.operation655(DELUXE_CLIENT.player.getEyePos(), entity1_3.getEyePos())) {
                return false;
            } else {
                if (entity1_3 instanceof PlayerEntity) {
                    if (RecoveredType191.operation2041(((PlayerEntity) entity1_3).getGameProfile().name())) {
                        return false;
                    }
                    if (this.operation3001((PlayerEntity) entity1_3)) {
                        return this.field8662.operation3993(field8827) && !entity1_3.isInvulnerable() && entity1_3.isAlive();
                    }
                    if (!this.field8662.operation3993(field8828)) {
                        return false;
                    }
                    if (entity1_3.getArmor() == 0 && !this.field8662.operation3993(field8829)) {
                        return false;
                    }
                } else if (!this.field8662.operation3993(field8830)) {
                    return false;
                }
                return !entity1_3.isInvulnerable() && entity1_3.isAlive();
            }
        } else {
            return false;
        }
    }

    public boolean operation2996() {
        return (this.operation2974() || RecoveredType82.operation3233() && DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.isOnGround()) && MaceItem.shouldDealAdditionalDamage(DELUXE_CLIENT.player);
    }

    public float[] operation2998() {
        if (MaceHelper.getInstance().isField16832()) {
            return new float[] { field8760, field8761, field8762 };
        } else if (this.operation2974() && MaceHelper.getInstance().field16820.isValueRestored1601()) {
            return RecoveredType82.operation3252() > field8763 ? new float[] { field8764, field8765, field8766 } : new float[] { field8767, this.field8661.getValueRestored2128(), field8768 + this.field8661.getValueRestored2128() };
        } else if (this.operation2974()) {
            return RecoveredType82.operation3252() > field8769 ? new float[] { field8770, field8771, field8772 } : new float[] { field8773, this.field8661.getValueRestored2128(), field8774 + this.field8661.getValueRestored2128() };
        } else {
            return this.field8669.isValueRestored1601() && RecoveredType118.operation1680(Items.MACE) != -1 && RecoveredType82.operation3252() > field8775 ? new float[] { this.field8660.getValueRestored2128(), this.field8661.getValueRestored2128() + field8776, this.field8660.getValueRestored2128() + this.field8661.getValueRestored2128() + field8777 } : new float[] { this.field8660.getValueRestored2128(), this.field8661.getValueRestored2128(), this.field8660.getValueRestored2128() + this.field8661.getValueRestored2128() };
        }
    }

    private void operation3000() {
        if (this.field8687 && DELUXE_CLIENT.player != null) {
            this.field8687 = false;
            this.field8688 = true;
            if (this.field8691 > 8) {
                RecoveredType121.getInstance().operation1746(this.field8692, this.field8691, 1);
            } else if (this.field8692 != -1) {
                RecoveredType118.operation1676(this.field8692);
            }
            this.field8691 = -1;
            this.field8692 = -1;
        }
    }

    private boolean operation3001(PlayerEntity player1) {
        if (DELUXE_CLIENT.getNetworkHandler() == null) {
            return false;
        } else {
            PlayerListEntry list2 = DELUXE_CLIENT.getNetworkHandler().getPlayerListEntry(player1.getUuid());
            String text3 = player1.getGameProfile().name();
            return list2 == null || text3 == null || !field8684.matcher(text3).matches() || !text3.equals(list2.getProfile().name());
        }
    }

    private void operation3002() {
        this.field8675.operation1505();
        this.field8676.operation1505();
    }

    public float operation3004(float floatValue1, float floatValue2_2) {
        return RecoveredType122.operation1753(floatValue2_2, floatValue1, new SecureRandom().nextFloat());
    }
}
