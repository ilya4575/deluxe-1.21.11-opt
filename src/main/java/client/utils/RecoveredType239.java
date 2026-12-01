package client.utils;

import client.events.RecoveredType202;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType239 implements MinecraftAccess {

    private static RecoveredType239 field15906;

    private static final int field15907 = new Color(0, 0, 0, 120).getRGB();

    private static final int field15908 = new Color(200, 200, 200, 220).getRGB();

    private final LinkedHashMap<String, RecoveredType239.NestedType584> field15909 = new LinkedHashMap<>();

    private final HashMap<String, Float> field15910 = new HashMap<>();

    private final HashMap<String, RecoveredType239.NestedType583> field15911 = new HashMap<>();

    private long field15912 = System.currentTimeMillis();

    private long field15913;

    private boolean field15914 = true;

    private final EventListener<RecoveredType202> field15915 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !this.field15909.isEmpty()) {
            long timestamp2 = System.currentTimeMillis();
            if (this.field15914 || timestamp2 - this.field15913 >= field15921) {
                this.field15914 = false;
                this.field15913 = timestamp2;
                this.field15909.values().removeIf(value2x -> value2x.endAtMs() > 0L && timestamp2 - value2x.endAtMs() > field15963);
                this.field15910.keySet().retainAll(this.field15909.keySet());
                this.field15911.keySet().retainAll(this.field15909.keySet());
            }
            float floatValue4 = Math.min(1.0F, (float) (timestamp2 - this.field15912) / field15922);
            this.field15912 = timestamp2;
            RecoveredType44.setField2083(value1.getField5231());
            for (RecoveredType239.NestedType584 value6 : this.field15909.values()) {
                if (value6.dimensionPath().isEmpty() || value6.dimensionPath().equals(DELUXE_CLIENT.world.getRegistryKey().getValue().getPath())) {
                    Float value7 = this.field15910.get(value6.name());
                    float floatValue8 = value7 == null ? floatValue4 : Math.min(1.0F, value7 + floatValue4);
                    if (value7 == null || value7 < 1.0F) {
                        this.field15910.put(value6.name(), floatValue8);
                    }
                    Vec3d position9 = RecoveredType305.operation2806(value6.pos(), value1.getField5233(), value1.getField5234());
                    if (position9 != null) {
                        float floatValue10 = floatValue8 < field15923 ? 2.0F * floatValue8 * floatValue8 : 1.0F - (2.0F - 2.0F * floatValue8) * (2.0F - 2.0F * floatValue8) / 2.0F;
                        if (!(floatValue10 < field15924)) {
                            float floatValue11 = (float) DELUXE_CLIENT.player.getEntityPos().distanceTo(value6.pos());
                            float floatValue12 = (float) position9.x * (RecoveredType70.operation3202() / RecoveredType70.operation3203());
                            float floatValue13 = (float) position9.y * (RecoveredType70.operation3202() / RecoveredType70.operation3203());
                            RecoveredType44.operation1129(floatValue12, floatValue13, (float) Math.max(field15925, field15926 - floatValue11 / field15927) * floatValue10);
                            RecoveredType239.NestedType583 value14 = this.field15911.computeIfAbsent(value6.name(), value0 -> new RecoveredType239.NestedType583());
                            int index15 = Math.round(floatValue11 * field15928);
                            if (value14.field15964 != index15 || value14.field15965 == null) {
                                value14.field15964 = index15;
                                value14.field15965 = String.format(Locale.US, field15929, floatValue11);
                                value14.field15966 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value14.field15965, field15930);
                            }
                            if (value14.field15967 != value6.name()) {
                                value14.field15967 = value6.name();
                                value14.field15968 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value6.name(), field15931);
                            }
                            String text16 = value14.field15965;
                            float floatValue17 = value14.field15968;
                            float floatValue18 = value14.field15966;
                            float floatValue19 = field15932 + floatValue17 + field15933 + floatValue18 + field15934;
                            float floatValue20 = field15935;
                            float floatValue21 = Math.round((floatValue12 - floatValue19 / 2.0F) * 2.0F) / 2.0F;
                            float floatValue22 = Math.round((floatValue13 - floatValue20 / 2.0F) * 2.0F) / 2.0F;
                            RecoveredType243.operation2437(floatValue21, floatValue22, floatValue19, floatValue20, floatValue10, field15936, RecoveredType292.NestedType603.LOW);
                            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value6.name(), floatValue21 + field15937, floatValue22 + floatValue20 / 2.0F - field15938, field15939, RecoveredType243.operation2427(floatValue10));
                            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text16, floatValue21 + field15940 + floatValue17 + field15941, floatValue22 + floatValue20 / 2.0F - field15942, field15943, RecoveredType243.operation2429(floatValue10));
                            ArrayList list23 = value6.openAtMs() != 0L ? new ArrayList<>(value6.lines()) : value6.lines();
                            if (value6.openAtMs() != 0L) {
                                float floatValue24 = (float) (value6.openAtMs() - timestamp2) / field15944;
                                float floatValue25 = (float) (value6.endAtMs() - timestamp2) / field15945;
                                list23.add(floatValue24 > 0.0F ? "До начала: " + String.format(Locale.US, floatValue24 < field15946 ? field15947 : field15948, floatValue24) + "с" : (floatValue25 > 0.0F ? "До конца: " + String.format(Locale.US, floatValue25 < field15949 ? field15950 : field15951, floatValue25) + "с" : field15952));
                            }
                            if (!list23.isEmpty()) {
                                float floatValue30 = 0.0F;
                                for (String text26 : (Iterable<String>) (Iterable<?>) (list23)) {
                                    floatValue30 = Math.max(floatValue30, RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text26, field15953));
                                }
                                floatValue30 += field15954;
                                float floatValue33 = field15955 + list23.size() * field15956 + field15957;
                                float floatValue34 = Math.round((floatValue12 - floatValue30 / 2.0F) * 2.0F) / 2.0F;
                                float floatValue27 = floatValue22 + floatValue20 + 2.0F;
                                RecoveredType243.operation2437(floatValue34, floatValue27, floatValue30, floatValue33, floatValue10, field15958, RecoveredType292.NestedType603.LOW);
                                float floatValue28 = floatValue27 + field15959;
                                for (int index29 = 0; index29 < list23.size(); index29++) {
                                    RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, (String) list23.get(index29), floatValue12 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, (String) list23.get(index29), field15960) / 2.0F, floatValue28, field15961, value6.openAtMs() != 0L && index29 == list23.size() - 1 ? RecoveredType243.operation2427(floatValue10) : RecoveredType243.operation2429(floatValue10));
                                    floatValue28 += field15962;
                                }
                            }
                            RecoveredType44.operation1134();
                        }
                    }
                }
            }
        }
    };

    private static final double field15916 = 0.5;

    private static final double field15917 = 0.5;

    private static final double field15918 = 0.5;

    private static final long field15919 = 1000L;

    private static final long field15920 = 1000L;

    private static final long field15921 = 1000L;

    private static final float field15922 = 300.0F;

    private static final float field15923 = 0.5F;

    private static final float field15924 = 0.02F;

    private static final double field15925 = 0.6;

    private static final double field15926 = 1.2;

    private static final double field15927 = 150.0;

    private static final float field15928 = 10.0F;

    private static final String field15929 = "%.1fм";

    private static final float field15930 = 6.0F;

    private static final float field15931 = 6.0F;

    private static final float field15932 = 4.0F;

    private static final float field15933 = 3.0F;

    private static final float field15934 = 4.0F;

    private static final float field15935 = 13.0F;

    private static final float field15936 = 4.5F;

    private static final float field15937 = 4.0F;

    private static final float field15938 = 3.5F;

    private static final float field15939 = 6.0F;

    private static final float field15940 = 4.0F;

    private static final float field15941 = 3.0F;

    private static final float field15942 = 3.5F;

    private static final float field15943 = 6.0F;

    private static final float field15944 = 1000.0F;

    private static final float field15945 = 1000.0F;

    private static final float field15946 = 30.0F;

    private static final String field15947 = "%.1f";

    private static final String field15948 = "%.0f";

    private static final float field15949 = 30.0F;

    private static final String field15950 = "%.1f";

    private static final String field15951 = "%.0f";

    private static final String field15952 = "Конец ивента!";

    private static final float field15953 = 5.0F;

    private static final float field15954 = 8.0F;

    private static final float field15955 = 3.5F;

    private static final float field15956 = 6.5F;

    private static final float field15957 = 1.5F;

    private static final float field15958 = 4.5F;

    private static final float field15959 = 3.0F;

    private static final float field15960 = 5.0F;

    private static final float field15961 = 5.0F;

    private static final float field15962 = 6.5F;

    private static final long field15963 = 90000L;

    public int operation4662() {
        return this.field15909.size();
    }

    public void operation4664(String text1, int intValue2, int intValue3, int intValue4) {
        this.field15914 = true;
        this.field15909.put(text1, new RecoveredType239.NestedType584(text1, new Vec3d(intValue2 + field15916, intValue3 + field15917, intValue4 + field15918), new ArrayList<>(), 0L, 0L, ""));
    }

    public void operation4665(String text1_2, BlockPos value2, int intValue3_2, int intValue4_2, String... text5) {
        ArrayList list6 = new ArrayList();
        for (String text10 : text5) {
            if (text10 != null && !text10.isBlank()) {
                list6.add(text10.trim());
            }
        }
        this.field15914 = true;
        this.field15909.put(text1_2, new RecoveredType239.NestedType584(text1_2, value2.toCenterPos(), list6, System.currentTimeMillis() + intValue3_2 * field15919, System.currentTimeMillis() + (intValue3_2 + intValue4_2) * field15920, DELUXE_CLIENT.world == null ? "" : DELUXE_CLIENT.world.getRegistryKey().getValue().getPath()));
    }

    public ArrayList<String> operation4667() {
        return new ArrayList<>(this.field15909.keySet());
    }

    public boolean operation4668(String text1_3) {
        this.field15914 = true;
        return this.field15909.remove(text1_3) != null;
    }

    public void operation4669() {
        this.field15914 = true;
        this.field15909.clear();
    }

    public static RecoveredType239 getInstance() {
        if (field15906 == null) {
            field15906 = new RecoveredType239();
        }
        return field15906;
    }

    private static final class NestedType583 {

        int field15964;

        String field15965;

        float field15966;

        String field15967;

        float field15968;
    }

    public record NestedType584(String name, Vec3d pos, ArrayList<String> lines, long openAtMs, long endAtMs, String dimensionPath) {
    }
}
