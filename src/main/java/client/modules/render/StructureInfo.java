package client.modules.render;

import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.mixins.BossBarHudAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import client.utils.RecoveredType166;
import client.utils.RecoveredType220;
import client.utils.RecoveredType243;
import client.utils.RecoveredType267;
import client.utils.RecoveredType292;
import client.utils.RecoveredType305;
import client.utils.RecoveredType323;
import client.utils.RecoveredType44;
import client.utils.RecoveredType63;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType86;
import client.utils.RecoveredType95;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.boss.BossBar.Color;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;

@ModuleInfo(name = "StructureInfo", description = "Определяет трапки и пласты.", category = Category.RENDER)
public final class StructureInfo extends Module {

    private static StructureInfo field13582;

    public RecoveredType311 field13583;

    private static final HashSet<Block> field13584 = new HashSet<>();

    private static final ItemStack field13585;

    private static final ItemStack field13586;

    private static final ItemStack field13587;

    private final ConcurrentHashMap<BlockPos, StructureInfo.NestedType573> field13588 = new ConcurrentHashMap<>();

    private final ConcurrentHashMap<BlockPos, Block> field13589 = new ConcurrentHashMap<>();

    private final HashSet<UUID> field13590 = new HashSet<>();

    private ClientWorld field13591;

