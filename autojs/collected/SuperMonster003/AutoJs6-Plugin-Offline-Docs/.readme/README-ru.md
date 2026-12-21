<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-offline-docs-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Плагин содержимого офлайн-документации 6.8.1 для AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Offline-Docs?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Offline-Docs?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Offline-Docs?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Языки (Languages)

******

Текущий README.md поддерживает следующие языки:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-ko.md)
- Русский [ru] # текущий
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/.readme/README-ar.md)

******

### Введение

******

Плагин Offline Documentation для AutoJs6 предоставляет полный сайт документации 6.8.1 как отдельно устанавливаемый пакет содержимого.

******

### Контракт плагина

******

```text
applicationId=io.github.supermonster003.autojs6.plugin.offlinedocs
pluginId=offline-docs
engine=offline-docs
variant=6.8.1
contractVersion=1
requiredHostVersionCode=5240
contentVersion=6.8.1
contentFormat=autojs6-static-html-v1
assetRoot=docs
entryPoint=index.html
inventoryFile=offline-docs-inventory-v1.txt
fileCount=270
totalBytes=21707532
contentSha256=7eb1622a0db7b9cdef418460b924716f41295262c1ce9abba824c650072e0f89
sourceRepository=SuperMonster003/AutoJs6-Documentation
sourceBaseCommit=805493eedec50c2e8e82715f79588f557a164f6f
sourcePath=api
sourceGenerator=generator/auto-generate-for-autojs6.bat
discovery=org.autojs.plugin.INFO|org.autojs.plugin.OFFLINE_DOCS
category=offline-docs
```

OfflineDocsPluginInfoService публикует PluginInfo через IPluginInfoProvider. Хост принимает фиксированный пакет только после проверок включения, совместимости, подписи, метаданных, реестра и согласованности содержимого файлов.

******

### Содержимое

******

Метаданные содержимого и реестр автоматически формируются на основе текущих ресурсов документации в `assets/docs/`. Хост проверяет взаимную согласованность метаданных, реестра и содержимого файлов. Офлайн-документация поддерживает полнотекстовый поиск по заголовкам и содержимому страниц с прямым переходом из результатов к найденным разделам.

******

### Сборка и проверка

******

Собирает оба варианта, запускает тесты JVM и применяет проверки APK для динамически формируемых метаданных содержимого, метаданных контракта, битых ссылок, единственного universal APK, отсутствия `lib/*.so` и лицензий:

```powershell
.\gradlew.bat :app:testDebugUnitTest :app:verifyOfflineDocsApks
```

Для проверки публикуемого Release APK также требуется исключенный из Git файл `sign.properties`:

```powershell
.\gradlew.bat :app:verifyOfflineDocsPublishableApks
```

******

### Поведение среды

******

У плагина нет отдельного интерфейса. AutoJs6 обнаруживает и проверяет его по запросу, а затем отдает документацию непосредственно из AssetManager плагина через собственный загрузчик ресурсов WebView. Хост обнаруживает замену или отключение плагина.

******

### История выпусков

******

# v6.8.42

###### 2026/12/05

* `Улучшение` Значок плагина перерисован в виде одноцветного изображения на прозрачном фоне и хорошо различим в светлой и тёмной темах
* `Улучшение` Встроенная документация синхронизирована с AutoJs6 6.8.1 (последняя версия): Overview начинается с уведомления о прекращении поддержки; добавлены главы Upgrade to 6.8, Companion Pack, Project Config, Debugging, Debug Scripts, PDF, Xlsx, Alarms, Camera, Video, Audio и другие, остальные страницы обновлены соответственно
* `Улучшение` Ссылки на autojs6.com заменены адресами на GitHub (срок регистрации домена истекает в марте 2027 года)

# v6.8.41

###### 2026/11/04

* `Улучшение` Во встроенную документацию включены страница async/await и ссылки навигации, синхронизированы описания связанных API

# v6.8.40

###### 2026/11/02

* `Функция` Документация API: Управление задачами ai.agent, события и контекст/результаты зарегистрированных скриптов для Node.js, Bun и Workers с явной авторизацией упакованных приложений
* `Исправление` Валидаторы офлайн-документации больше не принимают имя входного интерфейса `AutoJsJvmEntry` плагинов Java и Kotlin Runtime за устаревшее неполное имя продукта
* `Улучшение` Справка по дизайнеру 3-Block Compose: с 1.9.0 три новых раздела: "Новое в интерактивном предпросмотре" (диалоги, кнопка Назад, пауза и возобновление, цвета строки состояния и панели навигации, предел занятости главного потока), "UI-проекты на TSX" (правка JSX-макетов в скриптах .tsx, как пишутся заготовки событий, запуск TSX в интерактивном предпросмотре) и "Связанная правка контейнеров <compose>" (правка прямо на холсте интерфейсов Compose, подключенных через compose.attach, добавление контейнера за один шаг); в таблице "Различия предпросмотра" теперь отдельные столбцы для сборок AutoJs6 с контрактом предпросмотра v4 и без него

##### Больше истории выпусков

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/app/src/main/assets/doc/CHANGELOG-ru.md)

******

### Лицензия

******

Документация из AutoJs6-Documentation распространяется по Apache-2.0. Шаблон, стили и производное содержимое документации Node.js распространяются по MIT, как и medium-zoom, docsify-copy-code и dnt-helper. SHJS распространяется по GPL-3.0. Lato распространяется по OFL-1.1.

Каждый APK содержит сводку атрибуции и полные тексты Apache-2.0, GPL-3.0, MIT и OFL-1.1 в `assets/licenses/docs/`.

******

### Структура ресурсов

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/normalize_offline_docs.py
.python/generate_markdown.py
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
app/src/main/assets/doc/CHANGELOG-*.md
```

`strings.xml` содержит локализованные описания плагина; `plugin_instruction.md` содержит инструкции, отображаемые хостом. `.python/normalize_offline_docs.py` проверяет сгенерированную офлайн-документацию, не изменяя ее. README и CHANGELOG генерируются из JSON-источников с помощью `.python/generate_markdown.py`, а полный CHANGELOG записывается в `app/src/main/assets/doc/`.

******

### Ссылки

******

- [AutoJs6](https://supermonster003.github.io/AutoJs6-Documentation/)
- [AutoJs6 Documentation](https://supermonster003.github.io/AutoJs6-Documentation/)


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Offline-Docs/blob/master/docs/16kb.md)
