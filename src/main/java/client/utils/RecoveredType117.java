package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType117 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field4173;

    private final RecoveredType130 field4174;

    private final List<RecoveredType289> field4175 = new ArrayList<>(16);

    private float field4176;

    private float field4177;

    private float field4178;

    private float field4179;

    private static final float field4180 = Float.MAX_VALUE;

    private static final float field4181 = Float.MAX_VALUE;

    private static final float field4182 = -Float.MAX_VALUE;

    private static final float field4183 = -Float.MAX_VALUE;

    public ScreenRect bounds() {
        if (this.field4175.isEmpty()) {
            return new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1 = (int) Math.floor(this.field4176);
            int intValue2 = (int) Math.floor(this.field4177);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field4178 - this.field4176));
            int intValue4 = Math.max(1, (int) Math.ceil(this.field4179 - this.field4177));
            return new ScreenRect(intValue1, intValue2, intValue3, intValue4).transformEachVertex(this.field4173);
        }
    }

    RecoveredType117(Matrix3x2f value1, RecoveredType130 value2) {
        this.field4176 = field4180;
        this.field4177 = field4181;
        this.field4178 = field4182;
        this.field4179 = field4183;
        this.field4173 = new Matrix3x2f(value1);
        this.field4174 = value2;
    }

    public RenderPipeline pipeline() {
        return RecoveredType279.field16412;
    }

    public ScreenRect scissorArea() {
        return null;
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6) {
        value1_2.vertex(this.field4173, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6);
    }

    public TextureSetup textureSetup() {
        return this.field4174.setup();
    }

    public void setupVertices(VertexConsumer value1_3) {
        for (RecoveredType289 value3 : this.field4175) {
            float floatValue4_2 = value3.field16490();
            float floatValue5_2 = value3.field16491();
            float floatValue6 = value3.field16490() + value3.size();
            float floatValue7 = value3.field16491() + value3.size();
            int index8 = value3.color();
            this.vertex(value1_3, floatValue4_2, floatValue5_2, value3.field16492(), value3.field16493(), index8);
            this.vertex(value1_3, floatValue4_2, floatValue7, value3.field16492(), value3.field16495(), index8);
            this.vertex(value1_3, floatValue6, floatValue7, value3.field16494(), value3.field16495(), index8);
            this.vertex(value1_3, floatValue6, floatValue5_2, value3.field16494(), value3.field16493(), index8);
        }
    }

    void add(RecoveredType289 value1_4) {
        this.field4175.add(value1_4);
        this.field4176 = Math.min(this.field4176, value1_4.field16490());
        this.field4177 = Math.min(this.field4177, value1_4.field16491());
        this.field4178 = Math.max(this.field4178, value1_4.field16490() + value1_4.size());
        this.field4179 = Math.max(this.field4179, value1_4.field16491() + value1_4.size());
    }
}
