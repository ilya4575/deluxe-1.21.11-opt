package client.modules.combat;

import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.mixins.LivingEntityAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.RecoveredType230;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import client.utils.RecoveredType330;
import client.utils.RecoveredType79;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "MaceHelper", description = "Взлёт на заряде ветра под смэш булавой по бинду.", category = Category.COMBAT)
public final class MaceHelper extends Module {

    private static MaceHelper field16816;

    public KeybindSetting field16817;

    public BooleanSetting field16818;

    public BooleanSetting field16819;

    public BooleanSetting field16820;

    public BooleanSetting field16821;

    private boolean field16822;

    private boolean field16823;

    private boolean field16824;

    private int field16825 = -1;

    private long field16826;

    private boolean field16827;

    private boolean field16828;

    private boolean field16829;

    private int field16830 = -1;

    private int field16831 = -1;

    private boolean field16832;

    private boolean field16833;

    private boolean field16834;

    private boolean field16835;

    private boolean field16836;

    private long field16837;

    private long field16838;

    private long field16839;

    private long field16840;

    private long field16841;

    private final EventListener<RecoveredType290> field16842 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.world != null) {
            boolean flag2 = this.field16817.operation1984() && this.field16817.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
            if (flag2 && !this.field16822 && DELUXE_CLIENT.currentScreen == null) {
                this.field16823 = !this.field16823;
                this.field16839 = System.currentTimeMillis() + field16864;
            }
            this.field16822 = flag2;
            if (!DELUXE_CLIENT.player.isOnGround()) {
                this.field16838 = 0L;
            } else if (this.field16838 == 0L) {
                this.field16838 = System.currentTimeMillis();
            }
            if (DELUXE_CLIENT.player.isOnGround() && this.field16838 != 0L && System.currentTimeMillis() - this.field16838 > field16865 && !this.field16824 && this.field16825 < 0 && System.currentTimeMillis() >= this.field16840) {
                this.field16832 = false;
                this.field16833 = false;
                this.field16827 = false;
                this.field16828 = false;
            }
            if (this.field16827) {
                if (!DELUXE_CLIENT.player.isOnGround()) {
                    this.field16828 = true;
                } else if (this.field16828) {
                    this.field16827 = false;
                    this.field16828 = false;
                }
            }
            if (this.field16832) {
                if (!DELUXE_CLIENT.player.isOnGround()) {
                    this.field16833 = true;
                } else if (this.field16833) {
                    this.field16832 = false;
                    this.field16833 = false;
                    this.field16834 = false;
                }
            }
            if (this.field16829) {
                if (!DELUXE_CLIENT.player.isOnGround()) {
                    this.field16835 = true;
                }
                if (this.field16836 && DELUXE_CLIENT.currentScreen == null && !RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
                    this.operation4951();
                }
            }
            if (this.field16834 && !RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
                this.field16834 = false;
                this.operation4952();
            }
            if (this.field16824 && (System.currentTimeMillis() > this.field16839 || RecoveredType118.operation1680(Items.WIND_CHARGE) == -1)) {
                this.operation4948(field16866);
            }
            if (this.field16823 && System.currentTimeMillis() > this.field16839) {
                this.operation4948(field16867);
            }
            if (this.field16824 && !ServerHelper.getInstance().isEnabled()) {
                RecoveredType330.getInstance().operation3013(new RecoveredType230(RecoveredType230.operation4555(), field16868), new RecoveredType171(field16869, field16870, field16871, field16872));
            }
            if (this.field16825 > 0) {
                this.field16825--;
            }
            if (this.field16823) {
                int intValue3 = RecoveredType118.operation1680(Items.WIND_CHARGE);
                if (intValue3 == -1) {
                    this.field16823 = false;
                    RecoveredType282.operation4874(this.category.getIcon(), field16873, Text.literal(field16874).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
                } else if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue3))) {
                    this.field16823 = false;
                    RecoveredType282.operation4874(this.category.getIcon(), field16875, Text.literal(field16876).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(Text.literal(String.format(Locale.US, field16877, ((RecoveredType79) DELUXE_CLIENT.player.getItemCooldownManager()).remainingCooldownTicks(DELUXE_CLIENT.player.getInventory().getStack(intValue3)) / field16878)).setStyle(Style.EMPTY.withColor(Formatting.RED))), true);
                } else if (this.field16821.isValueRestored1601() && !DELUXE_CLIENT.world.isSpaceEmpty(DELUXE_CLIENT.player, DELUXE_CLIENT.player.getBoundingBox().stretch(0.0, field16879, 0.0))) {
                    this.field16823 = false;
                    RecoveredType282.operation4874(this.category.getIcon(), field16880, Text.literal(field16881).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
                } else {
                    if (ServerHelper.getInstance().isEnabled()) {
                        this.field16837 = System.currentTimeMillis() + field16882;
                    } else {
                        RecoveredType330.getInstance().operation3013(new RecoveredType230(RecoveredType230.operation4555(), field16883), new RecoveredType171(field16884, field16885, field16886, field16887));
                        if (DELUXE_CLIENT.player.getPitch() < field16888) {
                            return;
                        }
                    }
                    if (DELUXE_CLIENT.player.isOnGround() && System.currentTimeMillis() - this.field16838 >= field16889) {
                        this.field16823 = false;
                        this.field16824 = true;
                        this.field16839 = System.currentTimeMillis() + field16890;
                        this.field16838 = System.currentTimeMillis();
                        int intValue4 = RecoveredType118.operation1682();
                        this.field16832 = true;
                        this.field16833 = false;
                        if (this.field16820.isValueRestored1601()) {
                            this.field16827 = true;
                            this.field16828 = false;
                        }
                        this.field16834 = true;
                        RecoveredType33.getInstance().operation955(DELUXE_CLIENT.player.getInventory().getStack(intValue3).copy());
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType162> field16843 = value1_2 -> {
        if (DELUXE_CLIENT.player != null) {
            if (System.currentTimeMillis() < this.field16841) {
                ((LivingEntityAccessor) DELUXE_CLIENT.player).setNoJumpDelay(0);
                value1_2.setField4979(true);
            } else {
                if (this.field16823 || this.field16824 || this.field16825 > 0) {
                    value1_2.setField4979(false);
                }
                if (this.field16824 || this.field16825 > 0) {
                    value1_2.setField4977(0.0F);
                    value1_2.setField4978(0.0F);
                }
                if (this.field16825 == 0) {
                    this.field16825 = -1;
                    this.field16841 = System.currentTimeMillis() + field16863;
                    ((LivingEntityAccessor) DELUXE_CLIENT.player).setNoJumpDelay(0);
                    value1_2.setField4979(true);
                }
            }
        }
    };

    private final EventListener<RecoveredType145> field16844 = value1_3 -> {
        if (value1_3.operation1876() && DELUXE_CLIENT.player != null && System.currentTimeMillis() < this.field16837 && value1_3.getField4685() instanceof PlayerInteractItemC2SPacket packet2) {
            value1_3.setField4685(new PlayerInteractItemC2SPacket(packet2.getHand(), packet2.getSequence(), packet2.getYaw(), field16860));
            this.field16837 = 0L;
        }
        if (value1_3.operation1876() && DELUXE_CLIENT.player != null && value1_3.getField4685() instanceof PlayerInteractItemC2SPacket packet4 && (DELUXE_CLIENT.player.getStackInHand(packet4.getHand()).isOf(Items.WIND_CHARGE) || this.field16824)) {
            this.field16824 = false;
            this.field16825 = 1;
            this.field16840 = System.currentTimeMillis() + field16861;
        }
        if (value1_3.operation1876() && DELUXE_CLIENT.player != null && this.field16829 && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) && value1_3.getField4685() instanceof PlayerInteractEntityC2SPacket entity5) {
            entity5.handle(new Handler() {

                public void interact(Hand value1_4) {
                }

                public void attack() {
                    if (MaceHelper.this.field16835) {
                        MaceHelper.this.field16836 = true;
                    }
                }

                public void interactAt(Hand value1_5, Vec3d position2) {
                }
            });
        }
        if (value1_3.operation1880() && DELUXE_CLIENT.player != null && value1_3.getField4685() instanceof ExplosionS2CPacket packet6 && packet6.playerKnockback().isPresent() && packet6.center().squaredDistanceTo(DELUXE_CLIENT.player.getEntityPos()) < field16862) {
            this.field16840 = 0L;
        }
        if (value1_3.operation1880() && value1_3.getField4685() instanceof PlayerPositionLookS2CPacket) {
            this.field16826 = System.currentTimeMillis();
        }
    };

    private static final String field16845 = "Кинуть заряд ветра";

    private static final String field16846 = "Кидает заряд ветра под себя с прыжком для максимального взлёта.";

    private static final String field16847 = "Усиление урона";

    private static final String field16848 = "Держит удар булавой до самого приземления, если падаешь на цель смэш пройдёт с максимальным падением.";

    private static final String field16849 = "Автовзятие булавы";

    private static final String field16850 = "После взлёта сама переключается на булаву и держит её до удара по цели.";

    private static final String field16851 = "Помогать AttackAura в наведении";

    private static final String field16852 = "После взлёта расширяет радиус прицеливания булавы до приземления.";

    private static final String field16853 = "Обходить препятствие сверху";

    private static final String field16854 = "Не кидает, если над головой блоки и взлёт упрётся в потолок.";

    private static final String field16855 = "Заряд ветра";

    private static final String field16856 = "Булава";

    private static final String field16857 = "в кд ещё ";

    private static final String field16858 = "%.1fс";

    private static final float field16859 = 20.0F;

    private static final float field16860 = 90.0F;

    private static final long field16861 = 600L;

    private static final double field16862 = 64.0;

    private static final long field16863 = 400L;

    private static final long field16864 = 1500L;

    private static final long field16865 = 500L;

    private static final String field16866 = "бросок сорвался";

    private static final String field16867 = "не вышло кинуть";

    private static final float field16868 = 90.0F;

    private static final float field16869 = 360.0F;

    private static final float field16870 = 360.0F;

    private static final float field16871 = 44.0F;

    private static final float field16872 = 44.0F;

    private static final String field16873 = "Заряд ветра";

    private static final String field16874 = "нет в инвентаре";

    private static final String field16875 = "Заряд ветра";

    private static final String field16876 = "в кд ещё ";

    private static final String field16877 = "%.1fс";

    private static final float field16878 = 20.0F;

    private static final double field16879 = 3.0;

    private static final String field16880 = "Заряд ветра";

    private static final String field16881 = "сверху блоки";

    private static final long field16882 = 800L;

    private static final float field16883 = 90.0F;

    private static final float field16884 = 360.0F;

    private static final float field16885 = 360.0F;

    private static final float field16886 = 44.0F;

    private static final float field16887 = 44.0F;

    private static final float field16888 = 85.0F;

    private static final long field16889 = 40L;

    private static final long field16890 = 800L;

    private void operation4948(String text1) {
        this.field16823 = false;
        this.field16824 = false;
        this.field16837 = 0L;
        this.field16840 = 0L;
        if (DELUXE_CLIENT.player.isOnGround()) {
            this.field16834 = false;
            this.field16832 = false;
            this.field16833 = false;
            RecoveredType282.operation4874(this.category.getIcon(), field16855, Text.literal(text1).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
        }
    }

    @Generated
    public boolean isField16832() {
        return this.field16832;
    }

    private void operation4951() {
        if (this.field16829 && DELUXE_CLIENT.player != null) {
            this.field16829 = false;
            this.field16836 = false;
            if (this.field16830 > 8) {
                RecoveredType121.getInstance().operation1746(this.field16831, this.field16830, 2);
            } else if (this.field16831 != -1) {
                RecoveredType118.operation1691(this.field16831, false);
            }
            this.field16830 = -1;
            this.field16831 = -1;
        }
    }

    @Override
    protected void onDisable() {
        this.operation4951();
        this.field16823 = false;
        this.field16824 = false;
        this.field16825 = -1;
        this.field16827 = false;
        this.field16828 = false;
        this.field16832 = false;
        this.field16833 = false;
        this.field16834 = false;
        this.field16835 = false;
        this.field16836 = false;
        this.field16837 = 0L;
        this.field16838 = 0L;
        this.field16839 = 0L;
        this.field16840 = 0L;
        this.field16841 = 0L;
    }

    private MaceHelper() {
        this.field16817 = this.addSetting(new KeybindSetting(field16845, field16846));
        this.field16818 = this.addSetting(new BooleanSetting(field16847, field16848, true));
        this.field16819 = this.addSetting(new BooleanSetting(field16849, field16850, true));
        this.field16820 = this.addSetting(new BooleanSetting(field16851, field16852, true));
        this.field16821 = this.addSetting(new BooleanSetting(field16853, field16854, true));
    }

    private void operation4952() {
        int intValue1 = RecoveredType118.operation1688(Items.MACE);
        int intValue2 = intValue1 != -1 ? intValue1 : RecoveredType118.operation1680(Items.MACE);
        if (this.field16819.isValueRestored1601() && DELUXE_CLIENT.player != null && !this.field16829 && intValue2 != -1) {
            if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue2))) {
                RecoveredType282.operation4874(this.category.getIcon(), field16856, Text.literal(field16857).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(Text.literal(String.format(Locale.US, field16858, ((RecoveredType79) DELUXE_CLIENT.player.getItemCooldownManager()).remainingCooldownTicks(DELUXE_CLIENT.player.getInventory().getStack(intValue2)) / field16859)).setStyle(Style.EMPTY.withColor(Formatting.RED))), true);
            } else {
                this.field16829 = true;
                this.field16835 = false;
                this.field16836 = false;
                if (!DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE)) {
                    this.field16831 = RecoveredType118.operation1682();
                    this.field16830 = intValue2;
                    if (intValue2 > 8) {
                        RecoveredType121.getInstance().operation1746(intValue2, RecoveredType118.operation1682(), 2);
                    } else {
                        RecoveredType118.operation1691(intValue2, false);
                    }
                }
            }
        }
    }

    public static MaceHelper getInstance() {
        if (field16816 == null) {
            field16816 = new MaceHelper();
        }
        return field16816;
    }

    public boolean operation4956() {
        return this.field16832 && DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.isOnGround();
    }

    @Generated
    public boolean isField16829() {
        return this.field16829;
    }

    public boolean operation4958() {
        return this.field16823 || this.field16824;
    }
}
