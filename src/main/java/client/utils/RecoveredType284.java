package client.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Heightmap.Type;

public final class RecoveredType284 implements MinecraftAccess {

    public static final int field16477 = 64;

    public static final int field16478 = 128;

    public static int field16479 = RecoveredType284.field16489;

    public static int field16480;

    public static int field16481;

    private static NativeImage field16482;

    private static GpuTexture field16483;

    private static GpuTextureView field16484;

    private static long field16485;

    private static final int field16486 = Integer.MIN_VALUE;

    private static final long field16487 = 500L;

    private static final int field16488 = -16777216;

    private static final String TEXT_DELUXE_ROOF_MAP = "deluxe_roof_map";

    private static final int field16489 = Integer.MIN_VALUE;

    public static void operation4880() {
        if (DELUXE_CLIENT.world != null) {
            if (field16483 == null || field16483.isClosed()) {
                field16482 = new NativeImage(64, 64, false);
                field16483 = RenderSystem.getDevice().createTexture(() -> TEXT_DELUXE_ROOF_MAP, 5, TextureFormat.RGBA8, 64, 64, 1, 1);
                field16484 = RenderSystem.getDevice().createTextureView(field16483);
                field16479 = field16486;
            }
            int intValue0 = (MathHelper.floor(DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x) & -8) - 32;
            int intValue1 = (MathHelper.floor(DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z) & -8) - 32;
            int intValue2 = MathHelper.floor(DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y) & -8;
            if (intValue0 != field16479 || intValue1 != field16480 || intValue2 != field16481 || System.currentTimeMillis() - field16485 > field16487) {
                for (int index3 = 0; index3 < 64; index3++) {
                    for (int index4 = 0; index4 < 64; index4++) {
                        int index5 = MathHelper.clamp(DELUXE_CLIENT.world.getTopY(Type.MOTION_BLOCKING, intValue0 + index4, intValue1 + index3) - intValue2 + 128, 0, 255);
                        field16482.setColor(index4, index3, field16488 | index5 << 16 | index5 << 8 | index5);
                    }
                }
                RenderSystem.getDevice().createCommandEncoder().writeToTexture(field16483, field16482);
                field16479 = intValue0;
                field16480 = intValue1;
                field16481 = intValue2;
                field16485 = System.currentTimeMillis();
            }
        }
    }

    public static GpuTextureView getField16484() {
        return field16484;
    }

    private RecoveredType284() {
    }
}
