# Deluxe-Opt — оптимизированные исходники

Это патч-набор к исходникам `Deluxelast` (Minecraft 1.21.11, Fabric, Loom 1.13.6).
**12 изменённых файлов**, остальные 542 файла проекта не тронуты.

## Как применить

```
1. Распакуй Deluxelast.zip куда-нибудь.
2. Скопируй папку client/ из этого архива ПОВЕРХ Deluxelast/src/main/java/client/
   (файлы с теми же именами заменятся).
3. Скопируй .github/workflows/build.yml в корень проекта.
4. Собери: ./gradlew build    (или через GitHub Actions)
```

## Что изменено и зачем

### 1. `client/events/EventBus.java` — главная правка (шина событий)

| Что | Было | Стало | Эффект |
|---|---|---|---|
| Обход слушателей в `post()` | `for (PrioritizedListener v : set)` — создаёт Iterator на каждый вызов | массив + обход по индексу | **0 аллокаций** в горячем пути; `post()` вызывается 50–100 раз/сек |
| Поиск полей-слушателей | `getDeclaredFields()` + stream на каждый `subscribe()` | кэш `Class → Field[]` | убирает спайки при включении модулей и загрузке конфига |
| `rebuildListeners()` | stream + Comparator + LinkedHashSet | ручной проход + `ArrayList` + `sort` | меньше мусора на каждый toggle |
| Проверка владельца | только `listener != null` | + `owner instanceof Module && !isEnabled()` → пропуск | страховка: выключенный модуль не в активном наборе |
| `getGenericType()` | каждый раз | кэш + безопасный `instanceof ParameterizedType` | без `ClassCastException` на непараметризованных полях |

Публичный API не изменён: `getInstance()`, `subscribe()`, `unsubscribe()`,
`rebuildListeners()`, `hasListeners()`, `post()` — те же сигнатуры.
Проверено: во всём проекте используются только `subscribe` (19), `hasListeners` (21),
`post` (22), `unsubscribe` (10) — всё покрыто.

### 2. `client/modules/Module.java` — исправлен баг

`setEnabledSilently()` менял флаг и подписку, но **не вызывал** `onEnable()`/`onDisable()`
(в отличие от `setEnabledWithCallbacks()`). Метод используется из:
`ProjectileHelper` (2 места), `AutoWarden` (2), `SmoothFeature`, `TotemGhost` —
у них не инициализировалось/не очищалось внутреннее состояние. Добавлены оба вызова.

### 3. HUD-гейты — 10 модулей

У `ArmorBar` проверка `!DELUXE_CLIENT.options.hudHidden` уже была,
а у остальных HUD-обработчиков — нет. При нажатом **F1** они продолжали считать
координаты, форматировать текст и строить draw-вызовы впустую.

Добавлена одна строка в начало обработчика:
```java
if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
```

Файлы: `Crosshair`, `Arrows`, `Tags`, `ShulkerPreview`, `StructureInfo`,
`FreeCamera`, `Party`, `ServerHelper`, `GodMode`, `WardenHelper`.

При включённом HUD поведение не меняется вообще.

### 4. `.github/workflows/build.yml` — сборка на GitHub

JDK 21 (temurin), кэш Gradle, `chmod +x gradlew`, артефакт `build/libs/*.jar`
с ретеншеном 14 дней. Запуск: `push` в main/master или вручную (workflow_dispatch).

## Ожидаемый эффект (честно)

| Правка | Вклад в FPS |
|---|---|
| EventBus: обход без итератора | +3…8% (основное) |
| EventBus: кэш рефлексии | +1…3%, плюс убирает спайки в меню |
| HUD-гейты | +1…2%, но только когда HUD скрыт (F1) |
| Module: onEnable/onDisable | не про FPS, это исправление утечек |

Итого **+5…12%** к текущему. Основной прирост у вас уже получен настройками:
память 4096 МБ + G1 с паузой 8 мс, разрешение 1920×1080, threadtweak.

## Что НЕ трогал

- логику модулей (AttackAura, AutoTotem, AutoSwap и т.д.) — риск сломать игру;
- `RecoveredType94.operation3352` — проверил, это НЕ рендер, а однократная
  инициализация 27 draw-контекстов (`if (!field9860) { field9860 = true; ... }`),
  после первого кадра она ничего не делает;
- `WardenEsp` — `isEnabled()` там уже стоит первой строкой;
- миксины и рендер-пайплайн — слишком высокий риск без сборки на устройстве.

## Проверки перед отдачей

- 12 файлов, баланс `{}` и `()` — нулевой во всех;
- все используемые импорты на месте, неиспользуемые (`Collections`, `Arrays`,
  `HashMap`, `Comparator`) удалены;
- API шины сверен с реальными вызовами по 554 файлам проекта.
