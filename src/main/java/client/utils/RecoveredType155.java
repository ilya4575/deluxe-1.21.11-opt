package client.utils;

import client.DeluxeClient;
import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

public final class RecoveredType155 implements AutoCloseable {

    private static volatile RecoveredType155 field4930;

    private static final VertexFormat field4931 = VertexFormat.builder().add(RecoveredType155.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType155.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType155.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType155.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    private static final VertexFormat field4932 = VertexFormat.builder().add(RecoveredType155.TEXT_POSITION_2, VertexFormatElement.POSITION).add(RecoveredType155.TEXT_UV0_2, VertexFormatElement.UV0).add(RecoveredType155.TEXT_COLOR_2, VertexFormatElement.COLOR).add(RecoveredType155.TEXT_LINEWIDTH_2, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field4933 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1950(RecoveredType155.field4970)).withVertexShader(operation1950(RecoveredType155.field4971)).withFragmentShader(operation1950(RecoveredType155.field4972)).withVertexFormat(field4931, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType155.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType155.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withSampler(RecoveredType155.TEXT_SAMPLER0).build();

    public static final RenderPipeline field4934 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1950(RecoveredType155.field4973)).withVertexShader(operation1950(RecoveredType155.field4974)).withFragmentShader(operation1950(RecoveredType155.field4975)).withVertexFormat(field4932, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform(RecoveredType155.TEXT_DYNAMICTRANSFORMS_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType155.TEXT_PROJECTION_2, UniformType.UNIFORM_BUFFER).withSampler(RecoveredType155.TEXT_SAMPLER0_2).build();

    private final Map<RecoveredType155.NestedType513, RecoveredType206> field4935 = new LinkedHashMap<>(32);

    private final Map<RecoveredType155.NestedType514, RecoveredType49> field4936 = new LinkedHashMap<>(32);

    private final Map<Identifier, RecoveredType155.NestedType517> field4937 = new HashMap<>();

    private final FontAtlas field4938 = new FontAtlas();

    private DrawContext field4939;

    private boolean field4940;

    private int field4941;

    private static final float[] field4942 = new float[0];

    private static final float field4943 = 1.0F;

    private static final float field4944 = 0.001F;

    private static final float field4945 = 20.0F;

    private static final String field4946 = "[MSDF] Failed to submit text: {}";

    private static final float field4947 = 4.0F;

    private static final float field4948 = 4.0F;

    private static final float field4949 = 0.001F;

    private static final float field4950 = 0.001F;

    private static final float field4951 = 0.001F;

    private static final float field4952 = 0.001F;

    private static final int field4953 = 16777215;

    private static final float field4954 = 0.5F;

    private static final float field4955 = 63.0F;

    private static final float field4956 = 255.0F;

    private static final float field4957 = 63.0F;

    private static final float field4958 = 255.0F;

    private static final float field4959 = 63.0F;

    private static final float field4960 = 255.0F;

    private static final float field4961 = 63.0F;

    private static final int field4962 = 262144;

    private static final float field4963 = 255.0F;

    private static final float field4964 = 3.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final float field4965 = 1.0E-4F;

    private static final float field4966 = 0.999F;

    private static final float field4967 = 0.001F;

    private static final int field4968 = 16777215;

    private static final int field4969 = 16777215;

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String TEXT_POSITION_2 = "Position";

    private static final String TEXT_UV0_2 = "UV0";

    private static final String TEXT_COLOR_2 = "Color";

    private static final String TEXT_LINEWIDTH_2 = "LineWidth";

    private static final String field4970 = "pipeline/msdf_text";

    private static final String field4971 = "core/msdf_text";

    private static final String field4972 = "core/msdf_text";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String field4973 = "pipeline/msdf_shimmer";

    private static final String field4974 = "core/msdf_shimmer";

    private static final String field4975 = "core/msdf_shimmer";

    private static final String TEXT_DYNAMICTRANSFORMS_2 = "DynamicTransforms";

    private static final String TEXT_PROJECTION_2 = "Projection";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    public void operation1932(DrawContext drawContext1) {
        if (this.field4939 != drawContext1) {
            this.field4935.clear();
            this.field4936.clear();
        }
        this.field4939 = drawContext1;
        this.field4938.operation580();
    }

    public static void operation1934() {
        RecoveredType155 value0_2 = field4930;
        if (value0_2 != null) {
            value0_2.close();
            field4930 = null;
        }
    }

    private void operation1935(DrawContext drawContext1_2, RecoveredType90 value2, boolean flag3, float floatValue4, float floatValue5, float floatValue6, float floatValue7) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            BitmapFont value8_2 = RecoveredType128.operation3683(value2.fontName());
            if (value8_2 != null) {
                try {
                    Matrix3x2f value9 = RecoveredType70.operation3204(drawContext1_2);
                    GuiRenderState value10 = ((DrawContextAccessor) drawContext1_2).getGuiRenderState();
                    int intValue11 = ((RecoveredType182) value10).getLayerSerial();
                    ScreenRect value12 = RecoveredType324.operation2920();
                    boolean flag13 = !flag3 && Math.abs(value2.rotationDegrees()) < field4944 && value2.size() <= field4945;
                    if (flag13 && !this.field4940 && FontAtlas.operation556(value9) && this.field4938.operation560(value8_2) && this.operation1940(value10, intValue11, value9, value12, value8_2, value2)) {
                        return;
                    }
                    TextureSetup set14 = this.operation1941(value8_2.getField10719());
                    if (set14 == null) {
                        return;
                    }
                    int intValue15 = flag3 ? operation1957(floatValue4, floatValue5, floatValue6, floatValue7) : 0;
                    RecoveredType155.NestedType513 value16 = new RecoveredType155.NestedType513(value10, intValue11, value8_2.getField10719(), RecoveredType155.NestedType515.operation1968(value9), value12, flag3, intValue15);
                    RecoveredType206 value17 = this.field4935.get(value16);
                    if (value17 == null) {
                        value17 = new RecoveredType206(value9, set14, value12, flag3, value8_2.getField10722());
                        this.field4935.put(value16, value17);
                        value10.addPreparedTextElement(value17);
                    }
                    this.operation1956(value17, value10, intValue11, value9, value12, value8_2, value2, flag3, intValue15);
                } catch (RuntimeException exception18) {
                    DeluxeClient.logger().warn(field4946, value2.text(), exception18);
                }
            }
        }
    }

