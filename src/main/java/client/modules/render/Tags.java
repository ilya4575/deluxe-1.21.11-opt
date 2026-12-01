package client.modules.render;

import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.movement.AirStuck;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.MultiSelectSetting;
import client.settings.RecoveredType2;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType12;
import client.utils.EventListener;
import client.utils.RecoveredType164;
import client.utils.RecoveredType19;
import client.utils.RecoveredType191;
import client.utils.RecoveredType243;
import client.utils.RecoveredType267;
import client.utils.RecoveredType293;
import client.utils.RecoveredType305;
import client.utils.RecoveredType308;
import client.utils.RecoveredType323;
import client.utils.RecoveredType44;
import client.utils.RecoveredType63;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType72;
import client.utils.RecoveredType86;
import client.utils.RecoveredType94;
import client.utils.RecoveredType95;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import org.joml.Vector4f;

@ModuleInfo(name = "Tags", description = "Ники, предметы, броня и руки игроков поверх мира.", category = Category.RENDER)
public final class Tags extends Module {

    private static Tags field1;

    private static int field2 = new Color(15, 15, 15, 155).getRGB();

    private static int field3 = new Color(0, 255, 0, 40).getRGB();

    private static int field4 = new Color(255, 70, 70, 255).getRGB();

    private static int field5 = new Color(190, 30, 30, 150).getRGB();

    private static int field6 = new Color(160, 160, 160, 255).getRGB();

    private static int field7 = new Color(112, 255, 112, 255).getRGB();

    public MultiSelectSetting field8;

    public MultiSelectSetting field9;

    public BooleanSetting field10;

    public BooleanSetting field11;

    public RecoveredType2 field12;

    public RecoveredType2 field13;

    public RecoveredType2 field14;

    public BooleanSetting field15;

    public ColorSetting field16;

    public BooleanSetting field17;

    public BooleanSetting field18;

    public ColorSetting field19;

    private final HashMap<Integer, Vec3d> field20 = new HashMap<>();

    private final HashMap<Integer, Integer> field21 = new HashMap<>();

    private final HashMap<Integer, Integer> field22 = new HashMap<>();

    private final HashMap<Integer, Integer> field23 = new HashMap<>();

    private final EventListener<RecoveredType290> field24 = value1 -> {
        if (DELUXE_CLIENT.world != null) {
            if (this.field20.size() > 256) {
                this.field20.clear();
                this.field21.clear();
                this.field22.clear();
                this.field23.clear();
            }
            for (AbstractClientPlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
                Vec3d position4 = player3.getInterpolator().getLerpedPos();
                Vec3d position5 = this.field20.put(player3.getId(), position4);
                boolean flag6 = !player3.hasVehicle() && !player3.isGliding() && player3.getGameMode() != GameMode.CREATIVE && player3.getGameMode() != GameMode.SPECTATOR && !player3.isTouchingWater() && !player3.isInLava() && !player3.isClimbing() && DELUXE_CLIENT.world.isSpaceEmpty(player3, player3.getBoundingBox().offset(0.0, field198, 0.0));
                boolean flag7 = position5 != null && position5.squaredDistanceTo(position4) < field199;
                int index8 = flag6 && position5 != null && !flag7 ? this.field22.getOrDefault(player3.getId(), 0) + 1 : 0;
                this.field22.put(player3.getId(), index8);
                int index9 = index8 >= 25 ? 40 : Math.max(0, this.field23.getOrDefault(player3.getId(), 0) - 1);
                this.field23.put(player3.getId(), index9);
                this.field21.put(player3.getId(), flag6 && flag7 && index9 == 0 ? this.field21.getOrDefault(player3.getId(), 0) + 1 : 0);
            }
        }
    };

