package client.modules.misc;

import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.managers.ModuleManager;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import client.utils.RecoveredType267;
import client.utils.RecoveredType305;
import client.utils.RecoveredType323;
import client.utils.RecoveredType44;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType94;
import client.utils.RecoveredType95;
import client.utils.RecoveredType98;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;

@ModuleInfo(name = "WardenHelper", description = "Подсвечивает сундуки вардена и показывает их таймеры: отсчёт, «Активен», «Не активированный».", category = Category.MISC)
public final class WardenHelper extends Module {

    private static WardenHelper field5077;

    private static final Pattern field5078 = Pattern.compile(WardenHelper.field5118);

    private static final Pattern field5079 = Pattern.compile(WardenHelper.field5119);

    private final ConcurrentHashMap<BlockPos, Long> field5080 = new ConcurrentHashMap<>();

    private final RecoveredType98 field5081 = new RecoveredType98();

    private final EventListener<RecoveredType290> field5082 = value1 -> this.operation2044();

    private final EventListener<RecoveredType202> field5083 = value1_2 -> this.operation2045(value1_2);

    private final EventListener<RecoveredType277> field5084 = value1_3 -> this.operation2050(value1_3);

    private static final long field5085 = 250L;

    private static final double field5086 = 6400.0;

    private static final long field5087 = 1000L;

    private static final double field5088 = 3.0;

    private static final double field5089 = 4.0;

    private static final double field5090 = 3.0;

    private static final long field5091 = 60000L;

    private static final String field5092 = "%02d";

    private static final long field5093 = 1000L;

    private static final long field5094 = 60L;

    private static final String field5095 = "Активен";

    private static final String field5096 = "Активирован";

    private static final int field5097 = -43691;

    private static final int field5098 = -11141291;

    private static final double field5099 = 80.0;

    private static final double field5100 = 0.7;

    private static final double field5101 = 0.55F;

    private static final double field5102 = 0.008F;

    private static final float field5103 = 4.0F;

    private static final float field5104 = 4.0F;

    private static final float field5105 = 4.5F;

    private static final float field5106 = 4.0F;

    private static final float field5107 = 4.0F;

    private static final float field5108 = 9.0F;

    private static final float field5109 = 4.0F;

    private static final float field5110 = 2.45F;

    private static final float field5111 = 4.0F;

    private static final double field5112 = 80.0;

    private static final double field5113 = 0.0625;

    private static final double field5114 = 0.0625;

    private static final double field5115 = 0.0625;

    private static final float field5116 = 0.18F;

    private static final float field5117 = 0.55F;

    private static final String field5118 = "(?i)§[0-9a-fk-or]";

    private static final String field5119 = "(?:(\\d{1,2}):(\\d{2})|(\\d+)\\s*(?:сек|сек\\.|с|s)|(\\d+)\\s*(?:мин|мин\\.|m))";

    private String operation2042(long longValue1) {
        if (longValue1 > System.currentTimeMillis()) {
            return (longValue1 - System.currentTimeMillis()) / field5091 + ":" + String.format(field5092, (longValue1 - System.currentTimeMillis()) / field5093 % field5094);
        } else {
            return longValue1 > 0L ? field5095 : field5096;
        }
    }

