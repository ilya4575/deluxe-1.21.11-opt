package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType8 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field389;

    private final RecoveredType315 field390;

    private final ScreenRect field391;

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        value1.vertex(this.field389, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(intValue7 + 1);
    }

    RecoveredType315 shimmer() {
        return this.field390;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    RecoveredType8(Matrix3x2f value1_2, RecoveredType315 value2, ScreenRect value3) {
        this.field389 = new Matrix3x2f(value1_2);
        this.field390 = value2;
        this.field391 = value3;
    }

    public RenderPipeline pipeline() {
        return RecoveredType125.field4362;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType125.operation1774().operation1772(this);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field390.field17434();
            float floatValue4_2 = this.field390.field17435();
            float floatValue5_2 = this.field390.field17434() + this.field390.width();
            float floatValue6 = this.field390.field17435() + this.field390.height();
            int intValue7_2 = this.field390.color();
            this.vertex(value1_3, floatValue3_2, floatValue4_2, 0.0F, 0.0F, intValue7_2, intValue2);
            this.vertex(value1_3, floatValue3_2, floatValue6, 0.0F, 1.0F, intValue7_2, intValue2);
            this.vertex(value1_3, floatValue5_2, floatValue6, 1.0F, 1.0F, intValue7_2, intValue2);
            this.vertex(value1_3, floatValue5_2, floatValue4_2, 1.0F, 0.0F, intValue7_2, intValue2);
        }
    }

    public ScreenRect scissorArea() {
        return this.field391;
    }

    public ScreenRect bounds() {
        int intValue1 = (int) Math.floor(this.field390.field17434());
        int intValue2_2 = (int) Math.floor(this.field390.field17435());
        int intValue3 = Math.max(1, (int) Math.ceil(this.field390.width()));
        int intValue4 = Math.max(1, (int) Math.ceil(this.field390.height()));
        ScreenRect value5 = new ScreenRect(intValue1, intValue2_2, intValue3, intValue4).transformEachVertex(this.field389);
        return this.field391 == null ? value5 : this.field391.intersection(value5);
    }
}
