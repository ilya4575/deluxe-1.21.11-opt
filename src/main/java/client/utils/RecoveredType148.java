package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType148 implements SimpleGuiElementRenderState {

    private final RecoveredType208 field11294;

    private final Matrix3x2f field11295;

    private final ScreenRect field11296;

    private final ScreenRect field11297;

    public void setupVertices(VertexConsumer value1) {
        int intValue2 = RecoveredType141.operation3789().operation3774(this.field11294);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field11294.field5293();
            float floatValue4 = this.field11294.field5294();
            float floatValue5 = this.field11294.field5293() + this.field11294.field5295();
            float floatValue6 = this.field11294.field5294() + this.field11294.field5296();
            this.vertex(value1, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }

    RecoveredType148(Matrix3x2f value1_2, RecoveredType208 value2, ScreenRect value3) {
        this.field11294 = value2;
        this.field11295 = new Matrix3x2f(value1_2);
        this.field11296 = value3;
        int intValue4_2 = (int) Math.floor(value2.field5293());
        int intValue5_2 = (int) Math.floor(value2.field5294());
        int intValue6_2 = (int) Math.ceil(value2.field5293() + value2.field5295()) - intValue4_2;
        int intValue7 = (int) Math.ceil(value2.field5294() + value2.field5296()) - intValue5_2;
        ScreenRect value8 = new ScreenRect(intValue4_2, intValue5_2, intValue6_2, intValue7).transformEachVertex(this.field11295);
        this.field11297 = value3 == null ? value8 : value3.intersection(value8);
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect scissorArea() {
        return this.field11296;
    }

    public ScreenRect bounds() {
        return this.field11297;
    }

    public RenderPipeline pipeline() {
        return RecoveredType141.field11147;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_3.vertex(this.field11295, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }
}
