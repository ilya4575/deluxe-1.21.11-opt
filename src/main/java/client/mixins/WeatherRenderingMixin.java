package client.mixins;

import client.modules.render.CustomWorld;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(WeatherRendering.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class WeatherRenderingMixin {

    private static final float field17809 = 0.002F;

    private static final int field17810 = 16777215;

    @WrapOperation(method = "renderPrecipitation(Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/render/state/WeatherRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WeatherRendering;renderPieces(Lnet/minecraft/client/render/VertexConsumer;Ljava/util/List;Lnet/minecraft/util/math/Vec3d;FIF)V", ordinal = 0))
    private void skipVanillaRain(WeatherRendering value1, VertexConsumer value2, List<?> list3, Vec3d position4, float floatValue5, int intValue6, float floatValue7, Operation<Void> value8) {
        if (!CustomWorld.getInstance().isEnabled() || !CustomWorld.getInstance().field8110.isValueRestored1601() && (!CustomWorld.getInstance().field8123.isValueRestored1601() || !CustomWorld.getInstance().field8129.isValueRestored1601() || !(CustomWorld.getInstance().field8125.getValueRestored2128() > field17809))) {
            value8.call(new Object[] { value1, value2, list3, position4, floatValue5, intValue6, floatValue7 });
        }
    }

    @ModifyArg(method = "renderPieces(Lnet/minecraft/client/render/VertexConsumer;Ljava/util/List;Lnet/minecraft/util/math/Vec3d;FIF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(I)Lnet/minecraft/client/render/VertexConsumer;"))
    private int tintPrecipitationColor(int intValue1) {
        CustomWorld value2_2 = CustomWorld.getInstance();
        if (value2_2.isEnabled() && value2_2.field8107.isValueRestored1601()) {
            int intValue3 = value2_2.field8108.getArgbRestored5027();
            int intValue4 = intValue1 >>> 24;
            return intValue4 << 24 | intValue3 & field17810;
        } else {
            return intValue1;
        }
    }
}
