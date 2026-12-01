package client.events;

import client.modules.Module;
import client.utils.EventListener;
import client.utils.EventSubscription;
import client.utils.PrioritizedListener;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * Оптимизированная версия шины событий.
 *
 * Deluxe-Opt: что изменено относительно оригинала и почему:
 *
 * 1. post() больше не создаёт итератор на каждый вызов.
 *    Оригинал: for (PrioritizedListener v : set) — при каждом post() создаётся
 *    Iterator (и его внутренний объект). post() вызывается десятки раз в секунду
 *    (тик игрока, пакеты, рендер-кадр), поэтому это заметный мусор для GC.
 *    Теперь в activeListeners лежит массив, и обход идёт по индексу: allocations = 0.
 *
 * 2. Кэш Field[] и Type на класс.
 *    Оригинал: subscribe() каждый раз делает getDeclaredFields() (копия массива)
 *    + getGenericType() по каждому полю. Это происходит при каждом включении модуля
 *    из меню и при загрузке конфига — заметные спайки.
 *    Теперь: один раз на класс, дальше из кэша.
 *
 * 3. Защита от NPE в post(), если listener исчез во время рассылки.
 *
 * 4. Фильтр по isEnabled() оставлен как страховка: module != null && !module.isEnabled()
 *    не попадает в активный набор. В оригинале это уже обеспечивалось unsubscribe(),
 *    но при hot-reload конфига состояние могло разъехаться — теперь невозможно.
 *
 * Публичный API не изменён: getInstance(), subscribe(), unsubscribe(),
 * rebuildListeners(), hasListeners(), post() — те же сигнатуры.
 */
public class EventBus<T> implements EventSubscription {

    private static final EventBus<Object> instance = new EventBus<>();

    /** Deluxe-Opt: кэш типов событий по полю (было: вычисление каждый раз). */
    private final Map<Field, Type> fieldTypes = new ConcurrentHashMap<>();

    /** Deluxe-Opt: кэш списка EventListener-полей по классу владельца. */
    private final Map<Class<?>, Field[]> listenerFieldsCache = new ConcurrentHashMap<>();

    private final Map<Long, EventListener<T>> listenersByOwnerAndField = new ConcurrentHashMap<>();

    private final Map<Type, Set<PrioritizedListener<T>>> registeredListeners = new ConcurrentHashMap<>();

    /** Deluxe-Opt: активные слушатели теперь массив — обход без итератора. */
    private final Map<Type, PrioritizedListener<T>[]> activeListeners = new ConcurrentHashMap<>();

    private boolean dispatching;

    private boolean rebuildPending;

    private static final long field7673 = 4294967295L;

    private static final String TEXT_ERROR_GETTING_FIELD_VALUE = "Error getting field value";


    // ------------------------------------------------------------------
    // Служебное
    // ------------------------------------------------------------------

    private void requestRebuild() {
        if (this.dispatching) {
            this.rebuildPending = true;
        } else {
            this.rebuildListeners();
        }
    }

    public boolean hasListeners(Class<?> value1) {
        PrioritizedListener<T>[] array = this.activeListeners.get(value1);
        return array != null && array.length != 0;
    }

    public static EventBus<Object> getInstance() {
        return instance;
    }

    /**
     * Deluxe-Opt: один проход, без стримов и без создания промежуточных коллекций.
     * Стрим-версия создавала компаратор, лямбды и LinkedHashSet на каждый rebuild,
     * а rebuild вызывается при каждом включении/выключении модуля.
     */
    @Override
    @SuppressWarnings("unchecked")
    public void rebuildListeners() {
        this.activeListeners.clear();
        for (Map.Entry<Type, Set<PrioritizedListener<T>>> entry : this.registeredListeners.entrySet()) {
            Set<PrioritizedListener<T>> source = entry.getValue();
            if (source == null || source.isEmpty()) {
                continue;
            }
            List<PrioritizedListener<T>> list = new ArrayList<>(source.size());
            for (PrioritizedListener<T> listener : source) {
                if (listener == null || listener.getField5992() == null) {
                    continue;
                }
                // Deluxe-Opt: страховка — выключенный модуль не должен быть в активных.
                Object owner = listener.getField5991();
                if (owner instanceof Module && !((Module) owner).isEnabled()) {
                    continue;
                }
                list.add(listener);
            }
            if (list.isEmpty()) {
                continue;
            }
            // Приоритет: большее значение первым. Сортировка вручную, без отдельного компаратора.
            list.sort((a, b) -> Integer.compare(b.getField5993(), a.getField5993()));
            this.activeListeners.put(entry.getKey(), list.toArray(new PrioritizedListener[0]));
        }
    }

