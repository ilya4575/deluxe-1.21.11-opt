package client.utils;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Identifier;

public final class RecoveredType134 {

    private static final Set<String> field4416 = ConcurrentHashMap.newKeySet();

    private static final Map<String, Long> field4417 = new ConcurrentHashMap<>();

    private static final ExecutorService field4418 = Executors.newSingleThreadExecutor(value0 -> {
        Thread value1_2 = new Thread(value0, RecoveredType134.TEXT_DELUXE_COSMETIC_WARMUP);
        value1_2.setDaemon(true);
        value1_2.setPriority(1);
        return value1_2;
    });

    private static final String field4419 = "previews/atlas/index.json";

    private static final String TEXT_CATALOG_JSON = "catalog.json";

    private static final long field4420 = 30000L;

    private static final String TEXT_DELUXE_COSMETIC_WARMUP = "deluxe-cosmetic-warmup";

    public static void operation1794() {
        for (RecoveredType34 value3 : RecoveredType34.values()) {
            operation1795(RecoveredType32.operation953(value3));
        }
    }

    public static void operation1795(RecoveredType271 value0_2) {
        if (value0_2 != null) {
            operation1799(value0_2.modelResource(), () -> value0_2.placement() != null ? RecoveredType26.operation873(value0_2) : RecoveredType64.operation1323(value0_2));
        }
    }

    public static void operation1796(Identifier value0_3, String text1) {
        operation1799(text1, () -> RecoveredType288.operation4855(value0_3, text1));
    }

    public static void operation1797() {
        operation1799(field4419, RecoveredType288::operation4856);
    }

    private RecoveredType134() {
    }

    private static void operation1799(String text0, BooleanSupplier value1) {
        Long value2 = field4417.get(text0);
        if (value2 != null && System.currentTimeMillis() - value2 >= field4420 && field4417.remove(text0, value2)) {
            field4416.remove(text0);
        }
        if (field4416.add(text0)) {
            field4418.execute(() -> {
                if (!value1.getAsBoolean()) {
                    field4417.put(text0, System.currentTimeMillis());
                }
            });
        }
    }

    public static void operation1802() {
        operation1799(TEXT_CATALOG_JSON, RecoveredType283::operation2701);
    }
}
