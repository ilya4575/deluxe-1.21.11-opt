package client.mixins;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DrawContext.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface DrawContextAccessor {

    @Accessor("state")
    GuiRenderState getGuiRenderState();
}
