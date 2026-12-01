package client.mixins;

import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.tag.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Entity.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface EntityAccessor {

    @Accessor("fluidHeight")
    Object2DoubleMap<TagKey<Fluid>> getFluidHeight();

    @Accessor("submergedFluidTag")
    Set<TagKey<Fluid>> getFluidOnEyes();

    @Invoker("unsetRemoved")
    void invokeUnsetRemoved();
}
