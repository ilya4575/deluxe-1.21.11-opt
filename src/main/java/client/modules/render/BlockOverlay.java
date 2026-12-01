package client.modules.render;

import client.events.RecoveredType277;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.EventListener;
import client.utils.RecoveredType170;
import client.utils.RecoveredType230;
import client.utils.RecoveredType242;
import client.utils.RecoveredType323;
import client.utils.RecoveredType7;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;

@ModuleInfo(name = "BlockOverlay", description = "Выделяет грань блока под прицелом, видно сквозь блоки.", category = Category.RENDER)
public final class BlockOverlay extends Module {

    private static BlockOverlay field9775;

    public BooleanSetting field9776;

    public RecoveredType2 field9777;

    public RecoveredType2 field9778;

    public BooleanSetting field9779;

    public RecoveredType2 field9780;

    public BooleanSetting field9781;

    public ColorSetting field9782;

    private Box field9783;

    private float field9784;

    private long field9785;

    private final EventListener<RecoveredType277> field9786 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            float floatValue2 = Math.max(1.0F, Math.min((float) (System.currentTimeMillis() - this.field9785), field9813)) / field9814;
            this.field9785 = System.currentTimeMillis();
            Vec3d position3 = DELUXE_CLIENT.player.getCameraPosVec(value1.getField16376());
            BlockHitResult value4 = DELUXE_CLIENT.world.raycast(new RaycastContext(position3, position3.add(new RecoveredType230(RecoveredType230.operation4555(), RecoveredType230.operation4553()).operation4552().multiply(DELUXE_CLIENT.player.getBlockInteractionRange())), ShapeType.OUTLINE, FluidHandling.NONE, DELUXE_CLIENT.player));
            Box value5 = value4.getType() == Type.BLOCK && !DELUXE_CLIENT.world.getBlockState(value4.getBlockPos()).isAir() ? (DELUXE_CLIENT.world.getBlockState(value4.getBlockPos()).getOutlineShape(DELUXE_CLIENT.world, value4.getBlockPos()).isEmpty() ? new Box(value4.getBlockPos()).expand(field9815) : DELUXE_CLIENT.world.getBlockState(value4.getBlockPos()).getOutlineShape(DELUXE_CLIENT.world, value4.getBlockPos()).getBoundingBox().offset(value4.getBlockPos()).expand(field9816)) : null;
            if (value5 != null && this.operation3262(position3, value4.getPos())) {
                value5 = null;
            }
            if (value5 != null) {
                value5 = this.operation3255(value5, value4.getSide());
            }
            float floatValue6 = Math.min(1.0F, this.field9780.getValueRestored2128() * floatValue2);
            if (value5 != null) {
                this.field9783 = this.field9783 != null && !(this.field9784 < field9817) && this.field9779.isValueRestored1601() ? new Box(MathHelper.lerp(floatValue6, this.field9783.minX, value5.minX), MathHelper.lerp(floatValue6, this.field9783.minY, value5.minY), MathHelper.lerp(floatValue6, this.field9783.minZ, value5.minZ), MathHelper.lerp(floatValue6, this.field9783.maxX, value5.maxX), MathHelper.lerp(floatValue6, this.field9783.maxY, value5.maxY), MathHelper.lerp(floatValue6, this.field9783.maxZ, value5.maxZ)) : value5;
            }
            this.field9784 = MathHelper.clamp(this.field9784 + (value5 == null ? field9818 : field9819) * floatValue2, 0.0F, 1.0F);
            if (this.field9783 != null && !(this.field9784 < field9820)) {
                RecoveredType242.operation4672();
                value1.getField16375().push();
                value1.getField16375().translate(this.field9783.minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, this.field9783.minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, this.field9783.minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                Matrix4f value7 = value1.getField16375().peek().getPositionMatrix();
                if (this.field9776.isValueRestored1601() && this.field9777.getValueRestored2128() > field9821) {
                    VertexConsumer value8 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                    float[] floatValue9 = new float[] { 0.0F, (float) (this.field9783.maxX - this.field9783.minX) };
                    float[] floatValue10 = new float[] { 0.0F, (float) (this.field9783.maxY - this.field9783.minY) };
                    float[] floatValue11 = new float[] { 0.0F, (float) (this.field9783.maxZ - this.field9783.minZ) };
                    int[][] intValue12 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                    int intValue13 = floatValue9[1] < field9822 ? 0 : (floatValue10[1] < field9823 ? 1 : (floatValue11[1] < field9824 ? 2 : -1));
                    int intValue14 = RecoveredType323.operation2922(this.field9781.isValueRestored1601() ? this.field9782.getArgbRestored5027() : RecoveredType7.field403, this.field9777.getValueRestored2128() * this.field9784);
                    for (int index15 = 0; index15 < intValue12.length; index15++) {
                        if (intValue13 < 0 || index15 == intValue13 * 2) {
                            for (int index19 : intValue12[index15]) {
                                value8.vertex(value7, floatValue9[index19 >> 2], floatValue10[index19 >> 1 & 1], floatValue11[index19 & 1]).color(intValue14);
                            }
                        }
                    }
                }
                VertexRendering.drawOutline(value1.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, this.field9783.maxX - this.field9783.minX, this.field9783.maxY - this.field9783.minY, this.field9783.maxZ - this.field9783.minZ)), 0.0, 0.0, 0.0, RecoveredType323.operation2922(this.field9781.isValueRestored1601() ? this.field9782.getArgbRestored5027() : RecoveredType7.field403, this.field9784), this.field9778.getValueRestored2128());
                DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                value1.getField16375().pop();
            }
        }
    };

    private static final String field9787 = "Бокс";

    private static final String field9788 = "Заливка";

    private static final String field9789 = "Заливать грань цветом.";

    private static final String field9790 = "Прозрачность заливки";

    private static final String field9791 = "Насколько плотно залиты грани.";

    private static final double field9792 = 0.25;

    private static final double field9793 = 0.05;

    private static final String field9794 = "Толщина линии";

    private static final String field9795 = "Толщина линий оутлайна.";

    private static final double field9796 = 2.0;

    private static final double field9797 = 0.5;

    private static final double field9798 = 6.0;

    private static final double field9799 = 0.1;

    private static final String field9800 = "Анимация";

    private static final String field9801 = "Анимация";

    private static final String field9802 = "Бокс плавно переезжает по x, y, z на новый блок вместо мгновенного прыжка.";

    private static final String field9803 = "Скорость";

    private static final String field9804 = "Как быстро бокс догоняет новый блок.";

    private static final double field9805 = 0.35;

    private static final double field9806 = 0.05;

    private static final double field9807 = 0.05;

    private static final String field9808 = "Цвет";

    private static final String field9809 = "Свой цвет";

    private static final String field9810 = "Использовать свой цвет вместо ACCENT.";

    private static final String field9811 = "Цвет";

    private static final String field9812 = "Цвет бокса.";

    private static final float field9813 = 100.0F;

    private static final float field9814 = 16.666666F;

    private static final double field9815 = 0.002;

    private static final double field9816 = 0.002;

    private static final float field9817 = 0.003921569F;

    private static final float field9818 = -0.22F;

    private static final float field9819 = 0.22F;

    private static final float field9820 = 0.003921569F;

    private static final float field9821 = 0.001F;

    private static final float field9822 = 0.01F;

    private static final float field9823 = 0.01F;

    private static final float field9824 = 0.01F;

    private Box operation3255(Box value1_2, Direction value2) {
        return switch(value2) {
            case DOWN ->
                new Box(value1_2.minX, value1_2.minY, value1_2.minZ, value1_2.maxX, value1_2.minY, value1_2.maxZ);
            case UP ->
                new Box(value1_2.minX, value1_2.maxY, value1_2.minZ, value1_2.maxX, value1_2.maxY, value1_2.maxZ);
            case NORTH ->
                new Box(value1_2.minX, value1_2.minY, value1_2.minZ, value1_2.maxX, value1_2.maxY, value1_2.minZ);
            case SOUTH ->
                new Box(value1_2.minX, value1_2.minY, value1_2.maxZ, value1_2.maxX, value1_2.maxY, value1_2.maxZ);
            case WEST ->
                new Box(value1_2.minX, value1_2.minY, value1_2.minZ, value1_2.minX, value1_2.maxY, value1_2.maxZ);
            case EAST ->
                new Box(value1_2.maxX, value1_2.minY, value1_2.minZ, value1_2.maxX, value1_2.maxY, value1_2.maxZ);
            default ->
                throw new MatchException(null, null);
        };
    }

    public static BlockOverlay getInstance() {
        if (field9775 == null) {
            field9775 = new BlockOverlay();
        }
        return field9775;
    }

    @Override
    protected void onDisable() {
        this.field9783 = null;
        this.field9784 = 0.0F;
    }

    private BlockOverlay() {
        this.addSetting(new SeparatorSetting(field9787));
        this.field9776 = this.addSetting(new BooleanSetting(field9788, field9789, true));
        this.field9777 = this.addSetting(new RecoveredType2(field9790, field9791, field9792, 0.0, 1.0, field9793));
        this.field9778 = this.addSetting(new RecoveredType2(field9794, field9795, field9796, field9797, field9798, field9799));
        this.addSetting(new SeparatorSetting(field9800));
        this.field9779 = this.addSetting(new BooleanSetting(field9801, field9802, true));
        this.field9780 = this.addSetting(new RecoveredType2(field9803, field9804, field9805, field9806, 1.0, field9807));
        this.addSetting(new SeparatorSetting(field9808));
        this.field9781 = this.addSetting(new BooleanSetting(field9809, field9810, false));
        this.field9782 = this.addSetting(new ColorSetting(field9811, field9812));
        this.field9777.operation3277(() -> this.field9776.isValueRestored1601());
        this.field9780.operation3277(() -> this.field9779.isValueRestored1601());
        this.field9782.operation3277(() -> this.field9781.isValueRestored1601());
    }

    private boolean operation3262(Vec3d position1, Vec3d position2) {
        return RecoveredType170.operation3981(DELUXE_CLIENT.player, position1, position2, DELUXE_CLIENT.player.getBoundingBox().stretch(position2.subtract(position1)).expand(1.0, 1.0, 1.0), value0 -> !value0.isSpectator() && value0.canHit(), position1.distanceTo(position2)) != null;
    }
}
