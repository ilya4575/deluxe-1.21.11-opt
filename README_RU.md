# cracked by t.me/readysrs 1.0.0

Проект Fabric для Minecraft 1.21.11. Требуется JDK 21. В Windows укажите путь к JDK в JAVA_HOME и выполните команду из корня проекта.

```bat
gradlew.bat clean build
```

Собранный мод находится в `build/libs/cracked-by-t.me-readysrs-1.0.0.jar`. Для установки нужны Fabric Loader 0.19.3 или совместимый и Fabric API для Minecraft 1.21.11.

## Запуск в среде разработки

Запустите `start-client.bat`. Скрипт вызывает задачу Gradle `runClient` с рабочим каталогом `run`. При первом запуске Gradle может скачать ресурсы Minecraft.

## Состав проекта

- `src/main/java` содержит 554 исходных файла Java.
- `src/main/resources` содержит метаданные Fabric, конфигурацию mixin, ресурсы клиента и две вложенные библиотеки LuaJ. Копии LuaJ в `libs` используются при компиляции.
- `libs/dreamix-profile-api.jar` содержит классы пакета ru.dreamix из локального DELUXE.jar версии 38.1.5. Сборка включает их в итоговый мод.
- `gradle/wrapper` содержит Gradle Wrapper 8.14.3.
- `analysis/build.log` содержит протокол проверки сборки. Gradle создаёт каталоги `.gradle` и `build` автоматически.
- `.gigatool` зарезервирован по предоставленному скриншоту. В архиве исходников его содержимого не было.
