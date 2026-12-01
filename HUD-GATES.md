# Deluxe-Opt: HUD-гейты для модулей, которые рисовали даже при F1 (hudHidden)
#
# Проблема: у ArmorBar проверка `!DELUXE_CLIENT.options.hudHidden` есть,
# а у Crosshair / Arrows / Tags / ShulkerPreview / StructureInfo / FreeCamera /
# Party / ServerHelper / GodMode / WardenHelper её НЕТ в HUD-обработчике.
# При нажатом F1 (HUD скрыт) они всё равно считают координаты, текст и
# строят draw-вызовы — впустую.
#
# Правка: в начало лямбды-обработчика добавить
#     if (DELUXE_CLIENT.options.hudHidden) { return; }
#
# Ниже — точные фрагменты «БЫЛО / СТАЛО» для каждого файла.

## 1) client/modules/render/Crosshair.java  (строка ~45)

БЫЛО:
    private final EventListener<RecoveredType202> field10890 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && ...) {

СТАЛО:
    private final EventListener<RecoveredType202> field10890 = value1 -> {
        if (DELUXE_CLIENT.options.hudHidden) {          // Deluxe-Opt
            return;
        }
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && ...) {

## 2) client/modules/render/Arrows.java  (строка ~58, лямбда field658)

Аналогично: в начало тела лямбды добавить
        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 3) client/modules/render/Tags.java

В HUD-обработчик (тот, что принимает RecoveredType202) добавить в начало:
        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 4) client/modules/render/ShulkerPreview.java

        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 5) client/modules/render/StructureInfo.java

        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 6) client/modules/render/FreeCamera.java

        if (DELUXE_CLIENT.options.hudHidden) { return; }
    (только в ветке, рисующей HUD; логику самой камеры не трогать!)

## 7) client/modules/misc/Party.java

        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 8) client/modules/player/ServerHelper.java

        if (DELUXE_CLIENT.options.hudHidden) { return; }

## 9) client/modules/player/GodMode.java  (строка ~91, лямбда field3241)

БЫЛО:
    private final EventListener<RecoveredType202> field3241 = value1_3 -> {
        if (DELUXE_CLIENT.player != null && this.field3236 != null) {

СТАЛО:
    private final EventListener<RecoveredType202> field3241 = value1_3 -> {
        if (DELUXE_CLIENT.options.hudHidden) { return; }   // Deluxe-Opt
        if (DELUXE_CLIENT.player != null && this.field3236 != null) {

## 10) client/modules/misc/WardenHelper.java  (строка ~158, operation2045)

БЫЛО:
    private void operation2045(RecoveredType202 value1_4) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {

СТАЛО:
    private void operation2045(RecoveredType202 value1_4) {
        if (DELUXE_CLIENT.options.hudHidden) { return; }    // Deluxe-Opt
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {

# ИТОГ
# При включённом HUD (обычная игра) поведение не меняется вообще.
# При F1 все эти обработчики выходят на первой строке — экономия на
# расчётах координат, форматировании текста и построении draw-вызовов.
