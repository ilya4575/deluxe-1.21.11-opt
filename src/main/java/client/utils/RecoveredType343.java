package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType343 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field9156;

    private final ScreenRect field9157;

    private final List<RecoveredType23> field9158 = new ArrayList<>(4);

    private float field9159;

    private float field9160;

    private float field9161;

    private float field9162;

    private static final float field9163 = Float.MAX_VALUE;

    private static final float field9164 = Float.MAX_VALUE;

    private static final float field9165 = -Float.MAX_VALUE;

    private static final float field9166 = -Float.MAX_VALUE;

    public ScreenRect scissorArea() {
        return this.field9157;
    }

    public void setupVertices(VertexConsumer value1) {
        for (RecoveredType23 value3 : this.field9158) {
            int index4 = RecoveredType113.operation1720().operation1716(value3);
            if (index4 >= 0) {
                float floatValue5_2 = value3.field1313();
                float floatValue6 = value3.field1314();
                float floatValue7 = value3.field1313() + value3.width();
                float floatValue8 = value3.field1314() + value3.height();
                int index9 = value3.color();
                this.vertex(value1, floatValue5_2, floatValue6, 0.0F, 0.0F, index9, index4);
                this.vertex(value1, floatValue5_2, floatValue8, 0.0F, 1.0F, index9, index4);
                this.vertex(value1, floatValue7, floatValue8, 1.0F, 1.0F, index9, index4);
                this.vertex(value1, floatValue7, floatValue6, 1.0F, 0.0F, index9, index4);
            }
        }
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public RenderPipeline pipeline() {
        return RecoveredType113.field4257;
    }

    void add(RecoveredType23 value1_2) {
        this.field9158.add(value1_2);
        this.field9159 = Math.min(this.field9159, value1_2.field1313());
        this.field9160 = Math.min(this.field9160, value1_2.field1314());
        this.field9161 = Math.max(this.field9161, value1_2.field1313() + value1_2.width());
        this.field9162 = Math.max(this.field9162, value1_2.field1314() + value1_2.height());
    }

    RecoveredType343(Matrix3x2f value1_3, ScreenRect value2) {
        this.field9159 = field9163;
        this.field9160 = field9164;
        this.field9161 = field9165;
        this.field9162 = field9166;
        this.field9156 = new Matrix3x2f(value1_3);
        this.field9157 = value2;
    }

    public ScreenRect bounds() {
        if (this.field9157 != null) {
            return this.field9157;
        } else if (this.field9158.isEmpty()) {
            return new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1 = (int) Math.floor(this.field9159);
            int intValue2 = (int) Math.floor(this.field9160);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field9161 - this.field9159));
            int intValue4 = Math.max(1, (int) Math.ceil(this.field9162 - this.field9160));
            return new ScreenRect(intValue1, intValue2, intValue3, intValue4).transformEachVertex(this.field9156);
        }
    }

    private void vertex(VertexConsumer value1_4, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        value1_4.vertex(this.field9156, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(intValue7 + 1);
    }
}
