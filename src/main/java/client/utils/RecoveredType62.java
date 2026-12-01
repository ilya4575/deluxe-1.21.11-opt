package client.utils;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.RegistryKey;

public record RecoveredType62(RegistryKey<Enchantment> enchantment, int level) {

    public static RecoveredType62 operation1312(RegistryKey<Enchantment> value0, int intValue1) {
        return new RecoveredType62(value0, intValue1);
    }
}
