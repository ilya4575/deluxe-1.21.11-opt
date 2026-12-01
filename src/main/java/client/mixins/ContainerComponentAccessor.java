package client.mixins;

import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ContainerComponent.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ContainerComponentAccessor {

    @Accessor("stacks")
    DefaultedList<ItemStack> getItems();
}
