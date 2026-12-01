package client.mixins;

import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WorldRenderer.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface WorldRendererAccessor {

    @Accessor("world")
    ClientWorld renderedLevel();
}
