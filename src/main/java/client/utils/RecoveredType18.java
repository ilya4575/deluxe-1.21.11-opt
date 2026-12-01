package client.utils;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public record RecoveredType18(RegistryEntry<StatusEffect> effect, int durationTicks, int amplifier) {

    public static RecoveredType18 operation712(RegistryEntry<StatusEffect> entry0, int intValue1, int intValue2) {
        return new RecoveredType18(entry0, intValue1 * 20, intValue2);
    }

    public static RecoveredType18 instant(RegistryEntry<StatusEffect> entry0_2, int intValue1_2) {
        return new RecoveredType18(entry0_2, 1, intValue1_2);
    }

    public StatusEffectInstance effectInstance() {
        return new StatusEffectInstance(this.effect, this.durationTicks, this.amplifier);
    }
}
