package client.modules.misc;

import client.events.EventBus;
import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.mixins.MinecraftClientAccessor3;
import client.mixins.MinecraftClientMixin7;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType311;
import client.ui.ClickGuiScreen;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType120;
import client.utils.RecoveredType129;
import client.utils.EventListener;
import client.utils.RecoveredType170;
import client.utils.RecoveredType171;
import client.utils.ChatUtils;
import client.utils.RecoveredType189;
import client.utils.RecoveredType230;
import client.utils.RecoveredType267;
import client.utils.RecoveredType307;
import client.utils.RecoveredType330;
import client.utils.RecoveredType51;
import client.utils.RecoveredType7;
import client.utils.RecoveredType95;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.client.gui.screen.ingame.CraftingScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.TradeOffer;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.ChunkSection;

@ModuleInfo(name = "AutoVillager", description = "Обходит жителей, скупает товар за изумруды, крафтит блоки и сдаёт их в сундук.", category = Category.MISC)
public final class AutoVillager extends Module {

    private static AutoVillager field6276;

    private static final Pattern field6277 = Pattern.compile(AutoVillager.field6520);

    private static final int field6278 = 128;

    private static final double field6279 = 9.0;

    private static final double field6280 = 4.0;

    private static final int field6281 = 100;

    private static final int field6282 = 8;

    private static final int field6283 = 6;

    private static final int field6284 = 30;

    private static final int field6285 = 30;

    private static final int field6286 = 600;

    private static final int field6287 = 20;

    private static final int field6288 = 3;

    private static final int field6289 = 10;

    private static final int field6290 = 12;

    private static final int field6291 = 12;

    private static final int field6292 = 3;

    private static final double field6293 = 2.5;

    private static final int field6294 = 16;

    private static final int field6295 = 2;

    private static final int field6296 = 10;

    private static final long field6297 = 90000L;

    private static final long field6298 = 300000L;

    private static final int field6299 = 400;

    private static final int field6300 = 1200;

    private static final int field6301 = 100;

    private static final int field6302 = 5;

    private static final int field6303 = 10;

    private static final int field6304 = 6;

    private static final int field6305 = 3;

    private static final int field6306 = 80;

    private static final int field6307 = 2;

    private static final int field6308 = 60;

    private static final int field6309 = 10;

    private static final int field6310 = 30;

    private static final int field6311 = 8;

    private static final int field6312 = 8;

    private static final double field6313 = 6.0;

    private static final int field6314 = 30;

    private static final int field6315 = 600;

    private static final int field6316 = 20;

    private static final int field6317 = 6;

    private static final int field6318 = 256;

    private static final int field6319 = 4;

    private static final int field6320 = 0;

    private static final String[] field6321 = new String[] { AutoVillager.field6521, AutoVillager.field6522, AutoVillager.field6523, AutoVillager.field6524, AutoVillager.field6525, AutoVillager.field6526, AutoVillager.field6527, AutoVillager.field6528, AutoVillager.field6529, AutoVillager.field6530, AutoVillager.field6531 };

    private static final String[] field6322 = new String[] { AutoVillager.field6532, AutoVillager.field6533 };

    public RecoveredType311 field6323;

    private int field6324;

    public BooleanSetting field6325;

    private RecoveredType307 field6326 = new RecoveredType307();

    private BlockPos field6327;

    private BlockPos field6328;

    private BlockPos field6329;

    private BlockPos field6330;

    private LivingEntity field6331;

    private boolean field6332;

    private boolean field6333;

    private boolean field6334;

    private boolean field6335;

    private int field6336;

    private int field6337;

    private int field6338;

    private int field6339;

    private int field6340;

    private int field6341;

    private int field6342;

    private int field6343;

    private boolean field6344;

    private boolean field6345;

    private boolean field6346;

    private boolean field6347;

    private boolean field6348;

    private BlockPos field6349;

    private long field6350;

    private long field6351;

    private int field6352;

    private int field6353;

    private int field6354;

    private int field6355;

    private int field6356;

    private int field6357;

    private int field6358;

    private int field6359;

    private int field6360;

    private int field6361;

    private int field6362;

    private int field6363;

    private int field6364;

    private int field6365;

    private int field6366;

    private int field6367;

    private int field6368;

    private int field6369;

    private int field6370;

    private int field6371;

    private boolean field6372;

    private int field6373;

    private int field6374;

    private Vec3d field6375;

    private float field6376;

    private float field6377;

    private float field6378;

    private float field6379;

    private float field6380;

    private float field6381;

    private float field6382;

    private long field6383;

    private long field6384;

    private long field6385;

    private boolean field6386;

    private long field6387;

    private long field6388;

    private Set<UUID> field6389;

    private Set<UUID> field6390;

    private HashMap<UUID, Integer> field6391;

    private boolean field6392;

    private boolean field6393;

    private BlockPos field6394;

    private int field6395;

    private int field6396;

    private final EventListener<RecoveredType290> field6397;

    private final EventListener<RecoveredType202> field6398;

    private final EventListener<RecoveredType145> field6399;

    private static final int field6400 = Integer.MAX_VALUE;

    private static final String field6401 = "Обмен";

    private static final String field6402 = "Что выкупать у жителей.";

    private static final String field6403 = "Золото";

    private static final String field6404 = "Золото";

    private static final String field6405 = "Слеза Гаста";

    private static final String field6406 = "Использовать еду";

    private static final String field6407 = "Есть из левой руки во время работы и ожидания перезахода.";

    private static final String field6408 = "AutoVillager — Информация";

    private static final float field6409 = 7.0F;

    private static final String field6410 = "Текущее состояние: WORKING";

    private static final float field6411 = 10.0F;

    private static final float field6412 = 7.0F;

    private static final float field6413 = 20.0F;

    private static final float field6414 = 7.0F;

    private static final float field6415 = 31.0F;

    private static final float field6416 = 7.0F;

    private static final float field6417 = 19.0F;

    private static final String field6418 = "Перезаход через: %d:%02d";

    private static final long field6419 = 999L;

    private static final long field6420 = 1000L;

    private static final long field6421 = 999L;

    private static final long field6422 = 1000L;

    private static final String field6423 = "Перезапуск через: %d:%02d";

    private static final long field6424 = 999L;

    private static final long field6425 = 1000L;

    private static final long field6426 = 999L;

    private static final long field6427 = 1000L;

    private static final long field6428 = 300000L;

    private static final String field6429 = "%02d:%02d:%02d";

    private static final long field6430 = 1000L;

    private static final long field6431 = 3600L;

    private static final long field6432 = 1000L;

    private static final long field6433 = 3600L;

    private static final long field6434 = 60L;

    private static final long field6435 = 1000L;

    private static final long field6436 = 60L;

    private static final double field6437 = 128.0;

    private static final String field6438 = "(?i)§[0-9a-fk-or]";

    private static final double field6439 = 2.5;

    private static final double field6440 = 0.0025;

    private static final String TEXT_SHOP = "shop";

    private static final String field6441 = "стою рядом, клик не открывает";

    private static final String field6442 = "не смог подойти";

    private static final String field6443 = "стою рядом, клик не открывает";

    private static final String field6444 = "не смог подойти";

    private static final double field6445 = 0.1;

    private static final double field6446 = 0.5;

    private static final double field6447 = 0.5;

    private static final double field6448 = 0.5;

    private static final double field6449 = 0.5;

    private static final double field6450 = 0.5;

    private static final double field6451 = 0.5;

    private static final double field6452 = 6.0;

    private static final double field6453 = 0.0025;

    private static final double field6454 = Double.MAX_VALUE;

    private static final double field6455 = 16384.0;

    private static final double field6456 = Double.MAX_VALUE;

    private static final double field6457 = 16384.0;

    private static final String field6458 = "#stop";

    private static final String field6459 = "Слеза Гаста";

    private static final String field6460 = "Слеза Гаста";

    private static final double field6461 = 128.0;

    private static final double field6462 = 128.0;

    private static final float field6463 = 260.0F;

    private static final float field6464 = 620.0F;

    private static final float field6465 = 252.0F;

    private static final float field6466 = 274.0F;

    private static final float field6467 = 14.0F;

    private static final float field6468 = 24.0F;

    private static final float field6469 = 13.0F;

    private static final float field6470 = 21.0F;

    private static final float field6471 = 0.04F;

    private static final float field6472 = 0.12F;

    private static final float field6473 = -1.0F;

    private static final float field6474 = 0.4F;

    private static final float field6475 = 0.9F;

    private static final double field6476 = 0.62;

    private static final double field6477 = 0.1;

    private static final double field6478 = 0.1;

    private static final double field6479 = 0.1;

    private static final float field6480 = -90.0F;

    private static final float field6481 = 90.0F;

    private static final float field6482 = 220.0F;

    private static final float field6483 = 0.78F;

    private static final float field6484 = 0.001F;

    private static final float field6485 = 1.25F;

    private static final float field6486 = 1.2F;

    private static final float field6487 = 1.2F;

    private static final float field6488 = 0.001F;

    private static final float field6489 = 0.68F;

    private static final float field6490 = 0.68F;

    private static final float field6491 = 1.5F;

    private static final float field6492 = 2.5F;

    private static final float field6493 = 4.0F;

    private static final float field6494 = 30.0F;

    private static final float field6495 = 30.0F;

    private static final long field6496 = 1000L;

    private static final float field6497 = -90.0F;

    private static final float field6498 = 90.0F;

    private static final float field6499 = -90.0F;

    private static final float field6500 = 90.0F;

    private static final double field6501 = 128.0;

    private static final double field6502 = Double.MAX_VALUE;

    private static final double field6503 = Double.MAX_VALUE;

    private static final double field6504 = 100.0;

    private static final double field6505 = 100.0;

    private static final double field6506 = 100.0;

    private static final double field6507 = 100.0;

    private static final double field6508 = Double.MAX_VALUE;

    private static final double field6509 = 128.0;

    private static final long field6510 = 5000L;

    private static final String TEXT_HUB = "hub";

    private static final long field6511 = 90000L;

    private static final int field6512 = Integer.MAX_VALUE;

