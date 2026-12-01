package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType58 implements SimpleGuiElementRenderState {

    private final RecoveredType31 field3259;

    private final Matrix3x2f field3260;

    private final ScreenRect field3261;

    private final ScreenRect field3262;

    private static final float field3263 = 0.05F;

    private static float pad(RecoveredType31 value0) {
        return Math.max(value0.smoothness(), field3263);
    }

    public void setupVertices(VertexConsumer value1) {
        int intValue2 = RecoveredType96.operation3516().operation3523(this.field3259);
        if (intValue2 >= 0) {
            float floatValue3_2 = pad(this.field3259);
            float floatValue4 = this.field3259.field1482() - floatValue3_2;
            float floatValue5 = this.field3259.field1483() - floatValue3_2;
            float floatValue6 = this.field3259.field1482() + this.field3259.size() + floatValue3_2;
            float floatValue7 = this.field3259.field1483() + this.field3259.size() + floatValue3_2;
            int intValue8 = this.field3259.quadrant() & 3;
            boolean flag9 = intValue8 == 0 || intValue8 == 3;
            boolean flag10 = intValue8 == 0 || intValue8 == 1;
            int intValue11 = flag9 ? 255 : 0;
            int intValue12 = 255 - intValue11;
            int intValue13 = flag10 ? 255 : 0;
            int intValue14 = 255 - intValue13;
            this.vertex(value1, floatValue4, floatValue5, intValue11, intValue13, intValue2);
            this.vertex(value1, floatValue4, floatValue7, intValue11, intValue14, intValue2);
            this.vertex(value1, floatValue6, floatValue7, intValue12, intValue14, intValue2);
            this.vertex(value1, floatValue6, floatValue5, intValue12, intValue13, intValue2);
        }
    }

    public ScreenRect bounds() {
        return this.field3262;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_2.vertex(this.field3260, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public RenderPipeline pipeline() {
        return RecoveredType96.field10336;
    }

    RecoveredType58(Matrix3x2f value1_3, RecoveredType31 value2, ScreenRect value3) {
        this.field3259 = value2;
        this.field3260 = new Matrix3x2f(value1_3);
        this.field3261 = value3;
        float floatValue4_2 = pad(value2);
        int intValue5_2 = (int) Math.floor(value2.field1482() - floatValue4_2);
        int intValue6_2 = (int) Math.floor(value2.field1483() - floatValue4_2);
        int intValue7 = (int) Math.ceil(value2.field1482() + value2.size() + floatValue4_2) - intValue5_2;
        int intValue8_2 = (int) Math.ceil(value2.field1483() + value2.size() + floatValue4_2) - intValue6_2;
        ScreenRect value9 = new ScreenRect(intValue5_2, intValue6_2, intValue7, intValue8_2).transformEachVertex(this.field3260);
        this.field3262 = value3 == null ? value9 : value3.intersection(value9);
    }

    public ScreenRect scissorArea() {
        return this.field3261;
    }
}