    @Override
    public void close() {
        this.operation1961();
    }

    public static void operation1936() {
        RecoveredType155 value0_3 = field4930;
        if (value0_3 != null) {
            value0_3.operation1961();
        } else {
            RecoveredType128.operation3682();
        }
    }

    private static void operation1937(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7_2, RecoveredType155.NestedType516 value8) {
        if (!RecoveredType195.isField12860()) {
            value8.operation1967(floatValue0, floatValue1, floatValue2, floatValue3, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7_2, 1.0F, 1.0F);
        } else {
            float floatValue9_4 = RecoveredType195.getField12852();
            float floatValue10_4 = RecoveredType195.getField12853();
            float floatValue11_3 = floatValue9_4 + RecoveredType195.getField12854();
            float floatValue12_3 = floatValue10_4 + RecoveredType195.getField12855();
            if (!(floatValue0 >= floatValue11_3) && !(floatValue2 <= floatValue9_4) && !(floatValue1 >= floatValue12_3) && !(floatValue3 <= floatValue10_4) && !(floatValue2 <= floatValue0) && !(floatValue3 <= floatValue1)) {
                float floatValue13_2 = floatValue2 - floatValue0;
                float floatValue14_2 = floatValue3 - floatValue1;
                float floatValue15 = Math.max(floatValue0, floatValue9_4);
                float floatValue16 = Math.min(floatValue2, floatValue11_3);
                float floatValue17 = Math.max(floatValue1, floatValue10_4);
                float floatValue18 = Math.min(floatValue3, floatValue12_3);
                float floatValue19 = floatValue4_2 + (floatValue6_2 - floatValue4_2) * (floatValue15 - floatValue0) / floatValue13_2;
                float floatValue20 = floatValue4_2 + (floatValue6_2 - floatValue4_2) * (floatValue16 - floatValue0) / floatValue13_2;
                float floatValue21 = floatValue10_4 + 1.0F;
                float floatValue22 = floatValue12_3 - 1.0F;
                float[] floatValue23 = new float[] { floatValue17, Math.min(Math.max(floatValue21, floatValue17), floatValue18), Math.min(Math.max(floatValue22, floatValue17), floatValue18), floatValue18 };
                Arrays.sort(floatValue23);
                for (int index24 = 0; index24 < 3; index24++) {
                    float floatValue25 = floatValue23[index24];
                    float floatValue26 = floatValue23[index24 + 1];
                    if (!(floatValue26 - floatValue25 < field4965)) {
                        float floatValue27 = floatValue5_2 + (floatValue7_2 - floatValue5_2) * (floatValue25 - floatValue1) / floatValue14_2;
                        float floatValue28 = floatValue5_2 + (floatValue7_2 - floatValue5_2) * (floatValue26 - floatValue1) / floatValue14_2;
                        value8.operation1967(floatValue15, floatValue25, floatValue16, floatValue26, floatValue19, floatValue27, floatValue20, floatValue28, operation1965(floatValue25, floatValue10_4, floatValue12_3), operation1965(floatValue26, floatValue10_4, floatValue12_3));
                    }
                }
            }
        }
    }