    private static final String field6513 = "Сундук не найден в радиусе 128 блоков — сдача пропускается.";

    private static final String field6514 = "Верстак не найден в радиусе 128 блоков — крафт блоков пропускаю.";

    private static final float field6515 = 3.0F;

    private static final double field6516 = 4.0;

    private static final double field6517 = 9.0;

    private static final double field6518 = 0.0025;

    private static final String field6519 = "У проверочного жителя нет нужного трейда — цикл уйдёт в хаб на перезаход.";

    private static final String field6520 = "\\d+";

    private static final String field6521 = "#set allowBreak false";

    private static final String field6522 = "#set allowPlace false";

    private static final String field6523 = "#set allowSprint true";

    private static final String field6524 = "#set sprintInWater true";

    private static final String field6525 = "#set allowParkour true";

    private static final String field6526 = "#set allowDiagonalDescend true";

    private static final String field6527 = "#set allowDownward true";

    private static final String field6528 = "#set costHeuristic 3.5";

    private static final String field6529 = "#set primaryTimeoutMS 100";

    private static final String field6530 = "#set movementTimeoutTicks 40";

    private static final String field6531 = "#set freeLook true";

    private static final String field6532 = "#set allowBreak true";

    private static final String field6533 = "#set allowPlace true";

    private boolean operation2238(Vec3d position1, LivingEntity entity2) {
        for (Vec3d position6 : new Vec3d[] { entity2.getEyePos(), entity2.getBoundingBox().getCenter() }) {
            if (DELUXE_CLIENT.world.raycast(new RaycastContext(position1, position6, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player)).getType() == Type.MISS) {
                return true;
            }
        }
        return false;
    }

    private void operation2239(LivingEntity entity1) {
        if (this.field6385 == 0L) {
            this.field6385 = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.field6383 > this.field6384) {
            this.field6383 = System.currentTimeMillis();
            this.field6384 = (long) RecoveredType51.operation1108(field6463, field6464);
            this.field6378 = RecoveredType51.operation1108(field6465, field6466);
            this.field6379 = RecoveredType51.operation1108(field6467, field6468);
            this.field6380 = RecoveredType51.operation1108(field6469, field6470);
            this.field6381 = RecoveredType51.operation1108(field6471, field6472) * (ThreadLocalRandom.current().nextBoolean() ? 1.0F : field6473);
            this.field6382 = RecoveredType51.operation1108(field6474, field6475);
        }
        RecoveredType230 value2_7 = RecoveredType129.operation1760(entity1.getEntityPos().add(0.0, MathHelper.clamp(entity1.getHeight() * field6476, field6477, Math.max(field6478, entity1.getHeight() - field6479)), 0.0).subtract(DELUXE_CLIENT.player.getEyePos()));
        float floatValue3 = MathHelper.wrapDegrees(value2_7.getField15265() - DELUXE_CLIENT.player.getYaw());
        float floatValue4 = MathHelper.clamp(value2_7.getField15266(), field6480, field6481) - DELUXE_CLIENT.player.getPitch();
        float floatValue5 = (float) Math.hypot(floatValue3, floatValue4);
        float floatValue6 = this.field6378 * (float) RecoveredType189.field12316.operation4309(RecoveredType51.operation1090(floatValue5 / this.field6379)) * MathHelper.lerp(MathHelper.clamp((float) (System.currentTimeMillis() - this.field6385) / field6482, 0.0F, 1.0F), field6483, 1.0F);
        this.field6376 = this.field6376 + MathHelper.clamp(floatValue6 * (floatValue5 < field6484 ? 0.0F : floatValue3 / floatValue5) * field6485 - this.field6376, -this.field6380 * field6486, this.field6380 * field6487);
        this.field6377 = this.field6377 + MathHelper.clamp(floatValue6 * (floatValue5 < field6488 ? 0.0F : floatValue4 / floatValue5) + this.field6376 * this.field6381 - this.field6377, -this.field6380 * field6489, this.field6380 * field6490);
        this.field6376 = MathHelper.clamp(this.field6376, -Math.abs(floatValue3), Math.abs(floatValue3));
        this.field6377 = MathHelper.clamp(this.field6377, -Math.abs(floatValue4) - Math.abs(this.field6376 * this.field6381), Math.abs(floatValue4) + Math.abs(this.field6376 * this.field6381));
        if (floatValue5 < this.field6382) {
            this.field6376 = this.field6377 = 0.0F;
        }
        RecoveredType330.getInstance().operation3019(value2_7, new RecoveredType171(Math.min(Math.abs(this.field6376), RecoveredType12.operation651(value2_7, 1.0F, field6491)), Math.min(Math.abs(this.field6377), RecoveredType12.operation669(value2_7, field6492, field6493)), field6494, field6495), field6496);
    }

