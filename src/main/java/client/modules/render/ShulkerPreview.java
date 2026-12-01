package client.modules.render;

import client.events.RecoveredType145;
import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.mixins.ContainerComponentAccessor;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.utils.EventListener;
import client.utils.RecoveredType305;
import client.utils.RecoveredType94;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.entity.data.DataTracker.SerializedEntry;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "ShulkerPreview", description = "Превью содержимого шалкера на земле и при наведении.", category = Category.RENDER)
public final class ShulkerPreview extends Module {

    private static ShulkerPreview field6538;

    private static final Identifier field6539 = Identifier.of(ShulkerPreview.TEXT_DELUXE, ShulkerPreview.field6585);

    public BooleanSetting field6540;

    public BooleanSetting field6541;

    public BooleanSetting field6542;

    private final HashMap<TypedEntityData<BlockEntityType<?>>, ArrayList<ItemStack>> field6543 = new HashMap<>();

    private final HashMap<Integer, ArrayList<ItemStack>> field6544 = new HashMap<>();

    private final HashMap<Integer, ArrayList<ItemStack>> field6545 = new HashMap<>();

    private final HashMap<Integer, ArrayList<ItemStack>> field6546 = new HashMap<>();

    private final HashMap<Integer, ArrayList<ItemStack>> field6547 = new HashMap<>();

    private final HashMap<Integer, Long> field6548 = new HashMap<>();

    private final HashMap<Integer, ArrayList<ItemStack>> field6549 = new HashMap<>();

    private ArrayList<ItemStack> field6550;

    private long field6551;

