package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType301 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field16812;

    private final TextureSetup field16813;

    private final ScreenRect field16814;

    private final RecoveredType6 field16815;

    public ScreenRect scissorArea() {
        return this.field16814;
    }

    public ScreenRect bounds() {
        return this.field16814 != null ? this.field16814 : new ScreenRect((int) Math.floor(this.field16815.field387()), (int) Math.floor(this.field16815.field388()), Math.max(1, (int) Math.ceil(this.field16815.width())), Math.max(1, (int) Math.ceil(this.field16815.height()))).transformEachVertex(this.field16812);
    }

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6) {
        value1.vertex(this.field16812, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(this.field16815.color()).lineWidth(intValue6 + 1);
    }

    public RenderPipeline pipeline() {
        return RecoveredType320.field8044;
    }

    RecoveredType301(Matrix3x2f value1_2, TextureSetup set2, ScreenRect value3, RecoveredType6 value4) {
        this.field16812 = new Matrix3x2f(value1_2);
        this.field16813 = set2;
        this.field16814 = value3;
        this.field16815 = value4;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType320.operation2836().operation2821(this.field16815);
        if (intValue2 >= 0) {
            this.vertex(value1_3, this.field16815.field387(), this.field16815.field388(), 0.0F, 0.0F, intValue2);
            this.vertex(value1_3, this.field16815.field387(), this.field16815.field388() + this.field16815.height(), 0.0F, 1.0F, intValue2);
            this.vertex(value1_3, this.field16815.field387() + this.field16815.width(), this.field16815.field388() + this.field16815.height(), 1.0F, 1.0F, intValue2);
            this.vertex(value1_3, this.field16815.field387() + this.field16815.width(), this.field16815.field388(), 1.0F, 0.0F, intValue2);
        }
    }

    public TextureSetup textureSetup() {
        return this.field16813;
    }
}
