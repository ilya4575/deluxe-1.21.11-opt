package client.utils;

import client.DeluxeClient;
import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

public final class RecoveredType161 implements AutoCloseable {

    private static volatile RecoveredType161 field11443;

    public static final RenderPipeline field11444 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3891(RecoveredType161.field11452)).withVertexShader(operation3891(RecoveredType161.field11453)).withFragmentShader(operation3891(RecoveredType161.field11454)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType161.TEXT_SAMPLER0).withUniform(RecoveredType161.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType161.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).build();

    public static final RenderPipeline field11445 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3891(RecoveredType161.field11455)).withVertexShader(operation3891(RecoveredType161.field11456)).withFragmentShader(operation3891(RecoveredType161.field11457)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType161.TEXT_SAMPLER0_2).withUniform(RecoveredType161.TEXT_DYNAMICTRANSFORMS_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType161.TEXT_PROJECTION_2, UniformType.UNIFORM_BUFFER).build();

    private final RecoveredType341 field11446 = new RecoveredType341();

    private final Map<RecoveredType161.NestedType521, RecoveredType203> field11447 = new LinkedHashMap<>(64);

    private DrawContext field11448;

    private static final String field11449 = "[FontRenderer] Failed to layout glyph pattern: {}";

    private static final String field11450 = "[FontRenderer] Failed to submit text: {}";

    private static final int field11451 = -16777216;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String field11452 = "pipeline/text_atlas";

    private static final String field11453 = "core/text_atlas";

    private static final String field11454 = "core/text_atlas";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String field11455 = "pipeline/text_atlas_fade";

    private static final String field11456 = "core/text_atlas_fade";

    private static final String field11457 = "core/text_atlas_fade";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS_2 = "DynamicTransforms";

    private static final String TEXT_PROJECTION_2 = "Projection";

    private boolean operation3888(RecoveredType254 value1) {
        return operation3897(value1.colorTopLeft()) || operation3897(value1.colorTopRight()) || operation3897(value1.colorBottomRight()) || operation3897(value1.colorBottomLeft());
    }

    private static int operation3889(int intValue0) {
        return operation3897(intValue0) ? intValue0 | field11451 : intValue0;
    }

    private RecoveredType254 operation3890(RecoveredType254 value1_2) {
        return new RecoveredType254(value1_2.fontName(), value1_2.text(), value1_2.field16042(), value1_2.field16043(), value1_2.size(), operation3889(value1_2.colorTopLeft()), operation3889(value1_2.colorTopRight()), operation3889(value1_2.colorBottomRight()), operation3889(value1_2.colorBottomLeft()), value1_2.rotationDegrees(), value1_2.rotationOriginX(), value1_2.rotationOriginY(), value1_2.fadeLeft(), value1_2.fadeRight(), value1_2.fadeLeftX(), value1_2.fadeRightX(), value1_2.fadeWidth(), value1_2.fadeLeftStrength(), value1_2.fadeRightStrength(), value1_2.snapOrigin());
    }

    private static Identifier operation3891(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private void operation3892(DrawContext drawContext1, RecoveredType254 value2) {
        if (drawContext1 != null && value2 != null) {
            RecoveredType254 value3 = this.operation3888(value2) ? this.operation3890(value2) : value2;
            if (value3.visible()) {
                try {
                    FontRenderer value4 = this.field11446.operation3159(value3.fontName(), value3.size());
                    Matrix3x2f value5 = RecoveredType70.operation3204(drawContext1);
                    RecoveredType253 value6 = value4.operation2760(value3.text());
                    if (value6.operation2506()) {
                        return;
                    }
                    value4.operation2755();
                    GuiRenderState value7 = ((DrawContextAccessor) drawContext1).getGuiRenderState();
                    int intValue8 = ((RecoveredType182) value7).getLayerSerial();
                    RecoveredType161.NestedType524 value9 = RecoveredType161.NestedType524.operation3902(value5);
                    ScreenRect value10 = RecoveredType324.operation2920();
                    RenderPipeline value11 = value3.hasHorizontalFade() ? field11445 : field11444;
                    for (RecoveredType253.NestedType587 value13 : value6.getField7130()) {
                        if (!value13.glyphs().isEmpty()) {
                            RecoveredType161.NestedType521 value14 = new RecoveredType161.NestedType521(value7, intValue8, value13.page(), value9, value10, value11);
                            RecoveredType203 value15 = this.field11447.get(value14);
                            if (value15 == null) {
                                value15 = new RecoveredType203(value5, value13.page(), value10, value11);
                                this.field11447.put(value14, value15);
                                value7.addPreparedTextElement(value15);
                            }
                            value15.add(value13.glyphs(), value3.field16042(), value3.field16043(), value3.colorTopLeft(), value3.colorTopRight(), value3.colorBottomRight(), value3.colorBottomLeft(), value3.rotationDegrees(), value3.rotationOriginX(), value3.rotationOriginY(), value3.fadeLeft(), value3.fadeRight(), value3.fadeLeftX(), value3.fadeRightX(), value3.fadeWidth(), value3.fadeLeftStrength(), value3.fadeRightStrength(), value3.snapOrigin());
                        }
                    }
                } catch (RuntimeException exception16) {
                    DeluxeClient.logger().warn(field11450, value3.text(), exception16);
                }
            }
        }
    }

    public void operation3893() {
        this.field11448 = null;
        this.field11447.clear();
    }

    public RecoveredType161.NestedType522 operation3894(String text1, String text2, float floatValue3) {
        if (text2 != null && !text2.isEmpty() && !(floatValue3 <= 0.0F)) {
            try {
                FontRenderer value4_2 = this.field11446.operation3159(text1, floatValue3);
                RecoveredType253 value5_2 = value4_2.operation2760(text2);
                if (value5_2.operation2506()) {
                    return RecoveredType161.NestedType522.EMPTY;
                } else {
                    value4_2.operation2755();
                    ArrayList list6 = new ArrayList(value5_2.getField7130().size());
                    for (RecoveredType253.NestedType587 value8 : value5_2.getField7130()) {
                        ArrayList list9 = new ArrayList(value8.glyphs().size());
                        for (GlyphQuad value11_2 : value8.glyphs()) {
                            list9.add(new RecoveredType161.NestedType523(value11_2.field7658(), value11_2.field7659(), value11_2.field7660(), value11_2.field7661(), value11_2.field7662(), value11_2.field7663(), value11_2.field7664(), value11_2.field7665()));
                        }
                        list6.add(new RecoveredType161.NestedType520(value8.page().getField4783(), list9));
                    }
                    return new RecoveredType161.NestedType522(list6, value5_2.getField7131(), value5_2.getField7132());
                }
            } catch (RuntimeException exception12) {
                DeluxeClient.logger().warn(field11449, text2, exception12);
                return RecoveredType161.NestedType522.EMPTY;
            }
        } else {
            return RecoveredType161.NestedType522.EMPTY;
        }
    }

    public static void operation3895() {
        RecoveredType161 value0_2 = field11443;
        if (value0_2 != null) {
            value0_2.close();
            field11443 = null;
        }
    }

    public void operation3896(RecoveredType254 value1_3) {
        this.operation3892(this.field11448, value1_3);
    }

    private static boolean operation3897(int intValue0_2) {
        return false;
    }

    @Override
    public void close() {
        this.field11448 = null;
        this.field11447.clear();
        this.field11446.close();
    }

    public static RecoveredType161 operation3898() {
        RecoveredType161 value0_3 = field11443;
        if (value0_3 == null) {
            synchronized (RecoveredType161.class) {
                value0_3 = field11443;
                if (value0_3 == null) {
                    value0_3 = new RecoveredType161();
                    field11443 = value0_3;
                }
            }
        }
        return value0_3;
    }

    private RecoveredType161() {
    }

    public void operation3899(DrawContext drawContext1_2, RecoveredType254 value2_2) {
        this.operation3900(drawContext1_2);
        this.operation3896(value2_2);
        this.operation3893();
    }

    public void operation3900(DrawContext drawContext1_3) {
        if (this.field11448 != drawContext1_3) {
            this.field11447.clear();
            this.field11446.operation3156();
        }
        this.field11448 = drawContext1_3;
    }

    public float operation3901(String text1_2, String text2_2, float floatValue3_2) {
        return text2_2 != null && !text2_2.isEmpty() ? this.field11446.operation3159(text1_2, floatValue3_2).operation2766(text2_2) : 0.0F;
    }

    public record NestedType520(TextureSetup textureSetup, List<RecoveredType161.NestedType523> glyphs) {

        public NestedType520(TextureSetup textureSetup, List<RecoveredType161.NestedType523> glyphs) {
            glyphs = List.copyOf(glyphs);
            this.textureSetup = textureSetup;
            this.glyphs = glyphs;
        }
    }

    private record NestedType521(GuiRenderState state, int layerSerial, FontAtlasPage page, RecoveredType161.NestedType524 pose, ScreenRect scissorArea, RenderPipeline pipeline) {
    }

    public record NestedType522(List<RecoveredType161.NestedType520> pages, float width, float height) {

        public static final RecoveredType161.NestedType522 EMPTY = new RecoveredType161.NestedType522(List.of(), 0.0F, 0.0F);

        public boolean empty() {
            return this.pages.isEmpty();
        }

        public NestedType522(List<RecoveredType161.NestedType520> pages, float width, float height) {
            pages = List.copyOf(pages);
            this.pages = pages;
            this.width = width;
            this.height = height;
        }
    }

    public record NestedType523(float field11458, float field11459, float field11460, float field11461, float field11462, float field11463, float field11464, float field11465) {
    }

    private record NestedType524(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType161.NestedType524 operation3902(Matrix3x2f value0) {
            return new RecoveredType161.NestedType524(value0.m00(), value0.m01(), value0.m10(), value0.m11(), value0.m20(), value0.m21());
        }
    }
}
