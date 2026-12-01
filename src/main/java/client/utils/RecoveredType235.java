package client.utils;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;

public final class RecoveredType235 {

    public static final RenderPipeline field15287 = operation4575(RecoveredType235.TEXT_ROUNDED_GUI, RecoveredType235.field15298, RecoveredType235.field15299, 0);

    public static final RenderPipeline field15288 = operation4575(RecoveredType235.TEXT_SHAPE_TEXTURE_GUI, RecoveredType235.field15300, RecoveredType235.field15301, 1);

    public static final RenderPipeline field15289 = operation4575(RecoveredType235.TEXT_SHAPE_TEXTURE_GUI_2D_BLUR, RecoveredType235.field15302, RecoveredType235.field15303, 1);

    public static final RenderPipeline field15290 = operation4575(RecoveredType235.TEXT_GLASS2, RecoveredType235.field15304, RecoveredType235.field15305, 2);

    public static final RenderPipeline field15291 = operation4575(RecoveredType235.TEXT_GLASS2_2D_BLUR, RecoveredType235.field15306, RecoveredType235.field15307, 2);

    public static final RenderPipeline field15292 = operation4575(RecoveredType235.TEXT_PIE_GUI, RecoveredType235.field15308, RecoveredType235.field15309, 0);

    public static final RenderPipeline field15293 = operation4575(RecoveredType235.TEXT_PIE_BLUR_GUI, RecoveredType235.field15310, RecoveredType235.field15311, 1);

    public static final RenderPipeline field15294 = operation4577(RecoveredType235.TEXT_SHAPE_BLUR_DOWN, RecoveredType235.field15312, false);

    public static final RenderPipeline field15295 = operation4577(RecoveredType235.TEXT_SHAPE_BLUR_UP, RecoveredType235.field15313, false);

    public static final RenderPipeline field15296 = operation4577(RecoveredType235.TEXT_SHAPE_CLAMP_COPY, RecoveredType235.field15314, true);

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String field15297 = "ui/shape2/pass";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_DELUXEBLURRECT = "DeluxeBlurRect";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_ROUNDED_GUI = "rounded_gui";

    private static final String field15298 = "ui/shape2/rounded";

    private static final String field15299 = "ui/shape2/rounded";

    private static final String TEXT_SHAPE_TEXTURE_GUI = "shape_texture_gui";

    private static final String field15300 = "ui/shape2/shape";

    private static final String field15301 = "ui/shape2/shape";

    private static final String TEXT_SHAPE_TEXTURE_GUI_2D_BLUR = "shape_texture_gui_2d_blur";

    private static final String field15302 = "ui/shape2/shape";

    private static final String field15303 = "ui/shape2/shape";

    private static final String TEXT_GLASS2 = "glass2";

    private static final String field15304 = "ui/shape2/glass";

    private static final String field15305 = "ui/shape2/glass";

    private static final String TEXT_GLASS2_2D_BLUR = "glass2_2d_blur";

    private static final String field15306 = "ui/shape2/glass";

    private static final String field15307 = "ui/shape2/glass";

    private static final String TEXT_PIE_GUI = "pie_gui";

    private static final String field15308 = "ui/shape2/pie";

    private static final String field15309 = "ui/shape2/pie";

    private static final String TEXT_PIE_BLUR_GUI = "pie_blur_gui";

    private static final String field15310 = "ui/shape2/pie";

    private static final String field15311 = "ui/shape2/pie_blur";

    private static final String TEXT_SHAPE_BLUR_DOWN = "shape_blur_down";

    private static final String field15312 = "ui/shape2/blur_down";

    private static final String TEXT_SHAPE_BLUR_UP = "shape_blur_up";

    private static final String field15313 = "ui/shape2/blur_up";

    private static final String TEXT_SHAPE_CLAMP_COPY = "shape_clamp_copy";

    private static final String field15314 = "ui/shape2/clamp_copy";

    private static Identifier operation4574(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private static RenderPipeline operation4575(String text0_2, String text1, String text2, int intValue3) {
        Builder value4 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4574("pipeline/" + text0_2)).withVertexShader(operation4574(text1)).withFragmentShader(operation4574(text2)).withUniform(TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withVertexFormat(RecoveredType316.field8036, DrawMode.QUADS);
        if (intValue3 >= 1) {
            value4.withSampler(TEXT_SAMPLER0);
        }
        if (intValue3 >= 2) {
            value4.withSampler(TEXT_SAMPLER1);
        }
        return value4.build();
    }

    public static boolean operation4576(RenderPipeline value0) {
        return value0 == field15289 || value0 == field15291;
    }

    private static RenderPipeline operation4577(String text0_3, String text1_2, boolean flag2) {
        Builder value3 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4574("pipeline/" + text0_3)).withVertexShader(operation4574(field15297)).withFragmentShader(operation4574(text1_2)).withSampler(TEXT_SAMPLER0_2).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withVertexFormat(RecoveredType316.field8037, DrawMode.QUADS);
        if (flag2) {
            value3.withUniform(TEXT_DELUXEBLURRECT, UniformType.UNIFORM_BUFFER);
        }
        return value3.build();
    }

    private RecoveredType235() {
    }
}
