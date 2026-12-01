package client.modules.misc;

import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.render.Interface;
import client.settings.RecoveredType2;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.RecoveredType129;
import client.utils.EventListener;
import client.utils.RecoveredType171;
import client.utils.ChatUtils;
import client.utils.RecoveredType230;
import client.utils.RecoveredType267;
import client.utils.RecoveredType323;
import client.utils.RecoveredType33;
import client.utils.RecoveredType330;
import client.utils.RecoveredType39;
import client.utils.RecoveredType51;
import client.utils.RecoveredType56;
import client.utils.RecoveredType7;
import client.utils.RecoveredType95;
import client.utils.RecoveredType98;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "AutoWarden", description = "Летит на арену по клан-хому, лутает сундуки с таймером под инвизом и сдаёт лут в двойной сундук на базе.", category = Category.MISC)
public final class AutoWarden extends Module {

    private static AutoWarden field3279;

    private static final Pattern field3280 = Pattern.compile(AutoWarden.field3524);

    private static final Pattern field3281 = Pattern.compile(AutoWarden.field3525);

    private static final Pattern field3282 = Pattern.compile(AutoWarden.field3526);

    private static final String field3283 = "На Смотровую";

    private static final int field3284 = -2060;

    private static final int field3285 = -1928;

    private static final int field3286 = -2069;

    private static final int field3287 = -1936;

    private static final int field3288 = 9;

    private static final int field3289 = 50;

    private static final long field3290 = 240000L;

    private static final long field3291 = 50000L;

    private static final String[] field3292 = new String[] { AutoWarden.field3527, AutoWarden.field3528, AutoWarden.field3529, AutoWarden.field3530, AutoWarden.field3531, AutoWarden.field3532, AutoWarden.field3533, AutoWarden.field3534, AutoWarden.field3535, AutoWarden.field3536, AutoWarden.field3537, AutoWarden.field3538, AutoWarden.field3539, AutoWarden.field3540, AutoWarden.field3541, AutoWarden.field3542, AutoWarden.field3543 };

    private static final String[] field3293 = new String[] { AutoWarden.field3544, AutoWarden.field3545, AutoWarden.field3546, AutoWarden.field3547, AutoWarden.field3548, AutoWarden.field3549, AutoWarden.field3550 };

    public RecoveredType2 field3294;

    public RecoveredType2 field3295;

    private final RecoveredType98 field3296 = new RecoveredType98();

    private final RecoveredType98 field3297 = new RecoveredType98();

    private final ArrayList<BlockPos> field3298 = new ArrayList<>();

    private final ArrayList<BlockPos> field3299 = new ArrayList<>();

    public final ArrayList<Integer> field3300 = new ArrayList<>();

    private AutoWarden.NestedType481 field3301;

    private AutoWarden.NestedType481 field3302;

    private String field3303;

    private int field3304;

    private boolean field3305;

    private boolean field3306;

    private BlockPos field3307;

    private BlockPos field3308;

    private BlockPos field3309;

    private final RecoveredType98 field3310 = new RecoveredType98();

    private final ArrayList<BlockPos> field3311 = new ArrayList<>();

    private final HashMap<BlockPos, Long> field3312 = new HashMap<>();

    private boolean field3313;

    private boolean field3314;

    private boolean field3315;

    private boolean field3316;

    private boolean field3317;

    private int field3318;

    private int field3319;

    private int field3320;

    private int field3321;

    private int field3322;

    private int field3323;

    private int field3324 = -1;

    private Vec3d field3325 = Vec3d.ZERO;

    private long field3326;

    private long field3327;

    private long field3328;

    private long field3329;

    private long field3330;

    private long field3331;

    private long field3332;

    private float field3333;

    private float field3334;

    private float field3335;

    private int field3336;

    private int field3337;

    private int field3338;

    private int field3339;

    private final EventListener<RecoveredType290> field3340 = value1 -> this.operation1380();

    private final EventListener<RecoveredType145> field3341 = value1_2 -> this.operation1364(value1_2);

    private final EventListener<RecoveredType202> field3342 = value1_3 -> this.operation1348(value1_3);

    private static final String field3343 = "Дом клана";

    private static final String field3344 = "Номер клан-хома, на который телепортироваться в начале круга.";

    private static final double field3345 = 9.0;

    private static final String field3346 = "Открывать от";

    private static final String field3347 = "Идти к сундуку, если на его таймере осталось не больше стольких секунд.";

    private static final double field3348 = 45.0;

    private static final double field3349 = 5.0;

    private static final double field3350 = 300.0;

    private static final String TEXT_HOME = "home";

    private static final double field3351 = 0.0025;

    private static final String TEXT_HOME_2 = "home";

    private static final long field3352 = 15000L;

    private static final float field3353 = 16.0F;

    private static final long field3354 = 20000L;

    private static final long field3355 = 4000L;

    private static final long field3356 = 8000L;

    private static final long field3357 = 3000L;

    private static final float field3358 = 7.0F;

    private static final long field3359 = 10000L;

    private static final long field3360 = 360000L;

    private static final long field3361 = 1500L;

    private static final String TEXT_HOME_HOME = "home home";

    private static final String TEXT_DARENA = "darena";

    private static final long field3362 = 4000L;

    private static final String field3363 = "Двойной сундук заполнен, ищу следующий.";

    private static final String TEXT_HOME_3 = "home";

    private static final String field3364 = "(?i)§[0-9a-fk-or]";

    private static final long field3365 = 20000L;

    private static final String field3366 = "Рядом нет сундука с ресурсами.";

    private static final String field3367 = "Поставь маленький сундук рядом с собой и заполни его: &7Зелье невидимости&r, &7золотые морковки&r, по желанию &7Зелье скорости&r.";

    private static final String field3368 = "Ещё на Warden оставь &7/clan home&r с любым названием, а дома — большой сундук, куда бот будет складывать ресурсы.";

    private static final String field3369 = "Не вижу двойного сундука для сдачи — он должен стоять там, куда ведёт /home home. Жду.";

    private static final String field3370 = " (стою рядом, но клик не проходит)";

    private static final String field3371 = " (не могу подойти)";

    private static final float field3372 = 0.31F;

    private static final double field3373 = 0.5;

    private static final float field3374 = 0.73F;

    private static final float field3375 = 1.1F;

    private static final double field3376 = 0.3;

    private static final float field3377 = 1.7F;

    private static final float field3378 = 2.6F;

    private static final double field3379 = 0.2;

    private static final double field3380 = 8.0;

    private static final float field3381 = 4.0F;

    private static final float field3382 = -90.0F;

    private static final float field3383 = 90.0F;

    private static final float field3384 = 40.0F;

    private static final float field3385 = 40.0F;

    private static final float field3386 = 30.0F;

    private static final float field3387 = 30.0F;

    private static final long field3388 = 300L;

    private static final float field3389 = 5.0F;

    private static final float field3390 = 4.0F;

    private static final float field3391 = 5.0F;

    private static final double field3392 = Double.MAX_VALUE;

    private static final double field3393 = -0.4;

    private static final double field3394 = 0.41;

    private static final double field3395 = -0.4;

    private static final double field3396 = 0.41;

    private static final double field3397 = -0.4;

    private static final double field3398 = 0.41;

    private static final double field3399 = 0.4;

    private static final double field3400 = 0.4;

    private static final double field3401 = 0.4;

    private static final long field3402 = 6000L;

    private static final long field3403 = 1000L;

    private static final long field3404 = 2500L;

    private static final double field3405 = -1.0;

    private static final double field3406 = 32.0;

    private static final double field3407 = 25.0;

    private static final double field3408 = 32.0;

    private static final double field3409 = 25.0;

    private static final double field3410 = Double.MAX_VALUE;

    private static final double field3411 = 64.0;

    private static final double field3412 = 6.0;

    private static final double field3413 = 25.0;

    private static final long field3414 = 2500L;

    private static final double field3415 = 900.0;

    private static final float field3416 = 25.0F;

    private static final double field3417 = 0.01;

    private static final long field3418 = 1500L;

    private static final double field3419 = 625.0;

    private static final double field3420 = 100.0;

    private static final float field3421 = 20.0F;

    private static final double field3422 = 0.004;

    private static final float field3423 = 420.0F;

    private static final float field3424 = 950.0F;

    private static final float field3425 = 9.0F;

    private static final float field3426 = 17.0F;

    private static final float field3427 = -14.0F;

    private static final float field3428 = 14.0F;

    private static final float field3429 = -8.0F;

    private static final float field3430 = 16.0F;

    private static final float field3431 = 0.11F;

    private static final double field3432 = 0.6;

    private static final float field3433 = 0.27F;

    private static final float field3434 = 1.4F;

    private static final double field3435 = 0.4;

    private static final double field3436 = 3.0;

    private static final float field3437 = 3.0F;

    private static final float field3438 = 0.6F;

    private static final float field3439 = 30.0F;

    private static final float field3440 = 30.0F;

    private static final long field3441 = 20000L;

    private static final long field3442 = 240000L;

    private static final float field3443 = 90.0F;

    private static final long field3444 = 50000L;

    private static final float field3445 = 90.0F;

    private static final float field3446 = -90.0F;

    private static final double field3447 = 0.001;

