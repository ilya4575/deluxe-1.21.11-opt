package client.utils;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public record RecoveredType1(RegistryEntry<StatusEffect> effect, float x, float y, float size, int color) {

    public static final int DEFAULT_COLOR = -1;

    public RecoveredType1(StatusEffectInstance value1, float floatValue2, float floatValue3, float floatValue4) {
        this(value1 == null ? null : value1.getEffectType(), floatValue2, floatValue3, floatValue4, -1);
    }

    public RecoveredType1(RegistryEntry<StatusEffect> entry1, float floatValue2_2, float floatValue3_2, float floatValue4_2) {
        this(entry1, floatValue2_2, floatValue3_2, floatValue4_2, -1);
    }

    public float field280() {
        return this.x;
    }

    public boolean visible() {
        return this.effect != null && this.effect.hasKeyAndValue() && this.size > 0.0F && (this.color >>> 24 & 0xFF) > 0;
    }

    public RecoveredType1(StatusEffectInstance value1_2, float floatValue2_3, float floatValue3_3, float floatValue4_3, int intValue5) {
        this(value1_2 == null ? null : value1_2.getEffectType(), floatValue2_3, floatValue3_3, floatValue4_3, intValue5);
    }

    public float field281() {
        return this.y;
    }
}
