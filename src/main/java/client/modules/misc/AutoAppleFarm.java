package client.modules.misc;

import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.mixins.MinecraftClientAccessor3;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.RecoveredType129;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.ChatUtils;
import client.utils.RecoveredType230;
import client.utils.RecoveredType267;
import client.utils.RecoveredType330;
import client.utils.RecoveredType7;
import client.utils.RecoveredType95;
import client.utils.RecoveredType98;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "AutoAppleFarm", description = "Сажает дуб, растит костной мукой, ломает крону мотыгой и ствол топором, чинит мотыгу опытом с аукциона.", category = Category.MISC)
public final class AutoAppleFarm extends Module {

    private static AutoAppleFarm field10352;

    private static final int field10353 = 2;

    private static final int field10354 = 2;

    private static final int field10355 = 1;

    private static final int field10356 = 6;

    private static final int field10357 = 5;

    private static final long field10358 = 500L;

    private static final long field10359 = 150L;

    private static final int field10360 = 16;

    private static final long field10361 = 8000L;

    private static final int field10362 = 64;

    private static final int field10363 = 60;

    private static final int field10364 = 64;

    private static final int field10365 = 4;

    private static final float field10366 = 0.15F;

    private static final float field10367 = 0.9F;

    private static final float field10368 = 90.0F;

    private static final float field10369 = 32.0F;

    private static final float field10370 = 16.0F;

    private static final float field10371 = 45.0F;

    private static final long field10372 = 300L;

    private static final float field10373 = 12.0F;

    public RecoveredType311 field10374;

    public RecoveredType2 field10375;

    private AutoAppleFarm.NestedType491 field10376 = AutoAppleFarm.NestedType491.PLACE_SAPLING;

    private BlockPos field10377;

    private BlockPos field10378;

    private BlockPos field10379;

    private int field10380;

    private int field10381;

    private int field10382;

    private int field10383;

    private Boolean field10384;

    private long field10385;

    private BlockPos field10386;

    private int field10387;

    private int field10388;

    private int field10389;

    private Set<BlockPos> field10390 = new HashSet<>();

    private BlockPos field10391;

    private int field10392;

    private int field10393;

    private int field10394;

    private boolean field10395;

    private final RecoveredType98 field10396 = new RecoveredType98();

    private final RecoveredType98 field10397 = new RecoveredType98();

    private boolean field10398;

    private long field10399;

    private long field10400;

    private long field10401;

    private int field10402;

    private int field10403;

    private Set<Integer> field10404 = new HashSet<>();

    private long field10405;

