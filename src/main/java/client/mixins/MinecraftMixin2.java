package client.mixins;

import client.modules.render.CustomWorld;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/client/world/ClientWorld$Properties")
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class MinecraftMixin2 {

    private static final long field17827 = 24000L;

    @ModifyReturnValue(method = "getTimeOfDay()J", at = @At("RETURN"))
    private long forceWorldTime(long longValue1) {
        CustomWorld value3 = CustomWorld.getInstance();
        return value3.isEnabled() && value3.field8104.isValueRestored1601() ? longValue1 - longValue1 % field17827 + (long) value3.field8105.getValueRestored2128() : longValue1;
    }
}