    public static RecoveredType155 operation1938() {
        RecoveredType155 value0_4 = field4930;
        if (value0_4 == null) {
            synchronized (RecoveredType155.class) {
                value0_4 = field4930;
                if (value0_4 == null) {
                    value0_4 = new RecoveredType155();
                    field4930 = value0_4;
                }
            }
        }
        return value0_4;
    }

    private void operation1939(RecoveredType49 value1, RecoveredType90 value2_2, float floatValue3_2, float floatValue4_3, float floatValue5_3, float floatValue6_3, float floatValue7_3, float floatValue8, float floatValue9, float floatValue10, float floatValue11, float floatValue12) {
        int intValue13 = operation1947(this.operation1954(value2_2.colorTopLeft(), floatValue3_2, value2_2), floatValue11);
        int intValue14 = operation1947(this.operation1954(value2_2.colorTopRight(), floatValue5_3, value2_2), floatValue11);
        int intValue15_2 = operation1947(this.operation1954(value2_2.colorBottomRight(), floatValue5_3, value2_2), floatValue12);
        int intValue16 = operation1947(this.operation1954(value2_2.colorBottomLeft(), floatValue3_2, value2_2), floatValue12);
        if ((intValue13 | intValue14 | intValue15_2 | intValue16) >>> 24 != 0) {
            value1.add(floatValue3_2, floatValue4_3, floatValue5_3, floatValue6_3, floatValue7_3, floatValue8, floatValue9, floatValue10, intValue13, intValue14, intValue15_2, intValue16);
        }
    }