    private LivingEntity operation2241() {
        if (this.field6331 == null) {
            return null;
        } else if (DELUXE_CLIENT.world.getEntityById(this.field6331.getId()) instanceof LivingEntity entity1_5 && entity1_5.isAlive()) {
            this.field6331 = entity1_5;
            return entity1_5;
        } else {
            this.field6331 = (LivingEntity) DELUXE_CLIENT.world.getEntitiesByClass(MerchantEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field6501), value1x -> value1x.isAlive() && value1x.getUuid().equals(this.field6331.getUuid())).stream().findFirst().orElse(null);
            return this.field6331;
        }
    }

    private long operation2242() {
        return this.field6387 > 0L ? System.currentTimeMillis() - this.field6387 : 0L;
    }

    private LivingEntity operation2243() {
        return DELUXE_CLIENT.world.getEntitiesByClass(MerchantEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field6462), value1 -> value1.isAlive() && !this.field6389.contains(value1.getUuid()) && this.field6391.getOrDefault(value1.getUuid(), -1) > 0).stream().max(Comparator.comparingInt(value1_2 -> this.field6391.getOrDefault(value1_2.getUuid(), -1))).orElse(null);
    }

    private void operation2244() {
        DELUXE_CLIENT.player.networkHandler.sendPacket(new LookAndOnGround(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch(), DELUXE_CLIENT.player.isOnGround(), DELUXE_CLIENT.player.horizontalCollision));
    }

    private boolean operation2245(Item value1_3) {
        return value1_3 == Items.GOLD_INGOT || value1_3 == Items.GOLD_BLOCK || value1_3 == this.operation2341();
    }

    private boolean operation2246() {
        int intValue1 = 0;
        for (int index2 = 0; index2 < 36; index2++) {
            if (DELUXE_CLIENT.player.getInventory().getStack(index2).isEmpty()) {
                if (++intValue1 > 10) {
                    return false;
                }
            }
        }
        return intValue1 <= 10;
    }

    private void operation2249() {
        if (DELUXE_CLIENT.player.isSneaking()) {
            DELUXE_CLIENT.player.setSneaking(false);
        }
    }

    private void operation2250(RecoveredType307.NestedType618 value1_4) {
        value1_4.operation2787(RecoveredType290.class, value1x_2 -> {
            if (!this.isEnabled()) {
                return true;
            } else {
                this.field6335 = true;
                this.field6360 = 0;
                this.field6355 = 0;
                this.field6356 = 0;
                this.field6357 = 0;
                this.field6358 = 0;
                this.field6359 = 0;
                this.field6361 = 0;
                this.operation2276();
                this.field6331 = null;
                return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
            }
        });
        value1_4.operation2787(RecoveredType290.class, value1x_3 -> {
            if (!this.isEnabled()) {
                return true;
            } else {
                this.field6331 = this.operation2275(false);
                if (this.field6331 != null) {
                    this.operation2328();
                    this.field6360 = 0;
                    return true;
                } else {
                    return ++this.field6360 >= 5;
                }
            }
        });
        this.operation2359(value1_4);
        this.operation2258(value1_4);
        value1_4.operation2787(RecoveredType290.class, value1x_4 -> {
            if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_13) {
                if (((MerchantScreenHandler) value2_13.getScreenHandler()).getRecipes() != null && !((MerchantScreenHandler) value2_13.getScreenHandler()).getRecipes().isEmpty()) {
                    this.field6361 = 0;
                    return true;
                } else {
                    return ++this.field6361 >= 10;
                }
            } else {
                return true;
            }
        });
        value1_4.operation2787(RecoveredType290.class, value1x_5 -> {
            if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_14 && ((MerchantScreenHandler) value2_14.getScreenHandler()).getRecipes() != null && !((MerchantScreenHandler) value2_14.getScreenHandler()).getRecipes().isEmpty()) {
                this.field6335 = this.operation2308((MerchantScreenHandler) value2_14.getScreenHandler()) >= 0;
                if (!this.field6335) {
                    ChatUtils.operation2021(field6519);
                }
            }
            this.operation2354();
            return true;
        });
    }

    private void operation2252() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.currentScreen == null) {
            if (this.operation2323(DELUXE_CLIENT.player.getOffHandStack()) && this.operation2257(DELUXE_CLIENT.player.getOffHandStack()) || DELUXE_CLIENT.player.isUsingItem() && DELUXE_CLIENT.player.getActiveHand() == Hand.OFF_HAND) {
                if (DELUXE_CLIENT.player.isUsingItem() && DELUXE_CLIENT.player.getActiveHand() == Hand.OFF_HAND) {
                    DELUXE_CLIENT.options.useKey.setPressed(true);
                    this.field6348 = true;
                } else {
                    RecoveredType118.operation1673(Hand.OFF_HAND);
                    DELUXE_CLIENT.options.useKey.setPressed(true);
                    this.field6348 = true;
                }
            } else {
                this.operation2260();
            }
        }
    }

    private void operation2256() {
        this.field6363 = 1;
        this.field6364 = 0;
        this.field6365 = 0;
        this.field6366 = 0;
    }

    private boolean operation2257(ItemStack itemStack1) {
        if (itemStack1.get(DataComponentTypes.FOOD) == null) {
            return false;
        } else {
            return ((FoodComponent) itemStack1.get(DataComponentTypes.FOOD)).canAlwaysEat() ? DELUXE_CLIENT.player.getHungerManager().isNotFull() : DELUXE_CLIENT.player.getHungerManager().getFoodLevel() <= 17;
        }
    }

    private void operation2258(RecoveredType307.NestedType618 value1_5) {
        value1_5.operation2787(RecoveredType290.class, value1x_6 -> {
            if (!this.isEnabled() || this.field6331 == null) {
                return true;
            } else if (!this.field6393) {
                return true;
            } else if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen) {
                this.field6357 = 0;
                return true;
            } else if (this.operation2241() == null) {
                return true;
            } else {
                this.operation2249();
                if (this.field6357 % 3 == 0) {
                    this.operation2386(this.operation2241());
                }
                return DELUXE_CLIENT.currentScreen instanceof MerchantScreen || ++this.field6357 >= 30;
            }
        });
        value1_5.operation2787(RecoveredType290.class, value1x_7 -> {
            if (!this.isEnabled() || this.field6331 == null) {
                return true;
            } else if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen) {
                RecoveredType330.getInstance().operation3026();
                this.field6361 = 0;
                return true;
            } else {
                return ++this.field6361 >= 10;
            }
        });
    }

    private boolean operation2259(TradeOffer value1_6, Item value2) {
        return !value1_6.getSellItem().isEmpty() && value1_6.getSellItem().isOf(value2);
    }

    private void operation2260() {
        if (this.field6348) {
            DELUXE_CLIENT.options.useKey.setPressed(InputUtil.isKeyPressed(DELUXE_CLIENT.getWindow(), DELUXE_CLIENT.options.useKey.getDefaultKey().getCode()));
            this.field6348 = false;
        }
    }

    private int operation2261(ScreenHandler value1_7) {
        return value1_7 instanceof GenericContainerScreenHandler value2_15 ? value2_15.getRows() * 9 : Math.max(0, value1_7.slots.size() - 36);
    }

    private BlockPos operation2262(Predicate<BlockState> value1_8) {
        BlockPos value2_8 = null;
        double doubleValue3 = field6454;
        for (int index5 = DELUXE_CLIENT.player.getChunkPos().x - 9; index5 <= DELUXE_CLIENT.player.getChunkPos().x + 9; index5++) {
            for (int index6 = DELUXE_CLIENT.player.getChunkPos().z - 9; index6 <= DELUXE_CLIENT.player.getChunkPos().z + 9; index6++) {
                if (DELUXE_CLIENT.world.isChunkLoaded(index5, index6)) {
                    for (int index7 = 0; index7 < DELUXE_CLIENT.world.getChunk(index5, index6).getSectionArray().length; index7++) {
                        ChunkSection value8 = DELUXE_CLIENT.world.getChunk(index5, index6).getSectionArray()[index7];
                        if (!value8.isEmpty() && value8.hasAny(value1_8)) {
                            for (int index9 = 0; index9 < 16; index9++) {
                                for (int index10 = 0; index10 < 16; index10++) {
                                    for (int index11 = 0; index11 < 16; index11++) {
                                        if (value1_8.test(value8.getBlockState(index9, index10, index11)) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(new BlockPos(index5 * 16 + index9, DELUXE_CLIENT.world.sectionIndexToCoord(index7) * 16 + index10, index6 * 16 + index11))) > field6455) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(new BlockPos(index5 * 16 + index9, DELUXE_CLIENT.world.sectionIndexToCoord(index7) * 16 + index10, index6 * 16 + index11))) >= doubleValue3)) {
                                            doubleValue3 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(new BlockPos(index5 * 16 + index9, DELUXE_CLIENT.world.sectionIndexToCoord(index7) * 16 + index10, index6 * 16 + index11)));
                                            value2_8 = new BlockPos(index5 * 16 + index9, DELUXE_CLIENT.world.sectionIndexToCoord(index7) * 16 + index10, index6 * 16 + index11);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return value2_8;
    }

    private void operation2263() {
        this.operation2273();
        DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_SHOP);
    }

    private boolean operation2268(MerchantScreen value1_9) {
        if (this.operation2308((MerchantScreenHandler) value1_9.getScreenHandler()) < 0) {
            return false;
        } else if (this.operation2292(value1_9, this.operation2308((MerchantScreenHandler) value1_9.getScreenHandler()))) {
            return true;
        } else {
            ((RecoveredType120) value1_9).deluxe$selectTrade(this.operation2308((MerchantScreenHandler) value1_9.getScreenHandler()));
            return false;
        }
    }

    private boolean operation2270(MerchantScreen value1_10) {
        return ((MerchantScreenHandler) value1_10.getScreenHandler()).getSlot(2) == null || !((MerchantScreenHandler) value1_10.getScreenHandler()).getSlot(2).hasStack() || !((MerchantScreenHandler) value1_10.getScreenHandler()).getSlot(2).getStack().isOf(this.operation2341());
    }

    private Item operation2271() {
        return this.field6323.operation5067(field6460) ? null : this.operation2341();
    }

    private void operation2273() {
        if (this.field6372) {
            this.field6372 = false;
            ChatUtils.operation2017(field6458);
        }
    }

    private LivingEntity operation2275(boolean flag1) {
        return DELUXE_CLIENT.world.getEntitiesByClass(MerchantEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field6509), value2_2 -> value2_2.isAlive() && (!flag1 || !this.field6389.contains(value2_2.getUuid()))).stream().min(Comparator.comparingDouble(value0 -> DELUXE_CLIENT.player.squaredDistanceTo(value0))).orElse(null);
    }

    private void operation2276() {
        if (operation2390()) {
            if (DELUXE_CLIENT.currentScreen instanceof HandledScreen) {
                RecoveredType118.operation1687(true);
                DELUXE_CLIENT.player.closeHandledScreen();
            } else if (DELUXE_CLIENT.currentScreen != null) {
                DELUXE_CLIENT.setScreen(null);
            }
        }
    }

    private boolean operation2277() {
        return RecoveredType118.operation1672(Items.GOLD_BLOCK) > 0;
    }

    private Slot operation2280(ScreenHandler value1_11) {
        Slot value2_9 = null;
        for (Slot value4 : value1_11.slots) {
            if (value4.id >= 10 && value4.hasStack() && value4.getStack().isOf(Items.GOLD_INGOT) && (value2_9 == null || value4.getStack().getCount() > value2_9.getStack().getCount())) {
                value2_9 = value4;
            }
        }
        return value2_9;
    }

    private boolean operation2282() {
        return DELUXE_CLIENT.currentScreen instanceof HandledScreen && DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler;
    }

    private boolean operation2283() {
        return this.operation2375() > this.field6353 || RecoveredType118.operation1672(Items.EMERALD) < this.field6352;
    }

    private boolean operation2285(TradeOffer value1_12) {
        return value1_12.getDisplayedFirstBuyItem().isOf(Items.EMERALD) ? true : value1_12.getDisplayedSecondBuyItem().isOf(Items.EMERALD);
    }

    private boolean operation2286(BlockPos value1_13, BlockPos value2_3) {
        if (!this.operation2327(value1_13) && (value2_3 == null || !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value2_3)) < field6452))) {
            this.field6368++;
            if (DELUXE_CLIENT.player.getEntityPos().squaredDistanceTo(this.field6375) < field6453) {
                this.field6373++;
            } else {
                this.field6373 = 0;
            }
            this.field6375 = DELUXE_CLIENT.player.getEntityPos();
            if (this.field6368 % 20 == 0 && this.field6369 < 6) {
                this.field6369++;
                this.operation2314(value2_3 != null ? value2_3 : value1_13);
            }
            if (this.field6368 > 12) {
                this.operation2353(value2_3 != null ? value2_3 : value1_13);
            }
            if (this.field6368 > 12 && this.field6373 > 12 && this.field6374 >= 3) {
                this.operation2273();
                return true;
            } else if (this.field6368 > 600) {
                this.operation2273();
                return true;
            } else {
                return false;
            }
        } else {
            this.field6368 = 0;
            return true;
        }
    }

    private boolean operation2287(BlockPos value1_14, BlockPos value2_4) {
        this.operation2249();
        RecoveredType330.getInstance().operation3026();
        Direction value3 = this.operation2331(value1_14, value2_4);
        this.operation2372(RecoveredType129.operation1760(Vec3d.ofCenter(value1_14).add(value3.getOffsetX() * field6446, value3.getOffsetY() * field6447, value3.getOffsetZ() * field6448).subtract(DELUXE_CLIENT.player.getEyePos())));
        this.operation2244();
        DELUXE_CLIENT.crosshairTarget = new BlockHitResult(Vec3d.ofCenter(value1_14).add(value3.getOffsetX() * field6449, value3.getOffsetY() * field6450, value3.getOffsetZ() * field6451), value3, value1_14, false);
        ActionResult value4_2 = DELUXE_CLIENT.interactionManager.interactBlock(DELUXE_CLIENT.player, Hand.MAIN_HAND, (BlockHitResult) DELUXE_CLIENT.crosshairTarget);
        DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
        return value4_2.isAccepted();
    }

    private boolean operation2288() {
        return RecoveredType118.operation1672(Items.GOLD_INGOT) > 0 || RecoveredType118.operation1672(Items.GOLD_BLOCK) > 0 || this.operation2375() > 0;
    }

    private void operation2289(ScreenHandler value1_15) {
        for (int index2_2 = 0; index2_2 < 9 && this.operation2280(value1_15) != null && this.operation2280(value1_15).getStack().getCount() >= 9; index2_2++) {
            RecoveredType118.operation1677(this.operation2280(value1_15), 0, SlotActionType.PICKUP, false);
            RecoveredType118.operation1675(-999, 0, SlotActionType.QUICK_CRAFT, false);
            for (int index3 = 1; index3 <= 9; index3++) {
                RecoveredType118.operation1675(index3, 1, SlotActionType.QUICK_CRAFT, false);
            }
            RecoveredType118.operation1675(-999, 2, SlotActionType.QUICK_CRAFT, false);
            this.operation2367(value1_15);
        }
        RecoveredType118.operation1675(0, 0, SlotActionType.QUICK_MOVE, false);
        for (int index4 = 1; index4 <= 9; index4++) {
            if (value1_15.getSlot(index4) != null && value1_15.getSlot(index4).hasStack()) {
                RecoveredType118.operation1675(index4, 0, SlotActionType.QUICK_MOVE, false);
            }
        }
    }

    private void operation2290() {
        this.field6363 = 0;
        this.field6364 = 0;
        this.field6365 = 0;
        this.field6366 = 0;
        this.field6367 = 0;
    }

    @Override
    protected void onEnable() {
        this.field6327 = null;
        this.field6328 = null;
        this.field6329 = null;
        this.field6330 = null;
        this.field6331 = null;
        this.field6332 = false;
        this.field6333 = false;
        this.field6334 = false;
        this.field6335 = true;
        this.field6336 = 0;
        this.field6368 = 0;
        this.field6369 = 0;
        this.field6370 = 0;
        this.field6372 = true;
        this.operation2328();
        this.field6337 = 0;
        this.field6338 = 0;
        this.field6344 = false;
        this.field6345 = false;
        this.field6346 = false;
        this.field6347 = false;
        this.operation2260();
        this.field6350 = 0L;
        this.field6351 = 0L;
        this.field6352 = 0;
        this.field6353 = 0;
        this.field6354 = 0;
        this.field6355 = 0;
        this.field6356 = 0;
        this.field6357 = 0;
        this.field6358 = 0;
        this.field6359 = 0;
        this.field6360 = 0;
        this.field6361 = 0;
        this.field6362 = 0;
        this.operation2290();
        this.field6386 = false;
        this.field6389.clear();
        if (!this.field6392) {
            this.field6390.clear();
            this.field6391.clear();
        }
        this.field6392 = false;
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (this.field6349 == null) {
                this.field6349 = DELUXE_CLIENT.player.getBlockPos().toImmutable();
            }
            if (this.field6387 == 0L) {
                this.field6387 = System.currentTimeMillis();
            }
            this.field6388 = System.currentTimeMillis();
            this.field6326.operation2779(this.operation2300(new RecoveredType307.NestedType618().operation2785(12000)));
        } else {
            this.setEnabledWithCallbacks(false);
        }
    }

    private boolean operation2292(MerchantScreen value1_16, int intValue2) {
        return ((RecoveredType120) value1_16).deluxe$getSelectedIndex() != intValue2 ? false : ((MerchantScreenHandler) value1_16.getScreenHandler()).getSlot(2) != null && ((MerchantScreenHandler) value1_16.getScreenHandler()).getSlot(2).hasStack() && ((MerchantScreenHandler) value1_16.getScreenHandler()).getSlot(2).getStack().isOf(this.operation2341());
    }

    public static boolean operation2293() {
        return field6276 != null && (field6276.field6387 > 0L || field6276.isEnabled() || field6276.field6346);
    }

    private void operation2294(RecoveredType307.NestedType618 value1_17, boolean flag2) {
        value1_17.operation2787(RecoveredType290.class, value2x -> {
            if (!this.isEnabled()) {
                return true;
            } else {
                this.operation2276();
                this.field6336 = 0;
                this.field6339 = 0;
                this.field6340 = 0;
                this.field6341 = 0;
                this.field6342 = field6512;
                this.field6334 = this.operation2288() && (!flag2 || this.operation2246() || this.operation2277());
                if (!this.field6334) {
                    this.field6329 = null;
                    this.field6330 = null;
                    return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
                } else {
                    this.field6329 = this.operation2347();
                    this.field6330 = this.field6329 != null ? this.operation2376(this.field6329) : null;
                    this.field6334 = this.field6329 != null;
                    if (this.field6329 == null && !flag2) {
                        ChatUtils.operation2021(field6513);
                    }
                    return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
                }
            }
        });
        value1_17.operation2787(RecoveredType290.class, value1x_8 -> {
            if (this.isEnabled() && this.field6334) {
                this.field6368 = 0;
                this.field6369 = 0;
                this.field6373 = 0;
                this.field6374 = 0;
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                this.operation2314(this.field6330 != null ? this.field6330 : this.field6329);
                return true;
            } else {
                return true;
            }
        });
        value1_17.operation2787(RecoveredType290.class, value1x_9 -> this.isEnabled() && this.field6334 && this.field6329 != null ? this.operation2286(this.field6329, this.field6330) : true);
        value1_17.operation2787(RecoveredType290.class, value1x_10 -> {
            if (this.field6334) {
                this.operation2273();
            }
            return true;
        });
        value1_17.operation2787(RecoveredType290.class, value1x_11 -> {
            if (!this.isEnabled() || !this.field6334 || this.field6329 == null) {
                return true;
            } else if (this.operation2282()) {
                this.field6336 = 0;
                return true;
            } else if (!this.operation2327(this.field6329)) {
                if (this.field6336 % 20 == 1) {
                    this.operation2314(this.field6330 != null ? this.field6330 : this.field6329);
                }
                return ++this.field6336 >= 30;
            } else {
                if (this.field6336 % 5 == 0) {
                    this.operation2287(this.field6329, this.field6330);
                }
                return ++this.field6336 >= 30;
            }
        });
        value1_17.operation2787(RecoveredType290.class, value1x_12 -> this.operation2371());
        value1_17.operation2787(RecoveredType290.class, value1x_13 -> {
            this.operation2354();
            this.field6334 = false;
            RecoveredType118.operation1685();
            return true;
        });
    }

    private int operation2295(ScreenHandler value1_18) {
        int intValue2_3 = 0;
        for (Slot value4_3 : value1_18.slots) {
            if (value4_3.id >= 10 && value4_3.hasStack() && value4_3.getStack().isOf(Items.GOLD_INGOT)) {
                intValue2_3++;
            }
        }
        return intValue2_3;
    }

    private boolean operation2296() {
        if (this.isEnabled() && this.field6335 && this.field6349 != null) {
            if (DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(this.field6349)) < field6439) {
                if (this.field6386) {
                    this.operation2273();
                }
                this.field6386 = false;
                return true;
            } else if (!this.field6386) {
                this.field6370 = 0;
                this.field6373 = 0;
                this.field6374 = 0;
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                this.operation2314(this.field6349);
                this.field6386 = true;
                return false;
            } else {
                this.field6370++;
                if (DELUXE_CLIENT.player.getEntityPos().squaredDistanceTo(this.field6375) < field6440) {
                    this.field6373++;
                } else {
                    this.field6373 = 0;
                }
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                if (this.field6370 > 12) {
                    this.operation2353(this.field6349);
                }
                if ((this.field6370 <= 12 || this.field6373 <= 12 || this.field6374 < 3) && this.field6370 <= 600) {
                    return false;
                } else {
                    this.operation2273();
                    this.field6386 = false;
                    return true;
                }
            }
        } else {
            this.field6386 = false;
            return true;
        }
    }

    private boolean operation2297() {
        return RecoveredType118.operation1672(Items.EMERALD) >= 16;
    }

    private RecoveredType307.NestedType618 operation2300(RecoveredType307.NestedType618 value1_19) {
        value1_19.operation2787(RecoveredType290.class, value0_2 -> {
            for (String text4 : field6321) {
                ChatUtils.operation2017(text4);
            }
            return true;
        });
        this.operation2250(value1_19);
        this.operation2337(value1_19, () -> !this.field6335);
        this.operation2370(value1_19);
        this.operation2389(value1_19, true);
        int intValue2_4 = this.operation2392() + 2;
        for (int index3_2 = 0; index3_2 < intValue2_4; index3_2++) {
            this.operation2317(value1_19, true);
            this.operation2294(value1_19, true);
            this.operation2305(value1_19);
        }
        this.operation2317(value1_19, false);
        this.operation2294(value1_19, false);
        this.operation2337(value1_19, () -> this.field6335);
        return value1_19;
    }

    private int operation2301() {
        return DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isOf(Items.GOLD_INGOT) ? DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().getCount() : 0;
    }

    private void operation2305(RecoveredType307.NestedType618 value1_20) {
        this.operation2389(value1_20, true);
        value1_20.operation2787(RecoveredType290.class, value1x_14 -> {
            this.field6355 = 0;
            this.field6356 = 0;
            this.field6357 = 0;
            this.field6360 = 0;
            this.field6361 = 0;
            this.field6362 = 0;
            this.operation2276();
            this.field6331 = null;
            return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
        });
        value1_20.operation2787(RecoveredType290.class, value1x_15 -> {
            if (!this.isEnabled()) {
                return true;
            } else if (this.field6335 && !this.operation2332() && !this.operation2360()) {
                this.field6331 = this.operation2275(true);
                if (this.field6331 != null) {
                    this.operation2328();
                    this.field6360 = 0;
                    return true;
                } else {
                    return true;
                }
            } else {
                this.field6331 = null;
                return true;
            }
        });
        this.operation2359(value1_20);
        this.operation2258(value1_20);
        value1_20.operation2787(RecoveredType290.class, value1x_16 -> {
            if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_16) {
                if (this.operation2308((MerchantScreenHandler) value2_16.getScreenHandler()) < 0) {
                    return true;
                } else if (this.operation2268(value2_16)) {
                    this.field6362 = 0;
                    return true;
                } else {
                    return ++this.field6362 >= 6;
                }
            } else {
                return true;
            }
        });
        value1_20.operation2787(RecoveredType290.class, value1x_17 -> {
            if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_17) {
                if (this.operation2308((MerchantScreenHandler) value2_17.getScreenHandler()) < 0) {
                    return true;
                } else if (this.operation2268(value2_17) && this.operation2315(value2_17)) {
                    this.field6352 = RecoveredType118.operation1672(Items.EMERALD);
                    this.field6353 = this.operation2375();
                    this.field6354 = 0;
                    RecoveredType118.operation1677(((MerchantScreenHandler) value2_17.getScreenHandler()).getSlot(2), 0, SlotActionType.QUICK_MOVE, false);
                    return true;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        });
        value1_20.operation2787(RecoveredType290.class, value1x_18 -> {
            if (this.operation2283()) {
                return true;
            } else if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_18) {
                if (this.operation2308((MerchantScreenHandler) value2_18.getScreenHandler()) < 0) {
                    return true;
                } else if (this.operation2270(value2_18)) {
                    return true;
                } else if (this.field6354 < 3) {
                    this.field6354++;
                    if (this.operation2268(value2_18) && this.operation2315(value2_18)) {
                        RecoveredType118.operation1677(((MerchantScreenHandler) value2_18.getScreenHandler()).getSlot(2), 0, SlotActionType.QUICK_MOVE, false);
                        return false;
                    } else {
                        return this.field6354 >= 3;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        });
        value1_20.operation2787(RecoveredType290.class, value1x_19 -> {
            this.operation2330();
            return true;
        });
    }

    private int operation2308(MerchantScreenHandler value1_21) {
        if (value1_21.getRecipes() == null) {
            return -1;
        } else {
            int intValue2_5 = -1;
            int intValue3 = -1;
            for (int index4_2 = 0; index4_2 < value1_21.getRecipes().size(); index4_2++) {
                TradeOffer value5 = (TradeOffer) value1_21.getRecipes().get(index4_2);
                if (value5 != null && !value5.isDisabled() && this.operation2259(value5, this.operation2341()) && (value5.getSellItem().getCount() + (this.operation2285(value5) ? 10000 : 0) > intValue3 || value5.getSellItem().getCount() + (this.operation2285(value5) ? 10000 : 0) == intValue3 && index4_2 < intValue2_5)) {
                    intValue3 = value5.getSellItem().getCount() + (this.operation2285(value5) ? 10000 : 0);
                    intValue2_5 = index4_2;
                }
            }
            return intValue2_5;
        }
    }

    private AutoVillager() {
        this.field6342 = field6400;
        this.field6375 = Vec3d.ZERO;
        this.field6389 = new HashSet<>();
        this.field6390 = new HashSet<>();
        this.field6391 = new HashMap<>();
        this.field6397 = value1_22 -> this.operation2361(value1_22);
        this.field6398 = value1_23 -> this.operation2312(value1_23);
        this.field6399 = value1_24 -> this.operation2321(value1_24);
        this.field6323 = this.addSetting(new RecoveredType311(field6401, field6402, field6403, field6404, field6405));
        this.field6325 = this.addSetting(new BooleanSetting(field6406, field6407, true));
    }

    private static String operation2310(long longValue0) {
        return String.format(field6429, longValue0 / field6430 / field6431, longValue0 / field6432 % field6433 / field6434, longValue0 / field6435 % field6436);
    }

    private void operation2312(RecoveredType202 value1_25) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (this.isEnabled() || this.field6346 || this.field6387 != 0L) {
                RecoveredType267.operation4841(RecoveredType95.SEMI, field6408, value1_25.getField5233() / 2.0F, this.operation2388(), field6409, RecoveredType7.field399);
                RecoveredType267.operation4841(RecoveredType95.SEMI, field6410, value1_25.getField5233() / 2.0F, this.operation2388() + field6411, field6412, RecoveredType7.field399);
                RecoveredType267.operation4841(RecoveredType95.SEMI, "Время работы: " + operation2310(this.operation2242()), value1_25.getField5233() / 2.0F, this.operation2388() + field6413, field6414, RecoveredType7.field399);
                if (this.operation2320() != null) {
                    RecoveredType267.operation4841(RecoveredType95.SEMI, this.operation2320(), value1_25.getField5233() / 2.0F, this.operation2388() + field6415, field6416, RecoveredType7.field399);
                }
            }
        }
    }

    private void operation2314(BlockPos value1_26) {
        RecoveredType330.getInstance().operation3026();
        this.field6372 = true;
        ChatUtils.operation2017("#go " + value1_26.getX() + " " + value1_26.getY() + " " + value1_26.getZ());
    }

    private boolean operation2315(MerchantScreen value1_27) {
        return this.operation2308((MerchantScreenHandler) value1_27.getScreenHandler()) >= 0 && this.operation2292(value1_27, this.operation2308((MerchantScreenHandler) value1_27.getScreenHandler()));
    }

    private void operation2317(RecoveredType307.NestedType618 value1_28, boolean flag2_2) {
        value1_28.operation2787(RecoveredType290.class, value2x_2 -> {
            if (!this.isEnabled()) {
                return true;
            } else {
                this.operation2276();
                this.field6337 = 0;
                this.field6338 = 0;
                this.field6336 = 0;
                this.field6333 = this.operation2381() >= 9 && (!flag2_2 || this.operation2246());
                if (!this.field6333) {
                    this.field6327 = null;
                    this.field6328 = null;
                    return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
                } else {
                    this.field6327 = this.operation2262(value0_3 -> value0_3.isOf(Blocks.CRAFTING_TABLE));
                    this.field6328 = this.field6327 != null ? this.operation2376(this.field6327) : null;
                    this.field6333 = this.field6327 != null;
                    if (this.field6327 == null && !flag2_2) {
                        ChatUtils.operation2021(field6514);
                    }
                    return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
                }
            }
        });
        value1_28.operation2787(RecoveredType290.class, value1x_20 -> {
            if (this.isEnabled() && this.field6333) {
                this.field6368 = 0;
                this.field6369 = 0;
                this.field6373 = 0;
                this.field6374 = 0;
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                this.operation2314(this.field6328 != null ? this.field6328 : this.field6327);
                return true;
            } else {
                return true;
            }
        });
        value1_28.operation2787(RecoveredType290.class, value1x_21 -> this.isEnabled() && this.field6333 && this.field6327 != null ? this.operation2286(this.field6327, this.field6328) : true);
        value1_28.operation2787(RecoveredType290.class, value1x_22 -> {
            if (this.field6333) {
                this.operation2273();
            }
            return true;
        });
        value1_28.operation2787(RecoveredType290.class, value1x_23 -> {
            if (!this.isEnabled() || !this.field6333 || this.field6327 == null) {
                return true;
            } else if (DELUXE_CLIENT.currentScreen instanceof CraftingScreen) {
                this.field6336 = 0;
                return true;
            } else if (!this.operation2327(this.field6327)) {
                if (this.field6336 % 20 == 1) {
                    this.operation2314(this.field6328 != null ? this.field6328 : this.field6327);
                }
                return ++this.field6336 >= 30;
            } else {
                if (this.field6336 % 5 == 0) {
                    this.operation2287(this.field6327, this.field6328);
                }
                return ++this.field6336 >= 30;
            }
        });
        value1_28.operation2787(RecoveredType290.class, value1x_24 -> this.operation2379());
        value1_28.operation2787(RecoveredType290.class, value1x_25 -> {
            this.operation2354();
            this.field6333 = false;
            RecoveredType118.operation1685();
            return true;
        });
    }

    private boolean operation2319(boolean flag1_2) {
        if (!this.isEnabled() || !this.field6335 || this.operation2332() || this.operation2360()) {
            this.operation2290();
            this.field6332 = false;
            return true;
        } else if (flag1_2 && this.field6363 == 0 && this.operation2297()) {
            this.operation2290();
            this.field6332 = false;
            return true;
        } else {
            this.field6332 = true;
            switch(this.field6363) {
                case 0:
                    if (this.field6367 >= 8) {
                        this.operation2290();
                        this.field6332 = false;
                        return true;
                    }
                    this.operation2273();
                    this.operation2276();
                    this.operation2256();
                    return false;
                case 1:
                    if (DELUXE_CLIENT.currentScreen instanceof HandledScreen) {
                        this.field6364 = 0;
                        this.field6363 = 2;
                        return false;
                    } else {
                        this.field6364++;
                        if (this.field6364 <= 3) {
                            return false;
                        } else {
                            if (this.field6364 - 3 == 1 || (this.field6364 - 3) % 80 == 0) {
                                this.operation2263();
                            }
                            if (this.field6364 - 3 >= 640) {
                                this.field6367++;
                                this.field6363 = 0;
                                this.field6364 = 0;
                            }
                            return false;
                        }
                    }
                case 2:
                    if (!(DELUXE_CLIENT.currentScreen instanceof HandledScreen)) {
                        this.field6363 = 0;
                        return false;
                    } else {
                        this.field6364++;
                        if (this.field6364 <= 2) {
                            return false;
                        } else if (this.operation2271() == null) {
                            this.field6363 = 4;
                            this.field6364 = 0;
                            return false;
                        } else {
                            if (this.operation2357(this.operation2271()) == null) {
                                if (this.field6364 >= 62) {
                                    this.field6367++;
                                    this.field6363 = 0;
                                    this.field6364 = 0;
                                }
                                return false;
                            }
                            RecoveredType118.operation1677(this.operation2357(this.operation2271()), 0, SlotActionType.PICKUP, false);
                            this.field6364 = 0;
                            this.field6363 = 4;
                            return false;
                        }
                    }
                case 3:
                default:
                    this.field6363 = 0;
                    return false;
                case 4:
                    if (this.field6365 >= 4) {
                        this.field6363 = 5;
                        this.field6364 = 0;
                        return false;
                    } else if (!(DELUXE_CLIENT.currentScreen instanceof HandledScreen)) {
                        this.field6363 = 0;
                        this.field6364 = 0;
                        return false;
                    } else if (this.field6364 < 10) {
                        this.field6364++;
                        return false;
                    } else {
                        if (this.operation2357(Items.EMERALD) == null) {
                            this.field6366++;
                            if (this.field6366 >= 30) {
                                this.field6366 = 0;
                                this.field6367++;
                                this.field6363 = 0;
                                this.field6364 = 0;
                            }
                            return false;
                        }
                        this.field6366 = 0;
                        this.field6364 = 0;
                        RecoveredType118.operation1677(this.operation2357(Items.EMERALD), 1, SlotActionType.QUICK_MOVE, false);
                        this.field6365++;
                        return false;
                    }
                case 5:
                    if (DELUXE_CLIENT.currentScreen != null) {
                        this.operation2354();
                        return false;
                    } else {
                        RecoveredType118.operation1685();
                        if (this.operation2297()) {
                            this.operation2290();
                            this.field6332 = false;
                            return true;
                        } else {
                            this.field6367++;
                            this.field6365 = 0;
                            this.field6363 = 0;
                            this.field6364 = 0;
                            return false;
                        }
                    }
            }
        }
    }

    private String operation2320() {
        if (this.field6344) {
            return String.format(field6418, (int) ((Math.max(0L, this.field6350 - System.currentTimeMillis()) + field6419) / field6420) / 60, (int) ((Math.max(0L, this.field6350 - System.currentTimeMillis()) + field6421) / field6422) % 60);
        } else {
            return this.field6345 ? String.format(field6423, (int) ((Math.max(0L, this.field6351 - System.currentTimeMillis()) + field6424) / field6425) / 60, (int) ((Math.max(0L, this.field6351 - System.currentTimeMillis()) + field6426) / field6427) % 60) : null;
        }
    }

    private void operation2321(RecoveredType145 value1_29) {
        if (value1_29.operation1880() && value1_29.getField4685() instanceof PlayerPositionLookS2CPacket) {
            if (this.field6347 || this.field6346) {
                if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                    if (this.operation2391() == this.getField6324()) {
                        if (this.operation2392() != 0 || ++this.field6395 >= 200) {
                            this.operation2343();
                        }
                    }
                }
            }
        }
    }

    private boolean operation2323(ItemStack itemStack1_2) {
        return !itemStack1_2.isEmpty() && itemStack1_2.contains(DataComponentTypes.FOOD);
    }

    private boolean operation2327(BlockPos value1_30) {
        return value1_30 != null && DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value1_30)) <= DELUXE_CLIENT.player.getBlockInteractionRange() - field6445;
    }

    private void operation2328() {
        this.field6376 = this.field6377 = 0.0F;
        this.field6383 = this.field6384 = 0L;
        this.field6385 = 0L;
    }

    private void operation2329(ScreenHandler value1_31) {
        for (int index2_3 = 1; index2_3 <= 9 && this.operation2280(value1_31) != null; index2_3++) {
            RecoveredType118.operation1677(this.operation2280(value1_31), 0, SlotActionType.PICKUP, false);
            RecoveredType118.operation1675(index2_3, 0, SlotActionType.PICKUP, false);
        }
        this.operation2367(value1_31);
        RecoveredType118.operation1675(0, 0, SlotActionType.QUICK_MOVE, false);
        for (int index3_3 = 1; index3_3 <= 9; index3_3++) {
            if (value1_31.getSlot(index3_3) != null && value1_31.getSlot(index3_3).hasStack()) {
                RecoveredType118.operation1675(index3_3, 0, SlotActionType.QUICK_MOVE, false);
            }
        }
    }

    private void operation2330() {
        if (this.field6331 != null) {
            this.field6389.add(this.field6331.getUuid());
        }
        this.operation2354();
        RecoveredType118.operation1685();
    }

    private Direction operation2331(BlockPos value1_32, BlockPos value2_5) {
        if (value2_5 == null || value2_5.getX() - value1_32.getX() == 0 && value2_5.getY() - value1_32.getY() == 0 && value2_5.getZ() - value1_32.getZ() == 0) {
            if (Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_32)).x) >= Math.abs(DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_32)).z)) {
                return DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_32)).x >= 0.0 ? Direction.EAST : Direction.WEST;
            } else {
                return DELUXE_CLIENT.player.getEyePos().subtract(Vec3d.ofCenter(value1_32)).z >= 0.0 ? Direction.SOUTH : Direction.NORTH;
            }
        } else if (Math.abs(value2_5.getX() - value1_32.getX()) >= Math.abs(value2_5.getY() - value1_32.getY()) && Math.abs(value2_5.getX() - value1_32.getX()) >= Math.abs(value2_5.getZ() - value1_32.getZ())) {
            return value2_5.getX() - value1_32.getX() >= 0 ? Direction.EAST : Direction.WEST;
        } else if (Math.abs(value2_5.getZ() - value1_32.getZ()) >= Math.abs(value2_5.getY() - value1_32.getY())) {
            return value2_5.getZ() - value1_32.getZ() >= 0 ? Direction.SOUTH : Direction.NORTH;
        } else {
            return value2_5.getY() - value1_32.getY() >= 0 ? Direction.UP : Direction.DOWN;
        }
    }

    private boolean operation2332() {
        int intValue1_2 = 0;
        for (int index2_4 = 0; index2_4 < 36; index2_4++) {
            if (DELUXE_CLIENT.player.getInventory().getStack(index2_4).isEmpty()) {
                if (++intValue1_2 > 2) {
                    return false;
                }
            }
        }
        return intValue1_2 <= 2;
    }

    private boolean operation2333(LivingEntity entity1_2) {
        return this.operation2238(DELUXE_CLIENT.player.getEyePos(), entity1_2);
    }

    private void operation2336(RecoveredType307.NestedType618 value1_33) {
        value1_33.operation2787(RecoveredType290.class, value1x_26 -> {
            this.field6355 = 0;
            this.field6356 = 0;
            this.field6357 = 0;
            this.field6360 = 0;
            this.field6361 = 0;
            this.operation2276();
            this.field6331 = null;
            return DELUXE_CLIENT.currentScreen == null || !(DELUXE_CLIENT.currentScreen instanceof HandledScreen);
        });
        value1_33.operation2787(RecoveredType290.class, value1x_27 -> {
            if (!this.isEnabled()) {
                return true;
            } else if (this.field6335 && !this.operation2360()) {
                this.field6331 = this.operation2362();
                if (this.field6331 != null) {
                    this.operation2328();
                    this.field6360 = 0;
                    return true;
                } else {
                    return !this.field6390.isEmpty() ? true : ++this.field6360 >= 5;
                }
            } else {
                this.field6331 = null;
                return true;
            }
        });
        this.operation2359(value1_33);
        this.operation2258(value1_33);
        value1_33.operation2787(RecoveredType290.class, value1x_28 -> {
            if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_19) {
                if (((MerchantScreenHandler) value2_19.getScreenHandler()).getRecipes() != null && !((MerchantScreenHandler) value2_19.getScreenHandler()).getRecipes().isEmpty()) {
                    this.field6361 = 0;
                    return true;
                } else {
                    return ++this.field6361 >= 10;
                }
            } else {
                return true;
            }
        });
        value1_33.operation2787(RecoveredType290.class, value1x_29 -> {
            if (this.field6331 != null) {
                if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen value2_20) {
                    this.field6391.put(this.field6331.getUuid(), this.operation2342((MerchantScreenHandler) value2_20.getScreenHandler()));
                }
                this.field6390.add(this.field6331.getUuid());
            }
            this.operation2354();
            return true;
        });
    }

    private void operation2337(RecoveredType307.NestedType618 value1_34, BooleanSupplier value2_6) {
        BooleanSupplier value3_2 = () -> value2_6.getAsBoolean() && this.getField6324() > 0;
        value1_34.operation2787(RecoveredType290.class, value2x_3 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else if (!this.isEnabled()) {
                return true;
            } else {
                this.operation2276();
                this.operation2273();
                this.field6343 = 0;
                return true;
            }
        });
        value1_34.operation2787(RecoveredType290.class, value2x_4 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else {
                return this.isEnabled() && this.field6335 ? this.operation2375() <= 0 || ++this.field6343 >= 200 : true;
            }
        });
        value1_34.operation2787(RecoveredType290.class, value2x_5 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else if (!this.isEnabled()) {
                return true;
            } else {
                this.operation2345();
                DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                this.field6344 = true;
                this.field6350 = System.currentTimeMillis() + field6511;
                return true;
            }
        });
        value1_34.operation2787(RecoveredType290.class, value2x_6 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else {
                return !this.isEnabled() ? true : System.currentTimeMillis() >= this.field6350;
            }
        });
        value1_34.operation2787(RecoveredType290.class, value2x_7 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else if (!this.isEnabled()) {
                return true;
            } else {
                this.field6344 = false;
                this.operation2345();
                this.operation2380();
                this.field6347 = true;
                this.field6371 = 0;
                DELUXE_CLIENT.player.networkHandler.sendChatCommand("an" + this.getField6324());
                return true;
            }
        });
        value1_34.operation2787(RecoveredType290.class, value2x_8 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else if (!this.isEnabled()) {
                return true;
            } else if (this.operation2391() == this.getField6324()) {
                return true;
            } else {
                if (++this.field6371 % 400 == 0) {
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand("an" + this.getField6324());
                }
                return this.field6371 >= 1200;
            }
        });
        this.operation2369(value1_34, 3);
        value1_34.operation2787(RecoveredType290.class, value2x_9 -> {
            if (!value3_2.getAsBoolean()) {
                return true;
            } else {
                this.field6344 = false;
                this.field6346 = true;
                this.field6345 = true;
                this.field6351 = System.currentTimeMillis() + field6510;
                this.operation2380();
                this.setEnabledWithCallbacks(false);
                return true;
            }
        });
    }

    private Item operation2341() {
        return this.field6323.operation5067(field6459) ? Items.GHAST_TEAR : Items.GOLD_INGOT;
    }

    private int operation2342(MerchantScreenHandler value1_35) {
        if (value1_35.getRecipes() == null) {
            return -1;
        } else {
            int intValue2_6 = -1;
            for (TradeOffer value4_4 : value1_35.getRecipes()) {
                if (value4_4 != null && !value4_4.isDisabled() && this.operation2259(value4_4, this.operation2341()) && this.operation2285(value4_4) && value4_4.getSellItem().getCount() * 100 / Math.max(1, value4_4.getDisplayedFirstBuyItem().getCount()) > intValue2_6) {
                    intValue2_6 = value4_4.getSellItem().getCount() * 100 / Math.max(1, value4_4.getDisplayedFirstBuyItem().getCount());
                }
            }
            return intValue2_6;
        }
    }

    private void operation2343() {
        if (this.field6347 || this.field6346) {
            if (this.isEnabled()) {
                this.setEnabledWithCallbacks(false);
            }
            this.field6346 = false;
            this.field6345 = false;
            this.field6351 = 0L;
            this.field6347 = false;
            this.field6344 = false;
            this.operation2260();
            this.field6326.operation2780();
            this.operation2380();
            EventBus.getInstance().unsubscribe(this);
            this.field6392 = true;
            this.field6395 = 0;
            this.setEnabledWithCallbacks(true);
        }
    }

    private void operation2345() {
        if (DELUXE_CLIENT.currentScreen instanceof ClickGuiScreen) {
            DELUXE_CLIENT.setScreen(null);
        }
        this.operation2354();
    }

    private BlockPos operation2347() {
        BlockPos value1_49 = null;
        double doubleValue2 = field6456;
        for (int index4_3 = DELUXE_CLIENT.player.getChunkPos().x - 9; index4_3 <= DELUXE_CLIENT.player.getChunkPos().x + 9; index4_3++) {
            for (int index5_2 = DELUXE_CLIENT.player.getChunkPos().z - 9; index5_2 <= DELUXE_CLIENT.player.getChunkPos().z + 9; index5_2++) {
                if (DELUXE_CLIENT.world.isChunkLoaded(index4_3, index5_2)) {
                    for (BlockEntity entity7 : DELUXE_CLIENT.world.getChunk(index4_3, index5_2).getBlockEntities().values()) {
                        if (entity7 instanceof ChestBlockEntity && !(entity7 instanceof TrappedChestBlockEntity) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity7.getPos())) > field6457) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity7.getPos())) >= doubleValue2)) {
                            doubleValue2 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity7.getPos()));
                            value1_49 = entity7.getPos().toImmutable();
                        }
                    }
                }
            }
        }
        return value1_49;
    }

    private boolean operation2351(BlockPos value1_36) {
        return DELUXE_CLIENT.world.getBlockState(value1_36).getCollisionShape(DELUXE_CLIENT.world, value1_36).isEmpty();
    }

    private boolean operation2353(BlockPos value1_37) {
        if (value1_37 != null && this.field6373 > 12 && this.field6374 < 3) {
            this.field6374++;
            this.field6373 = 0;
            this.operation2314(value1_37);
            return true;
        } else {
            return false;
        }
    }

    private void operation2354() {
        if (operation2390()) {
            if (DELUXE_CLIENT.currentScreen instanceof HandledScreen) {
                RecoveredType118.operation1687(true);
                DELUXE_CLIENT.player.closeHandledScreen();
            } else if (DELUXE_CLIENT.currentScreen != null) {
                DELUXE_CLIENT.setScreen(null);
            }
        }
    }

    private Slot operation2357(Item value1_38) {
        if (DELUXE_CLIENT.currentScreen instanceof HandledScreen value2_21) {
            for (int index4_4 = 0; index4_4 < this.operation2261(value2_21.getScreenHandler()); index4_4++) {
                if (value2_21.getScreenHandler().getSlot(index4_4) != null && value2_21.getScreenHandler().getSlot(index4_4).hasStack() && value2_21.getScreenHandler().getSlot(index4_4).getStack().isOf(value1_38)) {
                    return value2_21.getScreenHandler().getSlot(index4_4);
                }
            }
            return null;
        } else {
            return null;
        }
    }

    private void operation2359(RecoveredType307.NestedType618 value1_39) {
        value1_39.operation2787(RecoveredType290.class, value1x_30 -> {
            if (!this.isEnabled() || this.field6331 == null) {
                return true;
            } else if (this.operation2241() == null) {
                return true;
            } else {
                this.field6358 = 0;
                this.field6359 = 0;
                this.field6373 = 0;
                this.field6374 = 0;
                this.field6393 = false;
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                this.field6394 = this.operation2387(this.operation2241());
                this.operation2314(this.field6394);
                return true;
            }
        });
        value1_39.operation2787(RecoveredType290.class, value1x_31 -> {
            if (!this.isEnabled() || this.field6331 == null) {
                return true;
            } else if (this.operation2241() == null) {
                return true;
            } else if (DELUXE_CLIENT.player.squaredDistanceTo(this.operation2241()) < field6516) {
                this.field6358 = 0;
                this.field6393 = true;
                this.operation2273();
                return true;
            } else if (DELUXE_CLIENT.player.squaredDistanceTo(this.operation2241()) < field6517 && this.operation2333(this.operation2241())) {
                this.field6358 = 0;
                this.field6393 = true;
                this.operation2273();
                return true;
            } else {
                this.field6358++;
                if (DELUXE_CLIENT.player.getEntityPos().squaredDistanceTo(this.field6375) < field6518) {
                    this.field6373++;
                } else {
                    this.field6373 = 0;
                }
                this.field6375 = DELUXE_CLIENT.player.getEntityPos();
                if (this.field6358 % 20 == 0 && !this.operation2387(this.operation2241()).equals(this.field6394)) {
                    this.field6359++;
                    this.field6394 = this.operation2387(this.operation2241());
                    this.operation2314(this.field6394);
                }
                if (this.field6358 > 12) {
                    this.operation2353(this.field6394);
                }
                if (DELUXE_CLIENT.player.distanceTo(this.operation2241()) < DELUXE_CLIENT.player.getEntityInteractionRange() + 1.0 && this.operation2333(this.operation2241()) && this.field6358 > 100) {
                    this.field6393 = true;
                    this.operation2273();
                    return true;
                } else if (this.field6358 <= 600 && (this.field6358 <= 12 || this.field6373 <= 12 || this.field6374 < 3)) {
                    return false;
                } else {
                    this.operation2273();
                    return true;
                }
            }
        });
        value1_39.operation2787(RecoveredType290.class, value1x_32 -> {
            if (!this.isEnabled() || this.field6331 == null) {
                return true;
            } else if (!this.field6393) {
                return true;
            } else if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen) {
                return true;
            } else if (this.operation2241() == null) {
                return true;
            } else {
                this.operation2249();
                this.operation2239(this.operation2241());
                if (DELUXE_CLIENT.currentScreen instanceof MerchantScreen) {
                    return true;
                } else if (RecoveredType12.operation660(this.operation2241(), DELUXE_CLIENT.player.getEntityInteractionRange() + 1.0, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch())) {
                    this.field6355 = 0;
                    return true;
                } else if (DELUXE_CLIENT.player.distanceTo(this.operation2241()) < field6515 && this.operation2333(this.operation2241())) {
                    this.field6355++;
                    return this.field6355 >= 6;
                } else {
                    this.field6355 = 0;
                    return ++this.field6356 >= 30;
                }
            }
        });
    }

    private boolean operation2360() {
        return this.field6388 > 0L && System.currentTimeMillis() - this.field6388 >= field6428;
    }

    private void operation2361(RecoveredType290 value1_40) {
        if (this.operation2391() > 0) {
            this.field6324 = this.operation2391();
        }
        if (!this.field6325.isValueRestored1601() || !this.field6347 && (!this.field6346 || System.currentTimeMillis() >= this.field6351) && !this.isEnabled()) {
            if (this.field6348) {
                this.operation2260();
            }
        } else {
            this.operation2252();
        }
        if (this.field6346) {
            if (System.currentTimeMillis() >= this.field6351) {
                if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                    if (this.operation2391() == this.getField6324()) {
                        if (this.operation2392() != 0 || ++this.field6395 >= 200) {
                            this.operation2343();
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void onDisable() {
        this.operation2260();
        this.field6326.operation2780();
        this.operation2380();
        if (!this.field6346 && !this.field6345 && !this.field6347) {
            this.field6346 = false;
            this.field6347 = false;
            this.field6387 = 0L;
            this.field6388 = 0L;
            this.field6343 = 0;
            this.field6324 = 0;
            this.field6349 = null;
            this.field6344 = false;
            this.field6345 = false;
            this.field6350 = 0L;
            this.field6351 = 0L;
            this.field6327 = null;
            this.field6328 = null;
            this.field6329 = null;
            this.field6330 = null;
            this.field6331 = null;
            this.field6332 = false;
            this.field6333 = false;
            this.field6334 = false;
            this.field6335 = true;
            this.field6336 = 0;
            this.field6368 = 0;
            this.field6369 = 0;
            this.operation2328();
            this.field6337 = 0;
            this.field6338 = 0;
            this.field6352 = 0;
            this.field6353 = 0;
            this.field6354 = 0;
            this.field6355 = 0;
            this.field6356 = 0;
            this.field6357 = 0;
            this.field6358 = 0;
            this.field6359 = 0;
            this.field6360 = 0;
            this.field6361 = 0;
            this.field6362 = 0;
            this.operation2290();
            this.field6386 = false;
            this.field6389.clear();
            this.field6390.clear();
            this.field6391.clear();
            this.field6392 = false;
        } else {
            EventBus.getInstance().subscribe(this);
        }
    }

    private LivingEntity operation2362() {
        return DELUXE_CLIENT.world.getEntitiesByClass(MerchantEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field6461), value1_41 -> value1_41.isAlive() && !this.field6390.contains(value1_41.getUuid())).stream().min(Comparator.comparingDouble(value0_4 -> DELUXE_CLIENT.player.squaredDistanceTo(value0_4))).orElse(null);
    }

    private void operation2367(ScreenHandler value1_42) {
        if (this.operation2301() > 0) {
            for (Slot value3_3 : value1_42.slots) {
                if (value3_3.id >= 10 && value3_3.hasStack() && value3_3.getStack().isOf(Items.GOLD_INGOT) && value3_3.getStack().getCount() < value3_3.getStack().getMaxCount()) {
                    RecoveredType118.operation1677(value3_3, 0, SlotActionType.PICKUP, false);
                    if (this.operation2301() <= 0) {
                        return;
                    }
                }
            }
            for (Slot value5_2 : value1_42.slots) {
                if (value5_2.id >= 10 && !value5_2.hasStack()) {
                    RecoveredType118.operation1677(value5_2, 0, SlotActionType.PICKUP, false);
                    return;
                }
            }
        }
    }

    private boolean operation2368(BlockPos value1_43) {
        return this.operation2351(value1_43) && this.operation2351(value1_43.up()) && !DELUXE_CLIENT.world.getBlockState(value1_43.down()).getCollisionShape(DELUXE_CLIENT.world, value1_43.down()).isEmpty();
    }

    private void operation2369(RecoveredType307.NestedType618 value1_44, int intValue2_2) {
        if (intValue2_2 > 0) {
            value1_44.operation2787(RecoveredType290.class, value1x_33 -> {
                this.field6396 = 0;
                return true;
            });
            value1_44.operation2787(RecoveredType290.class, value2x_10 -> ++this.field6396 >= intValue2_2);
        }
    }

    private void operation2370(RecoveredType307.NestedType618 value1_45) {
        value1_45.operation2787(RecoveredType290.class, value1x_34 -> this.operation2296());
    }

    private boolean operation2371() {
        if (!this.isEnabled()) {
            this.field6334 = false;
            return true;
        } else if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value1_51) {
            if (++this.field6340 > 200) {
                return true;
            } else {
                if (RecoveredType118.operation1672(Items.GOLD_INGOT) + RecoveredType118.operation1672(Items.GOLD_BLOCK) + this.operation2375() < this.field6342) {
                    this.field6342 = RecoveredType118.operation1672(Items.GOLD_INGOT) + RecoveredType118.operation1672(Items.GOLD_BLOCK) + this.operation2375();
                    this.field6341 = 0;
                }
                if (++this.field6341 > 20) {
                    return true;
                } else {
                    for (Slot value3_4 : value1_51.slots) {
                        if (value3_4.id >= value1_51.getRows() * 9 && value3_4.hasStack() && this.operation2245(value3_4.getStack().getItem())) {
                            this.field6339 = 0;
                            if (this.field6340 % 2 == 0) {
                                RecoveredType118.operation1677(value3_4, 0, SlotActionType.QUICK_MOVE, false);
                            }
                            return false;
                        }
                    }
                    if (this.operation2288()) {
                        this.field6339 = 0;
                        return false;
                    } else {
                        return ++this.field6339 >= 3;
                    }
                }
            }
        } else {
            if (this.field6334 && this.field6340 == 0) {
                ChatUtils.operation2021("Сундук нашёлся, но не открылся (" + (this.operation2327(this.field6329) ? field6443 : field6444) + ") — сдача пропущена.");
            }
            return true;
        }
    }

    private void operation2372(RecoveredType230 value1_46) {
        DELUXE_CLIENT.player.setYaw(value1_46.getField15265());
        DELUXE_CLIENT.player.setPitch(MathHelper.clamp(value1_46.getField15266(), field6497, field6498));
        DELUXE_CLIENT.player.headYaw = value1_46.getField15265();
        DELUXE_CLIENT.player.bodyYaw = value1_46.getField15265();
        DELUXE_CLIENT.player.lastYaw = value1_46.getField15265();
        DELUXE_CLIENT.player.lastPitch = MathHelper.clamp(value1_46.getField15266(), field6499, field6500);
    }

    private int operation2375() {
        return RecoveredType118.operation1672(this.operation2341());
    }

    private BlockPos operation2376(BlockPos value1_47) {
        BlockPos value2_10 = null;
        double doubleValue3_2 = field6508;
        for (int index5_3 = -1; index5_3 <= 1; index5_3++) {
            for (int index6_2 = -1; index6_2 <= 1; index6_2++) {
                for (int index7_2 = -1; index7_2 <= 1; index7_2++) {
                    if ((index5_3 != 0 || index6_2 != 0) && this.operation2368(value1_47.add(index5_3, index7_2, index6_2)) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value1_47.add(index5_3, index7_2, index6_2))) >= doubleValue3_2)) {
                        doubleValue3_2 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value1_47.add(index5_3, index7_2, index6_2)));
                        value2_10 = value1_47.add(index5_3, index7_2, index6_2);
                    }
                }
            }
        }
        return value2_10;
    }

    public static AutoVillager getInstance() {
        if (field6276 == null) {
            field6276 = new AutoVillager();
        }
        return field6276;
    }

    private boolean operation2379() {
        if (!this.isEnabled()) {
            this.field6333 = false;
            return true;
        } else if (!(DELUXE_CLIENT.currentScreen instanceof CraftingScreen)) {
            if (this.field6333) {
                ChatUtils.operation2021("Верстак нашёлся, но не открылся (" + (this.operation2327(this.field6327) ? field6441 : field6442) + ") — крафт пропущен.");
            }
            return true;
        } else if (!(DELUXE_CLIENT.player.currentScreenHandler instanceof CraftingScreenHandler)) {
            return true;
        } else if (this.operation2381() < 9) {
            return true;
        } else if (this.field6337 >= 256) {
            return true;
        } else if (this.field6338 > 0) {
            this.field6338--;
            return false;
        } else {
            if (this.operation2295(DELUXE_CLIENT.player.currentScreenHandler) >= 9) {
                this.operation2329(DELUXE_CLIENT.player.currentScreenHandler);
            } else {
                this.operation2289(DELUXE_CLIENT.player.currentScreenHandler);
            }
            this.field6337++;
            this.field6338 = 4;
            return false;
        }
    }

    private void operation2380() {
        if (DELUXE_CLIENT.player != null) {
            this.operation2273();
            for (String text4_2 : field6322) {
                ChatUtils.operation2017(text4_2);
            }
            DELUXE_CLIENT.player.setSneaking(false);
        }
    }

    private int operation2381() {
        return RecoveredType118.operation1672(Items.GOLD_INGOT);
    }

    private int getField6324() {
        return this.field6324;
    }

    private void operation2386(LivingEntity entity1_3) {
        if (entity1_3 != null && entity1_3.isAlive()) {
            if (this.operation2333(entity1_3)) {
                ((MinecraftClientAccessor3) DELUXE_CLIENT).setRightClickDelay(0);
                this.operation2249();
                this.operation2239(entity1_3);
                if (RecoveredType12.operation660(entity1_3, DELUXE_CLIENT.player.getEntityInteractionRange() + 1.0, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch())) {
                    EntityHitResult entity2_2 = RecoveredType170.operation3974(DELUXE_CLIENT.player.getEntityInteractionRange() + 1.0, new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()), value1x_35 -> value1x_35.getId() == entity1_3.getId());
                    if (entity2_2 == null) {
                        entity2_2 = new EntityHitResult(entity1_3, entity1_3.getBoundingBox().getCenter());
                    }
                    DELUXE_CLIENT.crosshairTarget = entity2_2;
                    DELUXE_CLIENT.targetedEntity = entity1_3;
                    DELUXE_CLIENT.player.networkHandler.sendPacket(PlayerInteractEntityC2SPacket.interactAt(entity1_3, false, Hand.MAIN_HAND, entity2_2.getPos()));
                    DELUXE_CLIENT.player.networkHandler.sendPacket(PlayerInteractEntityC2SPacket.interact(entity1_3, false, Hand.MAIN_HAND));
                    DELUXE_CLIENT.interactionManager.interactEntity(DELUXE_CLIENT.player, entity1_3, Hand.MAIN_HAND);
                    ((MinecraftClientMixin7) DELUXE_CLIENT).invokeStartUseItem();
                }
            }
        }
    }

    private BlockPos operation2387(LivingEntity entity1_4) {
        BlockPos value2_11 = null;
        double doubleValue3_3 = field6502;
        BlockPos value5_3 = null;
        double doubleValue6 = field6503;
        for (int index8 = -2; index8 <= 2; index8++) {
            for (int index9_2 = -2; index9_2 <= 2; index9_2++) {
                if (index8 != 0 || index9_2 != 0) {
                    for (int index10_2 = -1; index10_2 <= 1; index10_2++) {
                        if (this.operation2368(entity1_4.getBlockPos().add(index8, index10_2, index9_2))) {
                            if (this.operation2238(Vec3d.ofBottomCenter(entity1_4.getBlockPos().add(index8, index10_2, index9_2)).add(0.0, DELUXE_CLIENT.player.getStandingEyeHeight(), 0.0), entity1_4)) {
                                if (entity1_4.getBlockPos().add(index8, index10_2, index9_2).getSquaredDistance(entity1_4.getBlockPos()) * field6504 + DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(entity1_4.getBlockPos().add(index8, index10_2, index9_2))) < doubleValue3_3) {
                                    doubleValue3_3 = entity1_4.getBlockPos().add(index8, index10_2, index9_2).getSquaredDistance(entity1_4.getBlockPos()) * field6505 + DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(entity1_4.getBlockPos().add(index8, index10_2, index9_2)));
                                    value2_11 = entity1_4.getBlockPos().add(index8, index10_2, index9_2);
                                }
                            } else if (entity1_4.getBlockPos().add(index8, index10_2, index9_2).getSquaredDistance(entity1_4.getBlockPos()) * field6506 + DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(entity1_4.getBlockPos().add(index8, index10_2, index9_2))) < doubleValue6) {
                                doubleValue6 = entity1_4.getBlockPos().add(index8, index10_2, index9_2).getSquaredDistance(entity1_4.getBlockPos()) * field6507 + DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(entity1_4.getBlockPos().add(index8, index10_2, index9_2)));
                                value5_3 = entity1_4.getBlockPos().add(index8, index10_2, index9_2);
                            }
                        }
                    }
                }
            }
        }
        if (value2_11 != null) {
            return value2_11;
        } else {
            return value5_3 != null ? value5_3 : entity1_4.getBlockPos();
        }
    }

    private float operation2388() {
        return 2.0F + ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().size() * field6417;
    }

    private void operation2389(RecoveredType307.NestedType618 value1_48, boolean flag2_3) {
        value1_48.operation2787(RecoveredType290.class, value2x_11 -> {
            if (this.field6363 == 0 && !this.field6332) {
                this.field6367 = 0;
            }
            return this.operation2319(flag2_3);
        });
    }

    private static boolean operation2390() {
        return DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null;
    }

    private int operation2391() {
        if (DELUXE_CLIENT.world == null) {
            return -1;
        } else {
            ScoreboardObjective value1_50 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            if (value1_50 == null) {
                return -1;
            } else {
                Matcher value2_12 = field6277.matcher(value1_50.getDisplayName().getString().replaceAll(field6438, ""));
                int intValue3_2 = -1;
                while (value2_12.find()) {
                    intValue3_2 = Integer.parseInt(value2_12.group());
                }
                return intValue3_2;
            }
        }
    }

    private int operation2392() {
        return DELUXE_CLIENT.world.getEntitiesByClass(MerchantEntity.class, DELUXE_CLIENT.player.getBoundingBox().expand(field6437), Entity::isAlive).size();
    }
}
