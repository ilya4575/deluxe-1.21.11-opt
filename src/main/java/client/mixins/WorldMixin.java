package client.mixins;

import client.modules.render.CustomWorld;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(World.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class WorldMixin {

    private static final String field17820 = "Выкл";

    private static final String field17821 = "Ясно";

    private static final String field17822 = "Выкл";

    private static final String field17823 = "Гроза";

    @ModifyReturnValue(method = "getRainGradient(F)F", at = @At("RETURN"))
    private float forceRainLevel(float floatValue1) {
        if (!((Object) (Object) this instanceof ClientWorld)) {
            return floatValue1;
        } else {
            CustomWorld value2 = CustomWorld.getInstance();
            if (!value2.isEnabled() || value2.field8106.operation5067(field17820)) {
                return floatValue1;
            } else {
                return value2.field8106.operation5067(field17821) ? 0.0F : 1.0F;
            }
        }
    }

    @ModifyReturnValue(method = "getThunderGradient(F)F", at = @At("RETURN"))
    private float forceThunderLevel(float floatValue1_2) {
        if (!((Object) (Object) this instanceof ClientWorld)) {
            return floatValue1_2;
        } else {
            CustomWorld value2_2 = CustomWorld.getInstance();
            if (!value2_2.isEnabled() || value2_2.field8106.operation5067(field17822)) {
                return floatValue1_2;
            } else {
                return value2_2.field8106.operation5067(field17823) ? 1.0F : 0.0F;
            }
        }
    }
}
