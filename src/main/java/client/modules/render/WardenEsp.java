package client.modules.render;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import client.utils.RecoveredType305;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "WardenEsp", description = "Показывает таймер над сундуком вардена через стены.", category = Category.RENDER)
public final class WardenEsp extends Module {

    private static WardenEsp field2871;

    private static final Pattern field2872 = Pattern.compile(WardenEsp.field2897);

    private static final Pattern field2873 = Pattern.compile(WardenEsp.field2898);

    private static final int field2874 = 5;

    private static final int field2875 = 100;

    private final IntOpenHashSet field2876 = new IntOpenHashSet();

    private final IntOpenHashSet field2877 = new IntOpenHashSet();

    private final Int2IntOpenHashMap field2878 = new Int2IntOpenHashMap();

    private final HashMap<BlockPos, Long> field2879 = new HashMap<>();

    private final EventListener<RecoveredType145> field2880 = value1 -> {
        if (value1.operation1880() && value1.getField4685() instanceof PlaySoundS2CPacket packet2 && ((SoundEvent) packet2.getSound().value()).id().getPath().startsWith(TEXT_ENTITY_WARDEN)) {
            DELUXE_CLIENT.execute(() -> this.operation1212(new Vec3d(packet2.getX(), packet2.getY(), packet2.getZ())));
        }
    };

