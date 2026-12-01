package client.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.image.BufferedImage;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;

final class FontAtlasPage implements AutoCloseable {

    private static int field4779;

    private final int field4780;

    private final NativeImage field4781;

    private final NativeImageBackedTexture field4782;

    private final TextureSetup field4783;

    private int field4784 = 1;

    private int field4785 = 1;

    private int field4786;

    private int field4787;

    private int field4788;

    private int field4789;

    private int field4790;

    private static final int field4791 = Integer.MAX_VALUE;

    private static final int field4792 = Integer.MAX_VALUE;

    private static final int field4793 = Integer.MIN_VALUE;

    private static final int field4794 = Integer.MIN_VALUE;

    private static final int field4795 = Integer.MAX_VALUE;

    private static final int field4796 = Integer.MAX_VALUE;

    private static final int field4797 = Integer.MIN_VALUE;

    private static final int field4798 = Integer.MIN_VALUE;

    private static int operation1897(int intValue0) {
        int intValue1_3 = intValue0 >>> 24 & 0xFF;
        int intValue2_3 = intValue0 >>> 16 & 0xFF;
        int intValue3_2 = intValue0 >>> 8 & 0xFF;
        int intValue4 = intValue0 & 0xFF;
        return intValue1_3 << 24 | intValue4 << 16 | intValue3_2 << 8 | intValue2_3;
    }

    void operation1898(BufferedImage buffer1, int intValue2, int intValue3) {
        int intValue4_2 = buffer1.getWidth();
        int intValue5 = buffer1.getHeight();
        for (int index6 = 0; index6 < intValue5; index6++) {
            for (int index7 = 0; index7 < intValue4_2; index7++) {
                this.field4781.setColor(intValue2 + index7, intValue3 + index6, operation1897(buffer1.getRGB(index7, index6)));
            }
        }
        this.field4787 = Math.min(this.field4787, intValue2);
        this.field4788 = Math.min(this.field4788, intValue3);
        this.field4789 = Math.max(this.field4789, intValue2 + intValue4_2);
        this.field4790 = Math.max(this.field4790, intValue3 + intValue5);
    }

    TextureSetup getField4783() {
        return this.field4783;
    }

    void operation1901() {
        if (this.field4789 > this.field4787 && this.field4790 > this.field4788) {
            if (this.field4782.getGlTexture() != null) {
                int intValue1_4 = Math.max(0, this.field4787);
                int intValue2_4 = Math.max(0, this.field4788);
                int intValue3_3 = Math.min(this.field4780, this.field4789) - intValue1_4;
                int intValue4_3 = Math.min(this.field4780, this.field4790) - intValue2_4;
                if (intValue3_3 > 0 && intValue4_3 > 0) {
                    RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field4782.getGlTexture(), this.field4781, 0, 0, intValue1_4, intValue2_4, intValue3_3, intValue4_3, intValue1_4, intValue2_4);
                }
                this.field4787 = field4795;
                this.field4788 = field4796;
                this.field4789 = field4797;
                this.field4790 = field4798;
            }
        }
    }

    FontAtlasPage.NestedType519 operation1902(int intValue1, int intValue2_2) {
        int intValue3_4 = intValue1 + 2;
        int intValue4_4 = intValue2_2 + 2;
        if (intValue3_4 <= this.field4780 && intValue4_4 <= this.field4780) {
            if (this.field4784 + intValue3_4 > this.field4780) {
                this.field4784 = 1;
                this.field4785 = this.field4785 + this.field4786;
                this.field4786 = 0;
            }
            if (this.field4785 + intValue4_4 > this.field4780) {
                return null;
            } else {
                int intValue5_2 = this.field4784;
                int intValue6 = this.field4785;
                this.field4784 += intValue3_4;
                this.field4786 = Math.max(this.field4786, intValue4_4);
                return new FontAtlasPage.NestedType519(this, intValue5_2, intValue6, (float) intValue5_2 / this.field4780, (float) intValue6 / this.field4780, (float) (intValue5_2 + intValue1) / this.field4780, (float) (intValue6 + intValue2_2) / this.field4780);
            }
        } else {
            return null;
        }
    }

    @Override
    public void close() {
        this.field4782.close();
    }

    FontAtlasPage(int intValue1_2) {
        this.field4787 = field4791;
        this.field4788 = field4792;
        this.field4789 = field4793;
        this.field4790 = field4794;
        this.field4780 = intValue1_2;
        this.field4781 = new NativeImage(intValue1_2, intValue1_2, true);
        this.field4782 = new NativeImageBackedTexture(() -> "deluxe_font_atlas_" + field4779++, this.field4781);
        this.field4783 = TextureSetup.of(this.field4782.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
    }

    record NestedType519(FontAtlasPage page, int x, int y, float field4801, float field4802, float field4803, float field4804) {

        public int field4799() {
            return this.x;
        }

        public int field4800() {
            return this.y;
        }
    }
}