    private final EventListener<RecoveredType145> field13592 = value1 -> {
        if (value1.operation1880() && DELUXE_CLIENT.world != null && DELUXE_CLIENT.player != null) {
            if (value1.getField4685() instanceof ChunkDeltaUpdateS2CPacket packet5) {
                if (this.field13583.operation5067(field13651)) {
                    DELUXE_CLIENT.execute(() -> packet5.visitUpdates((value1xx, value2x) -> {
                        if (!value2x.isAir() && field13584.contains(value2x.getBlock())) {
                            this.field13589.put(value1xx.toImmutable(), value2x.getBlock());
                        }
                    }));
                }
            } else if (value1.getField4685() instanceof BlockUpdateS2CPacket packet4) {
                if (this.field13583.operation5067(field13652)) {
                    if (!packet4.getState().isAir() && field13584.contains(packet4.getState().getBlock())) {
                        DELUXE_CLIENT.execute(() -> this.field13589.put(packet4.getPos().toImmutable(), packet4.getState().getBlock()));
                    }
                }
            } else if (value1.getField4685() instanceof PlaySoundS2CPacket packet2) {
                if (this.field13583.operation5067(TEXT_HOLYWORLD_3)) {
                    DELUXE_CLIENT.execute(() -> {
                        if (DELUXE_CLIENT.world != null && this.isEnabled()) {
                            BlockPos value2x_3 = new BlockPos((int) packet2.getX(), (int) packet2.getY(), (int) packet2.getZ());
                            String text3_3 = ((SoundEvent) packet2.getSound().value()).id().toString();
                            if (this.field13583.operation5067(TEXT_HOLYWORLD_4) && text3_3.contains(TEXT_BLOCK_BEACON_DEACTIVATE)) {
                                this.field13588.put(value2x_3, new StructureInfo.NestedType573(value2x_3, field13653, field13587, field13654, null, true));
                            }
                        }
                    });
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field13593 = value1_2 -> {
        this.field13588.entrySet().removeIf(value0 -> System.currentTimeMillis() - value0.getValue().field13665 > value0.getValue().field13666);
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            if (DELUXE_CLIENT.world != this.field13591) {
                this.field13591 = DELUXE_CLIENT.world;
                this.field13589.clear();
                this.field13588.clear();
                this.operation4395();
            }
            Map map2 = ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents();
            HashSet set3 = new HashSet();
            for (StructureInfo.NestedType573 value5 : this.field13588.values()) {
                if (value5.field13667 != null && this.operation4396(value5.field13667)) {
                    long timestamp6 = Math.max(0L, value5.field13666 - (System.currentTimeMillis() - value5.field13665));
                    MutableText value8 = Text.literal(value5.field13663 + " " + (timestamp6 >= field13636 ? timestamp6 / field13637 + "мин" : (timestamp6 + field13638) / field13639 + "с")).setStyle(Style.EMPTY.withColor(field13640).withBold(false));
                    ClientBossBar value9 = (ClientBossBar) map2.get(value5.field13669);
                    if (value9 == null) {
                        value9 = new ClientBossBar(value5.field13669, value8, (float) timestamp6 / (float) value5.field13666, Color.PURPLE, net.minecraft.entity.boss.BossBar.Style.PROGRESS, false, false, false);
                        map2.put(value5.field13669, value9);
                    }
                    value9.setName(value8);
                    value9.setPercent((float) timestamp6 / (float) value5.field13666);
                    set3.add(value5.field13669);
                    this.field13590.add(value5.field13669);
                }
            }
            this.field13590.removeIf(value2x_2 -> {
                if (set3.contains(value2x_2)) {
                    return false;
                } else {
                    map2.remove(value2x_2);
                    return true;
                }
            });
            if (!this.field13589.isEmpty()) {
                if (this.field13589.size() >= 2) {
                    HashSet set16 = new HashSet<>(this.field13589.values());
                    StructureInfo.NestedType574 value17 = null;
                    for (StructureInfo.NestedType574 value25 : StructureInfo.NestedType574.values()) {
                        if (value25.field13657.equals(set16)) {
                            value17 = value25;
                            break;
                        }
                    }
                    StructureInfo.NestedType572 value19 = null;
                    StructureInfo.NestedType572[] value20 = StructureInfo.NestedType572.values();
                    int intValue23 = value20.length;
                    int intValue26 = 0;
                    label115: {
                        StructureInfo.NestedType572 value10;
                        while (true) {
                            if (intValue26 >= intValue23) {
                                break label115;
                            }
                            value10 = value20[intValue26];
                            if (value10.field13659.equals(set16)) {
                                break;
                            }
                            if (!value10.field13660.isEmpty()) {
                                HashSet set11 = new HashSet<>(value10.field13659);
                                set11.addAll(value10.field13660);
                                if (set11.equals(set16)) {
                                    break;
                                }
                            }
                            intValue26++;
                        }
                        value19 = value10;
                    }
                    if (value17 != null || value19 != null) {
                        int intValue21 = field13641;
                        intValue23 = field13642;
                        intValue26 = field13643;
                        int intValue28 = field13644;
                        int intValue29 = field13645;
                        int intValue12 = field13646;
                        for (BlockPos value14 : this.field13589.keySet()) {
                            intValue21 = Math.min(intValue21, value14.getX());
                            intValue23 = Math.min(intValue23, value14.getY());
                            intValue26 = Math.min(intValue26, value14.getZ());
                            intValue28 = Math.max(intValue28, value14.getX() + 1);
                            intValue29 = Math.max(intValue29, value14.getY() + 1);
                            intValue12 = Math.max(intValue12, value14.getZ() + 1);
                        }
                        Box value30 = new Box(intValue21, intValue23, intValue26, intValue28, intValue29, intValue12);
                        BlockPos value31 = BlockPos.ofFloored(value30.getCenter());
                        boolean flag15 = DELUXE_CLIENT.getCurrentServerEntry() != null && DELUXE_CLIENT.getCurrentServerEntry().address.toLowerCase(Locale.ROOT).contains(TEXT_SPOOKY);
                        RecoveredType166.operation1914(value17 != null, value17 != null ? value17 == StructureInfo.NestedType574.DRAGON : value19 == StructureInfo.NestedType572.DRAGON);
                        if (value17 != null) {
                            this.field13588.put(value31, new StructureInfo.NestedType573(value31, value17.field13655, field13585, value17.field13656, value30, false));
                        } else {
                            this.field13588.put(value31, new StructureInfo.NestedType573(value31, value19.field13658, field13586, value19 == StructureInfo.NestedType572.DRAGON && flag15 ? field13647 : (value30.getLengthY() <= field13648 ? field13649 : field13650), value30, false));
                        }
                    }
                }
                this.field13589.clear();
            }
        } else {
            this.field13589.clear();
        }
    };

    private final EventListener<RecoveredType277> field13594 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.field13583.operation5067(TEXT_HOLYWORLD_2)) {
            for (StructureInfo.NestedType573 value3 : this.field13588.values()) {
                if (value3.field13668 && !(DELUXE_CLIENT.player.getEntityPos().distanceTo(Vec3d.ofCenter(value3.field13661)) > field13631) && RecoveredType305.operation2802(Vec3d.ofCenter(value3.field13661), 1.0F, 1.0F) != null) {
                    Box value4 = new Box(value3.field13661.up()).contract(0.0, field13632, 0.0).expand(field13633);
                    value1_3.getField16375().push();
                    value1_3.getField16375().translate(value4.minX - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, value4.minY - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, value4.minZ - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                    Matrix4f value5_2 = value1_3.getField16375().peek().getPositionMatrix();
                    VertexConsumer value6_2 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
                    float[] floatValue7 = new float[] { 0.0F, (float) (value4.maxX - value4.minX) };
                    float[] floatValue8 = new float[] { 0.0F, (float) (value4.maxY - value4.minY) };
                    float[] floatValue9 = new float[] { 0.0F, (float) (value4.maxZ - value4.minZ) };
                    int[][] index10 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
                    for (int[] index14 : index10) {
                        for (int index18 : index14) {
                            value6_2.vertex(value5_2, floatValue7[index18 >> 2], floatValue8[index18 >> 1 & 1], floatValue9[index18 & 1]).color(RecoveredType323.operation2922(RecoveredType7.field403, field13634));
                        }
                    }
                    VertexRendering.drawOutline(value1_3.getField16375(), DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, value4.maxX - value4.minX, value4.maxY - value4.minY, value4.maxZ - value4.minZ)), 0.0, 0.0, 0.0, RecoveredType323.operation2922(RecoveredType7.field403, field13635), 1.0F);
                    DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                    value1_3.getField16375().pop();
                }
            }
        }
    };