    private boolean operation1940(GuiRenderState value1_2, int intValue2, Matrix3x2f value3, ScreenRect value4, BitmapFont value5, RecoveredType90 value6) {
        float floatValue7_6 = value6.size();
        float floatValue8_4 = FontAtlas.operation551(floatValue7_6);
        float floatValue9_5 = RecoveredType70.operation3203();
        int intValue10 = RecoveredType70.operation3202();
        float floatValue11_4 = value3.m20() * intValue10;
        float floatValue12_4 = value3.m21() * intValue10;
        float floatValue13_3 = value6.field9855();
        float floatValue14_3 = floatValue13_3;
        int intValue15_3 = -1;
        String text16 = value6.text();
        int intValue17 = 0;
        while (intValue17 < text16.length()) {
            int intValue18 = text16.codePointAt(intValue17);
            intValue17 += Character.charCount(intValue18);
            if (intValue18 != 10) {
                boolean flag19 = !value5.operation3651(intValue18) && FontAtlas.operation555(intValue18);
                BitmapGlyph value20 = value5.operation3648(intValue18);
                if (intValue15_3 != -1) {
                    floatValue14_3 += value5.operation3644(intValue15_3, intValue18) * floatValue7_6;
                }
                if (value20.drawable() || flag19) {
                    float floatValue21_2 = floatValue14_3 * floatValue9_5 + floatValue11_4;
                    int intValue22 = Math.round((floatValue21_2 - (int) Math.floor(floatValue21_2)) * field4947);
                    if (intValue22 == 4) {
                        intValue22 = 0;
                    }
                    if (flag19 ? !this.field4938.operation574(intValue18, floatValue8_4, intValue22) : !this.field4938.operation566(value5, intValue18, value20, floatValue8_4, intValue22)) {
                        return false;
                    }
                }
                floatValue14_3 += (flag19 ? FontAtlas.operation583(intValue18) : value20.advance()) * floatValue7_6;
                intValue15_3 = intValue18;
            } else {
                floatValue14_3 = floatValue13_3;
                intValue15_3 = -1;
            }
        }
        float floatValue41 = value6.field9856() + value5.operation3649(floatValue7_6);
        float floatValue42 = value5.operation3643(floatValue7_6);
        RecoveredType155.NestedType515 value43 = RecoveredType155.NestedType515.operation1968(value3);
        float floatValue44 = floatValue13_3;
        float floatValue45 = Math.round(floatValue41 * floatValue9_5 + floatValue12_4);
        int intValue46 = 0;
        int intValue23 = -1;
        String text24 = value6.text();
        int intValue25 = 0;
        while (intValue25 < text24.length()) {
            int intValue26 = text24.codePointAt(intValue25);
            intValue25 += Character.charCount(intValue26);
            if (intValue26 == 10) {
                floatValue44 = floatValue13_3;
                floatValue45 = Math.round((floatValue41 + ++intValue46 * floatValue42) * floatValue9_5 + floatValue12_4);
                intValue23 = -1;
            } else {
                boolean flag27 = !value5.operation3651(intValue26) && FontAtlas.operation555(intValue26);
                BitmapGlyph value28 = value5.operation3648(intValue26);
                if (intValue23 != -1) {
                    floatValue44 += value5.operation3644(intValue23, intValue26) * floatValue7_6;
                }
                if (value28.drawable() || flag27) {
                    float floatValue29 = floatValue44 * floatValue9_5 + floatValue11_4;
                    int intValue30 = (int) Math.floor(floatValue29);
                    int intValue31 = Math.round((floatValue29 - intValue30) * field4948);
                    if (intValue31 == 4) {
                        intValue31 = 0;
                        intValue30++;
                    }
                    FontAtlas.NestedType449 value32 = flag27 ? this.field4938.operation554(intValue26, floatValue8_4, intValue31) : this.field4938.operation563(value5, intValue26, value28, floatValue8_4, intValue31);
                    if (value32.drawable()) {
                        float floatValue33 = intValue30;
                        float floatValue34 = (floatValue33 + value32.offsetX() - floatValue11_4) / floatValue9_5;
                        float floatValue35 = (floatValue45 - value32.offsetY() - floatValue12_4) / floatValue9_5;
                        float floatValue36 = floatValue34 + value32.width() / floatValue9_5;
                        float floatValue37 = floatValue35 + value32.height() / floatValue9_5;
                        RecoveredType155.NestedType514 value38 = new RecoveredType155.NestedType514(value1_2, intValue2, value32.page(), value43, value4);
                        RecoveredType49 value39 = this.field4936.get(value38);
                        if (value39 == null) {
                            value39 = new RecoveredType49(value3, value32.page().getField369(), value4);
                            this.field4936.put(value38, value39);
                            value1_2.addPreparedTextElement(value39);
                        }
                        RecoveredType49 value40 = value39;
                        if (!RecoveredType195.isField12860()) {
                            this.operation1939(value40, value6, floatValue34, floatValue35, floatValue36, floatValue37, value32.field362(), value32.field363(), value32.field364(), value32.field365(), 1.0F, 1.0F);
                        } else {
                            operation1937(floatValue34, floatValue35, floatValue36, floatValue37, value32.field362(), value32.field363(), value32.field364(), value32.field365(), (value3x, value4x, value5x, value6x, value7x, value8x, value9x, value10x, value11x, value12x) -> {
                                int intValue13x = operation1947(this.operation1954(value6.colorTopLeft(), value3x, value6), value11x);
                                int intValue14x = operation1947(this.operation1954(value6.colorTopRight(), value5x, value6), value11x);
                                int intValue15x = operation1947(this.operation1954(value6.colorBottomRight(), value5x, value6), value12x);
                                int intValue16x = operation1947(this.operation1954(value6.colorBottomLeft(), value3x, value6), value12x);
                                if ((intValue13x | intValue14x | intValue15x | intValue16x) >>> 24 != 0) {
                                    value40.add(value3x, value4x, value5x, value6x, value7x, value8x, value9x, value10x, intValue13x, intValue14x, intValue15x, intValue16x);
                                }
                            });
                        }
                    }
                }
                floatValue44 += (flag27 ? FontAtlas.operation583(intValue26) : value28.advance()) * floatValue7_6;
                intValue23 = intValue26;
            }
        }
        return true;
    }

    private TextureSetup operation1941(Identifier value1_3) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        if (client2 == null) {
            return null;
        } else {
            TextureManager value3_3 = client2.getTextureManager();
            if (value3_3 == null) {
                return null;
            } else {
                AbstractTexture value4_3 = value3_3.getTexture(value1_3);
                if (value4_3 != null && value4_3.getGlTextureView() != null) {
                    RecoveredType155.NestedType517 value5_3 = this.field4937.get(value1_3);
                    if (value5_3 != null && value5_3.texture() == value4_3) {
                        return value5_3.setup();
                    } else {
                        TextureSetup set6 = TextureSetup.of(value4_3.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                        this.field4937.put(value1_3, new RecoveredType155.NestedType517(value4_3, set6));
                        return set6;
                    }
                } else {
                    return null;
                }
            }
        }
    }

