package client.utils;

import client.modules.combat.AttackAura;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType42 implements MinecraftAccess {

    private float field1695;

    private float field1696;

    private float field1697;

    private long field1698;

    private long field1699;

    private float field1700;

    private float field1701;

    private float field1702;

    private float field1703;

    private float field1704;

    private float field1705;

    private float field1706;

    private float field1707;

    private float field1708;

    private long field1709;

    private long field1710;

    private long field1711;

    private long field1712;

    private float field1713;

    private float field1714;

    private float field1715;

    private float field1716;

    private static final float field1717 = 0.66F;

    private static final float field1718 = 0.92F;

    private static final float field1719 = 25.0F;

    private static final float field1720 = 50.0F;

    private static final float field1721 = 142.0F;

    private static final float field1722 = 200.0F;

    private static final float field1723 = 34.0F;

    private static final float field1724 = 54.0F;

    private static final float field1725 = 7.0F;

    private static final float field1726 = 14.0F;

    private static final float field1727 = 0.04F;

    private static final float field1728 = 0.12F;

    private static final float field1729 = -1.0F;

    private static final float field1730 = 0.4F;

    private static final float field1731 = 0.9F;

    private static final String field1732 = "Неполноценные";

    private static final double field1733 = -90.0;

    private static final double field1734 = 90.0;

    private static final float field1735 = 1.9F;

    private static final float field1736 = 2.3F;

    private static final float field1737 = 0.74F;

    private static final float field1738 = 0.95F;

    private static final float field1739 = -0.12F;

    private static final float field1740 = 0.12F;

    private static final float field1741 = -0.12F;

    private static final float field1742 = 0.12F;

    private static final float field1743 = 0.43F;

    private static final float field1744 = 0.75F;

    private static final float field1745 = 0.13F;

    private static final float field1746 = 0.25F;

    private static final float field1747 = 4.0F;

    private static final float field1748 = 220.0F;

    private static final float field1749 = 0.78F;

    private static final float field1750 = 0.35F;

    private static final float field1751 = 1.25F;

    private static final float field1752 = 3.2F;

    private static final float field1753 = 0.2F;

    private static final float field1754 = 0.4F;

    private static final float field1755 = 0.5F;

    private static final float field1756 = 4.0F;

    private static final float field1757 = 2.6F;

    private static final float field1758 = 0.001F;

    private static final float field1759 = 1.25F;

    private static final float field1760 = 0.6F;

    private static final float field1761 = 1.2F;

    private static final float field1762 = 0.6F;

    private static final float field1763 = 1.2F;

    private static final float field1764 = 0.001F;

    private static final float field1765 = 0.68F;

    private static final float field1766 = 0.68F;

    private static final float field1767 = 0.6F;

    private static final float field1768 = 1.5F;

    private static final float field1769 = 3.4F;

    private static final float field1770 = 2.5F;

    private static final float field1771 = 1.8F;

    private static final float field1772 = 4.0F;

    private static final float field1773 = 3.4F;

    private static final float field1774 = 25.0F;

    private static final float field1775 = 25.0F;

    private static final double field1776 = 0.1;

    private static final double field1777 = 0.1;

    private static final double field1778 = 0.1;

    private static final float field1779 = 50.0F;

    private static final double field1780 = 1.5;

    private static final float field1781 = 0.1F;

    private static final float field1782 = 0.62F;

    private static final float field1783 = 0.25F;

    private static final float field1784 = 0.5F;

    private static final float field1785 = 0.3F;

    private static final float field1786 = 0.6F;

    public void operation1043(LivingEntity entity1, boolean flag2, float floatValue3) {
        if (entity1 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            AttackAura value4 = AttackAura.getInstance();
            long timestamp5 = System.currentTimeMillis();
            boolean flag7 = DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) && !DELUXE_CLIENT.player.isOnGround();
            if (this.field1711 == 0L) {
                this.field1711 = timestamp5;
            }
            if (this.field1714 == 0.0F) {
                this.field1714 = RecoveredType51.operation1108(field1717, field1718);
                this.operation1046();
            }
            if (timestamp5 - this.field1709 > this.field1710) {
                this.field1709 = timestamp5;
                this.field1710 = (long) RecoveredType51.operation1108(field1719, field1720);
                this.field1704 = RecoveredType51.operation1108(field1721, field1722);
                this.field1705 = RecoveredType51.operation1108(field1723, field1724);
                this.field1706 = RecoveredType51.operation1108(field1725, field1726);
                this.field1707 = RecoveredType51.operation1108(field1727, field1728) * (ThreadLocalRandom.current().nextBoolean() ? 1.0F : field1729);
                this.field1708 = RecoveredType51.operation1108(field1730, field1731);
            }
            Vec3d position8 = DELUXE_CLIENT.player.getCameraPosVec(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false));
            boolean flag9 = AttackAura.getInstance().field8666.operation5067(field1732) && !RecoveredType12.operation655(position8, entity1.getBoundingBox().getCenter()) && RecoveredType12.operation667(position8, entity1.getBoundingBox().getCenter());
            Vec3d position10 = this.operation1044(entity1, flag7 ? 1.0 : this.field1714, !flag7 && !flag9 ? this.field1715 : 0.0, 0.0, !flag7 && !flag9 ? this.field1716 : 0.0).subtract(position8).normalize();
            float floatValue11 = (float) Math.toDegrees(Math.atan2(-position10.x, position10.z));
            float floatValue12 = (float) MathHelper.clamp(-Math.toDegrees(Math.atan2(position10.y, Math.hypot(position10.x, position10.z))), field1733, field1734);
            float floatValue13 = DELUXE_CLIENT.player.getYaw();
            float floatValue14 = DELUXE_CLIENT.player.getPitch();
            boolean flag15 = false;
            if (flag2 && RecoveredType12.operation659(entity1) < floatValue3) {
                this.field1695 = value4.operation3004(field1735, field1736);
                this.field1698 = timestamp5;
                this.operation1046();
                this.field1714 = RecoveredType51.operation1108(field1737, field1738);
                this.field1715 = RecoveredType51.operation1108(field1739, field1740);
                this.field1716 = RecoveredType51.operation1108(field1741, field1742);
            }
            if (this.field1695 > value4.operation3004(field1743, field1744)) {
                flag15 = true;
                this.field1695 = value4.operation3004(field1745, field1746);
            }
            if (flag15) {
                this.field1696 = floatValue11;
                this.field1697 = floatValue12;
            } else if (timestamp5 - this.field1698 < this.field1699) {
                floatValue11 = this.field1696;
                floatValue12 = this.field1697;
            }
            if (RecoveredType12.operation662(DELUXE_CLIENT.player.getEyePos(), new RecoveredType230(floatValue13, floatValue14).operation4552(), entity1.getBoundingBox(), floatValue3 + 1.0)) {
                if (this.field1712 == 0L) {
                    this.field1712 = timestamp5;
                }
            } else {
                this.field1712 = 0L;
            }
            float floatValue16 = MathHelper.clamp(((float) (this.field1712 == 0L ? 0L : timestamp5 - this.field1712) - this.field1700) / this.field1701, 0.0F, 1.0F);
            if (floatValue16 >= this.field1713) {
                this.field1713 = floatValue16;
            } else {
                this.field1713 = this.field1713 + (floatValue16 - this.field1713) * field1747;
            }
            float floatValue17 = MathHelper.wrapDegrees(floatValue11 - floatValue13);
            float floatValue18 = floatValue12 - floatValue14;
            float floatValue19 = (float) Math.hypot(floatValue17, floatValue18);
            float floatValue20 = this.field1704 * (float) RecoveredType189.field12299.operation4309(RecoveredType51.operation1090(floatValue19 / this.field1705)) * MathHelper.lerp(MathHelper.clamp((float) (timestamp5 - this.field1711) / field1748, 0.0F, 1.0F), field1749, 1.0F) * (1.0F - RecoveredType51.operation1090(this.field1713) * (flag7 ? field1750 : 1.0F)) * (flag15 ? field1751 : 1.0F) * (flag7 ? field1752 : 1.0F) * (DELUXE_CLIENT.player.handSwingTicks > value4.operation3004(field1753, field1754) && !flag7 ? field1755 : 1.0F);
            float floatValue21 = this.field1706 * (flag15 ? field1756 : 1.0F) * (flag7 ? field1757 : 1.0F);
            this.field1702 = this.field1702 + MathHelper.clamp(floatValue20 * (floatValue19 < field1758 ? 0.0F : floatValue17 / floatValue19) * field1759 / (RecoveredType12.operation653(entity1) ? 2.0F : 1.0F) - this.field1702, -floatValue21 * (flag7 ? field1760 : field1761), floatValue21 * (flag7 ? field1762 : field1763));
            this.field1703 = this.field1703 + MathHelper.clamp(floatValue20 * (floatValue19 < field1764 ? 0.0F : floatValue18 / floatValue19) + this.field1702 * this.field1707 - this.field1703, -floatValue21 * field1765, floatValue21 * field1766);
            this.field1702 = MathHelper.clamp(this.field1702, -Math.abs(floatValue17), Math.abs(floatValue17));
            this.field1703 = MathHelper.clamp(this.field1703, -Math.abs(floatValue18) - Math.abs(this.field1702 * this.field1707), Math.abs(floatValue18) + Math.abs(this.field1702 * this.field1707));
            if (floatValue19 < this.field1708) {
                this.field1702 = this.field1703 = 0.0F;
            }
            RecoveredType330.getInstance().operation3014(new RecoveredType230(floatValue11, floatValue12), new RecoveredType171(Math.min(Math.abs(this.field1702), RecoveredType12.operation651(new RecoveredType230(floatValue11, floatValue12), flag7 ? field1767 : 1.0F, flag7 ? 1.0F : field1768)) * (flag7 ? field1769 : 1.0F), Math.min(Math.abs(this.field1703), RecoveredType12.operation669(new RecoveredType230(floatValue11, floatValue12), flag7 ? 1.0F : field1770, flag7 ? field1771 : field1772)) * (flag7 ? field1773 : 1.0F), field1774, field1775), RecoveredType330.NestedType623.Empty);
        }
    }

    private Vec3d operation1044(LivingEntity entity1_2, double doubleValue2, double doubleValue4, double doubleValue6, double doubleValue8) {
        return entity1_2.getEntityPos().add(doubleValue4, MathHelper.clamp(entity1_2.getHeight() * doubleValue2 + doubleValue6, field1776, Math.max(field1777, entity1_2.getHeight() - field1778)), doubleValue8);
    }

    public void operation1045() {
        this.field1695 = 0.0F;
        this.field1696 = this.field1697 = 0.0F;
        this.field1698 = this.field1699 = 0L;
        this.field1700 = this.field1701 = 0.0F;
        this.field1702 = this.field1703 = 0.0F;
        this.field1709 = this.field1710 = 0L;
        this.field1711 = 0L;
        this.field1712 = 0L;
        this.field1713 = 0.0F;
        this.field1714 = 0.0F;
        this.field1715 = this.field1716 = 0.0F;
    }

    private void operation1046() {
        float floatValue1 = DELUXE_CLIENT.player.getAttackCooldownProgressPerTick() * field1779;
        this.field1699 = (long) (floatValue1 * MathHelper.lerp((float) Math.pow(RecoveredType51.operation1108(0.0F, 1.0F), field1780), field1781, field1782));
        this.field1700 = floatValue1 * RecoveredType51.operation1108(field1783, field1784);
        this.field1701 = floatValue1 * RecoveredType51.operation1108(field1785, field1786);
    }
}
