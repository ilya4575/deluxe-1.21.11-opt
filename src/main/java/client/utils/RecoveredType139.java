package client.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.math.MathHelper;

final class RecoveredType139 {

    private static final int field4421 = 256;

    private static final Map<RecoveredType201, NativeImageBackedTexture> field4422 = new IdentityHashMap<>();

    private static final float field4423 = 255.0F;

    private static final float field4424 = 255.0F;

    private static final int field4425 = -16777216;

    private static final String TEXT_DELUXE_EASING_LUT = "deluxe_easing_lut";

    private RecoveredType139() {
    }

    static TextureSetup operation1804(RecoveredType201 value0) {
        if (value0 == null) {
            return null;
        } else {
            NativeImageBackedTexture value1 = field4422.computeIfAbsent(value0, RecoveredType139::operation1805);
            GpuTextureView value2 = value1.getGlTextureView();
            return value2 == null ? null : TextureSetup.of(value2, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
        }
    }

    private static NativeImageBackedTexture operation1805(RecoveredType201 value0_2) {
        NativeImageBackedTexture value1_2 = new NativeImageBackedTexture(() -> TEXT_DELUXE_EASING_LUT, 256, 1, false);
        NativeImage value2_2 = value1_2.getImage();
        for (int index3 = 0; index3 < 256; index3++) {
            float floatValue4 = index3 / field4423;
            int index5 = MathHelper.clamp(Math.round((float) value0_2.operation4309(floatValue4) * field4424), 0, 255);
            value2_2.setColorArgb(index3, 0, field4425 | index5 << 16 | index5 << 8 | index5);
        }
        value1_2.upload();
        return value1_2;
    }
}