    private final EventListener<RecoveredType290> field2881 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            long timestamp2 = System.currentTimeMillis();
            this.field2879.entrySet().removeIf(value3 -> timestamp2 - value3.getValue() > field2896 || !(DELUXE_CLIENT.world.getBlockState(value3.getKey()).getBlock() instanceof ChestBlock) || this.operation1211(value3.getKey()));
            int intValue4 = DELUXE_CLIENT.player.age;
            this.field2877.clear();
            for (Entity entity6 : DELUXE_CLIENT.world.getEntities()) {
                if (this.operation1208(entity6) != null) {
                    int index7 = this.field2878.getOrDefault(entity6.getId(), field2894);
                    boolean flag8 = index7 != field2895 && intValue4 - index7 >= 0 && intValue4 - index7 < 5;
                    if (flag8 ? this.field2876.contains(entity6.getId()) : this.operation1207(entity6)) {
                        this.field2877.add(entity6.getId());
                    }
                    if (!flag8) {
                        this.field2878.put(entity6.getId(), intValue4);
                    }
                }
            }
            this.field2876.clear();
            this.field2876.addAll(this.field2877);
            if (intValue4 % 100 == 0) {
                this.field2878.values().removeIf(value1x -> intValue4 - value1x >= 100 || intValue4 - value1x < 0);
            }
        } else {
            this.field2876.clear();
            this.field2878.clear();
            this.field2879.clear();
        }
    };

    private static final double field2882 = 256.0;

    private static final double field2883 = 1.5;

    private static final String field2884 = "Не активирован";

    private static final int field2885 = 16733525;

    private static final double field2886 = 0.5;

    private static final double field2887 = 0.5;

    private static final float field2888 = 0.3F;

    private static final float field2889 = 0.008F;

    private static final int field2890 = 1073741824;

    private static final double field2891 = 1.5;

    private static final double field2892 = 4.0;

    private static final double field2893 = 1.5;

    private static final int field2894 = Integer.MIN_VALUE;

    private static final int field2895 = Integer.MIN_VALUE;

    private static final long field2896 = 30000L;

    private static final String TEXT_ENTITY_WARDEN = "entity.warden";

    private static final String field2897 = "(?:\\d{1,2}:\\d{2}|\\d+\\s*(?:сек|с|s|мин|m)\\b)";

    private static final String field2898 = "(?i)§[0-9a-fk-or]";

    private BlockPos operation1205(BlockPos value1_3) {
        for (int index2 = 0; index2 <= 4; index2++) {
            for (int index3 = -1; index3 <= 1; index3++) {
                for (int index4 = -1; index4 <= 1; index4++) {
                    BlockPos value5 = value1_3.add(index3, -index2, index4);
                    if (DELUXE_CLIENT.world.getBlockState(value5).getBlock() instanceof ChestBlock) {
                        return value5;
                    }
                }
            }
        }
        return null;
    }

    private boolean operation1207(Entity entity1) {
        BlockPos value2 = this.operation1205(entity1.getBlockPos());
        return value2 != null && this.operation1211(value2);
    }

    private Text operation1208(Entity entity1_2) {
        if (entity1_2 instanceof TextDisplayEntity entity3_2) {
            return entity3_2.getText();
        } else {
            return entity1_2 instanceof ArmorStandEntity entity2 && entity2.hasCustomName() ? entity2.getCustomName() : null;
        }
    }

    private WardenEsp() {
    }

    private void operation1210(DrawContext drawContext1, Vec3d position2, Text value3_2) {
        Vec3d position4 = RecoveredType305.operation2806(position2, drawContext1.getScaledWindowWidth(), drawContext1.getScaledWindowHeight());
        if (position4 != null) {
            float floatValue5 = Math.max(field2888, 1.0F - (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(position2) * field2889);
            List list6 = DELUXE_CLIENT.textRenderer.wrapLines(value3_2, 200);
            int intValue7 = 9 + 1;
            drawContext1.getMatrices().pushMatrix();
            drawContext1.getMatrices().translate((float) position4.x, (float) position4.y);
            drawContext1.getMatrices().scale(floatValue5, floatValue5);
            int intValue8 = -list6.size() * intValue7;
            for (int index9 = 0; index9 < list6.size(); index9++) {
                int index10 = DELUXE_CLIENT.textRenderer.getWidth((OrderedText) list6.get(index9));
                int index11 = intValue8 + index9 * intValue7;
                drawContext1.fill(-index10 / 2 - 1, index11 - 1, index10 / 2 + 1, index11 + intValue7 - 1, field2890);
                drawContext1.drawText(DELUXE_CLIENT.textRenderer, (OrderedText) list6.get(index9), -index10 / 2, index11, -1, false);
            }
            drawContext1.getMatrices().popMatrix();
        }
    }

    private boolean operation1211(BlockPos value1_4) {
        for (Entity entity3 : DELUXE_CLIENT.world.getOtherEntities(null, new Box(value1_4).expand(field2891, field2892, field2893))) {
            Text value4 = this.operation1208(entity3);
            if (value4 != null && entity3.getY() > value1_4.getY() && field2872.matcher(field2873.matcher(value4.getString()).replaceAll("")).find()) {
                return true;
            }
        }
        return false;
    }

    private void operation1212(Vec3d position1) {
        if (DELUXE_CLIENT.world != null) {
            ChunkPos value2_2 = new ChunkPos(BlockPos.ofFloored(position1));
            for (int index3_2 = value2_2.x - 1; index3_2 <= value2_2.x + 1; index3_2++) {
                for (int index4_2 = value2_2.z - 1; index4_2 <= value2_2.z + 1; index4_2++) {
                    if (DELUXE_CLIENT.world.isChunkLoaded(index3_2, index4_2)) {
                        for (BlockEntity entity6_2 : DELUXE_CLIENT.world.getChunk(index3_2, index4_2).getBlockEntities().values()) {
                            if (entity6_2 instanceof ChestBlockEntity && entity6_2.getPos().toCenterPos().squaredDistanceTo(position1) <= field2882 && !this.operation1211(entity6_2.getPos())) {
                                this.field2879.put(entity6_2.getPos().toImmutable(), System.currentTimeMillis());
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean operation1215(Entity entity1_3) {
        return this.isEnabled() && this.field2876.contains(entity1_3.getId());
    }

    public void operation1217(DrawContext drawContext1_2, float floatValue2) {
        if (this.isEnabled() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && (!this.field2876.isEmpty() || !this.field2879.isEmpty())) {
            for (BlockPos value4_2 : this.field2879.keySet()) {
                this.operation1210(drawContext1_2, Vec3d.ofBottomCenter(value4_2).add(0.0, field2883, 0.0), Text.literal(field2884).withColor(field2885));
            }
            IntIterator value7 = this.field2876.iterator();
            while (value7.hasNext()) {
                int intValue8_2 = (Integer) value7.next();
                Entity entity5 = DELUXE_CLIENT.world.getEntityById(intValue8_2);
                Text value6 = entity5 == null ? null : this.operation1208(entity5);
                if (value6 != null) {
                    this.operation1210(drawContext1_2, entity5.getLerpedPos(floatValue2).add(0.0, entity5 instanceof ArmorStandEntity ? entity5.getHeight() + field2886 : field2887, 0.0), value6);
                }
            }
            drawContext1_2.createNewRootLayer();
        }
    }

    @Override
    protected void onDisable() {
        this.field2876.clear();
        this.field2878.clear();
        this.field2879.clear();
    }

    public static WardenEsp getInstance() {
        if (field2871 == null) {
            field2871 = new WardenEsp();
        }
        return field2871;
    }
}