    private final EventListener<RecoveredType202> field6552 = value1 -> {
            if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.gameRenderer != null && (this.field6540.isValueRestored1601() || this.field6542.isValueRestored1601())) {
            for (Entity entity3 : DELUXE_CLIENT.world.getEntities()) {
                if (entity3 instanceof ItemEntity entity4 && !entity4.getStack().isEmpty()) {
                    if (this.field6542.isValueRestored1601() && entity4.getStack().getItem() instanceof BundleItem && !this.operation2407(entity4).isEmpty()) {
                        Vec3d position7 = RecoveredType305.operation2806(entity4.getLerpedPos(value1.getField5232()).add(0.0, field6577, 0.0), DELUXE_CLIENT.getWindow().getScaledWidth(), DELUXE_CLIENT.getWindow().getScaledHeight());
                        if (position7 != null) {
                            this.operation2397(value1.getField5231(), (float) position7.x, (float) position7.y - Tags.getInstance().operation511((float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(entity4.getLerpedPos(value1.getField5232()))) - 2.0F, Math.max(field6578, field6579 - (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(entity4.getLerpedPos(value1.getField5232())) * field6580) / DELUXE_CLIENT.getWindow().getScaleFactor(), this.operation2407(entity4));
                        }
                        RecoveredType94.operation3314(value1.getField5231());
                    } else if (this.field6540.isValueRestored1601() && Block.getBlockFromItem(entity4.getStack().getItem()) instanceof ShulkerBoxBlock value5) {
                        Vec3d position8 = RecoveredType305.operation2806(entity4.getLerpedPos(value1.getField5232()).add(0.0, field6581, 0.0), DELUXE_CLIENT.getWindow().getScaledWidth(), DELUXE_CLIENT.getWindow().getScaledHeight());
                        if (position8 != null) {
                            this.operation2400(value1.getField5231(), (float) position8.x, (float) position8.y - Tags.getInstance().operation511((float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(entity4.getLerpedPos(value1.getField5232()))) - 2.0F, Math.max(field6582, field6583 - (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(entity4.getLerpedPos(value1.getField5232())) * field6584) / DELUXE_CLIENT.getWindow().getScaleFactor(), this.operation2404(entity4.getStack()), this.operation2403(value5));
                        }
                        RecoveredType94.operation3314(value1.getField5231());
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field6553 = value1_2 -> {
        if (DELUXE_CLIENT.player != null) {
            for (int index2 = 0; index2 < 36; index2++) {
                ItemStack itemStack3 = DELUXE_CLIENT.player.getInventory().getStack(index2);
                boolean flag4 = !itemStack3.isEmpty() && itemStack3.getItem() instanceof BundleItem && itemStack3.get(DataComponentTypes.BUNDLE_CONTENTS) != null && !((BundleContentsComponent) itemStack3.get(DataComponentTypes.BUNDLE_CONTENTS)).isEmpty();
                if (!flag4) {
                    if (this.field6549.containsKey(index2)) {
                        this.field6550 = this.field6549.remove(index2);
                        this.field6551 = System.currentTimeMillis();
                    }
                } else {
                    ArrayList list5_3 = this.field6549.get(index2);
                    if (list5_3 == null || list5_3.size() != ((BundleContentsComponent) itemStack3.get(DataComponentTypes.BUNDLE_CONTENTS)).size()) {
                        ArrayList list6 = new ArrayList();
                        for (ItemStack itemStack8 : ((BundleContentsComponent) itemStack3.get(DataComponentTypes.BUNDLE_CONTENTS)).iterateCopy()) {
                            list6.add(itemStack8);
                        }
                        this.field6549.put(index2, list6);
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType145> field6554 = value1_3 -> {
        if (value1_3.operation1880()) {
            if (value1_3.getField4685() instanceof EntityEquipmentUpdateS2CPacket entity11) {
                for (Pair value15 : entity11.getEquipmentList()) {
                    if (value15.getFirst() == EquipmentSlot.MAINHAND || value15.getFirst() == EquipmentSlot.OFFHAND) {
                        int index16 = entity11.getEntityId() * 2 + (value15.getFirst() == EquipmentSlot.OFFHAND ? 1 : 0);
                        ItemStack itemStack18 = (ItemStack) value15.getSecond();
                        boolean flag19 = !itemStack18.isEmpty() && itemStack18.getItem() instanceof BundleItem && itemStack18.get(DataComponentTypes.BUNDLE_CONTENTS) != null && !((BundleContentsComponent) itemStack18.get(DataComponentTypes.BUNDLE_CONTENTS)).isEmpty();
                        if (flag19) {
                            if (this.field6546.size() >= 256) {
                                this.field6546.clear();
                            }
                            ArrayList list20 = new ArrayList();
                            for (ItemStack itemStack10 : ((BundleContentsComponent) itemStack18.get(DataComponentTypes.BUNDLE_CONTENTS)).iterateCopy()) {
                                list20.add(itemStack10);
                            }
                            this.field6546.put(index16, list20);
                        } else if (this.field6546.containsKey(index16)) {
                            if (this.field6547.size() >= 256) {
                                this.field6547.clear();
                                this.field6548.clear();
                            }
                            this.field6547.put(index16, this.field6546.remove(index16));
                            this.field6548.put(index16, System.currentTimeMillis());
                        }
                    }
                }
            } else if (value1_3.getField4685() instanceof EntityTrackerUpdateS2CPacket entity2) {
                for (SerializedEntry entry4 : entity2.trackedValues()) {
                    if (entry4.value() instanceof ItemStack itemStack5 && !itemStack5.isEmpty() && itemStack5.getItem() instanceof BundleItem) {
                        if (this.field6544.size() >= 256) {
                            this.field6544.clear();
                        }
                        if (this.field6550 != null && System.currentTimeMillis() - this.field6551 < field6576) {
                            this.field6544.put(entity2.id(), this.field6550);
                        } else {
                            if (this.field6545.size() >= 256) {
                                this.field6545.clear();
                            }
                            if (!this.field6545.containsKey(entity2.id()) && itemStack5.get(DataComponentTypes.BUNDLE_CONTENTS) != null && !((BundleContentsComponent) itemStack5.get(DataComponentTypes.BUNDLE_CONTENTS)).isEmpty()) {
                                ArrayList list17 = new ArrayList();
                                for (ItemStack itemStack8_2 : ((BundleContentsComponent) itemStack5.get(DataComponentTypes.BUNDLE_CONTENTS)).iterateCopy()) {
                                    list17.add(itemStack8_2);
                                }
                                this.field6545.put(entity2.id(), list17);
                            }
                        }
                    }
                }
            }
        }
    };

    private static final String field6555 = "На земле";

    private static final String field6556 = "Показывать содержимое шалкера, лежащего на земле.";

    private static final String field6557 = "При наведении";

    private static final String field6558 = "Показывать содержимое при наведении на шалкер в инвентаре.";

    private static final String field6559 = "Мешок на земле";

    private static final String field6560 = "Показывать содержимое мешка, лежащего на земле.";

    private static final float field6561 = 6.0F;

    private static final float field6562 = 0.75F;

    private static final int field6563 = -16777216;

    private static final int field6564 = -6660960;

    private static final float field6565 = -72.0F;

    private static final float field6566 = 18.0F;

    private static final float field6567 = -57.0F;

    private static final float field6568 = 18.0F;

    private static final float field6569 = 0.85F;

    private static final float field6570 = 0.85F;

    private static final int field6571 = 1347420415;

    private static final int field6572 = -267386864;

    private static final int field6573 = 1720421259;

    private static final double field6574 = 64.0;

    private static final long field6575 = 5000L;

    private static final long field6576 = 3000L;

    private static final double field6577 = 0.25;

    private static final float field6578 = 0.5F;

    private static final float field6579 = 1.1F;

    private static final float field6580 = 0.006F;

    private static final double field6581 = 0.25;

    private static final float field6582 = 0.5F;

    private static final float field6583 = 1.1F;

    private static final float field6584 = 0.006F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String field6585 = "textures/container/container.png";

    private void operation2397(DrawContext drawContext1, float floatValue2, float floatValue3, float floatValue4, ArrayList<ItemStack> list5) {
        int intValue6_2 = Math.max(2, (int) Math.ceil(Math.sqrt(list5.size() + 1.0)));
        int intValue7 = (int) Math.ceil((double) list5.size() / intValue6_2);
        int intValue8 = intValue6_2 * 18 + 8;
        int intValue9 = intValue7 * 18 + 8;
        drawContext1.getMatrices().pushMatrix();
        drawContext1.getMatrices().translate(floatValue2, floatValue3);
        drawContext1.getMatrices().scale(floatValue4, floatValue4);
        drawContext1.fill(-intValue8 / 2 - 1, -intValue9 - 1, intValue8 / 2 + 1, 1, field6571);
        drawContext1.fill(-intValue8 / 2, -intValue9, intValue8 / 2, 0, field6572);
        for (int index10 = 0; index10 < list5.size(); index10++) {
            if (!((ItemStack) list5.get(index10)).isEmpty()) {
                int index11 = -intValue8 / 2 + 4 + index10 % intValue6_2 * 18;
                int index12 = -intValue9 + 4 + index10 / intValue6_2 * 18;
                drawContext1.fill(index11, index12, index11 + 18, index12 + 18, field6573);
                drawContext1.drawItem((ItemStack) list5.get(index10), index11 + 1, index12 + 1);
                drawContext1.drawStackOverlay(DELUXE_CLIENT.textRenderer, (ItemStack) list5.get(index10), index11 + 1, index12 + 1);
            }
        }
        drawContext1.getMatrices().popMatrix();
    }

    private ArrayList<ItemStack> operation2398(ItemStack itemStack1) {
        DefaultedList<ItemStack> list2 = DefaultedList.ofSize(27, ItemStack.EMPTY);
        if (itemStack1.get(DataComponentTypes.CONTAINER) != null) {
            DefaultedList<ItemStack> list3 = ((ContainerComponentAccessor) (Object) itemStack1.get(DataComponentTypes.CONTAINER)).getItems();
            for (int index4 = 0; index4 < list3.size() && index4 < 27; index4++) {
                list2.set(index4, (ItemStack) list3.get(index4));
            }
        }
        if (list2.stream().allMatch(value0 -> value0.isEmpty()) && itemStack1.get(DataComponentTypes.BLOCK_ENTITY_DATA) != null) {
            ArrayList list6_2 = this.field6543.get(itemStack1.get(DataComponentTypes.BLOCK_ENTITY_DATA));
            if (list6_2 != null) {
                return list6_2;
            }
            ShulkerBoxBlockEntity entity7 = new ShulkerBoxBlockEntity(BlockPos.ORIGIN, Blocks.SHULKER_BOX.getDefaultState());
            if (((TypedEntityData) itemStack1.get(DataComponentTypes.BLOCK_ENTITY_DATA)).applyToBlockEntity(entity7, DELUXE_CLIENT.world.getRegistryManager())) {
                for (int index5 = 0; index5 < 27; index5++) {
                    list2.set(index5, entity7.getStack(index5));
                }
            }
            if (this.field6543.size() >= 256) {
                this.field6543.clear();
            }
            this.field6543.put((TypedEntityData<BlockEntityType<?>>) itemStack1.get(DataComponentTypes.BLOCK_ENTITY_DATA), new ArrayList<>(list2));
        }
        return new ArrayList<>(list2);
    }

    public static ShulkerPreview getInstance() {
        if (field6538 == null) {
            field6538 = new ShulkerPreview();
        }
        return field6538;
    }

    private void operation2400(DrawContext drawContext1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, ArrayList<ItemStack> list5_2, int intValue6) {
        drawContext1_2.getMatrices().pushMatrix();
        drawContext1_2.getMatrices().translate(floatValue2_2, floatValue3_2);
        drawContext1_2.getMatrices().scale(floatValue4_2, floatValue4_2);
        drawContext1_2.drawTexture(RenderPipelines.GUI_TEXTURED, field6539, -88, -73, 0.0F, 0.0F, 176, 67, 176, 67, intValue6);
        for (int index7 = 0; index7 < Math.min(list5_2.size(), 27); index7++) {
            if (!((ItemStack) list5_2.get(index7)).isEmpty()) {
                drawContext1_2.getMatrices().pushMatrix();
                drawContext1_2.getMatrices().translate(field6565 + index7 % 9 * field6566, field6567 + index7 / 9 * field6568);
                drawContext1_2.getMatrices().scale(field6569, field6570);
                drawContext1_2.drawItem((ItemStack) list5_2.get(index7), -8, -8);
                drawContext1_2.drawStackOverlay(DELUXE_CLIENT.textRenderer, (ItemStack) list5_2.get(index7), -8, -8);
                drawContext1_2.getMatrices().popMatrix();
            }
        }
        drawContext1_2.getMatrices().popMatrix();
    }

    public void operation2402(DrawContext drawContext1_3, ItemStack itemStack2, int intValue3, int intValue4) {
        if (this.isEnabled() && this.field6541.isValueRestored1601() && Block.getBlockFromItem(itemStack2.getItem()) instanceof ShulkerBoxBlock value5_2) {
            ArrayList<ItemStack> list7 = this.operation2404(itemStack2);
            if (list7.stream().anyMatch(value0_2 -> !value0_2.isEmpty())) {
                this.operation2400(drawContext1_3, intValue3, intValue4 - field6561, field6562, list7, this.operation2403(value5_2));
            }
        }
    }

    private int operation2403(ShulkerBoxBlock value1_4) {
        return value1_4.getColor() != null ? field6563 | value1_4.getColor().getEntityColor() : field6564;
    }

    private ArrayList<ItemStack> operation2404(ItemStack itemStack1_2) {
        return this.operation2398(itemStack1_2);
    }

    private ArrayList<ItemStack> operation2407(ItemEntity entity1) {
        ArrayList list2_2 = this.field6544.get(entity1.getId());
        if (list2_2 != null) {
            return list2_2;
        } else {
            int intValue3_2 = -1;
            double doubleValue4 = field6574;
            for (Integer value7 : this.field6547.keySet()) {
                if (System.currentTimeMillis() - this.field6548.getOrDefault(value7, 0L) <= field6575) {
                    Entity entity8 = DELUXE_CLIENT.world.getEntityById(value7 / 2);
                    if (entity8 != null && !(entity8.squaredDistanceTo(entity1) >= doubleValue4)) {
                        doubleValue4 = entity8.squaredDistanceTo(entity1);
                        intValue3_2 = value7;
                    }
                }
            }
            if (intValue3_2 != -1) {
                ArrayList list11 = this.field6547.remove(intValue3_2);
                this.field6548.remove(intValue3_2);
                this.field6544.put(entity1.getId(), list11);
                return list11;
            } else {
                ArrayList list10 = this.field6545.get(entity1.getId());
                if (list10 != null) {
                    return list10;
                } else {
                    ArrayList list12 = new ArrayList();
                    if (entity1.getStack().get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
                        for (ItemStack itemStack9 : ((BundleContentsComponent) entity1.getStack().get(DataComponentTypes.BUNDLE_CONTENTS)).iterate()) {
                            list12.add(itemStack9);
                        }
                    }
                    return list12;
                }
            }
        }
    }

    private ShulkerPreview() {
        this.field6540 = this.addSetting(new BooleanSetting(field6555, field6556, true));
        this.field6541 = this.addSetting(new BooleanSetting(field6557, field6558, true));
        this.field6542 = this.addSetting(new BooleanSetting(field6559, field6560, true));
    }
}
