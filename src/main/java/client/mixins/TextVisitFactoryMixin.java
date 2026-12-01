package client.mixins;

import client.modules.misc.NameProtect;
import net.minecraft.text.CharacterVisitor;
import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(TextVisitFactory.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class TextVisitFactoryMixin {

    @ModifyArgs(method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z"))
    private static void maskLocalNickname(Args value0) {
        if (NameProtect.getInstance().isEnabled()) {
            value0.set(0, NameProtect.getInstance().operation4582((String) value0.get(0)));
            value0.set(4, NameProtect.getInstance().operation4579((String) value0.get(0), (CharacterVisitor) value0.get(4)));
        }
    }
}