    private static final float field3448 = 35.0F;

    private static final float field3449 = 35.0F;

    private static final float field3450 = 30.0F;

    private static final float field3451 = 30.0F;

    private static final long field3452 = 500L;

    private static final float field3453 = 15.0F;

    private static final double field3454 = 0.001;

    private static final String field3455 = "(?i)§[0-9a-fk-or]";

    private static final String field3456 = "снотворное";

    private static final String field3457 = "(?i)§[0-9a-fk-or]";

    private static final String field3458 = "ассасина";

    private static final String field3459 = "(?i)§[0-9a-fk-or]";

    private static final String field3460 = "святая";

    private static final String field3461 = "(?i)§[0-9a-fk-or]";

    private static final String field3462 = "радиации";

    private static final String field3463 = "(?i)§[0-9a-fk-or]";

    private static final String field3464 = "драконья";

    private static final String field3465 = "(?i)§[0-9a-fk-or]";

    private static final String field3466 = "неизбежная";

    private static final String field3467 = "(?i)§[0-9a-fk-or]";

    private static final String field3468 = "обледенения";

    private static final String field3469 = "(?i)§[0-9a-fk-or]";

    private static final String field3470 = "световая";

    private static final String field3471 = "(?i)§[0-9a-fk-or]";

    private static final String field3472 = "палладина";

    private static final String field3473 = "Двойной сундук полон — излишек морковки остаётся с собой.";

    private static final long field3474 = 50L;

    private static final long field3475 = 50L;

    private static final String field3476 = "(?i)§[0-9a-fk-or]";

    private static final String field3477 = "На Смотровую";

    private static final String field3478 = "(?i)§[0-9a-fk-or]";

    private static final double field3479 = 3.0;

    private static final double field3480 = 4.0;

    private static final double field3481 = 3.0;

    private static final String field3482 = "(?i)§[0-9a-fk-or]";

    private static final double field3483 = Double.MAX_VALUE;

    private static final long field3484 = 1000L;

    private static final double field3485 = 225.0;

    private static final long field3486 = 1000L;

    private static final double field3487 = Double.MAX_VALUE;

    private static final double field3488 = 16384.0;

    private static final long field3489 = 1500L;

    private static final long field3490 = 7000L;

    private static final double field3491 = -1.0;

    private static final double field3492 = 50.0;

    private static final double field3493 = Double.MAX_VALUE;

    private static final String TEXT_OVERWORLD = "overworld";

    private static final double field3494 = 0.6;

    private static final double field3495 = 2.5;

    private static final double field3496 = Double.MAX_VALUE;

    private static final long field3497 = 3000L;

    private static final String field3498 = "#stop";

    private static final double field3499 = 0.9;

    private static final float field3500 = 0.35F;

    private static final float field3501 = 2.5F;

    private static final float field3502 = 2.5F;

    private static final String TEXT_WATERMARK = "watermark";

    private static final float field3503 = 6.0F;

    private static final float field3504 = 19.0F;

    private static final String field3505 = "AutoWarden — Информация";

    private static final float field3506 = 7.0F;

    private static final String field3507 = "Стадия: УБЕГАЮ ОТ ИГРОКА";

    private static final float field3508 = 10.0F;

    private static final float field3509 = 7.0F;

    private static final String field3510 = "%02d:%02d:%02d";

    private static final long field3511 = 3600000L;

    private static final long field3512 = 60000L;

    private static final long field3513 = 60L;

    private static final long field3514 = 1000L;

    private static final long field3515 = 60L;

    private static final float field3516 = 20.0F;

    private static final float field3517 = 7.0F;

    private static final float field3518 = 31.0F;

    private static final float field3519 = 7.0F;

    private static final float field3520 = 31.0F;

    private static final float field3521 = 7.0F;

    private static final double field3522 = 1024.0;

    private static final double field3523 = 1024.0;

    private static final String field3524 = "(?:(\\d{1,2}):(\\d{2})|(\\d+)\\s*(?:сек|сек\\.|с|s)|(\\d+)\\s*(?:мин|мин\\.|m))";

    private static final String field3525 = "\\d+";

    private static final String field3526 = ".*Телепортация через[:\\s]*(\\d+(?:[.,]\\d+)?)\\s*сек.*";

    private static final String field3527 = "#set allowBreak false";

    private static final String field3528 = "#set allowPlace false";

    private static final String field3529 = "#set allowSprint true";

    private static final String field3530 = "#set sprintInWater true";

    private static final String field3531 = "#set allowParkour true";

    private static final String field3532 = "#set allowDiagonalDescend true";

    private static final String field3533 = "#set allowDownward true";

    private static final String field3534 = "#set avoidance true";

    private static final String field3535 = "#set allowVines false";

    private static final String field3536 = "#set blocksToAvoid twisting_vines,twisting_vines_plant,weeping_vines,weeping_vines_plant,sculk_sensor,sculk_shrieker";

    private static final String field3537 = "#set costHeuristic 3.5";

    private static final String field3538 = "#set primaryTimeoutMS 100";

    private static final String field3539 = "#set movementTimeoutTicks 40";

    private static final String field3540 = "#set freeLook true";

    private static final String field3541 = "#set renderPath true";

    private static final String field3542 = "#set renderPathAsLine true";

    private static final String field3543 = "#set renderGoal false";

    private static final String field3544 = "#set allowBreak true";

    private static final String field3545 = "#set allowPlace true";

    private static final String field3546 = "#set renderPath true";

    private static final String field3547 = "#set renderGoal true";

    private static final String field3548 = "#set renderPathAsLine false";

    private static final String field3549 = "#set colorCurrentPath 255,0,0";

    private static final String field3550 = "#set colorNextPath 255,0,255";

    private void operation1336() {
        if (!(DELUXE_CLIENT.world.getBlockState(DELUXE_CLIENT.player.getBlockPos().down()).getBlock() instanceof SlabBlock) && !(DELUXE_CLIENT.world.getBlockState(DELUXE_CLIENT.player.getBlockPos().down()).getBlock() instanceof StairsBlock)) {
            if (DELUXE_CLIENT.player.isSneaking()) {
                DELUXE_CLIENT.player.setSneaking(false);
            }
        } else {
            DELUXE_CLIENT.player.setSneaking(true);
        }
    }

    private void operation1337() {
        if (this.field3313) {
            this.field3313 = false;
            this.field3309 = null;
            ChatUtils.operation2017(field3498);
        }
    }

    private void operation1338() {
        if (DELUXE_CLIENT.currentScreen != null) {
            DELUXE_CLIENT.player.closeHandledScreen();
        }
        RecoveredType118.operation1685();
        RecoveredType56.getInstance().setField2900(-1);
    }

    private boolean operation1339() {
        return DELUXE_CLIENT.currentScreen instanceof HandledScreen && DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler;
    }

    private boolean operation1341() {
        this.field3315 = false;
        if (DELUXE_CLIENT.currentScreen instanceof HandledScreen) {
            this.operation1373();
            return false;
        } else {
            boolean flag1_2 = this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.BUFF && this.operation1417() == this.operation1355() && !this.field3296.operation3610(field3441);
            if (flag1_2 && this.operation1349() <= field3442 && RecoveredType118.operation1690(this::operation1346) != -1) {
                return this.operation1393(this::operation1346, field3443);
            } else if (flag1_2 && this.operation1409() <= field3444 && RecoveredType118.operation1690(this::operation1362) != -1) {
                return this.operation1393(this::operation1362, field3445);
            } else if (this.field3301 != AutoWarden.NestedType481.HUNT && this.field3301 != AutoWarden.NestedType481.CHEST && DELUXE_CLIENT.player.getHungerManager().getFoodLevel() < 19 && RecoveredType118.operation1690(this::operation1416) != -1) {
                return this.operation1393(this::operation1416, field3446);
            } else {
                this.operation1373();
                return false;
            }
        }
    }