    private void operation2044() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field5081.operation3610(field5085)) {
            this.field5081.operation3616();
            for (int index1 = DELUXE_CLIENT.player.getChunkPos().x - 6; index1 <= DELUXE_CLIENT.player.getChunkPos().x + 6; index1++) {
                for (int index2 = DELUXE_CLIENT.player.getChunkPos().z - 6; index2 <= DELUXE_CLIENT.player.getChunkPos().z + 6; index2++) {
                    if (DELUXE_CLIENT.world.isChunkLoaded(index1, index2)) {
                        for (BlockEntity entity4 : DELUXE_CLIENT.world.getChunk(index1, index2).getBlockEntities().values()) {
                            if (entity4 instanceof ChestBlockEntity && !(DELUXE_CLIENT.player.squaredDistanceTo(Vec3d.ofCenter(entity4.getPos())) > field5086)) {
                                int index5 = this.operation2047(entity4.getPos());
                                if (index5 >= 0) {
                                    this.field5080.put(entity4.getPos().toImmutable(), System.currentTimeMillis() + index5 * field5087);
                                } else {
                                    this.field5080.putIfAbsent(entity4.getPos().toImmutable(), 0L);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void operation2045(RecoveredType202 value1_4) {
        if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            for (Entry entry3 : this.field5080.entrySet()) {
                if (!(DELUXE_CLIENT.player.getEntityPos().distanceTo(Vec3d.ofCenter((Vec3i) entry3.getKey())) > field5099) && DELUXE_CLIENT.world.getBlockEntity((BlockPos) entry3.getKey()) instanceof ChestBlockEntity) {
                    Vec3d position4 = RecoveredType305.operation2806(Vec3d.ofCenter((Vec3i) entry3.getKey()).add(0.0, field5100, 0.0), value1_4.getField5233(), value1_4.getField5234());
                    if (position4 != null) {
                        RecoveredType44.operation1129((float) position4.x * RecoveredType70.operation3202() / RecoveredType70.operation3203(), (float) position4.y * RecoveredType70.operation3202() / RecoveredType70.operation3203(), (float) Math.max(field5101, 1.0 - DELUXE_CLIENT.player.getEntityPos().distanceTo(Vec3d.ofCenter((Vec3i) entry3.getKey())) * field5102));
                        RecoveredType94.operation3371((float) position4.x * RecoveredType70.operation3202() / RecoveredType70.operation3203() - (RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, this.operation2042((Long) entry3.getValue()), field5103) + field5104) / 2.0F, (float) position4.y * RecoveredType70.operation3202() / RecoveredType70.operation3203() - field5105, RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, this.operation2042((Long) entry3.getValue()), field5106) + field5107, field5108, 0.0F, RecoveredType323.operation2930(RecoveredType7.field394, 133));
                        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, this.operation2042((Long) entry3.getValue()), (float) position4.x * RecoveredType70.operation3202() / RecoveredType70.operation3203() - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, this.operation2042((Long) entry3.getValue()), field5109) / 2.0F, (float) position4.y * RecoveredType70.operation3202() / RecoveredType70.operation3203() - field5110, field5111, this.operation2048((Long) entry3.getValue()));
                        RecoveredType44.operation1134();
                    }
                }
            }
        }
    }

    private WardenHelper() {
        ModuleManager.unregister(this);
    }

    private int operation2047(BlockPos value1_5) {
        for (Entity entity3 : DELUXE_CLIENT.world.getOtherEntities(DELUXE_CLIENT.player, new Box(value1_5).expand(field5088, field5089, field5090), value0 -> value0 instanceof ArmorStandEntity entity1x && entity1x.hasCustomName() || value0 instanceof TextDisplayEntity)) {
            Matcher value4 = field5079.matcher(field5078.matcher((entity3 instanceof TextDisplayEntity entity5 ? entity5.getText() : entity3.getName()).getString()).replaceAll("").trim());
            if (value4.find()) {
                if (value4.group(1) != null) {
                    return Integer.parseInt(value4.group(1)) * 60 + Integer.parseInt(value4.group(2));
                }
                if (value4.group(3) != null) {
                    return Integer.parseInt(value4.group(3));
                }
                return Integer.parseInt(value4.group(4)) * 60;
            }
        }
        return -1;
    }

    private int operation2048(long longValue1_2) {
        return longValue1_2 > System.currentTimeMillis() ? field5097 : (longValue1_2 > 0L ? field5098 : -171);
    }

    private void operation2050(RecoveredType277 value1_6) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            for (Entry entry3_2 : this.field5080.entrySet()) {
                if (!(DELUXE_CLIENT.player.getEntityPos().distanceTo(Vec3d.ofCenter((Vec3i) entry3_2.getKey())) > field5112) && DELUXE_CLIENT.world.getBlockEntity((BlockPos) entry3_2.getKey()) instanceof ChestBlockEntity) {
                    Box value4_2 = new Box((BlockPos) entry3_2.getKey()).contract(field5113, field5114, field5115);
                    value1_6.getField16375().push();
                    value1_6.getField16375().translate(value4_2.minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value4_2.minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, value4_2.minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                    Matrix4f value5 = value1_6.getField16375().peek().getPositionMatrix();
                    VertexConsumer value6 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                    float[] floatValue7 = new float[] { 0.0F, (float) (value4_2.maxX - value4_2.minX) };
                    float[] floatValue8 = new float[] { 0.0F, (float) (value4_2.maxY - value4_2.minY) };
                    float[] floatValue9 = new float[] { 0.0F, (float) (value4_2.maxZ - value4_2.minZ) };
                    int[][] index10 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                    for (int[] index14 : index10) {
                        for (int index18 : index14) {
                            value6.vertex(value5, floatValue7[index18 >> 2], floatValue8[index18 >> 1 & 1], floatValue9[index18 & 1]).color(RecoveredType323.operation2922(this.operation2048((Long) entry3_2.getValue()), field5116));
                        }
                    }
                    VertexRendering.drawOutline(value1_6.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, value4_2.maxX - value4_2.minX, value4_2.maxY - value4_2.minY, value4_2.maxZ - value4_2.minZ)), 0.0, 0.0, 0.0, RecoveredType323.operation2922(this.operation2048((Long) entry3_2.getValue()), field5117), 1.0F);
                    DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                    value1_6.getField16375().pop();
                }
            }
        }
    }

    public static WardenHelper getInstance() {
        if (field5077 == null) {
            field5077 = new WardenHelper();
        }
        return field5077;
    }
}
