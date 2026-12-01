package client.utils;

import client.modules.render.BlockEsp;
import client.modules.render.CustomWorld;
import client.modules.render.MotionBlur;
import client.modules.render.Particles;
import client.modules.render.ProjectilePrediction;
import client.modules.render.SkeletonEsp;
import client.modules.render.Torus;
import client.modules.render.TotemGhost;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RecoveredType222 {

    private static final Class<?>[] field6037 = new Class[] { RecoveredType256.class, RecoveredType20.class, RecoveredType136.class, RecoveredType115.class, RecoveredType150.class, RecoveredType259.class, RecoveredType93.class, RecoveredType96.class, RecoveredType141.class, RecoveredType131.class, RecoveredType198.class, RecoveredType248.class, RecoveredType84.class, RecoveredType187.class, RecoveredType287.class, RecoveredType169.class, RecoveredType50.class, RecoveredType258.class, RecoveredType125.class, RecoveredType153.class, RecoveredType320.class, RecoveredType113.class, RecoveredType279.class, RecoveredType155.class, RecoveredType161.class, RecoveredType185.class, RecoveredType235.class, RecoveredType308.class, RecoveredType45.class, RecoveredType221.class, RecoveredType75.class, MotionBlur.class, Particles.class, SkeletonEsp.class, BlockEsp.class, RecoveredType226.class, Torus.class, ProjectilePrediction.class, CustomWorld.class, TotemGhost.class, TargetScanFeatureRenderer.class, RecoveredType262.class, RecoveredType71.class, RecoveredType52.class };

    private static final Logger field6038 = LoggerFactory.getLogger(RecoveredType222.TEXT_DELUXE_PIPELINES);

    private static ArrayList<RenderPipeline> field6039;

    private static int field6040;

    private static boolean field6041;

    private static final String field6042 = "pipeline {} failed to compile";

    private static final String TEXT_DELUXE_PIPELINES = "deluxe-pipelines";

    public static void operation2193() {
        field6041 = true;
        field6039 = null;
        field6040 = 0;
    }

    private RecoveredType222() {
    }

    private static ArrayList<RenderPipeline> operation2194() {
        ArrayList list0 = new ArrayList(64);
        for (Class value4 : field6037) {
            try {
                for (Field value8 : value4.getDeclaredFields()) {
                    if (Modifier.isStatic(value8.getModifiers()) && RenderPipeline.class.isAssignableFrom(value8.getType())) {
                        value8.setAccessible(true);
                        RenderPipeline value9 = (RenderPipeline) value8.get(null);
                        if (value9 != null && !list0.contains(value9)) {
                            list0.add(value9);
                        }
                    }
                }
            } catch (Throwable exception10) {
            }
        }
        return list0;
    }

    public static boolean operation2195() {
        if (!field6041) {
            return false;
        } else {
            if (field6039 == null) {
                field6039 = operation2194();
            }
            if (field6040 >= field6039.size()) {
                return false;
            } else {
                RenderPipeline value0 = field6039.get(field6040++);
                try {
                    RenderSystem.getDevice().precompilePipeline(value0);
                } catch (Throwable exception2) {
                    field6038.error(field6042, value0.getLocation(), exception2);
                }
                return true;
            }
        }
    }
}