    private final EventListener<RecoveredType202> field25 = value1_2 -> {
            if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.gameRenderer != null) {
            RecoveredType44.setField2083(value1_2.getField5231());
            int intValue2 = DELUXE_CLIENT.getWindow().getScaledWidth();
            int intValue3_6 = DELUXE_CLIENT.getWindow().getScaledHeight();
            float floatValue4_5 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
            if (this.field28 != DELUXE_CLIENT.world || this.field26.size() > 512) {
                this.field26.clear();
                this.field27.clear();
                this.field28 = DELUXE_CLIENT.world;
            }
            if (this.operation506()) {
                RecoveredType164.operation1905(DELUXE_CLIENT.world);
            }
            for (Entity entity6 : DELUXE_CLIENT.world.getEntities()) {
                boolean flag7_2 = false;
                if (entity6 instanceof AbstractClientPlayerEntity player8 && this.field17.isValueRestored1601()) {
                    this.operation537(player8, value1_2.getField5232(), intValue2, intValue3_6, floatValue4_5);
                }
                if (entity6 instanceof AbstractClientPlayerEntity player11) {
                    flag7_2 = this.operation518(player11, value1_2.getField5232(), intValue2, intValue3_6, floatValue4_5);
                } else if (entity6 instanceof ItemEntity entity9 && this.field9.operation3991(1)) {
                    flag7_2 = this.operation534(entity9, value1_2.getField5232(), intValue2, intValue3_6, floatValue4_5);
                } else if (entity6 instanceof ProjectileEntity entity10 && this.field9.operation3991(1)) {
                    flag7_2 = this.operation527(entity10, value1_2.getField5232(), intValue2, intValue3_6, floatValue4_5);
                }
                if (flag7_2) {
                    RecoveredType94.operation3314(value1_2.getField5231());
                }
            }
        }
    };

    private final HashMap<Integer, Tags.NestedType444> field26 = new HashMap<>();

    private final HashMap<Integer, Tags.NestedType444> field27 = new HashMap<>();

    private ClientWorld field28;

    private final EventListener<RecoveredType277> field29 = value1_3 -> {
    };

    private static final int[][] field30 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };

    private final IdentityHashMap<Object, int[]> field31 = new IdentityHashMap<>();

    private static final String field32 = "Отображать";

    private static final String field33 = "На ком рисовать элементы и шейдер.";

    private static final String field34 = "Игроков";

    private static final String field35 = "Друзей";

    private static final String field36 = "Себя";

    private static final String field37 = "Игроков";

    private static final String field38 = "Друзей";

    private static final String field39 = "Себя";

    private static final String field40 = "Элементы";

    private static final String field41 = "Что рисовать поверх игроков и предметов.";

    private static final String field42 = "Ники";

    private static final String field43 = "Предметы";

    private static final String field44 = "Броню";

    private static final String field45 = "Руки";

    private static final String field46 = "Ники";

    private static final String field47 = "Предметы";

    private static final String field48 = "Руки";

    private static final String field49 = "Показывать донатные зелья игроков";

    private static final String field50 = "Донатные зелья, которыми задело игроков и тебя, и сколько осталось.";

    private static final String field51 = "Применить шейдер";

    private static final String field52 = "Применить шейдер";

    private static final String field53 = "Обводка и тень вокруг игроков.";

    private static final String field54 = "Оутлайн";

    private static final String field55 = "Сила обводки.";

    private static final double field56 = 0.8;

    private static final double field57 = 0.05;

    private static final String field58 = "Подсветка";

    private static final String field59 = "Сила свечения вокруг игроков.";

    private static final double field60 = 0.55;

    private static final double field61 = 3.0;

    private static final double field62 = 0.05;

    private static final String field63 = "Заливка";

    private static final String field64 = "Заливка игроков цветом.";

    private static final double field65 = 0.05;

    private static final String field66 = "Кастомный цвет";

    private static final String field67 = "Свой цвет вместо акцента темы.";

    private static final String field68 = "Цвет";

    private static final String field69 = "Цвет обводки и тени.";

    private static final String field70 = "Бокс";

    private static final String field71 = "Бокс";

    private static final String field72 = "Показывать хитбоксы игроков в мире.";

    private static final String field73 = "Кастомный цвет";

    private static final String field74 = "Свой цвет вместо акцента темы.";

    private static final String field75 = "Цвет";

    private static final String field76 = "Цвет обводки и заливки хитбокса.";

    private static final String field77 = "Себя";

    private static final String field78 = "Друзей";

    private static final String field79 = "Игроков";

    private static final float field80 = 0.875F;

    private static final float field81 = 0.5F;

    private static final float field82 = 0.875F;

    private static final float field83 = 0.5F;

    private static final float field84 = 0.75F;

    private static final float field85 = 0.75F;

    private static final int field86 = -16777216;

    private static final float field87 = 0.375F;

    private static final float field88 = 0.375F;

    private static final float field89 = 0.75F;

    private static final float field90 = 0.75F;

    private static final int field91 = -16777216;

    private static final int field92 = 16777215;

    private static final float field93 = 0.3F;

    private static final float field94 = 0.008F;

    private static final float field95 = 0.7F;

    private static final float field96 = 0.005F;

    private static final float field97 = 0.7F;

    private static final float field98 = 0.005F;

    private static final double field99 = 0.3;

    private static final float field100 = 6.0F;

    private static final float field101 = 3.0F;

    private static final float field102 = 6.0F;

    private static final String TEXT_AIRSTUCK = "AIRSTUCK";

    private static final float field103 = 6.0F;

    private static final String field104 = "[";

    private static final float field105 = 6.0F;

    private static final float field106 = 6.0F;

    private static final String field107 = "/";

    private static final float field108 = 6.0F;

    private static final float field109 = 6.0F;

    private static final String field110 = "]";

    private static final float field111 = 6.0F;

    private static final float field112 = 12.0F;

    private static final float field113 = 3.0F;

    private static final float field114 = 6.0F;

    private static final float field115 = 6.0F;

    private static final float field116 = 0.08F;

    private static final float field117 = 3.65F;

    private static final float field118 = 0.7F;

    private static final float field119 = 0.005F;

    private static final float field120 = 6.0F;

    private static final String TEXT_AIRSTUCK_2 = "AIRSTUCK";

    private static final float field121 = 6.0F;

    private static final float field122 = 6.0F;

    private static final String field123 = "[";

    private static final float field124 = 6.0F;

    private static final float field125 = 6.0F;

    private static final String field126 = "/";

    private static final float field127 = 6.0F;

    private static final float field128 = 6.0F;

    private static final String field129 = "]";

    private static final float field130 = 6.0F;

    private static final float field131 = 8.0F;

    private static final float field132 = 10.0F;

    private static final float field133 = 1.5F;

    private static final float field134 = 10.0F;

    private static final float field135 = 1.5F;

    private static final float field136 = 8.0F;

    private static final float field137 = 10.0F;

    private static final float field138 = 10.0F;

    private static final float field139 = 1.5F;

    private static final float field140 = 10.0F;

    private static final float field141 = 1.5F;

    private static final float field142 = 8.0F;

    private static final float field143 = 10.0F;

    private static final double field144 = 0.25;

    private static final float field145 = 9.0F;

    private static final float field146 = 4.0F;

    private static final float field147 = 2.45F;

    private static final float field148 = 4.0F;

    private static final float field149 = 0.65F;

    private static final float field150 = 1.1F;

    private static final float field151 = 0.004F;

    private static final float field152 = 11.0F;

    private static final float field153 = 12.0F;

    private static final float field154 = 6.0F;

    private static final float field155 = 6.0F;

    private static final float field156 = 4.0F;

    private static final float field157 = 3.65F;

    private static final float field158 = 6.0F;

    private static final float field159 = 3.65F;

    private static final float field160 = 6.0F;

    private static final long field161 = 999L;

    private static final long field162 = 1000L;

    private static final float field163 = 5.0F;

    private static final float field164 = 5.0F;

    private static final float field165 = 5.0F;

    private static final float field166 = 5.0F;

    private static final float field167 = 6.5F;

    private static final String field168 = "minecraft:knockback";

    private static final String field169 = "minecraft:mending";

    private static final String field170 = "minecraft:protection5";

    private static final String field171 = "minecraft:mending1";

    private static final String field172 = "minecraft:mending2";

    private static final String field173 = "minecraft:breach3";

    private static final String field174 = "minecraft:density5";

    private static final String field175 = "minecraft:knockback1";

    private static final String field176 = "minecraft:knockback2";

    private static final String field177 = "minecraft:sharpness8";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final String field178 = "Кр";

    private static final String field179 = "minecraft:knockback";

    private static final String field180 = "От";

    private static final String field181 = "По";

    private static final String field182 = "minecraft:mending";

    private static final float field183 = 4.5F;

    private static final float field184 = 4.0F;

    private static final float field185 = 4.5F;

    private static final float field186 = 5.5F;

    private static final float field187 = 4.5F;

    private static final float field188 = 5.5F;

    private static final float field189 = 4.5F;

    private static final String field190 = "minecraft:knockback";

    private static final String field191 = "minecraft:mending";

    private static final int field192 = 16777215;

    private static final int field193 = 16777215;

    private static final int field194 = 16777215;

    private static final int field195 = 16777215;

    private static final int field196 = 16777215;

    private static final int field197 = 16777215;

    private static final double field198 = -0.0625;

    private static final double field199 = 1.0E-4;

    private boolean operation501(ItemStack itemStack1) {
        return !itemStack1.isOf(Items.MACE) ? false : (this.operation509(itemStack1)[0] & 24) == 24;
    }

    private int operation502(AbstractClientPlayerEntity player1, boolean flag2) {
        return this.operation523(player1) ? field5 : (flag2 ? field3 : RecoveredType323.operation2930(RecoveredType7.field394, 133));
    }

    private int operation504(ItemStack itemStack1_2, String text2) {
        int[] intValue3_7 = this.operation509(itemStack1_2);
        return text2.equals(field190) ? intValue3_7[1] : (text2.equals(field191) ? intValue3_7[2] : 0);
    }

    public boolean operation505() {
        return this.isEnabled() && this.field11.isValueRestored1601();
    }

    private boolean operation506() {
        return this.field10.isValueRestored1601() && RecoveredType19.operation725();
    }

    private boolean operation508(ItemStack itemStack1_3) {
        return !itemStack1_3.isIn(ItemTags.SWORDS) ? false : (this.operation509(itemStack1_3)[0] & 128) != 0;
    }

    private int[] operation509(ItemStack itemStack1_4) {
        ItemEnchantmentsComponent value2 = itemStack1_4.getEnchantments();
        int[] intValue3_8 = this.field31.get(value2);
        if (intValue3_8 != null) {
            return intValue3_8;
        } else {
            if (this.field31.size() > 512) {
                this.field31.clear();
            }
            HashSet set4 = new HashSet();
            int intValue5_2 = 0;
            int intValue6 = 0;
            for (Entry entry8 : itemStack1_4.getEnchantments().getEnchantmentEntries()) {
                String text9 = ((RegistryEntry) entry8.getKey()).getIdAsString();
                set4.add(text9 + entry8.getIntValue());
                if (text9.equals(field168)) {
                    intValue5_2 = entry8.getIntValue();
                } else if (text9.equals(field169)) {
                    intValue6 = entry8.getIntValue();
                }
            }
            short value10 = 0;
            if (set4.contains(field170)) {
                value10 |= 1;
            }
            if (set4.contains(field171)) {
                value10 |= 2;
            }
            if (set4.contains(field172)) {
                value10 |= 4;
            }
            if (set4.contains(field173)) {
                value10 |= 8;
            }
            if (set4.contains(field174)) {
                value10 |= 16;
            }
            if (set4.contains(field175)) {
                value10 |= 32;
            }
            if (set4.contains(field176)) {
                value10 |= 64;
            }
            if (set4.contains(field177)) {
                value10 |= 128;
            }
            int[] intValue11 = new int[] { value10, intValue5_2, intValue6 };
            this.field31.put(value2, intValue11);
            return intValue11;
        }
    }

    public float operation511(float floatValue1) {
        return this.isEnabled() && this.field9.operation3991(1) ? RecoveredType70.operation3209(field152 * this.operation538(floatValue1)) : 0.0F;
    }

    private void operation512(AbstractClientPlayerEntity player1_2, float floatValue2, float floatValue3, float floatValue4) {
        Map map5 = RecoveredType164.operation1903(player1_2);
        if (!map5.isEmpty()) {
            long timestamp6 = System.currentTimeMillis();
            float floatValue8 = floatValue3 + 2.0F;
            RecoveredType44.operation1129(floatValue2, floatValue3, floatValue4);
            for (java.util.Map.Entry map10 : (Iterable<java.util.Map.Entry>) (Iterable<?>) (map5.entrySet())) {
                String text11 = " " + Math.max(1L, ((Long) map10.getValue() - timestamp6 + field161) / field162) + "с";
                float floatValue12 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, ((RecoveredType19) map10.getKey()).getField735(), field163);
                float floatValue13 = floatValue12 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text11, field164);
                RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, ((RecoveredType19) map10.getKey()).getField733(), floatValue2 - floatValue13 / 2.0F, floatValue8, field165, RecoveredType7.field399);
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text11, floatValue2 - floatValue13 / 2.0F + floatValue12, floatValue8, field166, RecoveredType243.operation2429(1.0F));
                floatValue8 += field167;
            }
            RecoveredType44.operation1134();
        }
    }

    private boolean operation514(ItemStack itemStack1_5) {
        return !itemStack1_5.isIn(ItemTags.SWORDS) ? false : (this.operation509(itemStack1_5)[0] & 224) != 0;
    }

    private Tags() {
        this.field8 = this.addSetting(new MultiSelectSetting(field32, field33).operation3987(field34, field35, field36).operation3995(field37, field38, field39));
        this.field9 = this.addSetting(new MultiSelectSetting(field40, field41).operation3987(field42, field43, field44, field45).operation3995(field46, field47, field48));
        this.field10 = this.addSetting(new BooleanSetting(field49, field50, true));
        this.addSetting(new SeparatorSetting(field51));
        this.field11 = this.addSetting(new BooleanSetting(field52, field53, false));
        this.field12 = this.addSetting(new RecoveredType2(field54, field55, field56, 0.0, 1.0, field57));
        this.field13 = this.addSetting(new RecoveredType2(field58, field59, field60, 0.0, field61, field62));
        this.field14 = this.addSetting(new RecoveredType2(field63, field64, 0.0, 0.0, 1.0, field65));
        this.field15 = this.addSetting(new BooleanSetting(field66, field67, false));
        this.field16 = this.addSetting(new ColorSetting(field68, field69));
        this.field12.operation3277(() -> this.field11.isValueRestored1601());
        this.field13.operation3277(() -> this.field11.isValueRestored1601());
        this.field14.operation3277(() -> this.field11.isValueRestored1601());
        this.field15.operation3277(() -> this.field11.isValueRestored1601());
        this.field16.operation3277(() -> this.field11.isValueRestored1601() && this.field15.isValueRestored1601());
        this.addSetting(new SeparatorSetting(field70));
        this.field17 = this.addSetting(new BooleanSetting(field71, field72, false));
        this.field18 = this.addSetting(new BooleanSetting(field73, field74, false));
        this.field19 = this.addSetting(new ColorSetting(field75, field76));
        this.field18.operation3277(() -> this.field17.isValueRestored1601());
        this.field19.operation3277(() -> this.field17.isValueRestored1601() && this.field18.isValueRestored1601());
    }

    private boolean operation515(ItemStack itemStack1_6) {
        int intValue2_2 = this.operation509(itemStack1_6)[0];
        return (intValue2_2 & 1) != 0 && (intValue2_2 & 6) != 0;
    }

    private void operation516(AbstractClientPlayerEntity player1_3, boolean flag2_2, float floatValue3_2, float floatValue4_2, float floatValue5, float floatValue6) {
        String text7 = player1_3.getGameProfile().name();
        String text8 = RecoveredType12.operation672(player1_3);
        Team value9 = DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(player1_3.getNameForScoreboard());
        Text value10_2 = value9 == null ? null : value9.getPrefix();
        String text11_2 = value10_2 == null ? "" : value10_2.getString().trim();
        String text12 = String.valueOf(Math.round(floatValue5));
        float floatValue13_2 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text7, field100);
        float floatValue14 = field101;
        float floatValue15 = text11_2.isEmpty() ? 0.0F : RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text11_2, field102);
        float floatValue16 = text11_2.isEmpty() ? 0.0F : floatValue15 + floatValue14;
        boolean flag17 = this.operation523(player1_3);
        float floatValue18 = flag17 ? RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, TEXT_AIRSTUCK, field103) : 0.0F;
        float floatValue19 = flag17 ? floatValue18 + floatValue14 : 0.0F;
        float floatValue20 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field104, field105);
        float floatValue21 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text8, field106);
        float floatValue22 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field107, field108);
        float floatValue23 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text12, field109);
        float floatValue24 = 2.0F + floatValue16 + floatValue19 + floatValue13_2 + floatValue14 + floatValue20 + floatValue21 + floatValue22 + floatValue23 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field110, field111) + 2.0F;
        float floatValue25 = field112;
        float floatValue26 = floatValue3_2 - floatValue24 / 2.0F;
        float floatValue27 = floatValue4_2 - floatValue25 - field113 + field114 - Math.min(field115, floatValue5 * field116);
        float floatValue28 = floatValue27 + floatValue25 / 2.0F - field117;
        RecoveredType44.operation1129(floatValue3_2, floatValue4_2, floatValue6 * Math.max(field118, 1.0F - floatValue5 * field119));
        RecoveredType94.operation3371(floatValue26, floatValue27, floatValue24, floatValue25, 0.0F, flag17 ? field5 : (flag2_2 ? field3 : RecoveredType323.operation2930(RecoveredType7.field394, 133)));
        float floatValue29 = floatValue26 + 2.0F;
        if (!text11_2.isEmpty()) {
            RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value10_2, floatValue29, floatValue28, field120, RecoveredType7.field399);
            floatValue29 += floatValue15 + floatValue14;
        }
        if (flag17) {
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, TEXT_AIRSTUCK_2, floatValue29, floatValue28, field121, field4);
            floatValue29 += floatValue18 + floatValue14;
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text7, floatValue29, floatValue28, field122, RecoveredType7.field399);
        floatValue29 += floatValue13_2 + floatValue14;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field123, floatValue29, floatValue28, field124, field6);
        floatValue29 += floatValue20;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text8, floatValue29, floatValue28, field125, field4);
        floatValue29 += floatValue21;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field126, floatValue29, floatValue28, field127, field6);
        floatValue29 += floatValue22;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text12, floatValue29, floatValue28, field128, field7);
        floatValue29 += floatValue23;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field129, floatValue29, floatValue28, field130, field6);
        if (!this.operation532()) {
            ArrayList list30 = new ArrayList();
            if (this.operation514(player1_3.getMainHandStack()) || this.operation501(player1_3.getMainHandStack())) {
                list30.add(player1_3.getMainHandStack());
            }
            for (ItemStack itemStack34 : new ItemStack[] { player1_3.getEquippedStack(EquipmentSlot.HEAD), player1_3.getEquippedStack(EquipmentSlot.CHEST), player1_3.getEquippedStack(EquipmentSlot.LEGS), player1_3.getEquippedStack(EquipmentSlot.FEET) }) {
                if (this.operation515(itemStack34)) {
                    list30.add(itemStack34);
                }
            }
            floatValue29 = floatValue3_2 - (list30.size() * field131 + (list30.size() - 1) * 2.0F) / 2.0F;
            for (ItemStack itemStack46 : (Iterable<ItemStack>) (Iterable<?>) (list30)) {
                this.operation524(itemStack46, floatValue29, floatValue27 - field132 - field133 + 1.0F);
                RecoveredType86.operation1554(itemStack46, floatValue29, floatValue27 - field134 - field135 + 1.0F, field136, RecoveredType63.noDecorations(1.0F).glint(RecoveredType72.OFF));
                floatValue29 += field137;
            }
        }
        if (this.operation532()) {
            ArrayList list42 = new ArrayList();
            for (ItemStack itemStack50 : new ItemStack[] { player1_3.getMainHandStack(), player1_3.getEquippedStack(EquipmentSlot.HEAD), player1_3.getEquippedStack(EquipmentSlot.CHEST), player1_3.getEquippedStack(EquipmentSlot.LEGS), player1_3.getEquippedStack(EquipmentSlot.FEET), player1_3.getOffHandStack() }) {
                if (!itemStack50.isEmpty()) {
                    list42.add(itemStack50);
                }
            }
            if (!list42.isEmpty()) {
                floatValue29 = floatValue26 + 2.0F;
                for (ItemStack itemStack48 : (Iterable<ItemStack>) (Iterable<?>) (list42)) {
                    this.operation524(itemStack48, floatValue29, floatValue27 - field138 - field139 + 1.0F);
                    RecoveredType86.operation1554(itemStack48, floatValue29, floatValue27 - field140 - field141 + 1.0F, field142, RecoveredType63.decorated(1.0F).glint(RecoveredType72.OFF));
                    floatValue29 += field143;
                }
            }
        }
        RecoveredType44.operation1134();
    }

    public int operation517() {
        return this.field15.isValueRestored1601() ? this.field16.getArgbRestored5027() : RecoveredType293.field16524;
    }

    private boolean operation518(AbstractClientPlayerEntity player1_4, float floatValue2_2, int intValue3, int intValue4, float floatValue5_2) {
        if (player1_4 == DELUXE_CLIENT.player && DELUXE_CLIENT.options.getPerspective().isFirstPerson()) {
            return false;
        } else if (!this.operation520(player1_4)) {
            return false;
        } else {
            boolean flag6_2 = RecoveredType191.operation2041(player1_4.getGameProfile().name());
            float floatValue7 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(player1_4.getLerpedPos(floatValue2_2));
            float floatValue8_2 = Math.max(field93, 1.0F - floatValue7 * field94);
            Vec3d position9 = RecoveredType305.operation2806(player1_4.getLerpedPos(floatValue2_2), intValue3, intValue4);
            if (position9 != null) {
                float floatValue10 = (float) position9.y * floatValue5_2 + 2.0F;
                if (this.field9.operation3991(3)) {
                    floatValue10 = this.operation540(player1_4, flag6_2, (float) position9.x * floatValue5_2, floatValue10, floatValue8_2 * Math.max(field95, 1.0F - floatValue7 * field96));
                }
                if (this.operation506()) {
                    this.operation512(player1_4, (float) position9.x * floatValue5_2, floatValue10, floatValue8_2 * Math.max(field97, 1.0F - floatValue7 * field98));
                }
            }
            if (this.field9.operation3991(0)) {
                Vec3d position11 = RecoveredType305.operation2806(player1_4.getLerpedPos(floatValue2_2).add(0.0, player1_4.getBoundingBox().maxY - player1_4.getBoundingBox().minY + field99, 0.0), intValue3, intValue4);
                if (position11 != null) {
                    this.operation516(player1_4, flag6_2, (float) position11.x * floatValue5_2, (float) position11.y * floatValue5_2, floatValue7, floatValue8_2);
                }
            }
            return true;
        }
    }

    public boolean operation520(AbstractClientPlayerEntity player1_5) {
        if (player1_5 == DELUXE_CLIENT.player) {
            return this.field8.operation3993(field77);
        } else {
            return RecoveredType191.operation2041(player1_5.getGameProfile().name()) ? this.field8.operation3993(field78) : this.field8.operation3993(field79);
        }
    }

    public boolean operation523(AbstractClientPlayerEntity player1_6) {
        if (player1_6 == DELUXE_CLIENT.player) {
            return AirStuck.getInstance().operation4847();
        } else {
            return player1_6.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA) ? false : this.field21.getOrDefault(player1_6.getId(), 0) >= 20;
        }
    }

    private void operation524(ItemStack itemStack1_7, float floatValue2_3, float floatValue3_3) {
        int intValue5_3 = 0;
        String text4;
        if (!this.operation501(itemStack1_7) && !this.operation508(itemStack1_7)) {
            if (itemStack1_7.isIn(ItemTags.SWORDS) && (intValue5_3 = this.operation504(itemStack1_7, field179)) > 0) {
                text4 = field180;
            } else {
                if (!this.operation515(itemStack1_7)) {
                    return;
                }
                text4 = field181;
                intValue5_3 = this.operation504(itemStack1_7, field182);
            }
        } else {
            text4 = field178;
        }
        String text6 = intValue5_3 > 0 ? String.valueOf(intValue5_3) : "";
        float floatValue7_2 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text4, field183);
        float floatValue8_3 = floatValue2_3 + field184 - (floatValue7_2 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text6, field185)) / 2.0F;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text4, floatValue8_3, floatValue3_3 - field186, field187, RecoveredType7.field399);
        if (!text6.isEmpty()) {
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text6, floatValue8_3 + floatValue7_2, floatValue3_3 - field188, field189, field4);
        }
    }

    public int operation525() {
        return this.field18.isValueRestored1601() ? this.field19.getArgbRestored5027() : RecoveredType293.field16524;
    }

    private void operation526(float floatValue1_2, float floatValue2_4, float floatValue3_4, float floatValue4_3) {
        RecoveredType94.operation3371(Math.min(floatValue1_2, floatValue1_2 + floatValue3_4) - (floatValue3_4 == 0.0F ? field80 : field81), Math.min(floatValue2_4, floatValue2_4 + floatValue4_3) - (floatValue4_3 == 0.0F ? field82 : field83), (floatValue3_4 == 0.0F ? field84 : Math.abs(floatValue3_4)) + 1.0F, (floatValue4_3 == 0.0F ? field85 : Math.abs(floatValue4_3)) + 1.0F, 0.0F, field86);
        RecoveredType94.operation3371(Math.min(floatValue1_2, floatValue1_2 + floatValue3_4) - (floatValue3_4 == 0.0F ? field87 : 0.0F), Math.min(floatValue2_4, floatValue2_4 + floatValue4_3) - (floatValue4_3 == 0.0F ? field88 : 0.0F), floatValue3_4 == 0.0F ? field89 : Math.abs(floatValue3_4), floatValue4_3 == 0.0F ? field90 : Math.abs(floatValue4_3), 0.0F, field91 | this.operation525() & field92);
    }

    private boolean operation527(ProjectileEntity entity1, float floatValue2_5, int intValue3_2, int intValue4_2, float floatValue5_3) {
        return this.operation535(this.operation536(entity1), entity1.getLerpedPos(floatValue2_5), entity1.getId(), intValue3_2, intValue4_2, floatValue5_3);
    }

    public static Tags getInstance() {
        if (field1 == null) {
            field1 = new Tags();
        }
        return field1;
    }

    private boolean operation532() {
        return this.field9.operation3991(2) || ServerHelper.getInstance().isEnabled() && ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME);
    }

    private boolean operation534(ItemEntity entity1_2, float floatValue2_6, int intValue3_3, int intValue4_3, float floatValue5_4) {
        return this.operation535(entity1_2.getStack(), entity1_2.getLerpedPos(floatValue2_6), entity1_2.getId(), intValue3_3, intValue4_3, floatValue5_4);
    }

    private boolean operation535(ItemStack itemStack1_8, Vec3d position2, int intValue3_4, int intValue4_4, int intValue5, float floatValue6_2) {
        if (itemStack1_8.isEmpty()) {
            return false;
        } else {
            Vec3d position7 = RecoveredType305.operation2806(position2.add(0.0, field144, 0.0), intValue4_4, intValue5);
            if (position7 == null) {
                return false;
            } else {
                Tags.NestedType444 value8 = this.field26.get(intValue3_4);
                if (value8 == null || value8.stack() != itemStack1_8 && !ItemStack.areItemsAndComponentsEqual(value8.stack(), itemStack1_8)) {
                    value8 = new Tags.NestedType444(itemStack1_8, itemStack1_8.getName().getString(), itemStack1_8.getName().copy().styled(value0 -> value0.getColor() != null && (value0.getColor().getRgb() & field195) != field196 ? value0 : value0.withColor(TextColor.fromRgb(RecoveredType7.field399 & field197))));
                    this.field26.put(intValue3_4, value8);
                }
                String text9_2 = value8.label();
                float floatValue10_2 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(position2);
                float floatValue11 = this.operation538(floatValue10_2);
                float floatValue12_2 = field145;
                float floatValue13_3 = 2.0F + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text9_2, field146) + 2.0F;
                float floatValue14_2 = (float) position7.x * floatValue6_2;
                float floatValue15_2 = (float) position7.y * floatValue6_2 - floatValue12_2 - 2.0F;
                float floatValue16_2 = floatValue14_2 - floatValue13_3 / 2.0F;
                float floatValue17 = floatValue15_2 + floatValue12_2 / 2.0F;
                RecoveredType44.operation1129(floatValue14_2, (float) position7.y * floatValue6_2, floatValue11);
                RecoveredType94.operation3371(floatValue16_2, floatValue15_2, floatValue13_3, floatValue12_2, 0.0F, RecoveredType323.operation2930(RecoveredType7.field394, 133));
                RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value8.styledName(), floatValue16_2 + 2.0F, floatValue15_2 + floatValue12_2 / 2.0F - field147, field148, RecoveredType7.field399);
                RecoveredType44.operation1134();
                return true;
            }
        }
    }

    private ItemStack operation536(ProjectileEntity entity1_3) {
        ItemStack itemStack2 = entity1_3 instanceof PersistentProjectileEntity entity4 ? entity4.getItemStack() : (entity1_3 instanceof FlyingItemEntity entity3 ? entity3.getStack() : ItemStack.EMPTY);
        return itemStack2.isEmpty() && entity1_3 instanceof AbstractWindChargeEntity ? Items.WIND_CHARGE.getDefaultStack() : itemStack2;
    }

    private void operation537(AbstractClientPlayerEntity player1_7, float floatValue2_7, int intValue3_5, int intValue4_5, float floatValue5_5) {
        if ((player1_7 != DELUXE_CLIENT.player || !DELUXE_CLIENT.options.getPerspective().isFirstPerson()) && this.operation520(player1_7)) {
            Vector4f value6 = RecoveredType305.operation2805(player1_7.getBoundingBox().offset(player1_7.getLerpedPos(floatValue2_7).subtract(player1_7.getEntityPos())), intValue3_5, intValue4_5);
            if (value6 != null && !(value6.z <= 0.0F) && !(value6.w <= 0.0F)) {
                this.operation526(value6.x * floatValue5_5, value6.y * floatValue5_5, value6.z * floatValue5_5, 0.0F);
                this.operation526(value6.x * floatValue5_5, (value6.y + value6.w) * floatValue5_5, value6.z * floatValue5_5, 0.0F);
                this.operation526(value6.x * floatValue5_5, value6.y * floatValue5_5, 0.0F, value6.w * floatValue5_5);
                this.operation526((value6.x + value6.z) * floatValue5_5, value6.y * floatValue5_5, 0.0F, value6.w * floatValue5_5);
            }
        }
    }

    public float operation538(float floatValue1_3) {
        return Math.max(field149, field150 - floatValue1_3 * field151);
    }

    @Override
    protected void onDisable() {
        RecoveredType308.getInstance().operation4967();
        this.field20.clear();
        this.field21.clear();
        this.field22.clear();
        this.field23.clear();
        this.field26.clear();
        this.field27.clear();
        this.field31.clear();
        this.field28 = null;
    }

    private float operation540(AbstractClientPlayerEntity player1_8, boolean flag2_3, float floatValue3_5, float floatValue4_4, float floatValue5_6) {
        ItemStack itemStack6 = player1_8.getMainHandStack();
        ItemStack itemStack7 = player1_8.getOffHandStack();
        if (itemStack6.isEmpty() && itemStack7.isEmpty()) {
            return floatValue4_4;
        } else {
            float floatValue8_4 = field153;
            RecoveredType44.operation1129(floatValue3_5, floatValue4_4, floatValue5_6);
            float floatValue9 = floatValue4_4 + 1.0F;
            int intValue10 = player1_8.getId() * 2;
            if (this.field27.size() > 512) {
                this.field27.clear();
            }
            for (ItemStack itemStack14 : new ItemStack[] { itemStack6, itemStack7 }) {
                intValue10++;
                if (!itemStack14.isEmpty()) {
                    String text15 = itemStack14.getCount() > 1 ? " " + itemStack14.getCount() + "x" : "";
                    Tags.NestedType444 value16 = this.field27.get(intValue10);
                    if (value16 == null || !ItemStack.areItemsAndComponentsEqual(value16.stack(), itemStack14)) {
                        value16 = new Tags.NestedType444(itemStack14.copy(), itemStack14.getName().getString(), itemStack14.getName().copy().styled(value0_2 -> value0_2.getColor() != null && (value0_2.getColor().getRgb() & field192) != field193 ? value0_2 : value0_2.withColor(TextColor.fromRgb(RecoveredType7.field399 & field194))));
                        this.field27.put(intValue10, value16);
                    }
                    float floatValue17_2 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value16.label(), field154);
                    float floatValue18_2 = floatValue17_2 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text15, field155);
                    RecoveredType94.operation3371(floatValue3_5 - floatValue18_2 / 2.0F - 2.0F, floatValue9, floatValue18_2 + field156, floatValue8_4, 0.0F, this.operation502(player1_8, flag2_3));
                    RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value16.styledName(), floatValue3_5 - floatValue18_2 / 2.0F, floatValue9 + floatValue8_4 / 2.0F - field157, field158, RecoveredType7.field399);
                    if (!text15.isEmpty()) {
                        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text15, floatValue3_5 - floatValue18_2 / 2.0F + floatValue17_2, floatValue9 + floatValue8_4 / 2.0F - field159, field160, RecoveredType7.field399);
                    }
                    floatValue9 += floatValue8_4 + 1.0F;
                }
            }
            RecoveredType44.operation1134();
            return floatValue4_4 + (floatValue9 - floatValue4_4) * floatValue5_6;
        }
    }

    private record NestedType444(ItemStack stack, String label, Text styledName) {
    }
}
