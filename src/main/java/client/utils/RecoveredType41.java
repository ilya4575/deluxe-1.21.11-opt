package client.utils;

import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.registry.entry.RegistryEntry;

public record RecoveredType41(RegistryEntry<EntityAttribute> attribute, Operation operation, double amount) {

    public static RecoveredType41 operation1042(RegistryEntry<EntityAttribute> entry0, double doubleValue1, Operation value3) {
        return new RecoveredType41(entry0, value3, doubleValue1);
    }
}
