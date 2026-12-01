package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType203 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field12963;

    private final FontAtlasPage field12964;

    private final ScreenRect field12965;

    private final RenderPipeline field12966;

    private final List<RecoveredType348> field12967 = new ArrayList<>(128);

    private float field12968;

    private float field12969;

    private float field12970;

    private float field12971;

    private ScreenRect field12972;

    private static final float field12973 = Float.MAX_VALUE;

    private static final float field12974 = Float.MAX_VALUE;

    private static final float field12975 = -Float.MAX_VALUE;

    private static final float field12976 = -Float.MAX_VALUE;

    private static final float field12977 = 0.001F;

    private static final float field12978 = 0.001F;

    private static final float field12979 = 0.001F;

    private static final int field12980 = 16777215;

    private static final float field12981 = 3.0F;

    public ScreenRect bounds() {
        if (this.field12972 != null) {
            return this.field12972;
        } else if (this.field12967.isEmpty()) {
            return this.field12972 = new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1_2 = (int) Math.floor(this.field12968);
            int intValue2 = (int) Math.floor(this.field12969);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field12970 - this.field12968));
            int intValue4_2 = Math.max(1, (int) Math.ceil(this.field12971 - this.field12969));
            ScreenRect value5 = new ScreenRect(intValue1_2, intValue2, intValue3, intValue4_2).transformEachVertex(this.field12963);
            return this.field12972 = this.field12965 == null ? value5 : this.field12965.intersection(value5);
        }
    }

    public ScreenRect scissorArea() {
        return this.field12965;
    }

    private float smoothstep(float floatValue1) {
        return floatValue1 * floatValue1 * (field12981 - 2.0F * floatValue1);
    }

    private void include(float floatValue1_2, float floatValue2) {
        this.field12968 = Math.min(this.field12968, floatValue1_2);
        this.field12969 = Math.min(this.field12969, floatValue2);
        this.field12970 = Math.max(this.field12970, floatValue1_2);
        this.field12971 = Math.max(this.field12971, floatValue2);
    }

    public RenderPipeline pipeline() {
        return this.field12966;
    }

    private float clamp(float floatValue1_3, float floatValue2_2, float floatValue3) {
        return Math.max(floatValue2_2, Math.min(floatValue3, floatValue1_3));
    }

    void add(List<GlyphQuad> list1, float floatValue2_3, float floatValue3_2, int intValue4, int intValue5, int intValue6, int intValue7, float floatValue8, float floatValue9, float floatValue10, boolean flag11, boolean flag12, float floatValue13, float floatValue14, float floatValue15, float floatValue16, float floatValue17, boolean flag18) {
        this.field12972 = null;
        boolean flag19 = Math.abs(floatValue8) < field12977;
        if (flag19 && flag18) {
            floatValue2_3 = RecoveredType296.operation2726(floatValue2_3);
            floatValue3_2 = RecoveredType296.operation2726(floatValue3_2);
        }
        float floatValue20 = (float) Math.toRadians(floatValue8);
        float floatValue21 = (float) Math.sin(floatValue20);
        float floatValue22 = (float) Math.cos(floatValue20);
        for (GlyphQuad value24 : list1) {
            float floatValue25 = value24.field7658() + floatValue2_3;
            float floatValue26 = value24.field7659() + floatValue3_2;
            float floatValue27 = value24.field7660() + floatValue2_3;
            float floatValue28 = value24.field7661() + floatValue3_2;
            float[] floatValue29 = this.rotate(floatValue25, floatValue26, floatValue9, floatValue10, floatValue21, floatValue22);
            float[] floatValue30 = this.rotate(floatValue25, floatValue28, floatValue9, floatValue10, floatValue21, floatValue22);
            float[] floatValue31 = this.rotate(floatValue27, floatValue28, floatValue9, floatValue10, floatValue21, floatValue22);
            float[] floatValue32 = this.rotate(floatValue27, floatValue26, floatValue9, floatValue10, floatValue21, floatValue22);
            this.field12967.add(new RecoveredType348(floatValue29[0], floatValue29[1], floatValue30[0], floatValue30[1], floatValue31[0], floatValue31[1], floatValue32[0], floatValue32[1], value24.field7662(), value24.field7663(), value24.field7664(), value24.field7665(), this.fadeColor(intValue4, floatValue29[0], flag11, flag12, floatValue13, floatValue14, floatValue15, floatValue16, floatValue17), this.fadeColor(intValue5, floatValue32[0], flag11, flag12, floatValue13, floatValue14, floatValue15, floatValue16, floatValue17), this.fadeColor(intValue6, floatValue31[0], flag11, flag12, floatValue13, floatValue14, floatValue15, floatValue16, floatValue17), this.fadeColor(intValue7, floatValue30[0], flag11, flag12, floatValue13, floatValue14, floatValue15, floatValue16, floatValue17)));
            this.include(floatValue29[0], floatValue29[1]);
            this.include(floatValue30[0], floatValue30[1]);
            this.include(floatValue31[0], floatValue31[1]);
            this.include(floatValue32[0], floatValue32[1]);
        }
    }

    private float[] rotate(float floatValue1_4, float floatValue2_4, float floatValue3_3, float floatValue4, float floatValue5, float floatValue6) {
        float floatValue7_2 = floatValue1_4 - floatValue3_3;
        float floatValue8_3 = floatValue2_4 - floatValue4;
        return new float[] { floatValue3_3 + floatValue7_2 * floatValue6 - floatValue8_3 * floatValue5, floatValue4 + floatValue7_2 * floatValue5 + floatValue8_3 * floatValue6 };
    }

    public TextureSetup textureSetup() {
        return this.field12964.getField4783();
    }

    RecoveredType203(Matrix3x2f value1, FontAtlasPage value2, ScreenRect value3, RenderPipeline value4) {
        this.field12968 = field12973;
        this.field12969 = field12974;
        this.field12970 = field12975;
        this.field12971 = field12976;
        this.field12963 = new Matrix3x2f(value1);
        this.field12964 = value2;
        this.field12965 = value3;
        this.field12966 = value4;
    }

    private int fadeColor(int intValue1, float floatValue2_5, boolean flag3, boolean flag4, float floatValue5_2, float floatValue6_2, float floatValue7, float floatValue8_2, float floatValue9_2) {
        if ((flag3 || flag4) && !(floatValue7 <= 0.0F) && !(floatValue6_2 <= floatValue5_2) && (!(floatValue8_2 <= field12978) || !(floatValue9_2 <= field12979))) {
            float floatValue10_2 = 1.0F;
            if (flag3) {
                float floatValue11 = this.smoothstep(this.clamp((floatValue2_5 - floatValue5_2) / floatValue7, 0.0F, 1.0F));
                floatValue10_2 = Math.min(floatValue10_2, 1.0F - this.clamp(floatValue8_2, 0.0F, 1.0F) * (1.0F - floatValue11));
            }
            if (flag4) {
                float floatValue12 = this.smoothstep(this.clamp((floatValue6_2 - floatValue2_5) / floatValue7, 0.0F, 1.0F));
                floatValue10_2 = Math.min(floatValue10_2, 1.0F - this.clamp(floatValue9_2, 0.0F, 1.0F) * (1.0F - floatValue12));
            }
            int intValue13 = intValue1 >>> 24 & 0xFF;
            return Math.round(intValue13 * floatValue10_2) << 24 | intValue1 & field12980;
        } else {
            return intValue1;
        }
    }

    public void setupVertices(VertexConsumer value1_2) {
        for (RecoveredType348 value3_2 : this.field12967) {
            this.vertex(value1_2, value3_2.field17781(), value3_2.field17782(), value3_2.field17789(), value3_2.field17790(), value3_2.colorTopLeft());
            this.vertex(value1_2, value3_2.field17783(), value3_2.field17784(), value3_2.field17789(), value3_2.field17792(), value3_2.colorBottomLeft());
            this.vertex(value1_2, value3_2.field17785(), value3_2.field17786(), value3_2.field17791(), value3_2.field17792(), value3_2.colorBottomRight());
            this.vertex(value1_2, value3_2.field17787(), value3_2.field17788(), value3_2.field17791(), value3_2.field17790(), value3_2.colorTopRight());
        }
    }

    private void vertex(VertexConsumer value1_3, float floatValue2_6, float floatValue3_4, float floatValue4_2, float floatValue5_3, int intValue6_2) {
        value1_3.vertex(this.field12963, floatValue2_6, floatValue3_4).texture(floatValue4_2, floatValue5_3).color(intValue6_2);
    }
}