    private final EventListener<RecoveredType290> field10406 = value1 -> {
        if (this.isEnabled()) {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                if (DELUXE_CLIENT.currentScreen instanceof GameMenuScreen) {
                    this.operation3571();
                } else {
                    this.operation3552();
                    this.operation3599();
                    if (!this.operation3584()) {
                        if (this.field10376 != AutoAppleFarm.NestedType491.PLACE_SAPLING || !this.operation3570()) {
                            if (this.operation3548()) {
                                switch(this.field10376) {
                                    case PLACE_SAPLING:
                                        this.operation3597();
                                        break;
                                    case GROW:
                                        this.operation3593();
                                        break;
                                    case BREAK_LEAVES:
                                        this.operation3536();
                                        break;
                                    case BREAK_LOG:
                                        this.operation3553();
                                }
                            }
                        }
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType202> field10407 = value1_2 -> this.operation3577(value1_2);

    private static final String field10408 = "Рост";

    private static final String field10409 = "Чем растить саженец: костной мукой или зачарованием Озеленитель на мотыге.";

    private static final String field10410 = "Костная мука";

    private static final String field10411 = "Костная мука";

    private static final String field10412 = "Озеленитель";

    private static final String field10413 = "Цена стака опыта";

    private static final String field10414 = "Дороже этого стак опыта на аукционе не покупать.";

    private static final double field10415 = 200000.0;

    private static final double field10416 = 10000.0;

    private static final double field10417 = 1000000.0;

    private static final double field10418 = 10000.0;

    private static final String field10419 = "AutoAppleFarm — Информация";

    private static final float field10420 = 7.0F;

    private static final float field10421 = 10.0F;

    private static final float field10422 = 7.0F;

    private static final float field10423 = 20.0F;

    private static final float field10424 = 7.0F;

    private static final float field10425 = 30.0F;

    private static final float field10426 = 7.0F;

    private static final String TEXT_BUYING_XP = "BUYING XP";

    private static final String TEXT_REPAIRING = "REPAIRING";

    private static final String TEXT_RESTOCKING = "RESTOCKING";

    private static final String TEXT_UNLOADING = "UNLOADING";

    private static final String TEXT_NO_ITEMS = "NO ITEMS";

    private static final String TEXT_WORKING = "WORKING";

    private static final float field10427 = 19.0F;

    private static final String field10428 = "%02d:%02d:%02d";

    private static final long field10429 = 1000L;

    private static final long field10430 = 3600L;

    private static final long field10431 = 1000L;

    private static final long field10432 = 3600L;

    private static final long field10433 = 60L;

    private static final long field10434 = 1000L;

    private static final long field10435 = 60L;

    private static final double field10436 = 10.0;

    private static final long field10437 = 250L;

    private static final String field10438 = "Озеленитель";

    private static final long field10439 = 8000L;

    private static final String field10440 = "Озеленитель";

    private static final String field10441 = "-";

    private static final double field10442 = 0.5;

    private static final double field10443 = 0.5;

    private static final String field10444 = "Озеленитель";

    private static final float field10445 = 32.0F;

    private static final float field10446 = 16.0F;

    private static final float field10447 = 16.0F;

    private static final float field10448 = 32.0F;

    private static final float field10449 = 32.0F;

    private static final float field10450 = 45.0F;

    private static final float field10451 = 45.0F;

    private static final long field10452 = 300L;

    private static final float field10453 = 12.0F;

    private static final float field10454 = 12.0F;

    private static final float field10455 = 0.15F;

    private static final float field10456 = 0.15F;

    private static final long field10457 = 3000L;

    private static final String field10458 = "ah search опыт";

    private static final String field10459 = "Подозрительная цена";

    private static final String field10460 = "Подтверждение покупки";

    private static final String field10461 = "ah search опыт";

    private static final long field10462 = 3000L;

    private static final long field10463 = Long.MAX_VALUE;

    private static final String field10464 = "(?i)§[0-9a-fk-or]";

    private static final String field10465 = "не актуален";

    private static final String field10466 = "(?i)§[0-9a-fk-or]";

    private static final String field10467 = ".*\\[\\s*\\d+\\s*ур.*";

    private static final long field10468 = 400L;

    private static final float field10469 = 0.9F;

    private static final float field10470 = 90.0F;

    private static final float field10471 = 75.0F;

    private static final String field10472 = "Озеленитель";

    private static final double field10473 = Double.MAX_VALUE;

    private static final double field10474 = 0.5;

    private static final double field10475 = 0.5;

    private static final double field10476 = 0.5;

    private static final double field10477 = 0.1;

    private static final String field10478 = "Озеленитель";

    private static final long field10479 = 300L;

    private static final long field10480 = 501L;

    private static final long field10481 = 150L;

    private static final double field10482 = Double.MAX_VALUE;

    private static final double field10483 = Double.MAX_VALUE;

    private static final double field10484 = 0.1;

    private static final String field10485 = "(?i)§[0-9a-fk-or]";

    private static final String field10486 = ".*содержит.*опыт.*";

    private static final String field10487 = "(?i)§[0-9a-fk-or]";

    private static final String field10488 = "не актуален";

    private boolean operation3534(RecoveredType230 value1_3) {
        return Math.abs(MathHelper.wrapDegrees(value1_3.getField15265() - DELUXE_CLIENT.player.getYaw())) <= field10453 && Math.abs(value1_3.getField15266() - DELUXE_CLIENT.player.getPitch()) <= field10454;
    }

    private boolean operation3535(Block value1_4) {
        int intValue2 = (int) Math.floor(DELUXE_CLIENT.player.getX());
        int intValue3 = (int) Math.floor(DELUXE_CLIENT.player.getY());
        int intValue4 = (int) Math.floor(DELUXE_CLIENT.player.getZ());
        Mutable value5 = new Mutable();
        for (int index6 = -5; index6 <= 5; index6++) {
            for (int index7 = -5; index7 <= 5; index7++) {
                for (int index8 = -5; index8 <= 5; index8++) {
                    if (DELUXE_CLIENT.world.getBlockState(value5.set(intValue2 + index6, intValue3 + index7, intValue4 + index8)).isOf(value1_4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void operation3536() {
        BlockPos value1_17 = this.operation3591(Blocks.OAK_LEAVES);
        if (value1_17 != null) {
            this.operation3583(value1_17, field10445);
        } else {
            BlockPos value2_3 = this.operation3535(Blocks.OAK_LEAVES) ? this.operation3591(Blocks.OAK_LOG) : null;
            if (value2_3 != null) {
                this.operation3583(value2_3, field10446);
            } else {
                this.operation3571();
                this.field10376 = AutoAppleFarm.NestedType491.BREAK_LOG;
            }
        }
    }

    private boolean operation3537(int intValue1) {
        if (intValue1 < 0) {
            return false;
        } else if (DELUXE_CLIENT.player.getInventory().getSelectedSlot() != intValue1) {
            if (System.currentTimeMillis() < this.field10399) {
                return false;
            } else {
                this.operation3571();
                RecoveredType118.operation1691(intValue1, false);
                this.field10399 = System.currentTimeMillis() + ThreadLocalRandom.current().nextLong(field10479, field10480);
                this.field10400 = System.currentTimeMillis() + field10481;
                return false;
            }
        } else {
            return System.currentTimeMillis() >= this.field10400;
        }
    }

    private BlockPos operation3538() {
        return this.operation3594(null, Blocks.HOPPER);
    }

    private Direction operation3540(BlockPos value1_5) {
        if (Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).y) > Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).x) && Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).y) > Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).z)) {
            return DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).y >= 0.0 ? Direction.UP : Direction.DOWN;
        } else if (Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).x) >= Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).z)) {
            return DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).x >= 0.0 ? Direction.EAST : Direction.WEST;
        } else {
            return DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_5)).z >= 0.0 ? Direction.SOUTH : Direction.NORTH;
        }
    }

    private long operation3544() {
        return this.field10401 > 0L ? System.currentTimeMillis() - this.field10401 : 0L;
    }

    private int operation3545() {
        return RecoveredType118.operation1686(value0 -> value0.isIn(ItemTags.HOES), 0, 8);
    }

    private String operation3547() {
        if (this.field10394 == 1) {
            return TEXT_BUYING_XP;
        } else if (this.field10394 == 2) {
            return TEXT_REPAIRING;
        } else if (this.field10387 != 0) {
            return TEXT_RESTOCKING;
        } else if (this.field10392 != 0) {
            return TEXT_UNLOADING;
        } else {
            return !this.operation3598() ? TEXT_NO_ITEMS : TEXT_WORKING;
        }
    }

    private boolean operation3548() {
        if (this.operation3598()) {
            return true;
        } else {
            this.operation3571();
            if (System.currentTimeMillis() < this.field10385) {
                return false;
            } else {
                this.field10385 = System.currentTimeMillis() + field10439;
                ChatUtils.operation2016("&8[&bcracked by t.me/readysrs&8] &fВ хотбаре не хватает: &c" + this.operation3575());
                return false;
            }
        }
    }

    private void operation3549(Vec3d position1, float floatValue2) {
        this.operation3581(RecoveredType129.operation1760(position1.subtract(DELUXE_CLIENT.player.getEyePos())), floatValue2);
    }

    public static AutoAppleFarm getInstance() {
        if (field10352 == null) {
            field10352 = new AutoAppleFarm();
        }
        return field10352;
    }

    private boolean operation3551() {
        if (RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) == -1 && !DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            if (DELUXE_CLIENT.currentScreen instanceof GenericContainerScreen value1_22) {
                if (!value1_22.getTitle().getString().contains(field10459) && !value1_22.getTitle().getString().contains(field10460)) {
                    if (!AuctionHelper.getInstance().operation3475(value1_22.getTitle().getString())) {
                        return true;
                    } else {
                        if (this.field10398) {
                            if (!this.field10397.operation3610(field10462)) {
                                return true;
                            }
                            this.field10398 = false;
                        }
                        int intValue6 = -1;
                        long longValue3 = field10463;
                        for (int index5 = 0; index5 < DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 9; index5++) {
                            if (DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).hasStack() && DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack().isOf(Items.EXPERIENCE_BOTTLE) && !AuctionHelper.getInstance().operation3489(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack().getName().getString().replaceAll(field10464, "")).contains(field10465) && !AuctionHelper.getInstance().operation3489(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack().getName().getString().replaceAll(field10466, "")).matches(field10467) && !((LoreComponent) DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack().getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT)).lines().stream().anyMatch(value0_2 -> AuctionHelper.getInstance().operation3489(value0_2.getString().replaceAll(field10485, "")).matches(field10486)) && AutoMine.getInstance().operation792(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack()) && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack()) >= 0 && !(AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack()) > this.field10375.getValueRestored2128()) && AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack()) < longValue3) {
                                intValue6 = index5;
                                longValue3 = AuctionHelper.getInstance().operation3474(DELUXE_CLIENT.player.currentScreenHandler.getSlot(index5).getStack());
                            }
                        }
                        if (intValue6 != -1) {
                            RecoveredType118.operation1675(intValue6, 0, SlotActionType.PICKUP, false);
                            this.field10398 = true;
                            this.field10397.operation3616();
                            this.field10396.operation3616();
                            return true;
                        } else {
                            if (this.field10396.operation3610(field10468)) {
                                RecoveredType118.operation1675(DELUXE_CLIENT.player.currentScreenHandler.slots.size() - 36 - 5, 0, SlotActionType.PICKUP, false);
                                this.field10396.operation3616();
                            }
                            return true;
                        }
                    }
                } else if (DELUXE_CLIENT.player.currentScreenHandler.slots.stream().anyMatch(value0_3 -> value0_3.hasStack() && AuctionHelper.getInstance().operation3489(value0_3.getStack().getName().getString().replaceAll(field10487, "")).contains(field10488))) {
                    DELUXE_CLIENT.player.closeHandledScreen();
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(field10461);
                    this.field10398 = false;
                    this.field10396.operation3616();
                    return true;
                } else {
                    RecoveredType118.operation1675(0, 0, SlotActionType.QUICK_MOVE, false);
                    this.field10396.operation3616();
                    return true;
                }
            } else {
                if (this.field10396.operation3610(field10457)) {
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(field10458);
                    this.field10396.operation3616();
                }
                return true;
            }
        } else {
            if (DELUXE_CLIENT.currentScreen != null) {
                DELUXE_CLIENT.player.closeHandledScreen();
            }
            this.field10398 = false;
            this.field10394 = 2;
            this.field10396.operation3616();
            return true;
        }
    }

    private void operation3552() {
        for (ItemEntity entity2 : DELUXE_CLIENT.world.getEntitiesByClass(ItemEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field10436), value0_4 -> value0_4.getStack().isOf(Items.APPLE))) {
            if (this.field10404.add(entity2.getId())) {
                this.field10402 = this.field10402 + entity2.getStack().getCount();
            }
        }
    }

    private void operation3553() {
        BlockPos value1_18 = this.operation3591(Blocks.OAK_LOG);
        if (value1_18 == null) {
            this.operation3571();
            this.operation3608();
            this.field10380 = 16;
        } else {
            this.operation3583(value1_18, field10447);
        }
    }

    private void operation3554() {
        this.field10394 = 0;
        this.field10398 = false;
        if (DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE) && RecoveredType118.operation1695(0, 35) != -1) {
            RecoveredType121.getInstance().operation1746(RecoveredType118.operation1695(0, 35), 40, 1);
        }
        this.operation3582();
    }

    private boolean operation3555() {
        if (DELUXE_CLIENT.currentScreen != null) {
            DELUXE_CLIENT.player.closeHandledScreen();
        }
        if (!DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty() && RecoveredType118.operation1695(0, 35) != -1) {
            RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), 0, SlotActionType.PICKUP, false);
            return true;
        } else if (this.operation3578() == -1 || this.operation3580(DELUXE_CLIENT.player.getInventory().getStack(this.operation3578())) >= field10469) {
            this.operation3554();
            return false;
        } else if (!this.operation3537(this.operation3578())) {
            return true;
        } else if (DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            this.operation3605(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), field10470));
            if (DELUXE_CLIENT.player.getPitch() < field10471) {
                return true;
            } else {
                ((MinecraftClientAccessor3) DELUXE_CLIENT).setRightClickDelay(0);
                RecoveredType118.operation1673(Hand.OFF_HAND);
                DELUXE_CLIENT.player.swingHand(Hand.OFF_HAND);
                return true;
            }
        } else if (RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) != -1) {
            if (!RecoveredType121.getInstance().operation1734()) {
                RecoveredType121.getInstance().operation1746(RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE), 40, 1);
            }
            return true;
        } else {
            this.field10394 = 1;
            this.field10398 = false;
            this.field10396.operation3616();
            return true;
        }
    }

    private int operation3556() {
        int intValue1_3 = 0;
        for (int index2 = 0; index2 < 36; index2++) {
            if (DELUXE_CLIENT.player.getInventory().getStack(index2).isEmpty()) {
                intValue1_3++;
            }
        }
        return intValue1_3;
    }

    private boolean operation3557(BlockPos value1_6) {
        return DELUXE_CLIENT.world.getBlockState(value1_6).isOf(Blocks.GRASS_BLOCK) || DELUXE_CLIENT.world.getBlockState(value1_6).isOf(Blocks.DIRT) || DELUXE_CLIENT.world.getBlockState(value1_6).isOf(Blocks.COARSE_DIRT) || DELUXE_CLIENT.world.getBlockState(value1_6).isOf(Blocks.ROOTED_DIRT);
    }

    private int operation3559() {
        int intValue1_4 = -1;
        for (int index2_2 = 0; index2_2 < 9; index2_2++) {
            if (DELUXE_CLIENT.player.getInventory().getStack(index2_2).isOf(Items.OAK_SAPLING) && (intValue1_4 == -1 || DELUXE_CLIENT.player.getInventory().getStack(index2_2).getCount() > DELUXE_CLIENT.player.getInventory().getStack(intValue1_4).getCount())) {
                intValue1_4 = index2_2;
            }
        }
        return intValue1_4;
    }

    private boolean operation3560() {
        if (this.field10392 == 0) {
            if (RecoveredType118.operation1695(0, 35) != -1 && this.operation3556() > 4) {
                return false;
            } else if (!this.operation3606()) {
                return false;
            } else {
                this.field10391 = this.operation3538();
                if (this.field10391 == null) {
                    return false;
                } else {
                    this.operation3571();
                    this.field10392 = 1;
                    this.field10393 = 0;
                    return true;
                }
            }
        } else if (this.field10392 == 1) {
            if (this.operation3573()) {
                this.field10392 = 2;
                this.field10393 = 0;
                return true;
            } else {
                this.operation3566(Vec3d.ofCenter(this.field10391));
                if (this.field10393 % 5 == 0) {
                    this.operation3607(this.field10391);
                }
                if (++this.field10393 > 60) {
                    this.field10392 = 0;
                }
                return true;
            }
        } else if (this.field10392 == 2) {
            if (!this.operation3573()) {
                this.field10392 = 0;
                return true;
            } else if (this.operation3606() && this.field10393 <= 200) {
                if (this.field10393++ % 2 == 0 && this.operation3588() != null) {
                    RecoveredType118.operation1677(this.operation3588(), 0, SlotActionType.QUICK_MOVE, false);
                }
                return true;
            } else {
                this.field10392 = 3;
                return true;
            }
        } else {
            RecoveredType118.operation1687(false);
            this.field10391 = null;
            this.field10392 = 0;
            return true;
        }
    }

    private AutoAppleFarm() {
        this.field10374 = this.addSetting(new RecoveredType311(field10408, field10409, field10410, field10411, field10412));
        this.field10375 = this.addSetting(new RecoveredType2(field10413, field10414, field10415, field10416, field10417, field10418));
    }

    private void operation3566(Vec3d position1_2) {
        this.operation3549(position1_2, field10448);
    }

    private boolean operation3567(Vec3d position1_3) {
        return this.operation3534(RecoveredType129.operation1760(position1_3.subtract(DELUXE_CLIENT.player.getEyePos())));
    }

    private boolean operation3568(BlockHitResult value1_7) {
        if (!this.operation3595(value1_7.getBlockPos())) {
            return false;
        } else {
            DELUXE_CLIENT.crosshairTarget = value1_7;
            if (!DELUXE_CLIENT.interactionManager.interactBlock(DELUXE_CLIENT.player, Hand.MAIN_HAND, value1_7).isAccepted()) {
                return false;
            } else {
                DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
                return true;
            }
        }
    }

    @Override
    protected void onDisable() {
        this.operation3571();
        this.field10394 = 0;
        this.field10398 = false;
        this.field10387 = 0;
        this.field10388 = 0;
        this.field10386 = null;
        this.field10392 = 0;
        this.field10393 = 0;
        this.field10391 = null;
        this.field10401 = 0L;
        this.operation3582();
        if (this.field10384 != null && DELUXE_CLIENT.options != null) {
            DELUXE_CLIENT.options.pauseOnLostFocus = this.field10384;
            this.field10384 = null;
        }
    }

    private boolean operation3570() {
        return this.operation3560() ? true : this.operation3600();
    }

    private void operation3571() {
        if (DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.interactionManager.isBreakingBlock()) {
            DELUXE_CLIENT.interactionManager.cancelBlockBreaking();
        }
        if (DELUXE_CLIENT.options != null) {
            DELUXE_CLIENT.options.attackKey.setPressed(false);
        }
        this.field10378 = null;
    }

    private float operation3572() {
        return 2.0F + ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().size() * field10427;
    }

    private boolean operation3573() {
        return DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler;
    }

    private boolean operation3574(int intValue1_2) {
        if (DELUXE_CLIENT.player.getInventory().getStack(intValue1_2).isEmpty()) {
            return true;
        } else if (DELUXE_CLIENT.player.getInventory().getStack(intValue1_2).isIn(ItemTags.HOES) || DELUXE_CLIENT.player.getInventory().getStack(intValue1_2).isIn(ItemTags.AXES)) {
            return true;
        } else {
            return DELUXE_CLIENT.player.getInventory().getStack(intValue1_2).isOf(Items.BONE_MEAL) ? !this.field10374.operation5067(field10438) : DELUXE_CLIENT.player.getInventory().getStack(intValue1_2).isOf(Items.OAK_SAPLING) && intValue1_2 == this.operation3559();
        }
    }

    private String operation3575() {
        String text1 = "";
        if (RecoveredType118.operation1686(value0_5 -> value0_5.isIn(ItemTags.HOES), 0, 8) == -1) {
            text1 = text1 + "мотыга, ";
        }
        if (RecoveredType118.operation1686(value0_6 -> value0_6.isIn(ItemTags.AXES), 0, 8) == -1) {
            text1 = text1 + "топор, ";
        }
        if (RecoveredType118.operation1686(value0_7 -> value0_7.isOf(Items.OAK_SAPLING), 0, 8) == -1) {
            text1 = text1 + "саженец дуба, ";
        }
        if (!this.field10374.operation5067(field10440) && RecoveredType118.operation1686(value0_8 -> value0_8.isOf(Items.BONE_MEAL), 0, 8) == -1) {
            text1 = text1 + "костная мука, ";
        }
        return text1.isEmpty() ? field10441 : text1.substring(0, text1.length() - 2);
    }

    private Slot operation3576(Item value1_8) {
        if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value2_5) {
            for (Slot value4 : value2_5.slots) {
                if (value4.id < value2_5.getRows() * 9 && value4.hasStack() && value4.getStack().isOf(value1_8)) {
                    return value4;
                }
            }
            return null;
        } else {
            return null;
        }
    }

    private void operation3577(RecoveredType202 value1_9) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.isEnabled()) {
            RecoveredType267.operation4841(RecoveredType95.SEMI, field10419, value1_9.getField5233() / 2.0F, this.operation3572(), field10420, RecoveredType7.field399);
            RecoveredType267.operation4841(RecoveredType95.SEMI, "Текущее состояние: " + this.operation3547(), value1_9.getField5233() / 2.0F, this.operation3572() + field10421, field10422, RecoveredType7.field399);
            RecoveredType267.operation4841(RecoveredType95.SEMI, "Налутано яблок: " + this.field10402, value1_9.getField5233() / 2.0F, this.operation3572() + field10423, field10424, RecoveredType7.field399);
            RecoveredType267.operation4841(RecoveredType95.SEMI, "Время работы: " + operation3579(this.operation3544()), value1_9.getField5233() / 2.0F, this.operation3572() + field10425, field10426, RecoveredType7.field399);
        }
    }

    private int operation3578() {
        return this.field10395 ? this.operation3609() : this.operation3545();
    }

    private static String operation3579(long longValue0) {
        return String.format(field10428, longValue0 / field10429 / field10430, longValue0 / field10431 % field10432 / field10433, longValue0 / field10434 % field10435);
    }

    private float operation3580(ItemStack itemStack1) {
        return !itemStack1.isEmpty() && itemStack1.isDamageable() && itemStack1.getMaxDamage() > 0 ? 1.0F - (float) itemStack1.getDamage() / itemStack1.getMaxDamage() : 1.0F;
    }

    @Override
    protected void onEnable() {
        if (DELUXE_CLIENT.options != null) {
            this.field10384 = DELUXE_CLIENT.options.pauseOnLostFocus;
            DELUXE_CLIENT.options.pauseOnLostFocus = false;
        }
        this.field10401 = System.currentTimeMillis();
        this.field10402 = 0;
        this.field10403 = DELUXE_CLIENT.player != null ? RecoveredType118.operation1672(Items.APPLE) : 0;
        this.field10385 = 0L;
        this.field10399 = 0L;
        this.field10400 = 0L;
        this.field10405 = 0L;
        this.field10404.clear();
        this.field10390.clear();
        this.operation3608();
    }

    private void operation3581(RecoveredType230 value1_10, float floatValue2_2) {
        RecoveredType330.getInstance().operation3019(value1_10, new RecoveredType171(floatValue2_2, floatValue2_2, field10450, field10451), field10452);
    }

    private void operation3582() {
        RecoveredType330.getInstance().operation3026();
        if (DELUXE_CLIENT.player != null) {
            DELUXE_CLIENT.player.setYaw(RecoveredType230.operation4555());
            DELUXE_CLIENT.player.setPitch(RecoveredType230.operation4553());
            DELUXE_CLIENT.player.headYaw = RecoveredType230.operation4555();
            DELUXE_CLIENT.player.bodyYaw = RecoveredType230.operation4555();
            DELUXE_CLIENT.player.lastYaw = RecoveredType230.operation4555();
            DELUXE_CLIENT.player.lastPitch = RecoveredType230.operation4553();
        }
    }

    private void operation3583(BlockPos value1_11, float floatValue2_3) {
        if (!this.operation3595(value1_11)) {
            this.operation3589();
        } else {
            this.operation3549(Vec3d.ofCenter(value1_11), floatValue2_3);
            BlockHitResult value3 = this.operation3604();
            if (value3 == null) {
                this.operation3589();
            } else {
                int intValue4_2;
                if (DELUXE_CLIENT.world.getBlockState(value3.getBlockPos()).isOf(Blocks.OAK_LEAVES)) {
                    intValue4_2 = this.operation3545();
                } else {
                    if (!DELUXE_CLIENT.world.getBlockState(value3.getBlockPos()).isOf(Blocks.OAK_LOG)) {
                        this.operation3589();
                        return;
                    }
                    intValue4_2 = this.operation3609();
                }
                if (intValue4_2 == -1) {
                    this.operation3589();
                } else if (!this.operation3537(intValue4_2)) {
                    this.operation3589();
                } else {
                    this.field10378 = value3.getBlockPos().toImmutable();
                    if (DELUXE_CLIENT.currentScreen == null && DELUXE_CLIENT.isWindowFocused()) {
                        DELUXE_CLIENT.options.attackKey.setPressed(true);
                    } else {
                        DELUXE_CLIENT.options.attackKey.setPressed(false);
                        DELUXE_CLIENT.interactionManager.updateBlockBreakingProgress(value3.getBlockPos(), value3.getSide());
                        DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
                    }
                }
            }
        }
    }

    private boolean operation3584() {
        if (this.field10394 != 0) {
            this.operation3571();
            return this.field10394 == 1 ? this.operation3551() : this.operation3555();
        } else {
            if (this.operation3545() != -1 && this.operation3580(DELUXE_CLIENT.player.getInventory().getStack(this.operation3545())) < field10455) {
                this.field10395 = false;
            } else {
                if (this.operation3609() == -1 || !(this.operation3580(DELUXE_CLIENT.player.getInventory().getStack(this.operation3609())) < field10456)) {
                    return false;
                }
                this.field10395 = true;
            }
            this.field10394 = RecoveredType118.operation1680(Items.EXPERIENCE_BOTTLE) == -1 && !DELUXE_CLIENT.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE) ? 1 : 2;
            this.field10398 = false;
            this.field10396.operation3616();
            return true;
        }
    }

    private BlockPos operation3586() {
        BlockPos value1_19 = null;
        double doubleValue2 = field10482;
        for (int index4 = -1; index4 <= 1; index4++) {
            for (int index5_2 = -1; index5_2 <= 1; index5_2++) {
                BlockPos value6 = new BlockPos((int) Math.floor(DELUXE_CLIENT.player.getX()) + index4, (int) Math.floor(DELUXE_CLIENT.player.getY()) - 1, (int) Math.floor(DELUXE_CLIENT.player.getZ()) + index5_2);
                if (this.operation3557(value6) && (DELUXE_CLIENT.world.getBlockState(value6.up()).isAir() || DELUXE_CLIENT.world.getBlockState(value6.up()).isOf(Blocks.OAK_SAPLING)) && DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value6)) <= DELUXE_CLIENT.player.getBlockInteractionRange() && DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value6)) < doubleValue2) {
                    doubleValue2 = DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value6));
                    value1_19 = value6.up().toImmutable();
                }
            }
        }
        return value1_19;
    }

    private Slot operation3588() {
        if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value1_23) {
            for (Slot value3_2 : value1_23.slots) {
                if (value3_2.id >= value1_23.getRows() * 9 && value3_2.hasStack()) {
                    if (this.operation3603(value3_2.getStack())) {
                        return value3_2;
                    }
                    if (value3_2.getStack().isOf(Items.OAK_SAPLING) && RecoveredType118.operation1672(Items.OAK_SAPLING) - value3_2.getStack().getCount() >= 64) {
                        return value3_2;
                    }
                }
            }
            return null;
        } else {
            return null;
        }
    }

    private void operation3589() {
        if (DELUXE_CLIENT.options != null) {
            DELUXE_CLIENT.options.attackKey.setPressed(false);
        }
    }

    private BlockPos operation3591(Block value1_12) {
        BlockPos value2_4 = null;
        double doubleValue3 = field10483;
        int intValue5 = (int) Math.floor(DELUXE_CLIENT.player.getX());
        int intValue6_2 = (int) Math.floor(DELUXE_CLIENT.player.getY());
        int intValue7 = (int) Math.floor(DELUXE_CLIENT.player.getZ());
        Vec3d position8 = DELUXE_CLIENT.player.getEyePos();
        double doubleValue9 = DELUXE_CLIENT.player.getBlockInteractionRange() - field10484;
        Mutable value11 = new Mutable();
        for (int index12 = -5; index12 <= 5; index12++) {
            for (int index13 = -5; index13 <= 5; index13++) {
                for (int index14 = -5; index14 <= 5; index14++) {
                    value11.set(intValue5 + index12, intValue6_2 + index13, intValue7 + index14);
                    if (DELUXE_CLIENT.world.getBlockState(value11).isOf(value1_12)) {
                        double doubleValue15 = position8.distanceTo(Vec3d.ofCenter(value11));
                        if (doubleValue15 <= doubleValue9 && doubleValue15 < doubleValue3) {
                            doubleValue3 = doubleValue15;
                            value2_4 = value11.toImmutable();
                        }
                    }
                }
            }
        }
        return value2_4;
    }

    private int operation3592() {
        return this.field10374.operation5067(field10444) ? this.operation3545() : RecoveredType118.operation1686(value0_9 -> value0_9.isOf(Items.BONE_MEAL), 0, 8);
    }

    private void operation3593() {
        if (this.field10377 == null || !DELUXE_CLIENT.world.getBlockState(this.field10377).isOf(Blocks.OAK_SAPLING)) {
            this.field10376 = AutoAppleFarm.NestedType491.BREAK_LEAVES;
        } else if (this.field10381 > 0) {
            this.field10381--;
        } else if (this.operation3595(this.field10377)) {
            if (this.operation3592() != -1) {
                boolean flag1 = this.operation3537(this.operation3592());
                this.operation3566(Vec3d.ofCenter(this.field10377));
                if (flag1 && this.operation3567(Vec3d.ofCenter(this.field10377))) {
                    this.operation3568(this.operation3601(this.field10377, Direction.UP));
                    this.field10381 = 1;
                }
            }
        }
    }

    private BlockPos operation3594(Set<BlockPos> set1, Block value2) {
        BlockPos value3_3 = null;
        double doubleValue4 = field10473;
        for (int index6_2 = -5; index6_2 <= 5; index6_2++) {
            for (int index7_2 = -5; index7_2 <= 5; index7_2++) {
                for (int index8_2 = -5; index8_2 <= 5; index8_2++) {
                    BlockPos value9 = DELUXE_CLIENT.player.getBlockPos().add(index6_2, index7_2, index8_2);
                    if ((DELUXE_CLIENT.world.getBlockState(value9).isOf(Blocks.CHEST) || DELUXE_CLIENT.world.getBlockState(value9).isOf(Blocks.TRAPPED_CHEST)) && (set1 == null || !set1.contains(value9)) && (value2 == null || DELUXE_CLIENT.world.getBlockState(value9.down()).isOf(value2)) && this.operation3595(value9) && DELUXE_CLIENT.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(value9)) < doubleValue4) {
                        doubleValue4 = DELUXE_CLIENT.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(value9));
                        value3_3 = value9.toImmutable();
                    }
                }
            }
        }
        return value3_3;
    }

    private boolean operation3595(BlockPos value1_13) {
        return DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value1_13)) <= DELUXE_CLIENT.player.getBlockInteractionRange() - field10477;
    }

    private void operation3597() {
        this.operation3571();
        if (this.field10380 > 0) {
            this.field10380--;
        } else if (this.field10379 != null) {
            if (this.field10382 > 0) {
                this.field10382--;
            } else if (DELUXE_CLIENT.world.getBlockState(this.field10379).isOf(Blocks.OAK_SAPLING)) {
                this.field10377 = this.field10379.toImmutable();
                this.field10379 = null;
                this.field10383 = 0;
                this.field10376 = AutoAppleFarm.NestedType491.GROW;
            } else {
                this.field10379 = null;
                this.field10383++;
                this.field10380 = 2;
                if (this.field10383 >= 6) {
                    this.field10383 = 0;
                    this.field10380 = 20;
                }
            }
        } else {
            BlockPos value1_20 = this.operation3586();
            if (value1_20 != null) {
                if (DELUXE_CLIENT.world.getBlockState(value1_20).isOf(Blocks.OAK_LOG) || DELUXE_CLIENT.world.getBlockState(value1_20).isOf(Blocks.OAK_LEAVES)) {
                    this.field10376 = AutoAppleFarm.NestedType491.BREAK_LEAVES;
                } else if (DELUXE_CLIENT.world.getBlockState(value1_20).isOf(Blocks.OAK_SAPLING)) {
                    this.field10377 = value1_20.toImmutable();
                    this.field10376 = AutoAppleFarm.NestedType491.GROW;
                } else if (DELUXE_CLIENT.world.getBlockState(value1_20).isAir()) {
                    if (this.operation3557(value1_20.down()) && this.operation3595(value1_20.down())) {
                        if (RecoveredType118.operation1686(value0_10 -> value0_10.isOf(Items.OAK_SAPLING), 0, 8) != -1) {
                            boolean flag2 = this.operation3537(RecoveredType118.operation1686(value0_11 -> value0_11.isOf(Items.OAK_SAPLING), 0, 8));
                            this.operation3566(Vec3d.ofCenter(value1_20.down()).add(0.0, field10442, 0.0));
                            if (flag2 && this.operation3567(Vec3d.ofCenter(value1_20.down()).add(0.0, field10443, 0.0))) {
                                if (!this.operation3568(this.operation3601(value1_20.down(), Direction.UP))) {
                                    this.field10383++;
                                    this.field10380 = 2;
                                    if (this.field10383 >= 6) {
                                        this.field10383 = 0;
                                        this.field10380 = 20;
                                    }
                                } else {
                                    this.field10379 = value1_20.toImmutable();
                                    this.field10382 = 2;
                                    this.field10380 = 1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean operation3598() {
        return RecoveredType118.operation1686(value0_12 -> value0_12.isIn(ItemTags.HOES), 0, 8) != -1 && RecoveredType118.operation1686(value0_13 -> value0_13.isIn(ItemTags.AXES), 0, 8) != -1 && RecoveredType118.operation1686(value0_14 -> value0_14.isOf(Items.OAK_SAPLING), 0, 8) != -1 && (this.field10374.operation5067(field10478) || RecoveredType118.operation1686(value0_15 -> value0_15.isOf(Items.BONE_MEAL), 0, 8) != -1);
    }

    private void operation3599() {
        if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            if (System.currentTimeMillis() >= this.field10405) {
                if (RecoveredType118.operation1695(9, 35) != -1) {
                    for (int index1 = 0; index1 < 9; index1++) {
                        if (!this.operation3574(index1)) {
                            RecoveredType118.operation1675(RecoveredType118.operation1692(index1), 0, SlotActionType.QUICK_MOVE, false);
                            this.field10405 = System.currentTimeMillis() + field10437;
                            return;
                        }
                    }
                }
            }
        }
    }

    private boolean operation3600() {
        if (this.field10387 == 0) {
            if (this.field10374.operation5067(field10472)) {
                return false;
            } else if (RecoveredType118.operation1672(Items.BONE_MEAL) > 64) {
                return false;
            } else {
                this.field10386 = this.operation3594(this.field10390, null);
                if (this.field10386 == null) {
                    return false;
                } else {
                    this.operation3571();
                    this.field10389 = RecoveredType118.operation1672(Items.BONE_MEAL) + 64 * ThreadLocalRandom.current().nextInt(3, 6);
                    this.field10387 = 1;
                    this.field10388 = 0;
                    return true;
                }
            }
        } else if (this.field10387 == 1) {
            if (this.operation3573()) {
                this.field10387 = 2;
                this.field10388 = 0;
                return true;
            } else {
                this.operation3566(Vec3d.ofCenter(this.field10386));
                if (this.field10388 % 5 == 0) {
                    this.operation3607(this.field10386);
                }
                if (++this.field10388 > 60) {
                    this.field10390.add(this.field10386);
                    this.field10387 = 0;
                }
                return true;
            }
        } else if (this.field10387 == 2) {
            if (!this.operation3573()) {
                this.field10387 = 0;
                return true;
            } else if (RecoveredType118.operation1672(Items.BONE_MEAL) >= this.field10389 || this.field10388 > 200) {
                this.field10387 = 3;
                return true;
            } else if (this.operation3576(Items.BONE_MEAL) == null) {
                if (RecoveredType118.operation1672(Items.BONE_MEAL) <= 64) {
                    this.field10390.add(this.field10386);
                }
                this.field10387 = 3;
                return true;
            } else {
                if (this.field10388++ % 2 == 0) {
                    RecoveredType118.operation1677(this.operation3576(Items.BONE_MEAL), 0, SlotActionType.QUICK_MOVE, false);
                }
                return true;
            }
        } else {
            RecoveredType118.operation1687(false);
            this.field10386 = null;
            this.field10387 = 0;
            return true;
        }
    }

    private BlockHitResult operation3601(BlockPos value1_14, Direction value2_2) {
        return new BlockHitResult(Vec3d.ofCenter(value1_14).add(value2_2.getOffsetX() * field10474, value2_2.getOffsetY() * field10475, value2_2.getOffsetZ() * field10476), value2_2, value1_14, false);
    }

    private boolean operation3603(ItemStack itemStack1_2) {
        return itemStack1_2.isOf(Items.OAK_LEAVES) || itemStack1_2.isOf(Items.OAK_LOG) || itemStack1_2.isOf(Items.STICK) || itemStack1_2.isOf(Items.APPLE);
    }

    private BlockHitResult operation3604() {
        BlockHitResult value1_21 = DELUXE_CLIENT.world.raycast(new RaycastContext(DELUXE_CLIENT.player.getEyePos(), DELUXE_CLIENT.player.getEyePos().add(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).operation4552().multiply(DELUXE_CLIENT.player.getBlockInteractionRange())), ShapeType.OUTLINE, FluidHandling.NONE, DELUXE_CLIENT.player));
        if (value1_21.getType() != Type.BLOCK) {
            return null;
        } else {
            return !DELUXE_CLIENT.world.getBlockState(value1_21.getBlockPos()).isOf(Blocks.OAK_LEAVES) && !DELUXE_CLIENT.world.getBlockState(value1_21.getBlockPos()).isOf(Blocks.OAK_LOG) ? null : value1_21;
        }
    }

    private void operation3605(RecoveredType230 value1_15) {
        this.operation3581(value1_15, field10449);
    }

    private boolean operation3606() {
        return RecoveredType118.operation1672(Items.OAK_LOG) > 0 || RecoveredType118.operation1672(Items.OAK_LEAVES) > 0 || RecoveredType118.operation1672(Items.STICK) > 0 || RecoveredType118.operation1672(Items.APPLE) > 0 || RecoveredType118.operation1672(Items.OAK_SAPLING) > 64;
    }

    private void operation3607(BlockPos value1_16) {
        DELUXE_CLIENT.crosshairTarget = this.operation3601(value1_16, this.operation3540(value1_16));
        DELUXE_CLIENT.interactionManager.interactBlock(DELUXE_CLIENT.player, Hand.MAIN_HAND, this.operation3601(value1_16, this.operation3540(value1_16)));
        DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
    }

    private void operation3608() {
        this.field10376 = AutoAppleFarm.NestedType491.PLACE_SAPLING;
        this.field10377 = null;
        this.field10378 = null;
        this.field10379 = null;
        this.field10380 = 0;
        this.field10381 = 0;
        this.field10382 = 0;
        this.field10383 = 0;
    }

    private int operation3609() {
        return RecoveredType118.operation1686(value0_16 -> value0_16.isIn(ItemTags.AXES), 0, 8);
    }

    private static enum NestedType491 {

        PLACE_SAPLING, GROW, BREAK_LEAVES, BREAK_LOG
    }
}
