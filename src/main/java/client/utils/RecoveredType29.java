package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType29 implements SimpleGuiElementRenderState {

    private static final int field1425 = 16;

    private final Matrix3x2f field1426;

    private final RecoveredType268 field1427;

    private float[] field1428 = new float[256];

    private int[] field1429 = new int[16];

    private float[] field1430 = new float[16];

    private ScreenRect field1431;

    private int field1432;

    private float field1433;

    private float field1434;

    private float field1435;

    private float field1436;

    private float field1437;

    private ScreenRect field1438;

    private static final float field1439 = Float.MAX_VALUE;

    private static final float field1440 = Float.MAX_VALUE;

    private static final float field1441 = -Float.MAX_VALUE;

    private static final float field1442 = -Float.MAX_VALUE;

    private static final float field1443 = 16.0F;

    private static final float field1444 = 16.0F;

    private static final float field1445 = 0.05F;

    public RenderPipeline pipeline() {
        return RecoveredType185.field12214;
    }

    public TextureSetup textureSetup() {
        return !(this.field1426.m00() * RecoveredType70.operation3202() < RecoveredType70.operation3203()) && !(Math.abs(this.field1433 * this.field1426.m00() * RecoveredType70.operation3202() / field1443 - Math.round(this.field1433 * this.field1426.m00() * RecoveredType70.operation3202() / field1444)) > field1445) ? this.field1427.setup() : this.field1427.linearSetup();
    }

    RecoveredType29(Matrix3x2f value1, RecoveredType268 value2, ScreenRect value3) {
        this.field1434 = field1439;
        this.field1435 = field1440;
        this.field1436 = field1441;
        this.field1437 = field1442;
        this.field1426 = new Matrix3x2f(value1);
        this.field1427 = value2;
        this.field1431 = value3;
    }

    private void ensureCapacity(int intValue1) {
        if (intValue1 > this.field1429.length) {
            int intValue2 = Math.max(intValue1, this.field1429.length * 2);
            float[] floatValue3_3 = new float[intValue2 * 16];
            int[] intValue4 = new int[intValue2];
            float[] floatValue5_2 = new float[intValue2];
            System.arraycopy(this.field1428, 0, floatValue3_3, 0, this.field1432 * 16);
            System.arraycopy(this.field1429, 0, intValue4, 0, this.field1432);
            System.arraycopy(this.field1430, 0, floatValue5_2, 0, this.field1432);
            this.field1428 = floatValue3_3;
            this.field1429 = intValue4;
            this.field1430 = floatValue5_2;
        }
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        value1_2.vertex(this.field1426, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(intValue7 + 1);
    }

    void add(RecoveredType231 value1_3, float floatValue2_2, float floatValue3_2, float floatValue4_2, int intValue5, float floatValue6) {
        this.field1438 = null;
        this.ensureCapacity(this.field1432 + 1);
        this.field1433 = floatValue4_2;
        int intValue7_2 = this.field1432 * 16;
        float floatValue8 = floatValue2_2 + value1_3.field6216() * floatValue4_2;
        float floatValue9 = floatValue3_2 + value1_3.field6217() * floatValue4_2;
        float floatValue10 = floatValue2_2 + value1_3.field6220() * floatValue4_2;
        float floatValue11 = floatValue3_2 + value1_3.field6221() * floatValue4_2;
        float floatValue12 = floatValue2_2 + value1_3.field6224() * floatValue4_2;
        float floatValue13 = floatValue3_2 + value1_3.field6225() * floatValue4_2;
        float floatValue14 = floatValue2_2 + value1_3.field6228() * floatValue4_2;
        float floatValue15 = floatValue3_2 + value1_3.field6229() * floatValue4_2;
        this.field1428[intValue7_2] = floatValue8;
        this.field1428[intValue7_2 + 1] = floatValue9;
        this.field1428[intValue7_2 + 2] = value1_3.field6218();
        this.field1428[intValue7_2 + 3] = value1_3.field6219();
        this.field1428[intValue7_2 + 4] = floatValue10;
        this.field1428[intValue7_2 + 5] = floatValue11;
        this.field1428[intValue7_2 + 6] = value1_3.field6222();
        this.field1428[intValue7_2 + 7] = value1_3.field6223();
        this.field1428[intValue7_2 + 8] = floatValue12;
        this.field1428[intValue7_2 + 9] = floatValue13;
        this.field1428[intValue7_2 + 10] = value1_3.field6226();
        this.field1428[intValue7_2 + 11] = value1_3.field6227();
        this.field1428[intValue7_2 + 12] = floatValue14;
        this.field1428[intValue7_2 + 13] = floatValue15;
        this.field1428[intValue7_2 + 14] = value1_3.field6230();
        this.field1428[intValue7_2 + 15] = value1_3.field6231();
        this.field1429[this.field1432] = intValue5;
        this.field1430[this.field1432] = floatValue6;
        this.field1432++;
        this.include(floatValue8, floatValue9);
        this.include(floatValue10, floatValue11);
        this.include(floatValue12, floatValue13);
        this.include(floatValue14, floatValue15);
    }

    public ScreenRect scissorArea() {
        return this.field1431;
    }

    public ScreenRect bounds() {
        if (this.field1438 != null) {
            return this.field1438;
        } else if (this.field1432 == 0) {
            return this.field1438 = new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1_2 = (int) Math.floor(this.field1434);
            int intValue2_2 = (int) Math.floor(this.field1435);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field1436 - this.field1434));
            int intValue4_2 = Math.max(1, (int) Math.ceil(this.field1437 - this.field1435));
            return this.field1438 = new ScreenRect(intValue1_2, intValue2_2, intValue3, intValue4_2).transformEachVertex(this.field1426);
        }
    }

    private void include(float floatValue1, float floatValue2_3) {
        this.field1434 = Math.min(this.field1434, floatValue1);
        this.field1435 = Math.min(this.field1435, floatValue2_3);
        this.field1436 = Math.max(this.field1436, floatValue1);
        this.field1437 = Math.max(this.field1437, floatValue2_3);
    }

    public void setupVertices(VertexConsumer value1_4) {
        for (int index2 = 0; index2 < this.field1432; index2++) {
            int index3 = RecoveredType185.operation4106().operation4113(this.field1430[index2]);
            if (index3 >= 0) {
                int index4 = index2 * 16;
                int index5 = this.field1429[index2];
                this.vertex(value1_4, this.field1428[index4], this.field1428[index4 + 1], this.field1428[index4 + 2], this.field1428[index4 + 3], index5, index3);
                this.vertex(value1_4, this.field1428[index4 + 4], this.field1428[index4 + 5], this.field1428[index4 + 6], this.field1428[index4 + 7], index5, index3);
                this.vertex(value1_4, this.field1428[index4 + 8], this.field1428[index4 + 9], this.field1428[index4 + 10], this.field1428[index4 + 11], index5, index3);
                this.vertex(value1_4, this.field1428[index4 + 12], this.field1428[index4 + 13], this.field1428[index4 + 14], this.field1428[index4 + 15], index5, index3);
            }
        }
    }
}
