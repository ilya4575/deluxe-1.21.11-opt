package client.utils;

import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

record RecoveredType232(Identifier field6232, TextureSetup linearSetup, TextureSetup nearestSetup, int width, int height) {

    TextureSetup setup(boolean flag1) {
        return flag1 ? this.nearestSetup : this.linearSetup;
    }

    float drawWidth(float floatValue1) {
        return this.width > 0 && this.height > 0 && this.width < this.height ? floatValue1 * ((float) this.width / this.height) : floatValue1;
    }

    float drawHeight(float floatValue1_2) {
        return this.width > 0 && this.height > 0 && this.height < this.width ? floatValue1_2 * ((float) this.height / this.width) : floatValue1_2;
    }
}
