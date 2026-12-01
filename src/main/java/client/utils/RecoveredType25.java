package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType25 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field1446;

    private final RecoveredType232 field1447;

    private final ScreenRect field1448;

    private final boolean field1449;

    private final boolean field1450;

    private final List<RecoveredType325> field1451 = new ArrayList<>(16);

    private float field1452;

    private float field1453;

    private float field1454;

    private float field1455;

    private ScreenRect field1456;

    private static final float field1457 = Float.MAX_VALUE;

    private static final float field1458 = Float.MAX_VALUE;

    private static final float field1459 = -Float.MAX_VALUE;

    private static final float field1460 = -Float.MAX_VALUE;

    private void includeBounds(RecoveredType325 value1) {
        float floatValue2_4 = value1.field17446();
        float floatValue3_2 = value1.field17447();
        float floatValue4_2 = value1.field17446() + value1.width();
        float floatValue5_2 = value1.field17447() + value1.height();
        this.include(rotatedX(value1, floatValue2_4, floatValue3_2), rotatedY(value1, floatValue2_4, floatValue3_2));
        this.include(rotatedX(value1, floatValue2_4, floatValue5_2), rotatedY(value1, floatValue2_4, floatValue5_2));
        this.include(rotatedX(value1, floatValue4_2, floatValue5_2), rotatedY(value1, floatValue4_2, floatValue5_2));
        this.include(rotatedX(value1, floatValue4_2, floatValue3_2), rotatedY(value1, floatValue4_2, floatValue3_2));
    }

    RecoveredType25(Matrix3x2f value1_2, RecoveredType232 value2, ScreenRect value3, boolean flag4, boolean flag5) {
        this.field1452 = field1457;
        this.field1453 = field1458;
        this.field1454 = field1459;
        this.field1455 = field1460;
        this.field1446 = new Matrix3x2f(value1_2);
        this.field1447 = value2;
        this.field1448 = value3;
        this.field1449 = flag4;
        this.field1450 = flag5;
    }

    public TextureSetup textureSetup() {
        return this.field1447.setup(this.field1449);
    }

    public RenderPipeline pipeline() {
        return this.field1450 ? RecoveredType169.field11885 : RecoveredType169.field11884;
    }

    private static float rotatedY(RecoveredType325 value0, float floatValue1, float floatValue2) {
        float floatValue3_3 = value0.rotationDegrees();
        if (floatValue3_3 != 0.0F && Float.isFinite(floatValue3_3)) {
            double doubleValue4 = Math.toRadians(floatValue3_3);
            float floatValue6_2 = floatValue1 - value0.rotationOriginX();
            float floatValue7 = floatValue2 - value0.rotationOriginY();
            return value0.rotationOriginY() + (float) (floatValue6_2 * Math.sin(doubleValue4) + floatValue7 * Math.cos(doubleValue4));
        } else {
            return floatValue2;
        }
    }

    private static float rotatedX(RecoveredType325 value0_2, float floatValue1_2, float floatValue2_2) {
        float floatValue3_4 = value0_2.rotationDegrees();
        if (floatValue3_4 != 0.0F && Float.isFinite(floatValue3_4)) {
            double doubleValue4_2 = Math.toRadians(floatValue3_4);
            float floatValue6_3 = floatValue1_2 - value0_2.rotationOriginX();
            float floatValue7_2 = floatValue2_2 - value0_2.rotationOriginY();
            return value0_2.rotationOriginX() + (float) (floatValue6_3 * Math.cos(doubleValue4_2) - floatValue7_2 * Math.sin(doubleValue4_2));
        } else {
            return floatValue1_2;
        }
    }

    public ScreenRect bounds() {
        if (this.field1456 != null) {
            return this.field1456;
        } else if (this.field1451.isEmpty()) {
            return this.field1456 = new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1 = (int) Math.floor(this.field1452);
            int intValue2 = (int) Math.floor(this.field1453);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field1454 - this.field1452));
            int intValue4 = Math.max(1, (int) Math.ceil(this.field1455 - this.field1453));
            ScreenRect value5 = new ScreenRect(intValue1, intValue2, intValue3, intValue4).transformEachVertex(this.field1446);
            return this.field1456 = this.field1448 == null ? value5 : this.field1448.intersection(value5);
        }
    }

    public void setupVertices(VertexConsumer value1_3) {
        for (RecoveredType325 value3_2 : this.field1451) {
            int index4 = RecoveredType169.operation3963().operation3955(value3_2);
            if (index4 >= 0) {
                float floatValue5_3 = value3_2.field17446();
                float floatValue6_4 = value3_2.field17447();
                float floatValue7_3 = value3_2.field17446() + value3_2.width();
                float floatValue8 = value3_2.field17447() + value3_2.height();
                this.vertex(value1_3, value3_2, floatValue5_3, floatValue6_4, value3_2.field17448(), value3_2.field17449(), 0, 0, index4);
                this.vertex(value1_3, value3_2, floatValue5_3, floatValue8, value3_2.field17448(), value3_2.field17451(), 0, 255, index4);
                this.vertex(value1_3, value3_2, floatValue7_3, floatValue8, value3_2.field17450(), value3_2.field17451(), 255, 255, index4);
                this.vertex(value1_3, value3_2, floatValue7_3, floatValue6_4, value3_2.field17450(), value3_2.field17449(), 255, 0, index4);
            }
        }
    }

    void add(RecoveredType325 value1_4) {
        this.field1456 = null;
        this.field1451.add(value1_4);
        this.includeBounds(value1_4);
    }

    private void include(float floatValue1_3, float floatValue2_3) {
        this.field1452 = Math.min(this.field1452, floatValue1_3);
        this.field1453 = Math.min(this.field1453, floatValue2_3);
        this.field1454 = Math.max(this.field1454, floatValue1_3);
        this.field1455 = Math.max(this.field1455, floatValue2_3);
    }

    public ScreenRect scissorArea() {
        return this.field1448;
    }

    private void vertex(VertexConsumer value1_5, RecoveredType325 value2_2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int intValue7, int intValue8, int intValue9) {
        float floatValue10 = rotatedX(value2_2, floatValue3, floatValue4);
        float floatValue11 = rotatedY(value2_2, floatValue3, floatValue4);
        value1_5.vertex(this.field1446, floatValue10, floatValue11).texture(floatValue5, floatValue6).color(intValue7, intValue8, 255, 255).lineWidth(intValue9 + 1);
    }
}