    private static final String field13595 = "Сервер";

    private static final String field13596 = "На каком сервере определять структуры.";

    private static final String field13597 = "FunTime/SpookyTime";

    private static final String field13598 = "FunTime/SpookyTime";

    private static final String TEXT_HOLYWORLD = "HolyWorld";

    private static final double field13599 = 100.0;

    private static final float field13600 = 0.01F;

    private static final double field13601 = 0.01F;

    private static final float field13602 = 0.3F;

    private static final float field13603 = 0.008F;

    private static final float field13604 = 0.7F;

    private static final float field13605 = 0.005F;

    private static final float field13606 = 0.85F;

    private static final float field13607 = 0.15F;

    private static final float field13608 = 220.0F;

    private static final float field13609 = 220.0F;

    private static final float field13610 = 3.0F;

    private static final long field13611 = 60000L;

    private static final long field13612 = 60000L;

    private static final long field13613 = 999L;

    private static final long field13614 = 1000L;

    private static final float field13615 = 13.0F;

    private static final float field13616 = 6.0F;

    private static final float field13617 = 6.0F;

    private static final float field13618 = 16.0F;

    private static final float field13619 = 3.0F;

    private static final float field13620 = 4.0F;

    private static final float field13621 = 4.5F;

    private static final float field13622 = 4.0F;

    private static final float field13623 = 2.5F;

    private static final float field13624 = 8.0F;

    private static final float field13625 = 3.5F;

    private static final float field13626 = 16.0F;

    private static final float field13627 = 6.0F;

    private static final float field13628 = 16.0F;

    private static final float field13629 = 3.0F;

    private static final float field13630 = 6.0F;

    private static final String TEXT_HOLYWORLD_2 = "HolyWorld";

    private static final double field13631 = 100.0;

    private static final double field13632 = 0.2;

    private static final double field13633 = 1.99;

    private static final float field13634 = 0.3529412F;

    private static final float field13635 = 0.55F;

    private static final long field13636 = 60000L;

    private static final long field13637 = 60000L;

    private static final long field13638 = 999L;

    private static final long field13639 = 1000L;

    private static final int field13640 = 16777215;

    private static final int field13641 = Integer.MAX_VALUE;

    private static final int field13642 = Integer.MAX_VALUE;