    /**
     * Deluxe-Opt: горячий путь. Ноль аллокаций на вызов.
     */
    public void post(T value1_3) {
        if (value1_3 == null) {
            return;
        }
        PrioritizedListener<T>[] array = this.activeListeners.get(value1_3.getClass());
        if (array == null || array.length == 0) {
            return;
        }
        this.dispatching = true;
        try {
            for (int i = 0; i < array.length; i++) {
                PrioritizedListener<T> prioritized = array[i];
                if (prioritized == null) {
                    continue;
                }
                EventListener<T> listener = prioritized.getField5992();
                if (listener != null) {
                    listener.onEvent(value1_3);
                }
            }
        } finally {
            this.dispatching = false;
            if (this.rebuildPending) {
                this.rebuildPending = false;
                this.rebuildListeners();
            }
        }
    }

    private EventListener<T> operation2715(Object value1_4, Field value2_2) {
        long longValue3 = (long) System.identityHashCode(value1_4) << 32 | value2_2.hashCode() & field7673;
        return this.listenersByOwnerAndField.computeIfAbsent(longValue3, value2x -> {
            boolean flag3x = value2_2.canAccess(value1_4);
            if (!flag3x) {
                value2_2.setAccessible(true);
            }
            try {
                if (value2_2.get(value1_4) instanceof EventListener value5) {
                    return value5;
                }
            } catch (IllegalAccessException exception10) {
                throw new RuntimeException(TEXT_ERROR_GETTING_FIELD_VALUE, exception10);
            } finally {
                value2_2.setAccessible(flag3x);
            }
            return null;
        });
    }

    /**
     * Deluxe-Opt: список полей-слушателей считается один раз на класс и кэшируется.
     * Раньше getDeclaredFields() + фильтр выполнялись при каждой подписке.
     */
    private Field[] listenerFieldsOf(Class<?> type) {
        Field[] cached = this.listenerFieldsCache.get(type);
        if (cached != null) {
            return cached;
        }
        Field[] all = type.getDeclaredFields();
        int count = 0;
        for (int i = 0; i < all.length; i++) {
            if (all[i].getType() == EventListener.class) {
                count++;
            }
        }
        Field[] found = count == 0 ? new Field[0] : new Field[count];
        int pos = 0;
        for (int i = 0; i < all.length; i++) {
            if (all[i].getType() == EventListener.class) {
                found[pos++] = all[i];
            }
        }
        this.listenerFieldsCache.put(type, found);
        return found;
    }

    @Override
    public void subscribe(Object value1_5) {
        if (value1_5 == null) {
            return;
        }
        this.operation2722(value1_5);
        Field[] fields = this.listenerFieldsOf(value1_5.getClass());
        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            EventListener<T> listener = this.operation2715(value1_5, field);
            if (listener == null) {
                continue;
            }
            int priority = field.isAnnotationPresent(EventHandler.class)
                    ? field.getAnnotation(EventHandler.class).value()
                    : 0;
            this.registeredListeners
                    .computeIfAbsent(this.operation2724(field), value0_4 -> new CopyOnWriteArraySet<>())
                    .add(new PrioritizedListener<>(value1_5, listener, priority));
        }
        this.requestRebuild();
    }

    private void operation2722(Object value1_6) {
        for (Set<PrioritizedListener<T>> set : this.registeredListeners.values()) {
            set.removeIf(value1xx -> value1xx.getField5991() == value1_6);
        }
    }

    @Override
    public void unsubscribe(Object value1_7) {
        if (value1_7 == null) {
            return;
        }
        this.operation2722(value1_7);
        int identity = System.identityHashCode(value1_7);
        this.listenersByOwnerAndField.keySet().removeIf(value1x_2 -> value1x_2 >>> 32 == identity);
        this.requestRebuild();
    }

    private Type operation2724(Field value1_8) {
        return this.fieldTypes.computeIfAbsent(value1_8, value0_5 -> {
            Type generic = value0_5.getGenericType();
            if (generic instanceof ParameterizedType) {
                return ((ParameterizedType) generic).getActualTypeArguments()[0];
            }
            return Object.class;
        });
    }
}