    private boolean operation1343() {
        if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value1_36) {
            RecoveredType56.getInstance().setField2900(1);
            if (DELUXE_CLIENT.player.age % 2 != 0) {
                return false;
            } else if (!value1_36.getCursorStack().isEmpty()) {
                if (this.operation1404(value1_36.getCursorStack()) && RecoveredType118.operation1695(0, 35) != -1) {
                    RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35)), this.field3322++ < 4 ? 1 : 0, SlotActionType.PICKUP, false);
                    return false;
                } else {
                    RecoveredType118.operation1675(this.field3324 != -1 ? this.field3324 : this.operation1410(value1_36), 0, SlotActionType.PICKUP, false);
                    this.field3324 = -1;
                    return false;
                }
            } else {
                this.field3324 = -1;
                this.field3322 = 0;
                if (RecoveredType118.operation1695(0, 35) == -1) {
                    return true;
                } else {
                    for (Slot value3_2 : value1_36.slots) {
                        if (value3_2.id < value1_36.getRows() * 9 && value3_2.hasStack() && this.operation1404(value3_2.getStack())) {
                            this.field3321 = 0;
                            if (value3_2.getStack().getCount() == 1) {
                                RecoveredType118.operation1677(value3_2, 0, SlotActionType.QUICK_MOVE, false);
                                return false;
                            }
                            this.field3324 = value3_2.id;
                            RecoveredType118.operation1677(value3_2, 0, SlotActionType.PICKUP, false);
                            return false;
                        }
                    }
                    return ++this.field3321 >= 3;
                }
            }
        } else {
            return true;
        }
    }

    private BlockPos operation1344() {
        BlockPos value1_30 = null;
        long timestamp2 = System.currentTimeMillis() + this.field3295.operation2119() * field3486;
        for (BlockPos value5 : this.field3312.keySet()) {
            if (DELUXE_CLIENT.world.getBlockEntity(value5) instanceof ChestBlockEntity && !this.field3298.contains(value5) && this.field3312.get(value5) < timestamp2) {
                timestamp2 = this.field3312.get(value5);
                value1_30 = value5;
            }
        }
        return value1_30;
    }

    public static boolean operation1345() {
        return field3279 != null && field3279.isEnabled();
    }

    @Override
    protected void onEnable() {
        this.field3298.clear();
        this.field3299.clear();
        this.field3311.clear();
        this.field3312.clear();
        this.field3307 = null;
        this.field3308 = null;
        this.field3304 = 0;
        this.field3303 = null;
        this.field3313 = true;
        this.field3314 = false;
        this.field3315 = false;
        this.field3316 = false;
        this.field3325 = Vec3d.ZERO;
        this.field3326 = 0L;
        this.field3331 = 0L;
        this.field3332 = 0L;
        this.field3327 = 0L;
        this.field3336 = 0;
        this.field3337 = 0;
        this.field3338 = 0;
        this.field3339 = 0;
        this.field3320 = 0;
        this.field3328 = System.currentTimeMillis();
        this.field3297.operation3616();
        WardenHelper.getInstance().setEnabledSilently(true);
        this.operation1361(TEXT_HOME, 0, AutoWarden.NestedType481.DEPOSIT);
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            for (String text4 : field3292) {
                ChatUtils.operation2017(text4);
            }
            ChatUtils.operation2017("#set colorCurrentPath " + (RecoveredType7.field403 >> 16 & 0xFF) + "," + (RecoveredType7.field403 >> 8 & 0xFF) + "," + (RecoveredType7.field403 & 0xFF));
            ChatUtils.operation2017("#set colorNextPath " + (RecoveredType7.field403 >> 16 & 0xFF) + "," + (RecoveredType7.field403 >> 8 & 0xFF) + "," + (RecoveredType7.field403 & 0xFF));
        } else {
            this.setEnabledWithCallbacks(false);
        }
    }

    private boolean operation1346(ItemStack itemStack1) {
        return this.operation1390(itemStack1, StatusEffects.INVISIBILITY);
    }

    private void operation1348(RecoveredType202 value1_4) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.isEnabled()) {
            float floatValue2_2 = Interface.getInstance().operation3762(TEXT_WATERMARK) && RecoveredType39.getField1578() > 0.0F ? RecoveredType39.getField1578() * value1_4.getField5234() + field3503 : 2.0F + ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().size() * field3504;
            long timestamp3 = this.field3328 > 0L ? System.currentTimeMillis() - this.field3328 : 0L;
            RecoveredType267.operation4841(RecoveredType95.SEMI, field3505, value1_4.getField5233() / 2.0F, floatValue2_2, field3506, RecoveredType7.field399);
            RecoveredType267.operation4841(RecoveredType95.SEMI, System.currentTimeMillis() <= this.field3326 ? field3507 : "Стадия: " + this.field3301.name(), value1_4.getField5233() / 2.0F, floatValue2_2 + field3508, field3509, RecoveredType7.field399);
            RecoveredType267.operation4841(RecoveredType95.SEMI, "Время работы: " + String.format(field3510, timestamp3 / field3511, timestamp3 / field3512 % field3513, timestamp3 / field3514 % field3515), value1_4.getField5233() / 2.0F, floatValue2_2 + field3516, field3517, RecoveredType7.field399);
            if (this.field3301 == AutoWarden.NestedType481.CHEST && this.field3307 != null && this.operation1397(this.field3307) >= 0) {
                RecoveredType267.operation4841(RecoveredType95.SEMI, "Жду сундук: " + this.operation1397(this.field3307) + "с", value1_4.getField5233() / 2.0F, floatValue2_2 + field3518, field3519, RecoveredType7.field399);
            }
            if (this.field3301 == AutoWarden.NestedType481.HUNT) {
                RecoveredType267.operation4841(RecoveredType95.SEMI, "Слутано сундуков: " + this.field3339, value1_4.getField5233() / 2.0F, floatValue2_2 + field3520, field3521, RecoveredType7.field399);
            }
        }
    }

    private long operation1349() {
        return DELUXE_CLIENT.player.getStatusEffect(StatusEffects.INVISIBILITY) == null ? 0L : DELUXE_CLIENT.player.getStatusEffect(StatusEffects.INVISIBILITY).getDuration() * field3474;
    }

    private boolean operation1350(PlayerEntity player1) {
        for (EquipmentSlot value5_2 : new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET }) {
            if (!player1.getEquippedStack(value5_2).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private boolean operation1351(BlockPos value1_5, ChestType value2) {
        if (!DELUXE_CLIENT.world.getBlockState(value1_5).contains(ChestBlock.CHEST_TYPE)) {
            return false;
        } else {
            return value2 == ChestType.SINGLE ? DELUXE_CLIENT.world.getBlockState(value1_5).get(ChestBlock.CHEST_TYPE) == ChestType.SINGLE : DELUXE_CLIENT.world.getBlockState(value1_5).get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE;
        }
    }

    private void operation1352(BlockPos value1_6) {
        if (DELUXE_CLIENT.player.isSneaking()) {
            DELUXE_CLIENT.player.setSneaking(false);
        }
        Vec3d position2 = Vec3d.ofCenter(value1_6);
        RecoveredType230 value3_3 = RecoveredType129.operation1760(position2.subtract(DELUXE_CLIENT.player.getEyePos()));
        float floatValue4 = (float) ((Math.sin(DELUXE_CLIENT.player.age * field3372) * field3373 + Math.sin(DELUXE_CLIENT.player.age * field3374 + field3375) * field3376 + Math.sin(DELUXE_CLIENT.player.age * field3377 + field3378) * field3379) * field3380);
        RecoveredType330.getInstance().operation3019(new RecoveredType230(value3_3.getField15265() + floatValue4, MathHelper.clamp(value3_3.getField15266() + floatValue4 / field3381, field3382, field3383)), new RecoveredType171(field3384, field3385, field3386, field3387), field3388);
        if (DELUXE_CLIENT.player.age % 2 == 0 && (this.field3319 > 60 || !(Math.abs(MathHelper.wrapDegrees(value3_3.getField15265() + floatValue4 - DELUXE_CLIENT.player.getYaw())) > field3389) && !(Math.abs(value3_3.getField15266() + floatValue4 / field3390 - DELUXE_CLIENT.player.getPitch()) > field3391))) {
            BlockHitResult value5_3 = DELUXE_CLIENT.world.raycast(new RaycastContext(DELUXE_CLIENT.player.getEyePos(), position2, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player));
            if (!this.operation1411(value5_3.getBlockPos(), value1_6)) {
                value5_3 = new BlockHitResult(position2, Direction.UP, value1_6, false);
            }
            DELUXE_CLIENT.interactionManager.interactBlock(DELUXE_CLIENT.player, Hand.MAIN_HAND, value5_3);
            DELUXE_CLIENT.player.swingHand(Hand.MAIN_HAND);
            this.field3296.operation3616();
        }
    }

    private void operation1353() {
        this.field3316 = false;
        this.operation1373();
        RecoveredType56.getInstance().setField2900(-1);
        this.operation1337();
        this.field3298.clear();
        if (DELUXE_CLIENT.currentScreen instanceof DeathScreen) {
            DELUXE_CLIENT.player.requestRespawn();
            DELUXE_CLIENT.setScreen(null);
        }
        this.operation1361(TEXT_HOME_3, this.field3336, AutoWarden.NestedType481.DEPOSIT);
    }

    private boolean operation1354() {
        return this.field3331 != 0L && System.currentTimeMillis() - this.field3331 > field3414;
    }

    private int operation1355() {
        return !this.field3300.isEmpty() && this.field3338 >= 2 ? this.field3300.get(this.field3337 % this.field3300.size()) : this.field3336;
    }

    private void operation1357() {
        if (this.field3297.operation3610(this.field3320 >= 8 ? field3489 : field3490)) {
            this.field3320 = 0;
            this.field3297.operation3616();
            BlockPos value1_31 = null;
            double doubleValue2 = field3491;
            for (int index4 = 0; index4 < 24; index4++) {
                BlockPos value5_4 = new BlockPos(ThreadLocalRandom.current().nextInt(-2051, -1937), DELUXE_CLIENT.player.getBlockPos().getY(), ThreadLocalRandom.current().nextInt(-2060, -1945));
                if (!(Math.min(this.operation1371(value5_4), this.operation1389(value5_4)) <= doubleValue2)) {
                    doubleValue2 = Math.min(this.operation1371(value5_4), this.operation1389(value5_4));
                    value1_31 = value5_4;
                    if (doubleValue2 >= field3492) {
                        break;
                    }
                }
            }
            this.field3311.add(value1_31);
            if (this.field3311.size() > 5) {
                this.field3311.remove(0);
            }
            this.operation1378(value1_31);
        }
    }

    private boolean operation1358() {
        if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value1_37) {
            if (DELUXE_CLIENT.player.age % 2 != 0) {
                return false;
            } else if (!value1_37.getCursorStack().isEmpty()) {
                if (!this.operation1416(value1_37.getCursorStack())) {
                    return true;
                } else if (this.field3324 != -1 && !((Slot) value1_37.slots.get(this.field3324)).hasStack()) {
                    RecoveredType118.operation1675(this.field3324, 1, SlotActionType.PICKUP, false);
                    return false;
                } else if (this.operation1366(value1_37) == -1) {
                    RecoveredType118.operation1675(this.field3324, 0, SlotActionType.PICKUP, false);
                    this.field3324 = -1;
                    ChatUtils.operation2021(field3473);
                    return true;
                } else {
                    RecoveredType118.operation1675(this.operation1366(value1_37), 0, SlotActionType.PICKUP, false);
                    return false;
                }
            } else {
                int intValue5 = 0;
                for (Slot value4 : value1_37.slots) {
                    if (value4.id >= value1_37.getRows() * 9 && value4.hasStack() && this.operation1416(value4.getStack())) {
                        intValue5 += value4.getStack().getCount();
                    }
                }
                if (intValue5 <= 1) {
                    return true;
                } else {
                    for (Slot value7 : value1_37.slots) {
                        if (value7.id >= value1_37.getRows() * 9 && value7.hasStack() && this.operation1416(value7.getStack())) {
                            this.field3324 = value7.id;
                            RecoveredType118.operation1677(value7, 0, SlotActionType.PICKUP, false);
                            return false;
                        }
                    }
                    return true;
                }
            }
        } else {
            return true;
        }
    }

    private boolean operation1359(BlockPos value1_7, BlockPos value2_2) {
        if ((value2_2 == null || !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value2_2)) < field3494)) && !(DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value1_7)) <= field3495) && (!this.operation1372(value1_7) || value2_2 != null && this.field3318 <= 80)) {
            this.field3318++;
            if (this.field3318 % 20 == 0) {
                this.operation1378(value2_2 != null ? value2_2 : value1_7);
            }
            if (this.field3318 > 300 || this.field3318 > 12 && this.field3320 > 20) {
                this.operation1337();
                return true;
            } else {
                return false;
            }
        } else {
            this.field3318 = 0;
            return true;
        }
    }

    private void operation1360() {
        for (PlayerEntity player2 : DELUXE_CLIENT.world.getPlayers()) {
            if (player2 != DELUXE_CLIENT.player && !(DELUXE_CLIENT.player.squaredDistanceTo(player2) > field3415) && !(Math.abs(MathHelper.wrapDegrees(player2.getHeadYaw() - (float) Math.toDegrees(Math.atan2(player2.getX() - DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getZ() - player2.getZ())))) > field3416) && !((DELUXE_CLIENT.player.getX() - player2.getX()) * (player2.getX() - player2.lastX) + (DELUXE_CLIENT.player.getZ() - player2.getZ()) * (player2.getZ() - player2.lastZ) <= field3417)) {
                this.field3332 = System.currentTimeMillis();
                if (this.field3331 == 0L) {
                    this.field3331 = System.currentTimeMillis();
                }
                return;
            }
        }
        if (System.currentTimeMillis() - this.field3332 > field3418) {
            this.field3331 = 0L;
        }
    }

    private void operation1361(String text1, int intValue2, AutoWarden.NestedType481 value3) {
        this.field3303 = text1;
        this.field3304 = intValue2;
        this.field3302 = value3;
        this.operation1387(AutoWarden.NestedType481.WARP);
    }

    private boolean operation1362(ItemStack itemStack1_2) {
        return this.operation1390(itemStack1_2, StatusEffects.SPEED);
    }

    private void operation1364(RecoveredType145 value1_8) {
        if (value1_8.operation1880()) {
            if (value1_8.getField4685() instanceof DeathMessageS2CPacket) {
                this.field3316 = true;
            }
            if (value1_8.getField4685() instanceof PlayerPositionLookS2CPacket) {
                this.field3306 = true;
            }
        }
    }

    private boolean operation1365() {
        if (DELUXE_CLIENT.player.currentScreenHandler != DELUXE_CLIENT.player.playerScreenHandler || RecoveredType118.operation1680(Items.GLASS_BOTTLE) == -1) {
            this.field3323 = 0;
            return false;
        } else if (this.field3323 >= 5) {
            return false;
        } else if (DELUXE_CLIENT.player.age % 5 != 0) {
            return true;
        } else {
            this.field3323++;
            RecoveredType118.operation1675(RecoveredType118.operation1692(RecoveredType118.operation1680(Items.GLASS_BOTTLE)), 1, SlotActionType.THROW, false);
            return true;
        }
    }

    private int operation1366(GenericContainerScreenHandler value1_9) {
        for (Slot value3_4 : value1_9.slots) {
            if (value3_4.id < value1_9.getRows() * 9 && !value3_4.hasStack()) {
                return value3_4.id;
            }
        }
        return -1;
    }

    private void operation1367() {
        if (this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST) {
            if (!(DELUXE_CLIENT.currentScreen instanceof HandledScreen) && !(DELUXE_CLIENT.player.getVelocity().horizontalLengthSquared() < field3422)) {
                if (System.currentTimeMillis() - this.field3329 > this.field3330) {
                    this.field3329 = System.currentTimeMillis();
                    this.field3330 = (long) RecoveredType51.operation1108(field3423, field3424);
                    this.field3335 = RecoveredType51.operation1108(field3425, field3426);
                    this.field3333 = RecoveredType51.operation1108(field3427, field3428);
                    this.field3334 = RecoveredType51.operation1108(field3429, field3430);
                }
                float floatValue1 = (float) Math.toDegrees(Math.atan2(-DELUXE_CLIENT.player.getVelocity().x, DELUXE_CLIENT.player.getVelocity().z)) + this.field3333;
                float floatValue2_3 = (float) ((Math.sin(DELUXE_CLIENT.player.age * field3431) * field3432 + Math.sin(DELUXE_CLIENT.player.age * field3433 + field3434) * field3435) * field3436);
                RecoveredType330.getInstance().operation3031(new RecoveredType230(floatValue1 + floatValue2_3, this.field3334 + floatValue2_3 / field3437), new RecoveredType171(this.field3335, this.field3335 * field3438, field3439, field3440), 0L, RecoveredType330.NestedType623.Empty);
            }
        }
    }

    private boolean operation1368() {
        if (DELUXE_CLIENT.currentScreen instanceof HandledScreen) {
            return false;
        } else {
            if (this.operation1354()) {
                this.field3326 = System.currentTimeMillis() + field3402;
            }
            if (System.currentTimeMillis() > this.field3326) {
                return false;
            } else if (!this.field3297.operation3610(this.operation1354() ? field3403 : field3404)) {
                return this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST;
            } else {
                this.field3297.operation3616();
                this.operation1373();
                BlockPos value1_32 = null;
                double doubleValue2_2 = field3405;
                for (byte byteValue4 = 0; byteValue4 < 360; byteValue4 += 30) {
                    BlockPos value5_5 = DELUXE_CLIENT.player.getBlockPos().add((int) (Math.cos(Math.toRadians(byteValue4)) * (this.operation1354() ? field3406 : field3407)), 0, (int) (Math.sin(Math.toRadians(byteValue4)) * (this.operation1354() ? field3408 : field3409)));
                    if (this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST) {
                        value5_5 = this.operation1405(value5_5);
                    }
                    if (!(this.operation1389(value5_5) <= doubleValue2_2)) {
                        doubleValue2_2 = this.operation1389(value5_5);
                        value1_32 = value5_5;
                    }
                }
                this.operation1378(value1_32);
                return this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST;
            }
        }
    }

    private void operation1369(ChestType value1_10, AutoWarden.NestedType481 value2_3) {
        if (this.field3307 == null) {
            if (DELUXE_CLIENT.player.age % 5 == 0) {
                this.field3307 = this.operation1412(value2x -> this.operation1351(value2x, value1_10) && !this.field3299.contains(value2x));
                if (this.field3307 == null) {
                    if (this.field3296.operation3610(field3365)) {
                        if (!this.field3299.isEmpty()) {
                            this.field3299.clear();
                            this.field3296.operation3616();
                        } else {
                            if (value1_10 == ChestType.SINGLE) {
                                ChatUtils.operation2021(field3366);
                                ChatUtils.operation2021(field3367);
                                ChatUtils.operation2021(field3368);
                            } else if (value2_3 == this.field3301) {
                                ChatUtils.operation2021(field3369);
                                this.field3296.operation3616();
                                return;
                            }
                            this.operation1387(value2_3);
                        }
                    }
                } else {
                    this.field3308 = this.operation1406(this.field3307);
                    if (this.field3301 == AutoWarden.NestedType481.DEPOSIT) {
                        ChatUtils.operation2021("Сдаю лут: двойной сундук " + this.field3307.toShortString() + ".");
                    }
                    this.operation1378(this.field3308 != null ? this.field3308 : this.field3307);
                }
            }
        } else if (this.operation1359(this.field3307, this.field3308)) {
            if (this.field3319++ > 200) {
                ChatUtils.operation2021("Не смог открыть сундук " + this.field3307.toShortString() + " за 10с" + (this.operation1372(this.field3307) ? field3370 : field3371) + ".");
                this.field3299.add(this.field3307);
                this.operation1387(value2_3);
            } else if (!this.operation1372(this.field3307)) {
                if (this.field3319 % 20 == 1) {
                    this.operation1378(this.field3308 != null ? this.field3308 : this.field3307);
                }
            } else {
                this.operation1337();
                this.operation1352(this.field3307);
            }
        }
    }

    private boolean operation1370(boolean flag1, Predicate<Slot> value2_4) {
        if (DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value3_6) {
            RecoveredType56.getInstance().setField2900(1);
            for (Slot value5_6 : value3_6.slots) {
                if (value5_6.id >= value3_6.getRows() * 9 != flag1 && value5_6.hasStack() && value2_4.test(value5_6)) {
                    this.field3321 = 0;
                    this.field3317 = true;
                    if (DELUXE_CLIENT.player.age % 2 == 0) {
                        RecoveredType118.operation1677(value5_6, 0, SlotActionType.QUICK_MOVE, false);
                    }
                    return false;
                }
            }
            return ++this.field3321 >= 3;
        } else {
            return true;
        }
    }

    private double operation1371(BlockPos value1_11) {
        double doubleValue2_3 = field3493;
        for (BlockPos value5_7 : this.field3311) {
            doubleValue2_3 = Math.min(doubleValue2_3, Math.hypot(value5_7.getX() - value1_11.getX(), value5_7.getZ() - value1_11.getZ()));
        }
        return doubleValue2_3;
    }

    private boolean operation1372(BlockPos value1_12) {
        return value1_12 != null && DELUXE_CLIENT.player.getEyePos().distanceTo(Vec3d.ofCenter(value1_12)) <= DELUXE_CLIENT.player.getBlockInteractionRange() - 1.0;
    }

    private void operation1373() {
        if (DELUXE_CLIENT.options != null) {
            DELUXE_CLIENT.options.useKey.setPressed(false);
        }
    }

    private Vec3d operation1374(BlockPos value1_13) {
        Vec3d position2_2 = Vec3d.ofCenter(value1_13);
        Vec3d position3 = null;
        double doubleValue4 = field3392;
        for (double doubleValue6 = field3393; doubleValue6 <= field3394; doubleValue6 += field3401) {
            for (double doubleValue8 = field3395; doubleValue8 <= field3396; doubleValue8 += field3400) {
                for (double doubleValue10 = field3397; doubleValue10 <= field3398; doubleValue10 += field3399) {
                    Vec3d position12 = position2_2.add(doubleValue6, doubleValue8, doubleValue10);
                    if (!(position12.squaredDistanceTo(position2_2) >= doubleValue4) && this.operation1411(DELUXE_CLIENT.world.raycast(new RaycastContext(DELUXE_CLIENT.player.getEyePos(), position12, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player)).getBlockPos(), value1_13)) {
                        doubleValue4 = position12.squaredDistanceTo(position2_2);
                        position3 = position12;
                    }
                }
            }
        }
        return position3;
    }

    private boolean operation1377(BlockPos value1_14) {
        if (!DELUXE_CLIENT.world.getEntitiesByClass(WardenEntity.class, new Box(value1_14).expand(field3412), value0 -> value0.isAlive()).isEmpty()) {
            return true;
        } else {
            for (PlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
                if (player3 != DELUXE_CLIENT.player && player3.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(value1_14)) <= field3413 && this.operation1350(player3)) {
                    return true;
                }
            }
            return false;
        }
    }

    private void operation1378(BlockPos value1_15) {
        if (value1_15 != null) {
            if (!this.field3313 || !value1_15.equals(this.field3309) || this.field3310.operation3610(field3497)) {
                RecoveredType330.getInstance().operation3026();
                this.field3313 = true;
                this.field3309 = value1_15;
                this.field3310.operation3616();
                ChatUtils.operation2017("#go " + value1_15.getX() + " " + value1_15.getY() + " " + value1_15.getZ());
            }
        }
    }

    private boolean operation1379(ItemStack itemStack1_3) {
        return this.operation1416(itemStack1_3) || this.operation1346(itemStack1_3) || this.operation1362(itemStack1_3);
    }

    private void operation1380() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.interactionManager != null) {
            if (this.field3336 <= 0) {
                this.field3336 = this.operation1417();
            }
            if (DELUXE_CLIENT.player.getEntityPos().squaredDistanceTo(this.field3325) < field3351) {
                this.field3320++;
            } else {
                this.field3320 = 0;
            }
            this.field3325 = DELUXE_CLIENT.player.getEntityPos();
            if (!this.field3316 && !(DELUXE_CLIENT.currentScreen instanceof DeathScreen)) {
                this.operation1360();
                this.operation1336();
                this.operation1367();
                if (this.operation1354()) {
                    this.operation1373();
                } else if (this.operation1341() || this.operation1396()) {
                    return;
                }
                if (!this.operation1407() && this.field3301 != AutoWarden.NestedType481.WARP) {
                    if (this.field3336 > 0) {
                        ChatUtils.operation2021("Измерение «" + DELUXE_CLIENT.world.getRegistryKey().getValue().getPath() + "» вместо оверворлда — ухожу домой сдаваться.");
                        this.operation1361(TEXT_HOME_2, this.field3336, AutoWarden.NestedType481.DEPOSIT);
                    }
                } else {
                    switch(this.field3301) {
                        case SUPPLY:
                            if (this.operation1339()) {
                                if (this.operation1343() || this.field3296.operation3610(field3352) && DELUXE_CLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                                    this.operation1338();
                                    if (this.field3307 != null) {
                                        this.field3299.add(this.field3307);
                                    }
                                    this.operation1387(RecoveredType118.operation1690(this::operation1416) == -1 && this.operation1412(value1x -> this.operation1351(value1x, ChestType.SINGLE) && !this.field3299.contains(value1x)) != null ? AutoWarden.NestedType481.SUPPLY : AutoWarden.NestedType481.BUFF);
                                    return;
                                }
                                return;
                            }
                            if (DELUXE_CLIENT.player.age % 20 == 0 && this.operation1399() && this.operation1412(value1x_2 -> this.operation1351(value1x_2, ChestType.LEFT) && !this.field3299.contains(value1x_2) && DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(value1x_2)) < field3523) != null) {
                                this.operation1387(AutoWarden.NestedType481.DEPOSIT);
                                return;
                            }
                            if (!this.operation1381()) {
                                this.operation1387(AutoWarden.NestedType481.BUFF);
                                return;
                            }
                            this.operation1369(ChestType.SINGLE, AutoWarden.NestedType481.BUFF);
                            break;
                        case BUFF:
                            if (DELUXE_CLIENT.player.getHealth() < field3353 && DELUXE_CLIENT.player.getHungerManager().getFoodLevel() >= 18) {
                                return;
                            }
                            if (this.operation1355() > 0 && this.operation1417() > 0 && this.operation1417() != this.operation1355()) {
                                this.operation1361("clan home " + this.field3294.operation2119(), this.operation1355(), AutoWarden.NestedType481.HUNT);
                                return;
                            }
                            this.operation1361("clan home " + this.field3294.operation2119(), 0, AutoWarden.NestedType481.HUNT);
                            break;
                        case WARP:
                            if (this.field3304 > 0) {
                                if (this.operation1417() != this.field3304) {
                                    if (this.field3305 && !this.field3296.operation3610(field3354)) {
                                        return;
                                    }
                                    this.operation1338();
                                    this.operation1337();
                                    DELUXE_CLIENT.player.networkHandler.sendChatCommand("an" + this.field3304);
                                    this.field3305 = true;
                                    this.field3296.operation3616();
                                    return;
                                }
                                if (this.field3305 && !this.field3296.operation3610(field3355)) {
                                    return;
                                }
                                this.field3304 = 0;
                                this.field3305 = false;
                                this.field3306 = false;
                                this.field3296.operation3616();
                                return;
                            }
                            if (this.field3303 == null) {
                                this.operation1387(this.field3302);
                                return;
                            }
                            if (!this.field3305) {
                                this.operation1338();
                                this.operation1337();
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field3303);
                                this.field3305 = true;
                                this.field3296.operation3616();
                                return;
                            }
                            if (!this.field3306) {
                                if (this.operation1398()) {
                                    this.field3296.operation3616();
                                }
                                if (this.field3296.operation3610(field3356)) {
                                    this.field3305 = false;
                                }
                                return;
                            }
                            if (this.operation1398()) {
                                return;
                            }
                            if (this.operation1365()) {
                                return;
                            }
                            if (this.field3302 == AutoWarden.NestedType481.HUNT) {
                                if (this.operation1417() > 0 && this.operation1355() > 0 && this.operation1417() != this.operation1355()) {
                                    ChatUtils.operation2021("Клан-хом утащил на анархию " + this.operation1417() + " вместо " + this.operation1355() + " — убираю её из списка выездных.");
                                    this.field3300.remove(Integer.valueOf(this.operation1355()));
                                }
                                this.field3298.clear();
                                this.field3339 = 0;
                                this.field3312.clear();
                            }
                            this.operation1387(this.field3302);
                            break;
                        case HUNT:
                            if (!this.operation1415(DELUXE_CLIENT.player.getBlockPos())) {
                                if (DELUXE_CLIENT.player.age % 20 == 0 && this.operation1399() && this.operation1412(value1x_3 -> this.operation1351(value1x_3, ChestType.LEFT) && !this.field3299.contains(value1x_3) && DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(value1x_3)) < field3522) != null) {
                                    this.operation1337();
                                    this.operation1387(AutoWarden.NestedType481.DEPOSIT);
                                    return;
                                }
                                if (!this.field3297.operation3610(field3357)) {
                                    return;
                                }
                                this.field3297.operation3616();
                                this.operation1378(this.operation1405(DELUXE_CLIENT.player.getBlockPos()));
                                return;
                            }
                            if (this.operation1339()) {
                                if (!this.operation1370(true, value1x_4 -> !this.operation1382(value1x_4.getStack()))) {
                                    return;
                                }
                                this.operation1338();
                                if (this.field3317) {
                                    this.field3339++;
                                }
                                this.field3317 = false;
                                return;
                            }
                            if (this.field3339 < 2 && !this.operation1414() && !(DELUXE_CLIENT.player.getHealth() < field3358) && DELUXE_CLIENT.player.getHungerManager().getFoodLevel() > 6) {
                                if (DELUXE_CLIENT.player.age % 5 == 0) {
                                    BlockPos value1_33 = this.operation1395();
                                    if (value1_33 == null) {
                                        value1_33 = this.operation1344();
                                    }
                                    if (value1_33 != null) {
                                        this.field3314 = this.operation1397(value1_33) < 0;
                                        this.field3307 = value1_33;
                                        this.field3308 = this.operation1406(value1_33);
                                        this.operation1378(this.field3308);
                                        this.operation1387(AutoWarden.NestedType481.CHEST);
                                        return;
                                    }
                                }
                                this.operation1357();
                                break;
                            }
                            if (!((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().isEmpty()) {
                                this.operation1357();
                                return;
                            }
                            this.operation1337();
                            this.operation1387(AutoWarden.NestedType481.ARENA);
                            return;
                        case CHEST:
                            if (this.field3307 == null || !(DELUXE_CLIENT.world.getBlockEntity(this.field3307) instanceof ChestBlockEntity)) {
                                this.operation1337();
                                this.operation1387(AutoWarden.NestedType481.HUNT);
                                return;
                            }
                            if (this.operation1339()) {
                                if (!this.operation1370(true, value1x_5 -> !this.operation1382(value1x_5.getStack())) && !this.field3296.operation3610(field3359)) {
                                    return;
                                }
                                this.operation1338();
                                this.field3298.add(this.field3307);
                                if (this.field3317) {
                                    this.field3339++;
                                }
                                this.operation1387(AutoWarden.NestedType481.HUNT);
                                return;
                            }
                            if (this.field3314 && this.operation1397(this.field3307) >= 0) {
                                this.field3298.add(this.field3307);
                                this.operation1337();
                                this.operation1387(AutoWarden.NestedType481.HUNT);
                                return;
                            }
                            if (!this.operation1359(this.field3307, this.field3308)) {
                                return;
                            }
                            if (this.operation1397(this.field3307) > 0 && !this.field3296.operation3610(field3360)) {
                                this.operation1337();
                                return;
                            }
                            if (this.field3319++ > 200) {
                                this.field3298.add(this.field3307);
                                this.operation1387(AutoWarden.NestedType481.HUNT);
                                return;
                            }
                            if (!this.operation1372(this.field3307)) {
                                if (this.field3319 % 20 == 1) {
                                    this.operation1378(this.field3308 != null ? this.field3308 : this.field3307);
                                }
                                return;
                            }
                            this.operation1337();
                            this.operation1352(this.field3307);
                            break;
                        case ARENA:
                            if (this.operation1365()) {
                                return;
                            }
                            if (this.operation1403() != -1) {
                                if (DELUXE_CLIENT.player.age % 2 != 0) {
                                    return;
                                }
                                RecoveredType118.operation1675(this.operation1403(), 0, SlotActionType.PICKUP, false);
                                this.field3296.operation3616();
                                return;
                            }
                            if (this.field3306) {
                                if (!this.field3296.operation3610(field3361)) {
                                    return;
                                }
                                this.operation1361(TEXT_HOME_HOME, this.field3336, AutoWarden.NestedType481.DEPOSIT);
                                return;
                            }
                            if (!this.field3305) {
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_DARENA);
                                this.field3305 = true;
                                this.field3296.operation3616();
                                return;
                            }
                            if (!this.field3296.operation3610(field3362)) {
                                return;
                            }
                            this.operation1338();
                            this.field3305 = false;
                            break;
                        case DEPOSIT:
                            if (this.operation1339()) {
                                if (!this.operation1370(false, this::operation1392)) {
                                    if (this.operation1366((GenericContainerScreenHandler) DELUXE_CLIENT.player.currentScreenHandler) != -1) {
                                        return;
                                    }
                                    ChatUtils.operation2021(field3363);
                                    this.field3299.add(this.field3307);
                                    this.operation1338();
                                    this.operation1387(AutoWarden.NestedType481.DEPOSIT);
                                    return;
                                }
                                if (!this.operation1358()) {
                                    return;
                                }
                                this.operation1338();
                                if (++this.field3338 > 2) {
                                    this.field3337++;
                                }
                                this.operation1387(AutoWarden.NestedType481.SUPPLY);
                                return;
                            }
                            this.operation1369(ChestType.LEFT, AutoWarden.NestedType481.DEPOSIT);
                    }
                }
            } else {
                this.operation1353();
            }
        }
    }

    private boolean operation1381() {
        return RecoveredType118.operation1690(this::operation1346) == -1 || RecoveredType118.operation1690(this::operation1416) == -1;
    }

    private boolean operation1382(ItemStack itemStack1_4) {
        return itemStack1_4.isOf(Items.PIGLIN_HEAD) || itemStack1_4.isOf(Items.ZOMBIE_HEAD) || itemStack1_4.isOf(Items.DISC_FRAGMENT_5) || itemStack1_4.isOf(Items.ENDER_CHEST) || itemStack1_4.isOf(Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE) || itemStack1_4.isOf(Items.PUFFERFISH) || itemStack1_4.isOf(Items.ECHO_SHARD) || itemStack1_4.isOf(Items.SCULK) || itemStack1_4.isOf(Items.CREEPER_HEAD) || itemStack1_4.isOf(Items.SKULL_BANNER_PATTERN) || itemStack1_4.isOf(Items.NAUTILUS_SHELL) || itemStack1_4.isOf(Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE) || itemStack1_4.isOf(Items.COOKED_MUTTON) || itemStack1_4.isOf(Items.SCULK_SENSOR) || itemStack1_4.isOf(Items.GHAST_TEAR) || itemStack1_4.isOf(Items.BLAZE_SPAWN_EGG) || itemStack1_4.isOf(Items.ENCHANTING_TABLE) || itemStack1_4.contains(DataComponentTypes.JUKEBOX_PLAYABLE);
    }

    private boolean operation1383(BlockPos value1_16) {
        return DELUXE_CLIENT.world.getBlockState(value1_16).getCollisionShape(DELUXE_CLIENT.world, value1_16).isEmpty() && DELUXE_CLIENT.world.getBlockState(value1_16.up()).getCollisionShape(DELUXE_CLIENT.world, value1_16.up()).isEmpty() && !DELUXE_CLIENT.world.getBlockState(value1_16.down()).getCollisionShape(DELUXE_CLIENT.world, value1_16.down()).isEmpty() && !this.operation1386(value1_16) && !this.operation1386(value1_16.up()) && !this.operation1386(value1_16.down());
    }

    public static AutoWarden getInstance() {
        if (field3279 == null) {
            field3279 = new AutoWarden();
        }
        return field3279;
    }

    private boolean operation1386(BlockPos value1_17) {
        return DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.TWISTING_VINES) || DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.TWISTING_VINES_PLANT) || DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.WEEPING_VINES) || DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.WEEPING_VINES_PLANT) || DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.SCULK_SENSOR) || DELUXE_CLIENT.world.getBlockState(value1_17).isOf(Blocks.SCULK_SHRIEKER);
    }

    private void operation1387(AutoWarden.NestedType481 value1_18) {
        this.field3301 = value1_18;
        this.field3296.operation3616();
        this.field3318 = 0;
        this.field3319 = 0;
        this.field3321 = 0;
        this.field3322 = 0;
        this.field3324 = -1;
        this.field3317 = false;
        this.field3305 = false;
        this.field3306 = false;
        this.operation1373();
        if (value1_18 != AutoWarden.NestedType481.CHEST) {
            this.field3307 = null;
            this.field3308 = null;
        }
        if (value1_18 == AutoWarden.NestedType481.BUFF) {
            this.field3299.clear();
        }
    }

    private void operation1388(RecoveredType277 value1_19) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field3313 && this.field3309 != null) {
            Vec3d position2_3 = DELUXE_CLIENT.player.getEntityPos().add(0.0, field3499, 0.0);
            Vec3d position3_2 = Vec3d.ofCenter(this.field3309);
            Vec3d position4 = position3_2.subtract(position2_3).normalize();
            value1_19.getField16375().push();
            value1_19.getField16375().translate(position2_3.x - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, position2_3.y - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, position2_3.z - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
            VertexConsumer value5_8 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines());
            value5_8.vertex(value1_19.getField16375().peek(), 0.0F, 0.0F, 0.0F).color(RecoveredType323.operation2922(RecoveredType7.field403, field3500)).normal(value1_19.getField16375().peek(), (float) position4.x, (float) position4.y, (float) position4.z).lineWidth(field3501);
            value5_8.vertex(value1_19.getField16375().peek(), (float) (position3_2.x - position2_3.x), (float) (position3_2.y - position2_3.y), (float) (position3_2.z - position2_3.z)).color(RecoveredType7.field403).normal(value1_19.getField16375().peek(), (float) position4.x, (float) position4.y, (float) position4.z).lineWidth(field3502);
            DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
            value1_19.getField16375().pop();
        }
    }

    private double operation1389(BlockPos value1_20) {
        double doubleValue2_4 = field3410;
        for (Entity entity5 : DELUXE_CLIENT.world.getOtherEntities(DELUXE_CLIENT.player, new Box(value1_20).expand(field3411), value0_2 -> value0_2 instanceof PlayerEntity || value0_2 instanceof WardenEntity)) {
            doubleValue2_4 = Math.min(doubleValue2_4, Math.hypot(entity5.getX() - value1_20.getX(), entity5.getZ() - value1_20.getZ()));
        }
        return doubleValue2_4;
    }

    private boolean operation1390(ItemStack itemStack1_5, RegistryEntry<StatusEffect> entry2) {
        if (itemStack1_5.isOf(Items.POTION) && itemStack1_5.get(DataComponentTypes.POTION_CONTENTS) != null) {
            for (StatusEffectInstance value4_2 : ((PotionContentsComponent) itemStack1_5.get(DataComponentTypes.POTION_CONTENTS)).getEffects()) {
                if (value4_2.getEffectType().value() == entry2.value()) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    private boolean operation1392(Slot value1_21) {
        if (this.operation1346(value1_21.getStack())) {
            return value1_21.getIndex() != RecoveredType118.operation1690(this::operation1346);
        } else if (this.operation1362(value1_21.getStack())) {
            return value1_21.getIndex() != RecoveredType118.operation1690(this::operation1362);
        } else {
            return this.operation1416(value1_21.getStack()) ? value1_21.getIndex() != RecoveredType118.operation1690(this::operation1416) : true;
        }
    }

    private boolean operation1393(Predicate<ItemStack> value1_22, float floatValue2) {
        this.field3315 = true;
        if (DELUXE_CLIENT.player.getVelocity().horizontalLengthSquared() > field3447) {
            this.operation1337();
            return true;
        } else {
            RecoveredType330.getInstance().operation3019(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), floatValue2), new RecoveredType171(field3448, field3449, field3450, field3451), field3452);
            if (Math.abs(DELUXE_CLIENT.player.getPitch() - floatValue2) > field3453) {
                return true;
            } else if (RecoveredType118.operation1686(value1_22, 0, 8) == -1) {
                if (!RecoveredType121.getInstance().operation1734()) {
                    RecoveredType121.getInstance().operation1746(RecoveredType118.operation1690(value1_22), 8, 1);
                }
                return true;
            } else if (RecoveredType118.operation1682() != RecoveredType118.operation1686(value1_22, 0, 8)) {
                RecoveredType118.operation1691(RecoveredType118.operation1686(value1_22, 0, 8), false);
                return true;
            } else if (DELUXE_CLIENT.currentScreen == null) {
                DELUXE_CLIENT.options.useKey.setPressed(true);
                return true;
            } else {
                if (!DELUXE_CLIENT.player.isUsingItem()) {
                    RecoveredType118.operation1673(Hand.MAIN_HAND);
                }
                return true;
            }
        }
    }

    private int operation1394() {
        for (int index1 = 8; index1 >= 0; index1--) {
            if (!DELUXE_CLIENT.player.getInventory().getStack(index1).isEmpty() && !this.operation1379(DELUXE_CLIENT.player.getInventory().getStack(index1))) {
                return index1;
            }
        }
        return -1;
    }

    private BlockPos operation1395() {
        BlockPos value1_34 = null;
        double doubleValue2_5 = field3483;
        for (int index4_2 = DELUXE_CLIENT.player.getChunkPos().x - 9; index4_2 <= DELUXE_CLIENT.player.getChunkPos().x + 9; index4_2++) {
            for (int index5 = DELUXE_CLIENT.player.getChunkPos().z - 9; index5 <= DELUXE_CLIENT.player.getChunkPos().z + 9; index5++) {
                if (DELUXE_CLIENT.world.isChunkLoaded(index4_2, index5)) {
                    for (BlockEntity entity7 : DELUXE_CLIENT.world.getChunk(index4_2, index5).getBlockEntities().values()) {
                        if (entity7 instanceof ChestBlockEntity && !(entity7 instanceof TrappedChestBlockEntity)) {
                            BlockPos value8 = entity7.getPos().toImmutable();
                            if (this.operation1415(value8) && this.operation1351(value8, ChestType.SINGLE)) {
                                int index9 = this.operation1397(value8);
                                if (index9 >= 0) {
                                    this.field3312.put(value8, System.currentTimeMillis() + index9 * field3484);
                                } else {
                                    this.field3312.remove(value8);
                                }
                                if (!this.field3298.contains(value8) && index9 <= this.field3295.operation2119() && !this.operation1377(value8) && (index9 >= 0 || !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(value8)) > field3485)) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(value8)) >= doubleValue2_5)) {
                                    doubleValue2_5 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(value8));
                                    value1_34 = value8;
                                }
                            }
                        }
                    }
                }
            }
        }
        return value1_34;
    }

    private boolean operation1396() {
        if (!(DELUXE_CLIENT.currentScreen instanceof HandledScreen) && !this.field3315 && !DELUXE_CLIENT.player.isUsingItem() && !RecoveredType121.getInstance().operation1734() && !RecoveredType33.getInstance().operation960() && DELUXE_CLIENT.player.age % 5 == 0) {
            if ((this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST) && RecoveredType118.operation1688(Items.GLASS_BOTTLE) != -1) {
                if (RecoveredType118.operation1682() != RecoveredType118.operation1688(Items.GLASS_BOTTLE)) {
                    RecoveredType118.operation1691(RecoveredType118.operation1688(Items.GLASS_BOTTLE), false);
                    return false;
                } else {
                    DELUXE_CLIENT.player.dropSelectedItem(true);
                    return false;
                }
            } else if ((this.field3301 == AutoWarden.NestedType481.HUNT || this.field3301 == AutoWarden.NestedType481.CHEST) && RecoveredType118.operation1680(Items.GLASS_BOTTLE) != -1 && RecoveredType118.operation1695(0, 8) != -1) {
                RecoveredType121.getInstance().operation1746(RecoveredType118.operation1680(Items.GLASS_BOTTLE), RecoveredType118.operation1695(0, 8), 1);
                return false;
            } else if (DELUXE_CLIENT.player.getMainHandStack().isEmpty()) {
                return false;
            } else if (RecoveredType118.operation1695(0, 8) != -1) {
                RecoveredType118.operation1691(RecoveredType118.operation1695(0, 8), false);
                return false;
            } else if (this.operation1394() != -1 && RecoveredType118.operation1695(9, 35) != -1) {
                this.operation1337();
                if (DELUXE_CLIENT.player.getVelocity().horizontalLengthSquared() > field3454) {
                    return true;
                } else {
                    RecoveredType121.getInstance().operation1746(this.operation1394(), RecoveredType118.operation1695(9, 35), 1);
                    return true;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private AutoWarden() {
        this.field3294 = this.addSetting(new RecoveredType2(field3343, field3344, 1.0, 1.0, field3345, 1.0));
        this.field3295 = this.addSetting(new RecoveredType2(field3346, field3347, field3348, field3349, field3350, 1.0));
    }

    private int operation1397(BlockPos value1_23) {
        if (value1_23 != null && DELUXE_CLIENT.world != null) {
            for (Entity entity3 : DELUXE_CLIENT.world.getOtherEntities(DELUXE_CLIENT.player, new Box(value1_23).expand(field3479, field3480, field3481), value0_3 -> value0_3 instanceof ArmorStandEntity entity1x && entity1x.hasCustomName() || value0_3 instanceof TextDisplayEntity)) {
                Matcher value4_3 = field3280.matcher((entity3 instanceof TextDisplayEntity entity5_2 ? entity5_2.getText() : entity3.getName()).getString().replaceAll(field3482, "").trim());
                if (value4_3.find()) {
                    if (value4_3.group(1) != null) {
                        return Integer.parseInt(value4_3.group(1)) * 60 + Integer.parseInt(value4_3.group(2));
                    }
                    if (value4_3.group(3) != null) {
                        return Integer.parseInt(value4_3.group(3));
                    }
                    return Integer.parseInt(value4_3.group(4)) * 60;
                }
            }
            return -1;
        } else {
            return -1;
        }
    }

    private boolean operation1398() {
        for (ClientBossBar value2_6 : ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().values()) {
            if (field3282.matcher(value2_6.getName().getString().replaceAll(field3364, "").trim()).matches()) {
                return true;
            }
        }
        return false;
    }

    private boolean operation1399() {
        int intValue1 = 0;
        for (int index2 = 0; index2 < 36; index2++) {
            if (!DELUXE_CLIENT.player.getInventory().getStack(index2).isEmpty()) {
                if (this.operation1416(DELUXE_CLIENT.player.getInventory().getStack(index2))) {
                    intValue1 += DELUXE_CLIENT.player.getInventory().getStack(index2).getCount();
                } else if (!this.operation1379(DELUXE_CLIENT.player.getInventory().getStack(index2))) {
                    return true;
                }
            }
        }
        return intValue1 > 1;
    }

    private boolean operation1401() {
        for (PlayerEntity player2_2 : DELUXE_CLIENT.world.getPlayers()) {
            if (player2_2 != DELUXE_CLIENT.player && !(DELUXE_CLIENT.player.squaredDistanceTo(player2_2) > field3419) && (DELUXE_CLIENT.player.squaredDistanceTo(player2_2) < field3420 || this.operation1350(player2_2) || Math.abs(MathHelper.wrapDegrees(player2_2.getHeadYaw() - (float) Math.toDegrees(Math.atan2(player2_2.getX() - DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getZ() - player2_2.getZ())))) < field3421)) {
                return true;
            }
        }
        return false;
    }

    private boolean operation1402(double doubleValue1) {
        for (PlayerEntity player4 : DELUXE_CLIENT.world.getPlayers()) {
            if (player4 != DELUXE_CLIENT.player && DELUXE_CLIENT.player.squaredDistanceTo(player4) <= doubleValue1 * doubleValue1) {
                return true;
            }
        }
        return false;
    }

    private int operation1403() {
        if (DELUXE_CLIENT.currentScreen instanceof HandledScreen value1_38) {
            if (value1_38.getScreenHandler().slots.size() > 24 && value1_38.getScreenHandler().getSlot(24).hasStack() && value1_38.getScreenHandler().getSlot(24).getStack().isOf(Items.PUFFERFISH)) {
                return 24;
            } else {
                for (Slot value3_5 : value1_38.getScreenHandler().slots) {
                    if (value3_5.hasStack() && value3_5.getStack().getName().getString().replaceAll(field3476, "").contains(field3477)) {
                        return value3_5.id;
                    }
                }
                return -1;
            }
        } else {
            return -1;
        }
    }

    private boolean operation1404(ItemStack itemStack1_6) {
        return this.operation1346(itemStack1_6) && RecoveredType118.operation1690(this::operation1346) == -1 || this.operation1362(itemStack1_6) && RecoveredType118.operation1690(this::operation1362) == -1 || this.operation1416(itemStack1_6) && RecoveredType118.operation1690(this::operation1416) == -1;
    }

    private BlockPos operation1405(BlockPos value1_24) {
        return new BlockPos(MathHelper.clamp(value1_24.getX(), -2051, -1937), value1_24.getY(), MathHelper.clamp(value1_24.getZ(), -2060, -1945));
    }

    @Override
    protected void onDisable() {
        this.operation1373();
        RecoveredType56.getInstance().setField2900(-1);
        this.field3328 = 0L;
        WardenHelper.getInstance().setEnabledSilently(false);
        if (DELUXE_CLIENT.player != null) {
            this.operation1337();
            for (String text4_2 : field3293) {
                ChatUtils.operation2017(text4_2);
            }
            RecoveredType330.getInstance().operation3026();
            DELUXE_CLIENT.player.setSneaking(false);
        }
    }

    private BlockPos operation1406(BlockPos value1_25) {
        BlockPos value2_7 = null;
        double doubleValue3 = field3496;
        for (int index5_2 = -1; index5_2 <= 1; index5_2++) {
            for (int index6 = -1; index6 <= 1; index6++) {
                for (int index7 = -1; index7 <= 1; index7++) {
                    if ((index5_2 != 0 || index6 != 0) && this.operation1383(value1_25.add(index5_2, index7, index6)) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value1_25.add(index5_2, index7, index6))) >= doubleValue3)) {
                        doubleValue3 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofBottomCenter(value1_25.add(index5_2, index7, index6)));
                        value2_7 = value1_25.add(index5_2, index7, index6);
                    }
                }
            }
        }
        return value2_7;
    }

    private boolean operation1407() {
        return DELUXE_CLIENT.world != null && DELUXE_CLIENT.world.getRegistryKey().getValue().getPath().equals(TEXT_OVERWORLD);
    }

    private long operation1409() {
        return DELUXE_CLIENT.player.getStatusEffect(StatusEffects.SPEED) == null ? 0L : DELUXE_CLIENT.player.getStatusEffect(StatusEffects.SPEED).getDuration() * field3475;
    }

    private int operation1410(GenericContainerScreenHandler value1_26) {
        return this.operation1366(value1_26) != -1 ? this.operation1366(value1_26) : RecoveredType118.operation1692(RecoveredType118.operation1695(0, 35));
    }

    private boolean operation1411(BlockPos value1_27, BlockPos value2_5) {
        return value1_27.equals(value2_5) || value1_27.getSquaredDistance(value2_5) <= 1.0 && DELUXE_CLIENT.world.getBlockEntity(value1_27) instanceof ChestBlockEntity && !this.operation1351(value2_5, ChestType.SINGLE);
    }

    private BlockPos operation1412(Predicate<BlockPos> value1_28) {
        BlockPos value2_8 = null;
        double doubleValue3_2 = field3487;
        for (int index5_3 = DELUXE_CLIENT.player.getChunkPos().x - 9; index5_3 <= DELUXE_CLIENT.player.getChunkPos().x + 9; index5_3++) {
            for (int index6_2 = DELUXE_CLIENT.player.getChunkPos().z - 9; index6_2 <= DELUXE_CLIENT.player.getChunkPos().z + 9; index6_2++) {
                if (DELUXE_CLIENT.world.isChunkLoaded(index5_3, index6_2)) {
                    for (BlockEntity entity8 : DELUXE_CLIENT.world.getChunk(index5_3, index6_2).getBlockEntities().values()) {
                        if (entity8 instanceof ChestBlockEntity && !(entity8 instanceof TrappedChestBlockEntity) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity8.getPos())) > field3488) && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity8.getPos())) >= doubleValue3_2) && value1_28.test(entity8.getPos())) {
                            doubleValue3_2 = DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity8.getPos()));
                            value2_8 = entity8.getPos().toImmutable();
                        }
                    }
                }
            }
        }
        return value2_8;
    }

    private boolean operation1414() {
        int intValue1_2 = 0;
        for (int index2_2 = 0; index2_2 < 36; index2_2++) {
            if (!DELUXE_CLIENT.player.getInventory().getStack(index2_2).isEmpty()) {
                if (++intValue1_2 >= 24) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean operation1415(BlockPos value1_29) {
        return this.operation1407() && value1_29.getX() >= -2060 && value1_29.getX() <= -1928 && value1_29.getZ() >= -2069 && value1_29.getZ() <= -1936;
    }

    private boolean operation1416(ItemStack itemStack1_7) {
        return itemStack1_7.isOf(Items.GOLDEN_CARROT);
    }

    private int operation1417() {
        if (DELUXE_CLIENT.world == null) {
            return -1;
        } else {
            ScoreboardObjective value1_35 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            if (value1_35 == null) {
                return -1;
            } else {
                Matcher value2_9 = field3281.matcher(value1_35.getDisplayName().getString().replaceAll(field3478, ""));
                int intValue3 = -1;
                while (value2_9.find()) {
                    intValue3 = Integer.parseInt(value2_9.group());
                }
                return intValue3;
            }
        }
    }

    private boolean operation1418(ItemStack itemStack1_8) {
        return !itemStack1_8.isOf(Items.PHANTOM_MEMBRANE) && !itemStack1_8.isOf(Items.ELYTRA) ? itemStack1_8.getName().getString().replaceAll(field3455, "").toLowerCase().contains(field3456) || itemStack1_8.getName().getString().replaceAll(field3457, "").toLowerCase().contains(field3458) || itemStack1_8.getName().getString().replaceAll(field3459, "").toLowerCase().contains(field3460) || itemStack1_8.getName().getString().replaceAll(field3461, "").toLowerCase().contains(field3462) || itemStack1_8.getName().getString().replaceAll(field3463, "").toLowerCase().contains(field3464) || itemStack1_8.getName().getString().replaceAll(field3465, "").toLowerCase().contains(field3466) || itemStack1_8.getName().getString().replaceAll(field3467, "").toLowerCase().contains(field3468) || itemStack1_8.getName().getString().replaceAll(field3469, "").toLowerCase().contains(field3470) || itemStack1_8.getName().getString().replaceAll(field3471, "").toLowerCase().contains(field3472) : true;
    }

    private static enum NestedType481 {

        SUPPLY,
        BUFF,
        WARP,
        HUNT,
        CHEST,
        ARENA,
        DEPOSIT
    }
}