    private static final int field13643 = Integer.MAX_VALUE;

    private static final int field13644 = Integer.MIN_VALUE;

    private static final int field13645 = Integer.MIN_VALUE;

    private static final int field13646 = Integer.MIN_VALUE;

    private static final String TEXT_SPOOKY = "spooky";

    private static final long field13647 = 20000L;

    private static final double field13648 = 2.0;

    private static final long field13649 = 60000L;

    private static final long field13650 = 20000L;

    private static final String field13651 = "FunTime/SpookyTime";

    private static final String field13652 = "FunTime/SpookyTime";

    private static final String TEXT_HOLYWORLD_3 = "HolyWorld";

    private static final String TEXT_HOLYWORLD_4 = "HolyWorld";

    private static final String TEXT_BLOCK_BEACON_DEACTIVATE = "block.beacon.deactivate";

    private static final String field13653 = "Стан";

    private static final long field13654 = 15000L;

    private void operation4389(StructureInfo.NestedType573 value1_4, float floatValue2, float floatValue3) {
        long timestamp4 = Math.max(0L, value1_4.field13666 - (System.currentTimeMillis() - value1_4.field13665));
        String text6 = timestamp4 >= field13611 ? timestamp4 / field13612 + "мин" : (timestamp4 + field13613) / field13614 + "с";
        float floatValue7_2 = this.operation4391(value1_4) * (float) value1_4.field13670.operation4387();
        float floatValue8_2 = field13615;
        float floatValue9_2 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value1_4.field13663, field13616);
        float floatValue10 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text6, field13617);
        float floatValue11 = field13618 + floatValue9_2 + field13619 + floatValue10 + field13620;
        float floatValue12 = Math.round((floatValue2 - floatValue11 / 2.0F) * 2.0F) / 2.0F;
        float floatValue13 = Math.round((floatValue3 - floatValue8_2 / 2.0F) * 2.0F) / 2.0F;
        RecoveredType243.operation2437(floatValue12, floatValue13, floatValue11, floatValue8_2, floatValue7_2, field13621, RecoveredType292.NestedType603.LOW);
        RecoveredType86.operation1554(value1_4.field13664, floatValue12 + field13622, floatValue13 + field13623, field13624, RecoveredType63.noDecorations(floatValue7_2));
        float floatValue14 = floatValue13 + floatValue8_2 / 2.0F - field13625;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value1_4.field13663, floatValue12 + field13626, floatValue14, field13627, RecoveredType243.operation2427(floatValue7_2));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text6, floatValue12 + field13628 + floatValue9_2 + field13629, floatValue14, field13630, RecoveredType243.operation2429(floatValue7_2));
    }

    private float operation4391(StructureInfo.NestedType573 value1_5) {
        float floatValue2_2 = Math.min(Math.min(1.0F, (float) (System.currentTimeMillis() - value1_5.field13665) / field13608), Math.min(1.0F, (float) (value1_5.field13666 - (System.currentTimeMillis() - value1_5.field13665)) / field13609));
        return floatValue2_2 * floatValue2_2 * (field13610 - 2.0F * floatValue2_2);
    }

    static {
        for (StructureInfo.NestedType574 value3_2 : StructureInfo.NestedType574.values()) {
            field13584.addAll(value3_2.field13657);
        }
        for (StructureInfo.NestedType572 value7 : StructureInfo.NestedType572.values()) {
            field13584.addAll(value7.field13659);
            field13584.addAll(value7.field13660);
        }
        field13585 = Items.NETHERITE_SCRAP.getDefaultStack();
        field13586 = Items.DRIED_KELP.getDefaultStack();
        field13587 = Items.NETHER_STAR.getDefaultStack();
    }

    private StructureInfo() {
        this.field13583 = this.addSetting(new RecoveredType311(field13595, field13596, field13597, field13598, TEXT_HOLYWORLD));
    }

    private void operation4395() {
        if (DELUXE_CLIENT.inGameHud != null) {
            Map map1 = ((BossBarHudAccessor) DELUXE_CLIENT.inGameHud.getBossBarHud()).getEvents();
            for (UUID value3_3 : this.field13590) {
                map1.remove(value3_3);
            }
            this.field13590.clear();
        }
    }

    private boolean operation4396(Box value1_6) {
        return DELUXE_CLIENT.player.getX() >= value1_6.minX && DELUXE_CLIENT.player.getX() < value1_6.maxX && DELUXE_CLIENT.player.getZ() >= value1_6.minZ && DELUXE_CLIENT.player.getZ() < value1_6.maxZ && DELUXE_CLIENT.player.getY() >= value1_6.minY - 1.0 && DELUXE_CLIENT.player.getY() < value1_6.maxY + 1.0;
    }

    @Override
    protected void onDisable() {
        this.field13588.clear();
        this.field13589.clear();
        this.operation4395();
    }

    public void operation4400(RecoveredType202 value1_7) {
        if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            for (StructureInfo.NestedType573 value3_4 : this.field13588.values()) {
                if (!(DELUXE_CLIENT.player.getEntityPos().distanceTo(value3_4.field13662) > field13599) && !(this.operation4391(value3_4) < field13600)) {
                    value3_4.field13670.operation4384(value3_4.field13667 != null && this.operation4396(value3_4.field13667) ? 0.0 : 1.0);
                    if (!(this.operation4391(value3_4) * value3_4.field13670.operation4387() < field13601)) {
                        Vec3d position4 = RecoveredType305.operation2806(value3_4.field13662, value1_7.getField5233(), value1_7.getField5234());
                        if (position4 != null) {
                            float floatValue5 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(value3_4.field13662);
                            RecoveredType44.operation1129((float) position4.x * RecoveredType70.operation3202() / RecoveredType70.operation3203(), (float) position4.y * RecoveredType70.operation3202() / RecoveredType70.operation3203(), Math.max(field13602, 1.0F - floatValue5 * field13603) * Math.max(field13604, 1.0F - floatValue5 * field13605) * (field13606 + field13607 * this.operation4391(value3_4) * (float) value3_4.field13670.operation4387()));
                            this.operation4389(value3_4, (float) position4.x * RecoveredType70.operation3202() / RecoveredType70.operation3203(), (float) position4.y * RecoveredType70.operation3202() / RecoveredType70.operation3203());
                            RecoveredType44.operation1134();
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void onEnable() {
        this.field13588.clear();
        this.field13589.clear();
        this.operation4395();
    }

    public static StructureInfo getInstance() {
        if (field13582 == null) {
            field13582 = new StructureInfo();
        }
        return field13582;
    }

    private static enum NestedType572 {

        DEFAULT("Обычный", Set.of(Blocks.ANDESITE, Blocks.COBBLESTONE, Blocks.DEAD_TUBE_CORAL_BLOCK), Set.of()),
        DRAGON("Драконий", Set.of(Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.LODESTONE, Blocks.POLISHED_BASALT, Blocks.POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.SMOOTH_STONE), Set.of(Blocks.NETHERITE_BLOCK)),
        PEARL("Жемчужный", Set.of(Blocks.DARK_PRISMARINE, Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS), Set.of()),
        MYSTIC("Мистический", Set.of(Blocks.END_STONE_BRICKS, Blocks.PURPLE_STAINED_GLASS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR), Set.of()),
        GHOST("Призрачный", Set.of(Blocks.CHISELED_QUARTZ_BLOCK, Blocks.QUARTZ_PILLAR, Blocks.SMOOTH_QUARTZ, Blocks.WHITE_STAINED_GLASS), Set.of()),
        NIGHTMARISH("Кошмарный", Set.of(Blocks.BLACKSTONE, Blocks.BONE_BLOCK, Blocks.POLISHED_BASALT), Set.of()),
        SPOOKY("Зловещий", Set.of(Blocks.INFESTED_CRACKED_STONE_BRICKS, Blocks.INFESTED_MOSSY_STONE_BRICKS, Blocks.INFESTED_STONE_BRICKS, Blocks.LODESTONE), Set.of(Blocks.INFESTED_CHISELED_STONE_BRICKS)),
        LETHAL("Смертельный", Set.of(Blocks.CHISELED_NETHER_BRICKS, Blocks.MAGMA_BLOCK, Blocks.NETHER_BRICKS, Blocks.RED_NETHER_BRICKS), Set.of()),
        CRUEL("Жестокий", Set.of(Blocks.BLACKSTONE, Blocks.CRYING_OBSIDIAN, Blocks.GILDED_BLACKSTONE, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BLACKSTONE_BRICKS), Set.of()),
        ICY("Ледяной", Set.of(Blocks.ICE, Blocks.PACKED_ICE, Blocks.SNOW_BLOCK), Set.of()),
        INSIDIOUS("Коварный", Set.of(Blocks.CHISELED_NETHER_BRICKS, Blocks.NETHER_BRICKS, Blocks.NETHER_WART_BLOCK, Blocks.RED_NETHER_BRICKS), Set.of()),
        CURSED("Проклятый", Set.of(Blocks.BLACKSTONE, Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.CRYING_OBSIDIAN, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.RESPAWN_ANCHOR), Set.of()),
        EXCRUCIATING("Мучительный", Set.of(Blocks.BLACKSTONE, Blocks.COAL_BLOCK, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BLACKSTONE_BRICKS), Set.of()),
        ROYAL("Царский", Set.of(Blocks.DIORITE, Blocks.LIGHT_GRAY_STAINED_GLASS, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_DIORITE), Set.of(Blocks.GILDED_BLACKSTONE)),
        SINGULAR("Сингулярный", Set.of(Blocks.BLACK_CONCRETE, Blocks.COAL_BLOCK), Set.of()),
        UNVOIDABLE("Неизбежный", Set.of(Blocks.ANDESITE, Blocks.DEAD_TUBE_CORAL_BLOCK, Blocks.POLISHED_BASALT), Set.of());

        final String field13658;

        final Set<Block> field13659;

        final Set<Block> field13660;

        private NestedType572(String text3, Set<Block> set4, Set<Block> set5) {
            this.field13658 = text3 + " пласт";
            this.field13659 = set4;
            this.field13660 = set5;
        }
    }

    private static final class NestedType573 {

        final BlockPos field13661;

        final Vec3d field13662;

        final String field13663;

        final ItemStack field13664;

        final long field13665;

        final long field13666;

        final Box field13667;

        final boolean field13668;

        final UUID field13669;

        final RecoveredType220 field13670;

        private static final long field13671 = 220L;

        NestedType573(BlockPos value1_8, String text2, ItemStack itemStack3, long longValue4, Box value6, boolean flag7) {
            this.field13670 = new RecoveredType220(field13671).operation4386(1.0);
            this.field13661 = value1_8.toImmutable();
            this.field13662 = value6 == null ? Vec3d.ofCenter(value1_8) : value6.getCenter();
            this.field13663 = text2;
            this.field13664 = itemStack3;
            this.field13665 = System.currentTimeMillis();
            this.field13666 = longValue4;
            this.field13667 = value6;
            this.field13668 = flag7;
            this.field13669 = UUID.randomUUID();
        }
    }

    private static enum NestedType574 {

        DEFAULT("Обычная", 15000L, Set.of(Blocks.ANDESITE, Blocks.ANDESITE_STAIRS, Blocks.COBBLESTONE, Blocks.DEAD_TUBE_CORAL_BLOCK)),
        DRAGON("Драконья", 30000L, Set.of(Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.LODESTONE, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BASALT, Blocks.POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.RESPAWN_ANCHOR, Blocks.SMOOTH_STONE_SLAB)),
        PEARL("Жемчужная", 15000L, Set.of(Blocks.DARK_PRISMARINE, Blocks.DARK_PRISMARINE_SLAB, Blocks.DARK_PRISMARINE_STAIRS, Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS, Blocks.SEA_LANTERN)),
        MYSTIC("Мистическая", 15000L, Set.of(Blocks.END_STONE, Blocks.END_STONE_BRICK_WALL, Blocks.END_STONE_BRICKS, Blocks.PURPLE_STAINED_GLASS, Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR, Blocks.PURPUR_STAIRS)),
        GHOST("Призрачная", 15000L, Set.of(Blocks.CHISELED_QUARTZ_BLOCK, Blocks.DIORITE, Blocks.QUARTZ_PILLAR, Blocks.QUARTZ_STAIRS, Blocks.SEA_LANTERN, Blocks.SMOOTH_QUARTZ_SLAB, Blocks.WHITE_STAINED_GLASS)),
        NIGHTMARISH("Кошмарная", 15000L, Set.of(Blocks.BLACKSTONE, Blocks.BLACKSTONE_SLAB, Blocks.BONE_BLOCK, Blocks.CHISELED_QUARTZ_BLOCK, Blocks.POLISHED_BASALT)),
        SPOOKY("Зловещая", 15000L, Set.of(Blocks.INFESTED_CHISELED_STONE_BRICKS, Blocks.INFESTED_CRACKED_STONE_BRICKS, Blocks.INFESTED_MOSSY_STONE_BRICKS, Blocks.INFESTED_STONE_BRICKS, Blocks.LODESTONE, Blocks.STONE_BRICK_SLAB, Blocks.STONE_BRICK_STAIRS, Blocks.STONE_BRICK_WALL)),
        LETHAL("Смертельная", 15000L, Set.of(Blocks.CHISELED_NETHER_BRICKS, Blocks.MAGMA_BLOCK, Blocks.NETHER_BRICKS, Blocks.RED_NETHER_BRICK_STAIRS, Blocks.RED_NETHER_BRICK_WALL, Blocks.RED_NETHER_BRICKS)),
        CRUEL("Жестокая", 15000L, Set.of(Blocks.BLACKSTONE, Blocks.BLACKSTONE_SLAB, Blocks.CRYING_OBSIDIAN, Blocks.GILDED_BLACKSTONE, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICKS)),
        ICY("Ледяная", 15000L, Set.of(Blocks.ICE, Blocks.PACKED_ICE, Blocks.SNOW, Blocks.SNOW_BLOCK, Blocks.WHITE_CONCRETE)),
        INSIDIOUS("Коварная", 15000L, Set.of(Blocks.CHISELED_NETHER_BRICKS, Blocks.NETHER_BRICK_SLAB, Blocks.NETHER_BRICK_STAIRS, Blocks.NETHER_BRICKS, Blocks.NETHER_WART_BLOCK, Blocks.RED_NETHER_BRICK_STAIRS, Blocks.RED_NETHER_BRICKS)),
        CURSED("Проклятая", 15000L, Set.of(Blocks.BLACKSTONE, Blocks.BLACKSTONE_SLAB, Blocks.BLACKSTONE_STAIRS, Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Blocks.CRYING_OBSIDIAN, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.RESPAWN_ANCHOR)),
        EXCRUCIATING("Мучительная", 15000L, Set.of(Blocks.BLACK_CONCRETE, Blocks.BLACKSTONE, Blocks.BLACKSTONE_STAIRS, Blocks.COAL_BLOCK, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.POLISHED_BLACKSTONE_WALL)),
        ROYAL("Царская", 15000L, Set.of(Blocks.DIORITE, Blocks.DIORITE_STAIRS, Blocks.DIORITE_WALL, Blocks.GILDED_BLACKSTONE, Blocks.LIGHT_GRAY_STAINED_GLASS, Blocks.NETHERITE_BLOCK, Blocks.POLISHED_DIORITE, Blocks.POLISHED_DIORITE_SLAB)),
        SINGULAR("Сингулярная", 15000L, Set.of(Blocks.BLACK_CONCRETE, Blocks.BLACKSTONE_SLAB, Blocks.COAL_BLOCK)),
        UNVOIDABLE("Неизбежная", 15000L, Set.of(Blocks.ANDESITE, Blocks.ANDESITE_STAIRS, Blocks.DEAD_TUBE_CORAL_BLOCK, Blocks.POLISHED_BASALT));

        final String field13655;

        final long field13656;

        final Set<Block> field13657;

        private NestedType574(String text3_2, long longValue4_2, Set<Block> set6) {
            this.field13655 = text3_2 + " трапка";
            this.field13656 = longValue4_2;
            this.field13657 = set6;
        }
    }
}
