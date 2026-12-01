package client.utils;

import client.modules.player.ServerHelper;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public enum RecoveredType19 {

    CRACKER("${rgba(255,20,147,0)}[${rgba(231,41,152,0)}★${rgba(208,62,157,0)}]${rgba(185,84,162,0)} ${rgba(162,105,167,0)}Х${rgba(139,126,172,0)}л${rgba(115,148,178,0)}о${rgba(92,169,183,0)}п${rgba(69,190,188,0)}у${rgba(46,212,193,0)}ш${rgba(23,233,198,0)}к${rgba(0,255,204,0)}а", 16738740, new RecoveredType19.NestedType454(StatusEffects.SLOWNESS, 200, 9), new RecoveredType19.NestedType454(StatusEffects.BLINDNESS, 100, 9)),
    RADIATION("${rgba(255,247,58,0)}[${rgba(248,247,58,0)}★${rgba(242,247,58,0)}]${rgba(235,248,58,0)} ${rgba(229,248,58,0)}З${rgba(223,249,59,0)}е${rgba(216,249,59,0)}л${rgba(210,250,59,0)}ь${rgba(204,250,59,0)}е${rgba(197,251,60,0)} ${rgba(191,251,60,0)}Р${rgba(185,252,60,0)}а${rgba(178,252,60,0)}д${rgba(172,253,61,0)}и${rgba(166,253,61,0)}а${rgba(159,254,61,0)}ц${rgba(153,254,61,0)}и${rgba(147,255,62,0)}и", 3329330, new RecoveredType19.NestedType454(StatusEffects.POISON, 1200, 1), new RecoveredType19.NestedType454(StatusEffects.WITHER, 1200, 1), new RecoveredType19.NestedType454(StatusEffects.SLOWNESS, 1800, 2)),
    SLEEPING("${rgba(63,13,154,0)}[${rgba(66,23,160,0)}★${rgba(69,33,166,0)}]${rgba(72,43,172,0)} ${rgba(75,53,178,0)}С${rgba(79,64,184,0)}н${rgba(82,74,190,0)}о${rgba(85,84,196,0)}т${rgba(88,94,202,0)}в${rgba(92,105,208,0)}о${rgba(95,115,214,0)}р${rgba(98,125,220,0)}н${rgba(101,135,226,0)}о${rgba(105,146,233,0)}е", 254, new RecoveredType19.NestedType454(StatusEffects.WEAKNESS, 1800, 1), new RecoveredType19.NestedType454(StatusEffects.MINING_FATIGUE, 200, 1), new RecoveredType19.NestedType454(StatusEffects.WITHER, 1800, 2), new RecoveredType19.NestedType454(StatusEffects.BLINDNESS, 200, 0)),
    WRATH("${rgba(139,0,0,0)}[${rgba(147,10,0,0)}★${rgba(155,20,0,0)}]${rgba(163,30,0,0)} ${rgba(172,40,0,0)}З${rgba(180,50,0,0)}е${rgba(188,60,0,0)}л${rgba(197,70,0,0)}ь${rgba(205,80,0,0)}е${rgba(213,89,0,0)} ${rgba(221,100,0,0)}Г${rgba(230,109,0,0)}н${rgba(238,120,0,0)}е${rgba(246,129,0,0)}в${rgba(255,140,0,0)}а", 10040115, new RecoveredType19.NestedType454(StatusEffects.STRENGTH, 600, 4), new RecoveredType19.NestedType454(StatusEffects.SLOWNESS, 600, 3)),
    ASSASSIN("${rgba(65,67,69,0)}[${rgba(68,63,64,0)}★${rgba(72,59,60,0)}]${rgba(76,55,56,0)} ${rgba(79,51,52,0)}З${rgba(83,47,48,0)}е${rgba(87,43,44,0)}л${rgba(90,39,40,0)}ь${rgba(94,35,36,0)}е${rgba(98,31,32,0)} ${rgba(102,27,28,0)}А${rgba(105,23,24,0)}с${rgba(109,19,20,0)}с${rgba(113,15,16,0)}а${rgba(116,11,12,0)}с${rgba(120,7,8,0)}и${rgba(124,3,4,0)}н${rgba(128,0,0,0)}а", 3355443, new RecoveredType19.NestedType454(StatusEffects.STRENGTH, 1200, 3)),
    PALADIN("${rgba(209,255,91,0)}[${rgba(209,255,91,0)}★${rgba(209,255,91,0)}]${rgba(209,255,91,0)} ${rgba(209,255,91,0)}З${rgba(209,255,91,0)}е${rgba(209,255,91,0)}л${rgba(209,255,91,0)}ь${rgba(209,255,91,0)}е${rgba(209,255,91,0)} ${rgba(209,255,91,0)}П${rgba(209,255,91,0)}а${rgba(209,255,91,0)}л${rgba(209,255,91,0)}л${rgba(209,255,91,0)}а${rgba(209,255,91,0)}д${rgba(209,255,91,0)}и${rgba(209,255,91,0)}н${rgba(209,255,91,0)}а", 65535, new RecoveredType19.NestedType454(StatusEffects.HEALTH_BOOST, 1200, 2)),
    HOLY_WATER("${rgba(255,255,203,0)}[${rgba(255,254,192,0)}★${rgba(255,254,181,0)}]${rgba(255,254,170,0)} ${rgba(255,254,159,0)}С${rgba(255,254,148,0)}в${rgba(255,254,137,0)}я${rgba(255,254,126,0)}т${rgba(255,254,115,0)}а${rgba(255,254,104,0)}я${rgba(255,254,93,0)} ${rgba(255,254,82,0)}в${rgba(255,254,71,0)}о${rgba(255,254,60,0)}д${rgba(255,254,50,0)}а", 16777215, new RecoveredType19.NestedType454(StatusEffects.REGENERATION, 900, 1));

    private final int field731;

    private final List<RecoveredType19.NestedType454> field732;

    private final Text field733;

    private final Text field734;

    private final String field735;

    private RecoveredType19(String text3, int intValue4, RecoveredType19.NestedType454... value5) {
        this.field731 = intValue4;
        this.field732 = List.of(value5);
        this.field733 = operation726(text3, 0);
        this.field734 = operation726(text3, 4);
        this.field735 = this.field733.getString();
    }

    public int getField731() {
        return this.field731;
    }

    public Text getField734() {
        return this.field734;
    }

    public static RecoveredType19 operation715(String text0) {
        for (RecoveredType19 value4 : values()) {
            if (value4.field734.getString().equalsIgnoreCase(text0.trim())) {
                return value4;
            }
        }
        return null;
    }

    public List<RecoveredType19.NestedType454> getField732() {
        return this.field732;
    }

    public Text getField733() {
        return this.field733;
    }

    public String getField735() {
        return this.field735;
    }

    public int operation719(double doubleValue1) {
        if (doubleValue1 <= 0.0) {
            return 0;
        } else {
            int intValue3 = 0;
            for (RecoveredType19.NestedType454 value5_2 : this.field732) {
                int index6 = MathHelper.floor(value5_2.ticks() * doubleValue1 + 0.5);
                if (index6 > 20) {
                    intValue3 = Math.max(intValue3, index6);
                }
            }
            return intValue3;
        }
    }

    private static RecoveredType19 operation720(int intValue0) {
        int intValue1_3 = intValue0 & 16777215;
        for (RecoveredType19 value5_3 : values()) {
            if (value5_3.field731 == intValue1_3) {
                return value5_3;
            }
        }
        int intValue6 = intValue1_3 >> 16 & 0xFF;
        int intValue7 = intValue1_3 >> 8 & 0xFF;
        int intValue8 = intValue1_3 & 0xFF;
        boolean flag9 = Math.abs(intValue6 - intValue7) <= 10 && Math.abs(intValue7 - intValue8) <= 10 && Math.abs(intValue6 - intValue8) <= 10 && intValue6 >= 14 && intValue6 <= 88;
        return flag9 ? ASSASSIN : null;
    }

    public static RecoveredType19 operation721(BlockPos value0, int intValue1) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        if (client2.world == null) {
            return null;
        } else {
            List list3 = client2.world.getNonSpectatingEntities(PotionEntity.class, new Box(value0).expand(3.0));
            for (PotionEntity entity5 : (Iterable<PotionEntity>) (Iterable<?>) (list3)) {
                String text6 = Formatting.strip(entity5.getStack().getName().getString()).toLowerCase();
                for (RecoveredType19 value10 : values()) {
                    if (text6.contains(value10.field734.getString().toLowerCase())) {
                        return value10;
                    }
                }
            }
            RecoveredType19 value11 = operation720(intValue1);
            if (value11 != null) {
                for (PotionEntity entity13 : (Iterable<PotionEntity>) (Iterable<?>) (list3)) {
                    if (!value11.operation723(entity13.getStack())) {
                        return null;
                    }
                }
            }
            return value11;
        }
    }

    public StatusEffectInstance operation722(LivingEntity entity1) {
        StatusEffectInstance value2 = null;
        for (RecoveredType19.NestedType454 value4_2 : this.field732) {
            StatusEffectInstance value5_4 = entity1.getStatusEffect(value4_2.effect());
            if (value5_4 == null || value5_4.isInfinite() || Math.abs(value5_4.getAmplifier() - value4_2.amplifier()) > 1 || value5_4.getDuration() > value4_2.ticks() + 40) {
                return null;
            }
            if (value2 == null || value5_4.getDuration() > value2.getDuration()) {
                value2 = value5_4;
            }
        }
        return value2;
    }

    private boolean operation723(ItemStack itemStack1) {
        PotionContentsComponent value2_2 = (PotionContentsComponent) itemStack1.get(DataComponentTypes.POTION_CONTENTS);
        if (value2_2 != null && value2_2.hasEffects()) {
            for (StatusEffectInstance value4_3 : value2_2.getEffects()) {
                for (RecoveredType19.NestedType454 value6 : this.field732) {
                    if (value4_3.getEffectType().equals(value6.effect())) {
                        return true;
                    }
                }
            }
            return false;
        } else {
            return true;
        }
    }

    public static double operation724(Box value0_2, Vec3d position1) {
        return 1.0 - Math.sqrt(value0_2.squaredMagnitude(position1)) / 4.0;
    }

    public static boolean operation725() {
        ServerHelper value0_3 = ServerHelper.getInstance();
        return value0_3.isEnabled() && (value0_3.field12049.operation5067("FunTime") || value0_3.field12049.operation5067("SpookyTime"));
    }

    private static MutableText operation726(String text0_2, int intValue1_2) {
        MutableText value2_3 = Text.empty();
        Matcher value3 = Pattern.compile("\\$\\{rgba\\((\\d+),(\\d+),(\\d+),(\\d+)\\)\\}([^$]*)").matcher(text0_2);
        int intValue4_2 = 0;
        while (value3.find()) {
            if (intValue4_2++ >= intValue1_2) {
                value2_3.append(Text.literal(value3.group(5)).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(Integer.parseInt(value3.group(1)) << 16 | Integer.parseInt(value3.group(2)) << 8 | Integer.parseInt(value3.group(3))))));
            }
        }
        return value2_3;
    }

    public record NestedType454(RegistryEntry<StatusEffect> effect, int ticks, int amplifier) {
    }
}
