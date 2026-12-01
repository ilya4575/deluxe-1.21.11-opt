package client.utils;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType164 {

    private static final long field4805 = 3000L;

    private static final Map<UUID, RecoveredType164.NestedType525> field4806 = new HashMap<>();

    private static ClientWorld field4807;

    private static final long field4808 = 3000L;

    private static final long field4809 = 50L;

    private RecoveredType164() {
    }

    public static Map<RecoveredType19, Long> operation1903(AbstractClientPlayerEntity player0) {
        RecoveredType164.NestedType525 value1_2 = field4806.get(player0.getUuid());
        return (Map<RecoveredType19, Long>) (value1_2 != null && value1_2.entityId() == player0.getId() ? value1_2.expiresAtMs() : Map.of());
    }

    public static void operation1904(RecoveredType19 value0, BlockPos value1) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        if (client2.world != null && RecoveredType19.operation725()) {
            operation1905(client2.world);
            Vec3d position3 = value1.toCenterPos();
            long timestamp4 = System.currentTimeMillis();
            for (AbstractClientPlayerEntity player7 : client2.world.getPlayers()) {
                if (player7.isAlive() && value0.operation719(RecoveredType19.operation724(player7.getBoundingBox(), position3)) > 0) {
                    RecoveredType164.NestedType525 value8 = field4806.get(player7.getUuid());
                    if (value8 == null || value8.entityId() != player7.getId()) {
                        value8 = new RecoveredType164.NestedType525(player7.getId(), new EnumMap<>(RecoveredType19.class), new EnumMap<>(RecoveredType19.class));
                        field4806.put(player7.getUuid(), value8);
                    }
                    value8.pendingUntilMs().put(value0, timestamp4 + field4808);
                }
            }
        }
    }

    public static void operation1905(ClientWorld value0_2) {
        if (value0_2 != field4807) {
            field4806.clear();
            field4807 = value0_2;
        }
        if (!field4806.isEmpty()) {
            long timestamp1 = System.currentTimeMillis();
            Iterator value3 = field4806.entrySet().iterator();
            while (value3.hasNext()) {
                Entry entry4 = (Entry) value3.next();
                PlayerEntity player5 = value0_2.getPlayerByUuid((UUID) entry4.getKey());
                RecoveredType164.NestedType525 value6 = (RecoveredType164.NestedType525) entry4.getValue();
                if (player5 != null && !player5.isRemoved() && !(player5.getHealth() <= 0.0F) && player5.getId() == value6.entityId()) {
                    for (RecoveredType19 value10 : RecoveredType19.values()) {
                        if (value6.pendingUntilMs().getOrDefault(value10, 0L) > timestamp1 || value6.expiresAtMs().containsKey(value10)) {
                            StatusEffectInstance value11 = value10.operation722(player5);
                            if (value11 == null) {
                                value6.expiresAtMs().remove(value10);
                            } else {
                                value6.pendingUntilMs().remove(value10);
                                value6.expiresAtMs().put(value10, timestamp1 + value11.getDuration() * field4809);
                            }
                        }
                    }
                    value6.pendingUntilMs().values().removeIf(value2 -> value2 <= timestamp1);
                    if (value6.pendingUntilMs().isEmpty() && value6.expiresAtMs().isEmpty()) {
                        value3.remove();
                    }
                } else {
                    value3.remove();
                }
            }
        }
    }

    private record NestedType525(int entityId, EnumMap<RecoveredType19, Long> pendingUntilMs, EnumMap<RecoveredType19, Long> expiresAtMs) {
    }
}
