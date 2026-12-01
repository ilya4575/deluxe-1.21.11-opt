package client.modules.combat;

import client.events.RecoveredType290;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.utils.RecoveredType118;
import client.utils.RecoveredType12;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType17;
import client.utils.RecoveredType191;
import client.utils.RecoveredType237;
import client.utils.RecoveredType41;
import java.util.HashMap;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "AutoTotem", description = "Автоматически берёт тотем в левую руку по триггерам.", category = Category.COMBAT)
public final class AutoTotem extends Module {

    private static AutoTotem field16241;

    public RecoveredType197 field16242;

    public RecoveredType2 field16243;

    public RecoveredType2 field16244;

    public RecoveredType2 field16245;

    public RecoveredType2 field16246;

    public RecoveredType2 field16247;

    public RecoveredType2 field16248;

    public BooleanSetting field16249;

    public BooleanSetting field16250;

    public RecoveredType213 field16251;

    public BooleanSetting field16252;

    private ItemStack field16253 = ItemStack.EMPTY;

    private boolean field16254;

    private long field16255;

    private int field16256 = -1;

    private long field16257;

    private static final int field16258 = 20;

    private final HashMap<Integer, Double> field16259 = new HashMap<>();

    private final EventListener<RecoveredType290> field16260 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (DELUXE_CLIENT.world != this.field16261) {
                this.operation4806();
                this.field16255 = 0L;
                this.field16259.clear();
                this.field16261 = DELUXE_CLIENT.world;
            }
            this.operation4817();
            if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                if (System.currentTimeMillis() - this.field16257 >= field16344) {
                    if (this.field16254 && DELUXE_CLIENT.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING && !this.operation4819()) {
                        this.operation4806();
                    }
                    if (this.operation4812()) {
                        if (!this.operation4829() && this.operation4794() != -1) {
                            this.operation4816();
                        }
                    } else if (this.field16254 && System.currentTimeMillis() >= this.field16255) {
                        if (this.operation4824() != -1) {
                            this.operation4796();
                        }
                    }
                }
            }
        }
    };

    private ClientWorld field16261;

    private static final String field16262 = "Триггеры";

    private static final String field16263 = "Когда автоматически брать тотем в левую руку.";

    private static final String field16264 = "Здоровье";

    private static final String field16265 = "Падение";

    private static final String field16266 = "Динамит";

    private static final String field16267 = "Трезубец";

    private static final String field16268 = "Булава";

    private static final String field16269 = "Кристалл";

    private static final String field16270 = "Здоровье";

    private static final String field16271 = "Здоровье";

    private static final String field16272 = "При каком здоровье брать тотем.";

    private static final double field16273 = 8.0;

    private static final double field16274 = 19.0;

    private static final double field16275 = 0.5;

    private static final String field16276 = "Дистанция падения";

    private static final String field16277 = "С какой высоты падения брать тотем.";

    private static final double field16278 = 6.0;

    private static final double field16279 = 3.0;

    private static final double field16280 = 40.0;

    private static final double field16281 = 0.5;

    private static final String field16282 = "Радиус динамита";

    private static final String field16283 = "На каком расстоянии поджённый динамит берёт тотем.";

    private static final double field16284 = 8.0;

    private static final double field16285 = 16.0;

    private static final double field16286 = 0.5;

    private static final String field16287 = "Радиус трезубца";

    private static final String field16288 = "На каком расстоянии летящий трезубец берёт тотем.";

    private static final double field16289 = 8.0;

    private static final double field16290 = 16.0;

    private static final double field16291 = 0.5;

    private static final String field16292 = "Радиус кристалла";

    private static final String field16293 = "На каком расстоянии кристалл края берёт тотем.";

    private static final double field16294 = 6.0;

    private static final double field16295 = 16.0;

    private static final double field16296 = 0.5;

    private static final String field16297 = "Радиус булавы";

    private static final String field16298 = "На каком расстоянии по горизонтали игрок с булавой берёт тотем.";

    private static final double field16299 = 7.0;

    private static final double field16300 = 16.0;

    private static final double field16301 = 0.5;

    private static final String field16302 = "Сохранять зачарованный тотем";

    private static final String field16303 = "Берёт обычные тотемы, зачарованный только если обычных нет.";

    private static final String field16304 = "Брать зачарованный с сохранением";

    private static final String field16305 = "Дон-тотем в руке сохраняется, на замену берётся зачарованный тотем с выбранным названием для перебива.";

    private static final String field16306 = "Название тотема";

    private static final String field16307 = "Часть названия зачарованного тотема на замену.";

    private static final String field16308 = "Тирана";

    private static final String field16309 = "Отображать снесение тотема";

    private static final String field16310 = "Рисует призрака игрока на месте лопнувшего тотема.";

    private static final String field16311 = "Динамит";

    private static final String field16312 = "Трезубец";

    private static final String field16313 = "Кристалл";

    private static final String field16314 = "Здоровье";

    private static final String field16315 = "Падение";

    private static final String field16316 = "Булава";

    private static final long field16317 = 100L;

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final double field16318 = 2.0;

    private static final double field16319 = -0.1;

    private static final double field16320 = 0.5;

    private static final double field16321 = 1.5;

    private static final float field16322 = 2.5F;

    private static final double field16323 = -1.0;

    private static final double field16324 = 0.08;

    private static final double field16325 = 0.98;

    private static final float field16326 = 3.0F;

    private static final float field16327 = 4.0F;

    private static final float field16328 = 8.0F;

    private static final float field16329 = 12.0F;

    private static final float field16330 = 3.0F;

    private static final float field16331 = 22.0F;

    private static final float field16332 = 8.0F;

    private static final float field16333 = 0.5F;

    private static final float field16334 = 1.5F;

    private static final float field16335 = 4.0F;

    private static final float field16336 = 0.2F;

    private static final float field16337 = 20.0F;

    private static final float field16338 = 25.0F;

    private static final float field16339 = 0.15F;

    private static final float field16340 = 0.2F;

    private static final float field16341 = 25.0F;

    private static final float field16342 = 6.0F;

    private static final String field16343 = "Здоровье";

    private static final long field16344 = 250L;

    private static final String field16345 = "Кристалл";

    private static final String field16346 = "Булава";

    private static final String field16347 = "Трезубец";

    private static final String field16348 = "Динамит";

    private static final String field16349 = "Падение";

    private static final String field16350 = "Здоровье";

    private int operation4794() {
        if (this.operation4801()) {
            int intValue1 = RecoveredType118.operation1686(value1x -> value1x.getItem() == Items.TOTEM_OF_UNDYING && value1x.hasEnchantments() && !RecoveredType12.operation656(value1x) && this.operation4802(value1x) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value1x), 0, 35);
            if (intValue1 != -1) {
                return intValue1;
            }
        }
        if (!this.field16249.isValueRestored1601() && !this.field16250.isValueRestored1601()) {
            return RecoveredType118.operation1686(value0 -> value0.getItem() == Items.TOTEM_OF_UNDYING && !AutoSwap.getInstance().operation619(value0) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value0), 0, 35);
        } else {
            int intValue2 = RecoveredType118.operation1686(value1x_2 -> value1x_2.getItem() == Items.TOTEM_OF_UNDYING && !this.operation4800(value1x_2) && !AutoSwap.getInstance().operation619(value1x_2) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value1x_2), 0, 35);
            return intValue2 != -1 ? intValue2 : RecoveredType118.operation1686(value0_2 -> value0_2.getItem() == Items.TOTEM_OF_UNDYING && !AutoSwap.getInstance().operation619(value0_2) && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(value0_2), 0, 35);
        }
    }

    private void operation4796() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            if (this.field16254 && !this.operation4812() && System.currentTimeMillis() >= this.field16255) {
                if (DELUXE_CLIENT.player.getOffHandStack().isEmpty()) {
                    int intValue2_2 = this.operation4815();
                    if (intValue2_2 != -1) {
                        this.field16257 = System.currentTimeMillis();
                        this.operation4806();
                        RecoveredType121.getInstance().operation1747(intValue2_2, 40, 1);
                    }
                } else if (DELUXE_CLIENT.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING) {
                    int intValue1_2 = this.operation4824();
                    if (intValue1_2 != -1) {
                        this.field16257 = System.currentTimeMillis();
                        this.operation4806();
                        RecoveredType121.getInstance().operation1747(intValue1_2, 40, 1);
                    }
                }
            }
        }
    }

    private float operation4798(AbstractClientPlayerEntity player1) {
        float floatValue2_2 = 1.0F;
        for (Entry entry4 : ((AttributeModifiersComponent) player1.getMainHandStack().getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT)).modifiers()) {
            if (entry4.attribute().matches(EntityAttributes.ATTACK_DAMAGE) && entry4.slot().matches(EquipmentSlot.MAINHAND) && entry4.modifier().operation() == Operation.ADD_VALUE) {
                floatValue2_2 += (float) entry4.modifier().value();
            }
        }
        return Math.max(floatValue2_2, field16342) + this.operation4811(player1.getOffHandStack());
    }

    private boolean operation4800(ItemStack itemStack1) {
        return this.field16250.isValueRestored1601() && !this.field16251.getValue().isEmpty() && !RecoveredType12.operation656(itemStack1) && this.operation4802(itemStack1) ? false : RecoveredType12.operation656(itemStack1) || itemStack1.hasEnchantments();
    }

    private boolean operation4801() {
        return this.field16250.isValueRestored1601() && !this.field16251.getValue().isEmpty() && this.field16242.operation3993(field16343) && DELUXE_CLIENT.player.getHealth() + DELUXE_CLIENT.player.getAbsorptionAmount() <= this.field16243.getValueRestored2128();
    }

    public boolean operation4802(ItemStack itemStack1_2) {
        RecoveredType237.operation4602();
        boolean flag2_2 = false;
        for (RecoveredType17 value4 : RecoveredType237.getField15515()) {
            if (value4.item() == Items.TOTEM_OF_UNDYING && value4.name().toLowerCase().contains(this.field16251.getValue().toLowerCase())) {
                flag2_2 = true;
                if (RecoveredType17.CHECKER.test(itemStack1_2, value4)) {
                    return true;
                }
            }
        }
        return !flag2_2 && itemStack1_2.getName().getString().toLowerCase().contains(this.field16251.getValue().toLowerCase());
    }

    private boolean operation4803() {
        for (Entity entity2 : DELUXE_CLIENT.world.getEntities()) {
            if (entity2 instanceof TntEntity && entity2.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16245.getValueRestored2128() * this.field16245.getValueRestored2128()) {
                return true;
            }
        }
        return false;
    }

    private boolean operation4804() {
        if (((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents().isEmpty()) {
            return false;
        } else {
            for (AbstractClientPlayerEntity player2 : DELUXE_CLIENT.world.getPlayers()) {
                if (!ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME)) {
                    if (player2 != DELUXE_CLIENT.player && !RecoveredType191.operation2041(player2.getGameProfile().name()) && player2.getMainHandStack().getItem() == Items.MACE && player2.getY() - DELUXE_CLIENT.player.getY() >= field16318 && player2.getY() - player2.lastY < field16319 && DELUXE_CLIENT.player.squaredDistanceTo(player2.getX(), DELUXE_CLIENT.player.getY(), player2.getZ()) <= this.field16247.getValueRestored2128() * this.field16247.getValueRestored2128() && (player2.getX() - player2.lastX) * (DELUXE_CLIENT.player.getX() - player2.getX()) + (player2.getZ() - player2.lastZ) * (DELUXE_CLIENT.player.getZ() - player2.getZ()) >= 0.0) {
                        return true;
                    }
                } else if (player2 != DELUXE_CLIENT.player && !RecoveredType191.operation2041(player2.getGameProfile().name()) && player2.getMainHandStack().getItem() == Items.MACE && !(player2.getY() - DELUXE_CLIENT.player.getY() < field16320)) {
                    double doubleValue3 = this.field16259.getOrDefault(player2.getId(), player2.getY()) - Math.min(player2.getY(), DELUXE_CLIENT.player.getY() + DELUXE_CLIENT.player.getHeight());
                    if (!(doubleValue3 <= field16321) && this.operation4818(player2) && this.operation4822(player2, (float) doubleValue3) > field16322) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private AutoTotem() {
        this.field16242 = this.addSetting(new RecoveredType197(field16262, field16263, new String[] { field16264, field16265, field16266, field16267, field16268, field16269 }, field16270));
        this.field16243 = this.addSetting(new RecoveredType2(field16271, field16272, field16273, 1.0, field16274, field16275));
        this.field16244 = this.addSetting(new RecoveredType2(field16276, field16277, field16278, field16279, field16280, field16281));
        this.field16245 = this.addSetting(new RecoveredType2(field16282, field16283, field16284, 1.0, field16285, field16286));
        this.field16246 = this.addSetting(new RecoveredType2(field16287, field16288, field16289, 1.0, field16290, field16291));
        this.field16248 = this.addSetting(new RecoveredType2(field16292, field16293, field16294, 1.0, field16295, field16296));
        this.field16247 = this.addSetting(new RecoveredType2(field16297, field16298, field16299, 1.0, field16300, field16301));
        this.field16249 = this.addSetting(new BooleanSetting(field16302, field16303, true));
        this.field16250 = this.addSetting(new BooleanSetting(field16304, field16305, false));
        this.field16251 = this.addSetting(new RecoveredType213(field16306, field16307, field16308, 32));
        this.field16252 = this.addSetting(new BooleanSetting(field16309, field16310, false));
        this.field16251.operation3277(() -> this.field16250.isValueRestored1601());
        this.field16243.operation3277(() -> this.field16242.operation3993(field16350));
        this.field16244.operation3277(() -> this.field16242.operation3993(field16349));
        this.field16245.operation3277(() -> this.field16242.operation3993(field16348));
        this.field16246.operation3277(() -> this.field16242.operation3993(field16347));
        this.field16247.operation3277(() -> this.field16242.operation3993(field16346));
        this.field16248.operation3277(() -> this.field16242.operation3993(field16345));
    }

    private void operation4806() {
        this.field16254 = false;
        this.field16253 = ItemStack.EMPTY;
        this.field16256 = -1;
    }

    public boolean operation4807() {
        return this.isEnabled() && this.field16254;
    }

    private boolean operation4808() {
        for (Entity entity2_2 : DELUXE_CLIENT.world.getEntities()) {
            if (entity2_2 instanceof EndCrystalEntity && entity2_2.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16248.getValueRestored2128() * this.field16248.getValueRestored2128()) {
                return true;
            }
        }
        return false;
    }

    private float operation4811(ItemStack itemStack1_3) {
        if (itemStack1_3.isEmpty()) {
            return 0.0F;
        } else {
            float floatValue2_3 = 0.0F;
            RecoveredType237.operation4602();
            for (RecoveredType17 value4_2 : RecoveredType237.getField15515()) {
                if (!value4_2.attributes().isEmpty() && RecoveredType17.CHECKER.test(itemStack1_3, value4_2)) {
                    for (RecoveredType41 value6 : value4_2.attributes()) {
                        if (value6.attribute().matches(EntityAttributes.ATTACK_DAMAGE) && value6.operation() == Operation.ADD_VALUE) {
                            floatValue2_3 += (float) value6.amount();
                        }
                    }
                    return floatValue2_3;
                }
            }
            for (Entry entry8 : ((AttributeModifiersComponent) itemStack1_3.getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT)).modifiers()) {
                if (entry8.attribute().matches(EntityAttributes.ATTACK_DAMAGE) && entry8.modifier().operation() == Operation.ADD_VALUE) {
                    floatValue2_3 += (float) entry8.modifier().value();
                }
            }
            return floatValue2_3;
        }
    }

    private boolean operation4812() {
        boolean flag1_2 = this.field16242.operation3993(field16311);
        boolean flag2_3 = this.field16242.operation3993(field16312);
        boolean flag3_2 = this.field16242.operation3993(field16313);
        boolean flag4 = this.field16242.operation3993(field16314) && DELUXE_CLIENT.player.getHealth() + DELUXE_CLIENT.player.getAbsorptionAmount() <= this.field16243.getValueRestored2128() || this.field16242.operation3993(field16315) && this.operation4827();
        int intValue5 = !flag4 && (flag1_2 || flag2_3 || flag3_2) ? this.operation4823(flag1_2, flag2_3, flag3_2) : 0;
        if (!flag4 && (!flag1_2 || (intValue5 & 1) == 0) && (!flag2_3 || (intValue5 & 2) == 0) && (!this.field16242.operation3993(field16316) || !this.operation4804()) && (!flag3_2 || (intValue5 & 4) == 0)) {
            return false;
        } else {
            this.field16255 = System.currentTimeMillis() + field16317;
            return true;
        }
    }

    public static AutoTotem getInstance() {
        if (field16241 == null) {
            field16241 = new AutoTotem();
        }
        return field16241;
    }

    private int operation4815() {
        if (this.field16253.isEmpty()) {
            return -1;
        } else if (this.field16256 != -1 && ItemStack.areItemsAndComponentsEqual(DELUXE_CLIENT.player.getInventory().getStack(this.field16256), this.field16253)) {
            return this.field16256;
        } else {
            int intValue1_3 = RecoveredType118.operation1686(value1x_3 -> ItemStack.areItemsAndComponentsEqual(value1x_3, this.field16253), 0, 35);
            return intValue1_3 != -1 ? intValue1_3 : RecoveredType118.operation1686(value1x_4 -> value1x_4.getItem() == this.field16253.getItem(), 0, 35);
        }
    }

    private void operation4816() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
            if ((this.operation4812() || System.currentTimeMillis() < this.field16255) && !this.operation4829()) {
                int intValue1_4 = this.operation4794();
                if (intValue1_4 != -1) {
                    if (!this.field16254) {
                        this.field16253 = DELUXE_CLIENT.player.getOffHandStack().copy();
                        this.field16256 = intValue1_4;
                    }
                    this.field16254 = true;
                    this.field16257 = System.currentTimeMillis();
                    RecoveredType121.getInstance().operation1747(intValue1_4, 40, 1);
                }
            }
        }
    }

    private void operation4817() {
        if (DELUXE_CLIENT.player.age % 20 == 0) {
            this.field16259.keySet().removeIf(value0_3 -> DELUXE_CLIENT.world.getEntityById(value0_3) == null);
        }
        for (AbstractClientPlayerEntity player2_2 : DELUXE_CLIENT.world.getPlayers()) {
            if (player2_2 != DELUXE_CLIENT.player) {
                if (!player2_2.isOnGround() && !player2_2.isGliding() && !player2_2.isTouchingWater() && !player2_2.isClimbing() && !player2_2.hasVehicle()) {
                    this.field16259.merge(player2_2.getId(), player2_2.getY(), Math::max);
                } else {
                    this.field16259.put(player2_2.getId(), player2_2.getY());
                }
            }
        }
    }

    private boolean operation4818(AbstractClientPlayerEntity player1_2) {
        double doubleValue2 = this.field16247.getValueRestored2128() * this.field16247.getValueRestored2128();
        double doubleValue4 = player1_2.getX() - DELUXE_CLIENT.player.getX();
        double doubleValue6 = player1_2.getZ() - DELUXE_CLIENT.player.getZ();
        double doubleValue8 = player1_2.getY() - DELUXE_CLIENT.player.getY();
        double doubleValue10 = player1_2.getX() - player1_2.lastX;
        double doubleValue12 = player1_2.getZ() - player1_2.lastZ;
        double doubleValue14 = player1_2.getY() - player1_2.lastY;
        for (int index16 = 0; index16 < 40; index16++) {
            if (doubleValue4 * doubleValue4 + doubleValue6 * doubleValue6 <= doubleValue2) {
                return true;
            }
            if (doubleValue8 < field16323) {
                return false;
            }
            doubleValue14 = (doubleValue14 - field16324) * field16325;
            doubleValue8 += doubleValue14;
            doubleValue4 += doubleValue10;
            doubleValue6 += doubleValue12;
        }
        return false;
    }

    private boolean operation4819() {
        return DELUXE_CLIENT.player.getOffHandStack().isEmpty() && !this.field16253.isEmpty() && this.operation4815() != -1;
    }

    private float operation4822(AbstractClientPlayerEntity player1_3, float floatValue2) {
        ItemStack itemStack3 = player1_3.getMainHandStack();
        int intValue4 = EnchantmentHelper.getLevel(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.DENSITY), itemStack3);
        int intValue5_2 = EnchantmentHelper.getLevel(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.BREACH), itemStack3);
        float floatValue6 = floatValue2 <= field16326 ? field16327 * floatValue2 : (floatValue2 <= field16328 ? field16329 + 2.0F * (floatValue2 - field16330) : field16331 + floatValue2 - field16332);
        float floatValue7 = (this.operation4798(player1_3) + floatValue6 + field16333 * intValue4 * floatValue2) * field16334;
        float floatValue8 = DELUXE_CLIENT.player.getArmor();
        float floatValue9 = (float) DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
        float floatValue10 = MathHelper.clamp(MathHelper.clamp(floatValue8 - floatValue7 / (2.0F + floatValue9 / field16335), floatValue8 * field16336, field16337) / field16338 - field16339 * intValue5_2, 0.0F, 1.0F);
        float floatValue11 = floatValue7 * (1.0F - floatValue10);
        StatusEffectInstance value12 = DELUXE_CLIENT.player.getStatusEffect(StatusEffects.RESISTANCE);
        if (value12 != null) {
            floatValue11 *= Math.max(0.0F, 1.0F - (value12.getAmplifier() + 1) * field16340);
        }
        int intValue13 = 0;
        for (EquipmentSlot value17 : new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET }) {
            intValue13 += EnchantmentHelper.getLevel(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION), DELUXE_CLIENT.player.getEquippedStack(value17));
        }
        return floatValue11 * (1.0F - Math.min(intValue13, 20) / field16341);
    }

    private int operation4823(boolean flag1, boolean flag2, boolean flag3) {
        byte byteValue4 = 0;
        for (Entity entity6 : DELUXE_CLIENT.world.getEntities()) {
            if (flag1 && entity6 instanceof TntEntity && entity6.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16245.getValueRestored2128() * this.field16245.getValueRestored2128()) {
                byteValue4 |= 1;
            } else if (flag2 && entity6 instanceof TridentEntity && entity6.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16246.getValueRestored2128() * this.field16246.getValueRestored2128()) {
                byteValue4 |= 2;
            } else if (flag3 && entity6 instanceof EndCrystalEntity && entity6.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16248.getValueRestored2128() * this.field16248.getValueRestored2128()) {
                byteValue4 |= 4;
            }
            if (byteValue4 == (flag1 ? 1 : 0) + (flag2 ? 2 : 0) + (flag3 ? 4 : 0)) {
                break;
            }
        }
        return byteValue4;
    }

    private int operation4824() {
        if (!this.field16253.isEmpty()) {
            int intValue1_5 = this.operation4815();
            return intValue1_5 != -1 ? intValue1_5 : RecoveredType118.operation1695(0, 35);
        } else {
            return this.field16256 != -1 && DELUXE_CLIENT.player.getInventory().getStack(this.field16256).isEmpty() ? this.field16256 : RecoveredType118.operation1695(0, 35);
        }
    }

    private boolean operation4827() {
        return DELUXE_CLIENT.player.fallDistance >= this.field16244.getValueRestored2128();
    }

    private boolean operation4828() {
        for (Entity entity2_3 : DELUXE_CLIENT.world.getEntities()) {
            if (entity2_3 instanceof TridentEntity && entity2_3.squaredDistanceTo(DELUXE_CLIENT.player) < this.field16246.getValueRestored2128() * this.field16246.getValueRestored2128()) {
                return true;
            }
        }
        return false;
    }

    private boolean operation4829() {
        if (DELUXE_CLIENT.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING) {
            return false;
        } else if (this.operation4801() && !this.operation4802(DELUXE_CLIENT.player.getOffHandStack()) && this.operation4794() != -1 && this.operation4802(DELUXE_CLIENT.player.getInventory().getStack(this.operation4794()))) {
            return false;
        } else {
            return (this.field16249.isValueRestored1601() || this.field16250.isValueRestored1601()) && this.operation4800(DELUXE_CLIENT.player.getOffHandStack()) ? this.operation4794() == -1 || this.operation4800(DELUXE_CLIENT.player.getInventory().getStack(this.operation4794())) : true;
        }
    }
}