    public void operation1942(RecoveredType90 value1_4) {
        this.operation1935(this.field4939, value1_4, false, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    private float[] operation1943(BitmapFont value1_5, String text2, float floatValue3_3) {
        int intValue4 = 1;
        for (int index5 = 0; index5 < text2.length(); index5++) {
            if (text2.charAt(index5) == '\n') {
                intValue4++;
            }
        }
        float[] floatValue11_5 = new float[intValue4];
        int intValue6 = 0;
        int intValue7 = -1;
        int intValue8 = 0;
        while (intValue8 < text2.length()) {
            int intValue9_2 = text2.codePointAt(intValue8);
            intValue8 += Character.charCount(intValue9_2);
            if (intValue9_2 == 10) {
                floatValue11_5[intValue6] = Math.max(floatValue11_5[intValue6], 1.0F);
                intValue6++;
                intValue7 = -1;
            } else {
                BitmapGlyph value10_2 = value1_5.operation3648(intValue9_2);
                if (intValue7 != -1) {
                    floatValue11_5[intValue6] += value1_5.operation3644(intValue7, intValue9_2) * floatValue3_3;
                }
                floatValue11_5[intValue6] += (!value1_5.operation3651(intValue9_2) && FontAtlas.operation555(intValue9_2) ? FontAtlas.operation583(intValue9_2) : value10_2.advance()) * floatValue3_3;
                intValue7 = intValue9_2;
            }
        }
        for (int index12 = 0; index12 < floatValue11_5.length; index12++) {
            floatValue11_5[index12] = Math.max(floatValue11_5[index12], 1.0F);
        }
        return floatValue11_5;
    }

    public float[] operation1944(String text1, String text2_2, float floatValue3_4) {
        BitmapFont value4_4 = RecoveredType128.operation3683(text1);
        return value4_4 == null ? new float[] { 0.0F, 0.0F } : value4_4.operation3654(text2_2, floatValue3_4);
    }

    private static float operation1945(float floatValue0_2) {
        return Math.max(0.0F, Math.min(1.0F, floatValue0_2));
    }

    public float operation1946(String text1_2, String text2_3, float floatValue3_5) {
        BitmapFont value4_5 = RecoveredType128.operation3683(text1_2);
        return value4_5 == null ? 0.0F : value4_5.operation3652(text2_3, floatValue3_5);
    }

    private static int operation1947(int intValue0, float floatValue1_2) {
        if (floatValue1_2 >= field4966) {
            return intValue0;
        } else if (floatValue1_2 <= field4967) {
            return intValue0 & field4968;
        } else {
            int intValue2_3 = Math.round((intValue0 >>> 24 & 0xFF) * floatValue1_2);
            return intValue2_3 << 24 | intValue0 & field4969;
        }
    }

    private RecoveredType155() {
    }

    public void operation1949() {
        this.field4937.clear();
    }

    private static Identifier operation1950(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private static int operation1951(float floatValue0_3) {
        return Math.round(operation1945(floatValue0_3) * field4963);
    }

    public void operation1952() {
        this.field4938.operation568();
        this.field4939 = null;
        this.field4935.clear();
        this.field4936.clear();
    }

    private void operation1953(RecoveredType206 value1_6, RecoveredType90 value2_3, float floatValue3_6, float floatValue4_4, float floatValue5_4, float floatValue6_4, float floatValue7_4, float floatValue8_2, float floatValue9_2, float floatValue10_2, float floatValue11_2, float floatValue12_2, float floatValue13, float floatValue14) {
        int intValue15_4 = operation1947(this.operation1954(value2_3.colorTopLeft(), floatValue3_6, value2_3), floatValue11_2);
        int intValue16_2 = operation1947(this.operation1954(value2_3.colorTopRight(), floatValue5_4, value2_3), floatValue11_2);
        int intValue17_2 = operation1947(this.operation1954(value2_3.colorBottomRight(), floatValue5_4, value2_3), floatValue12_2);
        int intValue18_2 = operation1947(this.operation1954(value2_3.colorBottomLeft(), floatValue3_6, value2_3), floatValue12_2);
        if ((intValue15_4 | intValue16_2 | intValue17_2 | intValue18_2) >>> 24 != 0) {
            value1_6.addGlyph(floatValue3_6, floatValue4_4, floatValue5_4, floatValue6_4, floatValue7_4, floatValue8_2, floatValue9_2, floatValue10_2, intValue15_4, intValue16_2, intValue17_2, intValue18_2, floatValue13, floatValue14, 0.0F, 0.0F, 0.0F);
        }
    }

    private int operation1954(int intValue1, float floatValue2_2, RecoveredType90 value3_2) {
        if (!value3_2.hasHorizontalFade()) {
            return intValue1;
        } else {
            float floatValue4_7 = 1.0F;
            if (value3_2.fadeLeftStrength() > field4951) {
                float floatValue5_7 = operation1966(operation1945((floatValue2_2 - value3_2.fadeLeftX()) / value3_2.fadeWidth()));
                floatValue4_7 = Math.min(floatValue4_7, 1.0F - value3_2.fadeLeftStrength() * (1.0F - floatValue5_7));
            }
            if (value3_2.fadeRightStrength() > field4952) {
                float floatValue6_6 = operation1966(operation1945((value3_2.fadeRightX() - floatValue2_2) / value3_2.fadeWidth()));
                floatValue4_7 = Math.min(floatValue4_7, 1.0F - value3_2.fadeRightStrength() * (1.0F - floatValue6_6));
            }
            int intValue7_2 = intValue1 >>> 24 & 0xFF;
            return Math.round(intValue7_2 * floatValue4_7) << 24 | intValue1 & field4953;
        }
    }

    private static float operation1955(float floatValue0_4, int intValue1_2) {
        int intValue2_4 = Math.round(operation1945(floatValue0_4) * field4955);
        int intValue3_2 = Math.round((intValue1_2 >>> 16 & 0xFF) / field4956 * field4957);
        int intValue4_2 = Math.round((intValue1_2 >>> 8 & 0xFF) / field4958 * field4959);
        int intValue5 = Math.round((intValue1_2 & 0xFF) / field4960 * field4961);
        return intValue2_4 + intValue5 * 64 + intValue4_2 * 4096 + intValue3_2 * field4962;
    }

    private void operation1956(RecoveredType206 value1_7, GuiRenderState value2_4, int intValue3, Matrix3x2f value4_2, ScreenRect value5_2, BitmapFont value6_2, RecoveredType90 value7, boolean flag8, int intValue9) {
        float floatValue10_5 = value7.size();
        float floatValue11_6 = value7.field9855();
        float floatValue12_5 = value7.field9856() + value6_2.operation3649(floatValue10_5);
        float floatValue13_4 = value6_2.operation3643(floatValue10_5);
        float[] floatValue14_4 = flag8 ? this.operation1943(value6_2, value7.text(), floatValue10_5) : field4942;
        float floatValue15_2 = floatValue11_6;
        float floatValue16_2 = floatValue12_5;
        int intValue17_3 = 0;
        int intValue18_3 = -1;
        String text19 = value7.text();
        int intValue20 = 0;
        while (intValue20 < text19.length()) {
            int intValue21 = text19.codePointAt(intValue20);
            intValue20 += Character.charCount(intValue21);
            if (intValue21 == 10) {
                floatValue15_2 = floatValue11_6;
                floatValue16_2 += floatValue13_4;
                intValue17_3++;
                intValue18_3 = -1;
            } else {
                BitmapGlyph value22 = value6_2.operation3648(intValue21);
                if (intValue18_3 != -1) {
                    floatValue15_2 += value6_2.operation3644(intValue18_3, intValue21) * floatValue10_5;
                }
                if (!value6_2.operation3651(intValue21) && FontAtlas.operation555(intValue21)) {
                    if (!this.field4940 && !flag8 && Math.abs(value7.rotationDegrees()) < field4949) {
                        FontAtlas.NestedType449 value35 = this.field4938.operation554(intValue21, FontAtlas.operation551(floatValue10_5), 0);
                        if (value35.drawable()) {
                            float floatValue36_2 = floatValue15_2 + value35.offsetX() / RecoveredType70.operation3203();
                            float floatValue37_2 = floatValue16_2 - value35.offsetY() / RecoveredType70.operation3203();
                            RecoveredType155.NestedType514 value38_2 = new RecoveredType155.NestedType514(value2_4, intValue3, value35.page(), RecoveredType155.NestedType515.operation1968(value4_2), value5_2);
                            RecoveredType49 value39_2 = this.field4936.get(value38_2);
                            if (value39_2 == null) {
                                value39_2 = new RecoveredType49(value4_2, value35.page().getField369(), value5_2);
                                this.field4936.put(value38_2, value39_2);
                                value2_4.addPreparedTextElement(value39_2);
                            }
                            RecoveredType49 value40_2 = value39_2;
                            if (!RecoveredType195.isField12860()) {
                                this.operation1939(value40_2, value7, floatValue36_2, floatValue37_2, floatValue36_2 + value35.width() / RecoveredType70.operation3203(), floatValue37_2 + value35.height() / RecoveredType70.operation3203(), value35.field362(), value35.field363(), value35.field364(), value35.field365(), 1.0F, 1.0F);
                            } else {
                                operation1937(floatValue36_2, floatValue37_2, floatValue36_2 + value35.width() / RecoveredType70.operation3203(), floatValue37_2 + value35.height() / RecoveredType70.operation3203(), value35.field362(), value35.field363(), value35.field364(), value35.field365(), (value3x_2, value4x_2, value5x_2, value6x_2, value7x_2, value8x_2, value9x_2, value10x_2, value11x_2, value12x_2) -> {
                                    int intValue13x_2 = operation1947(this.operation1954(value7.colorTopLeft(), value3x_2, value7), value11x_2);
                                    int intValue14x_2 = operation1947(this.operation1954(value7.colorTopRight(), value5x_2, value7), value11x_2);
                                    int intValue15x_2 = operation1947(this.operation1954(value7.colorBottomRight(), value5x_2, value7), value12x_2);
                                    int intValue16x_2 = operation1947(this.operation1954(value7.colorBottomLeft(), value3x_2, value7), value12x_2);
                                    if ((intValue13x_2 | intValue14x_2 | intValue15x_2 | intValue16x_2) >>> 24 != 0) {
                                        value40_2.add(value3x_2, value4x_2, value5x_2, value6x_2, value7x_2, value8x_2, value9x_2, value10x_2, intValue13x_2, intValue14x_2, intValue15x_2, intValue16x_2);
                                    }
                                });
                            }
                        }
                    }
                    floatValue15_2 += FontAtlas.operation583(intValue21) * floatValue10_5;
                    intValue18_3 = intValue21;
                } else {
                    if (value22.drawable()) {
                        float floatValue23_2 = floatValue15_2 + value22.planeLeft() * floatValue10_5;
                        float floatValue24 = floatValue15_2 + value22.planeRight() * floatValue10_5;
                        float floatValue25_2 = floatValue16_2 - value22.planeTop() * floatValue10_5;
                        float floatValue26_2 = floatValue16_2 - value22.planeBottom() * floatValue10_5;
                        float floatValue27_2 = intValue17_3 < floatValue14_4.length ? floatValue14_4[intValue17_3] : 1.0F;
                        float floatValue28_2 = flag8 ? operation1945((floatValue23_2 - floatValue11_6) / floatValue27_2) : 0.0F;
                        float floatValue29_2 = flag8 ? operation1945((floatValue24 - floatValue11_6) / floatValue27_2) : 0.0F;
                        if (flag8) {
                            int intValue30_2 = value7.colorTopLeft();
                            floatValue28_2 = operation1955(floatValue28_2, intValue30_2);
                            floatValue29_2 = operation1955(floatValue29_2, intValue30_2);
                        }
                        boolean flag41 = Math.abs(value7.rotationDegrees()) >= field4950;
                        if (!flag8 && !flag41) {
                            float floatValue42_2 = floatValue28_2;
                            float floatValue43 = floatValue29_2;
                            if (!RecoveredType195.isField12860()) {
                                this.operation1953(value1_7, value7, floatValue23_2, floatValue25_2, floatValue24, floatValue26_2, value22.field14639(), value22.field14640(), value22.field14641(), value22.field14642(), 1.0F, 1.0F, floatValue42_2, floatValue43);
                            } else {
                                operation1937(floatValue23_2, floatValue25_2, floatValue24, floatValue26_2, value22.field14639(), value22.field14640(), value22.field14641(), value22.field14642(), (value5x_3, value6x_3, value7x_3, value8x_3, value9x_3, value10x_3, value11x_3, value12x_3, value13x, value14x) -> {
                                    int intValue15x_3 = operation1947(this.operation1954(value7.colorTopLeft(), value5x_3, value7), value13x);
                                    int intValue16x_3 = operation1947(this.operation1954(value7.colorTopRight(), value7x_3, value7), value13x);
                                    int intValue17x = operation1947(this.operation1954(value7.colorBottomRight(), value7x_3, value7), value14x);
                                    int intValue18x = operation1947(this.operation1954(value7.colorBottomLeft(), value5x_3, value7), value14x);
                                    if ((intValue15x_3 | intValue16x_3 | intValue17x | intValue18x) >>> 24 != 0) {
                                        value1_7.addGlyph(value5x_3, value6x_3, value7x_3, value8x_3, value9x_3, value10x_3, value11x_3, value12x_3, intValue15x_3, intValue16x_3, intValue17x, intValue18x, floatValue42_2, floatValue43, 0.0F, 0.0F, 0.0F);
                                    }
                                });
                            }
                        } else {
                            int intValue31_2 = flag8 ? intValue9 : RecoveredType195.operation4256(this.operation1954(value7.colorTopLeft(), floatValue23_2, value7), floatValue23_2, floatValue25_2);
                            int intValue32 = flag8 ? intValue9 : RecoveredType195.operation4256(this.operation1954(value7.colorTopRight(), floatValue24, value7), floatValue24, floatValue25_2);
                            int intValue33 = flag8 ? intValue9 : RecoveredType195.operation4256(this.operation1954(value7.colorBottomRight(), floatValue24, value7), floatValue24, floatValue26_2);
                            int intValue34 = flag8 ? intValue9 : RecoveredType195.operation4256(this.operation1954(value7.colorBottomLeft(), floatValue23_2, value7), floatValue23_2, floatValue26_2);
                            if (flag8 || (intValue31_2 | intValue32 | intValue33 | intValue34) >>> 24 != 0) {
                                value1_7.addGlyph(floatValue23_2, floatValue25_2, floatValue24, floatValue26_2, value22.field14639(), value22.field14640(), value22.field14641(), value22.field14642(), intValue31_2, intValue32, intValue33, intValue34, floatValue28_2, floatValue29_2, value7.rotationDegrees(), value7.rotationOriginX(), value7.rotationOriginY());
                            }
                        }
                    }
                    floatValue15_2 += value22.advance() * floatValue10_5;
                    intValue18_3 = intValue21;
                }
            }
        }
    }

    private static int operation1957(float floatValue0_5, float floatValue1_3, float floatValue2_3, float floatValue3_7) {
        int intValue4_3 = operation1951(floatValue3_7);
        int intValue5_2 = operation1951((floatValue0_5 + field4954) / 2.0F);
        int intValue6_2 = operation1951(floatValue1_3);
        int intValue7_3 = operation1951(floatValue2_3);
        return intValue4_3 << 24 | intValue5_2 << 16 | intValue6_2 << 8 | intValue7_3;
    }

    public void operation1958() {
        this.field4938.operation558();
    }

    public boolean operation1960() {
        String[] text1_4 = RecoveredType128.getField10847();
        if (this.field4941 >= text1_4.length) {
            return false;
        } else {
            BitmapFont value2_5 = RecoveredType128.operation3683(text1_4[this.field4941++]);
            if (value2_5 != null) {
                this.field4938.operation560(value2_5);
            }
            return true;
        }
    }

    private void operation1961() {
        this.field4941 = 0;
        this.field4939 = null;
        this.field4935.clear();
        this.field4936.clear();
        this.field4937.clear();
        this.field4938.operation578();
        RecoveredType128.operation3682();
    }

    public void operation1962(RecoveredType90 value1_8, float floatValue2_4, float floatValue3_8, float floatValue4_5, float floatValue5_5) {
        this.operation1935(this.field4939, value1_8, true, floatValue2_4, floatValue3_8, floatValue4_5, floatValue5_5);
    }

    public boolean operation1963(String text1_3, int intValue2_2) {
        BitmapFont value3_4 = RecoveredType128.operation3683(text1_3);
        return value3_4 != null && value3_4.operation3651(intValue2_2);
    }

    public void setField4940(boolean flag1) {
        this.field4940 = flag1;
    }

    private static float operation1965(float floatValue0_6, float floatValue1_4, float floatValue2_5) {
        float floatValue3_10 = Math.min((floatValue0_6 - floatValue1_4) / 1.0F, (floatValue2_5 - floatValue0_6) / 1.0F);
        return Math.max(0.0F, Math.min(1.0F, floatValue3_10));
    }

    private static float operation1966(float floatValue0_7) {
        return floatValue0_7 * floatValue0_7 * (field4964 - 2.0F * floatValue0_7);
    }

    private record NestedType513(GuiRenderState state, int layerSerial, Identifier atlas, RecoveredType155.NestedType515 pose, ScreenRect scissorArea, boolean shimmer, int shimmerParams) {
    }

    private record NestedType514(GuiRenderState state, int layerSerial, FontAtlas.NestedType450 page, RecoveredType155.NestedType515 pose, ScreenRect scissorArea) {
    }

    private record NestedType515(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType155.NestedType515 operation1968(Matrix3x2f value0) {
            return new RecoveredType155.NestedType515(value0.m00(), value0.m01(), value0.m10(), value0.m11(), value0.m20(), value0.m21());
        }
    }

    private interface NestedType516 {

        void operation1967(float floatValue1_5, float floatValue2_6, float floatValue3_9, float floatValue4_6, float floatValue5_6, float floatValue6_5, float floatValue7_5, float floatValue8_3, float floatValue9_3, float floatValue10_3);
    }

    private record NestedType517(AbstractTexture texture, TextureSetup setup) {
    }
}
