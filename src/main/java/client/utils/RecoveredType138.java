package client.utils;

import client.mixins.LivingEntityAccessor;
import client.mixins.EntityAccessor;
import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class RecoveredType138 implements RecoveredType101, MinecraftAccess {

    public final PlayerEntity field4527;

    public final RecoveredType138.NestedType508 field4528;

    public Vec3d field4529;

    public Vec3d field4530;

    public Box field4531;

    public float field4532;

    public float field4533;

    public boolean field4534;

    public float field4535;

    public int field4536;

    public boolean field4537;

    public boolean field4538;

    public boolean field4539;

    public boolean field4540;

    public boolean field4541;

    public boolean field4542;

    public boolean field4543;

    public boolean field4544;

    private final Object2DoubleMap<TagKey<Fluid>> field4545;

    private final HashSet<TagKey<Fluid>> field4546;

    private int field4547 = 0;

    private boolean field4548 = false;

    private static final double field4549 = 0.5;

    private static final double field4550 = -70.0;

    private static final double field4551 = 0.003;

    private static final double field4552 = 0.003;

    private static final double field4553 = 0.003;

    private static final float field4554 = 0.98F;

    private static final float field4555 = 0.98F;

    private static final double field4556 = -0.2;

    private static final double field4557 = 0.085;

    private static final double field4558 = 0.06;

    private static final double field4559 = 0.1;

    private static final double field4560 = 0.08;

    private static final double field4561 = 0.01;

    private static final float field4562 = 0.9F;

    private static final float field4563 = 0.8F;

    private static final float field4564 = 0.02F;

    private static final float field4565 = 0.5F;

    private static final float field4566 = 0.54600006F;

    private static final float field4567 = 3.0F;

    private static final float field4568 = 3.0F;

    private static final float field4569 = 0.96F;

    private static final double field4570 = 0.2;

    private static final double field4571 = 0.8;

    private static final double field4572 = 0.6;

    private static final double field4573 = 0.3;

    private static final float field4574 = 0.02F;

    private static final double field4575 = 0.5;

    private static final double field4576 = 0.8;

    private static final double field4577 = 0.5;

    private static final double field4578 = 0.5;

    private static final double field4579 = 4.0;

    private static final double field4580 = 0.6;

    private static final double field4581 = 0.3;

    private static final double field4582 = -0.5;

    private static final float field4583 = (float) (Math.PI / 180.0);

    private static final double field4584 = 0.4;

    private static final double field4585 = -1.0;

    private static final double field4586 = 0.75;

    private static final double field4587 = -0.1;

    private static final double field4588 = 0.04;

    private static final double field4589 = 3.2;

    private static final double field4590 = 0.1;

    private static final double field4591 = 0.1;

    private static final double field4592 = 0.99;

    private static final double field4593 = 0.98;

    private static final double field4594 = 0.99;

    private static final float field4595 = 0.91F;

    private static final float field4596 = 0.91F;

    private static final double field4597 = 0.05;

    private static final double field4598 = 0.2;

    private static final double field4599 = -0.1;

    private static final double field4600 = 0.98F;

    private static final double field4601 = 0.6;

    private static final double field4602 = 0.2;

    private static final double field4603 = 1.0E-7;

    private static final float field4604 = (float) (Math.PI / 180.0);

    private static final float field4605 = (float) (Math.PI / 180.0);

    private static final float field4606 = (float) (Math.PI / 180.0);

    private static final float field4607 = (float) (Math.PI / 180.0);

    private static final float field4608 = 0.21600002F;

    private static final float field4609 = 0.02F;

    private static final float field4610 = 0.006F;

    private static final float field4611 = 0.1F;

    private static final double field4612 = 1.0E-7;

    private static final double field4613 = -0.3;

    private static final double field4614 = -0.3;

    private static final double field4615 = 0.3;

    private static final double field4616 = 1.8;

    private static final double field4617 = 0.3;

    private static final double field4618 = 0.2;

    private static final double field4619 = 0.2;

    private static final double field4620 = -0.15F;

    private static final double field4621 = 0.15F;

    private static final double field4622 = -0.15F;

    private static final double field4623 = 0.15F;

    private static final double field4624 = -0.15F;

    private static final double field4625 = 0.05;

    private static final double field4626 = -0.5;

    private static final double field4627 = -0.5;

    private static final double field4628 = -0.5;

    private static final double field4629 = 0.5;

    private static final double field4630 = 0.5;

    private static final float field4631 = 0.42F;

    private static final float field4632 = 0.1F;

    private static final double field4633 = 0.04F;

    private static final double field4634 = 0.5000001;

    private static final double field4635 = 0.4;

    private static final double field4636 = 0.4;

    private static final double field4637 = 0.014;

    private static final double field4638 = 0.11111111F;

    private static final double field4639 = 0.001;

    private static final double field4640 = 0.4;

    private static final double field4641 = 0.003;

    private static final double field4642 = 0.003;

    private static final double field4643 = 0.0045;

    private static final double field4644 = 0.0045;

    private static final double field4645 = Math.PI;

    private static final double field4646 = 180.0;

    private static final double field4647 = Math.PI;

    private static final double field4648 = 180.0;

    private float getField4611() {
        return field4611;
    }

    public double operation1827(RegistryEntry<EntityAttribute> entry1) {
        return this.field4527.getAttributes().getValue(entry1);
    }

    private boolean operation1828() {
        return this.field4539 || this.field4535 < field4629 && !this.field4527.getEntityWorld().isSpaceEmpty(this.field4527, this.field4531.offset(0.0, this.field4535 - field4630, 0.0));
    }

    private Vec3d operation1829() {
        return this.operation1856(this.field4533, this.field4532);
    }

    private float operation1830() {
        float floatValue1_4 = 0.0F;
        Block value2_3 = this.operation1855(this.operation1850(this.field4529)).getBlock();
        if (value2_3 != null) {
            floatValue1_4 = value2_3.getJumpVelocityMultiplier();
        }
        float floatValue3 = 0.0F;
        Block value4 = this.operation1855(this.operation1859()).getBlock();
        if (value4 != null) {
            floatValue3 = value4.getJumpVelocityMultiplier();
        }
        return floatValue1_4 == 1.0F ? floatValue3 : floatValue1_4;
    }

    private boolean operation1831(Box value1) {
        return this.field4527.getEntityWorld().isSpaceEmpty(this.field4527, value1) && !this.field4527.getEntityWorld().containsFluid(value1);
    }

    private Vec3d operation1832(Vec3d position1) {
        Box value2_4 = new Box(field4613, 0.0, field4614, field4615, field4616, field4617).offset(this.field4529);
        List list3 = Collections.emptyList();
        Vec3d position4_2;
        if (position1.lengthSquared() == 0.0) {
            position4_2 = position1;
        } else {
            position4_2 = Entity.adjustMovementForCollisions(this.field4527, position1, value2_4, this.field4527.getEntityWorld(), list3);
        }
        boolean flag5 = position1.x != position4_2.x;
        boolean flag6 = position1.y != position4_2.y;
        boolean flag7 = position1.z != position4_2.z;
        boolean flag8_2 = this.field4539 || flag6 && position1.y < 0.0;
        if (this.field4527.getStepHeight() > 0.0F && flag8_2 && (flag5 || flag7)) {
            Vec3d position9 = Entity.adjustMovementForCollisions(this.field4527, new Vec3d(position1.x, this.field4527.getStepHeight(), position1.z), value2_4, this.field4527.getEntityWorld(), list3);
            Vec3d position10 = Entity.adjustMovementForCollisions(this.field4527, new Vec3d(0.0, this.field4527.getStepHeight(), 0.0), value2_4.stretch(position1.x, 0.0, position1.z), this.field4527.getEntityWorld(), list3);
            Vec3d position11 = Entity.adjustMovementForCollisions(this.field4527, new Vec3d(position1.x, 0.0, position1.z), value2_4.offset(position10), this.field4527.getEntityWorld(), list3).add(position10);
            if (position10.y < this.field4527.getStepHeight() && position11.horizontalLengthSquared() > position9.horizontalLengthSquared()) {
                position9 = position11;
            }
            if (position9.horizontalLengthSquared() > position4_2.horizontalLengthSquared()) {
                return position9.add(Entity.adjustMovementForCollisions(this.field4527, new Vec3d(0.0, -position9.y + position1.y, 0.0), value2_4.offset(position9), this.field4527.getEntityWorld(), list3));
            }
        }
        return position4_2;
    }

    private void operation1833() {
        if (this.field4527.getVehicle() instanceof AbstractBoatEntity entity1 && !entity1.isSubmergedInWater()) {
            this.field4542 = false;
        } else {
            if (this.operation1843(FluidTags.WATER, field4637)) {
                this.operation1854();
                this.field4542 = true;
            } else {
                this.field4542 = false;
            }
        }
    }

    private void operation1834(float floatValue1, Vec3d position2) {
        if (!(position2.lengthSquared() < field4603)) {
            Vec3d position3_2 = (position2.lengthSquared() > 1.0 ? position2.normalize() : position2).multiply(floatValue1);
            this.field4530 = this.field4530.add(position3_2.x * MathHelper.cos(this.field4532 * field4604) - position3_2.z * MathHelper.sin(this.field4532 * field4605), position3_2.y, position3_2.z * MathHelper.cos(this.field4532 * field4606) + position3_2.x * MathHelper.sin(this.field4532 * field4607));
        }
    }

    private boolean operation1835(double doubleValue1, double doubleValue3, double doubleValue5) {
        return this.operation1831(this.field4531.offset(doubleValue1, doubleValue3, doubleValue5));
    }

    private void operation1836(Vec3d position1_2) {
        if (this.field4543 && !this.field4527.hasVehicle()) {
            double doubleValue2_2 = this.operation1829().y;
            double doubleValue4 = doubleValue2_2 < field4556 ? field4557 : field4558;
            BlockPos value6 = new BlockPos(MathHelper.floor(this.field4529.x), MathHelper.floor(this.field4529.y + 1.0 - field4559), MathHelper.floor(this.field4529.z));
            if (doubleValue2_2 <= 0.0 || this.field4528.field4652.jump() || !this.field4527.getEntityWorld().getBlockState(value6).getFluidState().isEmpty()) {
                this.field4530 = this.field4530.add(0.0, (doubleValue2_2 - this.field4530.y) * doubleValue4, 0.0);
            }
        }
        double doubleValue19 = this.field4530.y;
        double doubleValue20 = field4560;
        boolean flag21 = this.field4530.y <= 0.0;
        if (this.field4530.y <= 0.0 && this.operation1839(StatusEffects.SLOW_FALLING)) {
            doubleValue20 = field4561;
            this.operation1854();
        }
        if (this.isField4542() && this.field4527.shouldSwimInFluids()) {
            double doubleValue25 = this.field4529.y;
            float floatValue28 = this.isField4534() ? field4562 : field4563;
            float floatValue30 = field4564;
            float floatValue32 = (float) this.operation1827(EntityAttributes.WATER_MOVEMENT_EFFICIENCY);
            if (!this.field4539) {
                floatValue32 *= field4565;
            }
            if (floatValue32 > 0.0F) {
                floatValue28 += (field4566 - floatValue28) * floatValue32 / field4567;
                floatValue30 += (this.getField4611() - floatValue30) * floatValue32 / field4568;
            }
            if (this.operation1839(StatusEffects.DOLPHINS_GRACE)) {
                floatValue28 = field4569;
            }
            this.operation1834(floatValue30, position1_2);
            this.operation1841(this.field4530);
            Vec3d position33 = this.field4530;
            if (this.field4540 && this.operation1869()) {
                position33 = new Vec3d(position33.x, field4570, position33.z);
            }
            this.field4530 = position33.multiply(floatValue28, field4571, floatValue28);
            Vec3d position34 = this.field4527.applyFluidMovingSpeed(doubleValue20, flag21, this.field4530);
            this.field4530 = position34;
            if (this.field4540 && this.operation1835(position34.x, position34.y + field4572 - this.field4529.y + doubleValue25, position34.z)) {
                this.field4530 = new Vec3d(position34.x, field4573, position34.z);
            }
        } else if (this.operation1837() && this.field4527.shouldSwimInFluids()) {
            double doubleValue24 = this.field4529.y;
            this.operation1834(field4574, position1_2);
            this.operation1841(this.field4530);
            if (this.operation1862(FluidTags.LAVA) <= this.operation1863()) {
                this.field4530 = this.field4530.multiply(field4575, field4576, field4577);
                this.field4530 = this.field4527.applyFluidMovingSpeed(doubleValue20, flag21, this.field4530);
            } else {
                this.field4530 = this.field4530.multiply(field4578);
            }
            if (!this.field4527.hasNoGravity()) {
                this.field4530 = this.field4530.add(0.0, -doubleValue20 / field4579, 0.0);
            }
            if (this.field4540 && this.operation1835(this.field4530.x, this.field4530.y + field4580 - this.field4529.y + doubleValue24, this.field4530.z)) {
                this.field4530 = new Vec3d(this.field4530.x, field4581, this.field4530.z);
            }
        } else if (this.field4538) {
            Vec3d position9_2 = this.field4530;
            if (position9_2.y > field4582) {
                this.field4535 = 1.0F;
            }
            Vec3d position10_2 = this.operation1829();
            float floatValue11 = this.field4533 * field4583;
            double doubleValue12 = Math.sqrt(position10_2.x * position10_2.x + position10_2.z * position10_2.z);
            double doubleValue14 = this.field4530.horizontalLength();
            double doubleValue16 = position10_2.length();
            float floatValue18 = MathHelper.cos(floatValue11);
            floatValue18 = (float) (floatValue18 * (floatValue18 * Math.min(1.0, doubleValue16 / field4584)));
            position9_2 = this.field4530.add(0.0, doubleValue20 * (field4585 + floatValue18 * field4586), 0.0);
            if (position9_2.y < 0.0 && doubleValue12 > 0.0) {
                double doubleValue7 = position9_2.y * field4587 * floatValue18;
                position9_2 = position9_2.add(position10_2.x * doubleValue7 / doubleValue12, doubleValue7, position10_2.z * doubleValue7 / doubleValue12);
            }
            if (floatValue11 < 0.0F && doubleValue12 > 0.0) {
                double doubleValue22 = doubleValue14 * -MathHelper.sin(floatValue11) * field4588;
                position9_2 = position9_2.add(-position10_2.x * doubleValue22 / doubleValue12, doubleValue22 * field4589, -position10_2.z * doubleValue22 / doubleValue12);
            }
            if (doubleValue12 > 0.0) {
                position9_2 = position9_2.add((position10_2.x / doubleValue12 * doubleValue14 - position9_2.x) * field4590, 0.0, (position10_2.z / doubleValue12 * doubleValue14 - position9_2.z) * field4591);
            }
            this.field4530 = position9_2.multiply(field4592, field4593, field4594);
            this.operation1841(this.field4530);
        } else {
            BlockPos value23 = this.operation1859();
            float floatValue8 = this.field4527.getEntityWorld().getBlockState(value23).getBlock().getSlipperiness();
            float floatValue27 = this.field4539 ? floatValue8 * field4595 : field4596;
            Vec3d position29 = this.operation1846(position1_2, floatValue8);
            double doubleValue31 = position29.y;
            if (this.operation1839(StatusEffects.LEVITATION)) {
                StatusEffectInstance value13 = this.operation1868(StatusEffects.LEVITATION);
                if (value13 != null) {
                    doubleValue31 += (field4597 * (value13.getAmplifier() + 1) - position29.y) * field4598;
                }
            } else if (this.field4527.getEntityWorld().isClient() && !this.field4527.getEntityWorld().isChunkLoaded(value23)) {
                doubleValue31 = this.field4529.y > this.field4527.getEntityWorld().getBottomY() ? field4599 : 0.0;
            } else if (!this.field4527.hasNoGravity()) {
                doubleValue31 -= doubleValue20;
            }
            if (this.field4527.hasNoDrag()) {
                this.field4530 = new Vec3d(position29.x, doubleValue31, position29.z);
            } else {
                this.field4530 = new Vec3d(position29.x * floatValue27, doubleValue31 * field4600, position29.z * floatValue27);
            }
        }
        if (this.field4527.getAbilities().flying && !this.field4527.hasVehicle()) {
            this.field4530 = new Vec3d(this.field4530.x, doubleValue19 * field4601, this.field4530.z);
            this.operation1854();
        }
    }

    public boolean operation1837() {
        return this.field4545.getDouble(FluidTags.LAVA) > 0.0;
    }

    private float operation1838(float floatValue1_2) {
        return this.field4539 ? this.getField4611() * (field4608 / (floatValue1_2 * floatValue1_2 * floatValue1_2)) : this.operation1845();
    }

    @Override
    public void operation1610() {
        this.field4547++;
        this.field4548 = false;
        if (!(this.field4529.y <= field4550)) {
            this.field4528.update();
            this.operation1833();
            this.operation1857();
            this.operation1867();
            if (this.field4536 > 0) {
                this.field4536--;
            }
            this.field4537 = this.field4528.field4652.jump();
            double doubleValue1_2 = this.field4530.x;
            double doubleValue3_2 = this.field4530.y;
            double doubleValue5_2 = this.field4530.z;
            if (Math.abs(this.field4530.x) < field4551) {
                doubleValue1_2 = 0.0;
            }
            if (Math.abs(this.field4530.y) < field4552) {
                doubleValue3_2 = 0.0;
            }
            if (Math.abs(this.field4530.z) < field4553) {
                doubleValue5_2 = 0.0;
            }
            if (this.field4539) {
                this.field4538 = false;
            }
            this.field4530 = new Vec3d(doubleValue1_2, doubleValue3_2, doubleValue5_2);
            if (this.field4537) {
                double doubleValue7_2 = this.operation1837() ? this.operation1862(FluidTags.LAVA) : this.operation1862(FluidTags.WATER);
                boolean flag9 = this.isField4542() && doubleValue7_2 > 0.0;
                double doubleValue10 = this.operation1863();
                if (!flag9 || this.field4539 && !(doubleValue7_2 > doubleValue10)) {
                    if (!this.operation1837() || this.field4539 && !(doubleValue7_2 > doubleValue10)) {
                        if ((this.field4539 || flag9 && doubleValue7_2 <= doubleValue10) && this.field4536 == 0) {
                            this.operation1851();
                            if (this.field4527.equals(DELUXE_CLIENT.player)) {
                                this.field4536 = 10;
                            }
                        }
                    } else {
                        this.operation1860(FluidTags.LAVA);
                    }
                } else {
                    this.operation1860(FluidTags.WATER);
                }
            }
            float floatValue12 = this.field4528.field4651 * field4554;
            float floatValue8_2 = this.field4528.field4650 * field4555;
            float floatValue13 = 0.0F;
            if (this.operation1839(StatusEffects.SLOW_FALLING) || this.operation1839(StatusEffects.LEVITATION)) {
                this.operation1854();
            }
            this.operation1836(new Vec3d(floatValue12, floatValue13, floatValue8_2));
        }
    }

    public boolean operation1839(RegistryEntry<StatusEffect> entry1_2) {
        StatusEffectInstance value2_5 = this.field4527.getStatusEffect(entry1_2);
        return value2_5 != null && value2_5.getDuration() >= this.field4547;
    }

    public static RecoveredType138 operation1840(int intValue0) {
        RecoveredType138 value1_9 = operation1866(RecoveredType138.NestedType508.fromClientPlayer(DELUXE_CLIENT.player.input.playerInput));
        for (int index2 = 0; index2 < intValue0; index2++) {
            value1_9.operation1610();
        }
        return value1_9;
    }

    private void operation1841(Vec3d position1_3) {
        Vec3d position2_2 = this.operation1861(position1_3);
        Vec3d position3_3 = this.operation1832(position2_2);
        if (position3_3.lengthSquared() > field4612) {
            this.field4529 = this.field4529.add(position3_3);
            this.field4531 = this.field4527.getDimensions(this.field4527.getPose()).getBoxAt(this.field4529);
        }
        boolean flag4 = !MathHelper.approximatelyEquals(position1_3.x, position3_3.x);
        boolean flag5_2 = !MathHelper.approximatelyEquals(position1_3.z, position3_3.z);
        this.field4540 = flag4 || flag5_2;
        this.field4541 = position1_3.y != position3_3.y;
        this.field4539 = this.field4541 && position1_3.y < 0.0;
        if (!this.isField4542()) {
            this.operation1833();
        }
        if (this.field4539) {
            this.operation1854();
        } else if (position1_3.y < 0.0) {
            this.field4535 = this.field4535 - (float) position1_3.y;
        }
        Vec3d position6 = this.field4530;
        if (this.field4540 || this.field4541) {
            this.field4530 = new Vec3d(flag4 ? 0.0 : position6.x, this.field4539 ? 0.0 : position6.y, flag5_2 ? 0.0 : position6.z);
        }
    }

    private boolean operation1842(BlockPos value1_2, BlockState value2) {
        if (!(Boolean) value2.get(TrapdoorBlock.OPEN)) {
            return false;
        } else {
            BlockState value3 = this.field4527.getEntityWorld().getBlockState(value1_2.down());
            return value3.isOf(Blocks.LADDER) && ((Direction) value3.get(LadderBlock.FACING)).equals(value2.get(TrapdoorBlock.FACING));
        }
    }

    private boolean operation1843(TagKey<Fluid> value1_3, double doubleValue2) {
        if (this.operation1872()) {
            return false;
        } else {
            Box value4_2 = this.field4531.contract(field4639);
            int intValue5 = MathHelper.floor(value4_2.minX);
            int intValue6 = MathHelper.ceil(value4_2.maxX);
            int intValue7 = MathHelper.floor(value4_2.minY);
            int intValue8 = MathHelper.ceil(value4_2.maxY);
            int intValue9 = MathHelper.floor(value4_2.minZ);
            int intValue10_2 = MathHelper.ceil(value4_2.maxZ);
            double doubleValue11 = 0.0;
            boolean flag13_2 = true;
            boolean flag14_2 = false;
            Vec3d position15 = Vec3d.ZERO;
            int intValue16 = 0;
            Mutable value17 = new Mutable();
            for (int index18 = intValue5; index18 < intValue6; index18++) {
                for (int index19 = intValue7; index19 < intValue8; index19++) {
                    for (int index20 = intValue9; index20 < intValue10_2; index20++) {
                        value17.set(index18, index19, index20);
                        FluidState value21 = this.field4527.getEntityWorld().getFluidState(value17);
                        if (value21.isIn(value1_3)) {
                            double doubleValue22_2 = index19 + value21.getHeight(this.field4527.getEntityWorld(), value17);
                            if (doubleValue22_2 >= value4_2.minY) {
                                flag14_2 = true;
                                doubleValue11 = Math.max(doubleValue22_2 - value4_2.minY, doubleValue11);
                                if (flag13_2) {
                                    Vec3d position24 = value21.getVelocity(this.field4527.getEntityWorld(), value17);
                                    if (doubleValue11 < field4640) {
                                        position24 = position24.multiply(doubleValue11);
                                    }
                                    position15 = position15.add(position24);
                                    intValue16++;
                                }
                            }
                        }
                    }
                }
            }
            if (position15.length() > 0.0) {
                if (intValue16 > 0) {
                    position15 = position15.multiply(1.0 / intValue16);
                }
                position15 = position15.multiply(doubleValue2);
                if (Math.abs(this.field4530.x) < field4641 && Math.abs(this.field4530.z) < field4642 && position15.length() < field4643) {
                    position15 = position15.normalize().multiply(field4644);
                }
                this.field4530 = this.field4530.add(position15);
            }
            this.field4545.put(value1_3, doubleValue11);
            return flag14_2;
        }
    }

    private float operation1844() {
        if (this.operation1839(StatusEffects.JUMP_BOOST)) {
            StatusEffectInstance value1_10 = this.operation1868(StatusEffects.JUMP_BOOST);
            return field4632 * (value1_10.getAmplifier() + 1);
        } else {
            return 0.0F;
        }
    }

    private float operation1845() {
        float floatValue1_5 = field4609;
        return this.field4528.field4652.sprint() ? floatValue1_5 + field4610 : floatValue1_5;
    }

    private Vec3d operation1846(Vec3d position1_4, float floatValue2) {
        this.operation1834(this.operation1838(floatValue2), position1_4);
        this.field4530 = this.operation1853(this.field4530);
        this.operation1841(this.field4530);
        Vec3d position3_4 = this.field4530;
        BlockPos value4_3 = this.operation1850(this.field4529);
        BlockState value5_2 = this.operation1855(value4_3);
        if ((this.field4540 || this.field4537) && (this.operation1869() || value5_2 != null && value5_2.isOf(Blocks.POWDER_SNOW) && PowderSnowBlock.canWalkOnPowderSnow(this.field4527))) {
            position3_4 = new Vec3d(position3_4.x, field4602, position3_4.z);
        }
        return position3_4;
    }

    public static RecoveredType138 operation1847(PlayerEntity player0, int intValue1) {
        RecoveredType138 value2_6 = operation1865(player0, RecoveredType138.NestedType508.guessInput(player0));
        for (int index3 = 0; index3 < intValue1; index3++) {
            value2_6.operation1610();
        }
        return value2_6;
    }

    public RecoveredType138 operation1848() {
        return new RecoveredType138(this.field4527, this.field4528, this.field4529, this.field4530, this.field4531, this.field4532, this.field4533, this.field4534, this.field4535, this.field4536, this.field4537, this.field4538, this.field4539, this.field4540, this.field4541, this.field4542, this.field4543, this.field4544, new Object2DoubleArrayMap(this.field4545), new HashSet<>(this.field4546));
    }

    private float operation1849() {
        return field4631 * this.operation1830() + this.operation1844();
    }

    public BlockPos operation1850(Vec3d position1_5) {
        return new BlockPos(MathHelper.floor(position1_5.x), MathHelper.floor(position1_5.y), MathHelper.floor(position1_5.z));
    }

    public void operation1851() {
        this.field4530 = this.field4530.add(0.0, this.operation1849() - this.field4530.y, 0.0);
        if (this.isField4534()) {
            float floatValue1_6 = (float) Math.toRadians(this.field4532);
            this.field4530 = this.field4530.add(-MathHelper.sin(floatValue1_6) * field4618, 0.0, MathHelper.cos(floatValue1_6) * field4619);
        }
    }

    private double operation1852() {
        return this.field4529.y + this.field4527.getStandingEyeHeight();
    }

    private Vec3d operation1853(Vec3d position1_6) {
        if (!this.operation1869()) {
            return position1_6;
        } else {
            this.operation1854();
            double doubleValue2_3 = MathHelper.clamp(position1_6.x, field4620, field4621);
            double doubleValue4_2 = MathHelper.clamp(position1_6.z, field4622, field4623);
            double doubleValue6 = Math.max(position1_6.y, field4624);
            if (doubleValue6 < 0.0 && !this.operation1855(this.operation1850(this.field4529)).isOf(Blocks.SCAFFOLDING) && this.field4527.isHoldingOntoLadder()) {
                doubleValue6 = 0.0;
            }
            return new Vec3d(doubleValue2_3, doubleValue6, doubleValue4_2);
        }
    }

    private void operation1854() {
        this.field4535 = 0.0F;
    }

    public BlockState operation1855(BlockPos value1_4) {
        return this.field4527.getEntityWorld().getBlockState(value1_4);
    }

    public RecoveredType138(PlayerEntity player1, RecoveredType138.NestedType508 value2_2, Vec3d position3, Vec3d position4, Box value5, float floatValue6, float floatValue7, boolean flag8, float floatValue9, int intValue10, boolean flag11, boolean flag12, boolean flag13, boolean flag14, boolean flag15, boolean flag16, boolean flag17, boolean flag18, Object2DoubleMap<TagKey<Fluid>> map19, HashSet<TagKey<Fluid>> set20) {
        this.field4527 = player1;
        this.field4528 = value2_2;
        this.field4529 = position3;
        this.field4530 = position4;
        this.field4531 = value5;
        this.field4532 = floatValue6;
        this.field4533 = floatValue7;
        this.field4534 = flag8;
        this.field4535 = floatValue9;
        this.field4536 = intValue10;
        this.field4537 = flag11;
        this.field4538 = flag12;
        this.field4539 = flag13;
        this.field4540 = flag14;
        this.field4541 = flag15;
        this.field4542 = flag16;
        this.field4543 = flag17;
        this.field4544 = flag18;
        this.field4545 = map19;
        this.field4546 = set20;
    }

    @Override
    public Vec3d operation1611() {
        return this.field4527.getEntityPos();
    }

    private Vec3d operation1856(float floatValue1_3, float floatValue2_2) {
        float floatValue3_2 = (float) (floatValue1_3 * field4645 / field4646);
        float floatValue4 = (float) (-floatValue2_2 * field4647 / field4648);
        float floatValue5 = MathHelper.cos(floatValue4);
        float floatValue6_2 = MathHelper.sin(floatValue4);
        float floatValue7_2 = MathHelper.cos(floatValue3_2);
        float floatValue8_3 = MathHelper.sin(floatValue3_2);
        return new Vec3d(floatValue6_2 * floatValue7_2, -floatValue8_3, floatValue5 * floatValue7_2);
    }

    private void operation1857() {
        this.field4544 = this.field4546.contains(FluidTags.WATER);
        this.field4546.clear();
        double doubleValue1_3 = this.operation1852() - field4638;
        if (!(this.field4527.getVehicle() instanceof AbstractBoatEntity entity3 && !entity3.isSubmergedInWater() && entity3.getBoundingBox().maxY >= doubleValue1_3 && entity3.getBoundingBox().minY <= doubleValue1_3)) {
            BlockPos value7 = BlockPos.ofFloored(this.field4529.x, doubleValue1_3, this.field4529.z);
            FluidState value8 = this.field4527.getEntityWorld().getFluidState(value7);
            double doubleValue5_3 = value7.getY() + value8.getHeight(this.field4527.getEntityWorld(), value7);
            if (doubleValue5_3 > doubleValue1_3) {
                this.field4546.addAll(value8.streamTags().toList());
            }
        }
    }

    private boolean isField4534() {
        return this.field4534;
    }

    private BlockPos operation1859() {
        return BlockPos.ofFloored(this.field4529.x, this.field4531.minY - field4634, this.field4529.z);
    }

    private void operation1860(TagKey<Fluid> value1_5) {
        this.field4530 = this.field4530.add(0.0, field4633, 0.0);
    }

    private Vec3d operation1861(Vec3d position1_7) {
        if (position1_7.y <= 0.0 && this.operation1828()) {
            double doubleValue2_4 = position1_7.x;
            double doubleValue4_3 = position1_7.z;
            double doubleValue6_2;
            for (doubleValue6_2 = field4625; doubleValue2_4 != 0.0 && this.field4527.getEntityWorld().isSpaceEmpty(this.field4527, this.field4531.offset(doubleValue2_4, field4626, 0.0)); doubleValue2_4 += doubleValue2_4 > 0.0 ? -doubleValue6_2 : doubleValue6_2) {
                if (doubleValue2_4 < doubleValue6_2 && doubleValue2_4 >= -doubleValue6_2) {
                    doubleValue2_4 = 0.0;
                    break;
                }
            }
            while (doubleValue4_3 != 0.0 && this.field4527.getEntityWorld().isSpaceEmpty(this.field4527, this.field4531.offset(0.0, field4627, doubleValue4_3))) {
                if (doubleValue4_3 < doubleValue6_2 && doubleValue4_3 >= -doubleValue6_2) {
                    doubleValue4_3 = 0.0;
                    break;
                }
                doubleValue4_3 += doubleValue4_3 > 0.0 ? -doubleValue6_2 : doubleValue6_2;
            }
            while (doubleValue2_4 != 0.0 && doubleValue4_3 != 0.0 && this.field4527.getEntityWorld().isSpaceEmpty(this.field4527, this.field4531.offset(doubleValue2_4, field4628, doubleValue4_3))) {
                doubleValue2_4 = doubleValue2_4 < doubleValue6_2 && doubleValue2_4 >= -doubleValue6_2 ? 0.0 : (doubleValue2_4 > 0.0 ? doubleValue2_4 - doubleValue6_2 : doubleValue2_4 + doubleValue6_2);
                if (doubleValue4_3 < doubleValue6_2 && doubleValue4_3 >= -doubleValue6_2) {
                    doubleValue4_3 = 0.0;
                    break;
                }
                doubleValue4_3 += doubleValue4_3 > 0.0 ? -doubleValue6_2 : doubleValue6_2;
            }
            if (position1_7.x != doubleValue2_4 || position1_7.z != doubleValue4_3) {
                this.field4548 = true;
            }
            if (this.operation1864()) {
                position1_7 = new Vec3d(doubleValue2_4, position1_7.y, doubleValue4_3);
            }
        }
        return position1_7;
    }

    private double operation1862(TagKey<Fluid> value1_6) {
        return this.field4545.getDouble(value1_6);
    }

    private double operation1863() {
        return this.field4527.getStandingEyeHeight() < field4635 ? 0.0 : field4636;
    }

    protected boolean operation1864() {
        return this.field4528.field4652.sneak() || this.field4528.field4649;
    }

    public static RecoveredType138 operation1865(PlayerEntity player0_2, RecoveredType138.NestedType508 value1_7) {
        return new RecoveredType138(player0_2, value1_7, player0_2.getEntityPos(), player0_2.getEntityPos().subtract(new Vec3d(player0_2.lastX, player0_2.lastY, player0_2.lastZ)), player0_2.getBoundingBox(), player0_2.getYaw(), player0_2.getPitch(), player0_2.isSprinting(), (float) player0_2.fallDistance, ((LivingEntityAccessor) player0_2).getNoJumpDelay(), ((LivingEntityAccessor) player0_2).getJumping(), player0_2.isGliding(), player0_2.isOnGround(), player0_2.horizontalCollision, player0_2.verticalCollision, player0_2.isTouchingWater(), player0_2.isSwimming(), player0_2.isSubmergedInWater(), new Object2DoubleArrayMap(((EntityAccessor) player0_2).getFluidHeight()), new HashSet<>(((EntityAccessor) player0_2).getFluidOnEyes()));
    }

    public static RecoveredType138 operation1866(RecoveredType138.NestedType508 value0) {
        ClientPlayerEntity player1_2 = DELUXE_CLIENT.player;
        return new RecoveredType138(player1_2, value0, player1_2.getEntityPos(), player1_2.getVelocity(), player1_2.getBoundingBox(), player1_2.getYaw(), player1_2.getPitch(), player1_2.isSprinting(), (float) player1_2.fallDistance, ((LivingEntityAccessor) player1_2).getNoJumpDelay(), ((LivingEntityAccessor) player1_2).getJumping(), player1_2.isGliding(), player1_2.isOnGround(), player1_2.horizontalCollision, player1_2.verticalCollision, player1_2.isTouchingWater(), player1_2.isSwimming(), player1_2.isSubmergedInWater(), new Object2DoubleArrayMap(((EntityAccessor) player1_2).getFluidHeight()), new HashSet<>(((EntityAccessor) player1_2).getFluidOnEyes()));
    }

    private void operation1867() {
        if (this.field4543) {
            this.field4543 = this.isField4534() && this.isField4542() && !this.field4527.hasVehicle();
        } else {
            this.field4543 = this.isField4534() && this.operation1871() && !this.field4527.hasVehicle() && this.field4527.getEntityWorld().getFluidState(this.operation1850(this.field4529)).isIn(FluidTags.WATER);
        }
    }

    private StatusEffectInstance operation1868(RegistryEntry<StatusEffect> entry1_3) {
        StatusEffectInstance value2_7 = this.field4527.getStatusEffect(entry1_3);
        return value2_7 != null && value2_7.getDuration() >= this.field4547 ? value2_7 : null;
    }

    public boolean operation1869() {
        BlockPos value1_11 = this.operation1850(this.field4529);
        BlockState value2_8 = this.operation1855(value1_11);
        return value2_8.isIn(BlockTags.CLIMBABLE) ? true : value2_8.getBlock() instanceof TrapdoorBlock && this.operation1842(value1_11, value2_8);
    }

    private boolean isField4542() {
        return this.field4542;
    }

    public boolean operation1871() {
        return this.field4544 && this.isField4542();
    }

    private boolean operation1872() {
        Box value1_12 = this.field4531.expand(1.0);
        int intValue2 = MathHelper.floor(value1_12.minX);
        int intValue3 = MathHelper.ceil(value1_12.maxX);
        int intValue4 = MathHelper.floor(value1_12.minZ);
        int intValue5_2 = MathHelper.ceil(value1_12.maxZ);
        return !this.field4527.getEntityWorld().isRegionLoaded(intValue2, intValue4, intValue3, intValue5_2);
    }

    public static class NestedType508 extends Input {

        public boolean field4649 = false;

        public float field4650;

        public float field4651;

        public PlayerInput field4652;

        public static final double field4653 = 0.121;

        private static final float field4654 = -1.0F;

        private static final float field4655 = -1.0F;

        private static final float field4656 = 0.3F;

        private static final float field4657 = 0.3F;

        private static final double field4658 = 0.014641;

        private static final double field4659 = 0.0025000000000000005;

        public NestedType508(PlayerInput value1_8) {
            this.field4652 = value1_8;
        }

        public static RecoveredType138.NestedType508 fromClientPlayer(PlayerInput value0_2) {
            return new RecoveredType138.NestedType508(value0_2);
        }

        public void update() {
            if (this.field4652.forward() != this.field4652.backward()) {
                this.field4650 = this.field4652.forward() ? 1.0F : field4654;
            } else {
                this.field4650 = 0.0F;
            }
            if (this.field4652.left() == this.field4652.right()) {
                this.field4651 = 0.0F;
            } else {
                this.field4651 = this.field4652.left() ? 1.0F : field4655;
            }
            if (this.field4652.sneak()) {
                this.field4651 = this.field4651 * field4656;
                this.field4650 = this.field4650 * field4657;
            }
        }

        public String toString() {
            return "SimulatedPlayerInput(forwards={" + this.field4652.forward() + "}, backwards={" + this.field4652.backward() + "}, left={" + this.field4652.left() + "}, right={" + this.field4652.right() + "}, jumping={" + this.field4652.jump() + "}, sprinting=" + this.field4652.sprint() + ", slowDown=" + this.field4652.sneak() + ")";
        }

        public static RecoveredType138.NestedType508 guessInput(PlayerEntity player0_3) {
            Vec3d position1_8 = player0_3.getEntityPos().subtract(new Vec3d(player0_3.lastX, player0_3.lastY, player0_3.lastZ));
            double doubleValue2_5 = position1_8.horizontalLengthSquared();
            PlayerInput value4_4 = new PlayerInput(false, false, false, false, !player0_3.isOnGround(), player0_3.isSneaking(), doubleValue2_5 >= field4658);
            if (doubleValue2_5 > field4659) {
                double doubleValue5_4 = RecoveredType251.operation4688(position1_8, player0_3.getYaw());
                double doubleValue7_3 = MathHelper.wrapDegrees(doubleValue5_4);
                value4_4 = RecoveredType251.operation4689(value4_4, doubleValue7_3);
            }
            return new RecoveredType138.NestedType508(value4_4);
        }
    }
}
